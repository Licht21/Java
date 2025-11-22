package OOPs.overridemethod;

import java.util.Objects;

public class ObjectClass {
    String name;
    public String toString() {
        return "This is override of toString method";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ObjectClass that)) return false;
        return Objects.equals(name, that.name);
    }

//    @Override
//    public int hashCode() {
//        return Objects.hashCode(name);
//    }
}
