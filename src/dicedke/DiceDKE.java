/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dicedke;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author Contributor
 */
public class DiceDKE {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int di1=0, di2=0,di3=0,count6=0;
        String uni="", user="";
        int loop=0;
        
        
     do{
         uni="";
   do{     loop++;
     
   di1=(int )(Math.random()*6+1) ;  
          di2=(int )(Math.random()*6+1) ;
          di3=(int )(Math.random()*6+1) ;
         
          if((di1!=di2)&(di1!=di3)&(di2!=di3)){
            uni="Y";
         }
        
          System.out.println("Dice 1: "+di1+"\tDice 2: "+di2+"\tDice 3: "+di3+"\n ");
         
          if(di1==6){
             count6++;
         }
         if(di2==6){
             count6++;
         }
         if(di3==6){
             count6++;}

     }while(!uni.equalsIgnoreCase("Y"));
           System.out.println("It ran for "+loop+" times before all were unique");
           loop=0;
     user=  JOptionPane.showInputDialog("Is there another user");
         
     }while(user.equalsIgnoreCase("Y"));
        
        
        System.out.println("There were a total of "+count6+" sixes");
        
      
        
        
    }
     
    }
    

