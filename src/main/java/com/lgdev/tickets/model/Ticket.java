package com.lgdev.tickets.model;

import com.lgdev.tickets.model.enums.Status;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "ticket")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Ticket extends Base{

    private String user;

    @Enumerated(EnumType.STRING)
    private Status status;

}
