import javax.swing.text.Position;
import util.*;
public abstract class Tile {
    
    protected Resource resource;
    protected Player owner;
    protected Building building;

    public Tile(Resource resource){
        this.resource = resource;
        this.owner = owner;
        this.building = building;
    }

    public Resource getResource(){
        return this.resource;
    }

    public Player getOwner(){
        return this.owner;
    }

    public Building getBuilding(){
        return this.building;
    }

    public void setOwner(Player p){
        this.owner = p; 
    }
    
    public abstract void harvest();
    public abstract String displayTile();
    public abstract void build(Building building);
    
}
