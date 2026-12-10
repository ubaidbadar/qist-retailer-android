package pk.qist.retailer.ui.retailer

import pk.qist.retailer.R

internal val shopScreens = listOf(
    moreScreen(),
    settingsScreen(),
    shopProfileScreen(),
    branchesScreen(),
    branchEditScreen(),
    teamScreen(),
    memberAddScreen(),
    memberEditScreen(),
    tempPasswordScreen(),
    plansScreen(),
)

private fun moreScreen() = Screen(
    Route.More,
    "More",
    "More",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(10f, 10f, 10f, 10f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Bilal Ahmed", "Owner · Al-Noor Mobiles", Route.Account), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "BA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Bilal Ahmed"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Owner · Al-Noor Mobiles"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Action("Contracts", Route.Contracts), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_document),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Contracts"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Action("Payments", Route.Payments), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_wallet),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Payments"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Action("Phones", Route.Inventory), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.phone_outline),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Phones"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Reminders", "Planned", Route.Reminders), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_bell),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Reminders"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Planned"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Reports", "Planned", Route.Reports), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_chart),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Reports"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Planned"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Audit log", "Planned", Route.AuditLog), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_list),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Audit log"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Planned"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Shop settings", "Branches, team, plans, lock rules", Route.Settings), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_rules),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Shop settings"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Branches, team, plans, lock rules"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 8f, padding = Insets(16f, 22f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 26f, lineHeight = 34f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "More"),
            )),
        )),
    ),
    tabs = true,
)

private fun settingsScreen() = Screen(
    Route.Settings,
    "Shop settings · owner",
    "Shop settings",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Shop profile", "Name and logo", Route.ShopProfile), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.payment_shop),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Shop profile"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Name and logo"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Branches", "2 active", Route.Branches), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_location),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Branches"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "2 active"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Team", "5 people", Route.Team), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_customers),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Team"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "5 people"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Installment plans", "3 active", Route.Plans), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.tab_plan),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Installment plans"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "3 active"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Payment methods", "Shown to customers", Route.PaymentMethods), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_wallet),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Payment methods"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Shown to customers"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Lock rules and late fee", "Approval · 3 grace days", Route.LockRules), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_lock),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Lock rules and late fee"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Approval · 3 grace days"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Documents", "Uploads and retention", Route.DocumentSettings), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_upload),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Documents"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Uploads and retention"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.More), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Shop settings"),
            )),
        )),
    ),
)

private fun shopProfileScreen() = Screen(
    Route.ShopProfile,
    "Shop profile",
    "Shop profile",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 6f, cross = Align.Center), children = listOf(
                Part(Kind.Text, Style(width = 104f, height = 104f, radius = 28f, fontSize = 12f, background = 0xffDFE4F1, ink = 0xff47557A, boldness = 700, cross = Align.Center, main = Align.Center), text = "Shop logo"),
                Part(Kind.Text, Style(minHeight = 44f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("Change logo", null), text = "Change logo"),
            )),
            Part(Kind.Control, control = Field("Shop name", "Al-Noor Mobiles", "")),
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.payment_info),
                Part(Kind.Text, text = "The shop name and logo appear on receipts, agreements and the customer's lock screen."),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Settings), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Shop profile"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Save changes", Route.Settings, primary = true)),
            )),
        )),
    ),
)

private fun branchesScreen() = Screen(
    Route.Branches,
    "Branches",
    "Branches",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 68f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Main Bazaar", "041 0000001 · 3 staff · Active", Route.BranchEdit), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_location),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Main Bazaar"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "041 0000001 · 3 staff"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Active"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 68f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Satyana Road", "041 0000002 · 2 staff · Active", Route.BranchEdit), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_location),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Satyana Road"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "041 0000002 · 2 staff"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Active"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Settings), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Branches"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xff0A1A3F, ink = 0xff22D3EE, border = 0xff0A1A3F, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Add branch", Route.BranchEdit), description = "Add branch", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retailer_add),
            )),
        )),
    ),
)

