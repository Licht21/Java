package collection.set;

import java.util.EnumSet;

public class EnumSetApp {
    static enum Gender{
        Male("This is a male"),
        Female("This is a female");

        private String description;

        Gender(String description) {
            this.description = description;
        }
    }

    public static void main(String[] args) {
        EnumSet<Gender> genders = EnumSet.of(Gender.Male,Gender.Female);

        for(Gender gender : genders) {
            gender.description = "Aulia";
            System.out.println(gender + " " + gender.description);
        }
     }
}
