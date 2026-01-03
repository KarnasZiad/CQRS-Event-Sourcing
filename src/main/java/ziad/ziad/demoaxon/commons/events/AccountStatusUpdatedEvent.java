package ziad.ziad.demoaxon.commons.events;

import ziad.ziad.demoaxon.commons.enums.AccountStatus;

public record AccountStatusUpdatedEvent(String accountId, AccountStatus fromStatus, AccountStatus toStatus) {
}
