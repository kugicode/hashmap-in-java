/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package morepracc;
import java.util.HashMap;

/**
 *
 * @author anzoh
 */
public class Morepracc {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // 1. Create a HashMap that maps String to Integer
        HashMap<String, Integer> map = new HashMap<>();
        
        //add key value pairs!
        map.put("apple", 3);
        map.put("orange", 2);
        map.put("banana", 5);
        
        System.out.println(map);
        //update value
        map.put("apple", 4);
        System.out.println(map);
        
        //retrieve a value!
        int appleCount = map.get("apple");
        System.out.println("Apple count: " + appleCount);
        
        //Check if a key exists
        int bananaCount = map.get("banana");
        if(map.containsKey("banana")){
        System.out.println("Banana count: " + bananaCount);
        }
        // Remove a key-value pair
        map.remove("orange");
        System.out.println(map);
        
         // Loop through all key-value pairs
         for (String key : map.keySet()) {
         int value = map.get(key);
         System.out.println(key + ": " + value);
         }
         
         int grapeCount = map.getOrDefault("grape", 0);
         System.out.println("Grape count: " + grapeCount);
         
        
    }
    
}
