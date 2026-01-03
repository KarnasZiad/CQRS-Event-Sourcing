package ziad.ziad.demoaxon.commons.dtos;

import ziad.ziad.demoaxon.commons.enums.AccountStatus;

public record UpdateAccountStatusDTO(String accountId, AccountStatus accountStatus) {
}
