package pk.qist.retailer.ui.retailer

import pk.qist.retailer.R

internal val dashboardScreens = listOf(
    mainScreen(),
    homeStaffScreen(),
    quickActionsScreen(),
    branchSwitcherScreen(),
    searchScreen(),
    paymentsScreen(),
    collectFindScreen(),
)

private fun mainScreen() = Screen(
    Route.Main,
    "Home · Owner",
    "Al-Noor Mobiles",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 24f, background = 0xff0A1A3F, padding = Insets(18f, 18f, 18f, 18f)), control = Action("Daily collections", Route.Payments), children = listOf(
                Part(Kind.Row, Style(cross = Align.Center, main = Align.Between), children = listOf(
                    Part(Kind.Text, Style(fontSize = 13f, ink = 0xffB4C1E4, boldness = 700), text = "Collected today"),
                    Part(Kind.Text, Style(fontSize = 12.5f, ink = 0xff22D3EE, boldness = 700), text = "7 receipts"),
                )),
                Part(Kind.Text, Style(fontSize = 36f, lineHeight = 42f, ink = 0xffFFFFFF, boldness = 800), text = "Rs 42,500"),
                Part(Kind.Row, Style(gap = 3f), children = listOf(
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 27000f, background = 0xff22D3EE)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 8750f, background = 0xff7C8BFF)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 6750f, background = 0xff7FE0B5)),
                )),
                Part(Kind.Row, Style(main = Align.Between), children = listOf(
                    Part(Kind.Column, Style(gap = 1f), children = listOf(
                        Part(Kind.Row, Style(gap = 5f, fontSize = 11.5f, ink = 0xffB4C1E4, boldness = 700, cross = Align.Center), children = listOf(
                            Part(Kind.Space, Style(width = 8f, height = 8f, radius = 2f, background = 0xff22D3EE)),
                            Part(Kind.Text, text = "Cash"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, ink = 0xffFFFFFF, boldness = 700), text = "27,000"),
                    )),
                    Part(Kind.Column, Style(gap = 1f), children = listOf(
                        Part(Kind.Row, Style(gap = 5f, fontSize = 11.5f, ink = 0xffB4C1E4, boldness = 700, cross = Align.Center), children = listOf(
                            Part(Kind.Space, Style(width = 8f, height = 8f, radius = 2f, background = 0xff7C8BFF)),
                            Part(Kind.Text, text = "JazzCash"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, ink = 0xffFFFFFF, boldness = 700), text = "8,750"),
                    )),
                    Part(Kind.Column, Style(gap = 1f), children = listOf(
                        Part(Kind.Row, Style(gap = 5f, fontSize = 11.5f, ink = 0xffB4C1E4, boldness = 700, cross = Align.Center), children = listOf(
                            Part(Kind.Space, Style(width = 8f, height = 8f, radius = 2f, background = 0xff7FE0B5)),
                            Part(Kind.Text, text = "Easypaisa"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, ink = 0xffFFFFFF, boldness = 700), text = "6,750"),
                    )),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(gap = 6f, fontSize = 12f, weight = 1f, ink = 0xff0A1A3F, boldness = 700, cross = Align.Center), control = Action("Collect", Route.CollectFind), children = listOf(
                    Part(Kind.Row, Style(height = 56f, radius = 18f, background = 0xffFFFFFF, ink = 0xff2F3FE0, cross = Align.Center, main = Align.Center, fill = true), children = listOf(
                        Part(Kind.Icon, Style(width = 24f, height = 24f), image = R.drawable.retail_cash),
                    )),
                    Part(Kind.Text, text = "Collect"),
                )),
                Part(Kind.Column, Style(gap = 6f, fontSize = 12f, weight = 1f, ink = 0xff0A1A3F, boldness = 700, cross = Align.Center), control = Action("New sale", Route.SaleCustomer), children = listOf(
                    Part(Kind.Row, Style(height = 56f, radius = 18f, background = 0xffFFFFFF, ink = 0xff2F3FE0, cross = Align.Center, main = Align.Center, fill = true), children = listOf(
                        Part(Kind.Icon, Style(width = 24f, height = 24f), image = R.drawable.detail_document),
                    )),
                    Part(Kind.Text, text = "New sale"),
                )),
                Part(Kind.Column, Style(gap = 6f, fontSize = 12f, weight = 1f, ink = 0xff0A1A3F, boldness = 700, cross = Align.Center), control = Action("Customer", Route.CustomerAdd), children = listOf(
                    Part(Kind.Row, Style(height = 56f, radius = 18f, background = 0xffFFFFFF, ink = 0xff2F3FE0, cross = Align.Center, main = Align.Center, fill = true), children = listOf(
                        Part(Kind.Icon, Style(width = 24f, height = 24f), image = R.drawable.retail_customers),
                    )),
                    Part(Kind.Text, text = "Customer"),
                )),
                Part(Kind.Column, Style(gap = 6f, fontSize = 12f, weight = 1f, ink = 0xff0A1A3F, boldness = 700, cross = Align.Center), control = Action("Phone", Route.PhoneAdd), children = listOf(
                    Part(Kind.Row, Style(height = 56f, radius = 18f, background = 0xffFFFFFF, ink = 0xff2F3FE0, cross = Align.Center, main = Align.Center, fill = true), children = listOf(
                        Part(Kind.Icon, Style(width = 24f, height = 24f), image = R.drawable.phone_outline),
                    )),
                    Part(Kind.Text, text = "Phone"),
                )),
            )),
            Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffFFEFC7, ink = 0xff734900, padding = Insets(14f, 10f, 14f, 10f), cross = Align.Center), control = Action("1 lock is waiting for your approval", Route.LocksApprove), children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_lock),
                Part(Kind.Text, Style(fontSize = 13.5f, weight = 1f, boldness = 800), text = "1 lock is waiting for your approval"),
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.chevron_forward),
            )),
            Part(Kind.Row, Style(gap = 10f, topMargin = 2f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 16f, lineHeight = 24f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Overdue · Rs 27,950"),
                )),
                Part(Kind.Text, Style(minHeight = 28f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("See all 4", Route.LocksOverdue), text = "See all 4"),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 74f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Imran Ali", "Tecno Spark 20 · 12 days late · Rs 9,000 · Locked", Route.ContractLocked), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 800, cross = Align.Center, main = Align.Center), text = "IA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Imran Ali"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Tecno Spark 20 · 12 days late"),
                        Part(Kind.Column, Style(maxWidth = 150f, topMargin = 6f), children = listOf(
                            Part(Kind.Row, Style(gap = 3f), children = listOf(
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD4500F)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                            )),
                        )),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 9,000"),
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_lock),
                            Part(Kind.Text, text = "Locked"),
                        )),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 74f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Ahmed Raza", "Galaxy A15 · 6 days late · Rs 8,750 · To approve", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "AR"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Ahmed Raza"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Galaxy A15 · 6 days late"),
                        Part(Kind.Column, Style(maxWidth = 150f, topMargin = 6f), children = listOf(
                            Part(Kind.Row, Style(gap = 3f), children = listOf(
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD4500F)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                            )),
                        )),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "To approve"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 74f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Rabia Noor", "Redmi 13C · 5 days late · Rs 6,000 · Paused", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "RN"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Rabia Noor"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Redmi 13C · 5 days late"),
                        Part(Kind.Column, Style(maxWidth = 150f, topMargin = 6f), children = listOf(
                            Part(Kind.Row, Style(gap = 3f), children = listOf(
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD4500F)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                            )),
                        )),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 6,000"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Paused"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 10f, padding = Insets(16f, 20f, 16f, 10f), cross = Align.Center), children = listOf(
            Part(Kind.Icon, Style(width = 40f, height = 40f), image = R.drawable.ic_launcher_foreground, brand = true),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 17f, lineHeight = 22f, boldness = 800), heading = true, text = "Al-Noor Mobiles"),
                Part(Kind.Row, Style(gap = 4f, fontSize = 12.5f, ink = 0xff47557A, boldness = 700, cross = Align.Center), control = Action("All branches", Route.BranchSwitcher), children = listOf(
                    Part(Kind.Icon, Style(width = 14f, height = 14f), image = R.drawable.chevron_down),
                    Part(Kind.Text, text = "All branches"),
                )),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Search", Route.Search), description = "Search", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retailer_search),
            )),
            Part(Kind.Column, control = Action("My account", Route.Account), description = "My account", children = listOf(
                Part(Kind.Text, Style(width = 44f, height = 44f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "BA"),
            )),
        )),
    ),
    tabs = true,
)

