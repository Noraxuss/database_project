package database.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum SystemRole {

    SYSTEM_ADMIN,
    COMPANY_ADMIN,
    USER

}
