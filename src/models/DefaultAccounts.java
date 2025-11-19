package models;

public class DefaultAccounts {

    public static void loadDefaults() {

        // ASSETS
        AccountManager.addAccount("Cash", AccountType.ASSET);
        AccountManager.addAccount("Petty Cash", AccountType.ASSET);
        AccountManager.addAccount("Accounts Receivable", AccountType.ASSET);
        AccountManager.addAccount("Inventory", AccountType.ASSET);
        AccountManager.addAccount("Prepaid Expenses", AccountType.ASSET);
        AccountManager.addAccount("Supplies", AccountType.ASSET);
        AccountManager.addAccount("Office Equipment", AccountType.ASSET);
        AccountManager.addAccount("Furniture & Fixtures", AccountType.ASSET);
        AccountManager.addAccount("Building", AccountType.ASSET);
        AccountManager.addAccount("Land", AccountType.ASSET);

        // LIABILITIES
        AccountManager.addAccount("Accounts Payable", AccountType.LIABILITY);
        AccountManager.addAccount("Salaries Payable", AccountType.LIABILITY);
        AccountManager.addAccount("Taxes Payable", AccountType.LIABILITY);
        AccountManager.addAccount("Interest Payable", AccountType.LIABILITY);
        AccountManager.addAccount("Unearned Revenue", AccountType.LIABILITY);
        AccountManager.addAccount("Loans Payable", AccountType.LIABILITY);

        // EQUITY
        AccountManager.addAccount("Owner's Capital", AccountType.EQUITY);
        AccountManager.addAccount("Owner's Drawings", AccountType.EQUITY);
        AccountManager.addAccount("Retained Earnings", AccountType.EQUITY);

        // EXPENSES
        AccountManager.addAccount("Fuel Expense", AccountType.EXPENSE);
        AccountManager.addAccount("Rent Expense", AccountType.EXPENSE);
        AccountManager.addAccount("Salaries Expense", AccountType.EXPENSE);
        AccountManager.addAccount("Utilities Expense", AccountType.EXPENSE);
        AccountManager.addAccount("Supplies Expense", AccountType.EXPENSE);
        AccountManager.addAccount("Maintenance Expense", AccountType.EXPENSE);
        AccountManager.addAccount("Insurance Expense", AccountType.EXPENSE);
        AccountManager.addAccount("Depreciation Expense", AccountType.EXPENSE);
        AccountManager.addAccount("Interest Expense", AccountType.EXPENSE);

        // REVENUE
        AccountManager.addAccount("Service Revenue", AccountType.INCOME);
        AccountManager.addAccount("Sales Revenue", AccountType.INCOME);
        AccountManager.addAccount("Interest Income", AccountType.INCOME);

        System.out.println("✔ Default accounts loaded.");
    }
}
