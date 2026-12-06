package it.univaq;
import it.univaq.gui.ViewDispatcher;
import it.univaq.gui.ViewException;
import javafx.application.Application;
import javafx.stage.Stage;

public class UnivaqChefApplication extends Application {
    
    public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage stage) {
		try {
			ViewDispatcher viewDispatcher = ViewDispatcher.getInstance();
			viewDispatcher.start(stage);
		} catch (ViewException e) {
			e.printStackTrace();
		}
	}

}
