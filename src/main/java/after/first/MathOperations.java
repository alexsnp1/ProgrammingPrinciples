package after.first;

import java.util.Arrays;

public class MathOperations {
    public int add(int...values) {
        return Arrays.stream(values).sum();
    }
}
