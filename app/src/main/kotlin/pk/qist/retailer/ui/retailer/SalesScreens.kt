package pk.qist.retailer.ui.retailer

internal val salesScreens = listOf(
    Screen(
        Route.SaleCustomer,
        "Sale 1 · Customer",
        "New sale",
        listOf(
            Copy("Step 1 of 3 · Customer"),
            Stack(
                Field("Find customer", "", "Name, mobile or CNIC"),
                Entry("Hamza Sheikh", "0300 0000012 · no open contracts · New", null),
                Entry("Sana Tariq", "0300 0000004 · 1 active contract · Due today", null),
                Entry("Farhan Akhtar", "0300 0000005 · 1 active contract · On time", null),
                Entry("Ahmed Raza", "0300 0000001 · 1 active contract · 6 days late", null),
                Action("Add new customer", Route.CustomerAdd),
            ),
        ),
        footer = listOf(
            Action("Next: choose phone", Route.SalePhone, primary = true),
        ),
    ),
    Screen(
        Route.SalePhone,
        "Sale 2 · Phone",
        "New sale",
        listOf(
            Copy("Step 2 of 3 · Phone"),
            Stack(
                Stack(
                    Copy("Selling branch"),
                    Action("Main Bazaar", null),
                ),
                CardGroup(
                    Field("Find phone in stock", "", "IMEI, brand or model"),
                    Action("Scan IMEI", Route.ScanImei),
                ),
                Entry("Infinix Hot 50 · 128 GB", "Black · IMEI 356938035643817 · PTA", null),
                Entry("Galaxy A06 · 64 GB", "Blue · IMEI 356938035643825 · PTA", null),
                Entry("Tecno Spark 30 · 256 GB", "Silver · IMEI 356938035643833 · PTA", null),
                Action("Add phone to this branch", Route.PhoneAdd),
            ),
        ),
        footer = listOf(
            Action("Next: set terms", Route.SaleTerms, primary = true),
        ),
    ),
    Screen(
        Route.SaleTerms,
        "Sale 3 · Terms",
        "New sale",
        listOf(
            Copy("Step 3 of 3 · Terms"),
            Stack(
                Choices(listOf("3 mo", "6 mo · 20%", "12 mo", "Custom"), 1, listOf(null, null, null, null)),
                Stack(
                    Field("Cash price (Rs)", "40,000", ""),
                    Field("Down payment (Rs)", "10,000", ""),
                ),
                Stack(
                    Field("Markup %", "20", ""),
                    Field("Installments", "6", ""),
                    Stack(
                        Copy("Paid"),
                        Action("Monthly", null),
                    ),
                ),
                Stack(
                    Copy("Markup is calculated on"),
                    Choices(listOf("Remaining balance", "Full cash price"), 0, listOf(null, null)),
                ),
                Stack(
                    Field("First due date", "10 Jan 2027", ""),
                    Stack(
                        Copy("Down paid by"),
                        Action("Cash", null),
                    ),
                ),
            ),
            Stack(
                Stack(
                    Copy("6 monthly installments of"),
                    Heading("Rs 6,000"),
                ),
                Stack(
                    Copy("Total with down"),
                    Heading("Rs 46,000"),
                ),
            ),
        ),
        footer = listOf(
            Action("Review sale", Route.SaleReview, primary = true),
        ),
    ),
    Screen(
        Route.SaleReview,
        "Sale · Review and confirm",
        "Review sale",
        listOf(
            Stack(
                CardGroup(
                    Heading("Hamza Sheikh"),
                    Copy("Infinix Hot 50 · IMEI 356938035643817 · Main Bazaar"),
                ),
                Stack(
                    PairLine("Cash price", "Rs 40,000"),
                    PairLine("Down payment (cash)", "Rs 10,000"),
                    PairLine("Financed", "Rs 30,000"),
                    PairLine("Markup 20% on balance", "Rs 6,000"),
                    PairLine("Paid in installments", "Rs 36,000"),
                ),
                CardGroup(
                    PairLine("1.  10 Jan 2027", "Rs 6,000"),
                    PairLine("2.  10 Feb 2027", "Rs 6,000"),
                    PairLine("3.  10 Mar 2027", "Rs 6,000"),
                    PairLine("4.  10 Apr 2027", "Rs 6,000"),
                    PairLine("5.  10 May 2027", "Rs 6,000"),
                    PairLine("6.  10 Jun 2027", "Rs 6,000"),
                ),
                Action("Attach documents Agreement, invoice, CNIC (optional)", Route.Documents),
            ),
        ),
        footer = listOf(
            Action("Confirm and create contract", Route.SaleDone, primary = true),
        ),
    ),
    Screen(
        Route.SaleDone,
        "Sale created · next step",
        "Sale created",
        listOf(
            Stack(
                Heading("Contract created"),
                Copy("Down payment of Rs 10,000 is recorded with receipt 1044. Set up the phone before you hand it over."),
                Stack(
                    Action("Set up this phone now", Route.SetupQr, primary = true),
                    Action("View agreement", Route.Agreement),
                    Action("Do it later", Route.Contract),
                ),
            ),
        ),
    ),
    Screen(
        Route.SetupQr,
        "Phone setup QR",
        "Set up Infinix Hot 50",
        listOf(
            Stack(
                CardGroup(
                    Illustration.SampleQr,
                    Copy("Works once · valid until 4:35 PM"),
                ),
                CardGroup(
                    PairLine("1", "Use a new or factory-reset phone and turn it on."),
                    PairLine("2", "On the first welcome screen, tap the same spot six times."),
                    PairLine("3", "Connect to Wi-Fi, then scan this code."),
                    PairLine("4", "Hand over only after setup is confirmed here."),
                ),
                Stack(
                    Copy("Waiting for the phone…"),
                    Action("Show a new code", null),
                ),
            ),
        ),
        subtitle = "For Hamza Sheikh",
        footer = listOf(
            Action("Check status", Route.SetupDone, primary = true),
        ),
    ),
    Screen(
        Route.SetupDone,
        "Phone linked",
        "Phone setup",
        listOf(
            Stack(
                Copy("Infinix Hot 50 is linked. You can hand it to Hamza."),
                Stack(
                    PairLine("Device link", "Linked"),
                    PairLine("Connection", "Seen recently"),
                    PairLine("Last seen", "Today, 3:41 PM"),
                    PairLine("Qist Lock app", "Version 1.0"),
                    PairLine("Customer app", "Downloading"),
                ),
                Copy("The customer app downloads in the background, normally over Wi-Fi. You don't need to wait for it."),
            ),
        ),
        footer = listOf(
            Action("Finish", Route.Contract, primary = true),
        ),
    ),
)
