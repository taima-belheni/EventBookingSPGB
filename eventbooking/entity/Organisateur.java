package tn.iset.sousse.eventbooking.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("ORGANISATEUR")
@Getter
@Setter
@NoArgsConstructor
public class Organisateur extends Utilisateur {
    public boolean isApprouve() {
		return approuve;
	}

	public void setApprouve(boolean approuve) {
		this.approuve = approuve;
	}

	private boolean approuve; // Indique si l'organisateur est approuvé par un admin
}