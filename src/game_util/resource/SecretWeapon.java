package game_util.resource;

/**
 * class to represent a secret weapon
 */
public class SecretWeapon extends Resource {
    
    /**
     * constructor of the class
     */
    public SecretWeapon(){
        super("SecretWeapon");
    }
    @Override
    public boolean equals(Object obj) {
        return obj instanceof SecretWeapon;
    }

    @Override
    public int hashCode() {
        return getClass().getName().hashCode();
    }
}
