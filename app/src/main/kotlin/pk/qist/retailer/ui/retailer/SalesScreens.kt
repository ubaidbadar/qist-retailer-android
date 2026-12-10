package pk.qist.retailer.ui.retailer

import pk.qist.retailer.R

internal val salesScreens = listOf(
    saleCustomerScreen(),
    salePhoneScreen(),
    saleTermsScreen(),
    saleReviewScreen(),
    saleDoneScreen(),
    setupQrScreen(),
    setupDoneScreen(),
)

private fun saleCustomerScreen() = Screen(
    Route.SaleCustomer,
    "Sale 1 · Customer",
    "New sale",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Find customer", "", "Name, mobile or CNIC")),
            Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffF4F5FF, border = 0xff2F3FE0, stroke = 2f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Hamza Sheikh", "0300 0000012 · no open contracts · New", null), children = listOf(
                Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff2F3FE0, stroke = 6f)),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Hamza Sheikh"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "0300 0000012 · no open contracts"),
                )),
                Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "New"),
            )),
            Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffFFFFFF, border = 0xffE2E7F2, stroke = 1.5f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Sana Tariq", "0300 0000004 · 1 active contract · Due today", null), children = listOf(
                Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff8591AE, stroke = 2f)),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Sana Tariq"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "0300 0000004 · 1 active contract"),
                )),
                Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Due today"),
            )),
            Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffFFFFFF, border = 0xffE2E7F2, stroke = 1.5f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Farhan Akhtar", "0300 0000005 · 1 active contract · On time", null), children = listOf(
                Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff8591AE, stroke = 2f)),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Farhan Akhtar"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "0300 0000005 · 1 active contract"),
                )),
                Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "On time"),
            )),
            Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffFFFFFF, border = 0xffE2E7F2, stroke = 1.5f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Ahmed Raza", "0300 0000001 · 1 active contract · 6 days late", null), children = listOf(
                Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff8591AE, stroke = 2f)),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Ahmed Raza"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "0300 0000001 · 1 active contract"),
                )),
                Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "6 days late"),
            )),
            Part(Kind.Control, control = Action("Add new customer", Route.CustomerAdd)),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Main), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "New sale"),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 0f, 16f, 10f)), children = listOf(
            Part(Kind.Column, Style(gap = 8f), children = listOf(
                Part(Kind.Row, Style(gap = 5f, cross = Align.Center), children = listOf(
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                )),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 700), text = "Step 1 of 3 · Customer"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Next: choose phone", Route.SalePhone, primary = true)),
            )),
        )),
    ),
)

private fun salePhoneScreen() = Screen(
    Route.SalePhone,
    "Sale 2 · Phone",
    "New sale",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 6f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, ink = 0xff47557A, boldness = 700), text = "Selling branch"),
                Part(Kind.Row, Style(height = 50f, gap = 10f, radius = 14f, fontSize = 15f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 600, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(14f, 0f, 14f, 0f), cross = Align.Center), control = Action("Main Bazaar", null), description = "Selling branch: Main Bazaar", children = listOf(
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.retail_location),
                    Part(Kind.Text, Style(weight = 1f), text = "Main Bazaar"),
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_down),
                )),
            )),
            Part(Kind.Control, control = Field("Find phone in stock", "", "IMEI, brand or model")),
            Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffF4F5FF, border = 0xff2F3FE0, stroke = 2f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Infinix Hot 50 · 128 GB", "Black · IMEI 356938035643817 · PTA", null), children = listOf(
                Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff2F3FE0, stroke = 6f)),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Infinix Hot 50 · 128 GB"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Black · IMEI 356938035643817"),
                )),
                Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_check),
                    Part(Kind.Text, text = "PTA"),
                )),
            )),
            Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffFFFFFF, border = 0xffE2E7F2, stroke = 1.5f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Galaxy A06 · 64 GB", "Blue · IMEI 356938035643825 · PTA", null), children = listOf(
                Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff8591AE, stroke = 2f)),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Galaxy A06 · 64 GB"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Blue · IMEI 356938035643825"),
                )),
                Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_check),
                    Part(Kind.Text, text = "PTA"),
                )),
            )),
            Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffFFFFFF, border = 0xffE2E7F2, stroke = 1.5f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Tecno Spark 30 · 256 GB", "Silver · IMEI 356938035643833 · PTA", null), children = listOf(
                Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff8591AE, stroke = 2f)),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Tecno Spark 30 · 256 GB"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Silver · IMEI 356938035643833"),
                )),
                Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_check),
                    Part(Kind.Text, text = "PTA"),
                )),
            )),
            Part(Kind.Control, control = Action("Add phone to this branch", Route.PhoneAdd)),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.SaleCustomer), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "New sale"),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 0f, 16f, 10f)), children = listOf(
            Part(Kind.Column, Style(gap = 8f), children = listOf(
                Part(Kind.Row, Style(gap = 5f, cross = Align.Center), children = listOf(
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                )),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 700), text = "Step 2 of 3 · Phone"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Next: set terms", Route.SaleTerms, primary = true)),
            )),
        )),
    ),
)

