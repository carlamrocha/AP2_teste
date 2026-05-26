import java.util.ArrayList;

public class MenuPaciente {

    ArrayList<Paciente>pacientes = new ArrayList<>();
    public void inicio(){
        int opcao = 0;

        do {
            System.out.println("Menu Paciente");
            System.out.println("1 - Adicionar");
            System.out.println("2 - Editar");
            System.out.println("3 - Remover");
            System.out.println("4 - Listar");
            System.out.println("0 - Sair");
            opcao = Integer.parseInt(IO.readln("opcao desejada: "));

            switch (opcao){

                case 1:
                    this.adicionar();
                    break;

                case 2:
                    this.editar();
                    break;

                case 3:
                    this.remover();
                    break;

                case 4:
                    this.listar();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção Inválida");
                    break;
            }


        } while (opcao !=0);
    }

    public void adicionar(){
        String nome = IO.readln("Adicionar nome do paciente: ");
        int idade = Integer.parseInt(IO.readln("digite a idade do paciente: "));
        String cpf = IO.readln("Digite o cpf: ");
        Paciente paciente = new Paciente(nome, idade, cpf);
        pacientes.add(paciente);
        MenuMedico.inicio(paciente);

    }
    public void listar(){
        for (int i = 0; i <pacientes.size(); i++) {
            System.out.println("Indice do Paciente: " + i);
            System.out.println(pacientes.get(i).toString());
        }
    }

    public void editar(){
        this.listar();
        int indice = Integer.parseInt(IO.readln("Digite o Indice que deseja editar: "));
        pacientes.get(indice).setNome(IO.readln("Digite o novo nome do paciente: "));
        pacientes.get(indice).setIdade(Integer.parseInt(IO.readln("Digite a nova idade do paciente: ")));
        pacientes.get(indice).setCpf(IO.readln("Digite o novo cpf do paciente: "));
        MenuMedico.inicio(pacientes.get(indice));
    }

    public void remover(){
        this.listar();
        int indice = Integer.parseInt(IO.readln("Digite o Indice que deseja remover"));
        pacientes.remove(indice);
        System.out.println("Paciente removido com sucesso");
    }

}
