import javax.swing.UIManager;

    public class App {
    public static void main(String[] args) throws Exception {
        // try {
        //     UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        // } catch (Exception ignored) {}  
        MainPage main = new MainPage();
        
        main.setVisible(true);
    }
}