private fun homeStaffScreen() = Screen(
    Route.HomeStaff,
    "Home · Staff (no lock actions)",
    "Al-Noor Mobiles",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 24f, background = 0xff0A1A3F, padding = Insets(18f, 18f, 18f, 18f)), control = Action("Daily collections", Route.Payments), children = listOf(
                Part(Kind.Row, Style(cross = Align.Center, main = Align.Between), children = listOf(
                    Part(Kind.Text, Style(fontSize = 13f, ink = 0xffB4C1E4, boldness = 700), text = "My collections today"),
                    Part(Kind.Text, Style(fontSize = 12.5f, ink = 0xff22D3EE, boldness = 700), text = "5 receipts"),
                )),
                Part(Kind.Text, Style(fontSize = 36f, lineHeight = 42f, ink = 0xffFFFFFF, boldness = 800), text = "Rs 30,000"),
                Part(Kind.Row, Style(gap = 3f), children = listOf(
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 21250f, background = 0xff22D3EE)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 8750f, background = 0xff7C8BFF)),
                )),
                Part(Kind.Row, Style(main = Align.Between), children = listOf(
                    Part(Kind.Column, Style(gap = 1f), children = listOf(
                        Part(Kind.Row, Style(gap = 5f, fontSize = 11.5f, ink = 0xffB4C1E4, boldness = 700, cross = Align.Center), children = listOf(
                            Part(Kind.Space, Style(width = 8f, height = 8f, radius = 2f, background = 0xff22D3EE)),
                            Part(Kind.Text, text = "Cash"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, ink = 0xffFFFFFF, boldness = 700), text = "21,250"),
                    )),
                    Part(Kind.Column, Style(gap = 1f), children = listOf(
                        Part(Kind.Row, Style(gap = 5f, fontSize = 11.5f, ink = 0xffB4C1E4, boldness = 700, cross = Align.Center), children = listOf(
                            Part(Kind.Space, Style(width = 8f, height = 8f, radius = 2f, background = 0xff7C8BFF)),
                            Part(Kind.Text, text = "JazzCash"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, ink = 0xffFFFFFF, boldness = 700), text = "8,750"),
                    )),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(gap = 6f, fontSize = 12f, weight = 1f, ink = 0xff0A1A3F, boldness = 700, cross = Align.Center), control = Action("Collect", Route.CollectFind), children = listOf(
                    Part(Kind.Row, Style(height = 56f, radius = 18f, background = 0xffFFFFFF, ink = 0xff2F3FE0, cross = Align.Center, main = Align.Center, fill = true), children = listOf(
                        Part(Kind.Icon, Style(width = 24f, height = 24f), image = R.drawable.retail_cash),
                    )),
                    Part(Kind.Text, text = "Collect"),
                )),
                Part(Kind.Column, Style(gap = 6f, fontSize = 12f, weight = 1f, ink = 0xff0A1A3F, boldness = 700, cross = Align.Center), control = Action("New sale", Route.SaleCustomer), children = listOf(
                    Part(Kind.Row, Style(height = 56f, radius = 18f, background = 0xffFFFFFF, ink = 0xff2F3FE0, cross = Align.Center, main = Align.Center, fill = true), children = listOf(
                        Part(Kind.Icon, Style(width = 24f, height = 24f), image = R.drawable.detail_document),
                    )),
                    Part(Kind.Text, text = "New sale"),
                )),
                Part(Kind.Column, Style(gap = 6f, fontSize = 12f, weight = 1f, ink = 0xff0A1A3F, boldness = 700, cross = Align.Center), control = Action("Customer", Route.CustomerAdd), children = listOf(
                    Part(Kind.Row, Style(height = 56f, radius = 18f, background = 0xffFFFFFF, ink = 0xff2F3FE0, cross = Align.Center, main = Align.Center, fill = true), children = listOf(
                        Part(Kind.Icon, Style(width = 24f, height = 24f), image = R.drawable.retail_customers),
                    )),
                    Part(Kind.Text, text = "Customer"),
                )),
                Part(Kind.Column, Style(gap = 6f, fontSize = 12f, weight = 1f, ink = 0xff0A1A3F, boldness = 700, cross = Align.Center), control = Action("Setup QR", Route.SetupQr), children = listOf(
                    Part(Kind.Row, Style(height = 56f, radius = 18f, background = 0xffFFFFFF, ink = 0xff2F3FE0, cross = Align.Center, main = Align.Center, fill = true), children = listOf(
                        Part(Kind.Icon, Style(width = 24f, height = 24f), image = R.drawable.retail_qr),
                    )),
                    Part(Kind.Text, text = "Setup QR"),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, topMargin = 2f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 16f, lineHeight = 24f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Due today"),
                )),
                Part(Kind.Text, Style(minHeight = 28f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("All contracts", Route.Contracts), text = "All contracts"),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 70f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Sana Tariq", "Infinix Hot 40 · 3 of 6 · Rs 5,000 · Due today", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 800, cross = Align.Center, main = Align.Center), text = "ST"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Sana Tariq"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Infinix Hot 40 · 3 of 6"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 5,000"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Due today"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 70f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Umar Javed", "Vivo Y17s · installment 5 of 6 · Rs 4,500 · Due today", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 800, cross = Align.Center, main = Align.Center), text = "UJ"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Umar Javed"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Vivo Y17s · installment 5 of 6"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 4,500"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Due today"),
                    )),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, topMargin = 2f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 16f, lineHeight = 24f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Recent receipts"),
                )),
                Part(Kind.Text, Style(minHeight = 28f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("View all", Route.Payments), text = "View all"),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Farhan Akhtar", "Receipt 1042 · Cash · 2:14 PM · Rs 6,000", Route.Receipt), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_check),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Farhan Akhtar"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Receipt 1042 · Cash · 2:14 PM"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 6,000"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Zain Abbas", "Receipt 1041 · JazzCash · 12:40 PM · Rs 8,750", Route.Receipt), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_check),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Zain Abbas"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Receipt 1041 · JazzCash · 12:40 PM"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 10f, padding = Insets(16f, 20f, 16f, 10f), cross = Align.Center), children = listOf(
            Part(Kind.Icon, Style(width = 40f, height = 40f), image = R.drawable.ic_launcher_foreground, brand = true),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 17f, lineHeight = 22f, boldness = 800), heading = true, text = "Al-Noor Mobiles"),
                Part(Kind.Row, Style(gap = 4f, fontSize = 12.5f, ink = 0xff47557A, boldness = 700, cross = Align.Center), control = Action("Main Bazaar", Route.BranchSwitcher), children = listOf(
                    Part(Kind.Icon, Style(width = 14f, height = 14f), image = R.drawable.chevron_down),
                    Part(Kind.Text, text = "Main Bazaar"),
                )),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Search", Route.Search), description = "Search", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retailer_search),
            )),
            Part(Kind.Column, control = Action("My account", Route.Account), description = "My account", children = listOf(
                Part(Kind.Text, Style(width = 44f, height = 44f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "UK"),
            )),
        )),
    ),
    tabs = true,
)

