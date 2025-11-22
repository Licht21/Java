package generic;

public class Pair <T,U>{
    private T first;
    private U last;

    Pair(T first, U last) {
        this.first = first;
        this.last = last;
    }

    void setFirst(T first) {
        this.first = first;
    }

    T getFirst() {
        return first;
    }

    public U getLast() {
        return last;
    }

    public void setLast(U last) {
        this.last = last;
    }

    public <S> int arrayLength(S[] array) {
        return array.length;
    }
}
