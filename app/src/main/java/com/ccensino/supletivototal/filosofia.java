package com.ccensino.supletivototal;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.VideoView;

public class filosofia extends AppCompatActivity {
    VideoView videoView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filosofia);

        videoView = (VideoView) findViewById(R.id.video_view);
        // LinearLayout ll = (LinearLayout) findViewById(R.id.i(LinearLayout));
        //ll.addView(video);
        //Uri uri = Uri.parse("http://cursoensino.com.br/resources/arata_Pequeno%20(1).mp4");
        videoView.setMediaController(new MediaController(this));
        //videoView.setVideoURI(uri);
        //videoView.requestFocus();
        //videoView.start();

        ImageButton b1 = (ImageButton) findViewById(R.id.b1);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                    clicked_btn("https://docs.google.com/forms/d/1r-CKGIvAJjEV8favYT_OwF_x8R1igjf-8ZNwtIXD4YY/edit?usp=sharing");

                }
            });

        ImageButton b2 = (ImageButton) findViewById(R.id.btn1);
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(filosofia.this, Main.class);
                startActivity(i);

            }
        });
        ImageButton b13 = (ImageButton) findViewById(R.id.btn3);
        b13.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                Intent i = new Intent(filosofia.this, pdf3.class);
                startActivity(i);
            }
        });

        ImageButton b24 = (ImageButton) findViewById(R.id.btn24);

        b24.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/filosofia-1-introducao-a-filosofia.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });

        ImageButton b25 = (ImageButton) findViewById(R.id.btn25);

        b25.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/filosofia-2-tematicas-que-a-filosofia-estuda-1.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });

        ImageButton b26 = (ImageButton) findViewById(R.id.btn26);

        b26.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/filosofia-3-pensamento-filosofico-na-grecia-parte-1-1.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });

        ImageButton b27 = (ImageButton) findViewById(R.id.btn27);

        b27.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/filosofia-4-pensamento-filosofico-na-grecia-parte-2-1.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });

        ImageButton b22 = (ImageButton) findViewById(R.id.btn22);

        b22.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/filosofia-5-filosofia-moderna.mp4");
                videoView.setVideoURI(uri);
                videoView.requestFocus();
                videoView.start();

            }
        });
        ImageButton b23 = (ImageButton) findViewById(R.id.btn23);

        b23.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Uri uri = Uri.parse("https://colegioecursoensino.files.wordpress.com/2021/03/filosofia-6-filosofia-moderna.mp4");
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