private fun quickActionsScreen() = Screen(
    Route.QuickActions,
    "Quick actions (+)",
    "What do you want to do?",
    listOf(
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "What do you want to do?"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Main), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
        )),
        Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, border = 0xffE2E7F2, stroke = 1.5f, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
            Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Collect a payment", "Find the customer and take money", Route.CollectFind), children = listOf(
                Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_cash),
                )),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Collect a payment"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Find the customer and take money"),
                )),
                Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                )),
            )),
            Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
            Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("New installment sale", "Customer, phone, terms", Route.SaleCustomer), children = listOf(
                Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_document),
                )),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "New installment sale"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Customer, phone, terms"),
                )),
                Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                )),
            )),
            Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
            Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Add customer", "CNIC, mobile, guarantors", Route.CustomerAdd), children = listOf(
                Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_customers),
                )),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Add customer"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "CNIC, mobile, guarantors"),
                )),
                Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                )),
            )),
            Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
            Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Add phone to stock", "Scan or type the IMEI", Route.PhoneAdd), children = listOf(
                Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.phone_outline),
                )),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Add phone to stock"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Scan or type the IMEI"),
                )),
                Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                )),
            )),
            Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
            Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Set up a sold phone", "Show the one-time setup QR", Route.SetupQr), children = listOf(
                Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_qr),
                )),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Set up a sold phone"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Show the one-time setup QR"),
                )),
                Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                )),
            )),
        )),
    ),
    presentation = Presentation.Sheet,
)

