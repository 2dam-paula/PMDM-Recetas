package com.example.recetas.ui.recetas.views.dialog

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment

class DialogDeleteReceta (
    val position : Int,
    val name: String,
    val onDeleteRecetaDialog: (Int) -> Unit
) : DialogFragment(){

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())

        builder
            .setMessage("¿Quieres borrar el postre $name?")
            .setPositiveButton("SI"){dialog, id -> onDeleteRecetaDialog(position)}
            .setNegativeButton("No"){dialog, id -> dialog.dismiss()}

        return builder.create()
    }
}