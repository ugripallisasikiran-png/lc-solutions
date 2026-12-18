class Solution {
    public double[] convertTemperature(double c) {
        double f = (c * 1.8000)+32.0000;
        double k = c + 273.1500;
        double[] ans = new double[2];
        ans[0] = k;
        ans[1] = f;
        return ans; 
    }
}