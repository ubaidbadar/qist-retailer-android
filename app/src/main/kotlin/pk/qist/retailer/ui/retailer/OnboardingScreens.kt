package pk.qist.retailer.ui.retailer

import pk.qist.retailer.R

internal val onboardingScreens = listOf(
    splashScreen(),
    signInScreen(),
    forgotPasswordScreen(),
    checkEmailScreen(),
    setupShopScreen(),
    setupContactScreen(),
    setupPasswordScreen(),
    firstPasswordScreen(),
    changePasswordScreen(),
    homeNewScreen(),
)

private fun splashScreen() = Screen(
    Route.Splash,
    "Splash",
    "Splash",
    listOf(
        Part(Kind.Column, Style(background = 0xff0A1A3F, main = Align.Center), children = listOf(
            Part(Kind.Column, Style(gap = 16f, weight = 1f, cross = Align.Center, main = Align.Center), children = listOf(
                Part(Kind.Icon, Style(width = 108f, height = 108f), image = R.drawable.ic_launcher_foreground, brand = true),
                Part(Kind.Text, Style(fontSize = 36f, lineHeight = 52f, ink = 0xffFFFFFF, boldness = 800), text = "Qist"),
                Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xffB4C1E4, boldness = 600), text = "For retailers"),
            )),
        )),
    ),
    footer = listOf(
        Action("Continue", Route.SignIn, primary = true),
    ),
)

private fun signInScreen() = Screen(
    Route.SignIn,
    "Sign in",
    "Sell on installments. Stay in control.",
    listOf(
        Part(Kind.Column, Style(background = 0xff0A1A3F), children = listOf(
            Part(Kind.Column, Style(gap = 12f, padding = Insets(24f, 56f, 24f, 28f)), children = listOf(
                Part(Kind.Icon, Style(width = 52f, height = 52f), image = R.drawable.ic_launcher_foreground, brand = true),
                Part(Kind.Text, Style(fontSize = 30f, lineHeight = 38f, ink = 0xffFFFFFF, boldness = 800), heading = true, text = "Sell on installments. Stay in control."),
            )),
        )),
        Part(Kind.Column, Style(gap = 12f, radius = 28f, background = 0xffFFFFFF, padding = Insets(20f, 22f, 20f, 22f)), children = listOf(
            Part(Kind.Control, control = Action("Continue with Google", Route.SetupShop)),
            Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff566285, boldness = 700, textAlign = Align.Center), text = "or sign in with email"),
            Part(Kind.Control, control = Field("Email address", "owner@example.com", "")),
            Part(Kind.Control, control = Field("Password", "", "", password = true)),
            Part(Kind.Row, Style(main = Align.End), children = listOf(
                Part(Kind.Text, Style(minHeight = 44f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("Forgot password?", Route.ForgotPassword), text = "Forgot password?"),
            )),
            Part(Kind.Control, control = Action("Sign in", Route.Main, primary = true)),
            Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 600, textAlign = Align.Center), text = "New to Qist? Use Google above to set up your shop."),
        )),
    ),
)

private fun forgotPasswordScreen() = Screen(
    Route.ForgotPassword,
    "Forgot password",
    "Forgot password",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Enter your email and we will send a link to set a new password."),
            Part(Kind.Control, control = Field("Email address", "owner@example.com", "")),
            Part(Kind.Control, control = Action("Send reset link", Route.CheckEmail, primary = true)),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.SignIn), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Forgot password"),
            )),
        )),
    ),
)

private fun checkEmailScreen() = Screen(
    Route.CheckEmail,
    "Check your email",
    "Reset password",
    listOf(
        Part(Kind.Column, Style(gap = 10f, padding = Insets(24f, 0f, 24f, 0f), cross = Align.Center, main = Align.Center, textAlign = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 72f, height = 72f, radius = 24f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_mail),
            )),
            Part(Kind.Text, Style(fontSize = 20f, lineHeight = 28f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Check your email"),
            Part(Kind.Text, Style(maxWidth = 290f, fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "If an account exists for owner@example.com, a reset link is on its way."),
            Part(Kind.Column, Style(gap = 10f, topMargin = 12f, cross = Align.Center), children = listOf(
                Part(Kind.Control, control = Action("Back to sign in", Route.SignIn, primary = true)),
                Part(Kind.Text, Style(minHeight = 44f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("Send again", Route.CheckEmail), text = "Send again"),
            )),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.ForgotPassword), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Reset password"),
            )),
        )),
    ),
)

