package pk.qist.retailer.ui.retailer

internal enum class Route {
    Main,
    HomeStaff,
    QuickActions,
    BranchSwitcher,
    Search,
    Payments,
    CollectFind,
    CollectAmount,
    CollectWallet,
    Receipt,
    VoidPayment,
    LocksOverdue,
    LocksStaff,
    LocksApprove,
    LocksWaiting,
    LocksHistory,
    LockConfirm,
    RejectLock,
    UnlockConfirm,
    PauseLock,
    SaleCustomer,
    SalePhone,
    SaleTerms,
    SaleReview,
    SaleDone,
    SetupQr,
    SetupDone,
    Contracts,
    Contract,
    ContractSchedule,
    ContractPhone,
    ContractLocked,
    ContractPaid,
    ContractMenu,
    CancelContract,
    Agreement,
    FactoryReset,
    Customers,
    Customer,
    CustomerAdd,
    CustomerDuplicate,
    GuarantorAdd,
    Documents,
    DocumentReview,
    DeleteCustomer,
    Inventory,
    Phone,
    PhoneAdd,
    ScanImei,
    TransferPhone,
    DeletePhone,
    More,
    Settings,
    ShopProfile,
    Branches,
    BranchEdit,
    Team,
    MemberAdd,
    MemberEdit,
    TempPassword,
    Plans,
    PlanEdit,
    PaymentMethods,
    LockRules,
    DocumentSettings,
    Account,
    Logout,
    Splash,
    SignIn,
    ForgotPassword,
    CheckEmail,
    SetupShop,
    SetupContact,
    SetupPassword,
    FirstPassword,
    ChangePassword,
    HomeNew,
    EmptyCustomers,
    NoResults,
    NobodyLate,
    Offline,
    Loading,
    Error,
    Reminders,
    Reports,
    AuditLog,
}

internal val screens = (
    dashboardScreens +
    collectionsScreens +
    lockCenterScreens +
    salesScreens +
    contractsScreens +
    customersScreens +
    inventoryScreens +
    shopScreens +
    preferencesScreens +
    onboardingScreens +
    statesScreens
).associateBy(Screen::route)

internal enum class Presentation { Page, Sheet, Alert }

internal data class Screen(
    val route: Route,
    val description: String,
    val title: String,
    val body: List<Block>,
    val subtitle: String = "",
    val tools: List<Block> = emptyList(),
    val footer: List<Block> = emptyList(),
    val tabs: Boolean = false,
    val presentation: Presentation = Presentation.Page,
)

internal sealed interface Block
internal sealed class Group(vararg elements: Block) : Block {
    val children = elements.toList()
}
internal class Stack(vararg children: Block) : Group(*children)
internal class CardGroup(vararg children: Block) : Group(*children)
internal class ActionStrip(vararg children: Block) : Group(*children)
internal class MetricRow(vararg children: Block) : Group(*children)
internal data class Copy(val text: String) : Block
internal data class Heading(val text: String) : Block
internal data class PairLine(val label: String, val value: String) : Block
internal data class Entry(val title: String, val detail: String, val target: Route?) : Block
internal data class Action(val label: String, val target: Route?, val primary: Boolean = false, val disabled: Boolean = false) : Block
internal data class Toggle(val label: String, val checked: Boolean) : Block
internal data class Choices(val labels: List<String>, val selected: Int, val targets: List<Route?>) : Block
internal data class Field(val label: String, val initial: String, val hint: String, val password: Boolean = false) : Block
internal data class Empty(val title: String, val detail: String, val actions: List<Block>) : Block
internal data class CollectionsHero(val title: String, val count: String, val amount: String, val breakdown: String) : Block
internal enum class Illustration : Block { Brand, SampleQr, Keypad, Scanner, Loading }

internal fun List<Block>.leaves(): List<Block> = flatMap {
    when (it) {
        is Part -> listOfNotNull(it.control, it.options) + it.children.leaves()
        is Group -> it.children.leaves()
        is Empty -> it.actions.leaves()
        else -> listOf(it)
    }
}
