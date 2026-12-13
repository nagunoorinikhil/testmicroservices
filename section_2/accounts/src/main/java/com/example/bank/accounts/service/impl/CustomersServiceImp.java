package com.example.bank.accounts.service.impl;

import com.example.bank.accounts.dto.AccountsDto;
import com.example.bank.accounts.dto.CardsDto;
import com.example.bank.accounts.dto.CustomerDetailsDto;
import com.example.bank.accounts.dto.LoansDto;
import com.example.bank.accounts.entity.Accounts;
import com.example.bank.accounts.entity.Customer;
import com.example.bank.accounts.exception.ResourceNotFoundException;
import com.example.bank.accounts.mapper.AccountsMapper;
import com.example.bank.accounts.mapper.CustomerMapper;
import com.example.bank.accounts.repository.AccountsRepository;
import com.example.bank.accounts.repository.CustomerRepository;
import com.example.bank.accounts.service.ICustomersService;
import com.example.bank.accounts.service.client.CardsClient;
import com.example.bank.accounts.service.client.LoansClient;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomersServiceImp implements ICustomersService {

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;
    private CardsClient cardsClient;
    private LoansClient loansClient;


    @Override
    public CustomerDetailsDto fetchCustomerDetails(String mobileNumber, String correlationId) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber)
        );
        Accounts accounts = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "customerId", customer.getCustomerId().toString())
        );

        CustomerDetailsDto customerDetailsDto = CustomerMapper.mapToCustomerDetailsDto(customer, new CustomerDetailsDto());
        customerDetailsDto.setAccountsDto(AccountsMapper.mapToAccountsDto(accounts, new AccountsDto()));

        ResponseEntity<LoansDto> loansDtoResponseEntity = loansClient.fetchLoanDetails(correlationId,mobileNumber);
        customerDetailsDto.setLoansDto(loansDtoResponseEntity.getBody());

        ResponseEntity<CardsDto> cardsDtoResponseEntity = cardsClient.fetchCardDetails(correlationId,mobileNumber);
        customerDetailsDto.setCardsDto(cardsDtoResponseEntity.getBody());

        return customerDetailsDto;

    }
}