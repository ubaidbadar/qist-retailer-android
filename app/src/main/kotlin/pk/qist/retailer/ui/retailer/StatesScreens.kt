package pk.qist.retailer.ui.retailer

internal val statesScreens = listOf(
    Screen(
        Route.EmptyCustomers,
        "Empty · customers",
        "Customers",
        listOf(
            Empty("No customers yet", "Add your first customer to start selling on installments.", listOf(
                Action("Add customer", Route.CustomerAdd, primary = true),
            )),
        ),
        tabs = true,
    ),
    Screen(
        Route.NoResults,
        "Empty · no results",
        "Phones",
        listOf(
            Stack(
                Field("Search stock", "nokia 3310", ""),
                Empty("No matching phones", "Nothing matches “nokia 3310” here. Check the IMEI or the status filter.", listOf(
                    Action("Clear search", Route.Inventory),
                )),
            ),
        ),
    ),
    Screen(
        Route.NobodyLate,
        "Empty · nobody is late",
        "Lock Center",
        listOf(
            Empty("Nobody is late", "Every customer is up to date with their installments.", emptyList()),
        ),
        subtitle = "All branches",
        tabs = true,
    ),
    Screen(
        Route.Offline,
        "Offline",
        "Offline",
        listOf(
            Copy("No internet · showing data from 3:10 PM"),
            Heading("Collect payment"),
            Stack(
                Copy("Payments can't be recorded while offline, so a receipt is never lost or counted twice."),
                CardGroup(
                    Stack(
                        Copy("AR"),
                        Stack(
                            Copy("Ahmed Raza"),
                            Copy("Galaxy A15"),
                        ),
                        Stack(
                            Copy("Rs 8,750"),
                            Copy("6 days late"),
                        ),
                    ),
                    Stack(
                        Copy("ST"),
                        Stack(
                            Copy("Sana Tariq"),
                            Copy("Infinix Hot 40"),
                        ),
                        Stack(
                            Copy("Rs 5,000"),
                            Copy("Due today"),
                        ),
                    ),
                ),
            ),
        ),
        footer = listOf(
            Action("Try again", Route.CollectFind, primary = true),
        ),
    ),
    Screen(
        Route.Loading,
        "Loading skeleton",
        "Loading skeleton",
        listOf(
            Illustration.Loading,
        ),
        tabs = true,
    ),
    Screen(
        Route.Error,
        "Error · retry",
        "Contract",
        listOf(
            Empty("Couldn't load this contract", "Something went wrong on our side. Your data is safe.", listOf(
                Action("Try again", Route.Contract, primary = true),
                Action("Go to Home", Route.Main),
            )),
        ),
    ),
    Screen(
        Route.Reminders,
        "Reminders · planned",
        "Reminders",
        listOf(
            Stack(
                Copy("Planned: this screen has no backend yet."),
                Choices(listOf("Due in 3 days", "Due today", "Overdue"), 1, listOf(null, null, null)),
                CardGroup(
                    Stack(
                        Copy("ST"),
                        Stack(
                            Copy("Sana Tariq"),
                            Copy("Rs 5,000 · not sent"),
                        ),
                        Action("Send WhatsApp to Sana Tariq", null),
                    ),
                    Stack(
                        Copy("UJ"),
                        Stack(
                            Copy("Umar Javed"),
                            Copy("Rs 4,500 · sent 9:15 AM"),
                        ),
                        Action("Send WhatsApp to Umar Javed", null),
                    ),
                ),
                CardGroup(
                    Copy("Message"),
                    Copy("Assalam o Alaikum {name}, your installment of Rs {amount} is due on {date}. Please pay at {shop}."),
                    Action("Edit template", null),
                ),
            ),
        ),
        footer = listOf(
            Action("Send to all 2", null, primary = true),
        ),
    ),
    Screen(
        Route.Reports,
        "Reports · planned",
        "Reports",
        listOf(
            Stack(
                Copy("Planned: this screen has no backend yet."),
                Choices(listOf("This month", "Last month", "This year"), 0, listOf(null, null, null)),
                MetricRow(
                    CardGroup(
                        Copy("Collected"),
                        Heading("Rs 412K"),
                    ),
                    CardGroup(
                        Copy("Overdue"),
                        Heading("Rs 28K"),
                    ),
                ),
                CardGroup(
                    Copy("Collections by month"),
                    Stack(
                        Copy("Jul"),
                        Copy("Aug"),
                        Copy("Sep"),
                        Copy("Oct"),
                        Copy("Nov"),
                        Copy("Dec"),
                    ),
                    Copy("December is month to date"),
                ),
                CardGroup(
                    Copy("By branch"),
                    Stack(
                        PairLine("Main Bazaar", "Rs 268,000"),
                        PairLine("Satyana Road", "Rs 144,000"),
                    ),
                ),
            ),
        ),
        tools = listOf(
            Action("Export report", null),
        ),
    ),
    Screen(
        Route.AuditLog,
        "Audit log · planned",
        "Audit log",
        listOf(
            Stack(
                Copy("Planned: this screen has no backend yet."),
                Choices(listOf("All", "Money", "Locks", "Team"), 0, listOf(null, null, null, null)),
                CardGroup(
                    Stack(
                        Copy("Usman recorded receipt 1042"),
                        Copy("Today 2:14 PM · Main Bazaar"),
                    ),
                    Stack(
                        Copy("Bilal voided receipt 1039"),
                        Copy("Today 11:40 AM · wrong amount"),
                    ),
                    Stack(
                        Copy("Bilal locked Imran Ali's phone"),
                        Copy("2 Dec 10:12 AM"),
                    ),
                    Stack(
                        Copy("Saad paused lock for Rabia Noor"),
                        Copy("5 Dec 4:02 PM · until 13 Dec"),
                    ),
                    Stack(
                        Copy("Bilal added Tahir Abbas"),
                        Copy("2 Nov · Staff"),
                    ),
                ),
            ),
        ),
    ),
)
