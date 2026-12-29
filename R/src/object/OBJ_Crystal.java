package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Crystal extends Entity{
    
    public OBJ_Crystal(GamePanel gp) {
        super(gp);
        name = "Crystal";
        up1 = setup("/objects/crystal");
        
    }
}
