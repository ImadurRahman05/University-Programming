Imad Finance Tracker

Imad Finance Tracker is a Java application created for my Introduction to Programming module at Manchester Metropolitan University.
The application allows users to manage their finances by recording income, expenses and spending budgets. It also includes Islamic finance features such as a Zakat calculator and Sadaqah tracker.
The program runs through a console menu where users select different options.

Features
- Add Income: Record income with a description and amount.
- Add Expense: Record expenses and select a category such as Food, Bills, Transport, Shopping or Charity.
- View Transactions: Display all recorded income and expenses.
- Financial Summary: View total income, expenses, remaining balance and spending by category.
- Spending Budget: Set a budget and check whether spending is within the limit.
- Zakat Calculator: Calculate an estimated Zakat amount based on eligible wealth, liabilities and the Nisab threshold.
- Sadaqah Tracker: View charity donations and calculate the total donated.

Islamic Finance Features Explained
Islam places importance on managing money responsibly and helping those in need. I wanted to include some of these principles in my application to make it different from a standard finance tracker.

What is Zakat?
Zakat is one of the Five Pillars of Islam. It is a compulsory form of charitable giving for Muslims who meet certain financial conditions.
For many types of wealth, Zakat is calculated at **2.5% of eligible wealth**.
For example, if someone has £10,000 of eligible wealth and meets the necessary conditions:
£10,000 × 2.5% = £250 Zakat
Zakat is not based simply on someone's salary. It is based on eligible wealth, which can include cash, savings, gold, silver and certain investments.

What is Nisab?
Nisab is the minimum amount of eligible wealth a Muslim must possess for Zakat to become obligatory, subject to other conditions.
The threshold is traditionally calculated using the value of gold or silver.
For example, if the Nisab threshold is £5,000:
- Someone with £3,000 of eligible wealth would be below the threshold.
- Someone with £10,000 of eligible wealth would be above the threshold.

The Nisab value changes with gold and silver prices. My application allows users to enter a Nisab value rather than automatically obtaining one.

What is the Islamic Lunar Calendar?
The Islamic calendar, also called the Hijri calendar, follows the cycles of the Moon rather than the Sun.
A lunar year lasts approximately **354 or 355 days**, compared with 365 or 366 days in a Gregorian year.
For many forms of Zakat, an Islamic lunar year must pass from when a person first meets the relevant Nisab condition. This period is known as a **Hawl**.
For example, if a person first reaches Nisab, the relevant Zakat anniversary is generally assessed one Islamic lunar year later.
The exact rules depend on the circumstances and Islamic school of thought.

How My Zakat Calculator Works
The application asks the user to enter:

1. Cash and savings.
2. Value of gold and silver.
3. Zakatable investments.
4. Eligible liabilities.
5. Current Nisab threshold.
6. Whether the relevant lunar-year condition has been met.

The program then calculates:
Net Zakatable Wealth = Total Eligible Assets − Eligible Liabilities**

If the wealth meets or exceeds Nisab and the user confirms the lunar-year requirement, the application estimates Zakat at 2.5%.
For example:
| Item | Amount |
| Cash and savings | £10,000 |
| Gold and silver | £1,000 |
| Zakatable investments | £1,000 |
| Eligible liabilities | £5,000 |
| Net zakatable wealth | £7,000 |
| Example Nisab threshold | £5,000 |
| Estimated Zakat (2.5%) | £175 |

This is a simplified educational calculation. The application does not automatically check whether the lunar year has passed, determine which investments qualify or apply every detailed Islamic ruling.

What is Sadaqah?
Sadaqah refers to voluntary charitable giving in Islam.
Unlike Zakat, which is obligatory when its conditions are met, Sadaqah can be given voluntarily at any time and does not have a fixed percentage.
For example, someone might donate £10 to a food bank or £20 to a mosque.

In my application, users can record these donations by adding an expense and selecting the Charity category.
The Sadaqah Tracker then displays the recorded donations and calculates the total amount donated.

This is a simplified system, as the application does not currently distinguish between different types of charity, such as voluntary Sadaqah and obligatory Zakat payments.

Programming Concepts Used
The application uses the following Java concepts:
- Variables and data types
- User input using Scanner
- if/else and switch statements
- for and while loops
- Methods
- Arrays
- Classes and objects
- Constructors and getter methods
- Input validation

 Project Files

- FinanceTracker.java – Main application and menu.
- Transaction.java – Class used to store transaction information.
- TransactionTest.java – Basic automated testing.
- .gitignore – Prevents compiled Java files from being uploaded to GitHub.

How to Run
Open the project folder in Visual Studio Code and run the following commands in the terminal:

bash
javac FinanceTracker.java Transaction.java
java FinanceTracker


The application menu will appear, allowing users to select an option from 1 to 8.

Testing
I created a test plan containing positive and negative test cases to check that the application works correctly.
The test plan includes test steps, expected results, actual results and pass/fail statuses.
I also created a basic automated test using Java.
To run the automated test:

bash
javac Transaction.java TransactionTest.java
java -ea TransactionTest


The '-ea' option enables Java assertions.

Version Control
I used Git and GitHub to track changes throughout development.
I started with a basic finance tracker and gradually added features. I also updated existing code, improved input validation and replaced the original transaction arrays with a Transaction class.
This is the github Repo link: https://github.com/ImadurRahman05/University-Programming

Limitations
- Transactions are deleted when the application closes.
- The application can store a maximum of 100 transactions.
- The spending budget is based on the current session.
- The Zakat calculator provides a simplified estimate and does not calculate Nisab automatically.
- The application does not track lunar dates or automatically determine Zakat eligibility.

Conclusion
This project helped me practise Java programming concepts and understand how they can be used to create a working application.

It also allowed me to combine my interest in personal finance with Islamic financial principles, which is especially important for me as an apprentice, while developing my skills in testing, debugging and version control.
