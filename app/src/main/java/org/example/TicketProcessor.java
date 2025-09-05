package org.example;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TicketProcessor {

 public void processTickets(List<Ticket> tickets) {
        // 1. Фильтруем только нужное направление
        List<Ticket> filtered = tickets.stream()
            .filter(t -> t.getOrigin().equals("VVO") && t.getDestination().equals("TLV"))
            .toList();

        // 2. Считаем минимальное время для каждого авиаперевозчика
        Map<String, Long> minTimes = new HashMap<>();
        for (Ticket ticket : filtered) {
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yy");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("H:mm");

            LocalDate depDate = LocalDate.parse(ticket.getDeparture_date(), dateFormatter);
            LocalTime depTime = LocalTime.parse(ticket.getDeparture_time(), timeFormatter);
            LocalDateTime dep = LocalDateTime.of(depDate, depTime);

            LocalDate arrDate = LocalDate.parse(ticket.getArrival_date(), dateFormatter);
            LocalTime arrTime = LocalTime.parse(ticket.getArrival_time(), timeFormatter);
            LocalDateTime arr = LocalDateTime.of(arrDate, arrTime);

            long minutes = Duration.between(dep, arr).toMinutes();

            minTimes.merge(ticket.getCarrier(), minutes, Math::min);
        }

        // Выводим результаты
        System.out.println("Минимальное время полета по перевозчикам:");
        minTimes.forEach((carrier, time) ->
            System.out.println(carrier + " -> " + time + " минут")
        );

        // 3. Разница между средней ценой и медианой
        List<Long> prices = filtered.stream()
            .map(Ticket::getPrice)
            .sorted()
            .toList();

        // Вычисляем среднее и медиану
        double average = prices.stream().mapToLong(Long::longValue).average().orElse(0);
        double median;
        int size = prices.size();
        if (size % 2 == 0) {
            median = (prices.get(size/2 - 1) + prices.get(size/2)) / 2.0;
        } else {
            median = prices.get(size/2);
        }

        System.out.println("Разница между средней ценой и медианой: " + (average - median));

        
    }
}
