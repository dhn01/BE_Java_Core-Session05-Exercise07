package vn.edu.rikkei.session05.ex07;

import java.util.Scanner;

public class RecruitmentCandidateProfileVetting {
    public static void main(String[] args) {

        // Biểu thức chính quy
        final String REGEX_ID = "^HR-\\d{4}$";
        final String REGEX_CCCD = "^\\d{12}$";
        final String REGEX_EMAIL = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$";

        Scanner sc = new Scanner(System.in);

        String[] approvedCandidates = new String[100];

        int approvedCount = 0;
        int totalCandidates = 0;

        int choice;
        do {
            // Nhập lựa chọn
            do {
                try {
                    System.out.print("""
                            =========================================================
                              HỆ THỐNG THẨM ĐỊNH HỒ SƠ TUYỂN DỤNG - RIKKEI HR
                            =========================================================
                            1. Thẩm định hồ sơ mới   | 2. Danh sách Đạt chuẩn
                            3. Thống kê tỷ lệ        | 4. Thoát
                            Chọn chức năng (1-4):
                            """);
                    choice = Integer.parseInt(sc.nextLine());
                    if (choice < 1 || choice > 4) {
                        System.err.println("Vui lòng nhập giá trị từ 1-4.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.err.println("Vui lòng nhập giá trị từ 1-4.");
                }
            } while (true);

            switch (choice) {
                case 1:

                    // kiểm tra hồ sơ hợp lệ
                    boolean isValid = true;

                    // Tăng số hồ sơ kiểm định
                    totalCandidates++;

                    // Nhập hrId
                    System.out.print("Nhập Mã ứng viên (HR-xxxx): ");
                    String hrId = sc.nextLine();

                    // Id không hợp lệ -> hồ sơ không hợp lệ
                    if (!hrId.matches(REGEX_ID)) {
                        isValid = false;
                        System.err.println("Mã ứng viên không hợp lệ");
                    }

                    // Nhập tên ứng viên
                    System.out.println("Nhập Họ tên: ");
                    String fullName = sc.nextLine();

                    // Nhập cccd
                    String cccd;
                    System.out.print("Nhập CCCD (12 số): ");
                    cccd = sc.nextLine();

                    // cccd không hợp lệ -> hồ sơ không hợp lệ
                    if (!cccd.matches(REGEX_CCCD)) {
                        isValid = false;
                        System.err.println("CCCD không hợp lệ.");
                    }

                    // Nhập email
                    String email;
                    System.out.print("Nhập Email: ");
                    email = sc.nextLine();

                    // email không hợp lệ -> hồ sơ không hợp lệ
                    if (!email.matches(REGEX_EMAIL)) {
                        isValid = false;
                        System.err.println("Email không hợp lệ.");
                    }

                    // Nếu hồ sơ hợp lệ
                    if (isValid) {
                        // Chuẩn hóa tên
                        StringBuilder normalizedFullName = new StringBuilder();
                        String[] nameArray = fullName.trim().toUpperCase().split("\\s+");

                        for (String s : nameArray) {
                            if (!normalizedFullName.isEmpty()) {
                                normalizedFullName.append(" ");
                            }

                            normalizedFullName.append(s.charAt(0)).append(s.toLowerCase().substring(1));
                        }

                        // Tăng số lượng hồ sơ hợp lệ
                        approvedCandidates[approvedCount] = """
                                +=======================================================+
                                |           PHIẾU THẨM ĐỊNH HỒ SƠ ỨNG VIÊN              |
                                +=======================================================+
                                | Mã ứng viên:         %s (Hợp lệ)                 |
                                | Họ tên chuẩn hóa:    %s                    |
                                | CCCD:                %s (Hợp lệ)            |
                                | Email:               %s (Hợp lệ)     |
                                |-------------------------------------------------------|
                                | KẾT QUẢ THẨM ĐỊNH:   HỒ SƠ ĐẠT CHUẨN — ĐÃ PHÊ DUYỆT   |
                                +=======================================================+
                                """.formatted(hrId, normalizedFullName, cccd, email);
                        approvedCount++;
                    }
                    break;

                // In danh sách đạt chuẩn
                case 2:

                    // Kiểm tra danh sách có dữ liệu
                    if (approvedCount == 0) {
                        System.out.println("Chưa có hồ sơ hợp lệ");
                        break;
                    }
                    // in danh sách
                    for (int i = 0; i < approvedCount; i++) {
                        System.out.println(approvedCandidates[i]);
                    }
                    break;

                // Thống kê
                case 3:
                    if (totalCandidates == 0) {
                        System.out.println("Chưa có dữ liệu");
                        break;
                    }
                    System.out.printf("""
                                    Tổng số hồ sơ: %d
                                    Số hồ sơ hợp lệ: %d
                                    Tỉ lệ hồ sơ hợp lệ: %.2f%%
                                    """,
                            totalCandidates,
                            approvedCount,
                            (double) approvedCount * 100 / totalCandidates
                    );
                    break;
                case 4:
                    System.out.println("Cảm ơn đã sử dụng chương trình.");
                    break;
                default:
                    System.err.println("Vui lòng nhập giá trị 1-4");
            }
        } while (choice != 4);

        sc.close();
    }
}
