package com.tph.mediacontentapps

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.tph.mediacontentapps.databinding.ActivityMainBinding
import com.tph.mediacontentapps.ui.LauncherFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, LauncherFragment())
                .commit()
        }
    }
}