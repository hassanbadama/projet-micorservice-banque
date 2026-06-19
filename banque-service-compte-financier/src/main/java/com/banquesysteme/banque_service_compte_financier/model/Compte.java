
package com.banquesysteme.banque_service_compte_financier.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import org.springframework.data.domain.Persistable;

@Entity
public class Compte implements Persistable<Long> {

    @Id
    private Long idCompte; // ID assigné manuellement depuis payload.getId()

    private String numeroCompte;
    private Double solde;
    private String idOperateur;
    private String typeCompte;
    private String devise;

    //  AJOUT : Champ technique pour indiquer à JPA l'état de l'entité
    @Transient
    private boolean isNew = true;

    // --- Implémentation des méthodes de l'interface Persistable ---

    @Override
    public Long getId() {
        return this.idCompte;
    }

    @Override
    public boolean isNew() {
        return this.isNew;
    }

    // Méthode utilitaire pour changer l'état après chargement si nécessaire
    public void setNew(boolean isNew) {
        this.isNew = isNew;
    }

    // --- Tes Getters et Setters existants ---
    public Long getIdCompte() { return idCompte; }
    public void setIdCompte(Long idCompte) { this.idCompte = idCompte; }
    public String getNumeroCompte() { return numeroCompte; }
    public void setNumeroCompte(String numeroCompte) { this.numeroCompte = numeroCompte; }
    public Double getSolde() { return solde; }
    public void setSolde(Double solde) { this.solde = solde; }
    public String getIdOperateur() { return idOperateur; }
    public void setIdOperateur(String idOperateur) { this.idOperateur = idOperateur; }
    public String getTypeCompte() { return typeCompte; }
    public void setTypeCompte(String typeCompte) { this.typeCompte = typeCompte; }
    public String getDevise() { return devise; }
    public void setDevise(String devise) { this.devise = devise; }
}


// package com.banquesysteme.banque_service_compte_financier.model;

// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import lombok.Data;

// @Entity
// @Data
// public class Compte {
//     @Id
//     // @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long idCompte;
//     private String numeroCompte;
//     private double solde;
//     private String devise;
//     private String idOperateur;
//     private String typeCompte;
// }
