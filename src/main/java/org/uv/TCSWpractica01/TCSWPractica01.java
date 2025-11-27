/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.uv.TCSWpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author shtven
 */
public class TCSWPractica01 {
    
    
    public static void main(String[] args) {
        
        ConexionDB con = ConexionDB.getInstance();
      
        String sql = "INSERT INTO users (username) VALUES ('gael')";
        
        boolean estado = con.excecute(sql);
        
        if(estado){
            Logger.getLogger(TCSWPractica01.class.getName()).log(Level.INFO, "Se guardó");
        }else{
            Logger.getLogger(TCSWPractica01.class.getName()).log(Level.INFO, "No se guardó");
        }
        
    }
}
