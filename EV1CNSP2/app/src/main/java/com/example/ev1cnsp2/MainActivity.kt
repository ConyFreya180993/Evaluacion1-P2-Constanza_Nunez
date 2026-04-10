package com.example.ev1cnsp2

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
// Estas dos líneas son vitales para conectar con tu lógica:
import model.CuentaMesa
import model.ItemMenu
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Instanciamos la lógica
    private val cuentaMesa = CuentaMesa()
    private val platoPastel = ItemMenu("Pastel de Choclo", 12000)
    private val platoCazuela = ItemMenu("Cazuela", 10000)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Vincular componentes
        val edtPastel = findViewById<EditText>(R.id.edtCantidadPastel)
        val edtCazuela = findViewById<EditText>(R.id.edtCantidadCazuela)
        val swPropina = findViewById<Switch>(R.id.swPropina)
        val txtSubtotalPastel = findViewById<TextView>(R.id.txtSubtotalPastel)
        val txtSubtotalCazuela = findViewById<TextView>(R.id.txtSubtotalCazuela)
        val txtComida = findViewById<TextView>(R.id.txtComida)
        val txtPropina = findViewById<TextView>(R.id.txtPropina)
        val txtTotal = findViewById<TextView>(R.id.txtTotal)

        val formatoChile = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

        // 2. Función interna para actualizar todo
        fun actualizarInterfaz() {
            val cantP = edtPastel.text.toString().toIntOrNull() ?: 0
            val cantC = edtCazuela.text.toString().toIntOrNull() ?: 0

            cuentaMesa.agregarItem(platoPastel, cantP)
            cuentaMesa.agregarItem(platoCazuela, cantC)
            cuentaMesa.aceptaPropina = swPropina.isChecked

            txtSubtotalPastel.text = "Subtotal: ${formatoChile.format(cantP * platoPastel.precio)}"
            txtSubtotalCazuela.text = "Subtotal: ${formatoChile.format(cantC * platoCazuela.precio)}"
            txtComida.text = "Comida: ${formatoChile.format(cuentaMesa.calcularTotalSinPropina())}"
            txtPropina.text = "Propina: ${formatoChile.format(cuentaMesa.calcularPropina())}"
            txtTotal.text = "TOTAL: ${formatoChile.format(cuentaMesa.calcularTotalConPropina())}"
        }

        // 3. Sensor para los cuadros de texto
        val watcher = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { actualizarInterfaz() }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        }

        edtPastel.addTextChangedListener(watcher)
        edtCazuela.addTextChangedListener(watcher)

        // 4. Sensor para el switch de propina
        swPropina.setOnCheckedChangeListener { _, _ -> actualizarInterfaz() }
    }
}

//Este es el archivo definitivo

