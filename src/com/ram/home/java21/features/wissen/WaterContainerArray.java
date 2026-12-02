package com.ram.home.java21.features.wissen;

import java.util.Arrays;

public class WaterContainerArray {

    public static int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int max = 0;
        System.out.println(Arrays.toString(height));

        while (left < right) {
            System.out.println("right="+right+",left="+left);
            int width = right - left;
            int h = Math.min(height[left], height[right]);
            max = Math.max(max, width * h);
            System.out.println("width="+width+",h="+h);
            System.out.println("max="+max);
            System.out.println("Left="+height[left]);
            System.out.println("Right="+height[right]);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return max;
    }

    static void main(String[] args) {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(STR."Output: \{maxArea(height)}");
    }
}
