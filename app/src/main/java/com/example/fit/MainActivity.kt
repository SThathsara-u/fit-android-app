package com.example.fit

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<View>(R.id.getStartedButton).setOnClickListener {
            startActivity(
                Intent(this@MainActivity, LoginActivity::class.java)
            )
        }
    }
}

