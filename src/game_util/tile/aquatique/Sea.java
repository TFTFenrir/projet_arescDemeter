package game_util.tile.aquatique;

/**
 * class to represent a sea tile
 */
public class Sea extends Aquatique{
    
    /**
     * constructor of the class
     */
    public Sea(){
        super(null,"Sea");
    }  
    
    /**
     * harvest the resources on the tile
     */
    public void harvest() {
        throw new UnsupportedOperationException("Harvesting is not allowed on a sea tile.");
    }
    
}
