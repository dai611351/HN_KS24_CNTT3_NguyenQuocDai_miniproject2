import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[100];
        int count =0;
        int choice ;
        do {
            System.out.println("===== QUẢN LÝ ĐIỂN SINH VIÊNj =====");
            System.out.println("1. nhậap danh sách sinh viên");

            System.out.println("2. hiển thị danh sách sinh viên");
            System.out.println("3. Tìm kiếm sinh viên theo Học lực");
            System.out.println("4. Sắp xếp theo học lực giảm dần");
            System.out.println("5. Thoát");
            System.out.println("==================================");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    int slot = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < slot; i++) {
                        System.out.println("Sinh viên thứ " + (count + 1));
                        Student st = new Student();

                        while (true) {
                            System.out.print("Nhập mã SV: ");
                            String id = sc.nextLine();
                            if (id.matches("SV\\d{3}")) {
                                st.setId(id);
                                break;
                            } else {
                                System.out.println("Sai định dạng! VD: SV001");
                            }
                        }

                        System.out.print("Nhập họ tên: ");
                        st.setName(sc.nextLine());

                        System.out.print("Nhập điểm TB: ");
                        st.setScore(sc.nextDouble());
                        sc.nextLine();

                        students[count++] = st;
                    }
                    break;
                case 2:
                    System.out.println("===== DANH SÁCH SINH VIÊN =====");
                    for (int i = 0; i < count; i++) {
                        System.out.println(students[i]);
                    }


                    break;
                case 3:
                    System.out.println("3. Tìm kiếm sinh viên theo Học lực");


                    break;
                case 4:
                    System.out.println("4. Sắp xếp theo học lực giảm dần");

                    break;
                case 5:
                    System.out.println("Ôi không chương trình của bạn đã bị thoát hãy can trôn ships ép10 lại nha");
                    break;

            }


        }while (choice != 5);

        sc.close();
    }
}