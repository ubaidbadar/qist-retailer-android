package pk.qist.retailer.ui.retailer

import pk.qist.retailer.R

internal val lockCenterScreens = listOf(
    locksOverdueScreen(),
    locksStaffScreen(),
    locksApproveScreen(),
    locksWaitingScreen(),
    locksHistoryScreen(),
    lockConfirmScreen(),
    rejectLockScreen(),
    unlockConfirmScreen(),
    pauseLockScreen(),
)

private fun locksOverdueScreen() = Screen(
    Route.LocksOverdue,
    "Locks · Overdue",
    "Lock Center",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 8f, radius = 20f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Imran Ali", "Tecno Spark 20 · 12 days late · Rs 9,000 · Locked", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 800, cross = Align.Center, main = Align.Center), text = "IA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Imran Ali"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Tecno Spark 20 · 12 days late"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 16f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 9,000"),
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_lock),
                            Part(Kind.Text, text = "Locked"),
                        )),
                    )),
                )),
                Part(Kind.Row, Style(gap = 8f, cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Call", null), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.payment_call),
                        Part(Kind.Text, text = "Call"),
                    )),
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Unlock", Route.UnlockConfirm), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.notice_unlock),
                        Part(Kind.Text, text = "Unlock"),
                    )),
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xff2F3FE0, ink = 0xffFFFFFF, boldness = 700, border = 0xff2F3FE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Collect", Route.CollectAmount, primary = true), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.retail_cash),
                        Part(Kind.Text, text = "Collect"),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 8f, radius = 20f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Ahmed Raza", "Galaxy A15 · 6 days late · Rs 8,750 · To approve", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "AR"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Ahmed Raza"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Galaxy A15 · 6 days late"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 16f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "To approve"),
                    )),
                )),
                Part(Kind.Row, Style(gap = 8f, cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Call", null), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.payment_call),
                        Part(Kind.Text, text = "Call"),
                    )),
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xffB23B0B, ink = 0xffFFFFFF, boldness = 700, border = 0xffB23B0B, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Lock", Route.LockConfirm, primary = true), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.detail_lock),
                        Part(Kind.Text, text = "Lock"),
                    )),
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xff2F3FE0, ink = 0xffFFFFFF, boldness = 700, border = 0xff2F3FE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Collect", Route.CollectAmount, primary = true), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.retail_cash),
                        Part(Kind.Text, text = "Collect"),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 8f, radius = 20f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Rabia Noor", "Redmi 13C · 5 days late · Rs 6,000 · Paused to 13 Dec", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "RN"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Rabia Noor"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Redmi 13C · 5 days late"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 16f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 6,000"),
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.retail_pause),
                            Part(Kind.Text, text = "Paused to 13 Dec"),
                        )),
                    )),
                )),
                Part(Kind.Row, Style(gap = 8f, cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Call", null), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.payment_call),
                        Part(Kind.Text, text = "Call"),
                    )),
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Lock", Route.LockConfirm), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.detail_lock),
                        Part(Kind.Text, text = "Lock"),
                    )),
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xff2F3FE0, ink = 0xffFFFFFF, boldness = 700, border = 0xff2F3FE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Collect", Route.CollectAmount, primary = true), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.retail_cash),
                        Part(Kind.Text, text = "Collect"),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 8f, radius = 20f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Kashif Mehmood", "Infinix Smart 8 · 2 days late · Rs 4,200 · In grace days", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "KM"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Kashif Mehmood"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Infinix Smart 8 · 2 days late"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 16f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 4,200"),
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_clock),
                            Part(Kind.Text, text = "In grace days"),
                        )),
                    )),
                )),
                Part(Kind.Row, Style(gap = 8f, cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Call", null), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.payment_call),
                        Part(Kind.Text, text = "Call"),
                    )),
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Pause", Route.PauseLock), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.retail_pause),
                        Part(Kind.Text, text = "Pause"),
                    )),
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xff2F3FE0, ink = 0xffFFFFFF, boldness = 700, border = 0xff2F3FE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Collect", Route.CollectAmount, primary = true), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.retail_cash),
                        Part(Kind.Text, text = "Collect"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 8f, padding = Insets(16f, 22f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 26f, lineHeight = 34f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Lock Center"),
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "All branches"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Lock rules", Route.LockRules), description = "Lock rules", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_rules),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 0f, 16f, 10f)), children = listOf(
            Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Overdue 4", Route.LocksOverdue), text = "Overdue 4"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Approve 1", Route.LocksApprove), text = "Approve 1"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Waiting 1", Route.LocksWaiting), text = "Waiting 1"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("History", Route.LocksHistory), text = "History"),
            )),
        )),
    ),
    tabs = true,
)

