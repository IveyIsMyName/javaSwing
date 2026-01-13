import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

void main() {
    JFrame frame = new JFrame("Random numbers generator");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLayout(new FlowLayout());

    JButton generateButton = new JButton("Generate");
    JLabel resultLabel = new JLabel("Click me");

    generateButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            int randomNumber = (int) (Math.random() * 100) + 1;
            resultLabel.setText("Number: " + randomNumber);
        }
    });

    frame.add(generateButton);
    frame.add(resultLabel);
    frame.setSize(300, 100);
    frame.setVisible(true);

    //---------------------------------------------------------//

    JFrame formFrame = new JFrame("Registration");
    formFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    formFrame.setLayout(new FlowLayout());

    JLabel nameLabel = new JLabel("Name: ");
    JTextField nameField = new JTextField(10);

    JLabel ageLabel = new JLabel("Age: ");
    JTextField ageField = new JTextField(10);

    JButton submitButton = new JButton("Submit");
    JLabel showLabel = new JLabel("");

    submitButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText().trim();
            String ageText = ageField.getText().trim();

            if (name.isEmpty()) {
                resultLabel.setText("Enter name");
                return;
            }

            if (ageText.isEmpty()) {
                showLabel.setText("Enter age");
                return;
            }

            int age;
            try {
                age = Integer.parseInt(ageText);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Age must be a number");
                return;
            }

            if(age < 0){
                resultLabel.setText("Age can't be less than 0");
                return;
            }

            resultLabel.setText("User: " + name + ", age: " + age);
        }
    });

    frame.add(nameLabel);
    frame.add(nameField);
    frame.add(ageLabel);
    frame.add(ageField);
    frame.add(submitButton);
    frame.add(resultLabel);

    frame.setSize(300, 150);
    frame.setVisible(true);
}
