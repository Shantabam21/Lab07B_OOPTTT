import javax.swing.*;
import java.awt.*;

public class TTTTile extends JButton {

    private int row;
    private int col;
    private String state;

    public TTTTile(int row, int col, String state) {
        super();
        this.row = row;
        this.col = col;
        this.state = state;
        setFont(new Font("Arial", Font.BOLD, 60));
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }


}
