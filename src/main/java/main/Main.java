package main;

import model.Aluno;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        Aluno trill = new Aluno();
        trill.setNome(JOptionPane.showInputDialog("Digite o nome do aluno:"));
        trill.setNota1(Double.parseDouble(JOptionPane.showInputDialog("Nota 1:")));
        trill.setNota2(Double.parseDouble(JOptionPane.showInputDialog("Nota 2:")));
        trill.setNota3(Double.parseDouble(JOptionPane.showInputDialog("Nota 3:")));
        JOptionPane.showMessageDialog(null, "Nome: " + trill.getNome()
                + "\nMédia:" + trill.getMedia());

    }
}
