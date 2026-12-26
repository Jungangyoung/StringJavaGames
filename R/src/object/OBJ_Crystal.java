package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;

public class OBJ_Crystal extends SuperObject{
    GamePanel gp;
    public OBJ_Crystal(GamePanel gp) {

        name = "Crystal";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/resources/img/objects/crystal.png"));
            uTool.scaleImage(image, gp.tileSize, gp.tileSize);
        }catch(IOException e) {
            e.printStackTrace();
        }
    }
}