private fun locksStaffScreen() = Screen(
    Route.LocksStaff,
    "Locks · Staff (view only)",
    "Lock Center",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.detail_lock),
                Part(Kind.Text, text = "Locking, unlocking and pausing need a manager or the owner."),
            )),
            Part(Kind.Column, Style(gap = 8f, radius = 20f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Imran Ali", "Tecno Spark 20 · 12 days late · Rs 9,000 · Locked", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "IA"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Imran Ali"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Tecno Spark 20 · 12 days late"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 16f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 9,000"),
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.detail_lock),
                            Part(Kind.Text, text = "Locked"),
                        )),
                    )),
                )),
                Part(Kind.Row, Style(gap = 8f, cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Call", null), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.payment_call),
                        Part(Kind.Text, text = "Call"),
                    )),
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xff2F3FE0, ink = 0xffFFFFFF, boldness = 700, border = 0xff2F3FE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Collect", Route.CollectAmount, primary = true), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.retail_cash),
                        Part(Kind.Text, text = "Collect"),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 8f, radius = 20f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Ahmed Raza", "Galaxy A15 · 6 days late · Rs 8,750 · To approve", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "AR"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Ahmed Raza"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Galaxy A15 · 6 days late"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 16f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "To approve"),
                    )),
                )),
                Part(Kind.Row, Style(gap = 8f, cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Call", null), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.payment_call),
                        Part(Kind.Text, text = "Call"),
                    )),
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xff2F3FE0, ink = 0xffFFFFFF, boldness = 700, border = 0xff2F3FE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Collect", Route.CollectAmount, primary = true), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.retail_cash),
                        Part(Kind.Text, text = "Collect"),
                    )),
                )),
            )),
            Part(Kind.Column, Style(gap = 8f, radius = 20f, background = 0xffFFFFFF, padding = Insets(12f, 12f, 12f, 12f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Rabia Noor", "Redmi 13C · 5 days late · Rs 6,000 · Paused to 13 Dec", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "RN"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Rabia Noor"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Redmi 13C · 5 days late"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 16f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 6,000"),
                        Part(Kind.Row, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), children = listOf(
                            Part(Kind.Icon, Style(width = 13f, height = 13f), image = R.drawable.retail_pause),
                            Part(Kind.Text, text = "Paused to 13 Dec"),
                        )),
                    )),
                )),
                Part(Kind.Row, Style(gap = 8f, cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Call", null), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.payment_call),
                        Part(Kind.Text, text = "Call"),
                    )),
                    Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 13.5f, weight = 1f, background = 0xff2F3FE0, ink = 0xffFFFFFF, boldness = 700, border = 0xff2F3FE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Collect", Route.CollectAmount, primary = true), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.retail_cash),
                        Part(Kind.Text, text = "Collect"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 8f, padding = Insets(16f, 22f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 26f, lineHeight = 34f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Lock Center"),
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "Main Bazaar"),
            )),
        )),
    ),
    tabs = true,
)

