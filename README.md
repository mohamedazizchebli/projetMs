# Architecture microservices conteneurisée (Docker Compose)

## Lancement (une seule commande)
```bash
docker compose up --build
```
Arrêt : `docker compose down`

## Services et ports
| Conteneur | Rôle | Port hôte |
|---|---|---|
| discovery-service | Eureka Server | 8761 |
| candidat-service-1 / -2 | ms candidats (même image) | 8081 / 8082 |
| ms-reservation-service | réservations (OpenFeign -> candidat-service) | 8083 |
| api-gateway | Spring Cloud Gateway | 9000 |

## Démonstration
1. Eureka : http://localhost:8761  -> 3 applications (GATEWAY, CANDIDAT-SERVICE, MS-RESERVATION-SERVICE), soit 4 instances dont 2 pour CANDIDAT-SERVICE.
2. OpenFeign :
   `curl -X POST "http://localhost:8083/reservations?studentId=1&yearUniv=2026-2027&startDate=2026-10-10&endDate=2026-10-20"`
   (réservation créée ; la ligne "candiat reçu du MS Candidats" apparaît dans `docker logs ms-reservation-service`)
   Candidat inexistant (`studentId=99`) -> erreur : le candidat est introuvable.
3. Gateway + répartition de charge :
   - `curl http://localhost:9000/candidat-service/candidats`
   - `for i in 1 2 3 4 5 6; do curl -s http://localhost:9000/candidat-service/actuator/env/HOSTNAME; echo; done`
     -> l'identifiant du conteneur alterne entre les deux instances
   - via la Gateway : `curl -X POST "http://localhost:9000/ms-reservation-service/reservations?studentId=1&yearUniv=2026-2027&startDate=2026-10-10&endDate=2026-10-20"`
4. Tolérance aux pannes : `docker stop candidat-service-1` puis rejouer la boucle -> tout passe par l'instance 2.

## Notes
- Les services se joignent par nom de conteneur : `http://discovery-service:8761/eureka/`.
- `eureka.instance.prefer-ip-address=true` : chaque service publie son IP dans Eureka (le nom d'hôte d'un conteneur est un ID aléatoire).
- Les valeurs `lease-*`, `registry-fetch-interval-seconds` et `enable-self-preservation=false` accélèrent la réaction d'Eureka pour la démo (à ne pas garder en production).
- L'endpoint `/actuator/env` n'est exposé que sur candidat-service (via le compose) pour visualiser la répartition de charge.
- ms-reservation-service passe du port 8082 à 8083, car 8082 est utilisé par la 2e instance de candidat-service.
