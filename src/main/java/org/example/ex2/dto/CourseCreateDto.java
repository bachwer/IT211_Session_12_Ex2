package org.example.ex2.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.aspectj.bridge.IMessage;
import org.ietf.jgss.GSSContext;

@Data
@Getter @Setter

@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseCreateDto {


    @NotBlank(message = "Course name must not be Empty")
    private String courseName;

    @NotBlank(message = "instructor must not be Empty")
    private String instructor;

    @NotNull(message = "durationHouse must not be Empty")
    @Min(value = 0, message = "durationHouse must be greater than 0")
    private int durationHouse;

    @NotNull(message = "fee must not be Empty")
    @Min(value = 0, message = "fee  must be greater than 0")
    private double fee;
}
