package com.budakattusante.presentation.ui.catalog



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.budakattusante.domain.model.ForestProduct
import com.budakattusante.domain.model.ProductCategory
import com.budakattusante.presentation.ui.components.BudakattuTopBar
import com.budakattusante.presentation.ui.components.SectionHeader
import com.budakattusante.presentation.ui.preorder.BudakattuTextField
import com.budakattusante.presentation.ui.theme.*
import java.util.UUID
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattusante.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddProductViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {
    fun saveProduct(product: ForestProduct) = viewModelScope.launch {
        productRepository.saveProduct(product)
        productRepository.syncProducts()
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductScreen(
    onBack: () -> Unit,
    onSuccess: () -> Unit,
    viewModel: AddProductViewModel = hiltViewModel()
) {
    var name by remember { mutableStateOf("") }
    var nameKannada by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf("kg") }
    var stock by remember { mutableStateOf("") }
    var maxPreOrder by remember { mutableStateOf("") }
    var season by remember { mutableStateOf("") }
    var harvestMonth by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(ProductCategory.FOREST_PRODUCE) }
    var categoryExpanded by remember { mutableStateOf(false) }
    var unitExpanded by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val units = listOf("kg", "litre", "piece", "bundle", "gram")

    Scaffold(
        topBar = { BudakattuTopBar(title = "Add Product", subtitle = "List a new forest product", onBack = onBack) },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SectionHeader(title = "Product Details", emoji = "🌿")

            // Category dropdown
            ExposedDropdownMenuBox(
                expanded = categoryExpanded,
                onExpandedChange = { categoryExpanded = it }
            ) {
                OutlinedTextField(
                    value = "${selectedCategory.emoji} ${selectedCategory.displayName}",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Category") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(categoryExpanded) },
                    modifier = Modifier.fillMaxWidth().menuAnchor(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ForestGreen,
                        focusedLabelColor = ForestGreen
                    )
                )
                ExposedDropdownMenu(
                    expanded = categoryExpanded,
                    onDismissRequest = { categoryExpanded = false }
                ) {
                    ProductCategory.values().forEach { cat ->
                        DropdownMenuItem(
                            text = { Text("${cat.emoji} ${cat.displayName}") },
                            onClick = { selectedCategory = cat; categoryExpanded = false }
                        )
                    }
                }
            }

            BudakattuTextField(
                value = name,
                onValueChange = { name = it },
                label = "Product Name (English)",
                leadingIcon = Icons.Default.LocalFlorist
            )
            BudakattuTextField(
                value = nameKannada,
                onValueChange = { nameKannada = it },
                label = "Product Name (Kannada) — Optional",
                leadingIcon = Icons.Default.Translate
            )
            BudakattuTextField(
                value = description,
                onValueChange = { description = it },
                label = "Description",
                leadingIcon = Icons.Default.Description,
                singleLine = false,
                maxLines = 4
            )

            SectionHeader(title = "Pricing & Stock", emoji = "⚖️")

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BudakattuTextField(
                    value = price,
                    onValueChange = { price = it },
                    label = "Price (₹)",
                    leadingIcon = Icons.Default.CurrencyRupee,
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.weight(1f)
                )
                // Unit dropdown
                ExposedDropdownMenuBox(
                    expanded = unitExpanded,
                    onExpandedChange = { unitExpanded = it },
                    modifier = Modifier.weight(1f)
                ) {
                    OutlinedTextField(
                        value = unit,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Unit") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(unitExpanded) },
                        modifier = Modifier.menuAnchor(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ForestGreen,
                            focusedLabelColor = ForestGreen
                        )
                    )
                    ExposedDropdownMenu(
                        expanded = unitExpanded,
                        onDismissRequest = { unitExpanded = false }
                    ) {
                        units.forEach { u ->
                            DropdownMenuItem(
                                text = { Text(u) },
                                onClick = { unit = u; unitExpanded = false }
                            )
                        }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BudakattuTextField(
                    value = stock,
                    onValueChange = { stock = it },
                    label = "Available Stock",
                    leadingIcon = Icons.Default.Inventory,
                    keyboardType = KeyboardType.Number,
                    modifier = Modifier.weight(1f)
                )
                BudakattuTextField(
                    value = maxPreOrder,
                    onValueChange = { maxPreOrder = it },
                    label = "Max Pre-Order",
                    leadingIcon = Icons.Default.ShoppingCart,
                    keyboardType = KeyboardType.Number,
                    modifier = Modifier.weight(1f)
                )
            }

            SectionHeader(title = "Harvest Info", emoji = "🌾")

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BudakattuTextField(
                    value = season,
                    onValueChange = { season = it },
                    label = "Season (e.g. Winter)",
                    leadingIcon = Icons.Default.WbSunny,
                    modifier = Modifier.weight(1f)
                )
                BudakattuTextField(
                    value = harvestMonth,
                    onValueChange = { harvestMonth = it },
                    label = "Harvest Month",
                    leadingIcon = Icons.Default.CalendarMonth,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(8.dp))

            val isValid = name.isNotBlank() && price.toDoubleOrNull() != null
                    && stock.toIntOrNull() != null && maxPreOrder.toIntOrNull() != null

            Button(
                onClick = {
                    val product = ForestProduct(
                        id = UUID.randomUUID().toString(),
                        name = name.trim(),
                        nameKannada = nameKannada.trim(),
                        description = description.trim(),
                        category = selectedCategory,
                        pricePerUnit = price.toDouble(),
                        unit = unit,
                        availableStock = stock.toInt(),
                        maxPreOrderStock = maxPreOrder.toInt(),
                        season = season.trim(),
                        harvestMonth = harvestMonth.trim(),
                        cooperativeId = "default-coop",
                        isAvailable = true,
                        isSynced = false
                    )
                    viewModel.saveProduct(product)
                    onSuccess()
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                enabled = isValid,
                colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Default.CloudUpload, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("List Product", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}