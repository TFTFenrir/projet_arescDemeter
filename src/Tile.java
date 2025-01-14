
import javax.swing.text.Position;

public class Tile {
    
    protected Resource resource;
    protected Position pos;
    protected Player owner;

    public Tile(Resource resource, Position pos, Player owner){
        this.resource = resource;
        this.pos = pos;
        this.owner = owner;
    }

    public Resource getResource(){
        return this.resource;
    }

    public Position getPosition(){
        return this.pos;
    }

    public Player getOwner(){
        return this.owner;
    }
    

}
