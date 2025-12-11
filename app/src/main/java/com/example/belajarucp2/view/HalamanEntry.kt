package com.example.belajarucp2.view
//form input data baru
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.belajarucp2.R
import com.example.belajarucp2.view.route.DestinasiEntry
import com.example.belajarucp2.viewmodel.DetailPenonton
import com.example.belajarucp2.viewmodel.EntryViewModel
import com.example.belajarucp2.viewmodel.UIStatePenonton
import com.example.belajarucp2.viewmodel.provider.PenyediaViewModel

import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryPenontonScreen(
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            PenontonTopAppBar(
                title = stringResource(DestinasiEntry.titleRes),
                canNavigateBack = true,
                navigateUp = navigateBack,
                scrollBehavior = scrollBehavior
            )
        }
    ) { innerPadding ->
        EntryPenontonBody(
            uiStatePenonton = viewModel.uiStatePenonton,
            onPenontonValueChange = viewModel::updateUiState,
            onSaveClick = {
                coroutineScope.launch {
                    viewModel.savePenonton()
                    navigateBack()
                }
            },
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .fillMaxWidth()
        )
    }
}

@Composable
fun EntryPenontonBody(
    uiStatePenonton: UIStatePenonton,
    onPenontonValueChange: (DetailPenonton) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_large)),
        modifier = modifier.padding(dimensionResource(id = R.dimen.padding_medium))
    ) {
        FormInputPenonton(
            detailPenonton = uiStatePenonton.detailPenonton,
            onValueChange = onPenontonValueChange,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = onSaveClick,
            enabled = uiStatePenonton.isEntryValid,
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.btn_submit))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormInputPenonton(
    detailPenonton: DetailPenonton,
    modifier: Modifier = Modifier,
    onValueChange: (DetailPenonton) -> Unit = {},
    enabled: Boolean = true
) {
    // State untuk dropdown (Section dan Posisi aja)
    var expandedSection by remember { mutableStateOf(false) }
    var expandedPosisi by remember { mutableStateOf(false) }

    // List options
    val jenisKelaminOptions = listOf("Laki-laki", "Perempuan")
    val sectionOptions = listOf("Utara", "Selatan", "Barat", "Timur")
    val posisiOptions = listOf("Depan", "Belakang")

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_medium))
    ) {
        // Input Nama
        OutlinedTextField(
            value = detailPenonton.nama,
            onValueChange = { onValueChange(detailPenonton.copy(nama = it)) },
            label = { Text(stringResource(R.string.nama)) },
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = true
        )

        // Radio Button untuk Jenis Kelamin
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.jenis_kelamin),
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            jenisKelaminOptions.forEach { option ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = detailPenonton.jenisKelamin == option,
                        onClick = {
                            if (enabled) {
                                onValueChange(detailPenonton.copy(jenisKelamin = option))
                            }
                        },
                        enabled = enabled
                    )
                    Text(
                        text = option,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }

        // Dropdown Section
        ExposedDropdownMenuBox(
            expanded = expandedSection,
            onExpandedChange = { expandedSection = !expandedSection }
        ) {
            OutlinedTextField(
                value = detailPenonton.section,
                onValueChange = {},
                readOnly = true,
                label = { Text(stringResource(R.string.section)) },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedSection)
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                enabled = enabled
            )
            ExposedDropdownMenu(
                expanded = expandedSection,
                onDismissRequest = { expandedSection = false }
            ) {
                sectionOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            onValueChange(detailPenonton.copy(section = option))
                            expandedSection = false
                        }
                    )
                }
            }
        }

        // Dropdown Posisi
        ExposedDropdownMenuBox(
            expanded = expandedPosisi,
            onExpandedChange = { expandedPosisi = !expandedPosisi }
        ) {
            OutlinedTextField(
                value = detailPenonton.posisi,
                onValueChange = {},
                readOnly = true,
                label = { Text(stringResource(R.string.posisi)) },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedPosisi)
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                enabled = enabled
            )
            ExposedDropdownMenu(
                expanded = expandedPosisi,
                onDismissRequest = { expandedPosisi = false }
            ) {
                posisiOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            onValueChange(detailPenonton.copy(posisi = option))
                            expandedPosisi = false
                        }
                    )
                }
            }
        }

        if (enabled) {
            Text(
                text = stringResource(R.string.required_field),
                modifier = Modifier.padding(start = dimensionResource(id = R.dimen.padding_medium))
            )
        }

        HorizontalDivider(
            modifier = Modifier.padding(bottom = dimensionResource(R.dimen.padding_medium)),
            thickness = dimensionResource(R.dimen.padding_small),
            color = Color.Blue
        )
    }
}
