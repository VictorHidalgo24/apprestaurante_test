package com.example.restauranteapptest

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.restauranteapptest.databinding.ActivityMainBinding
import com.example.restauranteapptest.model.CuentaMesa
import com.example.restauranteapptest.model.ItemMenu
import com.example.restauranteapptest.model.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val formatoPesos = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"))

    private val pastelDeChoclo = ItemMenu("Pastel de Choclo", 12000)
    private val cazuela = ItemMenu("Cazuela", 10000)

    private val itemPastel = ItemMesa(pastelDeChoclo, 0)
    private val itemCazuela = ItemMesa(cazuela, 0)

    private val cuentaMesa = CuentaMesa(1)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // agregar los items a la cuenta de la mesa
        cuentaMesa.agregarItem(itemPastel)
        cuentaMesa.agregarItem(itemCazuela)

        // mostrar los precios de cada plato
        binding.textViewPrecioPastelChoclo.text = "Precio: " + formatoPesos.format(pastelDeChoclo.precio)
        binding.textViewPrecioCazuela.text = "Precio: " + formatoPesos.format(cazuela.precio)

        // TextChanged para la cantidad de Pastel de Choclo
        binding.editTextCantidadPastelChoclo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                itemPastel.cantidad = cantidad
                actualizarTotales()
            }
        })

        // evento TextChanged para la cantidad de Cazuela
        binding.editTextCantidadCazuela.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                itemCazuela.cantidad = cantidad
                actualizarTotales()
            }
        })

        // evento CheckedChange para el switch de propina
        binding.switchPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            if (isChecked) {
                binding.textViewEtiquetaPropina.visibility = View.VISIBLE
                binding.textViewPropina.visibility = View.VISIBLE
            } else {
                binding.textViewEtiquetaPropina.visibility = View.INVISIBLE
                binding.textViewPropina.visibility = View.INVISIBLE
            }
            actualizarTotales()
        }

        // mostrar los valores iniciales en pantalla
        actualizarTotales()
    }

    // funcion que actualiza todos los montos en la pantala
    private fun actualizarTotales() {
        // subtotales de cada plato
        binding.textViewSubtotalPastelChoclo.text = "Subtotal: " + formatoPesos.format(itemPastel.calcularSubtotal())
        binding.textViewSubtotalCazuela.text = "Subtotal: " + formatoPesos.format(itemCazuela.calcularSubtotal())

        // total sin propina
        binding.textViewTotalSinPropina.text = formatoPesos.format(cuentaMesa.calcularTotalSinPropina())

        // propina
        binding.textViewPropina.text = formatoPesos.format(cuentaMesa.calcularPropina())

        // total final con o sin propina
        binding.textViewTotalFinal.text = formatoPesos.format(cuentaMesa.calcularTotalConPropina())
    }
}
