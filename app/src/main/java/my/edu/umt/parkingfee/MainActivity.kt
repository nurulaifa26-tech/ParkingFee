package my.edu.umt.parkingfee

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.parkingfee.MainViewModel
import my.edu.umt.parkingfee.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // TODO 1
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // TODO 9
        Log.d("LC_Main", "onCreate")

        showCount()

        binding.btnCalculate.setOnClickListener {
            onCalculate()
        }
    }

    private fun onCalculate() {

        // TODO 2
        val plateInput = binding.editPlate.text.toString().trim()

        if (plateInput.isEmpty()) {
            binding.textError.text = "Please enter plate number."
            return
        }

        // TODO 3
        val hours = binding.editHours.text.toString().toIntOrNull()

        if (hours == null || hours !in 1..24) {
            binding.textError.text = "Hours must be 1 to 24."
            return
        }

        // TODO 4
        val plate = plateInput.uppercase()
        val isCar = binding.radioCar.isChecked

        val vehicle = if (isCar) {
            "Car"
        } else {
            "Motorcycle"
        }

        val fee = calculateFee(hours, isCar)

        binding.textError.text = ""

        // TODO 5
        viewModel.count++
        showCount()

        // TODO 6
        val intent = Intent(this, ResultActivity::class.java)

        intent.putExtra("plate", plate)
        intent.putExtra("vehicle", vehicle)
        intent.putExtra("hours", hours)
        intent.putExtra("fee", fee)

        startActivity(intent)
    }

    // TODO 7
    private fun showCount() {
        binding.textCount.text =
            "Calculations today: ${viewModel.count}"
    }

    // TODO 8
    private fun calculateFee(hours: Int, isCar: Boolean): Double {

        val rate = if (isCar) 2.0 else 1.0
        val cap = if (isCar) 10.0 else 5.0

        return minOf(hours * rate, cap)
    }

    // TODO 9
    override fun onStart() {
        super.onStart()
        Log.d("LC_Main", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LC_Main", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LC_Main", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LC_Main", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LC_Main", "onDestroy")
    }
}