class SimultaneousMaxMin {

    // Class to store max and min together
    static class Pair {
        int max;
        int min;
    }

    static Pair getMaxMin(int arr[], int st, int end) {
        Pair result = new Pair();

        // for Only one element
        if (st == end) {
            result.max = arr[st];
            result.min = arr[st];

            return result;
        }
,
        // for Two elements
        if (end == st + 1) {
            if (arr[st] > arr[end]) {
                result.max = arr[st];
                result.min = arr[end];
            } else {
                result.max = arr[end];
                result.min = arr[st];
            }
            return result;
        }

        // more than two elements
        int mid = (st + end) / 2;
        Pair left = getMaxMin(arr, st, mid);
        Pair right = getMaxMin(arr, mid + 1, end);

        result.max = (left.max > right.max) ? left.max : right.max;
        result.min = (left.min < right.min) ? left.min : right.min;

        return result;
    }

    public static void main(String[] args) {

        int arr[] = {10, 1, 30, 400, 2, 10, 260};

        Pair ans = getMaxMin(arr, 0, arr.length - 1);

        System.out.println("Maximum = " + ans.max);
        System.out.println("Minimum = " + ans.min);
    }
}
