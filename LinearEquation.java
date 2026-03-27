package com.mycompany.tugasenkapsulasidijavakelaskom.a;

public class LinearEquation {

    // 1) Atribut private
    private int a, b, c, d, e, f;

    // 2) Constructor kosong
    public LinearEquation() {
        a = b = c = d = e = f = 0;
    }

    // 3) Getter
    public int getA() { return a; }
    public int getB() { return b; }
    public int getC() { return c; }
    public int getD() { return d; }
    public int getE() { return e; }
    public int getF() { return f; }

    // 4) Setter (INI YANG DITAMBAHKAN)
    public void setA(int a) { this.a = a; }
    public void setB(int b) { this.b = b; }
    public void setC(int c) { this.c = c; }
    public void setD(int d) { this.d = d; }
    public void setE(int e) { this.e = e; }
    public void setF(int f) { this.f = f; }

    // 5) Cek apakah bisa diselesaikan
    public boolean isSolvable() {
        return (a * d - b * c) != 0;
    }

    // 6) Hitung X
    public int getX() {
        return (e * d - b * f) / (a * d - b * c);
    }

    // 7) Hitung Y
    public int getY() {
        return (a * f - e * c) / (a * d - b * c);
    }
}