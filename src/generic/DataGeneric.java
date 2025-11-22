package generic;

public class DataGeneric<T> {
    private T Data;

    public DataGeneric(T data) {
        Data = data;
    }

    public T getData() {
        return Data;
    }

    public void setData(T data) {
        Data = data;
    }

}
