public class calculator {
    void add() {
        int a = 10;
        int b = 20;
        System.out.println(a + b);
    }

    void display() {
        System.out.println("calling add method");
        this.add();
    }

    public static void main(String[] args) {
        calculator c1 = new calculator();
        c1.display();
    }
}










leet11


class Solution {
    public int maxArea(int[] height) {

        int left = 0;
        int right = height.length - 1;
        int max = 0;

        while (left < right) {

            int width = right - left;

            int h = Math.min(height[left], height[right]);

            int area = width * h;

            max = Math.max(max, area);

            if (height[left] < height[right])
                left++;
            else
                right--;
        }

        return max;
    }
}
