import java.lang.reflect.Array;
import java.util.Arrays;

class Main {

    public static void main(String[] args) {

        int[][] zahlen_matrix = {
                {542, 12, 893, 44, 217, 634, 91, 402, 776, 321},
                {158, 667, 23, 904, 55, 312, 881, 104, 492, 703},
                {88, 431, 256, 991, 14, 607, 339, 824, 511, 167},
                {745, 290, 41, 682, 355, 921, 118, 553, 477, 22},
                {934, 120, 614, 38, 842, 519, 71, 466, 980, 205},
                {311, 762, 149, 833, 422, 9, 655, 277, 591, 134},
                {812, 52, 399, 966, 184, 433, 729, 61, 854, 301},
                {211, 688, 45, 772, 329, 911, 142, 533, 497, 66},
                {954, 170, 644, 78, 872, 549, 101, 436, 910, 245},
                {361, 712, 199, 883, 402, 999, 605, 227, 511, 184}
        };

        int min = zahlen_matrix[0][0];
        int max = zahlen_matrix[0][0];

        for (int[] row : zahlen_matrix) {
            for (int zahl : row) {
                if (zahl < min) {
                    min = zahl;
                } else if (zahl > max) {
                    max = zahl;
                }
            }
        }
        for (int i = 0; i < zahlen_matrix.length; i++) {
            for (int j = 0; j < zahlen_matrix[i].length; j++) {
                System.out.printf("%4d ", zahlen_matrix[i][j]);
            }
            System.out.println();
        }
        System.out.println("\nMax: " + max);
        System.out.println("Min: " + min);
    }
}
