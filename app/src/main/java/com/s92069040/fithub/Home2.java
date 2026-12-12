package com.s92069040.fithub;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Home2 extends AppCompatActivity {

    BottomNavigationView bnView;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_a);
        bnView = findViewById(R.id.bnView);

        bnView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

                int id = menuItem.getItemId();

                if (id==R.id.nav_home){
                    loadFrag(new AFragment(), false);


                } else if (id==R.id.nav_Discover) {
                    loadFrag(new BFragment() ,false);


                } else if (id==R.id.nav_Report){
                    loadFrag(new MapsFragment() , false);


                } else {
                    loadFrag(new EFragment(),true);


                }
                return true;
            }
        });
        bnView.setSelectedItemId(R.id.nav_home);



    }
    public void loadFrag(Fragment fragment, boolean flag){
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        if (flag)
            ft.add(R.id.container, fragment);
        else
            ft.replace(R.id.container, fragment);
        ft.commit();
    }
}