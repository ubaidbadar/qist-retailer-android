package pk.qist.retailer.ui.retailer

import pk.qist.retailer.R

internal val contractsScreens = listOf(
    contractsScreen(),
    contractScreen(),
    contractScheduleScreen(),
    contractPhoneScreen(),
    contractLockedScreen(),
    contractPaidScreen(),
    contractMenuScreen(),
    cancelContractScreen(),
    agreementScreen(),
    factoryResetScreen(),
)

private fun contractsScreen() = Screen(
    Route.Contracts,
    "Contracts",
    "Contracts",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Search", "", "Customer, phone or IMEI")),
            Part(Kind.Row, Style(gap = 7f, cross = Align.Center), children = listOf(
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, border = 0xff0A1A3F, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Active", null), pick = 0, options = Choices(listOf("Active", "Completed", "Defaulted", "Cancelled"), 0, listOf(null, null, null, null)), text = "Active"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Completed", null), pick = 1, options = Choices(listOf("Active", "Completed", "Defaulted", "Cancelled"), 0, listOf(null, null, null, null)), text = "Completed"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Defaulted", null), pick = 2, options = Choices(listOf("Active", "Completed", "Defaulted", "Cancelled"), 0, listOf(null, null, null, null)), text = "Defaulted"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Cancelled", null), pick = 3, options = Choices(listOf("Active", "Completed", "Defaulted", "Cancelled"), 0, listOf(null, null, null, null)), text = "Cancelled"),
            )),
            Part(Kind.Text, Style(fontSize = 12f, lineHeight = 17f, ink = 0xff566285, boldness = 600), text = "Amount shown is the balance left"),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 76f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Imran Ali", "Tecno Spark 20 · Rs 27,000 · Locked", Route.ContractLocked), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 800, cross = Align.Center, main = Align.Center), text = "IA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Imran Ali"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Tecno Spark 20"),
                        Part(Kind.Column, Style(maxWidth = 170f, topMargin = 7f), children = listOf(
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
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 27,000"),
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_lock),
                            Part(Kind.Text, text = "Locked"),
                        )),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 76f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Ahmed Raza", "Galaxy A15 · Rs 35,000 · Late", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "AR"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Ahmed Raza"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Galaxy A15"),
                        Part(Kind.Column, Style(maxWidth = 170f, topMargin = 7f), children = listOf(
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
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 35,000"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Late"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 76f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Sana Tariq", "Infinix Hot 40 · Rs 20,000 · Due today", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 800, cross = Align.Center, main = Align.Center), text = "ST"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Sana Tariq"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Infinix Hot 40"),
                        Part(Kind.Column, Style(maxWidth = 170f, topMargin = 7f), children = listOf(
                            Part(Kind.Row, Style(gap = 3f), children = listOf(
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffC98A00)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                            )),
                        )),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 20,000"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Due today"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 76f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Farhan Akhtar", "Redmi 13C · Rs 12,000 · On time", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "FA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Farhan Akhtar"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Redmi 13C"),
                        Part(Kind.Column, Style(maxWidth = 170f, topMargin = 7f), children = listOf(
                            Part(Kind.Row, Style(gap = 3f), children = listOf(
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                            )),
                        )),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 12,000"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "On time"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 76f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Hamza Sheikh", "Infinix Hot 50 · Rs 36,000 · New", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "HS"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Hamza Sheikh"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Infinix Hot 50"),
                        Part(Kind.Column, Style(maxWidth = 170f, topMargin = 7f), children = listOf(
                            Part(Kind.Row, Style(gap = 3f), children = listOf(
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                                Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                            )),
                        )),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 36,000"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "New"),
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
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Contracts"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xff0A1A3F, ink = 0xff22D3EE, border = 0xff0A1A3F, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("New sale", Route.SaleCustomer), description = "New sale", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retailer_add),
            )),
        )),
    ),
)

