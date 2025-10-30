package org.ensaj.voiture.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Client {
    private Long Id;
    private String Name;
    private Integer Age;
}
