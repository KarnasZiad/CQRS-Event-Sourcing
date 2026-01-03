package ziad.ziad.demoaxon.commons.events;

import ziad.ziad.demoaxon.commons.enums.AccountStatus;

public record AccountCreatedEvent(String accountId, double initialBalance, String currency, AccountStatus accountStatus) {
}
