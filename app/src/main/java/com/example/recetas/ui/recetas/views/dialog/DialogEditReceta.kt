package com.example.recetas.ui.recetas.views.dialog

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.recetas.R
import com.example.recetas.databinding.DialogRecetaBinding
import com.example.recetas.domain.models.ArgumentsReceta
import com.example.recetas.domain.models.Receta

class DialogEditReceta(
    val recetaToUpdate: Receta,
    val onUpdateRecetaDialog: (Receta) -> Unit
) : DialogFragment() {

    val ARGUMENT_NAME: String = ArgumentsReceta.ARGUMENT_NAME
    val ARGUMENT_CATEGORY: String = ArgumentsReceta.ARGUMENT_CATEGORY
    val ARGUMENT_TIME: String = ArgumentsReceta.ARGUMENT_TIME
    val ARGUMENT_DIFFICULTY: String = ArgumentsReceta.ARGUMENT_DIFFICULTY
    val ARGUMENT_IMAGE: String = ArgumentsReceta.ARGUMENT_IMAGE

    init {
        val args = Bundle().apply {
            putString(ARGUMENT_NAME, recetaToUpdate.name)
            putString(ARGUMENT_CATEGORY, recetaToUpdate.category)
            putString(ARGUMENT_TIME, recetaToUpdate.time)
            putString(ARGUMENT_DIFFICULTY, recetaToUpdate.difficulty)
            putString(ARGUMENT_IMAGE, recetaToUpdate.image)
        }
        this.arguments = args
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = requireActivity().layoutInflater

        val viewDialogEditReceta = inflater.inflate(R.layout.dialog_receta, null)

        setValuesIntoDialog(viewDialogEditReceta, arguments)

        builder.setView(viewDialogEditReceta)
            .setPositiveButton("Aceptar") { dialog, _ ->
                val updateReceta = recoverDataLayout(viewDialogEditReceta)

                if (
                    updateReceta.name.isNullOrEmpty() ||
                    updateReceta.category.isNullOrEmpty() ||
                    updateReceta.time.isNullOrEmpty() ||
                    updateReceta.difficulty.isNullOrEmpty()
                ) {
                    Toast.makeText(
                        requireContext(),
                        "Algún campo está vacío",
                        Toast.LENGTH_LONG
                    ).show()
                    dialog.cancel()
                } else {
                    onUpdateRecetaDialog(updateReceta)
                }
            }
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog.cancel()
            }

        return builder.create()
    }

    private fun setValuesIntoDialog(viewDialogEditReceta: View, arguments: Bundle?) {
        val binding = DialogRecetaBinding.bind(viewDialogEditReceta)
        if (arguments != null) {
            binding.etName.setText(arguments.getString(ARGUMENT_NAME))
            binding.etCategory.setText(arguments.getString(ARGUMENT_CATEGORY))
            binding.etTime.setText(arguments.getString(ARGUMENT_TIME))
            binding.etDifficulty.setText(arguments.getString(ARGUMENT_DIFFICULTY))
            binding.etImage.setText(arguments.getString(ARGUMENT_IMAGE))
        }
    }

    private fun recoverDataLayout(view: View): Receta {
        val binding = DialogRecetaBinding.bind(view)
        val imageUrl = binding.etImage.text.toString().ifEmpty { recetaToUpdate.image }
        return Receta(
            binding.etName.text.toString(),
            binding.etCategory.text.toString(),
            binding.etTime.text.toString(),
            binding.etDifficulty.text.toString(),
            imageUrl
        )
    }
}