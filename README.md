This project is a console-based simulation of an Automated Teller Machine (ATM) built entirely in Java. It showcases object-oriented programming (OOP) principles by encapsulating all ATM functionalities within a dedicated ATM class. The application provides a secure and interactive command-line interface for users to manage their bank accounts, demonstrating core banking operations in a clean and efficient manner.

Features
This ATM application comes with a complete set of features to simulate a real-world banking experience:

User Authentication: A secure login system that requires a valid User ID and PIN. The system denies access after incorrect credentials are provided, ensuring account security.

Transaction History: Keeps a detailed and persistent record of all transactions. Users can view their full history, which includes deposits, withdrawals, and transfers, to track their account activity.

Withdraw: Allows users to withdraw cash from their account. The system performs real-time balance checks to ensure that the withdrawal amount does not exceed the available funds, preventing overdrafts.

Deposit: Enables users to deposit money directly into their account. The application validates that the entered amount is a positive number before updating the balance.

Transfer: Facilitates the transfer of funds to another recipient. Similar to the withdrawal function, this feature checks for sufficient balance before the transaction is processed.

Check Balance: Users can quickly check their current account balance at any time from the main menu.

Interactive Menu: The application is driven by a user-friendly, numbered menu that simplifies navigation and makes the user experience intuitive and straightforward.

Colored Console Output: To enhance readability and user feedback, the console output is color-coded. Successful transactions are displayed in green, errors or invalid actions in red, and general information in cyan or yellow.

