package pk.qist.retailer.ui.retailer

import pk.qist.retailer.R

internal val statesScreens = listOf(
    emptyCustomersScreen(),
    noResultsScreen(),
    nobodyLateScreen(),
    offlineScreen(),
    loadingScreen(),
    errorScreen(),
    remindersScreen(),
    reportsScreen(),
    auditLogScreen(),
)

private fun emptyCustomersScreen() = Screen(
    Route.EmptyCustomers,
    "Empty · customers",
    "Customers",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(24f, 0f, 24f, 0f), cross = Align.Center, main = Align.Center, textAlign = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 72f, height = 72f, radius = 24f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_customers),
            )),
            Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "No customers yet"),
            Part(Kind.Text, Style(maxWidth = 290f, fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Add your first customer to start selling on installments."),
            Part(Kind.Column, Style(gap = 10f, topMargin = 12f, cross = Align.Center), children = listOf(
                Part(Kind.Control, control = Action("Add customer", Route.CustomerAdd, primary = true)),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 8f, padding = Insets(16f, 22f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 26f, lineHeight = 34f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Customers"),
            )),
        )),
    ),
    tabs = true,
)

private fun noResultsScreen() = Screen(
    Route.NoResults,
    "Empty · no results",
    "Phones",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Search stock", "nokia 3310", "")),
            Part(Kind.Column, Style(gap = 10f, weight = 1f, padding = Insets(24f, 0f, 24f, 0f), cross = Align.Center, main = Align.Center, textAlign = Align.Center), children = listOf(
                Part(Kind.Row, Style(width = 72f, height = 72f, radius = 24f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retailer_search),
                )),
                Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "No matching phones"),
                Part(Kind.Text, Style(maxWidth = 290f, fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Nothing matches “nokia 3310” here. Check the IMEI or the status filter."),
                Part(Kind.Column, Style(gap = 10f, topMargin = 12f, cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(minHeight = 44f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("Clear search", Route.Inventory), text = "Clear search"),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Inventory), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Phones"),
            )),
        )),
    ),
)

private fun nobodyLateScreen() = Screen(
    Route.NobodyLate,
    "Empty · nobody is late",
    "Lock Center",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(24f, 0f, 24f, 0f), cross = Align.Center, main = Align.Center, textAlign = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 72f, height = 72f, radius = 24f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_confirm),
            )),
            Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Nobody is late"),
            Part(Kind.Text, Style(maxWidth = 290f, fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Every customer is up to date with their installments."),
            Part(Kind.Space, Style(gap = 10f, topMargin = 12f, cross = Align.Center)),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 8f, padding = Insets(16f, 22f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 26f, lineHeight = 34f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Lock Center"),
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "All branches"),
            )),
        )),
    ),
    tabs = true,
)

private fun offlineScreen() = Screen(
    Route.Offline,
    "Offline",
    "Offline",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.state_error),
                Part(Kind.Text, text = "Payments can't be recorded while offline, so a receipt is never lost or counted twice."),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 800, cross = Align.Center, main = Align.Center), text = "AR"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Ahmed Raza"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Galaxy A15"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "6 days late"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 800, cross = Align.Center, main = Align.Center), text = "ST"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Sana Tariq"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Infinix Hot 40"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 5,000"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Due today"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 10f, fontSize = 13f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, padding = Insets(12f, 12f, 12f, 12f), cross = Align.Center, main = Align.Center), children = listOf(
            Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff22D3EE), image = R.drawable.state_offline),
            Part(Kind.Text, text = "No internet · showing data from 3:10 PM"),
        )),
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Main), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Collect payment"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Try again", Route.CollectFind, primary = true)),
            )),
        )),
    ),
)

private fun loadingScreen() = Screen(
    Route.Loading,
    "Loading skeleton",
    "Loading skeleton",
    listOf(
        Part(Kind.Control, control = Illustration.Loading),
    ),
    tabs = true,
)

