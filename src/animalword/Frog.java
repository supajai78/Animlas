/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animalword;

/**
 *
 * @author 344_10
 */
public class Frog extends cta{
    public  Frog (String paraname,String paraspcies,String parahabbitat) {
        setname(paraname);
        setspcies(paraspcies);
        sethabbitat(parahabbitat);
        
    }
    
     @Override
    public void soud() {
        System.out.println("keroro");

    }
    @Override
    public void move() {
        System.out.println("walk");
        System.out.println("Jump");
        
    }
    
}
