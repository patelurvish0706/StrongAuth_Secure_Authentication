package com.patelurvish0706.StrongAuth.io;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfileRequest {
    @NotBlank(message = "Name should not be Empty")
    private String name;
    @Email(message = "Enter Valid Email")
    @NotNull(message = "Name should not be Empty")
    @NotBlank(message = "Name should not be Empty")
    private String email;
    @NotNull(message = "Password should not be Empty!")
    @Size(min=6, message = "Password must be atleast 6 characters")
    private String password;
}
