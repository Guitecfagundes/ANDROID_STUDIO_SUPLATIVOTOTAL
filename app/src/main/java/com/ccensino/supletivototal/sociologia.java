package com.ccensino.supletivototal;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.VideoView;

public class sociologia extends AppCompatActivity {
    VideoView videoView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sociologia);

        videoView = (VideoView) findViewById(R.id.video_view);
        // LinearLayout ll = (LinearLayout) findViewById(R.id.i(LinearLayout));
        //ll.addView(video);
        // Uri uri = Uri.parse("http://cursoensino.com.br/resources/arata_Pequeno%20(1).mp4");
        videoView.setMediaController(new MediaController(this));
        // videoView.setVideoURI(uri);
        //videoView.requestFocus();
        //videoView.start();

        ImageButton b1 = (ImageButton) findViewById(R.id.b1);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                clicked_btn("https://docs.google.com/forms/d/1tOfXVlopAkh0-5U5sIbXJyjF7THeXpzRud8WC_dK7YM/edit?usp=sharing");

            }
        });

        ImageButton b2 = (ImageButton) findViewById(R.id.btn2);
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(sociologia.this, Main.class);
                startActivity(i);

            }
        });
        ImageButton b13 = (ImageButton) findViewById(R.id.btn3);
        b13.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                Intent i = new Intent(sociologia.this, pdf12.class);
                startActivity(i);
            }
        });

        ImageButton b38 = (ImageButton) findViewById(R.id.btn38);
        b38.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/sociologia-1-1.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });
        ImageButton b39 = (ImageButton) findViewById(R.id.btn39);

        b39.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/sociologia-2-1.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });
    }
            public void clicked_btn(String uri) {

                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(uri));
                startActivity(intent);

            }

}