import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class BusFinderGUI extends JFrame implements ActionListener {
    private JComboBox<String> fromBox, toBox;
    private JTextArea resultArea;
    private BusDatabase database;
    private Set<String> allStops;

    public BusFinderGUI() {
        super("🚌 Dhaka Bus Finder");
        database = new BusDatabase();

        // collect all stops (case-preserve)
        allStops = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (Bus b : database.getAllBuses()) {
            allStops.addAll(b.getRoute());
        }

        setSize(720, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top navbar
        JPanel navbar = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                Color c1 = new Color(30,144,255);
                Color c2 = new Color(65,105,225);
                g2.setPaint(new GradientPaint(0,0,c1,0,getHeight(),c2));
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };
        navbar.setPreferredSize(new Dimension(720, 70));
        JLabel title = new JLabel("🚌 Dhaka Bus Finder", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        navbar.setLayout(new BorderLayout());
        navbar.add(title, BorderLayout.CENTER);
        add(navbar, BorderLayout.NORTH);

        // Main panel
        JPanel main = new JPanel(new GridBagLayout());
        main.setBackground(new Color(250,250,250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        main.add(new JLabel("From:"), gbc);
        fromBox = new JComboBox<>(allStops.toArray(new String[0]));
        fromBox.setEditable(true);
        addAutoComplete(fromBox);
        gbc.gridx = 1; gbc.gridy = 0;
        main.add(fromBox, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        main.add(new JLabel("To:"), gbc);
        toBox = new JComboBox<>(allStops.toArray(new String[0]));
        toBox.setEditable(true);
        addAutoComplete(toBox);
        gbc.gridx = 1; gbc.gridy = 1;
        main.add(toBox, gbc);

        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(this);
        searchBtn.setBackground(new Color(30,144,255));
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        hoverEffect(searchBtn, new Color(30,144,255), new Color(65,105,225));
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        main.add(searchBtn, gbc);

        resultArea = new JTextArea(16, 50);
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane sp = new JScrollPane(resultArea);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0; gbc.weighty = 1.0;
        main.add(sp, gbc);

        add(main, BorderLayout.CENTER);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void hoverEffect(JButton btn, Color normal, Color hover) {
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(hover); }
            public void mouseExited(MouseEvent e) { btn.setBackground(normal); }
        });
    }

    private void addAutoComplete(JComboBox<String> box) {
        JTextField tf = (JTextField) box.getEditor().getEditorComponent();
        tf.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String text = tf.getText().trim().toLowerCase();
                DefaultComboBoxModel<String> m = new DefaultComboBoxModel<>();
                for (String s : allStops) {
                    if (s.toLowerCase().startsWith(text)) m.addElement(s);
                }
                box.setModel(m);
                box.setSelectedItem(tf.getText());
                box.setPopupVisible(true);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String from = ((String) fromBox.getEditor().getItem()).trim();
        String to = ((String) toBox.getEditor().getItem()).trim();

        if (from.isEmpty() || to.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both From and To.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        ArrayList<Bus> found = database.searchBus(from, to);
        resultArea.setText("");
        if (found.isEmpty()) {
            resultArea.append("❌ No buses found for route: " + from + " → " + to + "\n");
            return;
        }

        resultArea.append("✅ Buses that serve both stops:\n\n");
        for (Bus b : found) {
            int stopsBetween = calculateStopsBetweenIgnoreCase(b.getRoute(), from, to);
            String fareInfo;
            if (stopsBetween >= 0) {
                double fare = stopsBetween * b.getTicketPricePerStop();
                fareInfo = String.format(" | Stops: %d | Fare: ৳%.2f", stopsBetween, fare);
            } else {
                fareInfo = " | Stops: N/A";
            }
            String avail = b.isTicketAvailable() ? "Available" : "Sold Out";
            resultArea.append("- " + b.getName() + "  (" + avail + ")" + fareInfo + "\n  Route: " + String.join(" → ", b.getRoute()) + "\n\n");
        }
    }

    /**
     * Find number of stops between from and to (ignoring case).
     * Returns absolute difference index or -1 if either not found.
     */
    private int calculateStopsBetweenIgnoreCase(ArrayList<String> route, String from, String to) {
        int fi = -1, ti = -1;
        for (int i = 0; i < route.size(); i++) {
            String s = route.get(i);
            if (s != null) {
                if (fi == -1 && s.trim().equalsIgnoreCase(from)) fi = i;
                if (ti == -1 && s.trim().equalsIgnoreCase(to)) ti = i;
            }
        }
        if (fi == -1 || ti == -1) return -1;
        return Math.abs(ti - fi);
    }
}
