package re.hnk24cntt3_nguyenvanhieu_kiemtrathuchanhsession06.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentUpdatePatch {
    private String fullName;
    private String email;
    private Double gpa;
}
