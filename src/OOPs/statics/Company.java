package OOPs.statics;

public class Company {
    private String name;

    public static class Employee{
        private String name;

        Employee(String name){
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

//        Error karena Inner class static tidak lagi dapat mengakses Outer Class Nya
//        public void outerName(String name) {
//            Company.this
//        }
    }
}