private fun branchSwitcherScreen() = Screen(
    Route.BranchSwitcher,
    "Branch switcher",
    "Choose branch",
    listOf(
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Choose branch"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Main), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
        )),
        Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffF4F5FF, border = 0xff2F3FE0, stroke = 2f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("All branches", "Owner view across the shop", null), children = listOf(
            Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff2F3FE0, stroke = 6f)),
            Part(Kind.Icon, Style(width = 20f, height = 20f, ink = 0xff47557A), image = R.drawable.retail_location),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "All branches"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Owner view across the shop"),
            )),
        )),
        Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffFFFFFF, border = 0xffE2E7F2, stroke = 1.5f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Main Bazaar", "Faisalabad · 3 staff", null), children = listOf(
            Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff8591AE, stroke = 2f)),
            Part(Kind.Icon, Style(width = 20f, height = 20f, ink = 0xff47557A), image = R.drawable.retail_location),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Main Bazaar"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Faisalabad · 3 staff"),
            )),
        )),
        Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffFFFFFF, border = 0xffE2E7F2, stroke = 1.5f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Satyana Road", "Faisalabad · 2 staff", null), children = listOf(
            Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff8591AE, stroke = 2f)),
            Part(Kind.Icon, Style(width = 20f, height = 20f, ink = 0xff47557A), image = R.drawable.retail_location),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Satyana Road"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Faisalabad · 2 staff"),
            )),
        )),
        Part(Kind.Control, control = Action("Manage branches", Route.Branches)),
    ),
    presentation = Presentation.Sheet,
)

