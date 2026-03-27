//Buat Class dengan nama LinearEquation untuk 2 * 2 sistem linear equations, dengan persamaan berikut : 
//Class berisikan: 
//1)	Atribut private a, b, c, d, e, dan f. 
//2)	Constructor tanpa argumen (kosong) untuk a, b, c, d, e, dan f. 
//3)	Enam method get untuk a, b, c, d, e, dan f. 
//4)	Method isSolvable() mengembalikan nilai true jika ad - bc tidak sama dengan 0. 
//5)	Methods getX() and getY() mengembalikasi solusi untuk persamaan x dan y. Tulis program pengujian yang meminta pengguna untuk memasukkan a, b, c, d, e, dan f dan menampilkan hasilnya. Jika ad - bc adalah 0, keluarkan pesan bahwa “Persamaan tidak memiliki solusi”. 


package com.mycompany.tugasenkapsulasidijavakelaskom.a;

import java.util.Scanner;

public class TugasEnkapsulasidiJavaKelasKOM4A {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Masukkan a, b, c, d, e, f: ");
            int a = input.nextInt();
            int b = input.nextInt();
            int c = input.nextInt();
            int d = input.nextInt();
            int e = input.nextInt();
            int f = input.nextInt();
            
            LinearEquation eq = new LinearEquation();

            eq.setA(a);
            eq.setB(b);
            eq.setC(c);
            eq.setD(d);
            eq.setE(e);
            eq.setF(f);

            System.out.println(eq.getA());
            System.out.println(eq.getB());
            System.out.println(eq.getC());
            System.out.println(eq.getD());
            System.out.println(eq.getE());
            System.out.println(eq.getF());
            
            if (eq.isSolvable()) {
                System.out.println("x = " + eq.getX());
                System.out.println("y = " + eq.getY());
            } else {
                System.out.println("Persamaan tidak memiliki solusi");
            }
        }
    }
}