private fun errorScreen() = Screen(
    Route.Error,
    "Error · retry",
    "Contract",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(24f, 0f, 24f, 0f), cross = Align.Center, main = Align.Center, textAlign = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 72f, height = 72f, radius = 24f, background = 0xffFFEADF, ink = 0xff9C3607, cross = Align.Center, main = Align.Center), children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.state_error),
            )),
            Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Couldn't load this contract"),
            Part(Kind.Text, Style(maxWidth = 290f, fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Something went wrong on our side. Your data is safe."),
            Part(Kind.Column, Style(gap = 10f, topMargin = 12f, cross = Align.Center), children = listOf(
                Part(Kind.Control, control = Action("Try again", Route.Contract, primary = true)),
                Part(Kind.Text, Style(minHeight = 44f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("Go to Home", Route.Main), text = "Go to Home"),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Contracts), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Contract"),
            )),
        )),
    ),
)

private fun remindersScreen() = Screen(
    Route.Reminders,
    "Reminders · planned",
    "Reminders",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.detail_clock),
                Part(Kind.Text, text = "Planned: this screen has no backend yet."),
            )),
            Part(Kind.Row, Style(gap = 7f, cross = Align.Center), children = listOf(
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Due in 3 days", null), pick = 0, options = Choices(listOf("Due in 3 days", "Due today", "Overdue"), 1, listOf(null, null, null)), text = "Due in 3 days"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, border = 0xff0A1A3F, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Due today", null), pick = 1, options = Choices(listOf("Due in 3 days", "Due today", "Overdue"), 1, listOf(null, null, null)), text = "Due today"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Overdue", null), pick = 2, options = Choices(listOf("Due in 3 days", "Due today", "Overdue"), 1, listOf(null, null, null)), text = "Overdue"),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 66f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 800, cross = Align.Center, main = Align.Center), text = "ST"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Sana Tariq"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Rs 5,000 · not sent"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2F3FE0, border = 0xffE8EBFD, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Send WhatsApp to Sana Tariq", null), description = "Send WhatsApp to Sana Tariq", children = listOf(
                            Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.payment_chat),
                        )),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 66f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 800, cross = Align.Center, main = Align.Center), text = "UJ"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Umar Javed"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Rs 4,500 · sent 9:15 AM"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2F3FE0, border = 0xffE8EBFD, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Send WhatsApp to Umar Javed", null), description = "Send WhatsApp to Umar Javed", children = listOf(
                            Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.payment_chat),
                        )),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 800), text = "Message"),
                Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Assalam o Alaikum {name}, your installment of Rs {amount} is due on {date}. Please pay at {shop}."),
                Part(Kind.Text, Style(minHeight = 44f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("Edit template", null), text = "Edit template"),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.More), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Reminders"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Send to all 2", null, primary = true)),
            )),
        )),
    ),
)

