/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.TCSWpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author shtven
 */
public class SingletonSample {
    
    private SingletonSample(){
        
    }
    
    public static void principal(){
        Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "Metodo");
    }
    
    static {
        Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "bloque");
    }
}
