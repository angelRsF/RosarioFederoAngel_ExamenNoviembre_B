package com.example.rosariofederoangel_examennoviembre_b

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.rosariofederoangel_examennoviembre_b.databinding.FragmentoABinding

class FragmentA: Fragment() {
    private var _binding: FragmentoABinding? = null
    // Variable privada opcional para el binding. Se usa un wrapper seguro para evitar fugas de memoria.
    private lateinit var nombres: Array<String>

    private val binding get() = _binding!!
    // Acceso seguro al binding. Solo será válido entre
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentoABinding.inflate(inflater, container, false)
        // Infla el layout del fragment utilizando viewBinding.

        return binding.root
        // Devuelve la vista raíz para que se muestre en la pantalla.
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        //nombres = requireContext().resources.getStringArray(R.array.equipos_array)
        // Carga desde resources el array de nombres de equipos.

        val adapter = AdaptadorPersonalizado(
            requireContext(),
            R.layout.fila_personalizada,
            nombres
        )
        // Crea un adaptador personalizado que mostrará cada fila con imagen y texto.

        binding.lista.adapter = adapter
        // Asigna el adaptador a la ListView.

        binding.lista.onItemClickListener
    }

    private inner class AdaptadorPersonalizado(
        context: Context,
        private val resource: Int,
        private val objects: Array<String>
    ): ArrayAdapter<String>(context,0,objects){
        private fun crearFilaPersonalizada(
            position: Int,
            convertView: View?,
            parent: ViewGroup
        ): View {
            // Crea un objeto LayoutInflater para inflar la vista personalizada desde un diseño XML
            val layoutInflater = LayoutInflater.from(context)

            //Declaro una vista de mi fila, y la preparo para inflarla con datos
            // Los parametros son: XML descriptivo
            // Vista padre
            // Booleano que indica si se debe ceñir a las características del padre
            val rowView = convertView ?: layoutInflater.inflate(resource, parent, false)
            //Fijamos nombre equipo
            rowView.findViewById<TextView>(R.id.tvNombreEquipo).text=nombres[position]
            // Coloca la imagen del equipo.
            return rowView

        }
    }
//    private fun crearFilaPersonalizada(
//        position: Int,
//        convertView: View?,
//        parent: ViewGroup
//    ): View {
//        // Crea un objeto LayoutInflater para inflar la vista personalizada desde un diseño XML
//        val layoutInflater = LayoutInflater.from(context)
//
//        //Declaro una vista de mi fila, y la preparo para inflarla con datos
//        // Los parametros son: XML descriptivo
//        // Vista padre
//        // Booleano que indica si se debe ceñir a las características del padre
//        val rowView = convertView ?: layoutInflater.inflate(resource, parent, false)
//        //Fijamos nombre equipo
//        rowView.findViewById<TextView>(R.id.tvNombreEquipo).text=equipos[position]
//        // Coloca la imagen del equipo.
//        rowView.findViewById<ImageView>(R.id.imageView2).setImageResource(imagenes[position])
//
//
//        return rowView
//    }
}

