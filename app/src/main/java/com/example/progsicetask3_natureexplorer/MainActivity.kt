package com.example.progsicetask3_natureexplorer

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {
        private lateinit var drawerLayout: DrawerLayout
        private lateinit var navView: NavigationView
        private lateinit var toolbar: Toolbar

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_main)

            // hooks
            drawerLayout = findViewById(R.id.drawer_layout)
            navView = findViewById(R.id.nav_view)
            toolbar = findViewById(R.id.toolbar)

            // setting up toolbar
            setSupportActionBar(toolbar)

            // shows this heading on the menu dropdown
            supportActionBar?.title = "Nature Explore"

            // the drawer toggle button (hamburger)
            val toggle = ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.nav_drawer_open,
                R.string.nav_drawer_close
            )
            drawerLayout.addDrawerListener(toggle)
            toggle.syncState()

            // Handle menu item clicks
            navView.setNavigationItemSelectedListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.nav_home -> showMessage("Home Page Toast")
                    R.id.nav_gallery -> showMessage("Gallery Toast")
                    R.id.nav_favorites -> showMessage("Favorites Toast")
                }
                drawerLayout.closeDrawers()
                true
            }
        }

        private fun showMessage(message: String) {
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
    }