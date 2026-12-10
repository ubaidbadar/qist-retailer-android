package pk.qist.retailer.ui.retailer

import pk.qist.retailer.R

internal val customersScreens = listOf(
    customersScreen(),
    customerScreen(),
    customerAddScreen(),
    customerDuplicateScreen(),
    guarantorAddScreen(),
    documentsScreen(),
    documentReviewScreen(),
    deleteCustomerScreen(),
)

private fun customersScreen() = Screen(
    Route.Customers,
    "Customers",
    "Customers",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Search", "", "Name, mobile or CNIC")),
            Part(Kind.Row, Style(gap = 7f, cross = Align.Center), children = listOf(
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, border = 0xff0A1A3F, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("All", null), pick = 0, options = Choices(listOf("All", "Overdue", "Due today", "Clear"), 0, listOf(null, null, null, null)), text = "All"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Overdue", null), pick = 1, options = Choices(listOf("All", "Overdue", "Due today", "Clear"), 0, listOf(null, null, null, null)), text = "Overdue"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Due today", null), pick = 2, options = Choices(listOf("All", "Overdue", "Due today", "Clear"), 0, listOf(null, null, null, null)), text = "Due today"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Clear", null), pick = 3, options = Choices(listOf("All", "Overdue", "Due today", "Clear"), 0, listOf(null, null, null, null)), text = "Clear"),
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
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Farhan Akhtar", "0300 0000005 · Satyana Road · On time", Route.Customer), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "FA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Farhan Akhtar"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "0300 0000005 · Satyana Road"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "On time"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Hamza Sheikh", "0300 0000012 · Main Bazaar · New", Route.Customer), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "HS"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Hamza Sheikh"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "0300 0000012 · Main Bazaar"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "New"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Imran Ali", "0300 0000002 · Main Bazaar · Locked", Route.Customer), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 800, cross = Align.Center, main = Align.Center), text = "IA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Imran Ali"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "0300 0000002 · Main Bazaar"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_lock),
                            Part(Kind.Text, text = "Locked"),
                        )),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Nadia Hussain", "0300 0000007 · Satyana · Completed", Route.Customer), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 800, cross = Align.Center, main = Align.Center), text = "NH"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Nadia Hussain"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "0300 0000007 · Satyana"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Completed"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Sana Tariq", "0300 0000004 · Main Bazaar · Due today", Route.Customer), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 800, cross = Align.Center, main = Align.Center), text = "ST"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Sana Tariq"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "0300 0000004 · Main Bazaar"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Due today"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 8f, padding = Insets(16f, 22f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 26f, lineHeight = 34f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Customers"),
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "128 customers"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xff0A1A3F, ink = 0xff22D3EE, border = 0xff0A1A3F, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Add customer", Route.CustomerAdd), description = "Add customer", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retailer_add),
            )),
        )),
    ),
    tabs = true,
)

