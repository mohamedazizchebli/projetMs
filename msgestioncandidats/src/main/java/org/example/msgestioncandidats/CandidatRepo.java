package org.example.msgestioncandidats;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path= "candidats")
public interface CandidatRepo extends CrudRepository<Candidat, Integer> {
    //pas besoin de methode ici
}