private fun searchScreen() = Screen(
    Route.Search,
    "Search",
    "Search",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff566285, boldness = 600), text = "Name, mobile, CNIC, IMEI or receipt number"),
            Part(Kind.Row, Style(gap = 10f, topMargin = 2f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 16f, lineHeight = 24f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Customers"),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Ahmed Raza", "0300 0000001 · Main Bazaar · 6 days late", Route.Customer), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "AR"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Ahmed Raza"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "0300 0000001 · Main Bazaar"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "6 days late"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Bashir Ahmed", "0300 0000009 · Main Bazaar · Up to date", Route.Customer), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "BA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Bashir Ahmed"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "0300 0000009 · Main Bazaar"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Up to date"),
                    )),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, topMargin = 2f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 16f, lineHeight = 24f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Contracts"),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Ahmed Raza · Galaxy A15", "6 monthly · Rs 35,000 left", Route.Contract), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_document),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Ahmed Raza · Galaxy A15"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "6 monthly · Rs 35,000 left"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, topMargin = 2f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 16f, lineHeight = 24f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Phones"),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Galaxy A15 · 128 GB", "IMEI 356938035643809 · Sold", Route.Phone), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.phone_outline),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Galaxy A15 · 128 GB"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "IMEI 356938035643809"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Sold"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 10f, padding = Insets(16f, 20f, 16f, 10f), cross = Align.End), children = listOf(
            Part(Kind.Row, Style(width = 50f, height = 50f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Main), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Control, Style(weight = 1f), control = Field("Search", "ahm", "")),
        )),
    ),
)

