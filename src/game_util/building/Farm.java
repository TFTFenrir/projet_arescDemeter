package game_util.building;

import java.util.HashMap;
import game_util.*;

/**
 * class that represent a farm
 */
public class Farm extends Building {

    /**
     * The constructor of the class Farm
     */
    public Farm() {
        super(1, 1, "Farm");
    }
    
    public void evoluteToExploitation() {
        this.size += 1;
        this.multiplicatorResource += 1;
    }

}
