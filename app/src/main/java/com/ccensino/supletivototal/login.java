package com.ccensino.supletivototal;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;


public class login extends AppCompatActivity {
    EditText ed1, ed2;
    ImageButton b1,b2;

    private TextView mTextMessage;

    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            switch (item.getItemId()) {
                case R.id.navigation_home:
                    mTextMessage.setText(R.string.title_home);
                    return true;
                case R.id.navigation_dashboard:
                    mTextMessage.setText(R.string.title_dashboard);
                    return true;
                case R.id.navigation_notifications:
                    mTextMessage.setText(R.string.title_notifications);
                    return true;
            }
            return false;
        }
    };
    private int lengthShort;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        ed1 = findViewById(R.id.user);
        ed2 = findViewById(R.id.pass);

        b1 = findViewById(R.id.btn1);
        b2 = findViewById(R.id.btn2);


        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Login();
            }
        });



        //VideoView videoView = findViewById(R.id.video_view);
        //String videopath = getString(R.string.video);
        //Uri src = Uri.parse(videopath);
        // videoView.setVideoURI(src);
        //videoView.start();

        //MediaPlayer player = MediaPlayer.create(this, R.raw.video);
        //player.start();
        //setContentView(R.layout.login);


    }
    public void Login(){
        String username = ed1.getText().toString();
        String password = ed2.getText().toString();

        if (username.equals("")|| password.equals("")){
            Toast.makeText(this, "digita as informações corretas", Toast.LENGTH_SHORT).show();
        }else if (username.equals("supletivo") && password.equals("total")){
            Intent i = new Intent(login.this,Main.class);
            startActivity(i);
        }else
            Toast.makeText(this, "usuário ou senha não correponde", Toast.LENGTH_SHORT).show();


    }
}