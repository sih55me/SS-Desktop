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
        setupSearch();
        setupActionBar();
    
        //add content
        add(content, BorderLayout.CENTER);
        content.add(t);
        initMenubar();
    }

    private void setupActionBar(){
        //actionbar
        JToolBar actionBar = new JToolBar();
        add(actionBar, BorderLayout.NORTH);
        aksi[0].putValue(
                Action.ACCELERATOR_KEY,
                KeyStroke.getKeyStroke("control K")
        );
        aksi[0].putValue(Action.SHORT_DESCRIPTION,"Make a new search session setup (ctrl k)");

        aksi[0].putValue(
                Action.ACCELERATOR_KEY,
                KeyStroke.getKeyStroke("control K")
        );
        aksi[1].putValue(Action.SHORT_DESCRIPTION,"Open the inbox (ctrl shift i)");
        aksi[1].putValue(
                Action.ACCELERATOR_KEY,
                KeyStroke.getKeyStroke("control shift I")
        );
        JButton searchBtn = new JButton(aksi[0]);
        searchBtn.setHideActionText(true);
        actionBar.add(
                searchBtn
        );

        JButton inboxBtn = new JButton(aksi[1]);
        inboxBtn.setHideActionText(true);
        actionBar.add(
                inboxBtn
        );
    }
    
    private void setupSearch(){
        searchD.listener = new SearchDialog.QueryListener() {
            @Override
            public void getIt(String query, int filter, int typeItem) {
                JOptionPane.showMessageDialog(MainPage.this,
                        "Mencari: " + query + "\nFilter: " + filter + "\nType: " + typeItem,
                        "Search Triggered", JOptionPane.INFORMATION_MESSAGE);
            }
        };
    }
    
    private void initMenubar(){
        JMenuBar menuBar = new JMenuBar();
        //file section
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        JMenuItem nSearchI = new JMenuItem(aksi[0]);
        fileMenu.add(nSearchI);
        JMenuItem nIbox = new JMenuItem(aksi[1]);
        fileMenu.add(nIbox);
        JMenuItem settingItem = new JMenuItem("Settings");
        settingItem.addActionListener(e -> JOptionPane.showMessageDialog(MainPage.this,"Settings in todo"));
        settingItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK | ActionEvent.ALT_MASK));
        fileMenu.add(settingItem);
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);


        //help section
        JMenu hMenu = new JMenu("Help");
        fileMenu.setMnemonic(KeyEvent.VK_H);
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(MainPage.this,"SS-Desktop is Desktop app version of his brother, [SS](https://github.com/sih55me/SS). Currently, the status in development."));
        hMenu.add(aboutItem);
        menuBar.add(hMenu);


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
