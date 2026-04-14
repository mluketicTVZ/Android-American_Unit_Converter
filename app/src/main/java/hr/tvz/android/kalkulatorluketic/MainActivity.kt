package hr.tvz.android.kalkulatorluketic

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import hr.tvz.android.kalkulatorluketic.databinding.ActivityMainBinding
import androidx.core.graphics.toColorInt

object ConversionRates {
    const val INCH_TO_CM = 2.54
    const val POUND_TO_KG = 0.45359237
    const val FEET_TO_M = 0.3048
    const val GALLON_TO_L = 3.7854
    const val TEMP9 = 9.0
    const val TEMP5 = 5.0
    const val TEMP32 = 32
    const val DEF = 0.0
}
class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        //https://en.wikipedia.org/wiki/United_States_customary_units
        binding.editTextNumberDecimal1.addTextChangedListener { text ->
            if (binding.editTextNumberDecimal1.hasFocus()) {
                val input = text.toString().toDoubleOrNull()

                if (input != null) {
                    val selectedText = binding.spinner.selectedItem.toString()

                    val result = when (selectedText) {
                        getString(R.string.conv_inch_cm) -> input * ConversionRates.INCH_TO_CM
                        getString(R.string.conv_lb_kg) -> input * ConversionRates.POUND_TO_KG
                        getString(R.string.conv_ft_m) -> input * ConversionRates.FEET_TO_M
                        getString(R.string.conv_f_c) -> (input - ConversionRates.TEMP32) * (ConversionRates.TEMP5 / ConversionRates.TEMP9)
                        getString(R.string.conv_gal_l) -> input * ConversionRates.GALLON_TO_L
                        else -> ConversionRates.DEF
                    }

                    binding.editTextNumberDecimal2.setText(result.toString())

                } else {
                    binding.editTextNumberDecimal2.text.clear()
                }
            }
        }

        binding.editTextNumberDecimal2.addTextChangedListener { text ->
            if (binding.editTextNumberDecimal2.hasFocus()) {
                val input = text.toString().toDoubleOrNull()

                if (input != null) {
                    val selectedText = binding.spinner.selectedItem.toString()

                    val result = when (selectedText) {
                        getString(R.string.conv_inch_cm) -> input / ConversionRates.INCH_TO_CM
                        getString(R.string.conv_lb_kg) -> input / ConversionRates.POUND_TO_KG
                        getString(R.string.conv_ft_m) -> input / ConversionRates.FEET_TO_M
                        getString(R.string.conv_f_c) -> input * (ConversionRates.TEMP9 / ConversionRates.TEMP5) + ConversionRates.TEMP32
                        getString(R.string.conv_gal_l) -> input / ConversionRates.GALLON_TO_L
                        else -> ConversionRates.DEF
                    }

                    binding.editTextNumberDecimal1.setText(result.toString())

                } else {
                    binding.editTextNumberDecimal1.text.clear()
                }
            }
        }

        binding.spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                binding.editTextNumberDecimal1.text.clear()
                binding.editTextNumberDecimal2.text.clear()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }
        }

        binding.spinnerTheme.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    val selectedTheme = binding.spinnerTheme.selectedItem.toString()

                    when (selectedTheme) {
                        getString(R.string.theme_default) -> {
                            binding.main.setBackgroundColor("#FFFFFF".toColorInt())
                            binding.tvTitle.setTextColor("#000000".toColorInt())
                            binding.tvThemeTitle.setTextColor("#000000".toColorInt())
                        }
                        getString(R.string.theme_ocean) -> {
                            binding.main.setBackgroundColor("#E0F7FA".toColorInt())
                            binding.tvTitle.setTextColor("#006064".toColorInt())
                            binding.tvThemeTitle.setTextColor("#006064".toColorInt())
                        }
                        getString(R.string.theme_mint) -> {
                            binding.main.setBackgroundColor("#E8F5E9".toColorInt())
                            binding.tvTitle.setTextColor("#1B5E20".toColorInt())
                            binding.tvThemeTitle.setTextColor("#1B5E20".toColorInt())
                        }
                    }
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }
    }
}