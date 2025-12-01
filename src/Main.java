import java.util.Scanner;

public class Main {
    static java.util.Random random = new java.util.Random();
    static Scanner input = new Scanner(System.in);
    static int accountNumber;
    static String password = "";
    static int balance = 0;
    static double minMultiplier = 0.5;
    static double maxMultiplier = 2.0;
    static String coinName = "";
    static Boolean depositDone = false;
    static Boolean withdrawalDone = false;
    static Boolean cryptoDone = false;
    static Boolean hasLoan = false;
    static int loanAmount = 0;
    static int loanDaysLeft = 0;
    static double loanInterestRate = 0.1;
    static Boolean accountBlocked = false;

    public static void main(String[] args) {

        System.out.println("Do you want to create an account (1 for Yes/2 for No) ?");
        int userChoice = input.nextInt();
        if (userChoice == 1) {
            accountProccess();

            System.out.println("Do you want to continue (1 for Yes/2 for No) ?");
            int continueChoice = input.nextInt();
            if (continueChoice == 1) {
                loginProccess();
                showMenu();
            }else {
                System.out.println("Exiting...");
                return;
            }
        }else if (userChoice == 2) {
            loginProccess();
            showMenu();
        }else {
            System.out.println("Wrong choice, please try again!");
        }
    }
    public static void accountProccess() {
        System.out.println("=== ACCOUNT MENU ===");
        System.out.print("1- Set your account number: ");
        System.out.print("2- Set your account password: ");
        System.out.print("3- Enter your initial balance: ");
        System.out.println("4- Exit");
        System.out.println();

        System.out.println("Set your account number: ");
        accountNumber = input.nextInt();

        System.out.println("Set your account password: ");
        password = input.next();

        System.out.println("Enter your initial balance: ");
        balance = input.nextInt();

        System.out.println("Account created successfully !\n");
    }
    public static void showMenu() {
        int choice = 0;
        while (choice != 6) {
            System.out.println("=== BANK MENU ===");
            System.out.println("1- Deposit");
            System.out.println("2- Withdraw");
            System.out.println("3- View Balance");
            System.out.println("4- Crypto Menu");
            System.out.println("5- Transaction History");
            System.out.println("6- Exit");
            System.out.println("7- Take Loan");
            System.out.println("8- Repay Loan");
            System.out.println("Enter your choice: ");
            System.out.println();

            choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Amount to deposit: ");
                int amount = input.nextInt();
                if (amount > 0) {
                    balance = balance + amount;
                    System.out.println("Deposited " + amount + " to your balance !\n");
                    System.out.println("New balance is now: " + balance);
                    depositDone = true;
                }else if (amount <= 0) {
                    System.out.println("Amount must be positive!\n");
                }
            }else if (choice == 2) {
                System.out.print("Amount to withdraw: ");
                int amount = input.nextInt();
                if (amount < 0 ) {
                    System.out.println("Amount must be positive!\n");
                }else if (amount > balance) {
                    System.out.println("Insufficient balance!\n");
                }else {
                    balance = balance - amount;
                    System.out.println("Withdrawn " + amount + " from your balance !\n");
                    withdrawalDone = true;
                }
            }else if (choice == 3) {
                System.out.println("Your current balance : " + balance);
            }else if (choice == 4) {
                cryptoMenu();
                cryptoDone = true;
            }else if (choice == 5) {
                System.out.println("=== TRANSACTION HISTORY ===");
                if (!depositDone && !withdrawalDone && !cryptoDone) {
                    System.out.println("You have no transactions yet.");
                }else {
                    if (depositDone) {
                        System.out.println("You deposited money.");
                    }
                    if (withdrawalDone) {
                        System.out.println("You withdrawn money.");
                    }
                    if (cryptoDone) {
                        System.out.println("You played crypto");
                    }
                    System.out.println();
                }
            }else if (choice == 6) {
                System.out.println("Exiting...");
            }else if (choice == 7) {
                if (accountBlocked == true) {
                    System.out.println("Your account is blocked, you cannot take a loan!");
                    return;
                }
                if (hasLoan == true) {
                    System.out.println("You already have a loan, pay it first!");
                    return;
                }

                System.out.println("How much loan do you want to take ?");
                loanAmount = input.nextInt();
                hasLoan = true;
                System.out.println("Your loan is taken successfully !\n");
                balance = loanAmount + balance;
            }else if (choice == 8) {
                if (hasLoan == false) {
                    System.out.println("You don't have any active loan.");
                    return;
                }
                if (hasLoan == true) {
                    int totalDebt = (int) Math.round(loanAmount * (1 + loanInterestRate));
                    System.out.println("Your total debt is " + totalDebt + ".");
                    System.out.println("Do you want to pay it now ?");
                    System.out.println("1 for Yes/2 for No");
                    int loanPaymentChoice = input.nextInt();
                    if (loanPaymentChoice == 1) {
                        System.out.println("Your payment has been successfull!");
                        balance = balance - totalDebt;
                        loanAmount = 0;
                        hasLoan = false;
                    }
                    if (loanPaymentChoice == 2) {
                        System.out.println("Please take action, as soon as possible!");
                    }
                    if (totalDebt <= 0) {
                        System.out.println("Insufficient balance to pay your loan!\n");
                        return;
                    }
                }
            }
        }

    }
    public static void loginProccess() {
        System.out.println("=== LOGIN MENU ===");
        int attemtps = 0;

        while (attemtps < 3) {
            System.out.print("Enter your account number: ");
            int enteredAccountNumber = input.nextInt();

            System.out.println("Enter your account password: ");
            String enteredAccountPassword = input.next();

            if (enteredAccountNumber == accountNumber && enteredAccountPassword.equals(password)) {
                System.out.println("Login successful!\n");
                return;
            }else {
                attemtps++;
                System.out.println("Wrong info, please try again!");
                System.out.println("Attempts(You have only three chance) : " + attemtps);
            }
        }
        System.out.println("Too many failed attempts, Account blocked. ");
        System.exit(0);
    }
    public static void cryptoMarket() {
        System.out.println("=== CRYPTO MENU ===");
        System.out.println("You can gamble your money here. It may grow or shrink!");
        System.out.println("Your current balance : " + balance);
        System.out.println("How much do you want to invest in " + coinName + "?");
        int invest = input.nextInt();

        if (invest > balance) {
            System.out.println("Your balance must be larger than invest!");
            return;
        }else if (invest <= 0) {
            System.out.println("Investment amount must be positive!");
            return;
        }

        balance = balance - invest;

        double multiplier = minMultiplier + random.nextDouble() * (maxMultiplier - minMultiplier);

        int result = (int) Math.round(invest * multiplier);

        balance = balance + result;

        System.out.println("Crypto multiplier: " + multiplier);
        System.out.println("You invested: " + invest);
        System.out.println("You got back: " + result);
        System.out.println("Your current balance is now: " + balance);
    }
    public static void cryptoMenu() {
        System.out.println("=== CRYPTO MENU ===");
        System.out.println("1- BTC");
        System.out.println("2- ETH");
        System.out.println("3- DOGE");
        System.out.println("Enter your choice: ");
        int coinChoice = input.nextInt();


        if (coinChoice == 1) {
            minMultiplier = 0.1;
            maxMultiplier = 1.9;
            coinName = "BTC";

        }else if (coinChoice == 2) {
            minMultiplier = 0.5;
            maxMultiplier = 1.0;
            coinName = "ETH";

        }else if (coinChoice == 3) {
            minMultiplier = 0.3;
            maxMultiplier = 1.2;
            coinName = "DOGE";

        }else {
            System.out.println("Invalid choice. Please try again!");
            return;
        }

        cryptoMarket();
    }

}
