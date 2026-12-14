package startup;

import integration.RegistryCreator;
import integration.Printer;
import controller.Controller;
import view.View;

public class Main {
    /**
     * Starts the sale program and runs an example sale.
     * @param args The application does not take any command line parameters.
     */
    public static void main(String[] args) 
    {
        RegistryCreator creator = new RegistryCreator();
        Printer printer = new Printer();
        Controller contr = new Controller(creator, printer);
        View view = new View(contr);
        view.sampleExecution(); //Shows a sample execution of the program.
    }
}