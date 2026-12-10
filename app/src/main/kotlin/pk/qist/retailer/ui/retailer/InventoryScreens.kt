package pk.qist.retailer.ui.retailer

import pk.qist.retailer.R

internal val inventoryScreens = listOf(
    inventoryScreen(),
    phoneScreen(),
    phoneAddScreen(),
    scanImeiScreen(),
    transferPhoneScreen(),
    deletePhoneScreen(),
)

private fun inventoryScreen() = Screen(
    Route.Inventory,
    "Phones · inventory",
    "Phones",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Search stock", "", "IMEI, brand or model")),
            Part(Kind.Row, Style(gap = 7f, cross = Align.Center), children = listOf(
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, border = 0xff0A1A3F, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("In stock", null), pick = 0, options = Choices(listOf("In stock", "Sold", "Released", "Returned"), 0, listOf(null, null, null, null)), text = "In stock"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Sold", null), pick = 1, options = Choices(listOf("In stock", "Sold", "Released", "Returned"), 0, listOf(null, null, null, null)), text = "Sold"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Released", null), pick = 2, options = Choices(listOf("In stock", "Sold", "Released", "Returned"), 0, listOf(null, null, null, null)), text = "Released"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Returned", null), pick = 3, options = Choices(listOf("In stock", "Sold", "Released", "Returned"), 0, listOf(null, null, null, null)), text = "Returned"),
            )),
            Part(Kind.Row, Style(gap = 8f), children = listOf(
                Part(Kind.Column, Style(radius = 16f, weight = 1f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                    Part(Kind.Text, Style(fontSize = 12f, lineHeight = 17f, ink = 0xff47557A, boldness = 700), text = "In stock"),
                    Part(Kind.Text, Style(fontSize = 17f, lineHeight = 25f, ink = 0xff0A1A3F, boldness = 800), text = "23"),
                )),
                Part(Kind.Column, Style(radius = 16f, weight = 1f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                    Part(Kind.Text, Style(fontSize = 12f, lineHeight = 17f, ink = 0xff47557A, boldness = 700), text = "Sold"),
                    Part(Kind.Text, Style(fontSize = 17f, lineHeight = 25f, ink = 0xff0A1A3F, boldness = 800), text = "104"),
                )),
                Part(Kind.Column, Style(radius = 16f, weight = 1f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                    Part(Kind.Text, Style(fontSize = 12f, lineHeight = 17f, ink = 0xff47557A, boldness = 700), text = "PTA pending"),
                    Part(Kind.Text, Style(fontSize = 17f, lineHeight = 25f, ink = 0xff734900, boldness = 800), text = "2"),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Infinix Hot 50 · 128 GB", "…643817 · Main Bazaar · PTA", Route.Phone), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.phone_outline),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Infinix Hot 50 · 128 GB"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "…643817 · Main Bazaar"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_check),
                            Part(Kind.Text, text = "PTA"),
                        )),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Galaxy A06 · 64 GB", "…643825 · Main Bazaar · PTA", Route.Phone), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.phone_outline),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Galaxy A06 · 64 GB"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "…643825 · Main Bazaar"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_check),
                            Part(Kind.Text, text = "PTA"),
                        )),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Tecno Spark 30 · 256 GB", "…643833 · Satyana Road · PTA", Route.Phone), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.phone_outline),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Tecno Spark 30 · 256 GB"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "…643833 · Satyana Road"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_check),
                            Part(Kind.Text, text = "PTA"),
                        )),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Redmi 14C · 128 GB", "…643841 · Satyana Road · Not approved", Route.Phone), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.phone_outline),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Redmi 14C · 128 GB"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "…643841 · Satyana Road"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Not approved"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("itel A70 · 128 GB", "…643858 · Main Bazaar · PTA", Route.Phone), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.phone_outline),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "itel A70 · 128 GB"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "…643858 · Main Bazaar"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_check),
                            Part(Kind.Text, text = "PTA"),
                        )),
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
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Phones"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xff0A1A3F, ink = 0xff22D3EE, border = 0xff0A1A3F, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Add phone", Route.PhoneAdd), description = "Add phone", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retailer_add),
            )),
        )),
    ),
)

private fun phoneScreen() = Screen(
    Route.Phone,
    "Phone detail",
    "Infinix Hot 50",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(width = 56f, height = 56f, radius = 18f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.phone_outline),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 20f, lineHeight = 29f, ink = 0xff0A1A3F, boldness = 800), text = "Infinix Hot 50"),
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "128 GB · Black"),
                    )),
                )),
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "In stock"),
                    Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_check),
                        Part(Kind.Text, text = "PTA approved"),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "IMEI 1"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "356938035643817"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "IMEI 2"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "356938035643866"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Branch"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Main Bazaar"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Added"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "2 Dec by Usman"),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 2f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Cost price"),
                        )),
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 33,500"),
                    )),
                )),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff566285, boldness = 500), text = "Only the owner sees cost prices."),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 52f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Action("Move to another branch", Route.TransferPhone), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_transfer),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Move to another branch"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 52f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Action("Delete from stock Only phones never sold", Route.DeletePhone), children = listOf(
                    Part(Kind.Row, Style(width = 38f, height = 38f, radius = 12f, background = 0xffFFEADF, ink = 0xff9C3607, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_delete),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Delete from stock"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Only phones never sold"),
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
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Inventory), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Infinix Hot 50"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Edit phone", Route.PhoneAdd), description = "Edit phone", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_edit),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Sell on installments", Route.SaleCustomer, primary = true)),
            )),
        )),
    ),
)

