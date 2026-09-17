
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Contributor
 */
public class ClassArray {
    
   private Cards[] cArr = new Cards[20];
    private int size =0;//size tells cArr what postirion i n array to put values and after the while loop is run size is an indication of how many values are in the array
    public ClassArray(){
        try {
            Scanner sc = new Scanner(new FileReader("Cards.txt"));
        while(sc.hasNext()){
            String line=sc.nextLine();
                String[] fc = line.split(";");
                cArr[size]= new Cards(fc[0],fc[1],Integer.parseInt(fc[2]),Integer.parseInt(fc[3]),Integer.parseInt(fc[4]),Integer.parseInt(fc[5]));
                size++;
        }
        
        sc.close();
        
        } catch (FileNotFoundException ex) {
            Logger.getLogger(ClassArray.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public String tostring(){
        String temp = "";
        for (int i = 0; i < size; i++) {
            temp = temp + cArr[i].toString() + "\n" ;
        }
        return temp;
    }
    
    
    
    public void insert (String joe,String joe1,int joe3,int joe4,int joe5,int joe6){
        for (int i = size-1 ; i > 0; i--) {
            cArr[i+1]= cArr[i];
        }
        cArr[0] = new Cards(joe,joe1,joe3,joe4,joe5, joe6);
    }

    public int getSize() {
        return size;
    }
    
    
    
}
