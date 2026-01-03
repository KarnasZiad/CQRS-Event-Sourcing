package ziad.ziad.demoaxon.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import ziad.ziad.demoaxon.commons.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class UpdateAccountStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private AccountStatus accountStatus;
}
