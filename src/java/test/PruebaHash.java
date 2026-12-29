/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import util.ContraseniaUtil;

/**
 *
 * @author JEFERSON
 */
public class PruebaHash {
    public static void main(String[] args) {
        String contrasenia1 = "1234";
        String contrasenia2 = "1234";
        String hash = ContraseniaUtil.generarHash(contrasenia1);
        String hash2 = ContraseniaUtil.generarHash(contrasenia2);
        
        
        System.out.println("hashhh: "+hash);
        System.out.println("hashhh 2: "+hash2);
        
        if (ContraseniaUtil.verificarContrasenia(contrasenia1, hash2)) {
            System.out.println("correcto");
        }else{
            System.out.println("incorrecto ");
        }
    }
}
