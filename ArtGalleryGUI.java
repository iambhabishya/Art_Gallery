import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * ArtGalleryGUI - Main GUI class for Art Gallery Visitor Management System
 * 
 * This class creates and manages the graphical user interface for handling
 * art gallery visitors, including registration, visits, purchases, cancellations,
 * and file operations.
 * 
 * @author Bhabishya Koirala
 */
public class ArtGalleryGUI extends JFrame implements ActionListener {
    
    /**
     * Text field for entering visitor identification number
     */
    private JTextField txtVisitorId;
    
    /**
     * Text field for entering visitor's complete name
     */
    private JTextField txtFullName;
    
    /**
     * Text field for entering visitor's contact information
     */
    private JTextField txtContact;
    
    /**
     * Text field displaying ticket price (non-editable)
     */
    private JTextField txtTicketPrice;
    
    /**
     * Text field for entering artwork name
     */
    private JTextField txtArtworkName;
    
    /**
     * Text field for entering artwork price
     */
    private JTextField txtArtworkPrice;
    
    /**
     * Text field for entering cancellation reason
     */
    private JTextField txtCancellationReason;
    
    /**
     * Combo box for selecting ticket type (Standard or Elite)
     */
    private JComboBox<String> cmbTicketType;
    
    /**
     * Combo box for selecting day of registration date
     */
    private JComboBox<String> cmbDay;
    
    /**
     * Combo box for selecting month of registration date
     */
    private JComboBox<String> cmbMonth;
    
    /**
     * Combo box for selecting year of registration date
     */
    private JComboBox<String> cmbYear;
    
    /**
     * Radio button for selecting male gender
     */
    private JRadioButton rMale;
    
    /**
     * Radio button for selecting female gender
     */
    private JRadioButton rFemale;
    
    /**
     * Radio button for selecting other gender
     */
    private JRadioButton rOthers;
    
    /**
     * Text area for displaying output and visitor details
     */
    private JTextArea textArea;
    
    /**
     * ArrayList storing all visitor objects
     */
    private ArrayList<ArtGalleryVisitor> visitorList = new ArrayList<ArtGalleryVisitor>();
    
    /**
     * ArrayList storing all action buttons in the GUI
     */
    private ArrayList<JButton> buttons = new ArrayList<JButton>();

    /**
     * Constructor initializes the GUI window and all components
     * Sets up the main window, creates all GUI elements, positions them,
     * and assigns action listeners
     * No parameters required
     * No return value - creates and displays the GUI window
     */
    public ArtGalleryGUI() {
        setTitle("Art Gallery Visitor");
        setSize(900, 700);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblTitle = new JLabel("Art Gallery Visitor", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBounds(250, 10, 380, 30);
        add(lblTitle);

        addLabel("Visitor Full Name:", 30, 50);
        txtFullName = addTextField(170, 50);

        addLabel("Visitor ID:", 500, 50);
        txtVisitorId = addTextField(580, 50);

        addLabel("Contact Number:", 30, 100);
        txtContact = addTextField(170, 100);

        addLabel("Gender:", 500, 100);
        rMale = new JRadioButton("Male");
        rFemale = new JRadioButton("Female");
        rOthers = new JRadioButton("Others");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rMale);
        genderGroup.add(rFemale);
        genderGroup.add(rOthers);
        rMale.setBounds(600, 100, 70, 20);
        rFemale.setBounds(680, 100, 80, 20);
        rOthers.setBounds(760, 100, 80, 20);
        add(rMale);
        add(rFemale);
        add(rOthers);

        addLabel("Artwork's Name:", 30, 150);
        txtArtworkName = addTextField(170, 150);

        addLabel("Ticket Type:", 500, 150);
        String[] types = { "Standard", "Elite" };
        cmbTicketType = new JComboBox<String>(types);
        cmbTicketType.setBounds(580, 150, 120, 25);
        cmbTicketType.addActionListener(this);
        add(cmbTicketType);

        addLabel("Artwork's Price:", 30, 200);
        txtArtworkPrice = addTextField(170, 200);

        addLabel("Ticket Price:", 500, 200);
        txtTicketPrice = addTextField(580, 200);
        txtTicketPrice.setEditable(false);
        txtTicketPrice.setText("1000");

        addLabel("Registration Date:", 30, 250);
        String[] days = new String[31];
        for (int i = 0; i < 31; i++) {
            days[i] = Integer.toString(i + 1);
        }
        cmbDay = new JComboBox<String>(days);
        cmbDay.setBounds(170, 250, 60, 25);
        add(cmbDay);

        String[] months = { "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec" };
        cmbMonth = new JComboBox<String>(months);
        cmbMonth.setBounds(240, 250, 80, 25);
        add(cmbMonth);

        String[] years = { "2023", "2024", "2025", "2026", "2027" };
        cmbYear = new JComboBox<String>(years);
        cmbYear.setBounds(330, 250, 80, 25);
        add(cmbYear);

        addLabel("Cancellation Reason:", 500, 250);
        txtCancellationReason = addTextField(650, 250);

        String[] buttonNames = {
            "Add Visitor", "Log Visit", "Buy Product", "Assign Personal Art Adviser",
            "Check Upgrade", "Calculate Discount", "Calculate Reward Points",
            "Cancel Products", "Generate Bill", "Display Visitor Details",
            "Clear Fields", "Read From File", "Save to File"
        };

        int x = 30;
        int y = 300;
        for (String name : buttonNames) {
            JButton btn = new JButton(name);
            btn.setBounds(x, y, 180, 30);
            btn.addActionListener(this);
            add(btn);
            buttons.add(btn);
            x += 190;
            if (x > 700) {
                x = 30;
                y += 40;
            }
        }

        textArea = new JTextArea();
        JScrollPane sp = new JScrollPane(textArea);
        sp.setBounds(30, 460, 820, 180);
        add(sp);

        setVisible(true);
    }