private fun setupShopScreen() = Screen(
    Route.SetupShop,
    "Setup 1 · Shop",
    "Set up your shop",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 14f, cross = Align.Center), children = listOf(
                Part(Kind.Text, Style(width = 80f, height = 80f, radius = 22f, fontSize = 12f, background = 0xffDFE4F1, ink = 0xff47557A, boldness = 700, cross = Align.Center, main = Align.Center), text = "Logo"),
                Part(Kind.Text, Style(minHeight = 44f, fontSize = 14f, ink = 0xff2F3FE0, boldness = 700, cross = Align.Center), control = Action("Add shop logo (optional)", null), text = "Add shop logo (optional)"),
            )),
            Part(Kind.Control, control = Field("Shop name", "Al-Noor Mobiles", "")),
            Part(Kind.Control, control = Field("Your full name", "Bilal Ahmed", "")),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.SignIn), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Set up your shop"),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 0f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 8f), children = listOf(
                Part(Kind.Row, Style(gap = 5f, cross = Align.Center), children = listOf(
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                )),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 700), text = "Step 1 of 3 · Your shop"),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Text, Style(fontSize = 24f, lineHeight = 32f, boldness = 800), heading = true, text = "Tell us about your shop"),
            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "You can change these later."),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Continue", Route.SetupContact, primary = true)),
            )),
        )),
    ),
)

private fun setupContactScreen() = Screen(
    Route.SetupContact,
    "Setup 2 · Contact",
    "Set up your shop",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Shop contact number", "041 0000001", "")),
            Part(Kind.Control, control = Field("Shop address", "Shop 12, Main Bazaar, Faisalabad", "")),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.SetupShop), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Set up your shop"),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 0f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 8f), children = listOf(
                Part(Kind.Row, Style(gap = 5f, cross = Align.Center), children = listOf(
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                )),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 700), text = "Step 2 of 3 · Contact details"),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Text, Style(fontSize = 24f, lineHeight = 32f, boldness = 800), heading = true, text = "Where can we reach you?"),
            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Customers see this number if a phone is locked."),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Continue", Route.SetupPassword, primary = true)),
            )),
        )),
    ),
)

private fun setupPasswordScreen() = Screen(
    Route.SetupPassword,
    "Setup 3 · Password",
    "Set up your shop",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Control, control = Field("Password", "", "", password = true)),
            Part(Kind.Control, control = Field("Confirm password", "", "", password = true)),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.SetupContact), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Set up your shop"),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 0f, 16f, 12f)), children = listOf(
            Part(Kind.Column, Style(gap = 8f), children = listOf(
                Part(Kind.Row, Style(gap = 5f, cross = Align.Center), children = listOf(
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 5f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                )),
                Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 700), text = "Step 3 of 3 · Password"),
            )),
        )),
        Part(Kind.Column, Style(padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Text, Style(fontSize = 24f, lineHeight = 32f, boldness = 800), heading = true, text = "Secure your account"),
            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "So you can also sign in with email."),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Create my shop", Route.HomeNew, primary = true)),
            )),
        )),
    ),
)

private fun firstPasswordScreen() = Screen(
    Route.FirstPassword,
    "First sign in · new password",
    "Set your password",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Your owner gave you a temporary password. Choose your own to continue."),
            Part(Kind.Control, control = Field("Temporary password", "", "", password = true)),
            Part(Kind.Control, control = Field("New password", "", "", password = true)),
            Part(Kind.Control, control = Field("Repeat new password", "", "", password = true)),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.SignIn), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Set your password"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Save and continue", Route.HomeStaff, primary = true)),
            )),
        )),
    ),
)

private fun changePasswordScreen() = Screen(
    Route.ChangePassword,
    "Change password",
    "Change password",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Text, Style(fontSize = 14f, lineHeight = 20f, ink = 0xff47557A, boldness = 500), text = "Other devices will need to sign in again."),
            Part(Kind.Control, control = Field("Current password", "", "", password = true)),
            Part(Kind.Control, control = Field("New password", "", "", password = true)),
            Part(Kind.Control, control = Field("Repeat new password", "", "", password = true)),
        )),
    ),
    tools = listOf(
        Part(Kind.Row, Style(gap = 12f, padding = Insets(16f, 20f, 16f, 12f), cross = Align.Center), children = listOf(
            Part(Kind.Row, Style(width = 44f, height = 44f, radius = 14f, background = 0xffFFFFFF, ink = 0xff0A1A3F, border = 0xffE2E7F2, stroke = 1.5f, cross = Align.Center, main = Align.Center), control = Action("Back", Route.Account), description = "Back", children = listOf(
                Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.notice_back),
            )),
            Part(Kind.Column, Style(weight = 1f), children = listOf(
                Part(Kind.Text, Style(fontSize = 19f, lineHeight = 26f, ink = 0xff0A1A3F, boldness = 800), heading = true, text = "Change password"),
            )),
        )),
    ),
    footer = listOf(
        Part(Kind.Column, Style(gap = 8f, background = 0xffFFFFFF, padding = Insets(16f, 12f, 16f, 18f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f), children = listOf(
                Part(Kind.Control, Style(weight = 1f), control = Action("Change password", Route.Account, primary = true)),
            )),
        )),
    ),
)

