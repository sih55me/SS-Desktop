import java.awt.*;
import javax.swing.*;
import java.net.URL;
import java.awt.event.*;

class MainPage extends JFrame {
    
    private final SearchDialog searchD = new SearchDialog(this);
    
    private Action[] aksi = null;
    
    private Action makeAksi(String name,Icon icon, Runnable onTrigger){
        return new AbstractAction(name, icon){
            @Override
            public void actionPerformed(ActionEvent e) {
                if(onTrigger !=null){
                    onTrigger.run();
                }
            }
        };
    }
    
    public MainPage(){
        //setup window
        setTitle("Rumah - SS");
        
        aksi = new Action[]{
            makeAksi("New search session", new ImageIcon("src/asset/search_ic.png"),()->searchD.setVisible(true)),
            makeAksi("Inbox",new ImageIcon("src/asset/inbox_ic.png"),null)
        };
        Icon icon = new ImageIcon("src/asset/search_ic.png");
        System.out.println("Loaded: " + icon.getIconWidth()
        + "x" + icon.getIconHeight());

        setMinimumSize(new Dimension(370, 330));
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        //content
        JPanel content = new JPanel();
        setLayout(new BorderLayout());
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        JLabel t = new JLabel();
        t.setText("Hello, guest!");
        t.setBorder(BorderFactory.createEmptyBorder(2,2,0,0));
        
        //actionbar
        JToolBar actionBar = new JToolBar();
        add(actionBar, BorderLayout.NORTH);
        aksi[0].putValue(
            Action.ACCELERATOR_KEY,
            KeyStroke.getKeyStroke("control K")
        );
        JButton searchBtn = new JButton(aksi[0]);
        searchBtn.setHideActionText(true);
        searchBtn.setToolTipText("Make a new search session setup (ctrl k)");
        actionBar.add(
            searchBtn
        );
        
        JButton inboxBtn = new JButton(aksi[1]);
        inboxBtn.setHideActionText(true);
        actionBar.add(
            inboxBtn
        );
    
        //add content
        add(content, BorderLayout.CENTER);
        content.add(t);
        initMenubar();
    }
    
    
    
    private void initMenubar(){
        JMenuBar menuBar = new JMenuBar();

            JMenu fileMenu = new JMenu("File");
            fileMenu.setMnemonic(KeyEvent.VK_F);

            JMenuItem newItem = new JMenu("New...");

            JMenuItem nSearchI = new JMenuItem("Search Session");
            nSearchI.setAction(aksi[0]);
            newItem.add(nSearchI);

            // JMenu subMenu = new JMenu("Export");
            // subMenu.add(new JMenuItem("PDF"));
            // subMenu.add(new JMenuItem("CSV"));

            JMenuItem exitItem = new JMenuItem("Exit");
            exitItem.addActionListener(e -> System.exit(0));

            fileMenu.add(newItem);
            // fileMenu.add(subMenu);
            fileMenu.addSeparator();
            fileMenu.add(exitItem);

            menuBar.add(fileMenu);
            setJMenuBar(menuBar);

    }
    
    
    private JButton makeNewActionItem(
        String tooltip, String res_ic
    ){
        URL ic = MainPage.class.getResource(res_ic);
        JButton aBtn = new JButton();
        aBtn.setIcon(new ImageIcon(ic));
        aBtn.setToolTipText(tooltip);
        aBtn.setFocusable(false);
        return aBtn;
    }
}
