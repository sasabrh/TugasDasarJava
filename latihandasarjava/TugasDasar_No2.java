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

public class TugasDasar_No2 {
    public static void main(String[] args) {
    Scanner kelas = new Scanner(System.in);
    
    System.out.print("Berapa Ranking Anda? : ");
    int rank = kelas.nextInt();
    System.out.print("Apakah Anda Naik Kelas? (True/False) : ");
    boolean naikKelas = kelas.nextBoolean();
    
    boolean hadiah = rank == 1 && naikKelas;
    System.out.println("Dapat Hadiah: " + hadiah);
    }
}
