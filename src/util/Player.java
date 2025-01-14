package util;

import java.util.*;
import util.Resource.*;

public class Player{

    private String name;
    private Map<Resource, int> resources;

    public Player(String name){
        this.name = name;
        this.allResources = new HashMap<Resource, int>();
    }

    public String getName(){
        return this.name;
    }

    public String toString(){
        return "Le joueur " + this.name + "possède " + this.allResources + " ressources.";
    }
    



}