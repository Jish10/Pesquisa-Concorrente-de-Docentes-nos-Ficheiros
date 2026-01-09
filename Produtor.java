import java.io.BufferedReader;
import java.io.FileReader;

public class Produtor extends Thread{
    private String ficheiro;
    private Buffer buffer;

    public Produtor (String ficheiro, Buffer buffer){
        this.ficheiro = ficheiro;
        this.buffer = buffer;
    }
    public void run(){
        try(BufferedReader br = new BufferedReader(new FileReader(ficheiro))){
            String linha;
            int numeroLinha = 1;

            while((linha = br.readLine()) != null && !buffer.encontrado){
                Registro r = new Registro(linha, ficheiro, numeroLinha);
                buffer.produzir(r);
                numeroLinha++;
            }
        } catch(Exception e){
            System.out.println("Erro ao ler o arquivo:" + ficheiro);
        }
    }
}
