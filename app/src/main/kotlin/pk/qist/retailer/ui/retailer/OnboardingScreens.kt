package pk.qist.retailer.ui.retailer

internal val onboardingScreens = listOf(
    Screen(
        Route.Splash,
        "Splash",
        "Splash",
        listOf(
            Stack(
                Illustration.Brand,
                Heading("Qist"),
                Copy("For retailers"),
            ),
        ),
        footer = listOf(
            Action("Continue", Route.SignIn, primary = true),
        ),
    ),
    Screen(
        Route.SignIn,
        "Sign in",
        "Sign in",
        listOf(
            Stack(
                Illustration.Brand,
                Copy("Sell on installments. Stay in control."),
            ),
            CardGroup(
                Action("Continue with Google", Route.SetupShop),
                Copy("or sign in with email"),
                Field("Email address", "owner@example.com", ""),
                Field("Password", "", "", password = true),
                Action("Forgot password?", Route.ForgotPassword),
                Action("Sign in", Route.Main, primary = true),
                Copy("New to Qist? Use Google above to set up your shop."),
            ),
        ),
    ),
    Screen(
        Route.ForgotPassword,
        "Forgot password",
        "Forgot password",
        listOf(
            Stack(
                Copy("Enter your email and we will send a link to set a new password."),
                Field("Email address", "owner@example.com", ""),
                Action("Send reset link", Route.CheckEmail, primary = true),
            ),
        ),
    ),
    Screen(
        Route.CheckEmail,
        "Check your email",
        "Reset password",
        listOf(
            Stack(
                Heading("Check your email"),
                Copy("If an account exists for owner@example.com, a reset link is on its way."),
                Stack(
                    Action("Back to sign in", Route.SignIn, primary = true),
                    Action("Send again", Route.CheckEmail),
                ),
            ),
        ),
    ),
    Screen(
        Route.SetupShop,
        "Setup 1 · Shop",
        "Set up your shop",
        listOf(
            Copy("Step 1 of 3 · Your shop"),
            Stack(
                Heading("Tell us about your shop"),
                Copy("You can change these later."),
            ),
            Stack(
                Stack(
                    Copy("Logo"),
                    Action("Add shop logo (optional)", null),
                ),
                Field("Shop name", "Al-Noor Mobiles", ""),
                Field("Your full name", "Bilal Ahmed", ""),
            ),
        ),
        footer = listOf(
            Action("Continue", Route.SetupContact, primary = true),
        ),
    ),
    Screen(
        Route.SetupContact,
        "Setup 2 · Contact",
        "Set up your shop",
        listOf(
            Copy("Step 2 of 3 · Contact details"),
            Stack(
                Heading("Where can we reach you?"),
                Copy("Customers see this number if a phone is locked."),
            ),
            Stack(
                Field("Shop contact number", "041 0000001", ""),
                Field("Shop address", "Shop 12, Main Bazaar, Faisalabad", ""),
            ),
        ),
        footer = listOf(
            Action("Continue", Route.SetupPassword, primary = true),
        ),
    ),
    Screen(
        Route.SetupPassword,
        "Setup 3 · Password",
        "Set up your shop",
        listOf(
            Copy("Step 3 of 3 · Password"),
            Stack(
                Heading("Secure your account"),
                Copy("So you can also sign in with email."),
            ),
            Stack(
                Field("Password", "", "", password = true),
                Field("Confirm password", "", "", password = true),
            ),
        ),
        footer = listOf(
            Action("Create my shop", Route.HomeNew, primary = true),
        ),
    ),
    Screen(
        Route.FirstPassword,
        "First sign in · new password",
        "Set your password",
        listOf(
            Stack(
                Copy("Your owner gave you a temporary password. Choose your own to continue."),
                Field("Temporary password", "", "", password = true),
                Field("New password", "", "", password = true),
                Field("Repeat new password", "", "", password = true),
            ),
        ),
        footer = listOf(
            Action("Save and continue", Route.HomeStaff, primary = true),
        ),
    ),
    Screen(
        Route.ChangePassword,
        "Change password",
        "Change password",
        listOf(
            Stack(
                Copy("Other devices will need to sign in again."),
                Field("Current password", "", "", password = true),
                Field("New password", "", "", password = true),
                Field("Repeat new password", "", "", password = true),
            ),
        ),
        footer = listOf(
            Action("Change password", Route.Account, primary = true),
        ),
    ),
    Screen(
        Route.HomeNew,
        "Home · new shop checklist",
        "Al-Noor Mobiles",
        listOf(
            Stack(
                Copy("Confirm your email: we sent a link to owner@example.com."),
                CardGroup(
                    Heading("Get ready for your first sale"),
                    Copy("1 of 5 done"),
                ),
                CardGroup(
                    Entry("Create your shop", "Al-Noor Mobiles · Done", Route.ShopProfile),
                    Entry("Add payment methods", "What customers see", Route.PaymentMethods),
                    Entry("Create an installment plan", "e.g. 6 months", Route.PlanEdit),
                    Entry("Add phones to stock", "Scan the IMEI", Route.PhoneAdd),
                    Entry("Add your first customer", "CNIC and mobile", Route.CustomerAdd),
                ),
            ),
        ),
        tools = listOf(
            Action("Main Bazaar", Route.BranchSwitcher),
            Action("Search", Route.Search),
            Action("My account", Route.Account),
        ),
        tabs = true,
    ),
)
