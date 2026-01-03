package ziad.ziad.demoaxon.query.handlers;

import io.axoniq.axonserver.grpc.SerializedObject;
import io.axoniq.axonserver.grpc.event.Event;
import lombok.extern.slf4j.Slf4j;
import ziad.ziad.demoaxon.commons.dtos.AccountStatement;
import ziad.ziad.demoaxon.commons.dtos.OperationDTO;
import ziad.ziad.demoaxon.query.dtos.AccountEvent;
import ziad.ziad.demoaxon.query.entities.Account;
import ziad.ziad.demoaxon.query.entities.Operation;
import ziad.ziad.demoaxon.query.queries.GetAccountStatement;
import ziad.ziad.demoaxon.query.queries.GetAllAccounts;
import ziad.ziad.demoaxon.query.queries.WatchEventQuery;
import ziad.ziad.demoaxon.query.repository.AccountRepository;
import ziad.ziad.demoaxon.query.repository.OperationRepository;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.eventhandling.GenericDomainEventMessage;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class AccountQueryHandler {
    private AccountRepository accountRepository;
    private OperationRepository operationRepository;

    public AccountQueryHandler(AccountRepository accountRepository, OperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }
    @QueryHandler
    public List<Account> on(GetAllAccounts query){
        return accountRepository.findAll();
    }
    @QueryHandler
    public AccountStatement on(GetAccountStatement query){
        Account account = accountRepository.findById(query.getAccountId()).get();
        List<Operation> operations = operationRepository.findByAccountId(query.getAccountId());
        return new AccountStatement(account, operations);
    }

    @QueryHandler
    public AccountEvent on(WatchEventQuery query){
        return AccountEvent.builder().build();
    }


}
