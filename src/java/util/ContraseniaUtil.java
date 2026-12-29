/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author JEFERSON
 */
public class ContraseniaUtil {

    private static final int FACTOR_TRABAJO = 12;

    private ContraseniaUtil() {
    }

    public static String generarHash(String contrasenia) {

        return BCrypt.hashpw(contrasenia, BCrypt.gensalt(FACTOR_TRABAJO));

    }

    public static boolean verificarContrasenia(String contrasenia, String hash) {
        if (contrasenia == null || contrasenia.isEmpty()) {
            return false;
        }
        return (BCrypt.checkpw(contrasenia, hash));

    }
}
