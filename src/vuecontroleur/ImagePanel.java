package vuecontroleur;

import java.awt.*;
import javax.swing.*;

public class ImagePanel extends JPanel {
    private Image imgBackground;
    private Image imgAcc;
    private Image imgFront;
    private int texte;
    private Image imgObstacle;
    private Image imgAtt;

    public void setBackground(Image _imgBackground) {
        imgBackground = _imgBackground;
    }
    
    public void setCaseAcc(Image _imgAcc) {
        imgAcc = _imgAcc;
    }

    public void setCaseAtt(Image _imgAtt) {
        imgAtt = _imgAtt;
    }
    
    public void setTexte(int nbUnit){
        texte = nbUnit;
    } 

    public Image getImageBackground() {
        return imgBackground;
    }

    public void setFront(Image _imgFront) {
        imgFront = _imgFront;
    }

    public void setObstacle(Image _imgObstacle) {
        imgObstacle = _imgObstacle;
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // cadre
        g.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 1, 1);

        if (imgBackground != null) {

            g.drawImage(imgBackground, 2, 2, getWidth()-4, getHeight()-4, this);
        }

        if (imgFront != null) {
            g.drawImage(imgFront, 10, 10, (int) (getWidth()*0.5), (int) (getHeight()*0.5), this);
        }

        if (imgAcc != null) {
            g.drawImage(imgAcc, 10, 10, (int) (getWidth()*0.5), (int) (getHeight()*0.5), this);
        }
        if (imgAtt != null) {
            g.drawImage(imgAtt, 10, 10, (int) (getWidth()*0.5), (int) (getHeight()*0.5), this);
        }

        if (imgObstacle != null) {
            g.drawImage(imgObstacle, 8, 8, (int) (getWidth()*0.9), (int) (getHeight()*0.9), this);
        }
        
        if(texte > 1){
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 22));
            g.drawString(Integer.toString(texte), 80, 90);
        }

    }
}
