public class Consumidor extends Thread{
    private Buffer buffer;
    private String nomeProcurado;

    public Consumidor(Buffer buffer, String nomeProcurado){
        this.buffer = buffer;
        this.nomeProcurado = nomeProcurado;
    }
    public void run(){
        try {
            while (!buffer.encontrado){
                Registro r = buffer.consumir();
                if (r == null) return;

                if(r.nome.equalsIgnoreCase(nomeProcurado)){
                    System.out.println("Nome encontrado com sucesso no ficheiro: " + r.ficheiro + " na linha " + r.linha);
                    buffer.pararAll();
                    return;
                }
            }
        } catch(InterruptedException e){

        }
    }
}
