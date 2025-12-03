public class Pila<T> {
    private LinkedList<T> lista;

    public Pila() {
        lista = new LinkedList<>();
    }

    public void push(T dato) {
        this.lista.addElement(dato);
    }
    public T pop() {
        return this.lista.removeElement();    
    }
    public T verUltimo() {
        if (this.lista.getSize() == 0) {
            return null;
        } else {
            return this.lista.getElement(this.lista.getSize() - 1);
        }
    }
    public boolean isEmpty() {
        return this.lista.isEmpty();
    }
}
