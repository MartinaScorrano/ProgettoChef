package it.univaq.gui;
import java.io.IOException;

import it.univaq..DataInitializable;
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
/**
 * Metodo per visionare la pagina di log in per l'utente
 * @param stage lo stage della pagina
 * @throws ViewException
 */
	public void logInView(Stage stage) throws ViewException {
		this.stage = stage;
		Parent loginView = loadView("logIn").getView();
		Scene scene = new Scene(logInView);
		stage.setScene(scene);
		stage.show();
	}
    /**
     * Metodo per visionare la pagina di registrazione per l'utente
     * @param stage
     * @throws ViewException
     */
    public void registrationView(Stage stage) throws ViewException{
        this.stage=stage;
        Parent registrationView=loadView("registration").getView();
        Scene scene=new Scene(registrationView);
        stage.setScene(scene);
        stage.show();

    }

	public void loggedIn(UserProfile utente) {
		try {
			View<UserProfile> layoutView = loadView("welcomeLPO");
			// Inizializza l'utente nel controllore.
			// Utilizzato per la visualizzazione dei menu a seconda se e' docente o studente
			DataInitializable<UserProfile> layoutController = layoutView.getController();
			layoutController.initializeData(utente);

			layout = (BorderPane) layoutView.getView();
			renderView("home", utente);
			Scene scene = new Scene(layout);
			// Utilizzato per non rendere selezionabile una riga in una tabella.
			// Chiaramente in questo modo e' possibile configurare/modificare degli stili
			// comuni a tutta la scena
			scene.getStylesheets().add(getClass().getResource(RESOURCE_BASE + "styles.css").toExternalForm());
			stage.setScene(scene);
		} catch (ViewException e) {
			renderError(e);
		}
	}

	public void logout() {
		try {
			Parent loginView = loadView("login").getView();
			Scene scene = new Scene(loginView);
			stage.setScene(scene);
		} catch (ViewException e) {
			renderError(e);
		}
	}

	public <T> void renderView(String viewName, T data) {
		try {
			View<T> view = loadView(viewName);
			DataInitializable<T> controller = view.getController();
			controller.initializeData(data);
			layout.setCenter(view.getView());
		} catch (ViewException e) {
			renderError(e);
		}
	}
    public <T> void renderStartView(String viewName,T data){
        try {
            View<T> view=loadView(viewName);

            
        } catch (ViewException e) {
            renderError(e);
        }
    }

	public void renderError(Exception e) {
		e.printStackTrace();
		System.exit(1);
	}

	public static ViewDispatcher getInstance() {
		return instance;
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
    
