package com.budakattusante.presentation.ui.msp

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattusante.data.local.dao.MspInfoDao
import com.budakattusante.data.local.entities.MspInfoEntity
import com.budakattusante.domain.model.MspInfo
import com.budakattusante.presentation.ui.components.*
import com.budakattusante.presentation.ui.theme.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

// ── MspViewModel ──────────────────────────────────────────────────────────
@HiltViewModel
class MspViewModel @Inject constructor(
    private val mspInfoDao: MspInfoDao
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val mspList: StateFlow<List<MspInfo>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isBlank()) mspInfoDao.getAllMspInfo()
            else mspInfoDao.searchMsp(query)
        }
        .map { list -> list.map { it.toDomainModel() } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setQuery(q: String) { _searchQuery.value = q }

    fun seedDefaultMspData() = viewModelScope.launch {
        val defaults = listOf(
            MspInfoEntity("1", "Wild Honey", "WILD_HONEY", 300.0, "kg", "2024-25", "Karnataka", "TRIFED"),
            MspInfoEntity("2", "Amla / Indian Gooseberry", "FOREST_FRUITS", 22.0, "kg", "2024-25", "Karnataka", "TRIFED"),
            MspInfoEntity("3", "Bamboo (Raw)", "BAMBOO_CRAFTS", 2.0, "kg", "2024-25", "Karnataka", "State MFP"),
            MspInfoEntity("4", "Mahua Flowers", "MEDICINAL_HERBS", 17.0, "kg", "2024-25", "Karnataka", "TRIFED"),
            MspInfoEntity("5", "Karanj Seeds", "FOREST_PRODUCE", 25.0, "kg", "2024-25", "Karnataka", "TRIFED"),
            MspInfoEntity("6", "Lakh / Lac", "FOREST_PRODUCE", 257.0, "kg", "2024-25", "Karnataka", "TRIFED"),
            MspInfoEntity("7", "Sal Leaves", "FOREST_PRODUCE", 18.0, "kg", "2024-25", "Karnataka", "State MFP"),
            MspInfoEntity("8", "Tendu Leaves", "FOREST_PRODUCE", 3.0, "bundle", "2024-25", "Karnataka", "State MFP"),
            MspInfoEntity("9", "Neem Seeds", "MEDICINAL_HERBS", 34.0, "kg", "2024-25", "Karnataka", "TRIFED"),
            MspInfoEntity("10", "Tamarind (Raw)", "FOREST_FRUITS", 37.0, "kg", "2024-25", "Karnataka", "TRIFED"),
            MspInfoEntity("11", "Herbal Oils (Mahua)", "HERBAL_OILS", 112.0, "litre", "2024-25", "Karnataka", "TRIFED"),
            MspInfoEntity("12", "Bamboo Crafts (Finished)", "BAMBOO_CRAFTS", 450.0, "piece", "2024-25", "Karnataka", "Artisan Board")
        )
        mspInfoDao.insertAll(defaults)
    }
}

private fun MspInfoEntity.toDomainModel() = MspInfo(
    id = id,
    productName = productName,
    category = category,
    mspPrice = mspPrice,
    unit = unit,
    effectiveYear = effectiveYear,
    state = state,
    issuedBy = issuedBy
)

// ── MSP Screen ────────────────────────────────────────────────────────────
@Composable
fun MspScreen(
    onBack: () -> Unit,
    viewModel: MspViewModel = hiltViewModel()
) {
    val mspList by viewModel.mspList.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    LaunchedEffect(Unit) {
        if (mspList.isEmpty()) viewModel.seedDefaultMspData()
    }

    Scaffold(
        topBar = {
            BudakattuTopBar(
                title = "MSP Information",
                subtitle = "Government Minimum Support Prices",
                onBack = onBack
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                color = BambooGold.copy(alpha = 0.12f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = BambooGold, modifier = Modifier.size(18.dp))
                    Text(
                        "Government-approved MSP rates under TRIFED / State MFP schemes for 2024-25. " +
                        "Tribal artisans must not sell below these prices.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            OutlinedTextField(
                value = searchQuery,
                onValueChange = viewModel::setQuery,
                placeholder = { Text("Search product MSP...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchQuery.isNotBlank()) {
                        IconButton(onClick = { viewModel.setQuery("") }) {
                            Icon(Icons.Default.Clear, contentDescription = null)
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BambooGold,
                    focusedLabelColor = BambooGold
                )
            )

            Spacer(Modifier.height(4.dp))

            if (mspList.isEmpty()) {
                EmptyState(emoji = "📊", title = "No MSP data", subtitle = "Loading price information...")
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(mspList) { msp ->
                        MspCard(msp)
                    }
                }
            }
        }
    }
}

@Composable
private fun MspCard(msp: MspInfo) {
    val categoryEmoji = when (msp.category) {
        "WILD_HONEY"      -> "🍯"
        "BAMBOO_CRAFTS"   -> "🎋"
        "HERBAL_OILS"     -> "🌿"
        "FOREST_FRUITS"   -> "🍈"
        "MEDICINAL_HERBS" -> "🌱"
        "TRIBAL_CRAFTS"   -> "🏺"
        "SPICES"          -> "🌶️"
        else              -> "🌾"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                color = BambooGold.copy(alpha = 0.1f),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.size(52.dp)
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Text(categoryEmoji, fontSize = 26.sp)
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(msp.productName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text("${msp.issuedBy} • ${msp.state}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("FY ${msp.effectiveYear}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            Column(horizontalAlignment = Alignment.End) {
                Text("₹${msp.mspPrice.toInt()}", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = ForestGreen)
                Text("per ${msp.unit}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
