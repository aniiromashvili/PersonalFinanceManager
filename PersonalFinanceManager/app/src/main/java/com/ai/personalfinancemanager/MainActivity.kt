package com.ai.personalfinancemanager

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.ai_activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.commit {
                replace(R.id.ai_input_fragment_container, InputFragment())
            }
        }
    }
}
