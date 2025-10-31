import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTac {
    boolean Xstarts = true ;// x

    public TicTac() {
        JFrame frame = new JFrame("TicTac");
        frame.setSize(400,400);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(3,3));
        frame.setResizable(false);
        boolean remis = false;

        JButton[][] buttons = new JButton[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton();
                frame.add(buttons[i][j]);

                buttons[i][j].addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        JButton button = (JButton) e.getSource();
                        if (button.getText().equals("")) {
                            button.setText(Xstarts ? "X" : "O");
                            if (check(buttons)) {
                                Dialog(frame,"X",buttons, false);
                            } else if (fullboard(buttons)){
                                Dialog(frame,"0",buttons,true);

                            }
                            Xstarts = !Xstarts;
                        }
                    }
                });


            }
            
        }


        frame.setVisible(true);


    }

    public boolean check(JButton[][] buttons){

        for (int i = 0; i < 3; i++) {
            if (!buttons[i][0].getText().equals("") &&
                    buttons[i][0].getText().equals(buttons[i][1].getText()) &&
                    buttons[i][0].getText().equals(buttons[i][2].getText())){
                return true;
            }
        }
        for (int i = 0; i < 3; i++) {
            if (!buttons[0][i].getText().equals("") &&
                    buttons[0][i].getText().equals(buttons[1][i].getText()) &&
                    buttons[0][i].getText().equals(buttons[2][i].getText())){
                return true;
            }
        }

        if (!buttons[0][0].getText().equals("") &&
                buttons[0][0].getText().equals(buttons[1][1].getText()) &&
                buttons[0][0].getText().equals(buttons[2][2].getText())) {
            return true;
        }

        if (!buttons[0][2].getText().equals("") &&
                buttons[0][2].getText().equals(buttons[1][1].getText()) &&
                buttons[0][2].getText().equals(buttons[2][0].getText())) {
            return true;
        }


        return false;
    }

    public  void resetBoard(JButton[][] buttons){
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");

            }

        }
        Xstarts = true;
    }

    public  void Dialog(JFrame frame, String winner, JButton[][] buttons, boolean remis){

        JDialog dialog = new JDialog(frame, "END", true);
        dialog.setSize(300,150);
        dialog.setLayout(new BorderLayout());

        if (remis){
            JLabel label = new JLabel("DRAW");
            label.setHorizontalAlignment(SwingConstants.HORIZONTAL);
            dialog.add(label, BorderLayout.CENTER);
        } else {

            JLabel label = new JLabel("Player " + winner + " WON! What would u like to do next?");
            label.setHorizontalAlignment(SwingConstants.HORIZONTAL);
            dialog.add(label, BorderLayout.CENTER);
        }

        JPanel panel = new JPanel();
        JButton play = new JButton("Play Again");
        JButton exit = new JButton("Quit");

        panel.add(play);
        panel.add(exit);
        dialog.add(panel,BorderLayout.SOUTH);

        play.addActionListener(e -> {
            resetBoard(buttons);
            dialog.dispose();
        });

        exit.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(dialog, "For sure u wanna leave?", "Confirm", JOptionPane.YES_NO_OPTION);


            if (confirm == JOptionPane.YES_OPTION){
                System.exit(0);
            }
        });

        dialog.setLocationRelativeTo(frame);
        dialog.setVisible(true);

    }

    public boolean fullboard(JButton[][] buttons){
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (buttons[i][j].getText().equals("")){
                    return false;
                }

            }

        }
        return true;
    }

}
