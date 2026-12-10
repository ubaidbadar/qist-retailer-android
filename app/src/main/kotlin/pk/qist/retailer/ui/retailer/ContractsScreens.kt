package pk.qist.retailer.ui.retailer

internal val contractsScreens = listOf(
    Screen(
        Route.Contracts,
        "Contracts",
        "Contracts",
        listOf(
            Stack(
                Field("Search", "", "Customer, phone or IMEI"),
                Choices(listOf("Active", "Completed", "Defaulted", "Cancelled"), 0, listOf(null, null, null, null)),
                Copy("Amount shown is the balance left"),
                CardGroup(
                    Entry("Imran Ali", "Tecno Spark 20 · Rs 27,000 · Locked", Route.ContractLocked),
                    Entry("Ahmed Raza", "Galaxy A15 · Rs 35,000 · Late", Route.Contract),
                    Entry("Sana Tariq", "Infinix Hot 40 · Rs 20,000 · Due today", Route.Contract),
                    Entry("Farhan Akhtar", "Redmi 13C · Rs 12,000 · On time", Route.Contract),
                    Entry("Hamza Sheikh", "Infinix Hot 50 · Rs 36,000 · New", Route.Contract),
                ),
            ),
        ),
        tools = listOf(
            Action("New sale", Route.SaleCustomer),
        ),
    ),
    Screen(
        Route.Contract,
        "Contract · Summary",
        "Ahmed Raza",
        listOf(
            Stack(
                Stack(
                    PairLine("Balance left", "6 days late"),
                    Heading("Rs 35,000"),
                    PairLine("Paid Rs 17,500", "of Rs 52,500"),
                ),
                ActionStrip(
                    Action("Summary", Route.Contract),
                    Action("Schedule", Route.ContractSchedule),
                    Action("Phone", Route.ContractPhone),
                ),
                Copy("Rs 8,750 was due on 4 Dec. A lock is waiting for approval."),
                Stack(
                    PairLine("Installment", "Rs 8,750 monthly"),
                    PairLine("Next after this", "4 Jan 2027"),
                    PairLine("Cash price", "Rs 54,000"),
                    PairLine("Down payment", "Rs 12,000"),
                    PairLine("Markup", "25% · Rs 10,500"),
                    PairLine("Branch", "Main Bazaar"),
                    PairLine("Sold by", "Usman Khalid"),
                ),
            ),
        ),
        subtitle = "Samsung Galaxy A15",
        tools = listOf(
            Action("Contract actions", Route.ContractMenu),
        ),
        footer = listOf(
            ActionStrip(
                Action("Call", null),
                Action("Collect Rs 8,750", Route.CollectAmount, primary = true),
            ),
        ),
    ),
    Screen(
        Route.ContractSchedule,
        "Contract · Schedule and receipts",
        "Ahmed Raza",
        listOf(
            Stack(
                Stack(
                    PairLine("Balance left", "6 days late"),
                    Heading("Rs 35,000"),
                    PairLine("Paid Rs 17,500", "of Rs 52,500"),
                ),
                ActionStrip(
                    Action("Summary", Route.Contract),
                    Action("Schedule", Route.ContractSchedule),
                    Action("Phone", Route.ContractPhone),
                ),
                CardGroup(
                    Stack(
                        Copy("1"),
                        Copy("4 Oct"),
                        Copy("Rs 8,750"),
                        Copy("Paid"),
                    ),
                    Stack(
                        Copy("2"),
                        Copy("4 Nov"),
                        Copy("Rs 8,750"),
                        Copy("Paid"),
                    ),
                    Stack(
                        Copy("3"),
                        Copy("4 Dec"),
                        Copy("Rs 8,750"),
                        Copy("Late"),
                    ),
                    Stack(
                        Copy("4"),
                        Copy("4 Jan 2027"),
                        Copy("Rs 8,750"),
                        Copy("Upcoming"),
                    ),
                    Stack(
                        Copy("5"),
                        Copy("4 Feb 2027"),
                        Copy("Rs 8,750"),
                        Copy("Upcoming"),
                    ),
                    Stack(
                        Copy("6"),
                        Copy("4 Mar 2027"),
                        Copy("Rs 8,750"),
                        Copy("Upcoming"),
                    ),
                ),
                Heading("Receipts"),
                Entry("Receipt 0981 · Rs 8,750", "4 Nov · Cash", Route.Receipt),
            ),
        ),
        subtitle = "Samsung Galaxy A15",
        tools = listOf(
            Action("Contract actions", Route.ContractMenu),
        ),
        footer = listOf(
            ActionStrip(
                Action("Call", null),
                Action("Collect Rs 8,750", Route.CollectAmount, primary = true),
            ),
        ),
    ),
    Screen(
        Route.ContractPhone,
        "Contract · Phone controls",
        "Ahmed Raza",
        listOf(
            Stack(
                Stack(
                    PairLine("Balance left", "6 days late"),
                    Heading("Rs 35,000"),
                    PairLine("Paid Rs 17,500", "of Rs 52,500"),
                ),
                ActionStrip(
                    Action("Summary", Route.Contract),
                    Action("Schedule", Route.ContractSchedule),
                    Action("Phone", Route.ContractPhone),
                ),
                CardGroup(
                    Stack(
                        Heading("Phone controls"),
                        Copy("Unlocked"),
                    ),
                    Stack(
                        PairLine("Device link", "Linked"),
                        PairLine("Last seen", "Today, 3:12 PM"),
                        PairLine("Last request", "Lock · to approve"),
                    ),
                    ActionStrip(
                        Action("Lock phone", Route.LockConfirm, primary = true),
                        Action("Pause", Route.PauseLock),
                    ),
                ),
                CardGroup(
                    Stack(
                        Stack(
                            Copy("Factory reset"),
                            Copy("Blocked by Qist Lock"),
                        ),
                        Action("Change", Route.FactoryReset),
                    ),
                    Stack(
                        Stack(
                            Copy("Customer app"),
                            Copy("Installed and signed in"),
                        ),
                        Copy("Ready"),
                    ),
                ),
            ),
        ),
        subtitle = "Samsung Galaxy A15",
        tools = listOf(
            Action("Contract actions", Route.ContractMenu),
        ),
        footer = listOf(
            ActionStrip(
                Action("Call", null),
                Action("Collect Rs 8,750", Route.CollectAmount, primary = true),
            ),
        ),
    ),
    Screen(
        Route.ContractLocked,
        "Contract · Locked phone",
        "Imran Ali",
        listOf(
            Stack(
                Stack(
                    PairLine("Balance left", "Locked"),
                    Heading("Rs 27,000"),
                    PairLine("Paid Rs 27,000", "of Rs 54,000"),
                ),
                CardGroup(
                    Stack(
                        Heading("This phone is locked"),
                        Copy("Since 2 Dec · confirmed by the phone"),
                    ),
                    Stack(
                        PairLine("Overdue", "Rs 9,000 · 12 days"),
                        PairLine("Locked by", "Bilal Ahmed"),
                        PairLine("Last seen", "Today, 1:05 PM"),
                    ),
                    Action("Unlock without payment", Route.UnlockConfirm),
                ),
                Copy("It unlocks on its own once the overdue amount is recorded. Emergency calls keep working."),
            ),
        ),
        subtitle = "Tecno Spark 20",
        tools = listOf(
            Action("Contract actions", Route.ContractMenu),
        ),
        footer = listOf(
            ActionStrip(
                Action("Call", null),
                Action("Collect Rs 9,000", Route.CollectAmount, primary = true),
            ),
        ),
    ),
    Screen(
        Route.ContractPaid,
        "Contract · Completed",
        "Nadia Hussain",
        listOf(
            Stack(
                Heading("Fully paid"),
                Copy("All 6 installments are paid. The phone is released and Qist no longer controls it."),
                Stack(
                    Action("Share completion receipt", Route.Receipt, primary = true),
                    Action("Sell another phone", Route.SaleCustomer),
                ),
            ),
        ),
        subtitle = "Vivo Y17s",
    ),
    Screen(
        Route.ContractMenu,
        "Contract actions",
        "Contract actions",
        listOf(
            CardGroup(
                Entry("View agreement", "Print or share", Route.Agreement),
                Entry("Documents", "CNIC, invoice, agreement", Route.Documents),
                Entry("Phone setup QR", "For a factory-reset phone", Route.SetupQr),
                Stack(
                    Stack(
                        Copy("Cancel contract"),
                        Copy("Not available: installments are paid"),
                    ),
                    Copy("Off"),
                ),
            ),
        ),
        presentation = Presentation.Sheet,
    ),
    Screen(
        Route.CancelContract,
        "Cancel contract · confirm",
        "Cancel Hamza's contract?",
        listOf(
            Copy("The phone goes back to stock. This is only possible while no installment has been paid."),
            Field("Reason", "", "Say why, in a few words"),
            ActionStrip(
                Action("Keep", Route.Contract),
                Action("Yes, cancel", Route.Contracts, primary = true),
            ),
        ),
        presentation = Presentation.Alert,
    ),
    Screen(
        Route.Agreement,
        "Installment agreement",
        "Agreement",
        listOf(
            CardGroup(
                Copy("Al-Noor Mobiles"),
                Copy("Installment sale agreement · 4 Sep 2026"),
                Stack(
                    PairLine("Buyer", "Ahmed Raza"),
                    PairLine("CNIC", "33100-0000001-1"),
                    PairLine("Phone", "Samsung Galaxy A15"),
                    PairLine("IMEI", "356938035643809"),
                    PairLine("Guarantor", "Ali Raza (brother)"),
                    PairLine("Cash price", "Rs 54,000"),
                    PairLine("Down payment", "Rs 12,000"),
                    PairLine("Installments", "6 × Rs 8,750"),
                    PairLine("First due", "4 Oct 2026"),
                ),
                Copy("[YOUR AGREEMENT TERMS: ownership, late payment, remote locking, guarantor responsibility]"),
                Stack(
                    Copy("Buyer signature"),
                    Copy("Shop signature"),
                ),
            ),
        ),
        tools = listOf(
            Action("Share agreement", null),
        ),
        footer = listOf(
            ActionStrip(
                Action("Print", null),
                Action("WhatsApp", null, primary = true),
            ),
        ),
    ),
    Screen(
        Route.FactoryReset,
        "Factory reset permission · owner",
        "Factory reset",
        listOf(
            Copy("Allowing a reset lets this phone be wiped from Settings, which removes lock control. Use it only for repairs."),
            Stack(
                Copy("Allow reset on this phone"),
                Toggle("Allow reset on this phone", false),
            ),
            Field("Reason", "", "Say why, in a few words"),
            Action("Save", Route.ContractPhone, primary = true),
        ),
        presentation = Presentation.Sheet,
    ),
)