private fun paymentsScreen() = Screen(
    Route.Payments,
    "Daily collections",
    "Payments",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Previous day", null), description = "Previous day", children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
                )),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 15f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center, fill = true), control = Action("Today, 10 Dec", null), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.tab_plan),
                        Part(Kind.Text, text = "Today, 10 Dec"),
                    )),
                )),
                Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Next day", null), description = "Next day", children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.chevron_forward),
                )),
            )),
            Part(Kind.Column, Style(gap = 8f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 700), text = "Collected · All branches"),
                        Part(Kind.Text, Style(fontSize = 28f, lineHeight = 41f, ink = 0xff0A1A3F, boldness = 800), text = "Rs 42,500"),
                    )),
                    Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "7 receipts"),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "Cash · 4"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 27,000"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "JazzCash · 1"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 8,750"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "Easypaisa · 2"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 6,750"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "Usman Khalid · 5"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 30,000"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "Bilal Ahmed · 2"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 12,500"),
                    )),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, topMargin = 2f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 16f, lineHeight = 24f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Receipts"),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Farhan Akhtar", "1042 · Cash · Usman · 2:14 PM · Rs 6,000", Route.Receipt), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_check),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Farhan Akhtar"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "1042 · Cash · Usman · 2:14 PM"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 6,000"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Zain Abbas", "1041 · JazzCash · Usman · 12:40 PM · Rs 8,750", Route.Receipt), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_check),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Zain Abbas"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "1041 · JazzCash · Usman · 12:40 PM"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Waqas Iqbal", "1040 · Easypaisa · Bilal · 11:55 AM · Rs 4,500", Route.Receipt), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_check),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Waqas Iqbal"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "1040 · Easypaisa · Bilal · 11:55 AM"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 4,500"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Waqas Iqbal", "1039 · Voided: wrong amount · Void", Route.Receipt), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Waqas Iqbal"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "1039 · Voided: wrong amount"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Void"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Main), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Payments"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Share day summary", null), description = "Share day summary", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_share),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Collect a payment", Route.CollectFind, primary = true)),
            )),
        )),
    ),
)

private fun collectFindScreen() = Screen(
    Route.CollectFind,
    "Collect · find customer",
    "Collect payment",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Find customer", "", "Name, mobile, CNIC or IMEI")),
            Part(Kind.Row, Style(gap = 10f, topMargin = 2f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 16f, lineHeight = 24f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Due and overdue"),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Imran Ali", "Tecno Spark 20 · locked · Rs 9,000 · 12 days late", Route.CollectAmount), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 800, cross = Align.Center, main = Align.Center), text = "IA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Imran Ali"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Tecno Spark 20 · locked"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 9,000"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "12 days late"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Ahmed Raza", "Galaxy A15 · Rs 8,750 · 6 days late", Route.CollectAmount), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "AR"),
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
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Rabia Noor", "Redmi 13C · Rs 6,000 · 5 days late", Route.CollectAmount), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "RN"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Rabia Noor"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Redmi 13C"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 6,000"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "5 days late"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Kashif Mehmood", "Infinix Smart 8 · Rs 4,200 · 2 days late", Route.CollectAmount), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "KM"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Kashif Mehmood"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Infinix Smart 8"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 4,200"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "2 days late"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Sana Tariq", "Infinix Hot 40 · Rs 5,000 · Due today", Route.CollectAmount), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 800, cross = Align.Center, main = Align.Center), text = "ST"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Sana Tariq"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Infinix Hot 40"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 5,000"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Due today"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Umar Javed", "Vivo Y17s · Rs 4,500 · Due today", Route.CollectAmount), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 800, cross = Align.Center, main = Align.Center), text = "UJ"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Umar Javed"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Vivo Y17s"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 4,500"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Due today"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Main), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Collect payment"),
            )),
        )),
    ),
)
