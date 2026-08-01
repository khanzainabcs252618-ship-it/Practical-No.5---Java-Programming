import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JavaApplication14 extends JFrame implements ActionListener {
    JTextField nameField, dobField, emailField, phoneField;
    JTextArea addressArea, summaryArea;
    JComboBox<String> educationBox;
    JRadioButton male, female, other;
    JCheckBox java, python, cpp;
    JButton submit, clear;
    ButtonGroup genderGroup;

    JavaApplication14() {
        setTitle("Student Resume Form");
        setSize(500, 650);
        setLayout(null);
        getContentPane().setBackground(new Color(230, 200, 255));

        JLabel heading = new JLabel("My Resume (S096)");
        heading.setBounds(145, 20, 250, 30);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(new Color(102, 0, 153));
        add(heading);

        JLabel l1 = new JLabel("Full Name");
        l1.setBounds(30, 70, 120, 25);
        add(l1);

        nameField = new JTextField();
        nameField.setBounds(180, 70, 220, 25);
        add(nameField);

        JLabel l2 = new JLabel("Gender");
        l2.setBounds(30, 110, 120, 25);
        add(l2);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");

        male.setBounds(180, 110, 70, 25);
        female.setBounds(250, 110, 80, 25);
        other.setBounds(340, 110, 70, 25);

        male.setBackground(new Color(230, 200, 255));
        female.setBackground(new Color(230, 200, 255));
        other.setBackground(new Color(230, 200, 255));

        genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderGroup.add(other);

        add(male);
        add(female);
        add(other);

        JLabel l3 = new JLabel("Date of Birth (dd/mm/yyyy)");
        l3.setBounds(30, 150, 150, 25);
        add(l3);

        dobField = new JTextField();
        dobField.setBounds(180, 150, 220, 25);
        add(dobField);

        JLabel l4 = new JLabel("Email");
        l4.setBounds(30, 190, 120, 25);
        add(l4);

        emailField = new JTextField();
        emailField.setBounds(180, 190, 220, 25);
        add(emailField);

        JLabel l5 = new JLabel("Phone Number");
        l5.setBounds(30, 230, 120, 25);
        add(l5);

        phoneField = new JTextField();
        phoneField.setBounds(180, 230, 220, 25);
        add(phoneField);

        JLabel l6 = new JLabel("Address");
        l6.setBounds(30, 270, 120, 25);
        add(l6);

        addressArea = new JTextArea();
        JScrollPane sp1 = new JScrollPane(addressArea);
        sp1.setBounds(180, 270, 220, 60);
        add(sp1);

        JLabel l7 = new JLabel("Education");
        l7.setBounds(30, 350, 120, 25);
        add(l7);

        String education[] = {"High School", "Diploma", "Graduate", "Post Graduate"};

        educationBox = new JComboBox<>(education);
        educationBox.setBounds(180, 350, 220, 25);
        add(educationBox);

        JLabel l8 = new JLabel("Skills");
        l8.setBounds(30, 390, 120, 25);
        add(l8);

        java = new JCheckBox("Java");
        python = new JCheckBox("Python");
        cpp = new JCheckBox("C++");

        java.setBounds(180, 390, 70, 25);
        python.setBounds(250, 390, 80, 25);
        cpp.setBounds(340, 390, 70, 25);

        java.setBackground(new Color(230, 200, 255));
        python.setBackground(new Color(230, 200, 255));
        cpp.setBackground(new Color(230, 200, 255));

        add(java);
        add(python);
        add(cpp);

        JLabel l9 = new JLabel("Resume Summary");
        l9.setBounds(30, 430, 140, 25);
        add(l9);

        summaryArea = new JTextArea();
        JScrollPane sp2 = new JScrollPane(summaryArea);
        sp2.setBounds(180, 430, 220, 80);
        add(sp2);

        submit = new JButton("Submit");
        submit.setBounds(80, 540, 140, 35);
        submit.setBackground(new Color(128, 0, 128));
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        clear = new JButton("Clear");
        clear.setBounds(260, 540, 140, 35);
        clear.setBackground(new Color(186, 85, 211));
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == submit) {

            String gender = "";

            if (male.isSelected())
                gender = "Male";
            else if (female.isSelected())
                gender = "Female";
            else if (other.isSelected())
                gender = "Other";

            String skills = "";

            if (java.isSelected())
                skills += "Java ";

            if (python.isSelected())
                skills += "Python ";

            if (cpp.isSelected())
                skills += "C++ ";

            String output = "Resume Submitted Successfully!\n\n";
            output += "Name: " + nameField.getText() + "\n";
            output += "DOB: " + dobField.getText() + "\n";
            output += "Gender: " + gender + "\n";
            output += "Email: " + emailField.getText() + "\n";
            output += "Phone: " + phoneField.getText() + "\n";
            output += "Address: " + addressArea.getText() + "\n";
            output += "Education: " + educationBox.getSelectedItem() + "\n";
            output += "Skills: " + skills + "\n";
            output += "Summary: " + summaryArea.getText();

            JOptionPane.showMessageDialog(this, output, "Resume Submitted", JOptionPane.INFORMATION_MESSAGE);

        } else {

            nameField.setText("");
            dobField.setText("");
            emailField.setText("");
            phoneField.setText("");
            addressArea.setText("");
            summaryArea.setText("");
            educationBox.setSelectedIndex(0);
            genderGroup.clearSelection();
            java.setSelected(false);
            python.setSelected(false);
            cpp.setSelected(false);
        }
    }

   public static void main(String[] args) {
    new JavaApplication14();
}
}
