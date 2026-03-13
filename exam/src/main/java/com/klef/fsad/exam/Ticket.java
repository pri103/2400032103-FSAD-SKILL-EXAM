package com.klef.fsad.exam;
import javax.persistence.*;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name="ticket")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Ticket 
{
    @Id
    @Column(name="ticketID")
    private int ticketID;

    @Column(name="name")
    private String name;

    @Column(name="date")
    private String date;

    @Column(name="status")
    private String status;

    @Column(name="source")
    private String source;

    @Column(name="destination")
    private String destination;
}