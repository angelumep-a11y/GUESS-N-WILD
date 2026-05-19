package sountestbeta1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Random;
import javax.sound.sampled.*;

public class SOUND extends JFrame implements ActionListener {

    // LABELS
    JLabel titleLabel;
    JLabel resultLabel;
    JLabel scoreLabel;
    JLabel playerLabel;

    // BUTTONS
    JButton startButton;
    JButton playButton;

    JButton lemurButton;
    JButton owlButton;
    JButton donkeyButton;
    JButton lizardButton;
    JButton monkeyButton;
    JButton peacockButton;
    JButton rhinocerosButton;
    JButton bearButton;

    // PANELS
    JPanel topPanel;
    JPanel buttonPanel;

    // ANIMALS
    String[] animals = {"Lemur","Owl","Donkey","Lizard","Monkey","Peacock","Rhinoceros","Bear"};

    // CURRENT ANIMAL
    String currentAnimal;

    // RANDOM
    Random random = new Random();

    // SCORE
    int score = 0;

    
    int questionNumber = 0;
    int totalQuestions = 5;

    // PREVENT DOUBLE ANSWER
    boolean answered = false;

    // PLAYER NAME
    String playerName;

    // SOUND
    Clip clip;

    // CONSTRUCTOR
    public SOUND() {


        playerName = JOptionPane.showInputDialog(null,"Enter Player Name:" );

        if (playerName == null || playerName.trim().equals("")) {

            playerName = "Player";
        }

        // WINDOW
        setTitle("GUESS'N WILD QUIZ");

        setSize(950, 650);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout(15, 15));

        setLocationRelativeTo(null);

        // WINDOW COLOR
        getContentPane().setBackground(
                new Color(245, 247, 250)
        );

        // TITLE
        titleLabel = new JLabel( "GUESS'N WILD QUIZ",SwingConstants.CENTER );

        titleLabel.setFont( new Font("Segoe UI",Font.BOLD,42
                )
        );

        titleLabel.setForeground(new Color(0, 100, 0) );

        // PLAYER LABEL
        playerLabel = new JLabel( "Player: " + playerName, SwingConstants.CENTER  );
        playerLabel.setFont(  new Font("Segoe UI",Font.PLAIN,20));
        playerLabel.setForeground( new Color(40, 40, 40));

        
        
        // SCORE LABEL
        scoreLabel = new JLabel("Score: 0",SwingConstants.CENTER );
        scoreLabel.setFont(new Font(  "Segoe UI",Font.BOLD,24));
        scoreLabel.setForeground(new Color(34, 139, 34 ) );

        // RESULT LABEL
        resultLabel = new JLabel( "Press START GAME", SwingConstants.CENTER
        );

        resultLabel.setFont(new Font( "Segoe UI",  Font.PLAIN,20));
        resultLabel.setForeground(new Color(80, 80, 80) );

        // BUTTONS
        startButton = new JButton("START GAME");
        playButton = new JButton("PLAY SOUND");
        lemurButton = new JButton("LEMUR");
        owlButton = new JButton("OWL");
        donkeyButton = new JButton("DONKEY");
        lizardButton = new JButton("LIZARD");
        monkeyButton = new JButton("MONKEY");
        peacockButton = new JButton("PEACOCK");
        rhinocerosButton = new JButton("RHINOCEROS");
        bearButton = new JButton("BEAR");

        // BUTTON ARRAY
        JButton[] buttons = {
            startButton,
            playButton,
            lemurButton,
            owlButton,
            donkeyButton,
            lizardButton,
            monkeyButton,
            peacockButton,
            rhinocerosButton,
            bearButton
        };

        // BUTTON STYLE
        for (JButton b : buttons) {

            b.setFont(new Font("Segoe UI",Font.BOLD, 18));

            b.setFocusPainted(false);

            b.setBackground( new Color(46, 125, 50));

            b.setForeground(new Color(255, 215, 0));

            b.setBorder(BorderFactory.createEmptyBorder(10, 20,10,20));

            b.setCursor(new Cursor(Cursor.HAND_CURSOR));

            b.addActionListener(this);
        }

        // DISABLE FIRST
        playButton.setEnabled(false);

        lemurButton.setEnabled(false);
        owlButton.setEnabled(false);
        donkeyButton.setEnabled(false);
        lizardButton.setEnabled(false);
        monkeyButton.setEnabled(false);
        peacockButton.setEnabled(false);
        rhinocerosButton.setEnabled(false);
        bearButton.setEnabled(false);

        // TOP PANEL
        topPanel = new JPanel();

        topPanel.setLayout(new GridLayout(6, 1, 15, 15)
        );

        topPanel.setBackground(new Color(245, 245, 220)
        );

        topPanel.setBorder(BorderFactory.createEmptyBorder(25,25,25,25 )
        );

        topPanel.add(titleLabel);

        topPanel.add(playerLabel);

        topPanel.add(scoreLabel);

