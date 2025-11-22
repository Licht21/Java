package OOPs.statics;

public class MathUtil {
    public static int sum(int... numbers){
        int placeholder = 0;
        for(int number:numbers){
            placeholder += number;
        }
        return placeholder;
    }
}
