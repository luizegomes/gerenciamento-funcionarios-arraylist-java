package aplicattion;

import entities.Funcionarios;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Array_Lista {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Funcionarios> list = new ArrayList<>();

        System.out.print("Quantos funcionários serão registrados? ");
        int numFunc = sc.nextInt();

        for (int i = 1; i <= numFunc; i++) {
            System.out.println();
            System.out.println("Funcionário #" + i + ": ");
            System.out.print("Id: ");
            Integer id = sc.nextInt();
            while (hasId(list, id)){
                System.out.println("Esse ID já existe! Tente novamente: ");
                id = sc.nextInt();
            }
            System.out.print("Nome: ");
            sc.nextLine();
            String nome = sc.nextLine();
            System.out.print("Salário: ");
            Double salario = sc.nextDouble();

            Funcionarios func = new Funcionarios(id, nome, salario);
            list.add(func);
        }

        System.out.println();
        System.out.print("Insira o ID do funcionário que receberá o aumento salarial: ");
        int idFunc = sc.nextInt();
        Integer pos = position(list, idFunc);
        if (pos == null) {
            System.out.println("Este ID não existe!");
        } else {
            System.out.print("Insira a porcentagem: ");
            double percentual = sc.nextDouble();
            list.get(pos).aumentarSalario(percentual);
        }

        System.out.println();
        System.out.println("Lista de funcionários: ");
        for (Funcionarios func : list) {
            System.out.println(func);
        }

        sc.close();
    }

    public static Integer position(List<Funcionarios> list, int id) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                return i;
            }
        }
        return null;
    }
    public static boolean hasId(List<Funcionarios> list, int id){
        Funcionarios func = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        return  func != null;
    }

}
