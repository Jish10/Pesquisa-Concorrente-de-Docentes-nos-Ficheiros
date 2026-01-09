import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o nome do docente: ");
        String nome = sc.nextLine();

        Buffer buffer = new Buffer();

        String[] ficheiros = {
                "ficha1.txt",
                "ficha2.txt",
                "ficha3.txt",
                "ficha4.txt",
                "ficha5.txt",
                "ficha6.txt",
                "ficha7.txt",
                "ficha8.txt",
                "ficha9.txt",

        };

        for (String ficheiro : ficheiros) {
            new Produtor(ficheiro, buffer).start();
        }

        for (int i = 0; i < 3; i++){
            new Consumidor(buffer, nome).start();
        }
    }
}
