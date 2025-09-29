package com.ccensino.supletivototal;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.VideoView;

public class portugues extends AppCompatActivity {
    VideoView videoView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_portugues);

        videoView = (VideoView) findViewById(R.id.video_view);
        // LinearLayout ll = (LinearLayout) findViewById(R.id.i(LinearLayout));
        //ll.addView(video);
        //Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2020/06/arata_pequeno-1.mp4");
        videoView.setMediaController(new MediaController(this));
       // videoView.setVideoURI(uri);
        //videoView.requestFocus();
        //videoView.start();

        ImageButton b1 = (ImageButton) findViewById(R.id.b1);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {



                    clicked_btn("https://docs.google.com/forms/d/16bXylGu0hlxHaKVEmCpgvwKKrNtjUyVsAeo_gyFIb20/edit?usp=sharing");

                }
            });

        ImageButton b2 = (ImageButton) findViewById(R.id.btn1);
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(portugues.this, Main.class);
                startActivity(i);

            }
        });
        ImageButton b13 = (ImageButton) findViewById(R.id.btn3);
        b13.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                Intent i = new Intent(portugues.this, pdf11.class);
                startActivity(i);
            }
        });
        ImageButton b3 = (ImageButton) findViewById(R.id.btn14);

        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/portugues-crase-1.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });

        ImageButton b4 = (ImageButton) findViewById(R.id.btn15);

        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/portugues-acentuacao-1.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });


        ImageButton b6 = (ImageButton) findViewById(R.id.btn17);

        b6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/portugues-divisao-de-classes-gramaticais-2-1.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });

        ImageButton b7 = (ImageButton) findViewById(R.id.btn18);

        b7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/portugues-divisao-da-gramatica-1.mp4");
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