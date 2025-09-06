package org.pa1.herrada_pa1;

import org.pa1.herrada_pa1.R;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import androidx.appcompat.widget.Toolbar;
import org.pa1.herrada_pa1.AcercaFragment;
import org.pa1.herrada_pa1.TrianguloFragment;
import org.pa1.herrada_pa1.Random6Fragment;
import org.pa1.herrada_pa1.BinarioDecimalFragment;
import org.pa1.herrada_pa1.HexBinFragment;

public class MainActivity extends AppCompatActivity {
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ActionBarDrawerToggle toggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);

        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.app_name, R.string.app_name);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_acerca) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new AcercaFragment()).commit();
            } else if (id == R.id.nav_triangulo) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new TrianguloFragment()).commit();
            } else if (id == R.id.nav_random6) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new Random6Fragment()).commit();
            } else if (id == R.id.nav_bin_dec) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new BinarioDecimalFragment()).commit();
            } else if (id == R.id.nav_hex_bin) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new HexBinFragment()).commit();
            }
            drawerLayout.closeDrawers();
            return true;
        });

        if (savedInstanceState == null) {
            navigationView.setCheckedItem(R.id.nav_acerca);
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, new AcercaFragment()).commit();
        }
    }
}
