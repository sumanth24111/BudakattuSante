package com.budakattusante.presentation.ui.supplylog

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.budakattusante.domain.model.*
import com.budakattusante.presentation.ui.components.*
import com.budakattusante.presentation.ui.preorder.BudakattuTextField
import com.budakattusante.presentation.ui.theme.*
import com.budakattusante.presentation.viewmodel.SupplyLogViewModel
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem

@Composable
fun SupplyLogScreen(
    onAddLog: () -> Unit,
    onBack: () -> Unit,
    viewModel: SupplyLogViewModel = hiltViewModel()
) {
    val allLogs by viewModel.allLogs.collectAsState()
    val currentUserId = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid ?: ""
    val myLogs = allLogs.filter { it.cooperativeId == currentUserId }

    Scaffold(
        topBar = {
            BudakattuTopBar(
                title = "Supply Log",
                subtitle = "Track tribal family contributions",
                onBack = onBack,
                actions = {
                    IconButton(onClick = { viewModel.syncLogs() }) {
                        Icon(Icons.Default.Sync, contentDescription = "Sync")
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddLog,
                containerColor = ForestGreen,
                contentColor = androidx.compose.ui.graphics.Color.White,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Log Supply") }
            )
        }
    ) { padding ->
        if (myLogs.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                EmptyState(
                    emoji = "📋",
                    title = "No supply logs yet",
                    subtitle = "Tap + to record a tribal family's supply batch"
                )
            }
        } else {
            val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            var logToDelete by remember { mutableStateOf<SupplyLog?>(null) }
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    SupplyStats(logs = myLogs)
                    Spacer(Modifier.height(8.dp))
                }


                items(myLogs) { log ->
                    SupplyLogCard(
                        log = log,
                        dateFormat = dateFormat,
                        onMarkPaid = { viewModel.markPaymentPaid(log.id) },
                        onEdit = { /* navigate to edit screen — future scope */ },
                        onDelete = { logToDelete = log }
                    )
                }

// Delete confirmation dialog

            }
            logToDelete?.let { log ->
                AlertDialog(
                    onDismissRequest = { logToDelete = null },
                    icon = { Icon(Icons.Default.Delete, contentDescription = null, tint = TerracottaRed) },
                    title = { Text("Delete Supply Log?") },
                    text = { Text("This will permanently delete the supply log for ${log.productName} from ${log.familyName}.") },
                    confirmButton = {
                        TextButton(onClick = {
                            viewModel.deleteLog(log.id)
                            logToDelete = null
                        }) {
                            Text("Delete", color = TerracottaRed, fontWeight = FontWeight.Bold)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { logToDelete = null }) {
                            Text("Cancel")
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun SupplyStats(logs: List<SupplyLog>) {
    val totalPaid = logs.filter { it.paymentStatus == PaymentStatus.PAID }.sumOf { it.totalPaid }
    val totalPending = logs.filter { it.paymentStatus == PaymentStatus.PENDING }.sumOf { it.totalPaid }
    val uniqueFamilies = logs.map { it.familyId }.distinct().size

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StatBox("₹${totalPaid.toInt()}", "Total Paid", ForestGreen, Modifier.weight(1f))
        StatBox("₹${totalPending.toInt()}", "Pending", HoneyAmber, Modifier.weight(1f))
        StatBox("$uniqueFamilies", "Families", EarthBrown, Modifier.weight(1f))
    }
}

@Composable
private fun StatBox(
    value: String,
    label: String,
    color: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = color.copy(alpha = 0.1f),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, color.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun SupplyLogCard(
    log: SupplyLog,
    dateFormat: SimpleDateFormat,
    onMarkPaid: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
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
                    Text(log.productName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Batch: ${log.batchNumber}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    PaymentStatusChip(status = log.paymentStatus)

                    var menuExpanded by remember { mutableStateOf(false) }
                    Box {
                        IconButton(onClick = { menuExpanded = true }) {
                            Icon(Icons.Default.MoreVert, contentDescription = "Options")
                        }
                        DropdownMenu(
                            expanded = menuExpanded,
                            onDismissRequest = { menuExpanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Edit") },
                                leadingIcon = { Icon(Icons.Default.Edit, contentDescription = null) },
                                onClick = { menuExpanded = false; onEdit() }
                            )
                            DropdownMenuItem(
                                text = { Text("Delete", color = TerracottaRed) },
                                leadingIcon = { Icon(Icons.Default.Delete, contentDescription = null, tint = TerracottaRed) },
                                onClick = { menuExpanded = false; onDelete() }
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            Surface(
                color = EarthBrown.copy(alpha = 0.08f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("🏘️", fontSize = 20.sp)
                    Column {
                        Text(log.familyName, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        Text(log.familyVillage, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                Column {
                    Text("Quantity", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("${log.quantitySupplied} ${log.unit}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                }
                Column {
                    Text("Rate", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("₹${log.pricePerUnit.toInt()}/${log.unit}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                }
                Column {
                    Text("Total", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("₹${log.totalPaid.toInt()}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = ForestGreen)
                }
                Column {
                    Text("Date", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(dateFormat.format(log.harvestDate), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                }
            }

            if (log.paymentStatus == PaymentStatus.PENDING) {
                Spacer(Modifier.height(10.dp))
                OutlinedButton(
                    onClick = onMarkPaid,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, ForestGreen),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = ForestGreen)
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Mark as Paid")
                }
            }

            if (log.isSynced.not()) {
                Spacer(Modifier.height(4.dp))
                Text("⚠ Not synced — will upload when online", style = MaterialTheme.typography.labelSmall, color = HoneyAmber)
            }
        }
    }
}

@Composable
private fun PaymentStatusChip(status: PaymentStatus) {
    val (color, label) = when (status) {
        PaymentStatus.PAID    -> Pair(ForestGreen, "Paid ✓")
        PaymentStatus.PENDING -> Pair(HoneyAmber, "Pending")
        PaymentStatus.PARTIAL -> Pair(BambooGold, "Partial")
    }
    Surface(
        color = color.copy(alpha = 0.15f),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}

// ── Add Supply Log Screen ─────────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSupplyLogScreen(
    onBack: () -> Unit,
    onSuccess: () -> Unit,
    viewModel: SupplyLogViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.successMessage) {
        uiState.successMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearMessages()
            onSuccess()
        }
    }
    LaunchedEffect(uiState.error) {
        uiState.error?.let {
            snackbarHostState.showSnackbar(it, duration = SnackbarDuration.Long)
            viewModel.clearMessages()
        }
    }

    var productName by remember { mutableStateOf("") }
    var familyName by remember { mutableStateOf("") }
    var familyVillage by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf("kg") }
    var pricePerUnit by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var dropdownExpanded by remember { mutableStateOf(false) }

    val units = listOf("kg", "litre", "piece", "bundle", "gram")

    Scaffold(
        topBar = { BudakattuTopBar(title = "Add Supply Log", onBack = onBack) },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            SectionHeader(title = "Product Info", emoji = "🌿")
            Spacer(Modifier.height(8.dp))

            BudakattuTextField(
                value = productName,
                onValueChange = { productName = it },
                label = "Product Name (e.g. Wild Honey)",
                leadingIcon = Icons.Default.LocalFlorist
            )

            Spacer(Modifier.height(20.dp))
            SectionHeader(title = "Family Info", emoji = "🏘️")
            Spacer(Modifier.height(8.dp))

            BudakattuTextField(
                value = familyName,
                onValueChange = { familyName = it },
                label = "Family Name",
                leadingIcon = Icons.Default.People
            )
            Spacer(Modifier.height(10.dp))
            BudakattuTextField(
                value = familyVillage,
                onValueChange = { familyVillage = it },
                label = "Village / Hamlet",
                leadingIcon = Icons.Default.Place
            )

            Spacer(Modifier.height(20.dp))
            SectionHeader(title = "Quantity & Price", emoji = "⚖️")
            Spacer(Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = quantity,
                    onValueChange = { quantity = it },
                    label = { Text("Quantity") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ForestGreen,
                        focusedLabelColor = ForestGreen
                    )
                )

                ExposedDropdownMenuBox(
                    expanded = dropdownExpanded,
                    onExpandedChange = { dropdownExpanded = it },
                    modifier = Modifier.weight(1f)
                ) {
                    OutlinedTextField(
                        value = unit,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Unit") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(dropdownExpanded) },
                        modifier = Modifier.menuAnchor(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ForestGreen,
                            focusedLabelColor = ForestGreen
                        )
                    )
                    ExposedDropdownMenu(
                        expanded = dropdownExpanded,
                        onDismissRequest = { dropdownExpanded = false }
                    ) {
                        units.forEach { u ->
                            DropdownMenuItem(
                                text = { Text(u) },
                                onClick = { unit = u; dropdownExpanded = false }
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
            BudakattuTextField(
                value = pricePerUnit,
                onValueChange = { pricePerUnit = it },
                label = "Price per $unit (₹)",
                leadingIcon = Icons.Default.CurrencyRupee,
                keyboardType = KeyboardType.Decimal
            )

            val qtyDouble = quantity.toDoubleOrNull() ?: 0.0
            val priceDouble = pricePerUnit.toDoubleOrNull() ?: 0.0
            if (qtyDouble > 0 && priceDouble > 0) {
                Spacer(Modifier.height(8.dp))
                Surface(
                    color = ForestGreen.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(12.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Total Payment to Family", style = MaterialTheme.typography.bodyMedium)
                        Text(
                            "₹${(qtyDouble * priceDouble).toInt()}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = ForestGreen
                        )
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Notes (optional)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                maxLines = 3,
                singleLine = false,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForestGreen,
                    focusedLabelColor = ForestGreen
                )
            )

            Spacer(Modifier.height(24.dp))

            val isValid = productName.isNotBlank() && familyName.isNotBlank()
                    && familyVillage.isNotBlank() && qtyDouble > 0 && priceDouble > 0

            Button(
                onClick = {
                    viewModel.addLog(
                        productId = "manual-${System.currentTimeMillis()}",
                        productName = productName,
                        familyId = "fam-${familyName.lowercase().replace(" ", "-")}",
                        familyName = familyName,
                        familyVillage = familyVillage,
                        quantity = qtyDouble,
                        unit = unit,
                        pricePerUnit = priceDouble,
                        cooperativeId = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid
                            ?: "default-coop",
                        notes = notes
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = isValid && uiState.isLoading.not(),
                colors = ButtonDefaults.buttonColors(containerColor = EarthBrown),
                shape = RoundedCornerShape(14.dp)
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = androidx.compose.ui.graphics.Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Icon(Icons.Default.Save, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Save Supply Log", style = MaterialTheme.typography.titleMedium)
                }
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}
