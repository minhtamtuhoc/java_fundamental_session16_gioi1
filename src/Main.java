//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import service.ChatService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ChatService chatService = new ChatService();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {

            System.out.println(
                    "\nNhập tên người gửi (hoặc 'exit' để thoát):"
            );

            String sender = sc.nextLine();

            if (sender.equalsIgnoreCase("exit")) {
                System.out.println("Thoát chương trình!");
                break;
            }

            System.out.println("Nhập nội dung tin nhắn:");
            String content = sc.nextLine();

            chatService.sendMessage(sender, content);

            System.out.println(
                    "Nhập 'history' để xem lịch sử,"
                            + " 'filter' để lọc theo người gửi,"
                            + " 'date' để lọc theo ngày,"
                            + " Enter để tiếp tục:"
            );

            String command = sc.nextLine();

            switch (command.toLowerCase()) {

                case "history":
                    chatService.showHistory();
                    break;

                case "filter":
                    System.out.println(
                            "Nhập tên người gửi để lọc:"
                    );

                    String filterSender = sc.nextLine();

                    chatService.filterBySender(filterSender);
                    break;

                case "date":

                    try {

                        System.out.println(
                                "Nhập ngày (dd-MM-yyyy):"
                        );

                        String inputDate = sc.nextLine();

                        LocalDate date =
                                LocalDate.parse(
                                        inputDate,
                                        formatter
                                );

                        chatService.filterByDate(date);

                    } catch (DateTimeParseException e) {

                        System.out.println(
                                "Sai định dạng ngày! "
                                        + "Vui lòng nhập dd-MM-yyyy"
                        );
                    }

                    break;

                default:
                    break;
            }
        }

        sc.close();
    }
}