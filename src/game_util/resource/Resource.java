package game_util.resource;

/**
 * Class to represent a resource in the game
 */
public class Resource{
    
    /**
     * attribute of the class Resource
     */
    protected String name;

    /**
     * Constructor of the class Resource
     * @param name the name of the resource
     */
    public Resource(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        return this.getClass() == obj.getClass();
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode();
    }
    
}
