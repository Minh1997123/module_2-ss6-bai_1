import java.util.Arrays;
import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        do {

            System.out.println("*******************QUẢN LÝ ĐIỂM SV*******************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int select = Integer.parseInt(scanner.nextLine());
            // double[] scores = new double[1];
            double[] scores = { 3, 4, 6, 1, 2, 5, 2, 9 };
            switch (select) {
                case 1:
                    while (true) {

                    }
                case 2:
                    System.out.println("Danh sách điểm: " + Arrays.toString(scores));
                    break;
                case 3:
                    double totalScore = 0;

                    for (double score : scores) {
                        totalScore += score;
                    }

                    double avgScore = totalScore / scores.length;
                    System.out.println("Điểm trung bình của các sinh viên là: " + avgScore);
                    break;

                case 4:
                    double minScore = Double.MAX_VALUE;
                    double maxScore = Double.MIN_VALUE;

                    for (double score : scores) {
                        if (score > maxScore) {
                            maxScore = score;
                        } else if (score < minScore) {
                            minScore = score;
                        }
                    }
                    System.out.println("Điểm cao nhất là: " + maxScore);
                    System.out.println("Điểm thấp nhất là: " + minScore);
                    break;
                case 5:
                    int studentFail = 0;
                    for (double score : scores) {
                        if (score < 5) {
                            studentFail++;
                        }
                    }
                    int studentPass = scores.length - studentFail;

                    System.out.println("Số học sinh đạt là: " + studentPass);
                    System.out.println("Số học sinh trượt là: " + studentFail);
                    break;
                case 6:

                    for (int i = 0; i < scores.length; i++) {
                        for (int j = i + 1; j < scores.length; j++) {
                            if (scores[i] > scores[j]) {
                                double temp = scores[i];
                                scores[i] = scores[j];
                                scores[j] = temp;
                            }
                        }
                    }
                    System.out.println("Danh sách điểm sau khi sắp xếp tăng dần: " + Arrays.toString(scores));
                    break;
                case 7:
                    int goodStudent = 0;

                    for (double score : scores) {
                        if (score >= 8) {
                            goodStudent++;
                        }
                    }
                    System.out.println("Số học sinh giỏi và xuất sắc là: " + goodStudent);
                    break;
                case 8:
                    System.out.println("kết thúc chương trình.");
                    System.exit(0);
                    break;
                default:
                    break;
            }
        } while (true);
    }
}