private fun contractScreen() = Screen(
    Route.Contract,
    "Contract · Summary",
    "Ahmed Raza",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 24f, background = 0xff0A1A3F, padding = Insets(18f, 16f, 18f, 16f)), children = listOf(
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "Balance left"),
                    )),
                    Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "6 days late"),
                )),
                Part(Kind.Text, Style(fontSize = 32f, lineHeight = 46f, ink = 0xffFFFFFF, boldness = 800), text = "Rs 35,000"),
                Part(Kind.Column, Style(radius = 8f, background = 0xffFFFFFF, padding = Insets(6f, 6f, 6f, 6f)), children = listOf(
                    Part(Kind.Row, Style(gap = 3f), children = listOf(
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD4500F)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    )),
                )),
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "Paid Rs 17,500"),
                    )),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "of Rs 52,500"),
                )),
            )),
            Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Summary", Route.Contract), text = "Summary"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Schedule", Route.ContractSchedule), text = "Schedule"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Phone", Route.ContractPhone), text = "Phone"),
            )),
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.state_error),
                Part(Kind.Text, text = "Rs 8,750 was due on 4 Dec. A lock is waiting for approval."),
            )),
            Part(Kind.Column, Style(gap = 4f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Installment"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 8,750 monthly"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Next after this"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "4 Jan 2027"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Cash price"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 54,000"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Down payment"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 12,000"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Markup"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "25% · Rs 10,500"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Branch"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Main Bazaar"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Sold by"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Usman Khalid"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Contracts), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Ahmed Raza"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Samsung Galaxy A15"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Contract actions", Route.ContractMenu), description = "Contract actions", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_ellipsis),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, control = Action("Call", null)),
                Part(Kind.Control, Style(weight = 1f), control = Action("Collect Rs 8,750", Route.CollectAmount, primary = true)),
            )),
        )),
    ),
)

private fun contractScheduleScreen() = Screen(
    Route.ContractSchedule,
    "Contract · Schedule and receipts",
    "Ahmed Raza",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 24f, background = 0xff0A1A3F, padding = Insets(18f, 16f, 18f, 16f)), children = listOf(
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "Balance left"),
                    )),
                    Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "6 days late"),
                )),
                Part(Kind.Text, Style(fontSize = 32f, lineHeight = 46f, ink = 0xffFFFFFF, boldness = 800), text = "Rs 35,000"),
                Part(Kind.Column, Style(radius = 8f, background = 0xffFFFFFF, padding = Insets(6f, 6f, 6f, 6f)), children = listOf(
                    Part(Kind.Row, Style(gap = 3f), children = listOf(
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD4500F)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    )),
                )),
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "Paid Rs 17,500"),
                    )),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "of Rs 52,500"),
                )),
            )),
            Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Summary", Route.Contract), text = "Summary"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Schedule", Route.ContractSchedule), text = "Schedule"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Phone", Route.ContractPhone), text = "Phone"),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(height = 40f, gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 14f, fontSize = 13f, lineHeight = 19f, ink = 0xff566285, boldness = 800), text = "1"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700), text = "4 Oct"),
                    )),
                    Part(Kind.Text, Style(fontSize = 14f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                    Part(Kind.Row, Style(width = 78f, main = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Paid"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(height = 40f, gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 14f, fontSize = 13f, lineHeight = 19f, ink = 0xff566285, boldness = 800), text = "2"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700), text = "4 Nov"),
                    )),
                    Part(Kind.Text, Style(fontSize = 14f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                    Part(Kind.Row, Style(width = 78f, main = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Paid"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(height = 40f, gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 14f, fontSize = 13f, lineHeight = 19f, ink = 0xff566285, boldness = 800), text = "3"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700), text = "4 Dec"),
                    )),
                    Part(Kind.Text, Style(fontSize = 14f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                    Part(Kind.Row, Style(width = 78f, main = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Late"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(height = 40f, gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 14f, fontSize = 13f, lineHeight = 19f, ink = 0xff566285, boldness = 800), text = "4"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700), text = "4 Jan 2027"),
                    )),
                    Part(Kind.Text, Style(fontSize = 14f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                    Part(Kind.Row, Style(width = 78f, main = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Upcoming"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(height = 40f, gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 14f, fontSize = 13f, lineHeight = 19f, ink = 0xff566285, boldness = 800), text = "5"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700), text = "4 Feb 2027"),
                    )),
                    Part(Kind.Text, Style(fontSize = 14f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                    Part(Kind.Row, Style(width = 78f, main = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Upcoming"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(height = 40f, gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 14f, fontSize = 13f, lineHeight = 19f, ink = 0xff566285, boldness = 800), text = "6"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700), text = "4 Mar 2027"),
                    )),
                    Part(Kind.Text, Style(fontSize = 14f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                    Part(Kind.Row, Style(width = 78f, main = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Upcoming"),
                    )),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, topMargin = 2f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 16f, lineHeight = 24f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Receipts"),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 48f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Receipt 0981 · Rs 8,750", "4 Nov · Cash", Route.Receipt), children = listOf(
                    Part(Kind.Row, Style(width = 36f, height = 36f, radius = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_check),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Receipt 0981 · Rs 8,750"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "4 Nov · Cash"),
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
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Contracts), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Ahmed Raza"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Samsung Galaxy A15"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Contract actions", Route.ContractMenu), description = "Contract actions", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_ellipsis),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, control = Action("Call", null)),
                Part(Kind.Control, Style(weight = 1f), control = Action("Collect Rs 8,750", Route.CollectAmount, primary = true)),
            )),
        )),
    ),
)

private fun contractPhoneScreen() = Screen(
    Route.ContractPhone,
    "Contract · Phone controls",
    "Ahmed Raza",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 24f, background = 0xff0A1A3F, padding = Insets(18f, 16f, 18f, 16f)), children = listOf(
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "Balance left"),
                    )),
                    Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "6 days late"),
                )),
                Part(Kind.Text, Style(fontSize = 32f, lineHeight = 46f, ink = 0xffFFFFFF, boldness = 800), text = "Rs 35,000"),
                Part(Kind.Column, Style(radius = 8f, background = 0xffFFFFFF, padding = Insets(6f, 6f, 6f, 6f)), children = listOf(
                    Part(Kind.Row, Style(gap = 3f), children = listOf(
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD4500F)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    )),
                )),
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "Paid Rs 17,500"),
                    )),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "of Rs 52,500"),
                )),
            )),
            Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Summary", Route.Contract), text = "Summary"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Schedule", Route.ContractSchedule), text = "Schedule"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Phone", Route.ContractPhone), text = "Phone"),
            )),
            Part(Kind.Column, Style(gap = 8f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 16f, lineHeight = 23f, ink = 0xff0A1A3F, boldness = 800), text = "Phone controls"),
                    )),
                    Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.notice_unlock),
                        Part(Kind.Text, text = "Unlocked"),
                    )),
                )),
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Device link"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Linked"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Last seen"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Today, 3:12 PM"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Last request"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Lock · to approve"),
                    )),
                )),
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(height = 46f, gap = 8f, radius = 16f, fontSize = 15f, weight = 1f, background = 0xffB23B0B, ink = 0xffFFFFFF, boldness = 700, border = 0xffB23B0B, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Lock phone", Route.LockConfirm, primary = true), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.detail_lock),
                        Part(Kind.Text, text = "Lock phone"),
                    )),
                    Part(Kind.Row, Style(height = 46f, gap = 8f, radius = 16f, fontSize = 15f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Pause", Route.PauseLock), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.retail_pause),
                        Part(Kind.Text, text = "Pause"),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 6f, radius = 20f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_shield),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Factory reset"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Blocked by Qist Lock"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(minHeight = 44f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("Change", Route.FactoryReset), text = "Change"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.phone_outline),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Customer app"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Installed and signed in"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Ready"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Contracts), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Ahmed Raza"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Samsung Galaxy A15"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Contract actions", Route.ContractMenu), description = "Contract actions", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_ellipsis),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, control = Action("Call", null)),
                Part(Kind.Control, Style(weight = 1f), control = Action("Collect Rs 8,750", Route.CollectAmount, primary = true)),
            )),
        )),
    ),
)

