package org.example;

import java.util.List;

public class TicketsWrapper {
    // Список билетов из JSON
    private List<Ticket> tickets;

    // Геттеры и сеттеры
    public List<Ticket> getTickets() { return tickets; }
    public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
}