private fun locksApproveScreen() = Screen(
    Route.LocksApprove,
    "Locks · To approve",
    "Lock Center",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.payment_info),
                Part(Kind.Text, text = "Qist proposes locks at 10:00 AM. Nothing locks until you approve."),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Ahmed Raza", "Galaxy A15 · since 10 AM · Rs 8,750 · 6 days late", Route.Contract), children = listOf(
                    Part(Kind.Text, Style(width = 42f, height = 42f, radius = 14f, fontSize = 14f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 800, cross = Align.Center, main = Align.Center), text = "AR"),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Ahmed Raza"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Galaxy A15 · since 10 AM"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(fontSize = 16f, ink = 0xff0A1A3F, boldness = 700), text = "Rs 8,750"),
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "6 days late"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Column, Style(gap = 2f), children = listOf(
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "Past grace days (3)"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Yes"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "Above minimum Rs 500"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Yes"),
                    )),
                    Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                        Part(Kind.Column, Style(weight = 1f), children = listOf(
                            Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "Phone last seen"),
                        )),
                        Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "8 min ago"),
                    )),
                )),
                Part(Kind.Row, Style(gap = 3f), children = listOf(
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xffD4500F)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                )),
                Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
                    Part(Kind.Row, Style(height = 48f, gap = 8f, radius = 16f, fontSize = 15f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Reject", Route.RejectLock), children = listOf(
                        Part(Kind.Text, text = "Reject"),
                    )),
                    Part(Kind.Row, Style(height = 48f, gap = 8f, radius = 16f, fontSize = 15f, weight = 1f, background = 0xffB23B0B, ink = 0xffFFFFFF, boldness = 700, border = 0xffB23B0B, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Approve", Route.LockConfirm, primary = true), children = listOf(
                        Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.detail_lock),
                        Part(Kind.Text, text = "Approve"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 8f, padding = Insets(16f, 22f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 26f, lineHeight = 34f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Lock Center"),
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "All branches"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Lock rules", Route.LockRules), description = "Lock rules", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_rules),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 0f, 16f, 10f)), children = listOf(
            Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Overdue 4", Route.LocksOverdue), text = "Overdue 4"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Approve 1", Route.LocksApprove), text = "Approve 1"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Waiting 1", Route.LocksWaiting), text = "Waiting 1"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("History", Route.LocksHistory), text = "History"),
            )),
        )),
    ),
    tabs = true,
)

private fun locksWaitingScreen() = Screen(
    Route.LocksWaiting,
    "Locks · Waiting for phone",
    "Lock Center",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.detail_clock),
                Part(Kind.Text, text = "A command waits here until the phone comes online and confirms it."),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 44f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Unlock · Zain Abbas", "Realme C53 · after payment · Delivered", Route.ContractLocked), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_unlock),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Unlock · Zain Abbas"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Realme C53 · after payment"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Delivered"),
                    )),
                )),
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "Delivered 12:41 PM. Waiting for the phone to confirm."),
                Part(Kind.Row, Style(height = 44f, gap = 8f, radius = 16f, fontSize = 15f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(18f, 0f, 18f, 0f), cross = Align.Center, main = Align.Center), control = Action("Call customer", null), children = listOf(
                    Part(Kind.Icon, Style(width = 19f, height = 19f), image = R.drawable.payment_call),
                    Part(Kind.Text, text = "Call customer"),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 8f, padding = Insets(16f, 22f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 26f, lineHeight = 34f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Lock Center"),
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "All branches"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Lock rules", Route.LockRules), description = "Lock rules", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_rules),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 0f, 16f, 10f)), children = listOf(
            Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Overdue 4", Route.LocksOverdue), text = "Overdue 4"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Approve 1", Route.LocksApprove), text = "Approve 1"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Waiting 1", Route.LocksWaiting), text = "Waiting 1"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("History", Route.LocksHistory), text = "History"),
            )),
        )),
    ),
    tabs = true,
)

