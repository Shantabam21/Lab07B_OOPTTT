import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TTTGUI extends JFrame {
    JPanel mainPanel;
    JPanel gridPanel;
    JPanel quitButtonPnl;

    TTTTile[][] tiles = new TTTTile[3][3];
    Game game = new Game(tiles);


    JButton quitButton = new JButton("Quit");

    public TTTGUI() {



        setTitle("Tic Tac Toe");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        createGridPanel();
        createQuitButtonPnl();

        add(mainPanel);
        setVisible(true);
    }

    public void createGridPanel() {
        gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(3,3));
        gridPanel.setPreferredSize(new Dimension(300,300));
        tileListener listener = new tileListener();
        for( int row = 0; row < 3; row++)
            for(int col= 0; col < 3; col++)
            {
                tiles[row][col] = new TTTTile(row, col, "");
                tiles[row][col].addActionListener(listener);
                gridPanel.add(tiles[row][col]);

            }
        mainPanel.add(gridPanel, BorderLayout.CENTER);
    }

    public void createQuitButtonPnl() {
        quitButtonPnl = new JPanel();
        quitButton.addActionListener((ActionEvent ae) -> System.exit(0));

        quitButtonPnl.add(quitButton);
        mainPanel.add(quitButtonPnl, BorderLayout.SOUTH);
    }

    class tileListener implements ActionListener {
        public void  actionPerformed(ActionEvent e) {
            TTTTile tile = (TTTTile) e.getSource();
            String player = game.getCurrPlayer();
            game.handleMove(tile.getRow(), tile.getCol(), player);


        }
    }
    public static void main(String[] args) {
        new TTTGUI();
    }
}
