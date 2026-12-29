/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import beans.Usuario;
import daos.UsuarioDao;
import java.sql.SQLException;

/**
 *
 * @author JEFERSON
 */
public class CrearUsuarioTest {
    public static void main(String[] args) throws SQLException {
        UsuarioDao dao = new UsuarioDao();
        
        if (dao.insertarPrueba(new Usuario("prueba","$2a$12$X/ZLp6yybHbxtvH3FBV.EOu3iC6ZpkaPGbeIr.TcCNtqfmVwG99hG"))) {
             System.out.println("insertado");
        }

        
        
       
                
    }
}
