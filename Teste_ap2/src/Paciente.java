import java.util.ArrayList;

public class Paciente {

    private String nome;
    private int idade;
    private String cpf;
    private ArrayList<Medico>medicos = new ArrayList<>();

    public Paciente() {
    }

    public Paciente(String nome, int idade, String cpf, ArrayList<Medico> medicos) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.medicos = medicos;
    }

    public Paciente(String nome, int idade, String cpf) {

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public ArrayList<Medico> getMedicos() {
        return medicos;
    }

    public void setMedicos(ArrayList<Medico> medicos) {
        this.medicos = medicos;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", cpf='" + cpf + '\'' +
                ", medicos=" + medicos +
                '}';
    }
}
