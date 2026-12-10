package pk.qist.retailer.ui.retailer

internal val preferencesScreens = listOf(
    Screen(
        Route.PlanEdit,
        "Plan · add or edit",
        "Edit plan",
        listOf(
            Stack(
                Field("Plan name", "6 months", ""),
                Stack(
                    Copy("Paid"),
                    Choices(listOf("Weekly", "Every 2 weeks", "Monthly"), 2, listOf(null, null, null)),
                ),
                Stack(
                    Field("Installments", "6", ""),
                    Field("Markup %", "20", ""),
                ),
                Stack(
                    Copy("Markup is calculated on"),
                    Choices(listOf("Remaining balance", "Full cash price"), 0, listOf(null, null)),
                ),
                Field("Minimum down payment %", "20", ""),
                Stack(
                    Copy("Plan is active"),
                    Toggle("Plan is active", true),
                ),
            ),
        ),
        footer = listOf(
            Action("Save plan", Route.Plans, primary = true),
        ),
    ),
    Screen(
        Route.PaymentMethods,
        "Payment methods",
        "Payment methods",
        listOf(
            Stack(
                Stack(
                    Stack(
                        Copy("Cash at shop"),
                        Copy("Customer pays in person"),
                    ),
                    Toggle("Cash at shop", true),
                ),
                CardGroup(
                    Stack(
                        Copy("Easypaisa"),
                        Toggle("Easypaisa", true),
                    ),
                    Field("Account title", "Al-Noor Mobiles", ""),
                    Field("Account number", "0300 0000100", ""),
                ),
                Stack(
                    Copy("JazzCash"),
                    Toggle("JazzCash", false),
                ),
                CardGroup(
                    Stack(
                        Copy("Bank transfer"),
                        Toggle("Bank transfer", true),
                    ),
                    Field("Bank name", "[BANK NAME]", ""),
                    Field("IBAN", "[IBAN]", ""),
                ),
                Copy("Customers see only the switched-on methods. Qist never takes the money."),
            ),
        ),
        footer = listOf(
            Action("Save changes", Route.Settings, primary = true),
        ),
    ),
    Screen(
        Route.LockRules,
        "Lock rules and late fee",
        "Lock rules",
        listOf(
            Stack(
                Stack(
                    Copy("Lock mode"),
                    Choices(listOf("Off", "Approval", "Automatic"), 1, listOf(null, null, null)),
                    Copy("Qist proposes a lock and a manager approves it."),
                ),
                CardGroup(
                    Stack(
                        Field("Grace days", "3", ""),
                        Field("Lock time", "10:00 AM", ""),
                    ),
                    Field("Minimum overdue (Rs)", "500", ""),
                    Stack(
                        Stack(
                            Copy("Unlock on payment"),
                            Copy("As soon as nothing is overdue past grace"),
                        ),
                        Toggle("Unlock on payment", true),
                    ),
                ),
                CardGroup(
                    Stack(
                        Stack(
                            Copy("Add a late fee"),
                            Copy("Added once an installment is overdue"),
                        ),
                        Toggle("Add a late fee", false),
                    ),
                    Field("Late fee (Rs)", "", "e.g. 200"),
                ),
            ),
        ),
        footer = listOf(
            Action("Save rules", Route.Settings, primary = true),
        ),
    ),
    Screen(
        Route.DocumentSettings,
        "Document settings",
        "Documents",
        listOf(
            Stack(
                CardGroup(
                    Stack(
                        Copy("Allow private documents"),
                        Toggle("Allow private documents", true),
                    ),
                    Stack(
                        Stack(
                            Copy("Customers can upload"),
                            Copy("From the customer app"),
                        ),
                        Toggle("Customers can upload", true),
                    ),
                ),
                Stack(
                    Field("Max files", "20", ""),
                    Field("Max size (MB)", "10", ""),
                ),
                Field("Keep files for (days)", "365", ""),
                Field("Notice shown to customers", "Documents are kept for the contract and the retention period.", ""),
            ),
        ),
        footer = listOf(
            Action("Save changes", Route.Settings, primary = true),
        ),
    ),
    Screen(
        Route.Account,
        "My account",
        "My account",
        listOf(
            Stack(
                Stack(
                    Heading("BA"),
                    Stack(
                        Heading("Bilal Ahmed"),
                        Copy("owner@example.com"),
                        Copy("Owner"),
                    ),
                ),
                CardGroup(
                    Action("Change password", Route.ChangePassword),
                    Entry("Email", "Confirmed", Route.Account),
                    Entry("Google sign-in", "Connected", Route.Account),
                ),
                CardGroup(
                    Stack(
                        Copy("Appearance"),
                        Choices(listOf("Light", "Dark", "System"), 2, listOf(null, null, null)),
                    ),
                    Stack(
                        Stack(
                            Copy("Unlock app with fingerprint"),
                            Copy("Mobile addition"),
                        ),
                        Toggle("Unlock app with fingerprint", true),
                    ),
                ),
                Action("Sign out", Route.Logout),
            ),
        ),
    ),
    Screen(
        Route.Logout,
        "Sign out · confirm",
        "Sign out of Qist?",
        listOf(
            Copy("You will need your password or Google to sign in again."),
            ActionStrip(
                Action("Stay", Route.More),
                Action("Sign out", Route.SignIn, primary = true),
            ),
        ),
        presentation = Presentation.Alert,
    ),
)
