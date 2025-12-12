package com.example.adianhooperportfolio.ui.guessthenumber;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.adianhooperportfolio.R;

public class GuessTheNumberFragment extends Fragment {

    private int secretNumber;
    private int strikes;
    private int score;

    private TextView strikesTextView;
    private TextView scoreTextView;
    private EditText guessInput;
    private Button submitButton;
    private TextView feedbackTextView;
    private ImageView winImageView;
    private ImageView loseImageView;
    private Button newGameButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_guess_the_number, container, false);

        strikesTextView = view.findViewById(R.id.strikes_textview);
        scoreTextView = view.findViewById(R.id.score_textview);
        guessInput = view.findViewById(R.id.guess_input);
        submitButton = view.findViewById(R.id.submit_button);
        feedbackTextView = view.findViewById(R.id.feedback_textview);
        winImageView = view.findViewById(R.id.win_imageview);
        loseImageView = view.findViewById(R.id.lose_imageview);
        newGameButton = view.findViewById(R.id.new_game_button);

        submitButton.setOnClickListener(v -> checkGuess());
        newGameButton.setOnClickListener(v -> startNewGame());

        startNewGame();

        return view;
    }

    private void startNewGame() {
        secretNumber = (int) (Math.random() * 100) + 1;
        strikes = 10;
        score = 0;

        updateUI();
        guessInput.setEnabled(true);
        submitButton.setEnabled(true);
        feedbackTextView.setText("Good luck!");
        winImageView.setVisibility(View.GONE);
        loseImageView.setVisibility(View.GONE);
        newGameButton.setVisibility(View.GONE);
    }

    private void checkGuess() {
        String guessString = guessInput.getText().toString();
        if (guessString.isEmpty()) {
            feedbackTextView.setText("Please enter a number.");
            return;
        }

        int guess = Integer.parseInt(guessString);
        guessInput.setText("");

        if (guess == secretNumber) {
            correctGuess();
        } else {
            incorrectGuess(guess);
        }
    }

    private void correctGuess() {
        score += 50 + (strikes * 5);
        feedbackTextView.setText("You got it!");
        winImageView.setVisibility(View.VISIBLE);
        guessInput.setEnabled(false);
        submitButton.setEnabled(false);
        newGameButton.setVisibility(View.VISIBLE);
    }

    private void incorrectGuess(int guess) {
        strikes--;
        if (strikes == 0) {
            gameOver();
        } else {
            feedbackTextView.setText(guess > secretNumber ? "Too high!" : "Too low!");
            updateUI();
        }
    }

    private void gameOver() {
        feedbackTextView.setText("Game Over! The number was " + secretNumber);
        loseImageView.setVisibility(View.VISIBLE);
        guessInput.setEnabled(false);
        submitButton.setEnabled(false);
        newGameButton.setVisibility(View.VISIBLE);
        updateUI();
    }

    private void updateUI() {
        strikesTextView.setText("Strikes: " + strikes);
        scoreTextView.setText("Score: " + score);
    }
}