private fun locksHistoryScreen() = Screen(
    Route.LocksHistory,
    "Locks · History",
    "Lock Center",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 7f, cross = Align.Center), children = listOf(
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, border = 0xff0A1A3F, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("All", null), pick = 0, options = Choices(listOf("All", "Lock", "Unlock", "Release"), 0, listOf(null, null, null, null)), text = "All"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Lock", null), pick = 1, options = Choices(listOf("All", "Lock", "Unlock", "Release"), 0, listOf(null, null, null, null)), text = "Lock"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Unlock", null), pick = 2, options = Choices(listOf("All", "Lock", "Unlock", "Release"), 0, listOf(null, null, null, null)), text = "Unlock"),
                Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Release", null), pick = 3, options = Choices(listOf("All", "Lock", "Unlock", "Release"), 0, listOf(null, null, null, null)), text = "Release"),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Zain Abbas", "Unlock · payment · 12:41 PM · Delivered", Route.Contract), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_unlock),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Zain Abbas"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Unlock · payment · 12:41 PM"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Delivered"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Imran Ali", "Lock · Bilal Ahmed · 2 Dec · Confirmed", Route.ContractLocked), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xff0A1A3F, ink = 0xffFFFFFF, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_lock),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Imran Ali"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Lock · Bilal Ahmed · 2 Dec"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Confirmed"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Sana Tariq", "Lock · withdrawn, paid first · Cancelled", Route.Contract), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Sana Tariq"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Lock · withdrawn, paid first"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Cancelled"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Nadia Hussain", "Release · fully paid · 28 Nov · Confirmed", Route.ContractPaid), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_shield),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Nadia Hussain"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Release · fully paid · 28 Nov"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Confirmed"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Hina Asif", "Lock · phone unreachable · 20 Nov · Failed", Route.Contract), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffFFEADF, ink = 0xff9C3607, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_lock),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Hina Asif"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Lock · phone unreachable · 20 Nov"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Failed"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 64f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Kashif Mehmood", "Lock · rejected by Bilal · 9 Nov · Cancelled", Route.Contract), children = listOf(
                    Part(Kind.Row, Style(width = 42f, height = 42f, radius = 14f, background = 0xffE8ECF5, ink = 0xff33415F, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Kashif Mehmood"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Lock · rejected by Bilal · 9 Nov"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffE8ECF5, ink = 0xff33415F, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Cancelled"),
                    )),
                )),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 8f, padding = Insets(16f, 22f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 26f, lineHeight = 34f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Lock Center"),
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "All branches"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Lock rules", Route.LockRules), description = "Lock rules", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_rules),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 0f, 16f, 10f)), children = listOf(
            Part(Kind.Row, Style(gap = 4f, radius = 14f, background = 0xffE4E8F3, padding = Insets(4f, 4f, 4f, 4f)), children = listOf(
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Overdue 4", Route.LocksOverdue), text = "Overdue 4"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Approve 1", Route.LocksApprove), text = "Approve 1"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, ink = 0xff47557A, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("Waiting 1", Route.LocksWaiting), text = "Waiting 1"),
                Part(Kind.Text, Style(height = 40f, radius = 11f, fontSize = 13f, weight = 1f, background = 0xffFFFFFF, ink = 0xff0A1A3F, boldness = 700, padding = Insets(4f, 0f, 4f, 0f), cross = Align.Center, main = Align.Center), control = Action("History", Route.LocksHistory), text = "History"),
            )),
        )),
    ),
    tabs = true,
)

private fun lockConfirmScreen() = Screen(
    Route.LockConfirm,
    "Lock phone · confirm",
    "Lock Ahmed's phone?",
    listOf(
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Lock Ahmed's phone?"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.LocksOverdue), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
        )),
        Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffFFEADF, ink = 0xff9C3607, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
            Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.detail_lock),
            Part(Kind.Text, text = "The Galaxy A15 locks as soon as it is reachable. It unlocks when the overdue amount is paid. Emergency calls keep working."),
        )),
        Part(Kind.Column, Style(gap = 2f), children = listOf(
            Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Overdue"),
                )),
                Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Rs 8,750 · 6 days"),
            )),
            Part(Kind.Row, Style(minHeight = 30f, gap = 10f, cross = Align.Center), children = listOf(
                Part(Kind.Column, Style(weight = 1f), children = listOf(
                    Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Lock screen shows"),
                )),
                Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff0A1A3F, boldness = 700, textAlign = Align.End), text = "Main Bazaar number"),
            )),
        )),
        Part(Kind.Control, control = Field("Reason", "No payment and no answer on calls", "")),
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Control, Style(weight = 1f), control = Action("Back", Route.LocksOverdue)),
            Part(Kind.Control, Style(weight = 1f), control = Action("Lock phone", Route.LocksWaiting, primary = true)),
        )),
    ),
    presentation = Presentation.Sheet,
)

