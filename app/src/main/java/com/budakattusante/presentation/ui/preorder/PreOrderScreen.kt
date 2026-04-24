package com.budakattusante.presentation.ui.preorder

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.budakattusante.domain.model.*
import com.budakattusante.presentation.ui.components.*
import com.budakattusante.presentation.ui.theme.*
import com.budakattusante.presentation.viewmodel.PreOrderViewModel
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material3.AlertDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PreOrderScreen(
    productId: String,
    onBack: () -> Unit,
    onSuccess: () -> Unit,
    isLeader: Boolean = false,
    leaderId: String = "",
    viewModel: PreOrderViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val allOrders by viewModel.allOrders.collectAsState()
    val selectedProduct by viewModel.selectedProduct.collectAsState()

    // Mode: if productId blank → show order list; else show order form
    val isListMode = productId.isBlank()
    val currentUserId = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid ?: ""

    LaunchedEffect(productId) {
        if (productId.isNotBlank()) viewModel.loadProduct(productId)
    }

    // Handle success snackbar
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(uiState.successMessage) {
        uiState.successMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearMessages()
            if (!isListMode) onSuccess()  // navigates to My Orders
        }
    }
    LaunchedEffect(uiState.error) {
        uiState.error?.let {
            snackbarHostState.showSnackbar(it, duration = SnackbarDuration.Long)
            viewModel.clearMessages()
        }
    }

    Scaffold(
        topBar = {
            BudakattuTopBar(
                title = if (isListMode) {
                    if (isLeader) "All Orders" else "My Orders"
                } else "Pre-Order",
                subtitle = selectedProduct?.name ?: "",
                onBack = onBack,
                actions = {
                    if (isListMode) {
                        IconButton(onClick = { viewModel.syncOrders() }) {
                            Icon(Icons.Default.Sync, contentDescription = "Sync")
                        }
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        if (isListMode) {
            val visibleOrders = when {
                isLeader -> allOrders.filter { it.cooperativeId == leaderId }
                else     -> allOrders.filter { it.buyerId == currentUserId }
            }
            OrderListContent(
                orders = visibleOrders,
                modifier = Modifier.padding(padding),
                isLeader = isLeader,
                onCancelOrder = { viewModel.cancelOrder(it) },
                onAcceptOrder = { viewModel.acceptOrder(it) },
                onRejectOrder = { id, reason -> viewModel.rejectOrder(id, reason) }
            )
        }else {
            PlaceOrderContent(
                product = selectedProduct,
                isLoading = uiState.isLoading,
                onPlaceOrder = { qty, name, phone, address ->
                    selectedProduct?.let { p ->
                        viewModel.placeOrder(p, qty, name, phone, address)
                    }
                },
                modifier = Modifier.padding(padding)
            )
        }
    }
}


// ── Order List ────────────────────────────────────────────────────────────

@Composable
private fun OrderListContent(
    orders: List<PreOrder>,
    modifier: Modifier = Modifier,
    isLeader: Boolean = false,
    onCancelOrder: (String) -> Unit = {},
    onAcceptOrder: (String) -> Unit = {},
    onRejectOrder: (String, String) -> Unit = { _, _ -> }
) {
    if (orders.isEmpty()) {
        EmptyState(
            emoji = "📦",
            title = "No orders yet",
            subtitle = if (isLeader) "No orders placed by buyers yet"
            else "Browse the catalog and pre-order seasonal products"
        )
        return
    }

    var orderToCancel by remember { mutableStateOf<String?>(null) }
    var orderToReject by remember { mutableStateOf<String?>(null) }
    var rejectionReason by remember { mutableStateOf("") }
    val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(orders) { order ->
            OrderCard(
                order = order,
                dateFormat = dateFormat,
                isLeader = isLeader,
                onCancel = { orderToCancel = it },
                onAccept = { onAcceptOrder(it) },
                onReject = { id, _ -> orderToReject = id }
            )
        }
    }

    // Cancel dialog
    orderToCancel?.let { orderId ->
        AlertDialog(
            onDismissRequest = { orderToCancel = null },
            icon = { Icon(Icons.Default.Cancel, null, tint = TerracottaRed) },
            title = { Text("Cancel Order?") },
            text = { Text("Are you sure you want to cancel this pre-order?") },
            confirmButton = {
                TextButton(onClick = {
                    onCancelOrder(orderId)
                    orderToCancel = null
                }) { Text("Yes, Cancel", color = TerracottaRed, fontWeight = FontWeight.Bold) }
            },
            dismissButton = {
                TextButton(onClick = { orderToCancel = null }) { Text("Keep Order") }
            }
        )
    }

    // Reject dialog with reason input
    orderToReject?.let { orderId ->
        AlertDialog(
            onDismissRequest = { orderToReject = null; rejectionReason = "" },
            icon = { Icon(Icons.Default.Cancel, null, tint = TerracottaRed) },
            title = { Text("Reject Order?") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Provide a reason for rejection — this will be shown to the buyer.")
                    OutlinedTextField(
                        value = rejectionReason,
                        onValueChange = { rejectionReason = it },
                        label = { Text("Rejection reason") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        maxLines = 3,
                        singleLine = false,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = TerracottaRed,
                            focusedLabelColor = TerracottaRed
                        )
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (rejectionReason.isNotBlank()) {
                            onRejectOrder(orderId, rejectionReason)
                            orderToReject = null
                            rejectionReason = ""
                        }
                    },
                    enabled = rejectionReason.isNotBlank()
                ) { Text("Reject", color = TerracottaRed, fontWeight = FontWeight.Bold) }
            },
            dismissButton = {
                TextButton(onClick = {
                    orderToReject = null
                    rejectionReason = ""
                }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun OrderCard(
    order: PreOrder,
    dateFormat: SimpleDateFormat,
    onCancel: (String) -> Unit = {},
    onAccept: (String) -> Unit = {},
    onReject: (String, String) -> Unit = { _, _ -> },
    isLeader: Boolean = false
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        order.productName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Qty: ${order.quantityOrdered}  •  ₹${order.totalAmount.toInt()}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ForestGreen
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    OrderStatusChip(order.status)
                    if (!order.isSynced) {
                        Spacer(Modifier.height(4.dp))
                        Text("⚠ Offline", style = MaterialTheme.typography.labelSmall, color = HoneyAmber)
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            Spacer(Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                LabelValue("Buyer", order.buyerName)
                LabelValue("Date", dateFormat.format(order.createdAt))
            }
            Spacer(Modifier.height(4.dp))
            LabelValue("Phone", order.buyerPhone.ifBlank { "—" })
            Spacer(Modifier.height(4.dp))
            LabelValue("Address", order.buyerAddress.ifBlank { "—" })
            if (order.quantityOrdered > 0) {
                Spacer(Modifier.height(4.dp))
                LabelValue("Qty", "${order.quantityOrdered} ${order.unit}")
            }
            // Cancel button — only for PENDING orders
            // Rejection reason — visible to buyer
            if (order.status == OrderStatus.REJECTED && order.rejectionReason.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Surface(
                    color = TerracottaRed.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Default.Info, contentDescription = null,
                            tint = TerracottaRed, modifier = Modifier.size(16.dp))
                        Column {
                            Text("Rejection reason",
                                style = MaterialTheme.typography.labelSmall,
                                color = TerracottaRed)
                            Text(order.rejectionReason,
                                style = MaterialTheme.typography.bodySmall,
                                color = TerracottaRed)
                        }
                    }
                }
            }

// Leader action buttons — Accept / Reject
            if (isLeader && order.status == OrderStatus.PENDING) {
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { onAccept(order.id) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null,
                            modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Accept")
                    }
                    OutlinedButton(
                        onClick = { onReject(order.id, "") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, TerracottaRed),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TerracottaRed)
                    ) {
                        Icon(Icons.Default.Cancel, contentDescription = null,
                            modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Reject")
                    }
                }
            }

// Cancel button — buyer only for PENDING orders
            if (!isLeader && order.status == OrderStatus.PENDING) {
                Spacer(Modifier.height(10.dp))
                OutlinedButton(
                    onClick = { onCancel(order.id) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, TerracottaRed),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TerracottaRed)
                ) {
                    Icon(Icons.Default.Cancel, contentDescription = null,
                        modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Cancel Order")
                }
            }
        }
    }
}

// ── Place Order Form ──────────────────────────────────────────────────────
@Composable
private fun PlaceOrderContent(
    product: ForestProduct?,
    isLoading: Boolean,
    onPlaceOrder: (Int, String, String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var quantity by remember { mutableStateOf("1") }
    var buyerName by remember { mutableStateOf("") }
    var buyerPhone by remember { mutableStateOf("") }
    var buyerAddress by remember { mutableStateOf("") }
    var countryCode by remember { mutableStateOf("+91") }
    var phoneError by remember { mutableStateOf("") }
    var addressError by remember { mutableStateOf("") }

    val quantityInt = quantity.toIntOrNull() ?: 0

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        if (product == null) {
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = ForestGreen)
            }
            return@Column
        }

        // Product summary card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = ForestGreen.copy(alpha = 0.1f),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, ForestGreen.copy(alpha = 0.3f))
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(product.category.emoji, fontSize = 36.sp)
                Column {
                    Text(product.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("₹${product.pricePerUnit.toInt()} / ${product.unit}", style = MaterialTheme.typography.bodyMedium, color = ForestGreen)
                    Text("Stock limit: ${product.maxPreOrderStock} ${product.unit}s", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        Spacer(Modifier.height(20.dp))
        Text("Order Details", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(12.dp))

        // Quantity stepper
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Quantity (${product.unit}s)", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.weight(1f))
            IconButton(
                onClick = { if (quantityInt > 1) quantity = (quantityInt - 1).toString() },
                modifier = Modifier.size(36.dp)
            ) { Icon(Icons.Default.Remove, contentDescription = "Decrease") }
            OutlinedTextField(
                value = quantity,
                onValueChange = { v -> if (v.all { it.isDigit() }) quantity = v.ifBlank { "1" } },
                modifier = Modifier.width(72.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                textStyle = LocalTextStyle.current.copy(textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            )
            IconButton(
                onClick = {
                    if (quantityInt < product.maxPreOrderStock) quantity = (quantityInt + 1).toString()
                },
                modifier = Modifier.size(36.dp)
            ) { Icon(Icons.Default.Add, contentDescription = "Increase") }
        }

        // Total
        if (quantityInt > 0) {
            val total = product.pricePerUnit * quantityInt
            Surface(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                color = BambooGold.copy(alpha = 0.1f),
                shape = RoundedCornerShape(10.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total Amount", style = MaterialTheme.typography.titleSmall)
                    Text("₹${total.toInt()}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = ForestGreen)
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Text("Your Details", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(12.dp))

        BudakattuTextField(
            value = buyerName,
            onValueChange = { buyerName = it },
            label = "Your Name",
            leadingIcon = Icons.Default.Person
        )
        Spacer(Modifier.height(10.dp))
        // Country code + phone row
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = countryCode,
                onValueChange = { if (it.length <= 4) countryCode = it },
                label = { Text("Code") },
                modifier = Modifier.width(90.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForestGreen,
                    focusedLabelColor = ForestGreen
                )
            )
            OutlinedTextField(
                value = buyerPhone,
                onValueChange = {
                    if (it.length <= 10 && it.all { c -> c.isDigit() }) {
                        buyerPhone = it
                        phoneError = if (it.length == 10) "" else "Enter 10 digit number"
                    }
                },
                label = { Text("Phone Number") },
                leadingIcon = { Icon(Icons.Default.Phone, null) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                isError = phoneError.isNotBlank(),
                supportingText = if (phoneError.isNotBlank()) {
                    { Text(phoneError, color = TerracottaRed) }
                } else null,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForestGreen,
                    focusedLabelColor = ForestGreen
                )
            )
        }
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = buyerAddress,
            onValueChange = {
                buyerAddress = it
                addressError = when {
                    it.isBlank() -> "Address is required"
                    it.length < 10 -> "Enter a complete address (min 10 characters)"
                    !it.any { c -> c.isDigit() } -> "Include house/flat number"
                    else -> ""
                }
            },
            label = { Text("Delivery Address") },
            leadingIcon = { Icon(Icons.Default.LocationOn, null) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = false,
            maxLines = 3,
            isError = addressError.isNotBlank(),
            supportingText = if (addressError.isNotBlank()) {
                { Text(addressError, color = TerracottaRed) }
            } else {
                { Text("Include house no., street, city, pincode", color = MaterialTheme.colorScheme.onSurfaceVariant) }
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ForestGreen,
                focusedLabelColor = ForestGreen
            )
        )

        Spacer(Modifier.height(24.dp))

        val isValid = buyerName.isNotBlank()
                && buyerPhone.length == 10
                && buyerAddress.length >= 10
                && buyerAddress.any { it.isDigit() }
                && quantityInt > 0
                && phoneError.isBlank()
                && addressError.isBlank()

        Button(
            onClick = { onPlaceOrder(quantityInt, buyerName, "$countryCode $buyerPhone", buyerAddress) },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            enabled = isValid && !isLoading,
            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
            shape = RoundedCornerShape(14.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
            } else {
                Icon(Icons.Default.CheckCircle, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Confirm Pre-Order", style = MaterialTheme.typography.titleMedium)
            }
        }

        Spacer(Modifier.height(32.dp))
    }
}

@Composable
private fun LabelValue(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BudakattuTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    leadingIcon: androidx.compose.ui.graphics.vector.ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    maxLines: Int = 1,
    singleLine: Boolean = true,
    modifier: Modifier = Modifier   // ← add this line
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { Icon(leadingIcon, contentDescription = null) },
        shape = RoundedCornerShape(12.dp),
        singleLine = singleLine,
        modifier = modifier.fillMaxWidth(),
        maxLines = maxLines,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = ForestGreen,
            focusedLabelColor = ForestGreen
        )
    )
}