private fun contractLockedScreen() = Screen(
    Route.ContractLocked,
    "Contract · Locked phone",
    "Imran Ali",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 24f, background = 0xff0A1A3F, padding = Insets(18f, 16f, 18f, 16f)), children = listOf(
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "Balance left"),
                    )),
                    Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_lock),
                        Part(Kind.Text, text = "Locked"),
                    )),
                )),
                Part(Kind.Text, Style(fontSize = 32f, lineHeight = 46f, ink = 0xffFFFFFF, boldness = 800), text = "Rs 27,000"),
                Part(Kind.Column, Style(radius = 8f, background = 0xffFFFFFF, padding = Insets(6f, 6f, 6f, 6f)), children = listOf(
                    Part(Kind.Row, Style(gap = 3f), children = listOf(
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD4500F)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                        Part(Kind.Space, Style(height = 10f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    )),
                )),
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "Paid Rs 27,000"),
                    )),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "of Rs 54,000"),
                )),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xff0A1A3F, ink = 0xffFFFFFF, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_lock),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 16f, lineHeight = 23f, ink = 0xff0A1A3F, boldness = 800), text = "This phone is locked"),
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "Since 2 Dec · confirmed by the phone"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Overdue"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 9,000 · 12 days"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Locked by"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Bilal Ahmed"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Last seen"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Today, 1:05 PM"),
                    )),
                )),
                Part(Kind.Row, Style(height = 46f, gap = 8f, radius = 16f, fontSize = 15f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Unlock without payment", Route.UnlockConfirm), children = listOf(
                    Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.notice_unlock),
                    Part(Kind.Text, text = "Unlock without payment"),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.payment_info),
                Part(Kind.Text, text = "It unlocks on its own once the overdue amount is recorded. Emergency calls keep working."),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Contracts), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Imran Ali"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Tecno Spark 20"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Contract actions", Route.ContractMenu), description = "Contract actions", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_ellipsis),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, control = Action("Call", null)),
                Part(Kind.Control, Style(weight = 1f), control = Action("Collect Rs 9,000", Route.CollectAmount, primary = true)),
            )),
        )),
    ),
)