private fun customerScreen() = Screen(
    Route.Customer,
    "Customer profile",
    "Customer",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(width = 56f, height = 56f, radius = 18f, fontSize = 18f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "AR"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 20f, lineHeight = 29f, ink = 0xff0A1A3F, boldness = 800), text = "Ahmed Raza"),
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "S/O Muhammad Raza · Main Bazaar"),
                    )),
                )),
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 15f, weight = 1f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 700, border = 0xffE8EBFD, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Call", null), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.payment_call),
                        Part(Kind.Text, text = "Call"),
                    )),
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 15f, weight = 1f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 700, border = 0xffE8EBFD, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("WhatsApp", null), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.payment_chat),
                        Part(Kind.Text, text = "WhatsApp"),
                    )),
                )),
            )),
            Part(Kind.Row, Style(gap = 8f), children = listOf(
                Part(Kind.Column, Style(radius = 16f, weight = 1f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                    Part(Kind.Text, Style(fontSize = 12f, lineHeight = 17f, ink = 0xff47557A, boldness = 700), text = "Balance"),
                    Part(Kind.Text, Style(fontSize = 17f, lineHeight = 25f, ink = 0xff0A1A3F, boldness = 800), text = "Rs 35,000"),
                )),
                Part(Kind.Column, Style(radius = 16f, weight = 1f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                    Part(Kind.Text, Style(fontSize = 12f, lineHeight = 17f, ink = 0xff47557A, boldness = 700), text = "Overdue"),
                    Part(Kind.Text, Style(fontSize = 17f, lineHeight = 25f, ink = 0xff9C3607, boldness = 800), text = "Rs 8,750"),
                )),
                Part(Kind.Column, Style(radius = 16f, weight = 1f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                    Part(Kind.Text, Style(fontSize = 12f, lineHeight = 17f, ink = 0xff47557A, boldness = 700), text = "Contracts"),
                    Part(Kind.Text, Style(fontSize = 17f, lineHeight = 25f, ink = 0xff0A1A3F, boldness = 800), text = "1"),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, topMargin = 2f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 16f, lineHeight = 24f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Contracts"),
                )),
                Part(Kind.Text, Style(minHeight = 28f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("New sale", Route.SalePhone), text = "New sale"),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 76f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("A15", "Galaxy A15 · 6 monthly · since 4 Sep · Rs 35,000 · Late", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "A15"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Galaxy A15"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "6 monthly · since 4 Sep"),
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
            )),
            Part(Kind.Column, Style(gap = 4f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "CNIC"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "33100-0000001-1"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Mobile"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "0300 0000001"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Address"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Peoples Colony, Faisalabad"),
                    )),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 52f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_shield),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Guarantor: Ali Raza"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Brother · 0300 0000021"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(minHeight = 44f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("Call", null), text = "Call"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 52f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Action("Documents 2 accepted · 1 to review", Route.Documents), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_document),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Documents"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "2 accepted · 1 to review"),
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
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Customers), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Customer"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Edit customer", Route.CustomerAdd), description = "Edit customer", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_edit),
            )),
        )),
    ),
)

private fun customerAddScreen() = Screen(
    Route.CustomerAdd,
    "Add customer",
    "Add customer",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Full name", "Hamza Sheikh", "")),
            Part(Kind.Control, control = Field("Father or husband name", "Tariq Sheikh", "")),
            Part(Kind.Control, control = Field("CNIC", "33100-0000012-3", "")),
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Field("Mobile", "0300 0000012", "")),
                Part(Kind.Control, Style(weight = 1f), control = Field("Second mobile", "", "Optional")),
            )),
            Part(Kind.Control, control = Field("Address", "Madina Town, Faisalabad", "")),
            Part(Kind.Column, Style(gap = 6f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, ink = 0xff47557A, boldness = 700), text = "Home branch"),
                Part(Kind.Row, Style(height = 50f, gap = 10f, radius = 14f, fontSize = 15f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 600, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(14f, 0f, 14f, 0f), cross = Align.Center), control = Action("Main Bazaar", null), description = "Home branch: Main Bazaar", children = listOf(
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.payment_shop),
                    Part(Kind.Text, Style(weight = 1f), text = "Main Bazaar"),
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_down),
                )),
            )),
            Part(Kind.Row, Style(height = 48f, gap = 8f, radius = 16f, fontSize = 15f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 700, border = 0xffE8EBFD, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Add guarantor (up to 2)", Route.GuarantorAdd), children = listOf(
                Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.retailer_add),
                Part(Kind.Text, text = "Add guarantor (up to 2)"),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Customers), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Add customer"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Save customer", Route.Customer, primary = true)),
            )),
        )),
    ),
)

