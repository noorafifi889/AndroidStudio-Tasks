package com.example.noor;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.fragment.app.Fragment;

public class Fragment2 extends Fragment {

    EditText name, email;
    Button btnContinue;

    OnDataSend dataSend;

    public interface OnDataSend {
        void onNameSend(String name);
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        dataSend = (OnDataSend) context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment2, container, false);

        name = view.findViewById(R.id.et_name);
        email = view.findViewById(R.id.et_email);
        btnContinue = view.findViewById(R.id.btn_continue);

        btnContinue.setOnClickListener(v -> {
            String userName = name.getText().toString();

            if (TextUtils.isEmpty(userName)) {
                name.setError("Enter name");
                return;
            }

            dataSend.onNameSend(userName);
        });

        return view;
    }
}