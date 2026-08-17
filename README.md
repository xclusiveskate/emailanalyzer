# Email Analyser

A simple Java CLI application that analyzes and validates email addresses using basic Java String manipulation.

## Features

- Removes leading and trailing whitespace
- Converts email addresses to lowercase
- Extracts the username
- Extracts the email domain
- Checks for the presence of `@`
- Detects multiple `@` symbols
- Checks for an empty username
- Checks for an empty domain
- Performs basic domain validation
- Identifies Gmail accounts

## Technologies Used

- Java
- Java `String` API
- Java `Scanner`
- Command Line Interface (CLI)

## Concepts Practiced

This project was built to practice fundamental Java String operations and control flow.

Key concepts include:

- `String`
- `trim()`
- `toLowerCase()`
- `contains()`
- `indexOf()`
- `lastIndexOf()`
- `substring()`
- `isEmpty()`
- `equals()`
- `if / else if / else`
- `Scanner`
- Basic input validation

## How It Works

The user enters an email address.

The program:

1. Removes unnecessary whitespace.
2. Converts the email to lowercase.
3. Checks whether the email contains `@`.
4. Checks whether more than one `@` exists.
5. Extracts the username and domain.
6. Validates that both username and domain exist.
7. Checks whether the domain contains a dot.
8. Determines whether the email is a Gmail account.

## Examples

### Example 1 — Gmail Account

**Input:**

```text
Enter your email address: AFOLABI@GMAIL.COM

**Output:**
```text
Username: afolabi
Domain: gmail.com
Gmail account: true


### Example 2 — Non - Gmail Account

**Input:**
```text

Enter your email address: ayo@yahoo.com

**Output:**
```text
Username: ayo
Domain: yahoo.com
Gmail account: false


### Example 3 — Non - Gmail Account

**Input:**

```text
Enter your email address: afolabi

**Output:**
```text
@ missing





##Limitations

-This project performs basic email validation for learning purposes.

-It does not implement the complete email specification or use regular expressions.

-For production applications, email validation should be handled using more robust validation techniques and appropriate libraries.




##Future Improvements

Possible improvements include:
    -Regular expression validation
    -Better error messages
    -Support for multiple email providers
    -Continuous input until the user chooses to exit
    -Unit tests
    -Refactoring validation logic into separate methods
    -Converting the project into a Maven project


    Author:

        Afolabi Abdullahi

        Built as part of my journey toward becoming a Java Backend Engineer.