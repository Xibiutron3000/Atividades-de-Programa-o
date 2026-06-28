/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controle;

import java.util.ArrayList;
import java.util.Collections;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JTextField;
import modelo.Professor;

/**
 *
 * @author muril
 */
public class ControladorProfessor {
    JTextField jTextFieldId, jTextFieldNome, jTextFieldCurso, jTextFieldMateria, jTextFieldTurno, jTextFieldEmail;
    JList<String> jList1;
    ArrayList<Professor> listaProfessor = new ArrayList<>();
    DefaultListModel defaultListModel = new DefaultListModel();

    public ControladorProfessor(JTextField jTextFieldId, JTextField jTextFieldNome, JTextField jTextFieldCurso, JTextField jTextFieldMateria, JTextField jTextFieldTurno, JTextField jTextFieldEmail, JList<String> jList1) {
        this.jTextFieldId = jTextFieldId;
        this.jTextFieldNome = jTextFieldNome;
        this.jTextFieldCurso = jTextFieldCurso;
        this.jTextFieldMateria = jTextFieldMateria;
        this.jTextFieldTurno = jTextFieldTurno;
        this.jTextFieldEmail = jTextFieldEmail;
        this.jList1 = jList1;
    }
    
    public void salvar() {
        int id = Integer.parseInt(jTextFieldId.getText());
        String curso = jTextFieldCurso.getText();
        String materia = jTextFieldMateria.getText();
        String nome = jTextFieldNome.getText();
        String email = jTextFieldEmail.getText();
        String turno = jTextFieldTurno.getText();
        
        Professor professor = new Professor(id, nome, curso, email, materia, turno);
        listaProfessor.add(professor);
        carregarLista();
    }
    
    public void carregarLista(){
        defaultListModel = new DefaultListModel();
        ArrayList<String> p = new ArrayList<>();
        for (Professor professorP : listaProfessor){
            p.add(professorP.getNome() + " - " + professorP.getId());
        }
        Collections.sort(p);
        defaultListModel.addAll(p);
        jList1.setModel(defaultListModel);
    }
    
    public void remover(){
        int index = jList1.getSelectedIndex();
        if (index != -1) {
            listaProfessor.remove(index);
            carregarLista();
        }
    }
    
    public void editar(){
        int index = jList1.getSelectedIndex();
        if (index != -1){
            Professor professor = listaProfessor.get(index);
            professor.setId(Integer.parseInt(jTextFieldId.getText()));
            professor.setNome(jTextFieldNome.getText());
            professor.setCurso(jTextFieldCurso.getText());
            professor.setEmail(jTextFieldEmail.getText());
            professor.setMateria(jTextFieldMateria.getText());
            professor.setTurno(jTextFieldTurno.getText());
            carregarLista();
        }
    }
}
