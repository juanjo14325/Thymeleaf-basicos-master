package org.iesvdm.thymeleafbasicos.DTO;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
@Builder
public class Ecuacion2GradoDTO {
    @NotEmpty
    private double a;
    @NotEmpty
    private double b;
    @NotEmpty
    private double c;
}
