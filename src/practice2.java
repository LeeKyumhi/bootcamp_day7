import java.util.ArrayList;
import java.util.List;

public class preactice2 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(10, 20, 30, 20));
        numbers.remove(Integer.valueOf(20));
        numbers.remove(1);// 값으로 삭제 → 첫 번째 20이 지워짐: [10, 30, 20]
        System.out.println(numbers);
    }
}
