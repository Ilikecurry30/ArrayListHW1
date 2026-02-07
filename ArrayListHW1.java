import java.util.ArrayList;

public class ArrayListHW1 {

    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<Integer>();

     
        for (int i = 0; i < 50; i++) {
            int randomNum = (int)(Math.random() * 101);
            nums.add(randomNum);
        }

        System.out.println("Sum: " + getSum(nums));
        System.out.println("Average: " + getAverage(nums));
        System.out.println("Maximum value: " + getMax(nums));
        System.out.println("Minimum value: " + getMin(nums));
    }

  
    public static int getSum(ArrayList<Integer> list) {
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i);
        }
        return sum;
    }

   
    public static double getAverage(ArrayList<Integer> list) {
        return (double) getSum(list) / list.size();
    }

  
    public static int getMax(ArrayList<Integer> list) {
        int max = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) > max) {
                max = list.get(i);
            }
        }
        return max;
    }


    public static int getMin(ArrayList<Integer> list) {
        int min = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) < min) {
                min = list.get(i);
            }
        }
        return min;
    }
}
