package pk.qist.retailer.ui.retailer

internal val inventoryScreens = listOf(
    Screen(
        Route.Inventory,
        "Phones · inventory",
        "Phones",
        listOf(
            Stack(
                Field("Search stock", "", "IMEI, brand or model"),
                Choices(listOf("In stock", "Sold", "Released", "Returned"), 0, listOf(null, null, null, null)),
                MetricRow(
                    CardGroup(
                        Copy("In stock"),
                        Heading("23"),
                    ),
                    CardGroup(
                        Copy("Sold"),
                        Heading("104"),
                    ),
                    CardGroup(
                        Copy("PTA pending"),
                        Heading("2"),
                    ),
                ),
                CardGroup(
                    Entry("Infinix Hot 50 · 128 GB", "…643817 · Main Bazaar · PTA", Route.Phone),
                    Entry("Galaxy A06 · 64 GB", "…643825 · Main Bazaar · PTA", Route.Phone),
                    Entry("Tecno Spark 30 · 256 GB", "…643833 · Satyana Road · PTA", Route.Phone),
                    Entry("Redmi 14C · 128 GB", "…643841 · Satyana Road · Not approved", Route.Phone),
                    Entry("itel A70 · 128 GB", "…643858 · Main Bazaar · PTA", Route.Phone),
                ),
            ),
        ),
        tools = listOf(
            Action("Add phone", Route.PhoneAdd),
        ),
    ),
    Screen(
        Route.Phone,
        "Phone detail",
        "Infinix Hot 50",
        listOf(
            Stack(
                CardGroup(
                    Stack(
                        Heading("Infinix Hot 50"),
                        Copy("128 GB · Black"),
                    ),
                    PairLine("In stock", "PTA approved"),
                ),
                Stack(
                    PairLine("IMEI 1", "356938035643817"),
                    PairLine("IMEI 2", "356938035643866"),
                    PairLine("Branch", "Main Bazaar"),
                    PairLine("Added", "2 Dec by Usman"),
                ),
                CardGroup(
                    PairLine("Cost price", "Rs 33,500"),
                    Copy("Only the owner sees cost prices."),
                ),
                CardGroup(
                    Action("Move to another branch", Route.TransferPhone),
                    Action("Delete from stock Only phones never sold", Route.DeletePhone),
                ),
            ),
        ),
        tools = listOf(
            Action("Edit phone", Route.PhoneAdd),
        ),
        footer = listOf(
            Action("Sell on installments", Route.SaleCustomer, primary = true),
        ),
    ),
    Screen(
        Route.PhoneAdd,
        "Add phone",
        "Add phone",
        listOf(
            Stack(
                Action("Scan IMEI from the box", Route.ScanImei),
                Stack(
                    Stack(
                        Copy("Brand"),
                        Action("Infinix", null),
                    ),
                    Field("Model", "Hot 50", ""),
                ),
                Stack(
                    Field("Storage", "128 GB", ""),
                    Field("Colour", "Black", ""),
                ),
                Stack(
                    Copy("IMEI 1"),
                    Field("IMEI 1", "356938035643817", ""),
                    Copy("Dial *#06# on the phone"),
                ),
                Field("IMEI 2 (dual SIM)", "", "Optional"),
                Field("Cost price in Rs (owner only)", "33,500", ""),
                Stack(
                    Copy("PTA approved"),
                    Toggle("PTA approved", true),
                ),
            ),
        ),
        footer = listOf(
            Action("Add to stock", Route.Phone, primary = true),
        ),
    ),
    Screen(
        Route.ScanImei,
        "Scan IMEI · mobile addition",
        "Scan IMEI",
        listOf(
            Illustration.Scanner,
            Stack(
                Copy("Point at the barcode on the phone box"),
                Copy("IMEI is checked for typing mistakes and duplicates before saving."),
            ),
        ),
        footer = listOf(
            Action("Type it instead", Route.PhoneAdd),
        ),
    ),
    Screen(
        Route.TransferPhone,
        "Transfer phone",
        "Move to another branch",
        listOf(
            Stack(
                PairLine("Phone", "Infinix Hot 50 · …643817"),
                PairLine("From", "Main Bazaar"),
            ),
            Entry("Satyana Road", "Faisalabad", null),
            Action("Transfer phone", Route.Inventory, primary = true),
        ),
        presentation = Presentation.Sheet,
    ),
    Screen(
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
    ),
)
