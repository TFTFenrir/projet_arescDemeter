package game_util.building;

import java.util.HashMap;
import game_util.*;


public class Farm extends Building {

    public Farm() {
        super(1, 1, "Farm");
    }
    
    public void Evolve() {
        this.size += 1;
        this.multiplicatorResource += 1;
    }

}
