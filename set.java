class Account {
    private long acc_No;
    private String name;
    private int amount;

    public long getAcc_No() {
        return acc_No;
    }

    public void setAcc_No(long acc_No) {
        if (String.valueOf(acc_No).length() == 10) {
            this.acc_No = acc_No;
        } else {
            System.out.println("Invalid Account Number! It must be 10 digits.");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Invalid Name! Name cannot be empty.");
        }
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        if (amount >= 0) {
            this.amount = amount;
        } else {
            System.out.println("Invalid Amount! Cannot be negative.");
        }
    }
}

class Main {
    public static void main(String[] args) {
        Account acc = new Account();

        acc.setAcc_No(7777777777L); // 10-digit account number
        acc.setName("Taher Khan");
        acc.setAmount(50000);

        System.out.println("Account Number: " + acc.getAcc_No());
        System.out.println("Account Holder Name: " + acc.getName());
        System.out.println("Amount: " + acc.getAmount());
    }
}
