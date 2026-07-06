import java.util.ArrayList;
import java.util.Scanner;

public class AccountTest {


    public static void errorPinMessage() {
    System.out.println("Invalid PIN. PIN must be exactly 4 digits.");
    System.out.print("Re enter your PIN: ");
       }

    public static void errorAccountNumberMessage() {
    System.out.println("Invalid Account Number. Account Number must be exactly 10 digits.");
    System.out.print("Re enter your Account Number: ");
      }

    public static void accountMissingMessage() {
    System.out.println("Account number not found.");
    System.out.print("Re enter your Account Number: ");
     }

    public static void incorrectPinMessage() {
    System.out.println("Incorrect PIN.");
    System.out.print("Enter your PIN again: ");
     }

    public static void errorAmountMessage() {
    System.out.println("Amount must be higher than 0.");
    System.out.print("Enter amount again: ");
     }

   
     public static void main(String[] args) {

         Scanner input = new Scanner(System.in);

         String[] options = { "Create Account", "Deposit", "Transfer", "Withdrawal", "Change Pin", "Check balance",
                 "Deactivation", };
         ArrayList<Account> accounts = new ArrayList<>();

         System.out.println("Welcome To David Bank");
         System.out.println("================================");

         String answer = "yes";
         while (answer.equalsIgnoreCase("yes")) {

             int count = 1;

             for (int index = 0; index < options.length; index++) {
                 System.out.printf("%d.%s%n", count, options[index]);
                 count++;
             }

             System.out.print("\nSelect an option: ");
             int choice = input.nextInt();
             input.nextLine();

               Account account = new Account();
               double amount;

         switch (choice) {

           case 1:
          account = new Account();

          System.out.println("\n========== Create Your Account ============");
          System.out.println("------------------------------------------");

          System.out.print("Enter  Your Full Name: ");
          String fullName = input.nextLine();
          account.setFullName(fullName);

          System.out.print("Enter Your BVN: ");
          String bvn = input.nextLine();

          while (!account.validateBvn(bvn)) {
          System.out.println("Invalid BVN. BVN must not be less or higher than 11 digits.");
          System.out.print("Re Enter Your BVN: ");
          bvn = input.nextLine();
                     }

           for (int index = 0; index < accounts.size(); index++) {

           if (accounts.get(index).getBvn().equals(bvn)) {

            System.out.println("BVN already exists.");
            System.out.print("Enter another BVN: ");
            bvn = input.nextLine();

              break;
                         }
                     }

            account.setBvn(bvn);

            System.out.print("Set-up a 4-digit PIN: ");
            String pin = input.nextLine();

            while (!account.validatePin(pin)) {
             errorPinMessage();
             pin = input.nextLine();
                     }

              account.setPin(pin);

                     System.out.println("\nAccount Created Successfully");
                     System.out.println("================================");
                     System.out.println("Full Name      : " + account.getFullName());
                     System.out.println("Account Number : " + account.getAccountNumber());
                     System.out.println("BVN            : " + account.getBvn());
                     System.out.println("PIN            : " + account.getPin());
                     System.out.println("Balance        : " + account.getBalance());
                     System.out.println("Status         : " + account.getActive());

               accounts.add(account);

                break;

            case 2:

         System.out.println("========== Deposit Money ==========");
         System.out.println("--------------------------------------");

         System.out.print("Enter your Account Number: ");
         String accountNumber = input.nextLine();

         while (!account.validateAccountNumber(accountNumber)) {
         errorAccountNumberMessage();
         accountNumber = input.nextLine();
                    }

          for (int index = 0; index < accounts.size(); index++) {

          account = accounts.get(index);

         if (account.verifyAccountNumber(accountNumber)) {

         System.out.print("Enter your PIN: ");
         pin = input.nextLine();

         while (!account.validatePin(pin)) {
            errorPinMessage();
            pin = input.nextLine();
                      }

              while (!account.verifyPin(pin)) {
              incorrectPinMessage();
              pin = input.nextLine();
                         }

             System.out.print("Enter amount: ");
              amount = input.nextDouble();

            while (!account.validateAmount(amount)) {
              errorAmountMessage();
              amount = input.nextDouble();

                 }

               input.nextLine();

               account.deposit(amount);

                             System.out.println("\nMoney Deposited Successfully");
                             System.out.println("================================");
                             System.out.println("Full Name   : " + account.getFullName());
                             System.out.println("Balance     : " + account.getBalance());
                             System.out.println("Status      : " + account.getActive());

                             break;

                         }
                     }

                     break;

                        case 3:

              System.out.println("========== Transfer ==========");
              System.out.println("---------------------------------");

             System.out.print("Enter your Account Number: ");
             accountNumber = input.nextLine();

             while (accountNumber.length() != 10) {
             errorAccountNumberMessage();
             accountNumber = input.nextLine();
                    }

              for (int index = 0; index < accounts.size(); index++) {

               Account sender = accounts.get(index);

               if (sender.verifyAccountNumber(accountNumber)) {

                 System.out.print("Enter your PIN: ");
                    pin = input.nextLine();

                  while (!sender.validatePin(pin)) {
                   errorPinMessage();
                   pin = input.nextLine();
                            }

                 while (!sender.verifyPin(pin)) {
                 incorrectPinMessage();
                 pin = input.nextLine();
                           }

                 System.out.print("Enter The Receiver's Account Number: ");
                  String receiverAccount = input.nextLine();

                  while (receiverAccount.length() != 10) {
                  errorAccountNumberMessage();
                  receiverAccount = input.nextLine();
                             }

                   if (sender.verifyAccountNumber(receiverAccount)) {
                   System.out.println("You cannot transfer money to the same account.");
                    break;
                             }

                    for (count = 0; count < accounts.size(); count++) {

                     Account receiver = accounts.get(count);

                      if (receiver.verifyAccountNumber(receiverAccount)) {

                      System.out.print("Enter amount: ");
                       amount = input.nextDouble();

                        while (!sender.validateAmount(amount)) {
                         errorAmountMessage();
                         amount = input.nextDouble();
                                     }

                           input.nextLine();

                          sender.transfer(receiver, amount);

                                     System.out.println("================================");
                                     System.out.println("Sender Balance   : " + sender.getBalance());
                                     System.out.println("Receiver Balance : " + receiver.getBalance());

                                     break;
                                 }
                             }

                             break;
                         }
                     }

                     break;


           

                                 case 4:

                     System.out.println("========== Withdrawal ==========");
                     System.out.println("---------------------------------");

                     System.out.print("Enter your Account Number: ");
                     accountNumber = input.nextLine();

                     while (accountNumber.length() != 10) {
                         errorAccountNumberMessage();
                         accountNumber = input.nextLine();
                     }

                     for (int index = 0; index < accounts.size(); index++) {

                          account = accounts.get(index);

                         if (account.verifyAccountNumber(accountNumber)) {

                             System.out.print("Enter your PIN: ");
                             pin = input.nextLine();

                             while (!account.validatePin(pin)) {
                                 errorPinMessage();
                                 pin = input.nextLine();
                             }

                             while (!account.verifyPin(pin)) {
                                 incorrectPinMessage();
                                 pin = input.nextLine();
                             }

                             System.out.print("Enter amount: ");
                             amount = input.nextDouble();

                             while (!account.validateAmount(amount)) {
                                 errorAmountMessage();
                                 amount = input.nextDouble();
                             }

                             input.nextLine();

                             account.withdraw(amount);

                             System.out.println("================================");
                             System.out.println("Full Name : " + account.getFullName());
                             System.out.println("Balance   : " + account.getBalance());

                             break;
                         }
                     }

                     break;

             case 5:

         System.out.println("========== Change Pin ==========");
         System.out.println("---------------------------------");

        System.out.print("Enter your Account Number: ");
         accountNumber = input.nextLine();

         while (accountNumber.length() != 10) {
         errorAccountNumberMessage();
           accountNumber = input.nextLine();
                     }

           for (int index = 0; index < accounts.size(); index++) {

            account = accounts.get(index);

          if (account.verifyAccountNumber(accountNumber)) {

             System.out.print("Enter your PIN: ");
             pin = input.nextLine();

               while (!account.validatePin(pin)) {
               errorPinMessage();
                pin = input.nextLine();
                     }

             while (!account.verifyPin(pin)) {
               incorrectPinMessage();
              pin = input.nextLine();
                             }

               System.out.print("Enter Your New PIN: ");
               String newPin = input.nextLine();

                while (!account.validatePin(newPin)) {
                errorPinMessage();
                 newPin = input.nextLine();
                           }

                  account.changePin(newPin);

                             break;
                         }
                     }

                     break;

                 case 6:

                     System.out.println("========== Check Balance ==========");
                     System.out.println("-----------------------------------");

                     System.out.print("Enter your Account Number: ");
                     accountNumber = input.nextLine();

                     while (accountNumber.length() != 10) {
                         errorAccountNumberMessage();
                         accountNumber = input.nextLine();
                     }

                     for (int index = 0; index < accounts.size(); index++) {

                         account = accounts.get(index);

                         if (account.verifyAccountNumber(accountNumber)) {

                             System.out.print("Enter your PIN: ");
                             pin = input.nextLine();

                             while (!account.validatePin(pin)) {
                                 errorPinMessage();
                                 pin = input.nextLine();
                             }

                             while (!account.verifyPin(pin)) {
                                 incorrectPinMessage();
                                 pin = input.nextLine();
                             }

                             System.out.println("\n========== Account Details ==========");
                             System.out.println("Full Name      : " + account.getFullName());
                             System.out.println("Account Number : " + account.getAccountNumber());
                             System.out.println("Balance        : " + account.getBalance());
                             System.out.println("Status         : " + account.getActive());

                             break;
                         }
                     }

                     break;

                 case 7:

         System.out.println("========== Deactivate Account ==========");
         System.out.println("-----------------------------------------");

         System.out.print("Enter your Account Number: ");
         accountNumber = input.nextLine();

         while (accountNumber.length() != 10) {
         errorAccountNumberMessage();
         accountNumber = input.nextLine();
                     }

        for (int index = 0; index < accounts.size(); index++) {

         account = accounts.get(index);

         if (account.verifyAccountNumber(accountNumber)) {

          System.out.print("Enter your PIN: ");
          pin = input.nextLine();

           while (!account.validatePin(pin)) {
            errorPinMessage();
            pin = input.nextLine();
                             }

           while (!account.verifyPin(pin)) {
            incorrectPinMessage();
             pin = input.nextLine();
                             }

        System.out.print("Do you want to deactivate your account? (yes/no): ");
        String deactivate = input.nextLine();

           if (deactivate.equalsIgnoreCase("yes")) {
               account.deactivate();
               } else {
              System.out.println("Account deactivation cancelled.");
                             }

                             break;
                         }
                     }

                     break;

                        }

                     System.out.print("\nDo you want to continue? (yes/no): ");
                     answer = input.nextLine();

                     if (answer.equalsIgnoreCase("no")) {
                         System.out.println("\nThanks for banking with us.");

                     }
             }

         }

     }
 
