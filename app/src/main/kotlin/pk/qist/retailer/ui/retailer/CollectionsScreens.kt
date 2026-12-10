package pk.qist.retailer.ui.retailer

import pk.qist.retailer.R

internal val collectionsScreens = listOf(
    collectAmountScreen(),
    collectWalletScreen(),
    receiptScreen(),
    voidPaymentScreen(),
)

private fun collectAmountScreen() = Screen(
    Route.CollectAmount,
    "Collect · amount",
    "Ahmed Raza",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 4f, padding = Insets(0f, 4f, 0f, 4f), cross = Align.Center), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 700), text = "Amount received"),
                Part(Kind.Text, Style(fontSize = 44f, lineHeight = 64f, ink = 0xff0A1A3F, boldness = 800), text = "Rs 8,750"),
                Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                    Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_check),
                    Part(Kind.Text, text = "Clears installment 3"),
                )),
            )),
            Part(Kind.Row, Style(gap = 7f, cross = Align.Center), children = listOf(
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, border = 0xff0A1A3F, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Late 8,750", null), pick = 0, options = Choices(listOf("Late 8,750", "2 months", "All 35,000"), 0, listOf(null, null, null)), text = "Late 8,750"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("2 months", null), pick = 1, options = Choices(listOf("Late 8,750", "2 months", "All 35,000"), 0, listOf(null, null, null)), text = "2 months"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("All 35,000", null), pick = 2, options = Choices(listOf("Late 8,750", "2 months", "All 35,000"), 0, listOf(null, null, null)), text = "All 35,000"),
            )),
            Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Cash", null), pick = 0, options = Choices(listOf("Cash", "JazzCash", "Easypaisa", "Bank"), 0, listOf(null, Route.CollectWallet, null, null)), text = "Cash"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("JazzCash", Route.CollectWallet), pick = 1, options = Choices(listOf("Cash", "JazzCash", "Easypaisa", "Bank"), 0, listOf(null, Route.CollectWallet, null, null)), text = "JazzCash"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Easypaisa", null), pick = 2, options = Choices(listOf("Cash", "JazzCash", "Easypaisa", "Bank"), 0, listOf(null, Route.CollectWallet, null, null)), text = "Easypaisa"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Bank", null), pick = 3, options = Choices(listOf("Cash", "JazzCash", "Easypaisa", "Bank"), 0, listOf(null, Route.CollectWallet, null, null)), text = "Bank"),
            )),
            Part(Kind.Control, control = Illustration.Keypad),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.CollectFind), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Ahmed Raza"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Galaxy A15 · owes Rs 35,000 in total"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 600, textAlign = Align.Center), text = "Received at Main Bazaar"),
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Record Rs 8,750", Route.Receipt, primary = true)),
            )),
        )),
    ),
)

private fun collectWalletScreen() = Screen(
    Route.CollectWallet,
    "Collect · wallet or bank",
    "Ahmed Raza",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Amount received (Rs)", "8,750", "")),
            Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Cash", Route.CollectAmount), pick = 0, options = Choices(listOf("Cash", "JazzCash", "Easypaisa", "Bank"), 1, listOf(Route.CollectAmount, null, null, null)), text = "Cash"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("JazzCash", null), pick = 1, options = Choices(listOf("Cash", "JazzCash", "Easypaisa", "Bank"), 1, listOf(Route.CollectAmount, null, null, null)), text = "JazzCash"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Easypaisa", null), pick = 2, options = Choices(listOf("Cash", "JazzCash", "Easypaisa", "Bank"), 1, listOf(Route.CollectAmount, null, null, null)), text = "Easypaisa"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Bank", null), pick = 3, options = Choices(listOf("Cash", "JazzCash", "Easypaisa", "Bank"), 1, listOf(Route.CollectAmount, null, null, null)), text = "Bank"),
            )),
            Part(Kind.Control, control = Field("Transaction ID (optional)", "", "From the JazzCash message")),
            Part(Kind.Column, Style(gap = 6f), children = listOf(
                Part(Kind.Text, Style(fontSize = 13f, ink = 0xff47557A, boldness = 700), text = "Received at"),
                Part(Kind.Row, Style(height = 50f, gap = 10f, radius = 14f, fontSize = 15f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 600, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(14f, 0f, 14f, 0f), cross = Align.Center), control = Action("Main Bazaar", null), description = "Received at: Main Bazaar", children = listOf(
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.retail_location),
                    Part(Kind.Text, Style(weight = 1f), text = "Main Bazaar"),
                    Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_down),
                )),
            )),
            Part(Kind.Column, Style(gap = 8f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 800), text = "How it will be applied"),
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Installment 3 · due 4 Dec"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 8,750"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Balance after payment"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 26,250"),
                    )),
                )),
                Part(Kind.Row, Style(gap = 3f), children = listOf(
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                )),
            )),
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.payment_info),
                Part(Kind.Text, text = "Money goes to the oldest unpaid installment first. Qist only records it; the customer pays you directly."),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.CollectFind), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Ahmed Raza"),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Galaxy A15 · owes Rs 35,000 in total"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Record Rs 8,750", Route.Receipt, primary = true)),
            )),
        )),
    ),
)

private fun receiptScreen() = Screen(
    Route.Receipt,
    "Receipt · after payment",
    "Receipt 1043",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.detail_check),
                Part(Kind.Text, text = "Payment recorded. No lock is needed now, so the request was withdrawn."),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(18f, 18f, 18f, 18f)), children = listOf(
                Part(Kind.Column, Style(gap = 2f, cross = Align.Center), children = listOf(
                    Part(Kind.Text, Style(fontSize = 17f, lineHeight = 25f, ink = 0xff0A1A3F, boldness = 800), text = "Al-Noor Mobiles"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Main Bazaar · Receipt 1043"),
                    Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "10 Dec 2026, 3:20 PM"),
                )),
                Part(Kind.Space),
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Customer"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Ahmed Raza"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Phone"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Galaxy A15"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Paid by"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Cash"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Installment 3"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13.5f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 8,750"),
                    )),
                )),
                Part(Kind.Space),
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700), text = "Amount received"),
                    )),
                    Part(Kind.Text, Style(fontSize = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                )),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500, textAlign = Align.Center), text = "Received by Usman Khalid. Keep this receipt."),
            )),
            Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("WhatsApp", null)),
                Part(Kind.Control, Style(weight = 1f), control = Action("Print", null)),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.Main), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Receipt 1043"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("More receipt actions", Route.VoidPayment), description = "More receipt actions", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_ellipsis),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Done", Route.Main, primary = true)),
            )),
        )),
    ),
)

private fun voidPaymentScreen() = Screen(
    Route.VoidPayment,
    "Void payment · owner or manager",
    "Void receipt 1043?",
    listOf(
        Copy("Rs 8,750 goes back to Ahmed's balance. The receipt stays on record, marked void."),
        Field("Reason", "", "e.g. Entered the wrong amount"),
        ActionStrip(
            Action("Keep it", Route.Receipt),
            Action("Void receipt", Route.Payments, primary = true),
        ),
    ),
    presentation = Presentation.Alert,
)