        topPanel.add(startButton);

        topPanel.add(playButton);

        topPanel.add(resultLabel);

        // BUTTON PANEL
        buttonPanel = new JPanel();

        buttonPanel.setLayout( new GridLayout(2, 4, 20, 20)
        );

        buttonPanel.setBackground(new Color(245, 247, 250)
        );

        buttonPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(200,200,200),2),
        BorderFactory.createEmptyBorder( 20,20,20,20  ))
        );

        buttonPanel.add(lemurButton);
        buttonPanel.add(owlButton);
        buttonPanel.add(donkeyButton);
        buttonPanel.add(lizardButton);
        buttonPanel.add(monkeyButton);
        buttonPanel.add(peacockButton);
        buttonPanel.add(rhinocerosButton);
        buttonPanel.add(bearButton);

        // ADD PANELS
        add(topPanel, BorderLayout.NORTH);

        add(buttonPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // CHOOSE RANDOM ANIMAL
    public void chooseAnimal() {

        int number = random.nextInt(animals.length);

        currentAnimal = animals[number];

        System.out.println("Current Animal: " + currentAnimal );
    }

    // PLAY SOUND
    public void playSound(String animal) {

        try {

            // STOP OLD SOUND
            if (clip != null) {

                clip.stop();

                clip.close();
            }

            // FILE NAME
            String fileName = animal.toLowerCase() + ".wav";

            File soundFile = new File(fileName);

            if (!soundFile.exists()) {

                resultLabel.setText( "Missing File: " + fileName
                );

                return;
            }

            // AUDIO
            AudioInputStream audio = AudioSystem.getAudioInputStream(soundFile);

            clip = AudioSystem.getClip();

            clip.open(audio);

            clip.start();

            resultLabel.setText("Listen Carefully..." );
            
        } catch (Exception e) {

            resultLabel.setText("Sound Error!" );

            e.printStackTrace();
        }
    }

    // CHECK ANSWER
    public void checkAnswer(String answer) {

        if (answered) {

            return;
        }

        answered = true;

        questionNumber++;

        // CORRECT
        if (answer.equalsIgnoreCase(currentAnimal)) {

            score++;

            scoreLabel.setText( "Score: " + score  );
            resultLabel.setText( "Correct!"  );
        } 
       // WRONG
        else {

            resultLabel.setText("Wrong! Answer: "+ currentAnimal);
        }

        // FINISH QUIZ
        if (questionNumber >= totalQuestions) {

            saveScore();

            JOptionPane.showMessageDialog(
                    null,
                    "QUIZ FINISHED!\n\n"
                    + "Player: " + playerName
                    + "\nFinal Score: "
                    + score + " / "
                    + totalQuestions
            );

            disableButtons();

            return;
        }

        // AUTO NEXT QUESTION
        Timer timer = new Timer(
                1500,
                new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                chooseAnimal();

                answered = false;

                resultLabel.setText("Next Question!" );
            }
        });

        timer.setRepeats(false);

        timer.start();
    }

    // SAVE SCORE
    public void saveScore() {

        try {

            FileWriter writer
                    = new FileWriter(
                            "scores.txt",
                            true
                    );

            writer.write(
                    "Player: "
                    + playerName
                    + " | Score: "
                    + score
                    + "\n"
            );

            writer.close();

            System.out.println(
                    "Score Saved!"
            );
        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // DISABLE BUTTONS
    public void disableButtons() {

        playButton.setEnabled(false);

        lemurButton.setEnabled(false);
        owlButton.setEnabled(false);
        donkeyButton.setEnabled(false);
        lizardButton.setEnabled(false);
        monkeyButton.setEnabled(false);
        peacockButton.setEnabled(false);
        rhinocerosButton.setEnabled(false);
        bearButton.setEnabled(false);
    }

    // ENABLE BUTTONS
    public void enableButtons() {

        playButton.setEnabled(true);

        lemurButton.setEnabled(true);
        owlButton.setEnabled(true);
        donkeyButton.setEnabled(true);
        lizardButton.setEnabled(true);
        monkeyButton.setEnabled(true);
        peacockButton.setEnabled(true);
        rhinocerosButton.setEnabled(true);
        bearButton.setEnabled(true);
    }

    // BUTTON EVENTS
    @Override
    public void actionPerformed(ActionEvent e) {

        // START GAME
        if (e.getSource() == startButton) {

            score = 0;

            questionNumber = 0;

            answered = false;

            scoreLabel.setText( "Score: 0" );

            chooseAnimal();

            enableButtons();

            resultLabel.setText( "Game Started!");
        } // PLAY SOUND
        else if (e.getSource() == playButton) {

            playSound(currentAnimal);
        } // ANSWER BUTTONS
        
        else {

            JButton button = (JButton) e.getSource();

            String answer= button.getText();

            checkAnswer(answer);
        }
    }

    // MAIN
    public static void main(String[] args) {

        new SOUND();
    }
}
