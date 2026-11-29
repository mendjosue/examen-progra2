package windows;

public class MainNavigator {
    public MainNavigator() {
        showLogin();
    }

    public void showLogin() {
        new LoginWindow(this);
    }

    public void showGrades() {
        new GradesWindow();
    }

    public void setAction(String actionRoute) {
        // Comparar dos String con == es un problema porque == compara si son el mismo
        // objeto en memoria (la referencia), no si tienen el mismo texto. Puede dar
        // false aunque ambos digan "login". equals() compara el contenido, y poner
        // el literal primero evita un NullPointerException si actionRoute es null.
        if ("login".equals(actionRoute)) {
            showLogin();
        } else if ("grades".equals(actionRoute)) {
            showGrades();
        }
    }
}
