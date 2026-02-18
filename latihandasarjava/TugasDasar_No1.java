/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.latihandasarjava;

/**
 *
 * @author sasa
 */

import java.util.Scanner;

public class TugasDasar_No1 {
    public static void main(String[] args) {
      Scanner pecahan = new Scanner(System.in);
      
      System.out.println("Masukkan Pecahan ke-1, Pecahan ke-2, dan Pecahan ke-3 (gunakan titik/koma):");
      
      double pecahan1 = pecahan.nextDouble();
      double pecahan2 = pecahan.nextDouble();
      double pecahan3 = pecahan.nextDouble();
      
      System.out.println(" ");
      System.out.println("Hasil Operasi");
      System.out.println("Penjumlahan: " + (pecahan1 + pecahan2 + pecahan3));
      System.out.println("Pengurangan: " + (pecahan1 - pecahan2 - pecahan3));
      System.out.println("Perkalian: " + (pecahan1 * pecahan2 * pecahan3));
      System.out.println("Pembagian: " + (pecahan1 / pecahan2 / pecahan3));
    }
}