private fun contractPaidScreen() = Screen(
    Route.ContractPaid,
    "Contract · Completed",
    "Nadia Hussain",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(24f, 0f, 24f, 0f), cross = Align.Center, main = Align.Center, textAlign = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 72f, height = 72f, radius = 24f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_confirm),
            )),
            Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Fully paid"),
            Part(Kind.Text, Style(maxWidth = 290f, fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "All 6 installments are paid. The phone is released and Qist no longer controls it."),
            Part(Kind.Column, Style(gap = 10f, topMargin = 12f, cross = Align.Center), children = listOf(
                Part(Kind.Control, control = Action("Share completion receipt", Route.Receipt, primary = true)),
                Part(Kind.Control, control = Action("Sell another phone", Route.SaleCustomer)),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Contracts), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Nadia Hussain"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Vivo Y17s"),
            )),
        )),
    ),
)

private fun contractMenuScreen() = Screen(
    Route.ContractMenu,
    "Contract actions",
    "Contract actions",
    listOf(
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Contract actions"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Contract), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
        )),
        Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, border = 0xffE2E7F2, stroke = 1.5f, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
            Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("View agreement", "Print or share", Route.Agreement), children = listOf(
                Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_document),
                )),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "View agreement"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Print or share"),
                )),
                Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                )),
            )),
            Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
            Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Documents", "CNIC, invoice, agreement", Route.Documents), children = listOf(
                Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_upload),
                )),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Documents"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "CNIC, invoice, agreement"),
                )),
                Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                )),
            )),
            Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
            Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Phone setup QR", "For a factory-reset phone", Route.SetupQr), children = listOf(
                Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_qr),
                )),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Phone setup QR"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "For a factory-reset phone"),
                )),
                Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                )),
            )),
            Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
            Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
                )),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Cancel contract"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Not available: installments are paid"),
                )),
                Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                    Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Off"),
                )),
            )),
        )),
    ),
    presentation = Presentation.Sheet,
)

private fun cancelContractScreen() = Screen(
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
)

private fun agreementScreen() = Screen(
    Route.Agreement,
    "Installment agreement",
    "Agreement",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 8f, radius = 20f, background = 0xffFFFFFF, padding = Insets(18f, 18f, 18f, 18f)), children = listOf(
                Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 800, textAlign = Align.Center), text = "Al-Noor Mobiles"),
                Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff47557A, boldness = 600, textAlign = Align.Center), text = "Installment sale agreement · 4 Sep 2026"),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff47557A, boldness = 500), text = "Buyer"),
                        )),
                        Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Ahmed Raza"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff47557A, boldness = 500), text = "CNIC"),
                        )),
                        Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "33100-0000001-1"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff47557A, boldness = 500), text = "Phone"),
                        )),
                        Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Samsung Galaxy A15"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff47557A, boldness = 500), text = "IMEI"),
                        )),
                        Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "356938035643809"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff47557A, boldness = 500), text = "Guarantor"),
                        )),
                        Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Ali Raza (brother)"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff47557A, boldness = 500), text = "Cash price"),
                        )),
                        Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 54,000"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff47557A, boldness = 500), text = "Down payment"),
                        )),
                        Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 12,000"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff47557A, boldness = 500), text = "Installments"),
                        )),
                        Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "6 × Rs 8,750"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff47557A, boldness = 500), text = "First due"),
                        )),
                        Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "4 Oct 2026"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff1F2A4A, boldness = 500), text = "[YOUR AGREEMENT TERMS: ownership, late payment, remote locking, guarantor responsibility]"),
                Part(Kind.Row, Style(gap = 20f, topMargin = 34f), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Space),
                        Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff1F2A4A, boldness = 500), text = "Buyer signature"),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Space),
                        Part(Kind.Text, Style(fontSize = 11.5f, lineHeight = 17f, ink = 0xff1F2A4A, boldness = 500), text = "Shop signature"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Contract), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Agreement"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Share agreement", null), description = "Share agreement", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_share),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Print", null)),
                Part(Kind.Control, Style(weight = 1f), control = Action("WhatsApp", null, primary = true)),
            )),
        )),
    ),
)

private fun factoryResetScreen() = Screen(
    Route.FactoryReset,
    "Factory reset permission · owner",
    "Factory reset",
    listOf(
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Factory reset"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.ContractPhone), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
        )),
        Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
            Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.state_error),
            Part(Kind.Text, text = "Allowing a reset lets this phone be wiped from Settings, which removes lock control. Use it only for repairs."),
        )),
        Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Allow reset on this phone"),
            )),
            Part(Kind.Control, control = Toggle("Allow reset on this phone", false)),
        )),
        Part(Kind.Control, control = Field("Reason", "", "Say why, in a few words")),
        Part(Kind.Control, control = Action("Save", Route.ContractPhone, primary = true)),
    ),
    presentation = Presentation.Sheet,
)