    /**
     * Creates and adds a label to the GUI at specified coordinates
     * @param txt the text to display on the label
     * @param x the x-coordinate position of the label
     * @param y the y-coordinate position of the label
     * No return value - adds the label directly to the GUI
     */
    private void addLabel(String txt, int x, int y) {
        JLabel lbl = new JLabel(txt);
        lbl.setBounds(x, y, 140, 25);
        add(lbl);
    }

    /**
     * Creates and adds a text field to the GUI at specified coordinates
     * @param x the x-coordinate position of the text field
     * @param y the y-coordinate position of the text field
     * @return the created JTextField object for further reference
     */
    private JTextField addTextField(int x, int y) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, 200, 25);
        add(tf);
        return tf;
    }

    /**
     * Handles all action events from GUI components
     * Processes events from combo boxes and buttons
     * @param e the ActionEvent object containing event details
     * No return value - delegates to appropriate handler methods
     */
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == cmbTicketType) {
            String type = (String) cmbTicketType.getSelectedItem();
            if (type.equals("Standard")) {
                txtTicketPrice.setText("1000");
            } else {
                txtTicketPrice.setText("2000");
            }
            return;
        }
        for (JButton btn : buttons) {
            if (source == btn) {
                handleButton(btn.getText());
                break;
            }
        }
    }

    /**
     * Searches for a visitor by their ID in the visitor list
     * @param id the visitor ID to search for
     * @return the ArtGalleryVisitor object if found, null otherwise
     */
    private ArtGalleryVisitor findVisitorById(int id) {
        for (ArtGalleryVisitor v : visitorList) {
            if (v.getVisitorId() == id) {
                return v;
            }
        }
        return null;
    }

    /**
     * Delegates processing based on which button was clicked
     * Calls the appropriate action method for each button
     * @param name the text label of the button that was clicked
     * No return value - calls the corresponding action method
     */
    private void handleButton(String name) {
        if (name.equals("Add Visitor")) {
            addVisitorAction();
        } else if (name.equals("Log Visit")) {
            logVisitAction();
        } else if (name.equals("Buy Product")) {
            buyProductAction();
        } else if (name.equals("Assign Personal Art Adviser")) {
            assignAdvisorAction();
        } else if (name.equals("Check Upgrade")) {
            checkUpgradeAction();
        } else if (name.equals("Calculate Discount")) {
            calculateDiscountAction();
        } else if (name.equals("Calculate Reward Points")) {
            calculateRewardAction();
        } else if (name.equals("Cancel Products")) {
            cancelProductAction();
        } else if (name.equals("Generate Bill")) {
            generateBillAction();
        } else if (name.equals("Display Visitor Details")) {
            displayVisitorAction();
        } else if (name.equals("Clear Fields")) {
            clearFieldsAction();
        } else if (name.equals("Read From File")) {
            readFromFileAction();
        } else if (name.equals("Save to File")) {
            saveToFileAction();
        }
    }

    /**
     * Handles the Add Visitor button action
     * Creates a new visitor object based on input fields and adds to visitor list
     * Validates input fields and shows appropriate messages
     * No parameters
     * No return value - updates visitor list and displays results
     */
    private void addVisitorAction() {
        try {
            int id = Integer.parseInt(txtVisitorId.getText().trim());
            if (findVisitorById(id) != null) {
                JOptionPane.showMessageDialog(this, "Visitor ID already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String name = txtFullName.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Full name required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String gender = rMale.isSelected() ? "Male" : rFemale.isSelected() ? "Female" : "Others";
            String contact = txtContact.getText().trim();
            String regDate = cmbDay.getSelectedItem() + "-" + cmbMonth.getSelectedItem() + "-" + cmbYear.getSelectedItem();
            String ticketType = (String) cmbTicketType.getSelectedItem();
            double ticketCost = Double.parseDouble(txtTicketPrice.getText().trim());
            ArtGalleryVisitor newVisitor;
            if (ticketType.equals("Standard")) {
                newVisitor = new StandardVisitor(id, name, gender, contact, regDate, ticketCost, ticketType);
            } else {
                newVisitor = new EliteVisitor(id, name, gender, contact, regDate, ticketCost, ticketType);
            }
            visitorList.add(newVisitor);
            JOptionPane.showMessageDialog(this, "Visitor added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            textArea.setText("Added visitor:\n" + newVisitor.display());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid numeric input for Visitor ID or Ticket Price.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding visitor: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Handles the Log Visit button action
     * Records a visit for the specified visitor by incrementing visit count
     * Validates visitor ID and shows appropriate messages
     * No parameters
     * No return value - updates visitor data and displays results
     */
    private void logVisitAction() {
        try {
            int id = Integer.parseInt(txtVisitorId.getText().trim());
            ArtGalleryVisitor v = findVisitorById(id);
            if (v == null) {
                JOptionPane.showMessageDialog(this, "Visitor not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            v.logVisit();
            JOptionPane.showMessageDialog(this, "Visit logged for visitor ID " + id, "Success", JOptionPane.INFORMATION_MESSAGE);
            textArea.setText(v.display());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid Visitor ID.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Handles the Buy Product button action
     * Processes artwork purchase for the selected visitor
     * Validates input and shows purchase result messages
     * No parameters
     * No return value - updates purchase data and displays results
     */
    private void buyProductAction() {
        try {
            int id = Integer.parseInt(txtVisitorId.getText().trim());
            ArtGalleryVisitor v = findVisitorById(id);
            if (v == null) {
                JOptionPane.showMessageDialog(this, "Visitor not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String artName = txtArtworkName.getText().trim();
            double artPrice = Double.parseDouble(txtArtworkPrice.getText().trim());
            String msg = v.buyProduct(artName, artPrice);
            JOptionPane.showMessageDialog(this, msg, "Info", JOptionPane.INFORMATION_MESSAGE);
            textArea.setText(v.display());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric values for ID and Artwork Price.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Handles the Assign Personal Art Advisor button action
     * Attempts to assign personal art advisor to elite visitors
     * Validates visitor type and eligibility requirements
     * No parameters
     * No return value - updates advisor status and displays results
     */
    private void assignAdvisorAction() {
        try {
            int id = Integer.parseInt(txtVisitorId.getText().trim());
            ArtGalleryVisitor v = findVisitorById(id);
            if (v == null) {
                JOptionPane.showMessageDialog(this, "Visitor not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (v instanceof EliteVisitor) {
                EliteVisitor ev = (EliteVisitor) v;
                boolean assigned = ev.assignPersonalArtAdvisor();
                ev.exclusiveEventAccess();
                JOptionPane.showMessageDialog(this, assigned ? "Personal Art Advisor assigned." : "Not eligible for Personal Art Advisor (reward points <= 5000).", "Info", JOptionPane.INFORMATION_MESSAGE);
                textArea.setText(ev.display());
            } else {
                JOptionPane.showMessageDialog(this, "This visitor is not an Elite visitor.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid Visitor ID.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Handles the Check Upgrade button action
     * Checks if standard visitor is eligible for discount upgrade
     * Validates visitor type and shows upgrade eligibility status
     * No parameters
     * No return value - displays upgrade eligibility results
     */
    private void checkUpgradeAction() {
        try {
            int id = Integer.parseInt(txtVisitorId.getText().trim());
            ArtGalleryVisitor v = findVisitorById(id);
            if (v == null) {
                JOptionPane.showMessageDialog(this, "Visitor not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (v instanceof StandardVisitor) {
                StandardVisitor sv = (StandardVisitor) v;
                boolean eligible = sv.checkDiscountUpgrade();
                JOptionPane.showMessageDialog(this, eligible ? "Eligible for discount upgrade." : "Not eligible for discount upgrade yet.", "Info", JOptionPane.INFORMATION_MESSAGE);
                textArea.setText(sv.display());
            } else {
                JOptionPane.showMessageDialog(this, "This visitor is not a Standard visitor.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid Visitor ID.", "Error", JOptionPane.ERROR_MESSAGE);      
        }
    }

    /**
     * Handles the Calculate Discount button action
     * Calculates discount amount for the selected visitor's purchase
     * Validates visitor and shows discount calculation results
     * No parameters
     * No return value - displays discount calculation results
     */
    private void calculateDiscountAction() {
        try {
            int id = Integer.parseInt(txtVisitorId.getText().trim());
            ArtGalleryVisitor v = findVisitorById(id);
            if (v == null) {
                JOptionPane.showMessageDialog(this, "Visitor not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            double discount = v.calculateDiscount();
            JOptionPane.showMessageDialog(this, String.format("Discount calculated: %.2f", discount), "Info", JOptionPane.INFORMATION_MESSAGE);
            textArea.setText(v.display());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid Visitor ID.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Handles the Calculate Reward Points button action
     * Calculates reward points for the selected visitor's purchase
     * Validates visitor and shows reward points calculation results
     * No parameters
     * No return value - displays reward points calculation results
     */
    private void calculateRewardAction() {
        try {
            int id = Integer.parseInt(txtVisitorId.getText().trim());
            ArtGalleryVisitor v = findVisitorById(id);
            if (v == null) {
                JOptionPane.showMessageDialog(this, "Visitor not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            double rp = v.calculateRewardPoint();
            JOptionPane.showMessageDialog(this, String.format("Reward Points: %.2f", rp), "Info", JOptionPane.INFORMATION_MESSAGE);
            textArea.setText(v.display());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid Visitor ID.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Handles the Cancel Products button action
     * Processes cancellation of purchased artwork for the selected visitor
     * Validates input and shows cancellation result messages
     * No parameters
     * No return value - updates cancellation data and displays results
     */
    private void cancelProductAction() {
        try {
            int id = Integer.parseInt(txtVisitorId.getText().trim());
            ArtGalleryVisitor v = findVisitorById(id);
            if (v == null) {
                JOptionPane.showMessageDialog(this, "Visitor not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String artName = txtArtworkName.getText().trim();
            String reason = txtCancellationReason.getText().trim();
            String res = v.cancelProduct(artName, reason);
            JOptionPane.showMessageDialog(this, res, "Info", JOptionPane.INFORMATION_MESSAGE);
            textArea.setText(v.display());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid Visitor ID.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Handles the Generate Bill button action
     * Generates and exports a bill for the visitor's purchase to a text file
     * Validates visitor and purchase status before generating bill
     * No parameters
     * No return value - creates bill file and displays confirmation
     */
    private void generateBillAction() {
        try {
            int id = Integer.parseInt(txtVisitorId.getText().trim());
            ArtGalleryVisitor v = findVisitorById(id);
            if (v == null) {
                JOptionPane.showMessageDialog(this, "Visitor not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            v.generateBill();
            if (!v.getIsBought()) {
                JOptionPane.showMessageDialog(this, "No purchase to generate bill.", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            String filename = "Bill_Visitor_" + id + ".txt";
            PrintWriter pw = new PrintWriter(new FileWriter(filename));
            pw.println("----- Bill -----");
            pw.println("Visitor ID: " + v.getVisitorId());
            pw.println("Visitor Name: " + v.getFullName());
            pw.println("Artwork Name: " + v.getArtworkName());
            pw.printf("Artwork Price: %.2f%n", v.getArtworkPrice());
            pw.printf("Discount Amount: %.2f%n", v.getDiscountAmount());
            pw.printf("Final Price: %.2f%n", v.getFinalPrice());
            pw.println("-----------------");
            pw.close();
            JOptionPane.showMessageDialog(this, "Bill generated and exported to " + filename, "Info", JOptionPane.INFORMATION_MESSAGE);
            textArea.setText(v.display());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid Visitor ID.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ioe) {
            JOptionPane.showMessageDialog(this, "Error writing bill file: " + ioe.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Handles the Display Visitor Details button action
     * Shows complete details of the selected visitor in the text area
     * Validates visitor ID before displaying information
     * No parameters
     * No return value - displays visitor details in text area
     */
    private void displayVisitorAction() {
        try {
            int id = Integer.parseInt(txtVisitorId.getText().trim());
            ArtGalleryVisitor v = findVisitorById(id);
            if (v == null) {
                JOptionPane.showMessageDialog(this, "Visitor not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            textArea.setText(v.display());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid Visitor ID.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Handles the Clear Fields button action
     * Clears all input fields and resets selections to default values
     * No parameters
     * No return value - resets all GUI input components
     */
    private void clearFieldsAction() {
        txtVisitorId.setText("");
        txtFullName.setText("");
        txtContact.setText("");
        txtArtworkName.setText("");
        txtArtworkPrice.setText("");
        txtCancellationReason.setText("");
        textArea.setText("");
        rMale.setSelected(false);
        rFemale.setSelected(false);
        rOthers.setSelected(false);
        cmbTicketType.setSelectedIndex(0);
        cmbDay.setSelectedIndex(0);
        cmbMonth.setSelectedIndex(0);
        cmbYear.setSelectedIndex(0);
        txtTicketPrice.setText("1000");
    }

    /**
     * Handles the Save to File button action
     * Saves all visitor data to a text file for persistent storage
     * Uses pipe-separated format for data storage
     * No parameters
     * No return value - creates data file and shows confirmation
     */
    private void saveToFileAction() {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter("VisitorDetails.txt"));
            pw.println("ID|Name|Gender|Contact|RegistrationDate|TicketType|TicketCost|VisitCount|RewardPoints|CancelCount|IsActive|IsBought|BuyCount|ArtworkName|ArtworkPrice|DiscountAmount|FinalPrice|RefundableAmount|CancellationReason");
            for (ArtGalleryVisitor v : visitorList) {
                pw.printf("%d|%s|%s|%s|%s|%s|%.2f|%d|%.2f|%d|%b|%b|%d|%s|%.2f|%.2f|%.2f|%.2f|%s%n",
                    v.getVisitorId(),
                    v.getFullName().replace("|", " "),
                    v.getGender(),
                    v.getContactNumber(),
                    v.getRegistrationDate(),
                    v.getTicketType(),
                    v.getTicketCost(),
                    v.getVisitCount(),
                    v.getRewardPoints(),
                    v.getCancelCount(),
                    v.getIsActive(),
                    v.getIsBought(),
                    v.getBuyCount(),
                    v.getArtworkName() == null ? "" : v.getArtworkName().replace("|", " "),
                    v.getArtworkPrice(),
                    v.getDiscountAmount(),
                    v.getFinalPrice(),
                    v.getRefundableAmount(),
                    v.getCancellationReason().replace("|", " ")
                );
            }
            pw.close();
            JOptionPane.showMessageDialog(this, "All visitors saved to VisitorDetails.txt", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving to file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Handles the Read From File button action
     * Loads visitor data from a text file and populates the visitor list
     * Validates file existence and format before loading data
     * No parameters
     * No return value - loads data from file and shows confirmation
     */
    private void readFromFileAction() {
        File f = new File("VisitorDetails.txt");
        if (!f.exists()) {
            JOptionPane.showMessageDialog(this, "VisitorDetails.txt not found.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder();
        try {
            Scanner sc = new Scanner(f);
            if (sc.hasNextLine()) {
                String first = sc.nextLine();
                if (!first.startsWith("ID|")) {
                    processVisitorLine(first);
                }
            }
            while (sc.hasNextLine()) {
                processVisitorLine(sc.nextLine());
            }
            sc.close();
            for (ArtGalleryVisitor v : visitorList) {
                sb.append(v.display()).append("\n-----------------\n");
            }
            textArea.setText(sb.toString());
            JOptionPane.showMessageDialog(this, "Loaded visitors from file.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Processes a line from the data file and creates visitor objects
     * Parses pipe-separated values and creates appropriate visitor instances
     * @param line a line of text containing visitor data in pipe-separated format
     * No return value - adds processed visitors to the visitor list
     */
    private void processVisitorLine(String line) {
        if (line.trim().isEmpty()) {
            return;
        }
        String[] parts = line.split("\\|");
        if (parts.length < 19) {
            return;
        }
        try {
            int id = Integer.parseInt(parts[0]);
            String name = parts[1];
            String gender = parts[2];
            String contact = parts[3];
            String reg = parts[4];
            String type = parts[5];
            double ticketCost = Double.parseDouble(parts[6]);
            int visitCount = Integer.parseInt(parts[7]);
            double rewardPoints = Double.parseDouble(parts[8]);
            int cancelCount = Integer.parseInt(parts[9]);
            boolean isActive = Boolean.parseBoolean(parts[10]);
            boolean isBought = Boolean.parseBoolean(parts[11]);
            int buyCount = Integer.parseInt(parts[12]);
            String artworkName = parts[13];
            double artworkPrice = Double.parseDouble(parts[14]);
            double discountAmount = Double.parseDouble(parts[15]);
            double finalPrice = Double.parseDouble(parts[16]);
            double refundableAmount = Double.parseDouble(parts[17]);
            String cancellationReason = parts[18];

            ArtGalleryVisitor existing = findVisitorById(id);
            if (existing == null) {
                ArtGalleryVisitor v;
                if (type.equals("Standard")) {
                    v = new StandardVisitor(id, name, gender, contact, reg, ticketCost, type);
                } else {
                    v = new EliteVisitor(id, name, gender, contact, reg, ticketCost, type);
                }
                v.visitCount = visitCount;
                v.rewardPoints = rewardPoints;
                v.cancelCount = cancelCount;
                v.isActive = isActive;
                v.isBought = isBought;
                v.buyCount = buyCount;
                v.artworkName = artworkName.isEmpty() ? null : artworkName;
                v.artworkPrice = artworkPrice;
                v.discountAmount = discountAmount;
                v.finalPrice = finalPrice;
                v.refundableAmount = refundableAmount;
                v.cancellationReason = cancellationReason;
                visitorList.add(v);
            } else {
                existing.visitCount = visitCount;
                existing.rewardPoints = rewardPoints;
                existing.cancelCount = cancelCount;
                existing.isActive = isActive;
                existing.isBought = isBought;
                existing.buyCount = buyCount;
                existing.artworkName = artworkName.isEmpty() ? null : artworkName;
                existing.artworkPrice = artworkPrice;
                existing.discountAmount = discountAmount;
                existing.finalPrice = finalPrice;
                existing.refundableAmount = refundableAmount;
                existing.cancellationReason = cancellationReason;
            }
        } catch (Exception ex) {
            
        }
    }

    /**
     * Main method to launch the application
     * Entry point of the program that creates and displays the GUI
     * @param args command-line arguments (not used)
     * No return value - starts the application
     */
    public static void main(String[] args) {
        new ArtGalleryGUI();
    }
}
