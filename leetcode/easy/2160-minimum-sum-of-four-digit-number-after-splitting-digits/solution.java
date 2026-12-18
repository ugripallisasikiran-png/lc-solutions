class Solution {
    public int minimumSum(int num) {
        int[] a = new int[4];
        int c = 0;
        while(num > 0){
            int last = num % 10;
            a[c++] = last;
            num /= 10;
        }
        Arrays.sort(a);
        StringBuilder str1 = new StringBuilder();
        StringBuilder str2 = new StringBuilder();

        str1.append(a[0]);
        str1.append(a[2]);

        str2.append(a[1]);
        str2.append(a[3]);

        int num1 = Integer.parseInt(str1.toString());
        int num2 = Integer.parseInt(str2.toString());
        return num1+num2;
    }
}