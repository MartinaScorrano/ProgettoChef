package it.univaq.gui;

import javafx.scene.Parent;

public class View<T>{
    private Parent view;
	private Object controller;

	public View(Parent view, DataInitializable<T> controller) {
		super();
		this.view = view;
		this.controller = controller;
	}

	public Parent getView() {
		return view;
	}

	public Object getController() {
		return controller;
	}
	public void setView(Parent view){
		this.view=view;
	}
	public void setController(Object controller){
		this.controller=controller;
	}
	


    
}
