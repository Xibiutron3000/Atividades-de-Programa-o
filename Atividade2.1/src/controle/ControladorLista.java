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
import modelo.Pessoa;

/**
 *
 * @author muril
 */
public class ControladorLista {
    JTextField jTextFieldId, jTextFieldNome, jTextFieldIdade, jTextFieldEmail, jTextFieldCpf, jTextFieldTelefone;
    JList<String> jList1;
    
    ArrayList<Pessoa> listaPessoa = new ArrayList<>();
    
    DefaultListModel defaultListModel = new DefaultListModel();

    public ControladorLista(JTextField jTextFieldId, JTextField jTextFieldIdNome, JTextField jTextFieldIdIdade, JTextField jTextFieldEmail, JTextField jTextFieldIdCpf, JTextField jTextFieldIdTelefone, JList<String> jList1) {
        this.jTextFieldId = jTextFieldId;
        this.jTextFieldNome = jTextFieldIdNome;
        this.jTextFieldIdade = jTextFieldIdIdade;
        this.jTextFieldEmail = jTextFieldEmail;
        this.jTextFieldCpf = jTextFieldIdCpf;
        this.jTextFieldTelefone = jTextFieldIdTelefone;
        this.jList1 = jList1;
    }
    
    public void salvar(){
        int id = Integer.parseInt(jTextFieldId.getText());
        String cpf = jTextFieldCpf.getText();
        String telefone = jTextFieldTelefone.getText();
        String nome = jTextFieldNome.getText();
        String email = jTextFieldEmail.getText();
        int idade = Integer.parseInt(jTextFieldIdade.getText());
        
        Pessoa pessoa = new Pessoa(id, idade, nome, email, cpf, telefone);
        listaPessoa.add(pessoa);
        carregarLista();
    }
    
    public void carregarLista(){
        defaultListModel = new DefaultListModel();
        ArrayList<String> p = new ArrayList<>();
        for (Pessoa pessoaP : listaPessoa){
            p.add(pessoaP.getNome() + " - " + pessoaP.getId());
        }
        Collections.sort(p);
        defaultListModel.addAll(p);
        jList1.setModel(defaultListModel);
        
    }
    public void remover(){
        int index = jList1.getSelectedIndex();
        if (index != -1) {
            listaPessoa.remove(index);
            carregarLista();
        }
    }
    
    public void editar(){
        int index = jList1.getSelectedIndex();
        if (index != -1){
            Pessoa pessoa = listaPessoa.get(index);
            pessoa.setId(Integer.parseInt(jTextFieldId.getText()));
            pessoa.setNome(jTextFieldNome.getText());
            pessoa.setIdade(Integer.parseInt(jTextFieldIdade.getText()));
            pessoa.setEmail(jTextFieldEmail.getText());
            pessoa.setCpf(jTextFieldCpf.getText());
            pessoa.setTelefone(jTextFieldTelefone.getText());
            carregarLista();
        }
    }
}
