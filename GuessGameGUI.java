import javax.swiGuessGameGUIng.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

class  GuessGameGU extends JFrame implements ActionListener {

    JLabel label;
    JTextField field;
    JButton button;
    JLabel result;

    int number;

    GuessGameGUI() {
        Random r = new Random();
        number = r.nextInt(100) + 1;

        setTitle("Number Guess Game");
        setSize(350, 200);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        label = new JLabel("Guess number (1-100): ");
        field = new JTextField(10);
        button = new JButton("Check");
        result = new JLabel("");

        button.addActionListener(this);

        add(label);
        add(field);
        add(button);
        add(result);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int guess = Integer.parseInt(field.getText());

        if (guess == number) {
            result.setText("Correct! You win 🎉");
        } else if (guess < number) {
            result.setText("Too Low");
        } else {
            result.setText("Too High");
        }
    }

    public static void main(String[] args) {
        new GuessGameGUI();
    }
}
