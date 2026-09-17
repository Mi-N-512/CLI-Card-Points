/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Contributor
 */
public class Cards {

    private String name;
    private String type;
    private int basic;
    private int special;
    private int leader;
    private int unique;

    private static final int lightfactor = 3;
    private static final double darkfactor = 2.5;

    public Cards(String na, String ty, int bas, int spe, int lea, int uni) {
        name = na;
        type = ty;
        basic = bas;
        special = spe;
        leader = lea;
        unique = uni;
        //constuctor allows to use variables
    }

    public String getName() {
        return name;
        //getter retrives variable assesor
    }

    public boolean checklight(){
        boolean temp;
        if (type.substring(0,6) == "Light") {
            temp = true;
        } else {
            temp = false;
        }
        return temp;
    }
    
    public double calcPoints(){
        double temp;
       
        if (checklight() ==true) {
            temp= (basic + special + leader + unique)*lightfactor;
        }else{
             temp= (basic + special + leader + unique)*darkfactor;
        }
        return temp;
    }
    
    public String getNameTypePoints(){
        String temp = calcPoints() + name;
        return temp;
    }

    @Override
    public String toString() {
        String temp="";
        if (checklight() == true) {
            temp= "Lightfactor" +lightfactor ;
        } else {
             temp= "Darkfactor" +darkfactor ;
        }
        return "\n"+ "Cards{" + "name=" + name + ", type=" + type + ", basic=" + basic + ", special=" + special + ", leader=" + leader + ", unique=" + unique + temp + '}';
    }

    public void setName(String name) {
        this.name = name;
    }
    
    
    
    
}
