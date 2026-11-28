public class ejercicio7main {
    public static void main(String[] args){
        printer printer1 = printer.getInstance();
        document doc = new document("impresion.pdf", "Ana Maria");
        document doc1 = new document("pasaporte.pdf", "Matias Lopez");
        document doc2 = new document("fotodni.pdf", "Julieta Martinez");
        printer1.addToQueue(doc);
        printer1.addToQueue(doc1);
        printer1.addToQueue(doc2);
        printer1.dequeue();
        printer1.dequeue();
        printer1.dequeue();
    }
}
