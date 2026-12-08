package com.example.projetopdmii;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class TelaSobre extends AppCompatActivity {
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;
    private ActionBarDrawerToggle toggle;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_sobre);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.IdDrawer5), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        drawerLayout = findViewById(R.id.IdDrawer5);
        navigationView = findViewById(R.id.idNavigation5);
        toolbar = findViewById(R.id.toolbar5);
        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.idTelaQuiz) {
                    drawerLayout.closeDrawers();
                    startActivity(new Intent(TelaSobre.this, TelaHome.class));
                    return false;

                }
                if (menuItem.getItemId() == R.id.idtela02) {
                    drawerLayout.closeDrawers();
                    startActivity(new Intent(TelaSobre.this, Tela02.class));
                    return true;

                }
                if (menuItem.getItemId() == R.id.idtela03) {
                    drawerLayout.closeDrawers();
                    startActivity(new Intent(TelaSobre.this, Tela03.class));
                    return true;
                }
                if (menuItem.getItemId() == R.id.idhome) {
                    drawerLayout.closeDrawers();
                    startActivity(new Intent(TelaSobre.this, TelaHome.class));
                    return true;
                }
                if (menuItem.getItemId() == R.id.idTelaSobre) {
                    drawerLayout.closeDrawers();
                    startActivity(new Intent(TelaSobre.this, TelaSobre.class));
                    return true;
                }
                return false;
            }



        });
    }
}