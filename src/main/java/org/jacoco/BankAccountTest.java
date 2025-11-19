package org.jacoco;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Assertions.assertThrows;

public class BankAccountTest {
    BankAccount account;

    @BeforeEach
    void setup()
    {
        account = new BankAccount();
    }

    void constructorInitialisation()
    {
        account = new BankAccount("ACC12345", "Rio", 100);
        assertEquals("Acc12345", account.getAccNo());
        assertEquals("Rio", account.getName());
        assertEquals(100, account.getBalance());
    }
    @test
    void constructorInitialisation()
    {
        Exception ex = assertThrows(IllegalArguementException.class, () -> new BankAccount("ACC12345", "Rio", -100));
        assertEquals("Balance must be greater than 0", ex.getMessage());
    }
}