private fun branchEditScreen() = Screen(
    Route.BranchEdit,
    "Branch · add or edit",
    "Edit branch",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Branch name", "Main Bazaar", "")),
            Part(Kind.Column, Style(gap = 6f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, ink = 0xff47557A, boldness = 700), text = "Phone"),
                Part(Kind.Control, control = Field("Phone", "041 0000001", "")),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff566285, boldness = 500), text = "Shown on the lock screen so customers can call"),
            )),
            Part(Kind.Control, control = Field("Address", "Shop 12, Main Bazaar, Faisalabad", "")),
            Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Branch is active"),
                )),
                Part(Kind.Control, control = Toggle("Branch is active", true)),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Branches), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Edit branch"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Save branch", Route.Branches, primary = true)),
            )),
        )),
    ),
)

private fun teamScreen() = Screen(
    Route.Team,
    "Team",
    "Team",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 800, cross = Align.Center, main = Align.Center), text = "BA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Bilal Ahmed"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "All branches"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Owner"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Saad Khan", "Main Bazaar, Satyana Road · Manager", Route.MemberEdit), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "SK"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Saad Khan"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Main Bazaar, Satyana Road"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Manager"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Usman Khalid", "Main Bazaar · Staff", Route.MemberEdit), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "UK"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Usman Khalid"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Main Bazaar"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Staff"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Ayesha Malik", "Satyana Road · Staff", Route.MemberEdit), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "AM"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Ayesha Malik"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Satyana Road"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Staff"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Tahir Abbas", "Main Bazaar · Inactive", Route.MemberEdit), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 800, cross = Align.Center, main = Align.Center), text = "TA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Tahir Abbas"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Main Bazaar"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Inactive"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Settings), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Team"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xff0A1A3F, ink = 0xff22D3EE, border = 0xff0A1A3F, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Add member", Route.MemberAdd), description = "Add member", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retailer_add),
            )),
        )),
    ),
)

private fun memberAddScreen() = Screen(
    Route.MemberAdd,
    "Add team member",
    "Add member",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Full name", "Hassan Raza", "")),
            Part(Kind.Control, control = Field("Email", "hassan@example.com", "")),
            Part(Kind.Column, Style(gap = 8f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 700), text = "Role"),
                Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffFFFFFF, border = 0xffE2E7F2, stroke = 1.5f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Manager", "Daily work, plus voids, cancels and locks", null), children = listOf(
                    Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff8591AE, stroke = 2f)),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Manager"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Daily work, plus voids, cancels and locks"),
                    )),
                )),
                Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffF4F5FF, border = 0xff2F3FE0, stroke = 2f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Staff", "Customers, stock, sales and payments", null), children = listOf(
                    Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff2F3FE0, stroke = 6f)),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Staff"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Customers, stock, sales and payments"),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 4f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 700), text = "Branches"),
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 600, cross = Align.Center), control = Action("Main Bazaar", null), children = listOf(
                    Part(Kind.Row, Style(width = 22f, height = 22f, radius = 7f, background = 0xff2F3FE0, ink = 0xffFFFFFF, border = 0xff2F3FE0, stroke = 2f, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 14f, height = 14f, ink = 0xffFFFFFF), image = R.drawable.detail_check),
                    )),
                    Part(Kind.Text, text = "Main Bazaar"),
                )),
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 600, cross = Align.Center), control = Action("Satyana Road", null), children = listOf(
                    Part(Kind.Space, Style(width = 22f, height = 22f, radius = 7f, background = 0xffFFFFFF, ink = 0xffFFFFFF, border = 0xff8591AE, stroke = 2f, cross = Align.Center, main = Align.Center)),
                    Part(Kind.Text, text = "Satyana Road"),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Team), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Add member"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Create account", Route.TempPassword, primary = true)),
            )),
        )),
    ),
)

