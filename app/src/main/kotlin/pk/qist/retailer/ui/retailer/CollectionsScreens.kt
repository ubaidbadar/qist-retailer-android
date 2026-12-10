package pk.qist.retailer.ui.retailer

internal val collectionsScreens = listOf(
    Screen(
        Route.CollectAmount,
        "Collect · amount",
        "Ahmed Raza",
        listOf(
            Stack(
                Stack(
                    Copy("Amount received"),
                    Heading("Rs 8,750"),
                    Copy("Clears installment 3"),
                ),
                Choices(listOf("Late 8,750", "2 months", "All 35,000"), 0, listOf(null, null, null)),
                Choices(listOf("Cash", "JazzCash", "Easypaisa", "Bank"), 0, listOf(null, Route.CollectWallet, null, null)),
                Illustration.Keypad,
            ),
        ),
        subtitle = "Galaxy A15 · owes Rs 35,000 in total",
        footer = listOf(
            Copy("Received at Main Bazaar"),
            Action("Record Rs 8,750", Route.Receipt, primary = true),
        ),
    ),
    Screen(
        Route.CollectWallet,
        "Collect · wallet or bank",
        "Ahmed Raza",
        listOf(
            Stack(
                Field("Amount received (Rs)", "8,750", ""),
                Choices(listOf("Cash", "JazzCash", "Easypaisa", "Bank"), 1, listOf(Route.CollectAmount, null, null, null)),
                Field("Transaction ID (optional)", "", "From the JazzCash message"),
                Stack(
                    Copy("Received at"),
                    Action("Main Bazaar", null),
                ),
                CardGroup(
                    Copy("How it will be applied"),
                    Stack(
                        PairLine("Installment 3 · due 4 Dec", "Rs 8,750"),
                        PairLine("Balance after payment", "Rs 26,250"),
                    ),
                ),
                Copy("Money goes to the oldest unpaid installment first. Qist only records it; the customer pays you directly."),
            ),
        ),
        subtitle = "Galaxy A15 · owes Rs 35,000 in total",
        footer = listOf(
            Action("Record Rs 8,750", Route.Receipt, primary = true),
        ),
    ),
    Screen(
        Route.Receipt,
        "Receipt · after payment",
        "Receipt 1043",
        listOf(
            Stack(
                Copy("Payment recorded. No lock is needed now, so the request was withdrawn."),
                CardGroup(
                    Stack(
                        Heading("Al-Noor Mobiles"),
                        Copy("Main Bazaar · Receipt 1043"),
                        Copy("10 Dec 2026, 3:20 PM"),
                    ),
                    Stack(
                        PairLine("Customer", "Ahmed Raza"),
                        PairLine("Phone", "Galaxy A15"),
                        PairLine("Paid by", "Cash"),
                        PairLine("Installment 3", "Rs 8,750"),
                    ),
                    Stack(
                        Copy("Amount received"),
                        Heading("Rs 8,750"),
                    ),
                    Copy("Received by Usman Khalid. Keep this receipt."),
                ),
                ActionStrip(
                    Action("WhatsApp", null),
                    Action("Print", null),
                ),
            ),
        ),
        tools = listOf(
            Action("More receipt actions", Route.VoidPayment),
        ),
        footer = listOf(
            Action("Done", Route.Main, primary = true),
        ),
    ),
    Screen(
        Route.VoidPayment,
        "Void payment · owner or manager",
        "Void receipt 1043?",
        listOf(
            Copy("Rs 8,750 goes back to Ahmed's balance. The receipt stays on record, marked void."),
            Field("Reason", "", "e.g. Entered the wrong amount"),
            ActionStrip(
                Action("Keep it", Route.Receipt),
                Action("Void receipt", Route.Payments, primary = true),
            ),
        ),
        presentation = Presentation.Alert,
    ),
)
