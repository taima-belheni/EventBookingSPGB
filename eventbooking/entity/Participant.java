package tn.iset.sousse.eventbooking.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@DiscriminatorValue("PARTICIPANT")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Participant extends Utilisateur {
   
}