private fun memberEditScreen() = Screen(
    Route.MemberEdit,
    "Team member · edit",
    "Saad Khan",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Full name", "Saad Khan", "")),
            Part(Kind.Column, Style(gap = 8f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 700), text = "Role"),
                Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffF4F5FF, border = 0xff2F3FE0, stroke = 2f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Manager", "Daily work, plus voids, cancels and locks", null), children = listOf(
                    Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff2F3FE0, stroke = 6f)),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Manager"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Daily work, plus voids, cancels and locks"),
                    )),
                )),
                Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffFFFFFF, border = 0xffE2E7F2, stroke = 1.5f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Staff", "Customers, stock, sales and payments", null), children = listOf(
                    Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff8591AE, stroke = 2f)),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Staff"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Customers, stock, sales and payments"),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 4f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 700), text = "Branches"),
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 600, cross = Align.Center), control = Action("Main Bazaar", null), children = listOf(
                    Part(Kind.Row, Style(width = 22f, height = 22f, radius = 7f, background = 0xff2F3FE0, ink = 0xffFFFFFF, border = 0xff2F3FE0, stroke = 2f, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 14f, height = 14f, ink = 0xffFFFFFF), image = R.drawable.detail_check),
                    )),
                    Part(Kind.Text, text = "Main Bazaar"),
                )),
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 600, cross = Align.Center), control = Action("Satyana Road", null), children = listOf(
                    Part(Kind.Row, Style(width = 22f, height = 22f, radius = 7f, background = 0xff2F3FE0, ink = 0xffFFFFFF, border = 0xff2F3FE0, stroke = 2f, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 14f, height = 14f, ink = 0xffFFFFFF), image = R.drawable.detail_check),
                    )),
                    Part(Kind.Text, text = "Satyana Road"),
                )),
            )),
            Part(Kind.Row, Style(height = 48f, gap = 8f, radius = 16f, fontSize = 15f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 700, border = 0xffE8EBFD, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Issue a new temporary password", Route.TempPassword), children = listOf(
                Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.retail_refresh),
                Part(Kind.Text, text = "Issue a new temporary password"),
            )),
            Part(Kind.Row, Style(height = 48f, gap = 8f, radius = 16f, fontSize = 15f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Deactivate account", Route.Team), children = listOf(
                Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.retail_close),
                Part(Kind.Text, text = "Deactivate account"),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Team), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Saad Khan"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Save changes", Route.Team, primary = true)),
            )),
        )),
    ),
)

private fun tempPasswordScreen() = Screen(
    Route.TempPassword,
    "Temporary password",
    "Account created",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(24f, 0f, 24f, 0f), cross = Align.Center, main = Align.Center, textAlign = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 72f, height = 72f, radius = 24f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_shield),
            )),
            Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Give this to Hassan"),
            Part(Kind.Text, Style(maxWidth = 290f, fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Shown only once. He must change it the first time he signs in."),
            Part(Kind.Column, Style(gap = 10f, topMargin = 12f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(width = 300f, gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 700, textAlign = Align.Center), text = "Temporary password"),
                    Part(Kind.Text, Style(fontSize = 24f, lineHeight = 35f, ink = 0xff0A1A3F, boldness = 800, textAlign = Align.Center), text = "kT7m-Q2xp-9RvL"),
                )),
                Part(Kind.Control, control = Action("Copy", null, primary = true)),
                Part(Kind.Text, Style(minHeight = 44f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("Done", Route.Team), text = "Done"),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Team), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Account created"),
            )),
        )),
    ),
)

private fun plansScreen() = Screen(
    Route.Plans,
    "Installment plans",
    "Installment plans",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 68f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("3 months", "12% markup · min down 25% · Active", Route.PlanEdit), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.tab_plan),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "3 months"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "12% markup · min down 25%"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Active"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 68f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("6 months", "20% markup · min down 20% · Active", Route.PlanEdit), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.tab_plan),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "6 months"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "20% markup · min down 20%"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Active"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 68f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("12 months", "35% markup · min down 20% · Active", Route.PlanEdit), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.tab_plan),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "12 months"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "35% markup · min down 20%"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Active"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 68f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("10 weeks", "15% markup · min down 30% · Off", Route.PlanEdit), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.tab_plan),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "10 weeks"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "15% markup · min down 30%"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Off"),
                    )),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.payment_info),
                Part(Kind.Text, text = "Plans keep every branch selling on the same terms. Existing contracts don't change when you edit a plan."),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Settings), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Installment plans"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xff0A1A3F, ink = 0xff22D3EE, border = 0xff0A1A3F, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Add plan", Route.PlanEdit), description = "Add plan", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retailer_add),
            )),
        )),
    ),
)
