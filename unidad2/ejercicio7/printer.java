import java.util.ArrayDeque;
import java.util.Queue;

public class printer {
    private final Queue<document> printerQueue = new ArrayDeque<>();
    private static volatile printer instance;
    private printer(){}

    public static printer getInstance(){
        if (instance != null){
            return instance;
        }
        synchronized(printer.class){
            if (instance == null){
                instance = new printer();
            }
            return instance;
        }
    }

    public void addToQueue(document doc){
       synchronized(this) {
           printerQueue.add(doc);
           System.out.println("documento: " + doc.getNombreArchivo().toString() + " agregado a la cola!");
       }
    }

    public boolean dequeue(){
        synchronized(this){
            document d = printerQueue.poll();
            if (d == null){
                System.out.println("Cola vacia!");
                return false;
            }
            System.out.println("Elemento procesado: " + d.getNombreArchivo() + ", autor: " + d.getAutor());
            return true;
        }
    }
}