private fun rejectLockScreen() = Screen(
    Route.RejectLock,
    "Reject proposed lock",
    "Don't lock this phone?",
    listOf(
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Don't lock this phone?"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.LocksApprove), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
        )),
        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "The proposed lock for Ahmed Raza is cancelled and the reason is saved in history."),
        Part(Kind.Control, control = Field("Reason", "", "e.g. Customer is on the way to pay")),
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Control, Style(weight = 1f), control = Action("Back", Route.LocksApprove)),
            Part(Kind.Control, Style(weight = 1f), control = Action("Reject lock", Route.LocksApprove, primary = true)),
        )),
    ),
    presentation = Presentation.Sheet,
)

private fun unlockConfirmScreen() = Screen(
    Route.UnlockConfirm,
    "Unlock phone · confirm",
    "Unlock Imran's phone?",
    listOf(
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Unlock Imran's phone?"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.LocksOverdue), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
        )),
        Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
            Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.notice_unlock),
            Part(Kind.Text, text = "The Tecno Spark 20 unlocks when it next receives the command. Rs 9,000 is still overdue."),
        )),
        Part(Kind.Control, control = Field("Reason", "", "e.g. Paid half, rest on Monday")),
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Control, Style(weight = 1f), control = Action("Back", Route.LocksOverdue)),
            Part(Kind.Control, Style(weight = 1f), control = Action("Unlock phone", Route.LocksWaiting, primary = true)),
        )),
    ),
    presentation = Presentation.Sheet,
)

private fun pauseLockScreen() = Screen(
    Route.PauseLock,
    "Promise to pay · pause lock",
    "Promise to pay",
    listOf(
        Part(Kind.Row, Style(gap = 10f, cross = Align.Center), children = listOf(
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Promise to pay"),
            )),
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Close", Route.LocksOverdue), description = "Close", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_close),
            )),
        )),
        Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Kashif's phone will not be locked automatically until this date. A lock waiting to go out is withdrawn."),
        Part(Kind.Row, Style(gap = 7f, cross = Align.Center), children = listOf(
            Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xff0A1A3F, ink = 0xffFFFFFF, boldness = 700, border = 0xff0A1A3F, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("3 days", null), pick = 0, options = Choices(listOf("3 days", "7 days", "Pick date"), 0, listOf(null, null, null)), text = "3 days"),
            Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("7 days", null), pick = 1, options = Choices(listOf("3 days", "7 days", "Pick date"), 0, listOf(null, null, null)), text = "7 days"),
            Part(Kind.Text, Style(height = 36f, radius = 12f, fontSize = 13f, background = 0xffFFFFFF, ink = 0xff47557A, boldness = 700, border = 0xffC3CCE0, stroke = 1.5f, padding = Insets(11f, 0f, 11f, 0f)), control = Action("Pick date", null), pick = 2, options = Choices(listOf("3 days", "7 days", "Pick date"), 0, listOf(null, null, null)), text = "Pick date"),
        )),
        Part(Kind.Control, control = Field("No automatic lock until", "13 Dec 2026", "")),
        Part(Kind.Control, control = Field("What did they promise?", "Will pay Rs 4,200 on salary day", "")),
        Part(Kind.Control, control = Action("Pause automatic lock", Route.LocksOverdue, primary = true)),
    ),
    presentation = Presentation.Sheet,
)
