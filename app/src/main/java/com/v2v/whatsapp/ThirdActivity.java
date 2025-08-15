package com.v2v.whatsapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class ThirdActivity extends Activity {

    private Spinner countrySpinner;
    private TextView countryCode;
    private EditText phoneInput;
    private Button nextButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.third_activity);


        countrySpinner = findViewById(R.id.country_spinner);
        countryCode = findViewById(R.id.country_code);
        phoneInput = findViewById(R.id.phone_input);
        nextButton = findViewById(R.id.next_button);

        // Sample country spinner items
        String[] countries = {"India", "USA", "UK", "Canada"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, countries);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        countrySpinner.setAdapter(adapter);


        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String code = countryCode.getText().toString().trim();
                String number = phoneInput.getText().toString().trim();

                if (number.isEmpty() || number.length() < 8) {
                    phoneInput.setError("Enter valid phone number");
                    phoneInput.requestFocus();
                    return;
                }

                String fullPhoneNumber = code + number;

                Intent intent = new Intent(ThirdActivity.this, ChatActivity.class);
                intent.putExtra("phone_number", fullPhoneNumber);
                startActivity(intent);
                finish();
            }
        });
    }
}
