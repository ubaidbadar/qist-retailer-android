package pk.qist.retailer.ui.retailer

internal val dashboardScreens = listOf(
    Screen(
        Route.Main,
        "Home · Owner",
        "Al-Noor Mobiles",
        listOf(
            Stack(
                CollectionsHero("Collected today", "7 receipts", "Rs 42,500", "Cash 27,000   ·   JazzCash 8,750   ·   Easypaisa 6,750"),
                ActionStrip(
                    Action("Collect", Route.CollectFind),
                    Action("New sale", Route.SaleCustomer),
                    Action("Customer", Route.CustomerAdd),
                    Action("Phone", Route.PhoneAdd),
                ),
                Action("1 lock is waiting for your approval", Route.LocksApprove),
                Stack(
                    Heading("Overdue · Rs 27,950"),
                    Action("See all 4", Route.LocksOverdue),
                ),
                CardGroup(
                    Entry("Imran Ali", "Tecno Spark 20 · 12 days late · Rs 9,000 · Locked", Route.ContractLocked),
                    Entry("Ahmed Raza", "Galaxy A15 · 6 days late · Rs 8,750 · To approve", Route.Contract),
                    Entry("Rabia Noor", "Redmi 13C · 5 days late · Rs 6,000 · Paused", Route.Contract),
                ),
            ),
        ),
        tools = listOf(
            Action("All branches", Route.BranchSwitcher),
            Action("Search", Route.Search),
            Action("My account", Route.Account),
        ),
        tabs = true,
    ),
    Screen(
        Route.HomeStaff,
        "Home · Staff (no lock actions)",
        "Al-Noor Mobiles",
        listOf(
            Stack(
                CollectionsHero("My collections today", "5 receipts", "Rs 30,000", "Cash 21,250   ·   JazzCash 8,750"),
                ActionStrip(
                    Action("Collect", Route.CollectFind),
                    Action("New sale", Route.SaleCustomer),
                    Action("Customer", Route.CustomerAdd),
                    Action("Setup QR", Route.SetupQr),
                ),
                Stack(
                    Heading("Due today"),
                    Action("All contracts", Route.Contracts),
                ),
                CardGroup(
                    Entry("Sana Tariq", "Infinix Hot 40 · 3 of 6 · Rs 5,000 · Due today", Route.Contract),
                    Entry("Umar Javed", "Vivo Y17s · installment 5 of 6 · Rs 4,500 · Due today", Route.Contract),
                ),
                Stack(
                    Heading("Recent receipts"),
                    Action("View all", Route.Payments),
                ),
                CardGroup(
                    Entry("Farhan Akhtar", "Receipt 1042 · Cash · 2:14 PM · Rs 6,000", Route.Receipt),
                    Entry("Zain Abbas", "Receipt 1041 · JazzCash · 12:40 PM · Rs 8,750", Route.Receipt),
                ),
            ),
        ),
        tools = listOf(
            Action("Main Bazaar", Route.BranchSwitcher),
            Action("Search", Route.Search),
            Action("My account", Route.Account),
        ),
        tabs = true,
    ),
    Screen(
        Route.QuickActions,
        "Quick actions (+)",
        "What do you want to do?",
        listOf(
            CardGroup(
                Entry("Collect a payment", "Find the customer and take money", Route.CollectFind),
                Entry("New installment sale", "Customer, phone, terms", Route.SaleCustomer),
                Entry("Add customer", "CNIC, mobile, guarantors", Route.CustomerAdd),
                Entry("Add phone to stock", "Scan or type the IMEI", Route.PhoneAdd),
                Entry("Set up a sold phone", "Show the one-time setup QR", Route.SetupQr),
            ),
        ),
        presentation = Presentation.Sheet,
    ),
    Screen(
        Route.BranchSwitcher,
        "Branch switcher",
        "Choose branch",
        listOf(
            Entry("All branches", "Owner view across the shop", null),
            Entry("Main Bazaar", "Faisalabad · 3 staff", null),
            Entry("Satyana Road", "Faisalabad · 2 staff", null),
            Action("Manage branches", Route.Branches),
        ),
        presentation = Presentation.Sheet,
    ),
    Screen(
        Route.Search,
        "Search",
        "Search",
        listOf(
            Field("Search", "ahm", ""),
            Stack(
                Copy("Name, mobile, CNIC, IMEI or receipt number"),
                Heading("Customers"),
                CardGroup(
                    Entry("Ahmed Raza", "0300 0000001 · Main Bazaar · 6 days late", Route.Customer),
                    Entry("Bashir Ahmed", "0300 0000009 · Main Bazaar · Up to date", Route.Customer),
                ),
                Heading("Contracts"),
                Entry("Ahmed Raza · Galaxy A15", "6 monthly · Rs 35,000 left", Route.Contract),
                Heading("Phones"),
                Entry("Galaxy A15 · 128 GB", "IMEI 356938035643809 · Sold", Route.Phone),
            ),
        ),
    ),
    Screen(
        Route.Payments,
        "Daily collections",
        "Payments",
        listOf(
            Stack(
                ActionStrip(
                    Action("Previous day", null),
                    Action("Today, 10 Dec", null),
                    Action("Next day", null),
                ),
                CardGroup(
                    Stack(
                        Stack(
                            Copy("Collected · All branches"),
                            Heading("Rs 42,500"),
                        ),
                        Copy("7 receipts"),
                    ),
                    Stack(
                        PairLine("Cash · 4", "Rs 27,000"),
                        PairLine("JazzCash · 1", "Rs 8,750"),
                        PairLine("Easypaisa · 2", "Rs 6,750"),
                    ),
                    Stack(
                        PairLine("Usman Khalid · 5", "Rs 30,000"),
                        PairLine("Bilal Ahmed · 2", "Rs 12,500"),
                    ),
                ),
                Heading("Receipts"),
                CardGroup(
                    Entry("Farhan Akhtar", "1042 · Cash · Usman · 2:14 PM · Rs 6,000", Route.Receipt),
                    Entry("Zain Abbas", "1041 · JazzCash · Usman · 12:40 PM · Rs 8,750", Route.Receipt),
                    Entry("Waqas Iqbal", "1040 · Easypaisa · Bilal · 11:55 AM · Rs 4,500", Route.Receipt),
                    Entry("Waqas Iqbal", "1039 · Voided: wrong amount · Void", Route.Receipt),
                ),
            ),
        ),
        tools = listOf(
            Action("Share day summary", null),
        ),
        footer = listOf(
            Action("Collect a payment", Route.CollectFind, primary = true),
        ),
    ),
    Screen(
        Route.CollectFind,
        "Collect · find customer",
        "Collect payment",
        listOf(
            Stack(
                Field("Find customer", "", "Name, mobile, CNIC or IMEI"),
                Heading("Due and overdue"),
                CardGroup(
                    Entry("Imran Ali", "Tecno Spark 20 · locked · Rs 9,000 · 12 days late", Route.CollectAmount),
                    Entry("Ahmed Raza", "Galaxy A15 · Rs 8,750 · 6 days late", Route.CollectAmount),
                    Entry("Rabia Noor", "Redmi 13C · Rs 6,000 · 5 days late", Route.CollectAmount),
                    Entry("Kashif Mehmood", "Infinix Smart 8 · Rs 4,200 · 2 days late", Route.CollectAmount),
                    Entry("Sana Tariq", "Infinix Hot 40 · Rs 5,000 · Due today", Route.CollectAmount),
                    Entry("Umar Javed", "Vivo Y17s · Rs 4,500 · Due today", Route.CollectAmount),
                ),
            ),
        ),
    ),
)
