package mythduy.BaiTap9.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductInput {
    private String title;
    private Integer quantity;
    private String desc;
    private BigDecimal price;
    private Long userId;
    private Long categoryId;
}