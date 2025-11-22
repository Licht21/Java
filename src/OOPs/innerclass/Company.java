package OOPs.innerclass;

public class Company {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    class Employee {
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getOuterName() {
            return Company.this.name;
        }

        public void setOuterName(String name) {
            Company.this.name = name;
        }
    }
}
