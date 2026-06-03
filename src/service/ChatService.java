package service;

import model.Message;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ChatService {

    private List<Message> messages = new ArrayList<>();

    // Gửi tin nhắn
    public void sendMessage(String sender, String content) {

        messages.add(
                new Message(
                        sender,
                        content,
                        LocalDateTime.of(
                                2025,
                                5,
                                21,
                                10,
                                43
                        )
                )
        );
    }

    // Xem lịch sử
    public void showHistory() {

        if (messages.isEmpty()) {
            System.out.println("Chưa có tin nhắn.");
            return;
        }

        System.out.println("Lịch sử chat:");

        messages.forEach(System.out::println);
    }

    // Lọc theo người gửi
    public void filterBySender(String sender) {

        List<Message> result =
                messages.stream()
                        .filter(m ->
                                m.getSender()
                                        .equalsIgnoreCase(sender))
                        .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy tin nhắn.");
            return;
        }

        System.out.println("Tin nhắn từ " + sender + ":");

        result.forEach(System.out::println);
    }

    // Lọc theo ngày
    public void filterByDate(LocalDate date) {

        List<Message> result =
                messages.stream()
                        .filter(m ->
                                m.getTimestamp()
                                        .toLocalDate()
                                        .equals(date))
                        .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Không có tin nhắn trong ngày này.");
            return;
        }

        System.out.println("Tin nhắn trong ngày " + date + ":");

        result.forEach(System.out::println);
    }
}
