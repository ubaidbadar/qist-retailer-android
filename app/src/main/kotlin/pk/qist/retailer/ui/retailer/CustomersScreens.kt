package pk.qist.retailer.ui.retailer

internal val customersScreens = listOf(
    Screen(
        Route.Customers,
        "Customers",
        "Customers",
        listOf(
            Stack(
                Field("Search", "", "Name, mobile or CNIC"),
                Choices(listOf("All", "Overdue", "Due today", "Clear"), 0, listOf(null, null, null, null)),
                CardGroup(
                    Entry("Ahmed Raza", "0300 0000001 · Main Bazaar · 6 days late", Route.Customer),
                    Entry("Farhan Akhtar", "0300 0000005 · Satyana Road · On time", Route.Customer),
                    Entry("Hamza Sheikh", "0300 0000012 · Main Bazaar · New", Route.Customer),
                    Entry("Imran Ali", "0300 0000002 · Main Bazaar · Locked", Route.Customer),
                    Entry("Nadia Hussain", "0300 0000007 · Satyana · Completed", Route.Customer),
                    Entry("Sana Tariq", "0300 0000004 · Main Bazaar · Due today", Route.Customer),
                ),
            ),
        ),
        subtitle = "128 customers",
        tools = listOf(
            Action("Add customer", Route.CustomerAdd),
        ),
        tabs = true,
    ),
    Screen(
        Route.Customer,
        "Customer profile",
        "Customer",
        listOf(
            Stack(
                CardGroup(
                    Stack(
                        Heading("AR"),
                        Stack(
                            Heading("Ahmed Raza"),
                            Copy("S/O Muhammad Raza · Main Bazaar"),
                        ),
                    ),
                    ActionStrip(
                        Action("Call", null),
                        Action("WhatsApp", null),
                    ),
                ),
                MetricRow(
                    CardGroup(
                        Copy("Balance"),
                        Heading("Rs 35,000"),
                    ),
                    CardGroup(
                        Copy("Overdue"),
                        Heading("Rs 8,750"),
                    ),
                    CardGroup(
                        Copy("Contracts"),
                        Heading("1"),
                    ),
                ),
                Stack(
                    Heading("Contracts"),
                    Action("New sale", Route.SalePhone),
                ),
                Entry("A15", "Galaxy A15 · 6 monthly · since 4 Sep · Rs 35,000 · Late", Route.Contract),
                Stack(
                    PairLine("CNIC", "33100-0000001-1"),
                    PairLine("Mobile", "0300 0000001"),
                    PairLine("Address", "Peoples Colony, Faisalabad"),
                ),
                CardGroup(
                    Stack(
                        Stack(
                            Copy("Guarantor: Ali Raza"),
                            Copy("Brother · 0300 0000021"),
                        ),
                        Action("Call", null),
                    ),
                    Action("Documents 2 accepted · 1 to review", Route.Documents),
                ),
            ),
        ),
        tools = listOf(
            Action("Edit customer", Route.CustomerAdd),
        ),
    ),
    Screen(
        Route.CustomerAdd,
        "Add customer",
        "Add customer",
        listOf(
            Stack(
                Field("Full name", "Hamza Sheikh", ""),
                Field("Father or husband name", "Tariq Sheikh", ""),
                Field("CNIC", "33100-0000012-3", ""),
                Stack(
                    Field("Mobile", "0300 0000012", ""),
                    Field("Second mobile", "", "Optional"),
                ),
                Field("Address", "Madina Town, Faisalabad", ""),
                Stack(
                    Copy("Home branch"),
                    Action("Main Bazaar", null),
                ),
                Action("Add guarantor (up to 2)", Route.GuarantorAdd),
            ),
        ),
        footer = listOf(
            Action("Save customer", Route.Customer, primary = true),
        ),
    ),
    Screen(
        Route.CustomerDuplicate,
        "Add customer · CNIC already exists",
        "Add customer",
        listOf(
            Stack(
                Field("Full name", "Ahmed Raza", ""),
                Field("Father or husband name", "Muhammad Raza", ""),
                Stack(
                    Copy("CNIC"),
                    Field("CNIC", "33100-0000001-1", ""),
                    Copy("A customer with this CNIC already exists."),
                ),
                Entry("Ahmed Raza", "Main Bazaar · 6 days late on 1 contract", Route.Customer),
                Copy("Customers are shared by all branches, so you will see a defaulter from another branch too."),
            ),
        ),
        footer = listOf(
            Action("Open existing customer", Route.Customer, primary = true),
        ),
    ),
    Screen(
        Route.GuarantorAdd,
        "Add guarantor",
        "Guarantor 1",
        listOf(
            Field("Full name", "Ali Raza", ""),
            Field("CNIC", "33100-0000021-5", ""),
            Field("Mobile", "0300 0000021", ""),
            Field("Relation to customer", "Brother", ""),
            Action("Add guarantor", Route.CustomerAdd, primary = true),
        ),
        presentation = Presentation.Sheet,
    ),
    Screen(
        Route.Documents,
        "Documents",
        "Documents",
        listOf(
            Stack(
                Copy("Private files. Only people with access can open them."),
                CardGroup(
                    Entry("Customer CNIC · front", "Uploaded by staff · 4 Sep · Accepted", Route.DocumentReview),
                    Entry("Customer CNIC · back", "Uploaded by staff · 4 Sep · Accepted", Route.DocumentReview),
                    Entry("Guarantor CNIC · front", "From customer app · today · Review", Route.DocumentReview),
                    Stack(
                        Stack(
                            Copy("Signed agreement"),
                            Copy("Requested from customer"),
                        ),
                        Copy("Waiting"),
                    ),
                ),
                Action("Request from customer", null),
            ),
        ),
        subtitle = "Ahmed Raza",
        footer = listOf(
            ActionStrip(
                Action("Take photo", null, primary = true),
                Action("Choose file", null),
            ),
        ),
    ),
    Screen(
        Route.DocumentReview,
        "Document review · owner or manager",
        "Guarantor CNIC · front",
        listOf(
            Stack(
                Copy("CNIC photo"),
                Stack(
                    PairLine("Belongs to", "Ali Raza"),
                    PairLine("Size", "840 KB"),
                    PairLine("Check", "Ready"),
                ),
                Field("Message if rejecting", "", "e.g. Photo is blurry, please retake"),
            ),
        ),
        subtitle = "From customer app · today",
        footer = listOf(
            ActionStrip(
                Action("Reject", Route.Documents),
                Action("Accept", Route.Documents, primary = true),
            ),
        ),
    ),
    Screen(
        Route.DeleteCustomer,
        "Delete customer · owner",
        "Delete Hamza Sheikh?",
        listOf(
            Copy("Only a customer with no contracts can be deleted. This cannot be undone."),
            ActionStrip(
                Action("Keep", Route.Customer),
                Action("Delete", Route.Customers, primary = true),
            ),
        ),
        presentation = Presentation.Alert,
    ),
)
