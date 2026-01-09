import java.util.LinkedList;

public class Buffer {
    private LinkedList <Registro> buffer = new LinkedList<>();
    private int capacidade = 10;
    public boolean encontrado = false;

    public synchronized void produzir(Registro r) throws InterruptedException {
        while (buffer.size() == capacidade && !encontrado) {
            wait();
        }

        if (encontrado) return;
        buffer.add(r);
        notify();
    }
        public synchronized Registro consumir() throws InterruptedException{
            while(buffer.isEmpty() && !encontrado){
                wait();
            }
            if(encontrado) return null;

            Registro r = buffer.removeFirst();
            notify();
            return r;
        }

        public  synchronized void pararAll(){
        encontrado = true;
        notifyAll();
    }
}
