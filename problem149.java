import static java.lang.Math.max;

class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n == 1) return 1;
        int[][] lines = new int[n*(n - 1)/2][4];
        int cn = 0;
        for (int i = 0;i < n - 1;i++) {
            for (int j = i + 1;j < n;j++) {
                lines[cn][0] = points[i][0];
                lines[cn][1] = points[i][1];
                lines[cn][2] = points[j][0];
                lines[cn][3] = points[j][1];
                cn++;
            }
        }
        int mx = 0;
        for (int[] line : lines) {
            int lcn = 0;
            for (int[] point : points) {
                if ((point[1] - line[1])*(point[0] - line[2]) - (point[0] - line[0])*(point[1] - line[3]) == 0) {
                    lcn++;
                }
            }
            mx = max(mx, lcn);
        }
        return mx;
    }
}