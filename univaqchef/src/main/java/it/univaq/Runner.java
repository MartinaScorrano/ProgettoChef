package it.univaq;

import it.univaq.business.IngredientRepository;
import it.univaq.business.Populate;
import it.univaq.business.RecipeRepository;
import it.univaq.exceptions.InvalidInputException;
import it.univaq.exceptions.DuplicatedElementException;
import it.univaq.exceptions.SaveErrorException;

public class Runner {

	public static void main(String[] args) {
		Populate p = new Populate();
		RecipeRepository rRepo = new RecipeRepository();
		IngredientRepository iRepo = new IngredientRepository();
		try {
			p.populates(rRepo, iRepo);
		} catch (InvalidInputException | DuplicatedElementException | SaveErrorException e) {
			System.out.println(e.getMessage());
		}

	}

}
