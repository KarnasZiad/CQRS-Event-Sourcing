package ziad.ziad.demoaxon.commons.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import ziad.ziad.demoaxon.query.entities.Account;
import ziad.ziad.demoaxon.query.entities.Operation;

import java.util.List;
@AllArgsConstructor @Getter
public class AccountStatement {
    private Account account;
    private List<Operation> operations;
}
