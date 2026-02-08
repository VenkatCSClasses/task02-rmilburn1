# BankAccount class

## Overview

You are building a class for a BankAccout object. The account object will hold a valid email (String) and a monetary balance (double). The BankAccount class will contain seven additional methods. A separate file will contain tests for each BankAccount function.

## Design Principles

Pure functions only. No side effects, no I/O. Function parameters are always passed explicitly.

Strings are UTF-8. All string inputs and outputs are UTF-8 encoded.

All strings will be in English only.

Deterministic. Given the same inputs, functions always return the same output. No randomness, no environment-dependent behavior.

Only implement functions defined within spec.md.

## Output Structure

Generate the minimal files needed to use and test the library. Do not create package distribution scaffolding.

Do generate:
Library source file BankAccount
Test file BankAccountTest

Do not generate:
Any CI/CD configuration, GitHub Actions, etc.
The goal is a working implementation that can be copied into a project, not a publishable package.

## Functions

### Constructor
Parameters: 
1. String email
2. double balance

This function takes in the two parameters. It checks that the email is valid using isEmailValid(). It checks that the balance is valid using isAmountValid(). An error with an error message is thrown if either case is not valid. If both cases are satisfied, a BankAccount object is created with the passed-in email and balance.

Nothing is returned.

### getBalance

When called on an instance of a BankAccount object, the instance's balance is returned as a double.

### getEmail

When called on an instance of a BankAccount object, the instance's email is returned as a string.

### withdraw
Parameters:
1. double amount

This function is called on an instance of a BankAccount object. It takes in a double representing the amount to be withdrawn from the account. The function ensures the amount is valid using isAmountValid(). If it is not, the function should throw an error with a short error message. It also checks that the amount is less than or equal to the balance. If it is not, the function should throw an error with a short error message.

If both cases are valid, the function should subtract amount from the object's balance.

Nothing is returned.

### deposit
Parameters:
1. double amount

This function is called on an instance of a BankAccount object. It takes in a double representing the amount to be deposited into the account. The function ensures the amount is valid using isAmountValid(). If it is not, the function should throw an error with a short error message.

If the amount is valid, the function should add the amount to the object's balance.

Nothing is returned.

### transfer
Parameters:
1. double amount
2. BankAccount destination

This function takes in a double representing a monetary amount and a BankAccount object representing the destination of the transfer. If the amount is considered valid (using isAmountValid()), the amount should be withdrawn from the BankAccount and deposited in the destination.

Nothing is returned

### isEmailValid
Parameters:
1. String email

This function takes in a String representing an email. It checks that the email satisfies the cases listed below under "Email Cases" and returns true if all cases are met. The function returns false if any condition is not met.

Email Cases:
1. The email contains exactly one @ symbol
2. The domain of the email (after the @ symbol, before the . symbol) is at least one character long
3. The suffix (after the domain and . symbol) is at least two characters long
4. The email cannot be an empty string
5. The email cannot contain any of the following characters: !#$%^&*()+=~`'":;?/<>|\
6. The email cannot contain a space
7. The prefix (before the @ symbol) must contain at least one character
8. The prefix can contain the symbols -_. but they cannot be the first or last symbols in the prefix
9. There can be no repeated special characters anywhere (no .. or __ or --)

### isAmountValid
Parameters:
1. double amount

This function takes in a double representing a monetary amount. It checks that the amount satisfies the cases listed below under "Amount Cases" and returns true if all cases are met. The function returns false if any condition is not met.

Amount Cases:
1. The amount is not negative
2. The amount has no more than two decimal places (if the value ends in several zeroes, e.g. 1.00000, this is acceptable).

## Implementation Checklist

Before considering the implementation complete, make sure:

* All eight functions are implemented
* All tests.yaml tests are implemented
* All tests.yaml tests pass
* No excess code is generated (there should only be eight functions in BankAccount.java)