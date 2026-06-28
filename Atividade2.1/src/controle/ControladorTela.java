/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controle;

import java.awt.Dimension;
import javax.swing.JDesktopPane;
import view.TelaLegal;
import view.TelaProfessor;

/**
 *
 * @author muril
 */
public class ControladorTela {
    JDesktopPane jDesktop;
    
    public void abrirTela(){
        jDesktop.removeAll();
        jDesktop.updateUI();
        Dimension resolucao = jDesktop.getSize();
        TelaLegal tela1 = new TelaLegal();
        tela1.setSize(resolucao);
        tela1.setLocation(0, 0);
        jDesktop.add(tela1);
        tela1.setVisible(true);
    }

    public ControladorTela(JDesktopPane jDesktop) {
        this.jDesktop = jDesktop;
    }
    
    public void abrirTela2(){
        jDesktop.removeAll();
        jDesktop.updateUI();
        Dimension resolucao = jDesktop.getSize();
        TelaProfessor tela1 = new TelaProfessor();
        tela1.setSize(resolucao);
        tela1.setLocation(0, 0);
        jDesktop.add(tela1);
        tela1.setVisible(true);
    }
    

}
    