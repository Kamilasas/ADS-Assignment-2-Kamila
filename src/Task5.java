public class Task5 {
    public static int countStudents(int[] students, int[] samsas) {
        int count0 = 0, count1 = 0;
        for (int s : students) {
            if (s == 0) count0++;
            else count1++;
        }

        for (int samsa : samsas) {
            if (samsa == 0) {
                if (count0 == 0) return count1;
                count0--;
            } else {
                if (count1 == 0) return count0;
                count1--;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int[] students = {1, 1, 1, 0, 0, 1};
        int[] samsas = {1, 0, 0, 0, 1, 1};
        System.out.println(countStudents(students, samsas));
    }
}