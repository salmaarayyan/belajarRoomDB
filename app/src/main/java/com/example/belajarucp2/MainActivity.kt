package com.example.belajarucp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.belajarucp2.ui.theme.BelajarUCP2Theme
import com.example.belajarucp2.view.uicontroller.PenontonApp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BelajarUCP2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PenontonApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BelajarUCP2Theme {
        Greeting("Android")
    }
}

//langkah membuat project room database
//1. siapkan libs.version.toml dan tambahkan:
//room = "2.8.4"
//kspver = "2.0.21-1.0.26"
//kemudian di sync in
//setelah itu tambahkan:
//compose-icons = { module = "androidx.compose.material:material-icons-extended" }
//room-runtime = { module = "androidx.room:room-runtime", version.ref = "room" }
//room-ktx = { module = "androidx.room:room-ktx", version.ref = "room" }
//room-compiler = { module = "androidx.room:room-compiler", version.ref = "room" }
//lifecycle-viewmodel-compose = { module = "androidx.lifecycle:lifecycle-viewmodel-compose",version = "2.10.0" }
//lifecycle-runtime-compose = { module = "androidx.lifecycle:lifecycle-runtime-compose",version = "2.10.0" }
//navigation-compose = { module = "androidx.navigation:navigation-compose", version = "2.9.6" }
//
//[plugins]
//android-application = { id = "com.android.application", version.ref = "agp" }
//kotlin-android = { id = "org.jetbrains.kotlin.android", version.ref = "kotlin" }
//kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
//ksp = { id = "com.google.devtools.ksp", version.ref = "kspver" }
//
//[bundles]
//room = ["room-runtime", "room-ktx"]
//
//
//2. siapkan build.gradle.kts (module :app) dan tambahkan dependensi serta plugins
//plugins:
//alias(libs.plugins.ksp)
//
//dependensi:
//    //icons
//    implementation(libs.compose.icons)
//    //Room
//    implementation(libs.bundles.room)
//    ksp(libs.room.compiler)
//    //ViewModel
//    implementation(libs.lifecycle.viewmodel.compose)
//    implementation(libs.lifecycle.runtime.compose)
//    // Navigasi
//    implementation(libs.navigation.compose)
//
//edit string.xml dan buat dimens.xml
//<resources>
//    <string name="app_name">Data Siswa</string>
//    <string name="entry_siswa">Tambah Siswa</string>
//    <string name="deskripsi_no_item">Tidak ada data Siswa. Tap + untuk menambah data</string>
//    <string name="nama">Nama Siswa*</string>
//    <string name="alamat">Alamat Siswa*</string>
//    <string name="telpon">Telpon Siswa*</string>
//    <string name="nama1">Nama Siswa  :</string>
//    <string name="alamat1">Alamat Siswa :</string>
//    <string name="telpon1">Telpon Siswa :</string>
//    <string name="required_field">* required fields</string>
//    <string name="btn_submit">Submit</string>
//    <string name="detail_siswa">Detail Siswa</string>
//    <string name="edit_siswa">Edit Siswa</string>
//    <string name="back">Back</string>
//    <string name="yes">Ya</string>
//    <string name="no">Tidak</string>
//    <string name="delete">Hapus</string>
//    <string name="update">Edit</string>
//    <string name="attention">Perhatian</string>
//    <string name="tanya">Apakah anda yakin menghapus ini ?</string>
//</resources>
//
//<resources>
//    <dimen name="padding_small">8dp</dimen>
//    <dimen name="padding_medium">16dp</dimen>
//    <dimen name="padding_large">20dp</dimen>
//    <dimen name="padding_extra_large">32dp</dimen>
//</resources>
//
//3. membuat lapisan data (package room)
//
//- buat model data (entity)
//hal pertama yang harus didefinisikan adalah data apa yang mau disimpan.
//buat data class dan beri anotasi @Entity. ini adalah "cetakan" untuk tabel didatabase.
//- buat package baru yaitu room
//- buat file: siswa
//
//import androidx.room.Entity
//import androidx.room.PrimaryKey
//
//@Entity(tableName = "tblSiswa") // Nama tabel di database
//data class Siswa(
//    @PrimaryKey(autoGenerate = true)
//    val id: Int = 0,
//    val nama: String,
//    val alamat: String,
//    val telpon: String
//)
//
//- buat DAO (data access object)
//setelah punya model data, perlu cara untuk berinteraksi dengan tabel (yaitu CRUD) inilah tugas DAO.
//didalam package room, buat file SiswaDao yang berisi
//
//import androidx.room.*
//import kotlinx.coroutines.flow.Flow // Penting untuk data real-time
//
//@Dao
//interface SiswaDao {
//    @Insert
//    suspend fun insertSiswa(siswa: Siswa)
//
//    @Update
//    suspend fun updateSiswa(siswa: Siswa)
//
//    @Delete
//    suspend fun deleteSiswa(siswa: Siswa)
//
//    @Query("SELECT * from tblSiswa WHERE id = :id")
//    fun getSiswa(id: Int): Flow<Siswa> // Flow agar UI update otomatis jika data berubah
//
//    @Query("SELECT * from tblSiswa ORDER BY nama ASC")
//    fun getAllSiswa(): Flow<List<Siswa>> // Flow untuk daftar siswa
//}
//
//- buat kelas database
//sekarang, satukan ENTITY dan DAO ke dalam 1 wadah database room.
//didalam package room, buat file DatabaseSiswa yang berisi
//
//import android.content.Context
//import androidx.room.Database
//import androidx.room.Room
//import androidx.room.RoomDatabase
//
//@Database(entities = [Siswa::class], version = 1, exportSchema = false)
//abstract class DatabaseSiswa : RoomDatabase() {
//
//    abstract fun siswaDao(): SiswaDao // Hubungkan ke DAO
//
//    companion object {
//        @Volatile
//        private var Instance: DatabaseSiswa? = null
//
//        fun getDatabase(context: Context): DatabaseSiswa {
//            // Singleton pattern: hanya buat satu instance database untuk seluruh aplikasi
//            return Instance ?: synchronized(this) {
//                Room.databaseBuilder(context, DatabaseSiswa::class.java, "siswa_database")
//                    .build()
//                    .also { Instance = it }
//            }
//        }
//    }
//}
//
//
//4. membuat lapisan repositori
//- buat Repository (perantara)
//repository adalah lapisan perantara antara database (DAO) dan viewmodel. tujuannya agar viewmodel tidak perlu tahu dari mana data berasal (bisa dari database lokal, bisa dari internet)
//- buat package baru: repository
//- buat file RepositorySiswa
//
//import com.example.a20230140082_roomdatabase.room.Siswa
//import com.example.a20230140082_roomdatabase.room.SiswaDao
//import kotlinx.coroutines.flow.Flow
//
//// Kelas ini hanya meneruskan perintah dari ViewModel ke DAO
//class OfflineRepositorySiswa(private val siswaDao: SiswaDao) : RepositorySiswa {
//    override fun getAllSiswaStream(): Flow<List<Siswa>> = siswaDao.getAllSiswa()
//    // ... fungsi lain seperti getSiswa, insert, delete, update
//}
//
//// Interface untuk fleksibilitas (best practice)
//interface RepositorySiswa {
//    fun getAllSiswaStream(): Flow<List<Siswa>>
//    // ...
//}
//
//- buat AppContainer (dependensi injection)
//bagaimana cara viewmodel mendapatkan repository dan repository mendapatkan DAO? jawabannya melalui dependensi injection, nah dalam project ini menggunakan cara manual yang sederhana dengan AppContainer.
//didalam package repository buat file AppContainer
//
//import android.content.Context
//import android.app.Application
//import com.example.a20230140082_roomdatabase.repository.*
//import com.example.a20230140082_roomdatabase.room.DatabaseSiswa
//
//// Wadah yang menyediakan semua dependensi
//interface AppContainer {
//    val repositorySiswa: RepositorySiswa
//}
//
//class ContainerDataApp(private val context: Context) : AppContainer {
//    override val repositorySiswa: RepositorySiswa by lazy {
//        OfflineRepositorySiswa(DatabaseSiswa.getDatabase(context).siswaDao())
//    }
//}
//
//class AplikasiSiswa : Application() {
//    lateinit var container: AppContainer
//
//    override fun onCreate() {
//        super.onCreate()
//        container = ContainerDataApp(this)
//    }
//}
//PENTING: jangan lupa daftarkan AplikasiSiswa di AndroidManifest.xml pada tag
//<application>: android:name=".repositori.AplikasiSiswa"
//
//6. membuat lapisan viewmodel
//viewmodel adalah otaknya UI. ia mengambil data dari repository dan menyiapkannya untuk ditampilkan oleh composable. ia juga menangani logikas bisnis (misalnya, apa yg terjadi saat tombol "simpan" diklik). buat package baru: viewmodel, kemudian
//- buat package provider dan didalamnya buat file penyediaViewModel
//tujuannya agar viewmodel bisa dibuat dengan repositori yang dibutuhkannya
//
//import androidx.lifecycle.ViewModelProvider
//import androidx.lifecycle.createSavedStateHandle
//import androidx.lifecycle.viewmodel.CreationExtras
//import androidx.lifecycle.viewmodel.initializer
//import androidx.lifecycle.viewmodel.viewModelFactory
//import com.example.a20230140082_roomdatabase.repositori.AplikasiSiswa
//import com.example.a20230140082_roomdatabase.viewmodel.DetailViewModel
//import com.example.a20230140082_roomdatabase.viewmodel.EditViewModel
//import com.example.a20230140082_roomdatabase.viewmodel.EntryViewModel
//import com.example.a20230140082_roomdatabase.viewmodel.HomeViewModel
//
//object PenyediaViewModel{
//    val Factory = viewModelFactory{
//        initializer {
//            HomeViewModel(aplikasiSiswa().container.repositoriSiswa)
//        }
//        initializer {
//            EntryViewModel(aplikasiSiswa().container.repositoriSiswa)
//        }
//        initializer {
//            DetailViewModel(
//                this.createSavedStateHandle(),
//                aplikasiSiswa().container.repositoriSiswa
//            )
//        }
//        initializer {
//            EditViewModel(
//                this.createSavedStateHandle(),
//                aplikasiSiswa().container.repositoriSiswa
//            )
//        }
//    }
//}
//
//fun CreationExtras.aplikasiSiswa(): AplikasiSiswa =
//    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiSiswa)
//
//- buat file untuk setiap halaman:
//
//1. HomeViewModel
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.a20230140082_roomdatabase.repositori.RepositoriSiswa
//import com.example.a20230140082_roomdatabase.room.Siswa
//import kotlinx.coroutines.flow.SharingStarted
//import kotlinx.coroutines.flow.StateFlow
//import kotlinx.coroutines.flow.filterNotNull
//import kotlinx.coroutines.flow.map
//import kotlinx.coroutines.flow.stateIn
//
//class HomeViewModel(private val repositoriSiswa: RepositoriSiswa): ViewModel() {
//    companion object {
//        private const val TIMEOUT_MILLIS = 5_000L
//    }
//
//    val homeUiState: StateFlow<HomeUiState> = repositoriSiswa.getAllSiswaStream().filterNotNull()
//        .map {HomeUiState(listSiswa = it.toList())}
//        .stateIn(scope = viewModelScope,
//            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
//            initialValue = HomeUiState())
//    data class HomeUiState(
//        val listSiswa: List<Siswa> = listOf()
//    )
//}
//
//2. entryviewmodel
//class EntryViewModel(private val repositoriSiswa: RepositoriSiswa): ViewModel() {
//    var uiStateSiswa by mutableStateOf(UIStateSiswa())
//
//    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean{
//        return with(uiState){
//            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
//        }
//    }
//
//    fun updateUiState(detailSiswa: DetailSiswa){
//        uiStateSiswa =
//            UIStateSiswa(detailSiswa = detailSiswa,
//                isEntryValid = validasiInput(detailSiswa))
//    }
//
//    suspend fun saveSiswa(){
//        if (validasiInput()){
//            repositoriSiswa.insertSiswa(uiStateSiswa.detailSiswa.toSiswa())
//        }
//    }
//}
//
///**
// * mewakili status UI saat ini
// */
//data class UIStateSiswa(
//    val detailSiswa: DetailSiswa = DetailSiswa(),
//    val isEntryValid: Boolean = false
//)
//
//data class DetailSiswa(
//    val id: Int = 0,
//    val nama: String = "",
//    val alamat: String = "",
//    val telpon: String = "",
//)
//
///**
// * Fungsi untuk mengkonversi data input ke data dalam tabel sesuai jenis datanya
// */
//fun DetailSiswa.toSiswa(): Siswa = Siswa(
//    id = id,
//    nama = nama,
//    alamat = alamat,
//    telpon = telpon
//)
//
//fun Siswa.toUiStateSiswa(isEntryValid: Boolean = false)
//        : UIStateSiswa = UIStateSiswa(
//    detailSiswa = this.toDetailSiswa(),
//    isEntryValid = isEntryValid
//)
//
//fun Siswa.toDetailSiswa(): DetailSiswa = DetailSiswa(
//    id = id,
//    nama = nama,
//    alamat = alamat,
//    telpon = telpon
//)
//
//3. detailviewmodel
//import androidx.lifecycle.SavedStateHandle
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.a20230140082_roomdatabase.repositori.RepositoriSiswa
//import com.example.a20230140082_roomdatabase.view.route.DestinasiDetailSiswa
//import kotlinx.coroutines.flow.SharingStarted
//import kotlinx.coroutines.flow.StateFlow
//import kotlinx.coroutines.flow.filterNotNull
//import kotlinx.coroutines.flow.map
//import kotlinx.coroutines.flow.stateIn
//
//class DetailViewModel (
//    savedStateHandle: SavedStateHandle,
//    private val repositoriSiswa: RepositoriSiswa
//) : ViewModel(){
//
//    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetailSiswa.itemIdArg])
//
//    val uiDetailState: StateFlow<DetailSiswaUiState> =
//        repositoriSiswa.getSiswaStream(idSiswa)
//            .filterNotNull()
//            .map {
//                DetailSiswaUiState(detailSiswa = it.toDetailSiswa())
//            }.stateIn(
//                scope = viewModelScope,
//                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
//                initialValue = DetailSiswaUiState()
//            )
//    suspend fun deleteSiswa(){
//        repositoriSiswa.deleteSiswa(uiDetailState.value.detailSiswa.toSiswa())
//    }
//
//    companion object {
//        private const val TIMEOUT_MILLIS = 5_000L
//    }
//}
//
///**
// * UI state for ItemDetailsScreen
// */
//data class DetailSiswaUiState(
//    val detailSiswa: DetailSiswa = DetailSiswa()
//)
//
//4. editviewmodel
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.setValue
//import androidx.lifecycle.SavedStateHandle
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.a20230140082_roomdatabase.repositori.RepositoriSiswa
//import com.example.a20230140082_roomdatabase.view.route.DestinasiDetailSiswa
//import kotlinx.coroutines.flow.filterNotNull
//import kotlinx.coroutines.flow.first
//import kotlinx.coroutines.launch
//
//class EditViewModel(
//    savedStateHandle: SavedStateHandle,
//    private val repositoriSiswa: RepositoriSiswa
//) : ViewModel() {
//
//    var uiStateSiswa by mutableStateOf(UIStateSiswa())
//        private set
//
//    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetailSiswa.itemIdArg])
//
//    init {
//        viewModelScope.launch {
//            uiStateSiswa = repositoriSiswa.getSiswaStream(idSiswa)
//                .filterNotNull()
//                .first()
//                .toUiStateSiswa(true)
//        }
//    }
//
//    fun updateUiState(detailSiswa: DetailSiswa) {
//        uiStateSiswa =
//            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
//    }
//
//    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
//        return with(uiState) {
//            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
//        }
//    }
//
//    suspend fun updateSiswa() {
//        if (validasiInput(uiStateSiswa.detailSiswa)) {
//            repositoriSiswa.updateSiswa(uiStateSiswa.detailSiswa.toSiswa())
//        }
//    }
//}
//
//setiap viewmodel ini menerima repositorisiswa di construktornya. tugas mereka adalah:
//- mengambil data dari repositori. contohnya :
//getAllSiswaStream()
//- menyimpan dalam sebuah stateflow dari sebuah UI state. contohnya :
//val homeUiState: StateFlow<HomeUiState>
//- Menyediakan fungsi untuk menyimpan, mengupdate, atau menghapus data. contohnya :
//saveSiswa(), updateUiState()
//
//7. membuat lapisan view
//buat package view, ini adalah lapisan yang diliat oleh user.
//- buat package route, didalamnya buat file:
//1. destinasinavigasi (yg mendefinisikan "kontak" untuk sebuah route
//
//interface DestinasiNavigasi {
//    /**
//     * nama unik untuk menentukan jalur untuk composable
//     */
//    val route: String
//
//    /**
//     * string resource id yang berisi judul yang akan ditampilkan di layar halaman
//     */
//    val titleRes: Int
//}
//
//2. destinasiHome
//import com.example.a20230140082_roomdatabase.R
//
//object DestinasiHome : DestinasiNavigasi {
//    override val route = "home"
//    override val titleRes = R.string.app_name
//}
//3. destinasiEntry
//import com.example.a20230140082_roomdatabase.R
//
//object DestinasiEntry : DestinasiNavigasi {
//    override val route = "item_entry"
//    override val titleRes = R.string.entry_siswa
//}
//4. destinasiDetailSiswa
//object DestinasiDetailSiswa : DestinasiNavigasi {
//    override val route = "detail_siswa"
//    override val titleRes = R.string.detail_siswa
//    const val itemIdArg = "idSiswa"
//    val routeWithArgs = "$route/{$itemIdArg}"
//}
//5. destinasiEditSiswa
//object DestinasiEditSiswa : DestinasiNavigasi {
//    override val route = "item_edit"
//    override val titleRes = R.string.edit_siswa
//    const val itemIdArg = "idSiswa"
//    val routeWithArgs = "$route/{$itemIdArg}"
//}
//masing2 adalah object yang mengimplementasikan destinasinavigasi dan berisi detail rute spesifik
//- buat package uicontroller dan didalamnya berisi file PetaNavigasi
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.navigation.NavHostController
//import androidx.navigation.NavType
//import androidx.navigation.compose.NavHost
//import androidx.navigation.compose.composable
//import androidx.navigation.compose.rememberNavController
//import androidx.navigation.navArgument
//import com.example.belajarucp2.view.DetailPenontonScreen
//import com.example.belajarucp2.view.EditSiswaScreen
//import com.example.belajarucp2.view.EntrySiswaScreen
//import com.example.belajarucp2.view.HomeScreen
//import com.example.belajarucp2.view.route.DestinasiDetailPenonton
//import com.example.belajarucp2.view.route.DestinasiDetailPenonton.itemIdArg
//import com.example.belajarucp2.view.route.DestinasiEditPenonton
//import com.example.belajarucp2.view.route.DestinasiEntry
//import com.example.belajarucp2.view.route.DestinasiHome
//
//
//@Composable
//fun SiswaApp(navController: NavHostController= rememberNavController(), modifier: Modifier){
//    HostNavigasi(navController = navController)
//}
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun HostNavigasi(
//    navController: NavHostController,
//    modifier: Modifier = Modifier
//){
//    NavHost(navController=navController, startDestination = DestinasiHome.route, modifier = Modifier)
//    {
//        composable(DestinasiHome.route){
//            HomeScreen(
//                navigateToItemEntry = {navController.navigate(DestinasiEntry.route)},
//                navigateToItemUpdate = {
//                    navController.navigate("${DestinasiDetailPenonton.route}/${it}")
//                }
//            )
//        }
//        composable(DestinasiEntry.route){
//            EntrySiswaScreen(navigateBack = { navController.popBackStack()})
//        }
//
//        composable(route = DestinasiDetailPenonton.routeWithArgs,
//            arguments = listOf(navArgument(itemIdArg) {
//                type = NavType.IntType
//            })
//        ){
//            DetailPenontonScreen(
//                navigateToEditItem = { navController.navigate("${DestinasiEditPenonton.route}/$it") },
//                navigateBack = { navController.navigateUp() })
//        }
//        composable(route = DestinasiEditPenonton.routeWithArgs, arguments = listOf(navArgument(itemIdArg) {
//            type = NavType.IntType
//        })){
//            EditSiswaScreen(
//                navigateBack = {navController.popBackStack()},
//                onNavigateUp = {navController.navigateUp()})
//        }
//    }
//}
//
//- buat halaman UI
//buat file untuk setiap halaman:
//1. halamanHome
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Add
//import androidx.compose.material.icons.filled.Phone
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.FloatingActionButton
//import androidx.compose.material3.Icon
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBarDefaults
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.input.nestedscroll.nestedScroll
//import androidx.compose.ui.res.dimensionResource
//import androidx.compose.ui.res.stringResource
//import androidx.compose.ui.text.style.TextAlign
//import androidx.compose.ui.unit.dp
//import androidx.lifecycle.viewmodel.compose.viewModel
//import com.example.a20230140082_roomdatabase.room.Siswa
//import com.example.a20230140082_roomdatabase.viewmodel.HomeViewModel
//import com.example.a20230140082_roomdatabase.viewmodel.provider.PenyediaViewModel
//import com.example.a20230140082_roomdatabase.R
//import com.example.a20230140082_roomdatabase.view.route.DestinasiHome
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun HomeScreen(
//    navigateToItemEntry: () -> Unit,
//    navigateToItemUpdate: (Int) -> Unit,
//    modifier: Modifier = Modifier,
//    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
//){
//    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
//
//    Scaffold(
//        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
//        topBar = {
//            SiswaTopAppBar(
//                title = stringResource(DestinasiHome.titleRes),
//                canNavigateBack = false,
//                scrollBehavior = scrollBehavior
//            )
//        },
//        floatingActionButton = {
//            FloatingActionButton(
//                onClick = navigateToItemEntry,
//                shape = MaterialTheme.shapes.medium,
//                modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_large))
//            ) {
//                Icon(
//                    imageVector = Icons.Default.Add,
//                    contentDescription = stringResource(R.string.entry_siswa)
//                )
//            }
//        },
//    ){
//            innerPadding ->
//        val uiStateSiswa by viewModel.homeUiState.collectAsState()
//        BodyHome(
//            itemSiswa = uiStateSiswa.listSiswa,
//            onSiswaClick = navigateToItemUpdate,
//
//            modifier = Modifier
//                .padding(innerPadding)
//                .fillMaxSize()
//        )
//    }
//}
//
//@Composable
//fun BodyHome(
//    itemSiswa: List<Siswa>,
//    onSiswaClick: (Int) -> Unit,
//    modifier: Modifier=Modifier){
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = modifier
//    ){
//        if (itemSiswa.isEmpty()) {
//            Text(
//                text = stringResource(R.string.deskripsi_no_item),
//                textAlign = TextAlign.Center,
//                style = MaterialTheme.typography.titleLarge
//            )
//        } else {
//            ListSiswa(
//                itemSiswa = itemSiswa,
//                onSiswaClick = {onSiswaClick(it.id)},
//                modifier = Modifier.padding(horizontal = dimensionResource(id = R.dimen.padding_small))
//            )
//        }
//    }
//}
//
//@Composable
//fun ListSiswa(
//    itemSiswa : List<Siswa>,
//    onSiswaClick : (Siswa) -> Unit,
//    modifier: Modifier=Modifier
//){
//    LazyColumn(modifier = Modifier){
//        items(items = itemSiswa, key = {it.id}){
//                person ->  DataSiswa(
//            siswa = person,
//            modifier = Modifier
//                .padding(dimensionResource(id = R.dimen.padding_small))
//                .clickable { onSiswaClick(person) })
//        }
//    }
//}
//
//@Composable
//fun DataSiswa(
//    siswa: Siswa,
//    modifier: Modifier = Modifier
//){
//    Card(
//        modifier = modifier,
//        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
//    ){
//        Column(
//            modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_large)),
//            verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_small))
//        ){
//            Row(
//                modifier = Modifier.fillMaxWidth()
//            ){
//                Text(
//                    text = siswa.nama,
//                    style = MaterialTheme.typography.titleLarge,
//                )
//                Spacer(Modifier.weight(1f))
//                Icon(
//                    imageVector = Icons.Default.Phone ,
//                    contentDescription = null,
//                )
//                Text(
//                    text = siswa.telpon,
//                    style = MaterialTheme.typography.titleMedium
//                )
//            }
//            Text(
//                text = siswa.alamat,
//                style = MaterialTheme.typography.titleMedium
//            )
//        }
//    }
//}
//
//2. halamanEntry
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.Button
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.HorizontalDivider
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBarDefaults
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.rememberCoroutineScope
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.input.nestedscroll.nestedScroll
//import androidx.compose.ui.res.dimensionResource
//import androidx.compose.ui.res.stringResource
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.lifecycle.viewmodel.compose.viewModel
//import com.example.a20230140082_roomdatabase.R
//import com.example.a20230140082_roomdatabase.view.route.DestinasiEntry
//import com.example.a20230140082_roomdatabase.viewmodel.DetailSiswa
//import com.example.a20230140082_roomdatabase.viewmodel.EntryViewModel
//import com.example.a20230140082_roomdatabase.viewmodel.UIStateSiswa
//import com.example.a20230140082_roomdatabase.viewmodel.provider.PenyediaViewModel
//
//import kotlinx.coroutines.launch
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun EntrySiswaScreen(
//    navigateBack: () -> Unit,
//    modifier: Modifier = Modifier,
//    viewModel: EntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
//) {
//    val coroutineScope = rememberCoroutineScope()
//    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
//    Scaffold (
//        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
//        topBar = {
//            SiswaTopAppBar(
//                title = stringResource(DestinasiEntry.titleRes),
//                canNavigateBack = true,
//                navigateUp = navigateBack,
//                scrollBehavior = scrollBehavior
//            )
//        }) { innerPadding ->
//        EntrySiswaBody(
//            uiStateSiswa = viewModel.uiStateSiswa,
//            onSiswaValueChange = viewModel::updateUiState,
//            onSaveClick = {
//                coroutineScope.launch {
//                    viewModel.saveSiswa()
//                    navigateBack()
//                }
//            },
//            modifier = Modifier
//                .padding(innerPadding)
//                .verticalScroll(rememberScrollState())
//                .fillMaxWidth()
//        )
//    }
//}
//
//@Composable
//fun EntrySiswaBody(
//    uiStateSiswa: UIStateSiswa,
//    onSiswaValueChange: (DetailSiswa) -> Unit,
//    onSaveClick: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//    Column(
//        verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_large)),
//        modifier = modifier.padding(dimensionResource(id = R.dimen.padding_medium))
//    ) {
//        FormInputSiswa(
//            detailSiswa = uiStateSiswa.detailSiswa,
//            onValueChange = onSiswaValueChange,
//            modifier = Modifier.fillMaxWidth()
//        )
//        Button(
//            onClick = onSaveClick,
//            enabled = uiStateSiswa.isEntryValid,
//            shape = MaterialTheme.shapes.small,
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text(stringResource(R.string.btn_submit))
//        }
//    }
//}
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun FormInputSiswa(
//    detailSiswa: DetailSiswa,
//    modifier: Modifier = Modifier,
//    onValueChange: (DetailSiswa) -> Unit = {},
//    enabled: Boolean = true
//){
//    Column(
//        modifier = modifier,
//        verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_medium))
//    ){
//        OutlinedTextField(
//            value = detailSiswa.nama,
//            onValueChange = {onValueChange(detailSiswa.copy(nama=it)) },
//            label = { Text(stringResource(R.string.nama)) },
//            modifier = Modifier.fillMaxWidth(),
//            enabled = enabled,
//            singleLine = true
//        )
//        OutlinedTextField(
//            value = detailSiswa.alamat,
//            onValueChange = {onValueChange(detailSiswa.copy(alamat=it))},
//            label = { Text(stringResource(R.string.alamat)) },
//            modifier = Modifier.fillMaxWidth(),
//            enabled = enabled,
//            singleLine = true
//        )
//        OutlinedTextField(
//            value = detailSiswa.telpon,
//            onValueChange = {onValueChange(detailSiswa.copy(telpon = it))},
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//            label = { Text(text = stringResource(R.string.telpon)) },
//            modifier = Modifier.fillMaxWidth(),
//            enabled = enabled,
//            singleLine = true
//        )
//
//        if (enabled) {
//            Text(
//                text = stringResource(R.string.required_field),
//                modifier = Modifier.padding(start = dimensionResource(id = R.dimen.padding_medium))
//            )
//        }
//        HorizontalDivider(
//            modifier = Modifier.padding(bottom = dimensionResource(R.dimen.padding_medium)),
//            thickness = dimensionResource(R.dimen.padding_small),
//            color = Color.Blue
//        )
//    }
//}
//
//3. halamanDetailSiswa
//import androidx.annotation.StringRes
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Edit
//import androidx.compose.material3.AlertDialog
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.FloatingActionButton
//import androidx.compose.material3.Icon
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.OutlinedButton
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextButton
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.rememberCoroutineScope
//import androidx.compose.runtime.saveable.rememberSaveable
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.res.dimensionResource
//import androidx.compose.ui.res.stringResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.lifecycle.viewmodel.compose.viewModel
//import com.example.a20230140082_roomdatabase.R
//import com.example.a20230140082_roomdatabase.room.Siswa
//import com.example.a20230140082_roomdatabase.view.route.DestinasiDetailSiswa
//import com.example.a20230140082_roomdatabase.viewmodel.DetailSiswaUiState
//import com.example.a20230140082_roomdatabase.viewmodel.DetailViewModel
//import com.example.a20230140082_roomdatabase.viewmodel.provider.PenyediaViewModel
//import com.example.a20230140082_roomdatabase.viewmodel.toSiswa
//import kotlinx.coroutines.launch
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun DetailSiswaScreen(
//    navigateToEditItem: (Int) -> Unit,
//    navigateBack: () -> Unit,
//    modifier: Modifier = Modifier,
//    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
//) {
//    Scaffold(
//        topBar = {
//            SiswaTopAppBar(
//                title = stringResource(DestinasiDetailSiswa.titleRes),
//                canNavigateBack = true,
//                navigateUp = navigateBack
//            )
//        },
//        floatingActionButton = {
//            val uiState = viewModel.uiDetailState.collectAsState()
//            FloatingActionButton(
//                onClick = {navigateToEditItem(uiState.value.detailSiswa.id) },
//                shape = MaterialTheme.shapes.medium,
//                modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_large))
//
//            ) {
//                Icon(
//                    imageVector = Icons.Default.Edit,
//                    contentDescription = stringResource(R.string.update),
//                )
//            }
//        }, modifier = modifier
//    ) { innerPadding ->
//        val uiState = viewModel.uiDetailState.collectAsState()
//        val coroutineScope = rememberCoroutineScope()
//        BodyDetailDataSiswa(
//            detailSiswaUiState = uiState.value,
//            onDelete = { coroutineScope.launch {
//                viewModel.deleteSiswa()
//                navigateBack()
//            }},
//            modifier = Modifier
//                .padding(innerPadding)
//                .verticalScroll(rememberScrollState())
//        )
//    }
//}
//
//@Composable
//private fun BodyDetailDataSiswa(
//    detailSiswaUiState: DetailSiswaUiState,
//    onDelete: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//    Column(
//        modifier = modifier.padding(dimensionResource(id = R.dimen.padding_medium)),
//        verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_medium))
//    ) {
//        var deleteConfirmationRequired by rememberSaveable { mutableStateOf(false) }
//
//        DetailDataSiswa(
//            siswa = detailSiswaUiState.detailSiswa.toSiswa(),
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        OutlinedButton(
//            onClick = { deleteConfirmationRequired = true },
//            shape = MaterialTheme.shapes.small,
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text(stringResource(R.string.delete))
//        }
//        if (deleteConfirmationRequired) {
//            DeleteConfirmationDialog(
//                onDeleteConfirm = {
//                    deleteConfirmationRequired = false
//                    onDelete()
//                },
//                onDeleteCancel = { deleteConfirmationRequired = false },
//                modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_medium))
//            )
//        }
//    }
//}
//
//@Composable
//fun DetailDataSiswa(
//    siswa: Siswa, modifier: Modifier = Modifier
//) {
//    Card(
//        modifier = modifier, colors = CardDefaults.cardColors(
//            containerColor = MaterialTheme.colorScheme.primaryContainer,
//            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
//        )
//    ) {
//        Column(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(dimensionResource(id = R.dimen.padding_medium)),
//            verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_medium))
//        ) {
//            BarisDetailData(
//                labelResID = R.string.nama1,
//                itemDetail = siswa.nama,
//                modifier = Modifier.padding(
//                    horizontal = dimensionResource(
//                        id = R.dimen
//                            .padding_medium
//                    )
//                )
//            )
//            BarisDetailData(
//                labelResID = R.string.alamat1,
//                itemDetail = siswa.alamat,
//                modifier = Modifier.padding(
//                    horizontal = dimensionResource(
//                        id = R.dimen
//                            .padding_medium
//                    )
//                )
//            )
//            BarisDetailData(
//                labelResID = R.string.telpon1,
//                itemDetail = siswa.telpon,
//                modifier = Modifier.padding(
//                    horizontal = dimensionResource(
//                        id = R.dimen
//                            .padding_medium
//                    )
//                )
//            )
//        }
//
//    }
//}
//
//@Composable
//private fun BarisDetailData(
//    @StringRes labelResID: Int, itemDetail: String, modifier: Modifier = Modifier
//) {
//    Row(modifier = modifier) {
//        Text(stringResource(labelResID))
//        Spacer(modifier = Modifier.weight(1f))
//        Text(text = itemDetail, fontWeight = FontWeight.Bold)
//    }
//}
//
//@Composable
//private fun DeleteConfirmationDialog(
//    onDeleteConfirm: () -> Unit,
//    onDeleteCancel: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//    AlertDialog(onDismissRequest = { /* Do nothing */ },
//        title = { Text(stringResource(R.string.attention)) },
//        text = { Text(stringResource(R.string.tanya)) },
//        modifier = modifier,
//        dismissButton = {
//            TextButton(onClick = onDeleteCancel) {
//                Text(stringResource(R.string.no))
//            }
//        },
//        confirmButton = {
//            TextButton(onClick = onDeleteConfirm) {
//                Text(stringResource(R.string.yes))
//            }
//        })
//}
//
//4. editSiswaScreen
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.Scaffold
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.rememberCoroutineScope
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.res.stringResource
//import androidx.lifecycle.viewmodel.compose.viewModel
//import com.example.a20230140082_roomdatabase.view.route.DestinasiEditSiswa
//import com.example.a20230140082_roomdatabase.viewmodel.EditViewModel
//import com.example.a20230140082_roomdatabase.viewmodel.provider.PenyediaViewModel
//import kotlinx.coroutines.launch
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun EditSiswaScreen(
//    navigateBack: () -> Unit,
//    onNavigateUp: () -> Unit,
//    modifier: Modifier = Modifier,
//    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
//) {
//    Scaffold(
//        topBar = {
//            SiswaTopAppBar(
//                title = stringResource(DestinasiEditSiswa.titleRes),
//                canNavigateBack = true,
//                navigateUp = onNavigateUp
//            )
//        },
//        modifier = modifier
//    ) { innerPadding ->
//        val coroutineScope = rememberCoroutineScope()
//        EntrySiswaBody(
//            uiStateSiswa = viewModel.uiStateSiswa,
//            onSiswaValueChange = viewModel::updateUiState,
//            onSaveClick = {
//                coroutineScope.launch {
//                    viewModel.updateSiswa()
//                    navigateBack()
//                }
//            },
//            modifier = Modifier.padding(innerPadding)
//        )
//    }
//}
//
//5. appBar (untuk composable topappbar yang bisa dipakai berulang)
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.automirrored.filled.ArrowBack
//import androidx.compose.material3.CenterAlignedTopAppBar
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBarScrollBehavior
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.res.stringResource
//import com.example.a20230140082_roomdatabase.R
//
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun SiswaTopAppBar(
//    title: String,
//    canNavigateBack: Boolean,
//    modifier: Modifier = Modifier,
//    scrollBehavior: TopAppBarScrollBehavior? = null,
//    navigateUp: () -> Unit = {}
//) {
//    CenterAlignedTopAppBar(title = { Text(title) },
//        modifier = modifier,
//        scrollBehavior = scrollBehavior,
//        navigationIcon = {
//            if (canNavigateBack) {
//                IconButton(onClick = navigateUp) {
//                    Icon(
//                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
//                        contentDescription = stringResource(R.string.back)
//                    )
//                }
//            }
//        })
//}
//setiap file ini berisi @Composable yang tugasnya menampilkan UI. ia menerima viewmodel sebagai paramater "viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)" dan mengambil UI state dari viewmodel untuk ditampilkan
//
//8. panggil SiswaApp di mainActivity
//Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    SiswaApp(
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }