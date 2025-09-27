package mythduy.BaiTap9.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserInput {
    private String fullname;
    private String email;
    private String password;
    private String phone;
}