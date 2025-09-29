package com.ccensino.supletivototal;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import static android.widget.Toast.LENGTH_SHORT;

public class matricula extends AppCompatActivity {
    public EditText ed1, ed2, ed3, ed4,ed5,ed6,ed7;
    ImageButton b1,b2;
    Integer enviado = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_matricula);
        ed1 = findViewById(R.id.nome);
        ed2 = findViewById(R.id.end);
        ed6 = findViewById(R.id.cidade);
        ed7 = findViewById(R.id.estado);
        ed3 = findViewById(R.id.telefone);
        ed4 = findViewById(R.id.cpf);
        ed5 = findViewById(R.id.mail);


    b1 = findViewById(R.id.btn1);
    b2 = findViewById(R.id.btn2);

        b2.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            if (enviado == 1) {
                Intent i = new Intent(matricula.this, Main.class);
                startActivity(i);
            }else{
                new AlertDialog.Builder(matricula.this).setTitle("Alerta!").
                        setMessage("Para acesso as aulas, você precisa fazer a matricula antes.").show();
                 }
        }
    });
        b1.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            inserir();
        }
    });


}
    public void inserir() {
        try {
            String nome = ed1.getText().toString();
            String end = ed2.getText().toString();
            String cidade = ed6.getText().toString();
            String estado = ed7.getText().toString();
            String telefone = ed3.getText().toString();
            String cpf = ed4.getText().toString();
            String mail = ed5.getText().toString();


            if (nome.equals("") || end.equals("") || cidade.equals("")|| estado.equals("")|| telefone.equals("") || cpf.equals("") || mail.equals("")) {

                Toast.makeText(this, "digita as informações corretas", LENGTH_SHORT).show();
            }else{
                SQLiteDatabase db = openOrCreateDatabase("colegio", Context.MODE_PRIVATE, null);
                db.execSQL("CREATE TABLE IF NOT EXISTS matr(id INTEGER PRIMARY KEY AUTOINCREMENT,nome VARCHAR,ende VARCHAR, cidade VARCHAR, estado VARCHAR, telefone VARCHAR, cpf VARCHAR, mail VARCHAR  )");
                String sql = "insert into matr(nome,ende,cidade,estado,telefone,cpf,mail)values(?,?,?,?,?,?,?)";
                SQLiteStatement statement = db.compileStatement(sql);
                statement.bindString(1, nome);
                statement.bindString(1, end);
                statement.bindString(1, cidade);
                statement.bindString(1, estado);
                statement.bindString(1, telefone);
                statement.bindString(1, cpf);
                statement.bindString(1, mail);

                statement.execute();



                Toast.makeText(this, "matricula adicionada com sucesso", LENGTH_SHORT).show();

                semdMail();

                //clicked_btn("https://mpago.la/1go1TKK");

                Intent enviar = new Intent(getApplicationContext(), Main.class);
                Bundle parametros = new Bundle();
                parametros.putInt("matricula", enviado);
                enviar.putExtras(parametros);
                startActivity(enviar);

                ed1.setText("");
                ed2.setText("");
                ed3.setText("");
                ed4.setText("");
                ed5.setText("");
                ed6.setText("");
                ed7.setText("");


                ed1.requestFocus();




            }

            } catch(Exception ex){
                Toast.makeText(this, "matricula deu erro", LENGTH_SHORT).show();

            }

    }

    private void semdMail() {
        String mail = "dudusupletivototal@gmail.com".trim();
        String message = ed1.getText().toString() + " " + ed2.getText().toString() + " " +ed3.getText().toString() + " " +ed6.getText().toString() + " "+ed7.getText().toString() + " "+ed4.getText().toString() + " " +ed5.getText().toString();
        String subject = "matricula".toString().trim();
        JavaMailAPI javaMailAPI = new JavaMailAPI(this,mail,subject,message);
        Toast.makeText(this, "Enviaremos o link de pagamento via whatsapp!", LENGTH_SHORT).show();
        enviado = 1;
        javaMailAPI.execute();
    }
    public Integer verifica(Integer v) {

        v = enviado;

        return v;
    }
    public void clicked_btn(String uri) {

        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(uri));
        startActivity(intent);
    }
}