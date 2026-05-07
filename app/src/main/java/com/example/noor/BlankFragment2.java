package com.example.noor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.fragment.app.Fragment;

public class Fragment3 extends Fragment {

    TextView tvName;
    CheckBox checkBox;
    Button btnContinue;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment3, container, false);

        tvName = view.findViewById(R.id.tv_name);
        checkBox = view.findViewById(R.id.checkbox);
        btnContinue = view.findViewById(R.id.btn_continue);

        // Get name
        if (getArguments() != null) {
            String name = getArguments().getString("username");
            tvName.setText("Welcome: " + name);
        }

        // Initial state
        btnContinue.setEnabled(false);

        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                btnContinue.setEnabled(true);
                btnContinue.setText("Finish");
            } else {
                btnContinue.setEnabled(false);
                btnContinue.setText("Continue");
            }
        });

        return view;
    }
}