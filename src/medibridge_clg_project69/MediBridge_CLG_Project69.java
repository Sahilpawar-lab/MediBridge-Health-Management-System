/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medibridge_clg_project69;

/**
 *
 * @author SAHIL PAWAR
 */
public class MediBridge_CLG_Project69 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.setProperty("javax.net.ssl.trustStoreType", "WINDOWS-ROOT");
        HomePage h=new HomePage();
        h.setSize(1090,750);
        h.setResizable(false);
        h.setVisible(true);
    }
    
}
