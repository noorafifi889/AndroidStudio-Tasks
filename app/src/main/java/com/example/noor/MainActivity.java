package com.example.noor;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity implements Fragment2.OnDataSend {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Start with Fragment2
        loadFragment(new Fragment2());
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        ft.replace(R.id.fragment_container, fragment);
        ft.commit();
    }

    // Receive name from Fragment2
    @Override
    public void onNameSend(String name) {
        Fragment3 fragment3 = new Fragment3();

        Bundle bundle = new Bundle();
        bundle.putString("username", name);
        fragment3.setArguments(bundle);

        loadFragment(fragment3);
    }
}