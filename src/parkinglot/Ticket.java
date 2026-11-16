package parkinglot;

import java.time.LocalTime;

public record Ticket(String license, LocalTime localTime) {}
