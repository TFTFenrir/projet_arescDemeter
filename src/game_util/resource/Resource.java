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

    /**
     * give us the name of the resource
     * @return the name of the resource
     */
    public String getName(){
        return this.name;
    }

    

}
