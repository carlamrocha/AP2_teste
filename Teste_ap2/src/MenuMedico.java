public class MenuMedico {

    public static void inicio(Paciente paciente){
        int opcao = 0;

        do {
            System.out.println("Menu Medico");
            System.out.println("1 - Adicionar");
            System.out.println("2 - Editar");
            System.out.println("3 - Remover");
            System.out.println("4 - Listar");
            System.out.println("0 - Sair");
            opcao = Integer.parseInt(IO.readln("opcao desejada: "));

            switch (opcao){

                case 1:
                    MenuMedico.adicionar(paciente);
                    break;

                case 2:
                    MenuMedico.editar(paciente);
                    break;

                case 3:
                    MenuMedico.remover(paciente);
                    break;

                case 4:
                    MenuMedico.listar(paciente);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção Inválida");
                    break;
            }


        } while (opcao !=0);
    }

    public static void adicionar(Paciente paciente){
        String nome = IO.readln("Adicionar o nome do médico:  ");
        String especialidade = IO.readln("Adicionar a especialidade do médico: ");
        String crm = IO.readln("Digite o crm do médico: ");
        Medico medico = new Medico(nome, especialidade, crm);
        paciente.getMedicos().add(medico);

    }
    public static void listar(Paciente paciente){
        for (int i = 0; i <paciente.getMedicos().size(); i++) {
            System.out.println("Indice do médico: " + i);
            System.out.println(paciente.getMedicos().get(i).toString());

        }
    }

    public static void editar(Paciente paciente){
        MenuMedico.listar(paciente);
        int indice = Integer.parseInt(IO.readln("Digite o Indice que deseja editar: "));
        paciente.getMedicos().get(indice).setNome(IO.readln("Digite o novo nome: "));
        paciente.getMedicos().get(indice).setEspecialidade(IO.readln("Digite a nova especialidade: "));
        paciente.getMedicos().get(indice).setCrm(IO.readln("Digite o novo crm: "));

    }

    public static void remover(Paciente paciente){
        MenuMedico.listar(paciente);
        int indice = Integer.parseInt(IO.readln("Digite o Indice que deseja remover"));
        paciente.getMedicos().remove(indice);
        System.out.println("Médico removido com sucesso");
    }
}
