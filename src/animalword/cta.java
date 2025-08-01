/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animalword;

/**
 *
 * @author 344_10
 */
public class cta {

    private String name, spcies, habbitat;

    public void setname(String paraname) {
        this.name = paraname;
    }

    public void setspcies(String paraspcies) {
        this.spcies = paraspcies;
    }

    public void sethabbitat(String parahabbitat) {
        this.habbitat = parahabbitat;
    }

    public String getName() {
        return this.name;
    }

    public String getspcies() {
        return this.spcies;
    }

    public String gethabbitat() {
        return this.habbitat;
    }

    public void soud() {
        System.out.println("Meoww");

    }

    public void move() {
        System.out.println("Walk...");
    }
    public void intruduce(){
        System.out.println("Hello !");
        System.out.println("myname's "+this.name+ "\n my species is " +this.spcies+ "\n i live in "+this.habbitat);
        
    }
}
