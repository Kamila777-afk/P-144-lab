import jexer.TApplication;

public class TUIdemo extends TApplication {

public TUIdemo() throws Exception {
    super(TApplication.BackendType.SWING);
    
    // Створюємо меню File
    addMenu("File");
    
    // Створюємо меню Help
    addMenu("Help");
}

public static void main(String[] args) {
    try {
        TUIdemo app = new TUIdemo();
        app.run();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}