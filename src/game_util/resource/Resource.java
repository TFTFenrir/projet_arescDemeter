package game_util.resource;

import java.util.Objects;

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

    /** verify if two resources are equals
     * @param o the other object 
     * @return return true if o is a resource with same name
     */
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Resource)) return false;
        Resource other = (Resource) o;
        return this.getName().equals(other.getName());
    }
<<<<<<< HEAD
    /**
     * give a string representation of the resource
     */
    public String toString(){
        return "La ressource est " + this.getName() + ".";
    }
=======
>>>>>>> 632ab8083c68808f167c88339405d0687fd5baa8

}
