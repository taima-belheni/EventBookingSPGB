package tn.iset.sousse.eventbooking.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;


// INSTALLEZ LOMBOK 

@Entity
@DiscriminatorValue("ADMIN")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Admin extends Utilisateur {
}

