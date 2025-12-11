package com.example.belajarucp2.view.route
//route untuk halaman edit dengan parameter ID
import com.example.belajarucp2.R

object DestinasiEditPenonton : DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes = R.string.edit_penonton
    const val itemIdArg = "idPenonton"
    val routeWithArgs = "$route/{$itemIdArg}"
}