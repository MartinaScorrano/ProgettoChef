package it.univaq.gui;

import javafx.scene.Parent;

public class View<T>{
    private final Parent view;
	private final DataInitializable<T> controller;

	public View(Parent view, DataInitializable<T> controller) {
		this.view = view;
		this.controller = controller;
	}

	public Parent getView() {
		return view;
	}

	public DataInitializable<T> getController() {
		return controller;
	}
	


    
}
