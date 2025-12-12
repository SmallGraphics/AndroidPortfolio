package com.example.adianhooperportfolio.ui.scifiname;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.adianhooperportfolio.R;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Random;

public class SciFiNameGeneratorFragment extends Fragment {

    private TextInputEditText firstNameInput;
    private TextInputEditText lastNameInput;
    private TextInputEditText cityInput;
    private TextInputEditText schoolInput;
    private TextInputEditText petInput;
    private TextInputEditText siblingInput;
    private Button submitButton;
    private TextView generatedNameLabel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sci_fi_name_generator, container, false);

        firstNameInput = view.findViewById(R.id.first_name_input);
        lastNameInput = view.findViewById(R.id.last_name_input);
        cityInput = view.findViewById(R.id.city_input);
        schoolInput = view.findViewById(R.id.school_input);
        petInput = view.findViewById(R.id.pet_input);
        siblingInput = view.findViewById(R.id.sibling_input);
        submitButton = view.findViewById(R.id.submit_button);
        generatedNameLabel = view.findViewById(R.id.generated_name_label);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateSciFiName();
            }
        });

        return view;
    }

    private void generateSciFiName() {
        String firstName = firstNameInput.getText().toString();
        String lastName = lastNameInput.getText().toString();
        String city = cityInput.getText().toString();
        String school = schoolInput.getText().toString();
        String pet = petInput.getText().toString();
        String sibling = siblingInput.getText().toString();

        if (firstName.isEmpty() || lastName.isEmpty() || city.isEmpty() || school.isEmpty() || pet.isEmpty() || sibling.isEmpty()) {
            generatedNameLabel.setText("Please fill out all fields");
            return;
        }

        String sciFiFirstName = generateRandom(firstName, city, pet);
        String sciFiLastName = generateRandom(lastName, school, sibling);

        generatedNameLabel.setText(String.format("%s %s", sciFiFirstName, sciFiLastName));
    }

    private String generateRandom(String s1, String s2, String s3) {
        Random random = new Random();
        String result = "";
        int s1Length = s1.length();
        int s2Length = s2.length();
        int s3Length = s3.length();

        result += s1.substring(0, random.nextInt(s1Length > 1 ? s1Length -1 : s1Length) + 1);
        result += s2.substring(0, random.nextInt(s2Length > 1 ? s2Length -1 : s2Length) + 1);
        result += s3.substring(0, random.nextInt(s3Length > 1 ? s3Length -1 : s3Length) + 1);

        return result;
    }
}