private fun reportsScreen() = Screen(
    Route.Reports,
    "Reports · planned",
    "Reports",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.detail_clock),
                Part(Kind.Text, text = "Planned: this screen has no backend yet."),
            )),
            Part(Kind.Row, Style(gap = 7f, cross = Align.Center), children = listOf(
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, border = 0xff0A1A3F, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("This month", null), pick = 0, options = Choices(listOf("This month", "Last month", "This year"), 0, listOf(null, null, null)), text = "This month"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Last month", null), pick = 1, options = Choices(listOf("This month", "Last month", "This year"), 0, listOf(null, null, null)), text = "Last month"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("This year", null), pick = 2, options = Choices(listOf("This month", "Last month", "This year"), 0, listOf(null, null, null)), text = "This year"),
            )),
            Part(Kind.Row, Style(gap = 8f), children = listOf(
                Part(Kind.Column, Style(radius = 16f, weight = 1f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                    Part(Kind.Text, Style(fontSize = 12f, lineHeight = 17f, ink = 0xff47557A, boldness = 700), text = "Collected"),
                    Part(Kind.Text, Style(fontSize = 17f, lineHeight = 25f, ink = 0xff0A1A3F, boldness = 800), text = "Rs 412K"),
                )),
                Part(Kind.Column, Style(radius = 16f, weight = 1f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                    Part(Kind.Text, Style(fontSize = 12f, lineHeight = 17f, ink = 0xff47557A, boldness = 700), text = "Overdue"),
                    Part(Kind.Text, Style(fontSize = 17f, lineHeight = 25f, ink = 0xff9C3607, boldness = 800), text = "Rs 28K"),
                )),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 800), text = "Collections by month"),
                Part(Kind.Row, Style(height = 128f, gap = 10f, cross = Align.End), children = listOf(
                    Part(Kind.Column, Style(gap = 6f, weight = 1f, cross = Align.Center, main = Align.End), children = listOf(
                        Part(Kind.Space, Style(height = 52f, radius = 6f, background = 0xffA9B2EF, fill = true)),
                        Part(Kind.Text, Style(fontSize = 11.5f, ink = 0xff47557A, boldness = 700), text = "Jul"),
                    )),
                    Part(Kind.Column, Style(gap = 6f, weight = 1f, cross = Align.Center, main = Align.End), children = listOf(
                        Part(Kind.Space, Style(height = 66f, radius = 6f, background = 0xffA9B2EF, fill = true)),
                        Part(Kind.Text, Style(fontSize = 11.5f, ink = 0xff47557A, boldness = 700), text = "Aug"),
                    )),
                    Part(Kind.Column, Style(gap = 6f, weight = 1f, cross = Align.Center, main = Align.End), children = listOf(
                        Part(Kind.Space, Style(height = 61f, radius = 6f, background = 0xffA9B2EF, fill = true)),
                        Part(Kind.Text, Style(fontSize = 11.5f, ink = 0xff47557A, boldness = 700), text = "Sep"),
                    )),
                    Part(Kind.Column, Style(gap = 6f, weight = 1f, cross = Align.Center, main = Align.End), children = listOf(
                        Part(Kind.Space, Style(height = 84f, radius = 6f, background = 0xffA9B2EF, fill = true)),
                        Part(Kind.Text, Style(fontSize = 11.5f, ink = 0xff47557A, boldness = 700), text = "Oct"),
                    )),
                    Part(Kind.Column, Style(gap = 6f, weight = 1f, cross = Align.Center, main = Align.End), children = listOf(
                        Part(Kind.Space, Style(height = 96f, radius = 6f, background = 0xffA9B2EF, fill = true)),
                        Part(Kind.Text, Style(fontSize = 11.5f, ink = 0xff47557A, boldness = 700), text = "Nov"),
                    )),
                    Part(Kind.Column, Style(gap = 6f, weight = 1f, cross = Align.Center, main = Align.End), children = listOf(
                        Part(Kind.Space, Style(height = 38f, radius = 6f, background = 0xff2F3FE0, fill = true)),
                        Part(Kind.Text, Style(fontSize = 11.5f, ink = 0xff47557A, boldness = 700), text = "Dec"),
                    )),
                )),
                Part(Kind.Text, Style(fontSize = 12f, lineHeight = 17f, ink = 0xff566285, boldness = 600), text = "December is month to date"),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 800), text = "By branch"),
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Main Bazaar"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 268,000"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Satyana Road"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 144,000"),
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
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Reports"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Export report", null), description = "Export report", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_share),
            )),
        )),
    ),
)

private fun auditLogScreen() = Screen(
    Route.AuditLog,
    "Audit log · planned",
    "Audit log",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.detail_clock),
                Part(Kind.Text, text = "Planned: this screen has no backend yet."),
            )),
            Part(Kind.Row, Style(gap = 7f, cross = Align.Center), children = listOf(
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, border = 0xff0A1A3F, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("All", null), pick = 0, options = Choices(listOf("All", "Money", "Locks", "Team"), 0, listOf(null, null, null, null)), text = "All"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Money", null), pick = 1, options = Choices(listOf("All", "Money", "Locks", "Team"), 0, listOf(null, null, null, null)), text = "Money"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Locks", null), pick = 2, options = Choices(listOf("All", "Money", "Locks", "Team"), 0, listOf(null, null, null, null)), text = "Locks"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Team", null), pick = 3, options = Choices(listOf("All", "Money", "Locks", "Team"), 0, listOf(null, null, null, null)), text = "Team"),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 60f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_cash),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Usman recorded receipt 1042"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Today 2:14 PM · Main Bazaar"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 60f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffFFEADF, ink = 0xff9C3607, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Bilal voided receipt 1039"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Today 11:40 AM · wrong amount"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 60f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xff0A1A3F, ink = 0xffFFFFFF, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_lock),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Bilal locked Imran Ali's phone"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "2 Dec 10:12 AM"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 60f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_pause),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Saad paused lock for Rabia Noor"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "5 Dec 4:02 PM · until 13 Dec"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 60f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_customers),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Bilal added Tahir Abbas"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "2 Nov · Staff"),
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
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Audit log"),
            )),
        )),
    ),
)
