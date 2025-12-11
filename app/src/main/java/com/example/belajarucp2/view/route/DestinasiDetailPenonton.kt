package com.example.belajarucp2.view.route
//route untuk halaman detail dengan parameter ID
import com.example.belajarucp2.R

object DestinasiDetailPenonton : DestinasiNavigasi {
    override val route = "detail_penonton"
    override val titleRes = R.string.detail_penonton
    const val itemIdArg = "idPenonton"
    val routeWithArgs = "$route/{$itemIdArg}"
}