package com.example.quizapp;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class QuestionsActivity extends AppCompatActivity {
    TextView tv;
    Button submitbutton, quitbutton;
    RadioGroup radio_g;
    RadioButton rb1,rb2,rb3,rb4;
    String questions[] = {
            "Which file is used to declare the layout of an Android activity in Android Studio?",
            "Which tool is used in Android Studio for designing user interfaces visually?",
            "Which directory contains all the resources such as layout files, images, and strings?",
            "Which Android Studio tool is used for debugging and analyzing log messages from an Android device or emulator?",
            "What is the primary programming language used in Android Studio for Android app development?",
            "Which of the following is NOT a layout manager used in Android Studio?",
            "Which folder contains string resources in an Android project?",
            "Which file is used to declare the permissions required by an Android application?",
            "Which component is responsible for managing the app's user interface and handling user interactions in Android?",
            "What is the purpose of the Intent class in Android development?"};


    String answers[] = {".xml file","Layout Editor","res/drawable","Logcat","Java","FlowLayout","values",".manifest","Activity","To communicate between different components of an application"};
    String opt[] = {
            ".java file",".xml file",".gradle file",".apk file",
            "AVD Manager","Gradle","Layout Editor","Logcat",
            "res/raw","res/values","res/layout","res/drawable",
            "AVD Manager","Logcat","Profiler","Monitor",
            "Java","Python","C++","JavaScript",
            "LinearLayout","RelativeLayout","GridLayout","FlowLayout",
            "drawable","layout","values","assets",
            ".xml",".manifest",".java",".properties",
            "Activity","Fragment","Service","BroadcastReceiver",
            "To define the layout of an activity","To manage the application's resources","To communicate between different components of an application","To handle network requests"
    };
    int flag=0;
    public static int marks=0,correct=0,wrong=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_questions);

        final TextView score = (TextView)findViewById(R.id.textView4);
        TextView textView=(TextView)findViewById(R.id.DispName);
        Intent intent = getIntent();
        String name= intent.getStringExtra("myname");
        if (name.trim().equals(""))
            textView.setText("Hello User");
        else
            textView.setText("Hello " + name);
        submitbutton=(Button)findViewById(R.id.button3);
        quitbutton=(Button)findViewById(R.id.buttonquit);
        tv=(TextView) findViewById(R.id.tvque);
        radio_g=(RadioGroup)findViewById(R.id.answersgrp);
        rb1=(RadioButton)findViewById(R.id.radioButton);
        rb2=(RadioButton)findViewById(R.id.radioButton2);
        rb3=(RadioButton)findViewById(R.id.radioButton3);
        rb4=(RadioButton)findViewById(R.id.radioButton4);
        tv.setText(questions[flag]);
        rb1.setText(opt[0]);
        rb2.setText(opt[1]);
        rb3.setText(opt[2]);
        rb4.setText(opt[3]);
        submitbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //int color = mBackgroundColor.getColor();
                //mLayout.setBackgroundColor(color);

                if(radio_g.getCheckedRadioButtonId()==-1)
                {
                    Toast.makeText(getApplicationContext(), "Please select one choice", Toast.LENGTH_SHORT).show();
                    return;
                }
                RadioButton uans = (RadioButton) findViewById(radio_g.getCheckedRadioButtonId());
                String ansText = uans.getText().toString();
//                Toast.makeText(getApplicationContext(), ansText, Toast.LENGTH_SHORT).show();
                if(ansText.equals(answers[flag])) {
                    correct++;
                    Toast.makeText(getApplicationContext(), "Correct", Toast.LENGTH_SHORT).show();
                }
                else {
                    wrong++;
                    Toast.makeText(getApplicationContext(), "Wrong", Toast.LENGTH_SHORT).show();
                }
                flag++;
                if (score != null)
                    score.setText(""+correct);
                if(flag<questions.length)
                {
                    tv.setText(questions[flag]);
                    rb1.setText(opt[flag*4]);
                    rb2.setText(opt[flag*4 +1]);
                    rb3.setText(opt[flag*4 +2]);
                    rb4.setText(opt[flag*4 +3]);
                }
                else
                {
                    marks=correct;
                    Intent in = new Intent(getApplicationContext(),ResultActivity.class);
                    startActivity(in);
                }
                radio_g.clearCheck();}});
        quitbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getApplicationContext(),ResultActivity.class);
                startActivity(intent);
            }});}}