private fun saleTermsScreen() = Screen(
    Route.SaleTerms,
    "Sale 3 · Terms",
    "New sale",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 7f, cross = Align.Center), children = listOf(
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("3 mo", null), pick = 0, options = Choices(listOf("3 mo", "6 mo · 20%", "12 mo", "Custom"), 1, listOf(null, null, null, null)), text = "3 mo"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, border = 0xff0A1A3F, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("6 mo · 20%", null), pick = 1, options = Choices(listOf("3 mo", "6 mo · 20%", "12 mo", "Custom"), 1, listOf(null, null, null, null)), text = "6 mo · 20%"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("12 mo", null), pick = 2, options = Choices(listOf("3 mo", "6 mo · 20%", "12 mo", "Custom"), 1, listOf(null, null, null, null)), text = "12 mo"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Custom", null), pick = 3, options = Choices(listOf("3 mo", "6 mo · 20%", "12 mo", "Custom"), 1, listOf(null, null, null, null)), text = "Custom"),
            )),
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Field("Cash price (Rs)", "40,000", "")),
                Part(Kind.Control, Style(weight = 1f), control = Field("Down payment (Rs)", "10,000", "")),
            )),
            Part(Kind.Row, Style(gap = 8f), children = listOf(
                Part(Kind.Column, Style(width = 78f), children = listOf(
                    Part(Kind.Control, control = Field("Markup %", "20", "")),
                )),
                Part(Kind.Column, Style(width = 96f), children = listOf(
                    Part(Kind.Control, control = Field("Installments", "6", "")),
                )),
                Part(Kind.Column, Style(gap = 6f, weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 13f, ink = 0xff47557A, boldness = 700), text = "Paid"),
                    Part(Kind.Row, Style(height = 50f, gap = 10f, radius = 14f, fontSize = 15f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 600, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(14f, 0f, 14f, 0f), cross = Align.Center), control = Action("Monthly", null), description = "Paid: Monthly", children = listOf(
                        Part(Kind.Text, Style(weight = 1f), text = "Monthly"),
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_down),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 8f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 700), text = "Markup is calculated on"),
                Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                    Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Remaining balance", null), pick = 0, options = Choices(listOf("Remaining balance", "Full cash price"), 0, listOf(null, null)), text = "Remaining balance"),
                    Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Full cash price", null), pick = 1, options = Choices(listOf("Remaining balance", "Full cash price"), 0, listOf(null, null)), text = "Full cash price"),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Field("First due date", "10 Jan 2027", "")),
                Part(Kind.Column, Style(gap = 6f, weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 13f, ink = 0xff47557A, boldness = 700), text = "Down paid by"),
                    Part(Kind.Row, Style(height = 50f, gap = 10f, radius = 14f, fontSize = 15f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 600, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(14f, 0f, 14f, 0f), cross = Align.Center), control = Action("Cash", null), description = "Down paid by: Cash", children = listOf(
                        Part(Kind.Text, Style(weight = 1f), text = "Cash"),
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_down),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.SalePhone), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "New sale"),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 0f, 16f, 10f)), children = listOf(
            Part(Kind.Column, Style(gap = 8f), children = listOf(
                Part(Kind.Row, Style(gap = 5f, cross = Align.Center), children = listOf(
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                )),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 700), text = "Step 3 of 3 · Terms"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Row, Style(radius = 20f, background = 0xff0A1A3F, padding = Insets(18f, 14f, 18f, 14f), cross = Align.Center, main = Align.Between), children = listOf(
            Part(Kind.Column, children = listOf(
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "6 monthly installments of"),
                Part(Kind.Text, Style(fontSize = 28f, lineHeight = 41f, ink = 0xffFFFFFF, boldness = 800), text = "Rs 6,000"),
            )),
            Part(Kind.Column, Style(textAlign = Align.End), children = listOf(
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xffB4C1E4, boldness = 700), text = "Total with down"),
                Part(Kind.Text, Style(fontSize = 17f, lineHeight = 25f, ink = 0xff22D3EE, boldness = 800), text = "Rs 46,000"),
            )),
        )),
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Review sale", Route.SaleReview, primary = true)),
            )),
        )),
    ),
)

