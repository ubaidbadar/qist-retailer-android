package pk.qist.retailer.ui.retailer

import pk.qist.retailer.R

internal val preferencesScreens = listOf(
    planEditScreen(),
    paymentMethodsScreen(),
    lockRulesScreen(),
    documentSettingsScreen(),
    accountScreen(),
    logoutScreen(),
)

private fun planEditScreen() = Screen(
    Route.PlanEdit,
    "Plan · add or edit",
    "Edit plan",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Plan name", "6 months", "")),
            Part(Kind.Column, Style(gap = 8f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 700), text = "Paid"),
                Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                    Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Weekly", null), pick = 0, options = Choices(listOf("Weekly", "Every 2 weeks", "Monthly"), 2, listOf(null, null, null)), text = "Weekly"),
                    Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Every 2 weeks", null), pick = 1, options = Choices(listOf("Weekly", "Every 2 weeks", "Monthly"), 2, listOf(null, null, null)), text = "Every 2 weeks"),
                    Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Monthly", null), pick = 2, options = Choices(listOf("Weekly", "Every 2 weeks", "Monthly"), 2, listOf(null, null, null)), text = "Monthly"),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Field("Installments", "6", "")),
                Part(Kind.Control, Style(weight = 1f), control = Field("Markup %", "20", "")),
            )),
            Part(Kind.Column, Style(gap = 8f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 700), text = "Markup is calculated on"),
                Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                    Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Remaining balance", null), pick = 0, options = Choices(listOf("Remaining balance", "Full cash price"), 0, listOf(null, null)), text = "Remaining balance"),
                    Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Full cash price", null), pick = 1, options = Choices(listOf("Remaining balance", "Full cash price"), 0, listOf(null, null)), text = "Full cash price"),
                )),
            )),
            Part(Kind.Control, control = Field("Minimum down payment %", "20", "")),
            Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Plan is active"),
                )),
                Part(Kind.Control, control = Toggle("Plan is active", true)),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Plans), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Edit plan"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Save plan", Route.Plans, primary = true)),
            )),
        )),
    ),
)

private fun paymentMethodsScreen() = Screen(
    Route.PaymentMethods,
    "Payment methods",
    "Payment methods",
    listOf(
        Part(Kind.Column, Style(gap = 8f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Cash at shop"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Customer pays in person"),
                    )),
                    Part(Kind.Control, control = Toggle("Cash at shop", true)),
                )),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Easypaisa"),
                    )),
                    Part(Kind.Control, control = Toggle("Easypaisa", true)),
                )),
                Part(Kind.Control, control = Field("Account title", "Al-Noor Mobiles", "")),
                Part(Kind.Control, control = Field("Account number", "0300 0000100", "")),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "JazzCash"),
                    )),
                    Part(Kind.Control, control = Toggle("JazzCash", false)),
                )),
            )),
            Part(Kind.Column, Style(gap = 8f, radius = 20f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Bank transfer"),
                    )),
                    Part(Kind.Control, control = Toggle("Bank transfer", true)),
                )),
                Part(Kind.Control, control = Field("Bank name", "[BANK NAME]", "")),
                Part(Kind.Control, control = Field("IBAN", "[IBAN]", "")),
            )),
            Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 600), text = "Customers see only the switched-on methods. Qist never takes the money."),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Settings), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Payment methods"),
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

private fun lockRulesScreen() = Screen(
    Route.LockRules,
    "Lock rules and late fee",
    "Lock rules",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 8f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 700), text = "Lock mode"),
                Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                    Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Off", null), pick = 0, options = Choices(listOf("Off", "Approval", "Automatic"), 1, listOf(null, null, null)), text = "Off"),
                    Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Approval", null), pick = 1, options = Choices(listOf("Off", "Approval", "Automatic"), 1, listOf(null, null, null)), text = "Approval"),
                    Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Automatic", null), pick = 2, options = Choices(listOf("Off", "Approval", "Automatic"), 1, listOf(null, null, null)), text = "Automatic"),
                )),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Qist proposes a lock and a manager approves it."),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Row, Style(gap = 10f), children = listOf(
                    Part(Kind.Control, Style(weight = 1f), control = Field("Grace days", "3", "")),
                    Part(Kind.Control, Style(weight = 1f), control = Field("Lock time", "10:00 AM", "")),
                )),
                Part(Kind.Control, control = Field("Minimum overdue (Rs)", "500", "")),
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Unlock on payment"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "As soon as nothing is overdue past grace"),
                    )),
                    Part(Kind.Control, control = Toggle("Unlock on payment", true)),
                )),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Add a late fee"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Added once an installment is overdue"),
                    )),
                    Part(Kind.Control, control = Toggle("Add a late fee", false)),
                )),
                Part(Kind.Control, control = Field("Late fee (Rs)", "", "e.g. 200")),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Settings), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Lock rules"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Save rules", Route.Settings, primary = true)),
            )),
        )),
    ),
)

private fun documentSettingsScreen() = Screen(
    Route.DocumentSettings,
    "Document settings",
    "Documents",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Allow private documents"),
                    )),
                    Part(Kind.Control, control = Toggle("Allow private documents", true)),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Customers can upload"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "From the customer app"),
                    )),
                    Part(Kind.Control, control = Toggle("Customers can upload", true)),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Field("Max files", "20", "")),
                Part(Kind.Control, Style(weight = 1f), control = Field("Max size (MB)", "10", "")),
            )),
            Part(Kind.Control, control = Field("Keep files for (days)", "365", "")),
            Part(Kind.Control, control = Field("Notice shown to customers", "Documents are kept for the contract and the retention period.", "")),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Settings), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Documents"),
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

private fun accountScreen() = Screen(
    Route.Account,
    "My account",
    "My account",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 56f, height = 56f, radius = 18f, fontSize = 18f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "BA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 18f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), text = "Bilal Ahmed"),
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "owner@example.com"),
                        Part(Kind.Column, Style(topMargin = 6f), children = listOf(
                            Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Owner"),
                        )),
                    )),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Action("Change password", Route.ChangePassword), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_lock),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Change password"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Email", "Confirmed", Route.Account), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_mail),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Email"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Confirmed"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 54f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Google sign-in", "Connected", Route.Account), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.tab_profile),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Google sign-in"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Connected"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Column, Style(gap = 8f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 700), text = "Appearance"),
                    Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                        Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Light", null), pick = 0, options = Choices(listOf("Light", "Dark", "System"), 2, listOf(null, null, null)), text = "Light"),
                        Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Dark", null), pick = 1, options = Choices(listOf("Light", "Dark", "System"), 2, listOf(null, null, null)), text = "Dark"),
                        Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("System", null), pick = 2, options = Choices(listOf("Light", "Dark", "System"), 2, listOf(null, null, null)), text = "System"),
                    )),
                )),
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Unlock app with fingerprint"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Mobile addition"),
                    )),
                    Part(Kind.Control, control = Toggle("Unlock app with fingerprint", true)),
                )),
            )),
            Part(Kind.Control, control = Action("Sign out", Route.Logout)),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.More), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "My account"),
            )),
        )),
    ),
)

private fun logoutScreen() = Screen(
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
)
