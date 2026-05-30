package main;

import model.*;
import view.*;
import controller.*;

import javax.swing.UIManager;
import com.formdev.flatlaf.FlatLightLaf;

public class Main {

	public static void main(String[] args) {

	    try {
	        FlatLightLaf.setup();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    ContactosModel model = new ContactosModel();
	    GestionDeContactosView view =
	            new GestionDeContactosView("es", model);

	    new GestionDeContactosController(model, view);

	    view.setVisible(true);
	}
}