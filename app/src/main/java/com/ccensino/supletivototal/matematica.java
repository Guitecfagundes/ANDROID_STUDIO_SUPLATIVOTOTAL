package com.ccensino.supletivototal;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.VideoView;

public class matematica extends AppCompatActivity {
   VideoView videoView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_matematica);

        videoView = (VideoView) findViewById(R.id.video_view);
       // LinearLayout ll = (LinearLayout) findViewById(R.id.i(LinearLayout));
        //ll.addView(video);
        videoView.setMediaController(new MediaController(this));


       ImageButton b1 = (ImageButton) findViewById(R.id.b1);
       b1.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {

                   clicked_btn("https://docs.google.com/forms/d/14mdZqafUTa9JjAqju91zTPDq5R6TketEyMFO5yddVt8/edit?usp=sharing");

               }
           });

        ImageButton b2 = (ImageButton) findViewById(R.id.btn1);
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(matematica.this, Main.class);
                startActivity(i);

            }
        });

        ImageButton b3 = (ImageButton) findViewById(R.id.btn14);

        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/matematica-regra-de-sinais-supletivo-aula-1.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });

        ImageButton b4 = (ImageButton) findViewById(R.id.btn15);

        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/matematica-equacao-do-1c2b0supletvo-aula-2.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });

        ImageButton b5 = (ImageButton) findViewById(R.id.btn16);

        b5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/matematica-potencializacao-supletivo-aula-3.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });

        ImageButton b6 = (ImageButton) findViewById(R.id.btn17);

        b6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/matematica-regra-de-sinais-supletivo-aula-1.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });

        ImageButton b7 = (ImageButton) findViewById(R.id.btn18);

        b7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/matematica-area-das-figuras-planas-supletivo-1.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });
        ImageButton b13 = (ImageButton) findViewById(R.id.btn3);
        b13.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                Intent i = new Intent(matematica.this, pdf10.class);
                startActivity(i);
            }
        });
       }
        public void clicked_btn(String uri) {

            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(uri));
            startActivity(intent);

        }



       //videoView = findViewById(R.id.video_view);
        //MediaController mediaController = new MediaController(this);
        //mediaController.setAnchorView(videoView);
        //Uri uri = Uri.parse("src/main/res/raw/araialdocabo.3gp");
        //videoView.setMediaController(mediaController);
        //videoView.setVideoURI(uri);
        //videoView.start();
    }

