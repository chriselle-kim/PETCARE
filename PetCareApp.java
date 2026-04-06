import javax.swing.*;

//javac -encoding UTF-8 *.java   (magcompile if d magrun)

public class PetCareApp {

    public static void main(String[] args) {
        // Create one shared DataStore (also loads all demo data)
        DataStore dataStore = new DataStore();

        // all UI creation happen on this thread
        SwingUtilities.invokeLater(() -> {
            LoginFrame login = new LoginFrame(dataStore);
            login.setVisible(true);
        });
    }
}
