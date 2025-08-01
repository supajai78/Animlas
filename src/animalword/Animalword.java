/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package animalword;

import java.util.Scanner;

/**
 *
 * @author 344_10
 */
public class Animalword {

    static int choi = 0;
    static int slect = 0;

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        do {
            System.out.println("==================================");
            System.out.println("========= Animal Planet ==========");
            System.out.println("==================================");
            System.out.println("[1] Cat");
            System.out.println("[2] Fish");
            System.out.println("[3] Bird");
            System.out.println("[4] Exit");
            System.out.print("Enter choies : ");
            choi = scan.nextInt();

            switch (choi) {
                case 1:
                    cta cat = new cta();
                    System.out.print("Enter Name : ");
                    cat.setname(scan.next());
                    System.out.print("Enter spcies : ");
                    cat.setspcies(scan.next());
                    System.out.print("Enter habbitat : ");
                    cat.sethabbitat(scan.next());

                    while (slect < 4) {
                        System.out.print("Enter slection : ");
                        slect = scan.nextInt();
                        if (slect == 1) {
                            cat.intruduce();
                        } else if (slect == 2) {
                            cat.soud();
                        } else if (slect == 3) {
                            cat.move();
                        }
                    }
                    slect = 0;
                    break;

                case 2:

                    Fish fish = new Fish();
                    System.out.print("Enter Name : ");
                    fish.setname(scan.next());
                    System.out.print("Enter spcies : ");
                    fish.setspcies(scan.next());
                    System.out.print("Enter habbitat : ");
                    fish.sethabbitat(scan.next());

                    while (slect < 4) {
                        System.out.print("Enter slection : ");
                        slect = scan.nextInt();
                        if (slect == 1) {
                            fish.intruduce();
                        } else if (slect == 2) {
                            fish.soud();
                        } else if (slect == 3) {
                            fish.move();
                        }
                    }
                    slect = 0;
                    break;

                case 3:
                    Bird bird = new Bird();
                    System.out.print("Enter Name : ");
                    bird.setname(scan.next());
                    System.out.print("Enter spcies : ");
                    bird.setspcies(scan.next());
                    System.out.print("Enter habbitat : ");
                    bird.sethabbitat(scan.next());
                    while (slect < 4) {
                        System.out.print("Enter slection : ");
                        slect = scan.nextInt();
                        if (slect == 1) {
                            bird.intruduce();
                        } else if (slect == 2) {
                            bird.soud();
                        } else if (slect == 3) {
                            bird.move();
                        }
                    }
                    slect = 0;
                    break;
                case 4:
                    Frog frog = new Frog("", "", "");
                    System.out.print("Enter Name : ");
                    frog.setname(scan.next());
                    System.out.print("Enter spcies : ");
                    frog.setspcies(scan.next());
                    System.out.print("Enter habbitat : ");
                    frog.sethabbitat(scan.next());
                    while (slect < 4) {
                        System.out.print("Enter slection : ");
                        slect = scan.nextInt();
                        if (slect == 1) {
                            frog.intruduce();
                        } else if (slect == 2) {
                            frog.soud();
                        } else if (slect == 3) {
                            frog.move();
                        }
                    }
                    slect = 0;
                    break;
            }
        } while (choi < 5);

        Frog frog = new Frog("keroro", "blueFox", "Around");
    }
}
