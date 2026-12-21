package module1.project1.my1stproject

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * MainActivity — the entry point of the app.
 *
 * Module 1 · Project 1: My First Android Project
 *
 * This activity shows a welcome screen and counts how many times
 * the user taps the "Tap Me" button.
 */
class MainActivity : AppCompatActivity() {

    // Keeps track of how many times the button has been tapped.
    private var tapCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Draw the app edge-to-edge (behind the status/navigation bars).
        enableEdgeToEdge()

        // Connect this activity to its XML layout.
        setContentView(R.layout.activity_main)

        // Add padding so the content is not hidden behind the system bars.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Find the views from the layout by their IDs.
        val statusText = findViewById<TextView>(R.id.statusText)
        val tapButton = findViewById<Button>(R.id.tapButton)

        // Run this code every time the button is tapped.
        tapButton.setOnClickListener {
            tapCount++

            // Use a plural resource so the text reads correctly:
            // "1 time" for one tap, "2 times" for more.
            statusText.text = resources.getQuantityString(
                R.plurals.tap_count_message,
                tapCount,
                tapCount
            )
        }
    }
}
