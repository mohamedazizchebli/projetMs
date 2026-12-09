package tn.sesame.msgestionreservation;

public class CandidatNotFoundException extends RuntimeException{
    public CandidatNotFoundException(Long id){
        super("candidat introuvable : id= " + id);
    }
}
