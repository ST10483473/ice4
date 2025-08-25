/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package learning;
import java.util.Scanner;
/**
 *
 * @author 43324
 */
public class Learning {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String pet=("daid");
        int num= 23;
        int count=0;
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter 1 or 2: ");
        String input = scanner.nextLine();
       
       
       
       
       while(count < 3 )
  if(input.equals("1")){
      System.out.println(pet);
      } else if( input.equals("2")) {
     System.out.println(num);
      }else{
          System.out.println("no option found ");
      }
  
  
       
           
       }
       
        
    
    
            
    }
    

