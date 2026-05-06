import java.util.Scanner;

public class AtmPr {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double balance;
        int enteredPin;
        int attempts = 3;
        boolean accessGained = false;


        BankAccount acc1 = new BankAccount(5000, 1234);
        while (attempts > 0) {
            System.out.print("Enter Account Pin: ");
            enteredPin = sc.nextInt();

            if (acc1.verifyPin(enteredPin)) {
                accessGained = true;
                break;
            }
            else {
                attempts--;
                System.out.println("\nYou have entered wrong pin");
                System.out.printf("You have %d attempts left\n", attempts);
            }

        }
            if (!accessGained) {
                System.out.println("Account Freezed Temporarily");
            }
            else {
                boolean isRunning = true;
                do {

                    int option;
                    double deposit;
                    double withdraw;

                    System.out.println("\n*******************************************");
                    System.out.println("1.Check Balance 2.Deposit 3.Withdraw 4.Exit ");
                    System.out.println("*******************************************");

                    System.out.print("Choose an option(1-4): ");
                    option = sc.nextInt();
                    switch (option) {
                        case 1:
                            System.out.println("\nYour Account Balance Is: " + acc1.getBalance());
                            break;
                        case 2:
                            System.out.print("\nEnter Amount To Deposit: ");
                            deposit = sc.nextDouble();
                            if (!acc1.depositAmount(deposit)) {
                                System.out.println("Please Enter Valid Deposit Amount!!!");
                                break;
                            } else {
                                System.out.printf("You have deposited %.2f Amount", deposit);
                                System.out.printf("\nYou're Updated Balance is %.2f", acc1.getBalance());
                                System.out.println();
                                break;
                            }
                        case 3:
                            System.out.print("\nEnter Amount To Withdraw: ");
                            withdraw = sc.nextDouble();
                            if (!acc1.withdrawAmount(withdraw)) {
                                System.out.println("Please Enter Valid Withdraw Amount!!!");
                                break;
                            } else {
                                System.out.printf("You have Withdrawn %.2f Amount", withdraw);
                                System.out.printf("\nYou're Remaining Balance is %.2f", acc1.getBalance());
                                System.out.println();
                                break;
                            }
                        case 4:
                            System.out.println("\nYou choose to Exit....");
                            System.out.println("Thank You For Using Our Services!!!");
                            System.out.println("Exiting........");
                            isRunning = false;
                            break;
                        default:
                            System.out.println("\nInvalid Option!!!!!");
                            System.out.println("Try Again.........");
                            break;
                    }

                } while (isRunning);
            }
            sc.close();
        }
    }