private fun homeNewScreen() = Screen(
    Route.HomeNew,
    "Home · new shop checklist",
    "Al-Noor Mobiles",
    listOf(
        Part(Kind.Column, Style(gap = 12f, padding = Insets(16f, 4f, 16f, 12f)), children = listOf(
            Part(Kind.Row, Style(gap = 10f, radius = 14f, fontSize = 13f, lineHeight = 19f, background = 0xffFFEFC7, ink = 0xff734900, boldness = 600, padding = Insets(14f, 12f, 14f, 12f)), children = listOf(
                Part(Kind.Icon, Style(width = 18f, height = 18f), image = R.drawable.retail_mail),
                Part(Kind.Text, text = "Confirm your email: we sent a link to owner@example.com."),
            )),
            Part(Kind.Column, Style(gap = 10f, radius = 20f, background = 0xffFFFFFF, padding = Insets(16f, 16f, 16f, 16f)), children = listOf(
                Part(Kind.Text, Style(fontSize = 20f, lineHeight = 29f, ink = 0xff0A1A3F, boldness = 800), text = "Get ready for your first sale"),
                Part(Kind.Text, Style(fontSize = 13f, lineHeight = 19f, ink = 0xff47557A, boldness = 500), text = "1 of 5 done"),
                Part(Kind.Row, Style(gap = 3f), children = listOf(
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xff2F3FE0)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                    Part(Kind.Space, Style(height = 8f, radius = 3f, weight = 1f, background = 0xffD5DBEC)),
                )),
            )),
            Part(Kind.Column, Style(radius = 20f, background = 0xffFFFFFF, padding = Insets(14f, 2f, 14f, 2f)), children = listOf(
                Part(Kind.Row, Style(minHeight = 62f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Create your shop", "Al-Noor Mobiles · Done", Route.ShopProfile), children = listOf(
                    Part(Kind.Row, Style(width = 40f, height = 40f, radius = 13f, background = 0xffDDF2E7, ink = 0xff0A6043, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.detail_check),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Create your shop"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Al-Noor Mobiles"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Text, Style(height = 24f, gap = 5f, radius = 8f, fontSize = 12f, background = 0xffDDF2E7, ink = 0xff0A6043, boldness = 700, padding = Insets(9f, 0f, 9f, 0f), cross = Align.Center), text = "Done"),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 62f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Add payment methods", "What customers see", Route.PaymentMethods), children = listOf(
                    Part(Kind.Row, Style(width = 40f, height = 40f, radius = 13f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_wallet),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Add payment methods"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "What customers see"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 62f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Create an installment plan", "e.g. 6 months", Route.PlanEdit), children = listOf(
                    Part(Kind.Row, Style(width = 40f, height = 40f, radius = 13f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.tab_plan),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Create an installment plan"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "e.g. 6 months"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 62f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Add phones to stock", "Scan the IMEI", Route.PhoneAdd), children = listOf(
                    Part(Kind.Row, Style(width = 40f, height = 40f, radius = 13f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.phone_outline),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Add phones to stock"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "Scan the IMEI"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
                    )),
                )),
                Part(Kind.Space, Style(height = 1f, background = 0xffE2E7F2)),
                Part(Kind.Row, Style(minHeight = 62f, gap = 12f, padding = Insets(0f, 6f, 0f, 6f), cross = Align.Center), control = Entry("Add your first customer", "CNIC and mobile", Route.CustomerAdd), children = listOf(
                    Part(Kind.Row, Style(width = 40f, height = 40f, radius = 13f, background = 0xffE8EBFD, ink = 0xff2233C4, cross = Align.Center, main = Align.Center), children = listOf(
                        Part(Kind.Icon, Style(width = 20f, height = 20f), image = R.drawable.retail_customers),
                    )),
                    Part(Kind.Column, Style(weight = 1f), children = listOf(
                        Part(Kind.Text, Style(fontSize = 15f, lineHeight = 22f, ink = 0xff0A1A3F, boldness = 700), text = "Add your first customer"),
                        Part(Kind.Text, Style(fontSize = 12.5f, lineHeight = 18f, ink = 0xff47557A, boldness = 500), text = "CNIC and mobile"),
                    )),
                    Part(Kind.Column, Style(gap = 4f, cross = Align.End), children = listOf(
                        Part(Kind.Icon, Style(width = 18f, height = 18f, ink = 0xff566285), image = R.drawable.chevron_forward),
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
                Part(Kind.Text, Style(width = 44f, height = 44f, radius = 14f, fontSize = 14f, background = 0xffE8EBFD, ink = 0xff2233C4, boldness = 800, cross = Align.Center, main = Align.Center), text = "BA"),
            )),
        )),
    ),
    tabs = true,
)
