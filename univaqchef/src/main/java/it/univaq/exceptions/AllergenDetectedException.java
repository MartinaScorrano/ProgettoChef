package it.univaq.exceptions;
import java.util.Set;

import it.univaq.model.Allergy;
public class AllergenDetectedException extends Exception {
    private final Set<Allergy> allergies;
    
    public AllergenDetectedException(Set<Allergy> allergies){
        super("La ricetta contiene allergeni incompatibili con il tuo profilo");
        this.allergies=allergies;
    }
    
}