private fun saleReviewScreen() = Screen(
    Route.SaleReview,
    "Sale · Review and confirm",
    "Review sale",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 2f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Text, Style(fontSize = 17f, lineHeight = 25f, ink = 0xff0A1A3F, boldness = 800), text = "Hamza Sheikh"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Infinix Hot 50 · IMEI 356938035643817 · Main Bazaar"),
            )),
            Part(Kind.Column, Style(gap = 4f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Cash price"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 40,000"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Down payment (cash)"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 10,000"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Financed"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 30,000"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Markup 20% on balance"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 6,000"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Paid in installments"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 36,000"),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 2f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Row, Style(height = 24f, gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 600), text = "1.  10 Jan 2027"),
                    )),
                    Part(Kind.Text, Style(fontSize = 13.5f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 6,000"),
                )),
                Part(Kind.Row, Style(height = 24f, gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 600), text = "2.  10 Feb 2027"),
                    )),
                    Part(Kind.Text, Style(fontSize = 13.5f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 6,000"),
                )),
                Part(Kind.Row, Style(height = 24f, gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 600), text = "3.  10 Mar 2027"),
                    )),
                    Part(Kind.Text, Style(fontSize = 13.5f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 6,000"),
                )),
                Part(Kind.Row, Style(height = 24f, gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 600), text = "4.  10 Apr 2027"),
                    )),
                    Part(Kind.Text, Style(fontSize = 13.5f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 6,000"),
                )),
                Part(Kind.Row, Style(height = 24f, gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 600), text = "5.  10 May 2027"),
                    )),
                    Part(Kind.Text, Style(fontSize = 13.5f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 6,000"),
                )),
                Part(Kind.Row, Style(height = 24f, gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 600), text = "6.  10 Jun 2027"),
                    )),
                    Part(Kind.Text, Style(fontSize = 13.5f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 6,000"),
                )),
            )),
            Part(Kind.Row, Style(minHeight = 52f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Action("Attach documents Agreement, invoice, CNIC (optional)", Route.Documents), children = listOf(
                Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_document),
                )),
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Attach documents"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Agreement, invoice, CNIC (optional)"),
                )),
                Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.SaleTerms), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Review sale"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Confirm and create contract", Route.SaleDone, primary = true)),
            )),
        )),
    ),
)

private fun saleDoneScreen() = Screen(
    Route.SaleDone,
    "Sale created · next step",
    "Sale created",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(24f, 0f, 24f, 0f), cross = Align.Center, main = Align.Center, textAlign = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 72f, height = 72f, radius = 24f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_check),
            )),
            Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Contract created"),
            Part(Kind.Text, Style(maxWidth = 290f, fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Down payment of Rs 10,000 is recorded with receipt 1044. Set up the phone before you hand it over."),
            Part(Kind.Column, Style(gap = 10f, topMargin = 12f, cross = Align.Center), children = listOf(
                Part(Kind.Control, control = Action("Set up this phone now", Route.SetupQr, primary = true)),
                Part(Kind.Control, control = Action("View agreement", Route.Agreement)),
                Part(Kind.Text, Style(minHeight = 44f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("Do it later", Route.Contract), text = "Do it later"),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Main), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Sale created"),
            )),
        )),
    ),
)

private fun setupQrScreen() = Screen(
    Route.SetupQr,
    "Phone setup QR",
    "Set up Infinix Hot 50",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(18f, 18f, 18f, 18f)), children = listOf(
                Part(Kind.Row, Style(main = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 196f, height = 196f), image = R.drawable.setup_sample),
                )),
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 700, textAlign = Align.Center), text = "Works once · valid until 4:35 PM"),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 14f, 14f, 14f)), children = listOf(
                Part(Kind.Row, Style(gap = 10f), children = listOf(
                    Part(Kind.Text, Style(width = 24f, height = 24f, radius = 8f, fontSize = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "1"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff0A1A3F, boldness = 600), text = "Use a new or factory-reset phone and turn it on."),
                    )),
                )),
                Part(Kind.Row, Style(gap = 10f), children = listOf(
                    Part(Kind.Text, Style(width = 24f, height = 24f, radius = 8f, fontSize = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "2"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff0A1A3F, boldness = 600), text = "On the first welcome screen, tap the same spot six times."),
                    )),
                )),
                Part(Kind.Row, Style(gap = 10f), children = listOf(
                    Part(Kind.Text, Style(width = 24f, height = 24f, radius = 8f, fontSize = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "3"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff0A1A3F, boldness = 600), text = "Connect to Wi-Fi, then scan this code."),
                    )),
                )),
                Part(Kind.Row, Style(gap = 10f), children = listOf(
                    Part(Kind.Text, Style(width = 24f, height = 24f, radius = 8f, fontSize = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "4"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff0A1A3F, boldness = 600), text = "Hand over only after setup is confirmed here."),
                    )),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 700), text = "Waiting for the phone…"),
                )),
                Part(Kind.Text, Style(minHeight = 44f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("Show a new code", null), text = "Show a new code"),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.SaleDone), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Set up Infinix Hot 50"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "For Hamza Sheikh"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Check status", Route.SetupDone, primary = true)),
            )),
        )),
    ),
)

private fun setupDoneScreen() = Screen(
    Route.SetupDone,
    "Phone linked",
    "Phone setup",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.detail_shield),
                Part(Kind.Text, text = "Infinix Hot 50 is linked. You can hand it to Hamza."),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Device link"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Linked"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Connection"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Seen recently"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Last seen"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Today, 3:41 PM"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Qist Lock app"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Version 1.0"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Customer app"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Downloading"),
                    )),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.payment_info),
                Part(Kind.Text, text = "The customer app downloads in the background, normally over Wi-Fi. You don't need to wait for it."),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Main), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Phone setup"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Finish", Route.Contract, primary = true)),
            )),
        )),
    ),
)
