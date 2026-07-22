/**
 * The SubscriptionGUI class provide a graphical user interface(GUI) 
 * for managing AI Subscription plans.
 * 
 * It allows users to add personal plan and proplan.
 * It allows display all stored plan and check the type of a plan using instanceof
 * It also allows enter prompts and get response and add team members to proplan.\
 *
 * The GUI is build using java swing components.
 * 
 * All users input are validated to prevent errors such as empty field, invalid numbers,
 * index out of range.
 * 
 * 
 * @author(Kritika Rouniyar)
 * version 1.0
 */

import java.awt.Color;
import java.awt.Font;

import java.io.PrintWriter;

import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JFileChooser;



public class SubscriptionGUI extends JFrame {

    public static void main(String[] args) {

        ArrayList<AIModel> plans = new ArrayList<>();

        JFrame frame = new JFrame("AI Subscription System");
        frame.setSize(900, 880);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel();   //create a label
        label.setText("AI Model Subscription System");  //set text of label
        label.setBounds(310, 10, 300, 25); //sets the position of the text
        label.setFont(new Font("Arial", Font.BOLD, 18)); //set font of text
        frame.add(label);
        
        //Change color of the background
        frame.getContentPane().setBackground(new Color(200, 200, 200));


        // ── ADD PLAN INPUTS ───────
        // Model Name
        JLabel modelNameLabel = new JLabel("Model Name");
        modelNameLabel.setBounds(50, 50, 100, 25);
        frame.add(modelNameLabel);

        JTextField modelNameTextField = new JTextField();
        modelNameTextField.setBounds(160, 50, 210, 25);
        frame.add(modelNameTextField);

        // Price
        JLabel priceLabel = new JLabel("Price (NPR)");
        priceLabel.setBounds(50, 95, 100, 25);
        frame.add(priceLabel);

        JTextField priceTextField = new JTextField();
        priceTextField.setBounds(160, 95, 210,  25);
        frame.add(priceTextField);

        // Parameters (B)
        JLabel paramsLabel = new JLabel("Parameters (B)");
        paramsLabel.setBounds(50, 135, 100, 25);
        frame.add(paramsLabel);

        JTextField paramsTextField = new JTextField();
        paramsTextField.setBounds(160, 135, 210, 25);
        frame.add(paramsTextField);

        // Context Window
        JLabel contextLabel = new JLabel("Context Window");
        contextLabel.setBounds(50, 175, 100, 25);
        frame.add(contextLabel);

        JTextField contextTextField = new JTextField();
        contextTextField.setBounds(160, 175, 210, 25);
        frame.add(contextTextField);

        // Prompts (for PersonalPlan)
        JLabel promptsLabel = new JLabel("Prompts");
        promptsLabel.setBounds(50, 215, 100, 25);
        frame.add(promptsLabel);

        JTextField promptsTextField = new JTextField();
        promptsTextField.setBounds(160, 215, 210, 25);
        frame.add(promptsTextField);

        // Team Slots (for ProPlan)
        JLabel slotsLabel = new JLabel("Team Slots");
        slotsLabel.setBounds(50, 255, 100, 25);
        frame.add(slotsLabel);

        JTextField slotsTextField = new JTextField();
        slotsTextField.setBounds(160, 255, 210, 25);
        frame.add(slotsTextField);

        // Add Personal Plan Button
        JButton btnAddPersonal = new JButton("Add Personal Plan");
        btnAddPersonal.setBounds(50, 300, 150, 32);
        frame.add(btnAddPersonal);

        // Add Pro Plan Button
        JButton btnAddPro = new JButton("Add Pro Plan");
        btnAddPro.setBounds(220, 300, 150, 32);
        frame.add(btnAddPro);

        // Display All Button
        JButton btnDisplay = new JButton("Display All");
        btnDisplay.setBounds(50, 345, 150, 32);
        frame.add(btnDisplay);

        // Clear Button
        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(220, 345, 150, 32);
        frame.add(btnClear);

        // ── Right PANEL INPUTS ──────

        // Index
        JLabel indexLabel = new JLabel("Index");
        indexLabel.setBounds(420, 50, 100, 25);
        frame.add(indexLabel);

        JTextField indexTextField = new JTextField();
        indexTextField.setBounds(530, 50, 210, 25);
        frame.add(indexTextField);

        // Prompt Text
        JLabel promptLabel = new JLabel("Prompt Text");
        promptLabel.setBounds(420, 95, 100, 25);
        frame.add(promptLabel);

        JTextField promptTextField = new JTextField();
        promptTextField.setBounds(530, 95, 210, 25);
        frame.add(promptTextField);

        // Response Length
        JLabel responseLengthLabel = new JLabel("Response Length");
        responseLengthLabel.setBounds(420, 135, 100, 25);
        frame.add(responseLengthLabel);

        JTextField responseLengthTextField = new JTextField();
        responseLengthTextField.setBounds(530, 135, 210, 25);
        frame.add(responseLengthTextField);

        // Give a Prompt Button
        JButton btnGivePrompt = new JButton("Give a Prompt");
        btnGivePrompt.setBounds(430, 180, 310, 32);
        frame.add(btnGivePrompt);

        // ── TEAM MEMBER ──────

        // Team Member
        JLabel teamMemberLabel = new JLabel("Team Member");
        teamMemberLabel.setBounds(50, 400, 100, 26);
        frame.add(teamMemberLabel);

        JTextField teamMemberTextField = new JTextField();
        teamMemberTextField.setBounds(160, 400, 210, 25);
        frame.add(teamMemberTextField);

        // Add Team Member Button
        JButton btnAddTeamMember = new JButton("Add Team Member");
        btnAddTeamMember.setBounds(50, 445, 320, 32);
        frame.add(btnAddTeamMember);

        //remove team member
        JButton btnRemoveTeamMember = new JButton("Remove Team Member");
        btnRemoveTeamMember.setBounds(50, 490, 320, 32);
        frame.add(btnRemoveTeamMember);


        // Check Plan Type Button
        JButton btnCheckPlanType = new JButton("Check Plan Type");
        btnCheckPlanType.setBounds(50, 535, 320, 32);
        frame.add(btnCheckPlanType);

        // Buy Prompts
        JLabel buyPromptLabel = new JLabel("Buy Prompts");
        buyPromptLabel.setBounds(50, 580, 120, 25);
        frame.add(buyPromptLabel);

        JTextField buyPromptTextField = new JTextField();
        buyPromptTextField.setBounds(160, 580, 210, 25);
        frame.add(buyPromptTextField);

        JButton btnBuyPrompts = new JButton("Buy Prompts");
        btnBuyPrompts.setBounds(50, 625, 320, 35);
        frame.add(btnBuyPrompts);

        // Export to File Button
        JButton btnExport = new JButton("Export to File");
        btnExport.setBounds(50, 670, 150, 35);
        frame.add(btnExport);

        // Load From File Button
        JButton btnLoad = new JButton("Load From File");
        btnLoad.setBounds(220, 670, 150, 35);
        frame.add(btnLoad);

        // ── DISPLAY AREA (RIGHT PANEL) ─────

        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Arial", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(displayArea);
        scroll.setBounds(420, 230, 420 , 455);
        frame.add(scroll);

        // ------------------
        //  BUTTON LISTENERS
        // -----------------

        // ── Give a Prompt (polymorphic — no instanceof) ─────
        btnGivePrompt.addActionListener(e -> {
            try {
                int index = Integer.parseInt(indexTextField.getText().trim());
                if (index < 0 || index >= plans.size()) {
                    JOptionPane.showMessageDialog(frame,
                            "Index out of range. Valid range: 0 to " + (plans.size() - 1) + ".",
                            "Index Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String promptText = promptTextField.getText().trim();
                if (promptText.isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "Prompt text cannot be empty.",
                            "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int responseLength = Integer.parseInt(responseLengthTextField.getText().trim());

                // Polymorphic call — no instanceof needed
                String result = plans.get(index).enterPrompt(promptText, responseLength);
                JOptionPane.showMessageDialog(frame, result, "Prompt Result", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Index and Response Length must be valid integers.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // ── Add Personal Plan ───────
        btnAddPersonal.addActionListener(e -> {
            try {
                String name = modelNameTextField.getText().trim();
                
                //check if number is empty or not
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "Model name cannot be empty.",
                            "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                //Check if name is only number
                if(name.matches("\\d+")){
                    JOptionPane.showMessageDialog(frame,
                                        "Model name is Invalid! It cannot be a number.",
                                        "Input Error",
                                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double price = Double.parseDouble(priceTextField.getText().trim());
                int params  = Integer.parseInt(paramsTextField.getText().trim());
                int context = Integer.parseInt(contextTextField.getText().trim());
                int prompts = Integer.parseInt(promptsTextField.getText().trim());

                PersonalPlan plan = new PersonalPlan(name, price, params, context, prompts);
                plans.add(plan);

                JOptionPane.showMessageDialog(frame,
                        "Personal Plan added successfully!\n\n" + plan.display(),
                        "Plan Added", JOptionPane.INFORMATION_MESSAGE);

                // Clear input fields
                modelNameTextField.setText("");
                priceTextField.setText("");
                paramsTextField.setText("");
                contextTextField.setText("");
                promptsTextField.setText("");
                slotsTextField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Price, Parameters, Context Window, and Prompts must be valid numbers.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // ── Add Pro Plan ────────
        btnAddPro.addActionListener(e -> {
            try {
                String name = modelNameTextField.getText().trim();
                
                //check if name is empty or not
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "Model name cannot be empty.",
                            "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                //Check if name is only number
                if(name.matches("\\d+")){
                    JOptionPane.showMessageDialog(frame,
                                    "Model name is Invalid! It cannot be a number.",
                                    "Input Error",
                                    JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double price = Double.parseDouble(priceTextField.getText().trim());
                int params  = Integer.parseInt(paramsTextField.getText().trim());
                int context = Integer.parseInt(contextTextField.getText().trim());
                int slots   = Integer.parseInt(slotsTextField.getText().trim());

                ProPlan plan = new ProPlan(name, price, params, context, slots);
                plans.add(plan);

                JOptionPane.showMessageDialog(frame,
                        "Pro Plan added successfully!\n\n" + plan.display(),
                        "Plan Added", JOptionPane.INFORMATION_MESSAGE);

                // Clear input fields
                modelNameTextField.setText("");
                priceTextField.setText("");
                paramsTextField.setText("");
                contextTextField.setText("");
                promptsTextField.setText("");
                slotsTextField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Price, Parameters, Context Window, and Slots must be valid numbers.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // ── Display All (polymorphic display()) ─────────
        btnDisplay.addActionListener(e -> {
            if (plans.isEmpty()) {
                displayArea.setText("No plans available.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < plans.size(); i++) {
                sb.append("Index: ").append(i).append("\n");
                sb.append(plans.get(i).display()).append("\n");   // polymorphic
                sb.append("-".repeat(30)).append("\n");
            }
            displayArea.setText(sb.toString());
        });

        // ── Clear ─────
        btnClear.addActionListener(e -> {
            indexTextField.setText("");
            promptTextField.setText("");
            responseLengthTextField.setText("");
            teamMemberTextField.setText("");
            modelNameTextField.setText("");
            priceTextField.setText("");
            paramsTextField.setText("");
            contextTextField.setText("");
            promptsTextField.setText("");
            slotsTextField.setText("");
            buyPromptTextField.setText("");
            displayArea.setText("");
        });

        // ── Add Team Member (instanceof + cast required) ─────
        btnAddTeamMember.addActionListener(e -> {
            try {
                int index = Integer.parseInt(indexTextField.getText().trim());
                if (index < 0 || index >= plans.size()) {
                    JOptionPane.showMessageDialog(frame,
                            "Index out of range. Valid range: 0 to " + (plans.size() - 1) + ".",
                            "Index Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String memberName = teamMemberTextField.getText().trim();
                if (memberName.isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "Team member name cannot be empty.",
                            "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                AIModel plan = plans.get(index);
                if (plan instanceof ProPlan) {
                    ProPlan pro = (ProPlan) plan;
                    String result = pro.addTeamMember(memberName);
                    JOptionPane.showMessageDialog(frame, result, "Team Member", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Plan at index " + index + " is not a Pro Plan. Only Pro Plans support team members.",
                            "Plan Type Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter a valid integer index.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        //------Remove team member----------
        btnRemoveTeamMember.addActionListener(e -> {
            try {
                int index = Integer.parseInt(indexTextField.getText().trim());

                if (index < 0 || index >= plans.size()) {
                    JOptionPane.showMessageDialog(frame, "Index out of range.");
                    return;
                }

                String memberName = teamMemberTextField.getText().trim();

                if (memberName.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Team member name cannot be empty.");
                    return;
                }

                AIModel plan = plans.get(index);

                if(plan instanceof ProPlan) {
                    ProPlan pro = (ProPlan) plan;
                    JOptionPane.showMessageDialog(frame,
                            pro.removeTeamMember(memberName));
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Plan is not a Pro Plan.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Enter valid index.");
            }
        });

        // ── Check Plan Type (instanceof) ──────────
        btnCheckPlanType.addActionListener(e -> {
            try {
                int index = Integer.parseInt(indexTextField.getText().trim());
                if (index < 0 || index >= plans.size()) {
                    JOptionPane.showMessageDialog(frame,
                            "Index out of range. Valid range: 0 to " + (plans.size() - 1) + ".",
                            "Index Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                AIModel plan = plans.get(index);
                if (plan instanceof PersonalPlan) {
                    JOptionPane.showMessageDialog(frame,
                            "Plan at index " + index + " is a Personal Plan.",
                            "Plan Type", JOptionPane.INFORMATION_MESSAGE);
                } else if (plan instanceof ProPlan) {
                    JOptionPane.showMessageDialog(frame,
                            "Plan at index " + index + " is a Pro Plan.",
                            "Plan Type", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Plan at index " + index + " is of an unknown type.",
                            "Plan Type", JOptionPane.WARNING_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter a valid integer index.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        
        // ── Buy Prompts ─────────────
        btnBuyPrompts.addActionListener(e -> {
            try {
                // Validate index input
                if (indexTextField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "Please enter index first.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int index = Integer.parseInt(indexTextField.getText().trim());
                if (index < 0 || index >= plans.size()) {
                    JOptionPane.showMessageDialog(frame,
                            "Index out of range. Valid range: 0 to " + (plans.size() - 1) + ".",
                            "Index Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (buyPromptTextField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "Please enter number of prompts to buy.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int additional = Integer.parseInt(buyPromptTextField.getText().trim());
                if (additional <= 0) {
                    JOptionPane.showMessageDialog(frame,
                            "Please enter a number greater than 0.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                AIModel plan = plans.get(index);
                if (plan instanceof PersonalPlan) {
                    PersonalPlan pp = (PersonalPlan) plan;
                    String result = pp.buyPrompts(additional);
                    JOptionPane.showMessageDialog(frame, result, "Buy Prompts", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Plan at index " + index + " is a Pro Plan. Pro Plans have unlimited prompts.",
                            "Plan Type", JOptionPane.WARNING_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter valid numbers only.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // ── Export to File ─────────
        btnExport.addActionListener(e -> {
            if (plans.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No plans to export.", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            JFileChooser fc = new JFileChooser();
            fc.setDialogTitle("Save Plans to File");
            if (fc.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
                java.io.File file = fc.getSelectedFile();
                try (PrintWriter writer = new PrintWriter(file)) {
                    for (int i = 0; i < plans.size(); i++) {
                        AIModel plan = plans.get(i);
                        writer.println("Index          : " + i);
                        writer.println("Model Name     : " + plan.getModelName());
                        writer.println("Price          : NPR " + plan.getPrice() + " per 1 Lakh tokens");
                        writer.println("Parameters     : " + plan.getParameterCount() + " billion");
                        writer.println("Context Window : " + plan.getContextWindow() + " tokens");
                        if (plan instanceof PersonalPlan) {
                            PersonalPlan pp = (PersonalPlan) plan;
                            writer.println("Plan Type      : Personal Plan");
                            writer.println("Prompts Left   : " + pp.getPromptsRemaining());
                        } else if (plan instanceof ProPlan) {
                            ProPlan pro = (ProPlan) plan;
                            writer.println("Plan Type      : Pro Plan");
                            writer.println("Slots Left     : " + pro.getAvailableSlots());
                            writer.println("Team Members   : " +
                                    (pro.getTeamMembers().isEmpty() ? "None"
                                            : String.join(", ", pro.getTeamMembers())));
                        }
                        writer.println("-".repeat(30));
                    }
                    JOptionPane.showMessageDialog(frame,
                            "Plans exported to:\n" + file.getAbsolutePath(),
                            "Export Successful", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Error exporting: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // ── Load From File ────────
        btnLoad.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setDialogTitle("Load Plans from File");
            if (fc.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                java.io.File file = fc.getSelectedFile();
                try (Scanner scanner = new Scanner(file)) {
                    StringBuilder content = new StringBuilder();
                    while (scanner.hasNextLine()) {
                        content.append(scanner.nextLine()).append("\n");
                    }

                    //display inside another frame

                    JFrame loadFrame = new JFrame("Loaded: " + file.getName());
                    loadFrame.setSize(600, 500);
                    loadFrame.setLocationRelativeTo(null);
                    JTextArea  text = new JTextArea(content.toString());
                    text.setEditable(false);
                    loadFrame.add(new JScrollPane(text));
                    loadFrame.setVisible(true);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Error loading file: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        frame.setVisible(true);
    }
}

