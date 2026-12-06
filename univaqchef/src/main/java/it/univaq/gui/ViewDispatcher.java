package it.univaq.gui;
import java.io.IOException;

import it.univaq.DataInitializable;
import it.univaq.model.UserProfile;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * Classe ViewDispatcher che si occupa di gestire la navigazione nel sistema
 * e il cambio delle schermate(viste) sui file FXML.
 * ViewDispatcher
 */
public class ViewDispatcher {
    private static final String RESOURCE_BASE = "/viste/";
	private static final String FXML_SUFFIX = ".fxml";

	private static ViewDispatcher instance = new ViewDispatcher();

	private Stage stage;
	private BorderPane layout;

	private ViewDispatcher() {
	}
	public static ViewDispatcher getInstance() {
		return instance;
	}
	public void start(Stage stage){
		this.stage=stage;
		stage.setTitle("UnivaqChef");
		renderStartView("welcome",null);
	}



	public void loggedIn(UserProfile utente) {
		try {
			View<UserProfile> layoutView = loadView("layout");
			layoutView.getController().initializeData(utente);
		layout = (BorderPane) layoutView.getView();
		renderView("welcomeLPO", utente);

		stage.setScene(new Scene(layout));
		} catch (ViewException e) {
			renderError(e);
		}
	}

	public void logout() {
		try {
			layout = null;
		renderStartView("welcome", null);
		} catch (ViewException e) {
			renderError(e);
		}
	}

	public <T> void renderView(String viewName, T data) {
		try {
			View<T> view = loadView(viewName);
			view.getController().initializeData(data);
			layout.setCenter(view.getView());
		} catch (ViewException e) {
			renderError(e);
		}
	}
    public <T> void renderStartView(String viewName,T data){
        try {
            View<T> view=loadView(viewName);
			view.getController().initializeData(data);
			stage.setScene(new Scene(view.getView()));
			stage.show();

             } catch (ViewException e) {
            renderError(e);
        }
    }

	public void renderError(Exception e) {
		e.printStackTrace();
		System.exit(1);
	}


	private <T> View<T> loadView(String viewName) throws ViewException {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource(RESOURCE_BASE + viewName + FXML_SUFFIX));
			Parent parent = (Parent) loader.load();
			return new View<>(parent, loader.getController());

		} catch (IOException ex) {
			throw new ViewException(ex);
		}
	}
}
    
