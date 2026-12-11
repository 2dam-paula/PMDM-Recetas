package com.example.recetas.ui

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.recetas.R
import com.example.recetas.databinding.ActivityMainBinding

/**
 * Actividad principal que aloja el grafo de navegación ([NavHostFragment]) y sincroniza
 * el menú lateral ([DrawerLayout]), la barra superior y la barra inferior ([BottomNavigationView]).
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.container_fragment) as NavHostFragment
        navController = navHostFragment.navController

        setSupportActionBar(binding.appBarMain.myToolbar)

        appBarConfiguration = AppBarConfiguration(
            setOf(R.id.homeFragment, R.id.perfilFragment, R.id.infoFragment),
            binding.myDrawer
        )

        setupActionBarWithNavController(navController, appBarConfiguration)

        binding.myNavView.setupWithNavController(navController)
        binding.appBarMain.myBottomNavigation.setupWithNavController(navController)

        // Rellenar el nombre del usuario recibido desde LoginActivity en la cabecera del Drawer
        val usuarioRecibido = intent.getStringExtra("usuario")
        if (!usuarioRecibido.isNullOrEmpty()) {
            val headerView = binding.myNavView.getHeaderView(0)
            val tvNombre = headerView.findViewById<TextView>(R.id.txt_name)
            tvNombre.text = usuarioRecibido
        }

        binding.myNavView.setNavigationItemSelectedListener { item ->
            if (item.itemId == R.id.nav_logout) {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
                true
            } else {
                val handled = NavigationUI.onNavDestinationSelected(item, navController)
                if (handled) {
                    binding.myDrawer.closeDrawer(GravityCompat.START)
                }
                handled
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_toolbar, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_info -> {
                navController.navigate(R.id.infoFragment)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}