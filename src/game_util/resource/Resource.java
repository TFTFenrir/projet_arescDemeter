package game_util.resource;

import java.util.Objects;

/**
 * Class to represent a resource in the game
 */
public class Resource {
    
    protected String name;

    public Resource(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Resource resource = (Resource) obj;
        return Objects.equals(name, resource.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
    
    @Override
    public String toString() {
        return "Resource{name='" + name + "'}";
    }
}