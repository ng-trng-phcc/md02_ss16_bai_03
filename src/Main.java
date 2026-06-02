import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    private static final List<Message> messages = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        while (true) {
            System.out.print("\nNhập tên người gửi (hoặc 'exit' để thoát): ");
            String sender = scanner.nextLine().trim();

            if (sender.equalsIgnoreCase("exit")) {
                break;
            }

            if (sender.isEmpty()) {
                continue;
            }

            System.out.print("Nhập nội dung tin nhắn: ");
            String content = scanner.nextLine();

            // Tự động gán timestamp
            Message message = new Message(sender, content, LocalDateTime.now());
            messages.add(message);

            // Command prompt
            System.out.print("Nhập 'history' để xem lịch sử, hoặc 'filter' để lọc tin nhắn theo người gửi, hoặc 'date' để lọc theo ngày: ");
            String command = scanner.nextLine().trim().toLowerCase();

            switch (command) {
                case "history" -> showHistory();
                case "filter" -> filterBySender();
                case "date" -> filterByDate();
                default -> { /* quay lại main loop */ }
            }
        }
    }

    // Xem lịch sử chat
    private static void showHistory() {
        if (messages.isEmpty()) {
            System.out.println("Chưa có tin nhắn nào.");
            return;
        }
        System.out.println("Lịch sử chat:");
        messages.forEach(System.out::println);
    }

    // Lọc tin nhắn theo tên người gửi (dùng stream)
    private static void filterBySender() {
        System.out.print("Nhập tên người gửi để Lọc: ");
        String sender = scanner.nextLine().trim();

        List<Message> filtered = messages.stream()
                .filter(m -> m.getSender().equalsIgnoreCase(sender))
                .collect(Collectors.toList());

        if (filtered.isEmpty()) {
            System.out.println("Không tìm thấy tin nhắn từ " + sender);
            return;
        }

        System.out.println("Tin nhắn từ " + sender + ":");
        filtered.forEach(System.out::println);
    }

    // Lọc tin nhắn theo ngày (dùng stream)
    private static void filterByDate() {
        System.out.print("Nhập ngày (dd-MM-yyyy): ");
        String dateInput = scanner.nextLine().trim();

        try {
            LocalDate targetDate = LocalDate.parse(dateInput, DATE_FORMATTER);

            List<Message> filtered = messages.stream()
                    .filter(m -> m.getTimestamp().toLocalDate().equals(targetDate))
                    .collect(Collectors.toList());

            if (filtered.isEmpty()) {
                System.out.println("Không có tin nhắn trong ngày " + targetDate);
                return;
            }

            System.out.println("Tin nhắn trong ngày " + targetDate + ":");
            filtered.forEach(System.out::println);
        } catch (DateTimeParseException e) {
            System.out.println("Sai định dạng ngày.");
        }
    }
}
