package com.jcentti.yanki.kafka.dto;

import lombok.*;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DebitCardAssociationKafkaMessage {
    private String yankiId;
    private String debitCardNumber;
}
