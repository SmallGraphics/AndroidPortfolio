package com.example.adianhooperportfolio.ui.madlibs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.adianhooperportfolio.R;

public class MadLibsFragment extends Fragment {

    private View storySelectionGroup;
    private LinearLayout inputGroup;
    private ScrollView storyScrollView;
    private Button resetButton;
    private Button story1Button;
    private Button story2Button;
    private Button story3Button;
    private Button generateButton;

    private EditText[] inputs = new EditText[5];
    private TextView storyTextView;

    private int selectedStory = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mad_libs, container, false);

        // Find view groups
        storySelectionGroup = view.findViewById(R.id.title_textview);
        inputGroup = view.findViewById(R.id.input_group);
        storyScrollView = view.findViewById(R.id.story_scrollview);

        // Find individual views
        inputs[0] = view.findViewById(R.id.input1);
        inputs[1] = view.findViewById(R.id.input2);
        inputs[2] = view.findViewById(R.id.input3);
        inputs[3] = view.findViewById(R.id.input4);
        inputs[4] = view.findViewById(R.id.input5);
        storyTextView = view.findViewById(R.id.story_textview);
        resetButton = view.findViewById(R.id.reset_button);
        story1Button = view.findViewById(R.id.story1_button);
        story2Button = view.findViewById(R.id.story2_button);
        story3Button = view.findViewById(R.id.story3_button);
        generateButton = view.findViewById(R.id.generate_button);

        story1Button.setOnClickListener(v -> onStorySelected(1));
        story2Button.setOnClickListener(v -> onStorySelected(2));
        story3Button.setOnClickListener(v -> onStorySelected(3));
        generateButton.setOnClickListener(v -> onGenerateStory());
        resetButton.setOnClickListener(v -> onReset());


        resetGame();
        return view;
    }

    public void onStorySelected(int story) {
        selectedStory = story;
        if (story == 1) {
            updateHints("Person", "Noun", "Adjective", "Verb", "Different Noun");
        } else if (story == 2) {
            updateHints("Person", "Noun", "Animal", "Verb ending with ing", "Noun");
        } else if (story == 3) {
            updateHints("Literally anything", "Verb ending with ing", "Verb ending with ed", "Adjective", "Person");
        }

        // Hide story selection and show input fields
        storySelectionGroup.setVisibility(View.GONE);
        story1Button.setVisibility(View.GONE);
        story2Button.setVisibility(View.GONE);
        story3Button.setVisibility(View.GONE);
        inputGroup.setVisibility(View.VISIBLE);
    }

    private void updateHints(String hint1, String hint2, String hint3, String hint4, String hint5) {
        inputs[0].setHint(hint1);
        inputs[1].setHint(hint2);
        inputs[2].setHint(hint3);
        inputs[3].setHint(hint4);
        inputs[4].setHint(hint5);
    }

    public void onGenerateStory() {
        String[] words = new String[5];
        for (int i = 0; i < inputs.length; i++) {
            words[i] = inputs[i].getText().toString();
        }

        String story = "";
        switch (selectedStory) {
            case 1: // Bowling
                story = String.format("Today, me and %s went Bowling. In the first round, I got a %s-spare. No idea what that is. We were both quite %s from it. Now, we could finally %s the %s!", words[0], words[1], words[2], words[3], words[4]);
                break;
            case 2: // Peaceful Walk
                story = String.format("Yesterday I was on a walk with %s. When we walked under the giant %s, we saw a %s %s a %s.", words[0], words[1], words[2], words[3], words[4]);
                break;
            case 3: // Hypothetical
                story = String.format("Imagine if there was %s but evil, and instead of %s it %s. Its almost as %s as Evil %s.", words[0], words[1], words[2], words[3], words[4]);
                break;
        }
        storyTextView.setText(story);

        // Hide inputs and show the story
        inputGroup.setVisibility(View.GONE);
        storyScrollView.setVisibility(View.VISIBLE);
        resetButton.setVisibility(View.VISIBLE);
    }

    public void onReset() {
        resetGame();
    }

    private void resetGame() {
        // Clear all inputs
        for (EditText input : inputs) {
            input.setText("");
        }
        storyTextView.setText("");
        selectedStory = 0;

        // Show story selection, hide everything else
        storySelectionGroup.setVisibility(View.VISIBLE);
        story1Button.setVisibility(View.VISIBLE);
        story2Button.setVisibility(View.VISIBLE);
        story3Button.setVisibility(View.VISIBLE);
        inputGroup.setVisibility(View.GONE);
        storyScrollView.setVisibility(View.GONE);
        resetButton.setVisibility(View.GONE);
    }
}
