package com.example.xingnengyouhua;

public class BinarySearchTest {

    static int binarySearch(int[] array, int size, int value) {
        int lo = 0;
        int hi = size - 1;
        while (lo <= hi) {
            final int mid = (lo + hi) >>> 1;
            final int midValue = array[mid];

            if (midValue < value) {
                lo = mid + 1;
            } else if (midValue > value) {
                hi = mid - 1;
            } else {
                return mid;
            }
        }
        return ~lo;
    }
}
