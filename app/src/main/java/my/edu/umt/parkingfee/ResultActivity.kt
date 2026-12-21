package my.edu.umt.parkingfee

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import my.edu.umt.parkingfee.databinding.ActivityResultBinding
import java.util.Locale

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // TODO 11
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val padding = binding.root.paddingLeft

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                bars.left + padding,
                bars.top + padding,
                bars.right + padding,
                bars.bottom + padding
            )
            insets
        }

        // TODO 15
        Log.d("LC_Result", "onCreate")

        // TODO 12
        val plate = intent.getStringExtra("plate") ?: ""
        val vehicle = intent.getStringExtra("vehicle") ?: ""
        val hours = intent.getIntExtra("hours", 0)
        val fee = intent.getDoubleExtra("fee", 0.0)

        val formattedFee = String.format(Locale.US, "%.2f", fee)

        binding.textPlate.text = "Plate: $plate"
        binding.textVehicle.text = "Vehicle: $vehicle"
        binding.textHours.text = "Hours: $hours"
        binding.textFee.text = "Total fee: RM $formattedFee"

        // TODO 13
        binding.btnNew.setOnClickListener {
            finish()
        }

        // TODO 14
        binding.btnShare.setOnClickListener {

            val message =
                "Plate $plate parked $hours hours, fee RM $formattedFee"

            val shareIntent = Intent(Intent.ACTION_SEND)

            shareIntent.type = "text/plain"
            shareIntent.putExtra(Intent.EXTRA_TEXT, message)

            startActivity(
                Intent.createChooser(shareIntent, "Share")
            )
        }
    }

    // TODO 15
    override fun onStart() {
        super.onStart()
        Log.d("LC_Result", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LC_Result", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LC_Result", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LC_Result", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LC_Result", "onDestroy")
    }
}