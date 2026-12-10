package pk.qist.retailer.ui.retailer

internal val shopScreens = listOf(
    Screen(
        Route.More,
        "More",
        "More",
        listOf(
            Stack(
                Entry("Bilal Ahmed", "Owner · Al-Noor Mobiles", Route.Account),
                CardGroup(
                    Action("Contracts", Route.Contracts),
                    Action("Payments", Route.Payments),
                    Action("Phones", Route.Inventory),
                ),
                CardGroup(
                    Entry("Reminders", "Planned", Route.Reminders),
                    Entry("Reports", "Planned", Route.Reports),
                    Entry("Audit log", "Planned", Route.AuditLog),
                ),
                Entry("Shop settings", "Branches, team, plans, lock rules", Route.Settings),
            ),
        ),
        tabs = true,
    ),
    Screen(
        Route.Settings,
        "Shop settings · owner",
        "Shop settings",
        listOf(
            Stack(
                CardGroup(
                    Entry("Shop profile", "Name and logo", Route.ShopProfile),
                    Entry("Branches", "2 active", Route.Branches),
                    Entry("Team", "5 people", Route.Team),
                ),
                CardGroup(
                    Entry("Installment plans", "3 active", Route.Plans),
                    Entry("Payment methods", "Shown to customers", Route.PaymentMethods),
                    Entry("Lock rules and late fee", "Approval · 3 grace days", Route.LockRules),
                    Entry("Documents", "Uploads and retention", Route.DocumentSettings),
                ),
            ),
        ),
    ),
    Screen(
        Route.ShopProfile,
        "Shop profile",
        "Shop profile",
        listOf(
            Stack(
                Stack(
                    Copy("Shop logo"),
                    Action("Change logo", null),
                ),
                Field("Shop name", "Al-Noor Mobiles", ""),
                Copy("The shop name and logo appear on receipts, agreements and the customer's lock screen."),
            ),
        ),
        footer = listOf(
            Action("Save changes", Route.Settings, primary = true),
        ),
    ),
    Screen(
        Route.Branches,
        "Branches",
        "Branches",
        listOf(
            CardGroup(
                Entry("Main Bazaar", "041 0000001 · 3 staff · Active", Route.BranchEdit),
                Entry("Satyana Road", "041 0000002 · 2 staff · Active", Route.BranchEdit),
            ),
        ),
        tools = listOf(
            Action("Add branch", Route.BranchEdit),
        ),
    ),
    Screen(
        Route.BranchEdit,
        "Branch · add or edit",
        "Edit branch",
        listOf(
            Stack(
                Field("Branch name", "Main Bazaar", ""),
                Stack(
                    Copy("Phone"),
                    Field("Phone", "041 0000001", ""),
                    Copy("Shown on the lock screen so customers can call"),
                ),
                Field("Address", "Shop 12, Main Bazaar, Faisalabad", ""),
                Stack(
                    Copy("Branch is active"),
                    Toggle("Branch is active", true),
                ),
            ),
        ),
        footer = listOf(
            Action("Save branch", Route.Branches, primary = true),
        ),
    ),
    Screen(
        Route.Team,
        "Team",
        "Team",
        listOf(
            CardGroup(
                Stack(
                    Copy("BA"),
                    Stack(
                        Copy("Bilal Ahmed"),
                        Copy("All branches"),
                    ),
                    Copy("Owner"),
                ),
                Entry("Saad Khan", "Main Bazaar, Satyana Road · Manager", Route.MemberEdit),
                Entry("Usman Khalid", "Main Bazaar · Staff", Route.MemberEdit),
                Entry("Ayesha Malik", "Satyana Road · Staff", Route.MemberEdit),
                Entry("Tahir Abbas", "Main Bazaar · Inactive", Route.MemberEdit),
            ),
        ),
        tools = listOf(
            Action("Add member", Route.MemberAdd),
        ),
    ),
    Screen(
        Route.MemberAdd,
        "Add team member",
        "Add member",
        listOf(
            Stack(
                Field("Full name", "Hassan Raza", ""),
                Field("Email", "hassan@example.com", ""),
                Stack(
                    Copy("Role"),
                    Entry("Manager", "Daily work, plus voids, cancels and locks", null),
                    Entry("Staff", "Customers, stock, sales and payments", null),
                ),
                Stack(
                    Copy("Branches"),
                    Action("Main Bazaar", null),
                    Action("Satyana Road", null),
                ),
            ),
        ),
        footer = listOf(
            Action("Create account", Route.TempPassword, primary = true),
        ),
    ),
    Screen(
        Route.MemberEdit,
        "Team member · edit",
        "Saad Khan",
        listOf(
            Stack(
                Field("Full name", "Saad Khan", ""),
                Stack(
                    Copy("Role"),
                    Entry("Manager", "Daily work, plus voids, cancels and locks", null),
                    Entry("Staff", "Customers, stock, sales and payments", null),
                ),
                Stack(
                    Copy("Branches"),
                    Action("Main Bazaar", null),
                    Action("Satyana Road", null),
                ),
                Action("Issue a new temporary password", Route.TempPassword),
                Action("Deactivate account", Route.Team),
            ),
        ),
        footer = listOf(
            Action("Save changes", Route.Team, primary = true),
        ),
    ),
    Screen(
        Route.TempPassword,
        "Temporary password",
        "Account created",
        listOf(
            Stack(
                Heading("Give this to Hassan"),
                Copy("Shown only once. He must change it the first time he signs in."),
                Stack(
                    CardGroup(
                        Copy("Temporary password"),
                        Heading("kT7m-Q2xp-9RvL"),
                    ),
                    Action("Copy", null, primary = true),
                    Action("Done", Route.Team),
                ),
            ),
        ),
    ),
    Screen(
        Route.Plans,
        "Installment plans",
        "Installment plans",
        listOf(
            Stack(
                CardGroup(
                    Entry("3 months", "12% markup · min down 25% · Active", Route.PlanEdit),
                    Entry("6 months", "20% markup · min down 20% · Active", Route.PlanEdit),
                    Entry("12 months", "35% markup · min down 20% · Active", Route.PlanEdit),
                    Entry("10 weeks", "15% markup · min down 30% · Off", Route.PlanEdit),
                ),
                Copy("Plans keep every branch selling on the same terms. Existing contracts don't change when you edit a plan."),
            ),
        ),
        tools = listOf(
            Action("Add plan", Route.PlanEdit),
        ),
    ),
)
