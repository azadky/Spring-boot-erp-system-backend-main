package org.kilicmarble.erp.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.kilicmarble.erp.validation.FieldMatch;

@FieldMatch(first = "newPassword", second = "repeatPassword", message = "Password do not match")
public class ChangePasswordDTO {

    @NotBlank
    @Size(min = 4, max = 50)
    private String oldPassword;

    @NotBlank
    @Size(min = 4, max = 50)
    private String newPassword;

    @NotBlank
    @Size(min = 4, max = 50)
    private String repeatPassword;

    public ChangePasswordDTO() {
    }

    public ChangePasswordDTO(String oldPassword, String newPassword, String repeatPassword) {
        this.oldPassword = oldPassword;
        this.newPassword = newPassword;
        this.repeatPassword = repeatPassword;
    }

    public String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getRepeatPassword() {
        return repeatPassword;
    }

    public void setRepeatPassword(String repeatPassword) {
        this.repeatPassword = repeatPassword;
    }
}
