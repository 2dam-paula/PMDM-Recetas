package com.example.recetas.ui.recetas.views.dialog

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.recetas.R
import com.example.recetas.databinding.DialogRecetaBinding
import com.example.recetas.domain.models.Receta

class DialogNewReceta(
    val onNewRecetaDialog: (Receta) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = requireActivity().layoutInflater

        val viewDialogNewReceta = inflater.inflate(R.layout.dialog_receta, null)

        builder.setView(viewDialogNewReceta)
            .setTitle("Nueva receta")
            .setPositiveButton("Aceptar") { dialog, _ ->
                val newReceta = recoverDataLayout(viewDialogNewReceta)

                if (
                    newReceta.name.isNullOrEmpty() ||
                    newReceta.category.isNullOrEmpty() ||
                    newReceta.time.isNullOrEmpty() ||
                    newReceta.difficulty.isNullOrEmpty()
                ) {
                    Toast.makeText(
                        requireContext(),
                        "Algún campo está vacío",
                        Toast.LENGTH_LONG
                    ).show()
                    dialog.cancel()
                } else {
                    onNewRecetaDialog(newReceta)
                }
            }
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog.cancel()
            }

        return builder.create()
    }

    private fun recoverDataLayout(view: View): Receta {
        val binding = DialogRecetaBinding.bind(view)
        return Receta(
            binding.etName.text.toString().trim(),
            binding.etCategory.text.toString().trim(),
            binding.etTime.text.toString().trim(),
            binding.etDifficulty.text.toString().trim(),
            binding.etImage.text.toString().trim()
        )
    }
}