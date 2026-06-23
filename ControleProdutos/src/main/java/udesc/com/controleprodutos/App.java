package udesc.com.controleprodutos;

import udesc.com.controleprodutos.controller.ControllerInicial;
import udesc.com.controleprodutos.view.ViewInicial;

public class App {

    public static void main(String[] args) {
        ControllerInicial controller = new ControllerInicial(new ViewInicial());
    }

}
