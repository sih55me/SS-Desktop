import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class SearchDialog extends JDialog {
    private JTextField queryField;
    private JComboBox<String> filterCombo;
    private JComboBox<String> typeCombo;

    public interface QueryListener {
        void getIt(String query, int filter,int typeItem);
    }

    public QueryListener listener = null;

    public SearchDialog(Frame parent) {
        super(parent, "Search", true); // true = modal dialog
        setLayout(new BorderLayout(15, 10)); // Jarak horizontal 15px, vertikal 10px
        
        // Memberi padding/margin di sekeliling dialog
        ((JPanel) getContentPane()).setBorder(new EmptyBorder(15, 15, 15, 15));

        // --- 1. PANEL KIRI (Form Content) ---
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        // Query Label & TextField
        JLabel queryLabel = new JLabel("Query");
        queryLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        queryField = new JTextField(20);
        queryField.setAlignmentX(Component.LEFT_ALIGNMENT);
        // Membatasi tinggi textfield agar tidak melar saat window di-resize
        queryField.setMaximumSize(new Dimension(Integer.MAX_VALUE, queryField.getPreferredSize().height));

        // Filter Label & ComboBox
        JLabel filterLabel = new JLabel("Filter");
        filterLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        String[] filterOptions = {"Popular", "Trending", "Recent"};
        filterCombo = new JComboBox<>(filterOptions);
        filterCombo.setAlignmentX(Component.LEFT_ALIGNMENT);
        filterCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, filterCombo.getPreferredSize().height));

        // Type Label & ComboBox
        JLabel typeLabel = new JLabel("Type");
        typeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        String[] typeOptions = {"Project", "Studio"};
        typeCombo = new JComboBox<>(typeOptions);
        typeCombo.setAlignmentX(Component.LEFT_ALIGNMENT);
        typeCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, typeCombo.getPreferredSize().height));

        // Menambahkan komponen ke panel kiri dengan jarak (rigid area)
        leftPanel.add(queryLabel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        leftPanel.add(queryField);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 12)));

        leftPanel.add(filterLabel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        leftPanel.add(filterCombo);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 12)));

        leftPanel.add(typeLabel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        leftPanel.add(typeCombo);

        // --- 2. PANEL KANAN (Buttons) ---
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        JButton searchButton = new JButton("Search");
        JButton cancelButton = new JButton("Cancel");

        // Menyamakan lebar kedua tombol agar rapi
        Dimension buttonSize = new Dimension(90, searchButton.getPreferredSize().height);
        searchButton.setMaximumSize(buttonSize);
        searchButton.setPreferredSize(buttonSize);
        cancelButton.setMaximumSize(buttonSize);
        cancelButton.setPreferredSize(buttonSize);

        // Aksi tombol
        searchButton.addActionListener(e -> {
            String query = queryField.getText();
            String filter = (String) filterCombo.getSelectedItem();
            String type = (String) typeCombo.getSelectedItem();
            
            if(listener!=null){
                listener.getIt(query, filterCombo.getSelectedIndex(), typeCombo.getSelectedIndex());
            }
            dispose();
        });

        cancelButton.addActionListener(e -> dispose());

        // Agar tombol "Search" terpicu saat user menekan tombol Enter
        getRootPane().setDefaultButton(searchButton);

        rightPanel.add(searchButton);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        rightPanel.add(cancelButton);

        // --- 3. GABUNGKAN KE DIALOG ---
        add(leftPanel, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);

        pack(); // Menyesuaikan ukuran dialog otomatis sesuai isi komponen
        setResizable(false);
        setLocationRelativeTo(parent); // Muncul di tengah parent window
    }


    @Override
    public void dispose() {
        super.dispose();
        for(Component i:getComponents()){
            if(i instanceof JTextField){
                ((JTextField) i).setText(null);
            }
        }
    }

}
