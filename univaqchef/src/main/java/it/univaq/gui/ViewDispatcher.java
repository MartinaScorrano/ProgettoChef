package it.univaq.gui;
import java.io.IOException;

import it.univaq.business.LoggerService;
import it.univaq.model.UserProfile;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * Classe ViewDispatcher che si occupa di gestire la navigazione nel sistema
 * e il cambio delle schermate(viste) sui file FXML.
 * ViewDispatcher
 */
public class ViewDispatcher implements AlertInterface{
    private static final String RESOURCE_BASE = "/viste/";
	private static final String FXML_SUFFIX = ".fxml";

	private static ViewDispatcher instance = new ViewDispatcher();

	private Stage stage;
	private BorderPane layout;
	private UserProfile user;

	private ViewDispatcher() {
	}
	public static ViewDispatcher getInstance() {
		return instance;
	}
	/**
	 * Metodo per avviare l'applicazione fornendo l'interfaccia di benvenuto
	 * @param stage lo stage fornito da JavaFx
	 * @throws ViewException
	 */
	public void welcomeView(Stage stage) throws ViewException{
		this.stage=stage;
		Parent welcomeView=loadView("welcome").getView();
		Scene scene=new Scene(welcomeView);
		stage.setScene(scene);
		stage.show();

	}
	
	public void showRegistrationView(Stage stage){
		try {
			Parent registrationView=loadView("logIn").getView();
			Scene scene=new Scene(registrationView);
			stage.setScene(scene);
		} catch (ViewException e) {
			renderError(e);
		}

	}
	public void showAccessView(Stage stage){
		try {
			Parent accessView=loadView("access").getView();
			Scene scene=new Scene(accessView);
			stage.setScene(scene);
		} catch (ViewException e) {
			renderError(e);
		}
	}



	public void loggedIn(UserProfile user) {
		this.user=user;
		try {
			View<UserProfile> layoutView=loadView("layout");
			DataInitializable<UserProfile> layoutController=layoutView.getController();
			layout=(BorderPane) layoutView.getView();
			renderView("welcomeLPO",user);
			Scene scene=new Scene(layout);
			scene.getStylesheets().add(
                    getClass().getResource(
                            RESOURCE_BASE + "styles.css"
                    ).toExternalForm()
            );
			stage.setScene(scene);
			stage.show();

		} catch (ViewException e) {
			renderError(e);
		}
	}

	public void logout() {
			layout = null;
		renderStartView("welcome", null);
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
		LoggerService.getInstance().error("Errore nel cambio di schermata");
		Alert alert=new Alert(Alert.AlertType.ERROR);
		alert.setHeaderText("Errore");
		alert.setContentText("Impossibile completare l'operazione");
		alert.showAndWait();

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
public UserProfile getUser(){
	return user;
}
}
    
