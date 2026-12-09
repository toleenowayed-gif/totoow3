package ow.toleen.totoow.viewPKG;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import ow.toleen.totoow.AddTaskActivity;
import ow.toleen.totoow.Model.MyUserTable.MyUser;
import ow.toleen.totoow.R;
import ow.toleen.totoow.ViewModel.MyUserViewModel;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;


import com.google.android.material.bottomnavigation.BottomNavigationView;

import ow.toleen.totoow.Model.AppDataBase;
import ow.toleen.totoow.Model.MySubjectTable.MySubject;
import ow.toleen.totoow.Model.MySubjectTable.MySubjectQuery;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        if (savedInstanceState == null) {
            replaceFragment(new HomeFragment());
        }
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                replaceFragment(new HomeFragment());
                return true;
            } else if (itemId == R.id.nav_dashboard) {
                replaceFragment(new DashboardFragment());
                return true;
            } else if (itemId == R.id.nav_settings) {
                replaceFragment(new SettingsFragment());
                return true;
            }
            else if (itemId == R.id.nav_search) {
                replaceFragment(new SearchFragment());
                return true;
            }
            else if (itemId == R.id.nav_shoppingcart) {
                replaceFragment(new ShoppingcartFragment());
                return true;
            }
            return false;
        });

    }

    private void replaceFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, fragment).commit();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.giftmenu, menu);
        return true;
    }

    public boolean OnOptionsItemSelected(MenuItem item) {
        if (R.id.Reminder == item.getItemId()) {
            Toast.makeText(this, "Reminder", Toast.LENGTH_SHORT).show();
        } else if (item.getItemId() == R.id.Reminder) {
            ShowYesNoDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public void ShowYesNoDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("log out");
        builder.setMessage("Are you Sure");
        builder.setPositiveButton("yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int i) {
                Toast.makeText(MainActivity.this, "Sining Out", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
        builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int i) {
                Toast.makeText(MainActivity.this, "Sining Out", Toast.LENGTH_SHORT).show();
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();

    }
}

