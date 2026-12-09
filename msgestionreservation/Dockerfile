
# Point de départ : une image qui contient Maven + Java 17.
# "AS build" donne un nom à cette étape pour pouvoir y revenir plus bas.
FROM maven:3.9-eclipse-temurin-17 AS build

# Dossier de travail dans le conteneur : toutes les commandes suivantes s'y exécutent.
WORKDIR /build

# Copie le fichier pom.xml (liste des dépendances Maven) depuis le PC vers l'image.
# On le copie AVANT le code : si seul le code change, Docker réutilise le cache.
COPY pom.xml .

# Copie le code source (dossier src) dans l'image.
COPY src ./src

# Lance Maven : compile le projet et crée le .jar dans /build/target.
# -B = mode batch (affichage simple), -q = silencieux,
# clean package = nettoyer puis construire le .jar, -DskipTests = ne pas lancer les tests.
# --mount=type=cache = garde les dépendances Maven en mémoire pour les prochains builds.
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -q clean package -DskipTests

# ---------------------------- ÉTAPE 2 : EXÉCUTION --------------------

# Nouvelle image de départ, plus légère : seulement Java 17 (JRE), sans Maven.
FROM eclipse-temurin:17-jre

# Dossier de travail de l'application dans cette nouvelle image.
WORKDIR /app

# Installe curl (utilisé par le HEALTHCHECK) et crée un utilisateur "spring"
# pour ne pas lancer l'application avec les droits administrateur.
# (&& enchaîne les commandes, rm -rf nettoie pour garder l'image petite)
RUN apt-get update \
 && apt-get install -y --no-install-recommends curl \
 && rm -rf /var/lib/apt/lists/* \
 && useradd --system --uid 1001 spring

# Récupère le .jar construit à l'étape 1 (--from=build) et le renomme app.jar.
COPY --from=build /build/target/*.jar app.jar

# Variable d'environnement = port par défaut (8083 = port de la réservation).
# Spring Boot lit SERVER_PORT : on peut la changer au lancement (voir docker-compose.yml).
ENV SERVER_PORT=8083

# Documente le port d'écoute de l'application (information, n'ouvre pas le port à lui seul).
EXPOSE 8083

# À partir d'ici, tout s'exécute avec l'utilisateur "spring" (sécurité).
USER spring

# Docker teste la santé du conteneur toutes les 10 s (interval), avec 5 s max par test (timeout),
# en laissant 40 s de démarrage avant de compter les échecs (start-period), 10 essais max (retries).
# Le test = appeler /actuator/health ; si la réponse est OK le conteneur devient "healthy".
# C'est ce statut "healthy" qu'utilise depends_on dans docker-compose.yml.
HEALTHCHECK --interval=10s --timeout=5s --start-period=40s --retries=10 \
  CMD curl -fsS http://localhost:${SERVER_PORT}/actuator/health || exit 1

# Commande exécutée au démarrage du conteneur : lance l'application Java.
ENTRYPOINT ["java", "-jar", "app.jar"]
