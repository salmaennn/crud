/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package crudswingapp;

import com.sun.jdi.connect.spi.Connection;
import crudapp.Database;

/**
 *
 * @author T470s
 */
public class CRUDSwingApp {

   // Test simple dans main
public static void main(String[] args) {
    Connection conn = (Connection) Database.getConnection();
    if (conn != null) {
        System.out.println("Connexion réussie !");
    } else {
        System.out.println("Échec de connexion");
    }
}
}
