public class Tile {
    
    protected Resource resource;
    protected Building building;
    protected Player owner;

    public Tile(Resource resource){
        this.resource = resource;
        this.building = None;
        this.owner = None;
    }

    public Resource getResource(){
        return this.resource;
    }

    public Position getBuilding(){
        return this.building;
    }

    public Player getOwner(){
        return this.owner;
    }

    public void harvest(){
        return this.
    }

}
