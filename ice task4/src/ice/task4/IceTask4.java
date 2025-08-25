/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ice.task4;
import java.util.Scanner;
import java.util.InputMismatchException;
/**
 *
 * @author 43324
 */
public class IceTask4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        try{ 
            System.out.print("Enter your age:");
            int age = input.nextInt();
            
            if (age <= 0){
        throw new IllegalArgumentException("Age cannot be negative.");
            }
            if (age >= 18 ){
                System.out.println("You are eligible to register");
            
            
            }else{
            System.out.println("Your are too young to register");
            }
        }catch(InputMismatchException e){
            System.out.println("Invalid input . please enter a number");
            
        }catch(IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
    
        }  
    input.close();
    }
    }
    
    

