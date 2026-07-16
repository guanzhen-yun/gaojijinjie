package com.test.designsupport;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextInputLayout text_input_layout = findViewById(R.id.text_input_layout);
        EditText edit_text = findViewById(R.id.edit_text);
        edit_text.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                text_input_layout.setError("");
            }
        });
        edit_text.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if ( actionId == EditorInfo.IME_ACTION_GO) {
                    String str = edit_text.getText().toString();
                    if (str.length() < 4) {
                        text_input_layout.setError("Please enter at least 4 characters");
                    }
                    else {
                        text_input_layout.setError("");
                    }
                    return true;
                }
                return false;
            }
        });

//        Snackbar.make(view, "Here's a Snackbar", Snackbar.LENGTH_LONG).setAction("Action", null).show();

        TabLayout tab_layout = findViewById(R.id.tab_layout);
        ViewPager viewpager = findViewById(R.id.viewpager);
        tab_layout.setupWithViewPager(viewpager);

    }

}