private fun phoneAddScreen() = Screen(
    Route.PhoneAdd,
    "Add phone",
    "Add phone",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Action("Scan IMEI from the box", Route.ScanImei)),
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Column, Style(gap = 6f, weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 13f, ink = 0xff47557A, boldness = 700), text = "Brand"),
                    Part(Kind.Row, Style(height = 50f, gap = 10f, radius = 14f, fontSize = 15f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 600, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(14f, 0f, 14f, 0f), cross = Align.Center), control = Action("Infinix", null), description = "Brand: Infinix", children = listOf(
                        Part(Kind.Text, Style(weight = 1f), text = "Infinix"),
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_down),
                    )),
                )),
                Part(Kind.Control, Style(weight = 1f), control = Field("Model", "Hot 50", "")),
            )),
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Field("Storage", "128 GB", "")),
                Part(Kind.Control, Style(weight = 1f), control = Field("Colour", "Black", "")),
            )),
            Part(Kind.Column, Style(gap = 6f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, ink = 0xff47557A, boldness = 700), text = "IMEI 1"),
                Part(Kind.Control, control = Field("IMEI 1", "356938035643817", "")),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff566285, boldness = 500), text = "Dial *#06# on the phone"),
            )),
            Part(Kind.Control, control = Field("IMEI 2 (dual SIM)", "", "Optional")),
            Part(Kind.Control, control = Field("Cost price in Rs (owner only)", "33,500", "")),
            Part(Kind.Row, Style(minHeight = 44f, gap = 12f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "PTA approved"),
                )),
                Part(Kind.Control, control = Toggle("PTA approved", true)),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Inventory), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Add phone"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Add to stock", Route.Phone, primary = true)),
            )),
        )),
    ),
)

private fun scanImeiScreen() = Screen(
    Route.ScanImei,
    "Scan IMEI · mobile addition",
    "Scan IMEI",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 18f, radius = 24f, weight = 1f, background = 0xff10182E, cross = Align.Center, main = Align.Center), children = listOf(
                Part(Kind.Row, Style(width = 290f, height = 120f, radius = 18f, border = 0xff22D3EE, stroke = 3f, cross = Align.Center, main = Align.Center), children = listOf(
                    Part(Kind.Space, Style(width = 250f, height = 2f, background = 0xff22D3EE)),
                )),
                Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xffFFFFFF, boldness = 700), text = "Point at the barcode on the phone box"),
            )),
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.payment_info),
                Part(Kind.Text, text = "IMEI is checked for typing mistakes and duplicates before saving."),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.PhoneAdd), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Scan IMEI"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Type it instead", Route.PhoneAdd)),
            )),
        )),
    ),
)

private fun transferPhoneScreen() = Screen(
    Route.TransferPhone,
    "Transfer phone",
    "Move to another branch",
    listOf(
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Move to another branch"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Phone), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
        )),
        Part(Kind.Column, Style(gap = 2f), children = listOf(
            Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Phone"),
                )),
                Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Infinix Hot 50 · …643817"),
            )),
            Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "From"),
                )),
                Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Main Bazaar"),
            )),
        )),
        Part(Kind.Row, Style(gap = 12f, radius = 16f, background = 0xffF4F5FF, border = 0xff2F3FE0, stroke = 2f, padding = Insets(14f, 12f, 14f, 12f), cross = Align.Center, fill = true), control = Entry("Satyana Road", "Faisalabad", null), children = listOf(
            Part(Kind.Space, Style(width = 20f, height = 20f, radius = 10f, background = 0xffFFFFFF, border = 0xff2F3FE0, stroke = 6f)),
            Part(Kind.Icon, Style(width = 20f, height = 20f, ink = 0xff47557A), image = R.drawable.retail_location),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Satyana Road"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Faisalabad"),
            )),
        )),
        Part(Kind.Control, control = Action("Transfer phone", Route.Inventory, primary = true)),
    ),
    presentation = Presentation.Sheet,
)

private fun deletePhoneScreen() = Screen(
    Route.DeletePhone,
    "Delete phone · owner",
    "Delete this phone?",
    listOf(
        Copy("Infinix Hot 50, IMEI …643817, is removed from stock. This cannot be undone."),
        ActionStrip(
            Action("Keep", Route.Phone),
            Action("Delete", Route.Inventory, primary = true),
        ),
    ),
    presentation = Presentation.Alert,
)
