package OOPs.record;

public record RecordClass (String username, String password){
    public RecordClass {
        System.out.println("Constructor Utama Dipanggil");
    }

    public RecordClass(String username) {
        this(username,"");
        System.out.println("Constructor Overloading dipanggil");
    }
}