private fun customerDuplicateScreen() = Screen(
    Route.CustomerDuplicate,
    "Add customer · CNIC already exists",
    "Add customer",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Full name", "Ahmed Raza", "")),
            Part(Kind.Control, control = Field("Father or husband name", "Muhammad Raza", "")),
            Part(Kind.Column, Style(gap = 6f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, ink = 0xff47557A, boldness = 700), text = "CNIC"),
                Part(Kind.Control, control = Field("CNIC", "33100-0000001-1", "")),
                Part(Kind.Row, Style(gap = 6f, fontSize = 12.5f, lineHeight = 18f, ink = 0xff9C3607, boldness = 600), children = listOf(
                    Part(Kind.Icon, Style(width = 15f, height = 15f), image = R.drawable.state_error),
                    Part(Kind.Text, text = "A customer with this CNIC already exists."),
                )),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(10f, 10f, 10f, 10f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 48f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Ahmed Raza", "Main Bazaar · 6 days late on 1 contract", Route.Customer), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "AR"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Ahmed Raza"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Main Bazaar · 6 days late on 1 contract"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.state_error),
                Part(Kind.Text, text = "Customers are shared by all branches, so you will see a defaulter from another branch too."),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Customers), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Add customer"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Open existing customer", Route.Customer, primary = true)),
            )),
        )),
    ),
)

private fun guarantorAddScreen() = Screen(
    Route.GuarantorAdd,
    "Add guarantor",
    "Guarantor 1",
    listOf(
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Guarantor 1"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.CustomerAdd), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
        )),
        Part(Kind.Control, control = Field("Full name", "Ali Raza", "")),
        Part(Kind.Control, control = Field("CNIC", "33100-0000021-5", "")),
        Part(Kind.Control, control = Field("Mobile", "0300 0000021", "")),
        Part(Kind.Control, control = Field("Relation to customer", "Brother", "")),
        Part(Kind.Control, control = Action("Add guarantor", Route.CustomerAdd, primary = true)),
    ),
    presentation = Presentation.Sheet,
)

private fun documentsScreen() = Screen(
    Route.Documents,
    "Documents",
    "Documents",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.payment_info),
                Part(Kind.Text, text = "Private files. Only people with access can open them."),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 60f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Customer CNIC · front", "Uploaded by staff · 4 Sep · Accepted", Route.DocumentReview), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_document),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Customer CNIC · front"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Uploaded by staff · 4 Sep"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_check),
                            Part(Kind.Text, text = "Accepted"),
                        )),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 60f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Customer CNIC · back", "Uploaded by staff · 4 Sep · Accepted", Route.DocumentReview), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_document),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Customer CNIC · back"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Uploaded by staff · 4 Sep"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_check),
                            Part(Kind.Text, text = "Accepted"),
                        )),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 60f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Guarantor CNIC · front", "From customer app · today · Review", Route.DocumentReview), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_document),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Guarantor CNIC · front"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "From customer app · today"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Review"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 60f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffFFEADF, ink = 0xff9C3607, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_upload),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Signed agreement"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Requested from customer"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Waiting"),
                    )),
                )),
            )),
            Part(Kind.Row, Style(height = 48f, gap = 8f, radius = 16f, fontSize = 15f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 700, border = 0xffE8EBFD, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Request from customer", null), children = listOf(
                Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.payment_chat),
                Part(Kind.Text, text = "Request from customer"),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Customer), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Documents"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Ahmed Raza"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Take photo", null, primary = true)),
                Part(Kind.Control, Style(weight = 1f), control = Action("Choose file", null)),
            )),
        )),
    ),
)

private fun documentReviewScreen() = Screen(
    Route.DocumentReview,
    "Document review · owner or manager",
    "Guarantor CNIC · front",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Text, Style(height = 230f, radius = 20f, fontSize = 13f, background = 0xffDFE4F1, ink = 0xff47557A, boldness = 700, cross = Align.Center, main = Align.Center, fill = true), text = "CNIC photo"),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Belongs to"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Ali Raza"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Size"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "840 KB"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Check"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Ready"),
                    )),
                )),
            )),
            Part(Kind.Control, control = Field("Message if rejecting", "", "e.g. Photo is blurry, please retake")),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Documents), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Guarantor CNIC · front"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "From customer app · today"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Reject", Route.Documents)),
                Part(Kind.Control, Style(weight = 1f), control = Action("Accept", Route.Documents, primary = true)),
            )),
        )),
    ),
)

private fun deleteCustomerScreen() = Screen(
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
)
