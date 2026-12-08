package com.example.projetopdmii;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.os.HandlerKt;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class TelaQuiz extends AppCompatActivity implements View.OnClickListener, RadioGroup.OnCheckedChangeListener,Runnable{

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;
    private ActionBarDrawerToggle toggle;

    private TextView textoAcertos, textoErros, textoPerguntas, perguntas, textoProgresso;
    private Button btnVerificar, btnPular;
    private RadioButton radioButton1, radioButton2, radioButton3, radioButton4;
    private RadioGroup radioGroup;
    private ProgressBar progressBar;
    private ArrayList<Perguntas> listaPerguntas;
    private int quantidadeAcertos, quantidadeErros, progresso, indicePerguntas, respostaUsuario;
    private Runnable runnable;
    private Handler handler;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_quiz);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.idDrawer4), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        drawerLayout = findViewById(R.id.idDrawer4);
        navigationView = findViewById(R.id.navigationView4);
        handler = new Handler();
        toolbar = findViewById(R.id.toolbar4);
        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.idTelaQuiz) {
                    drawerLayout.closeDrawers();
                    startActivity(new Intent(TelaQuiz.this, TelaHome.class));
                    return false;

                }
                if (menuItem.getItemId() == R.id.idtela02) {
                    drawerLayout.closeDrawers();
                    startActivity(new Intent(TelaQuiz.this, Tela02.class));
                    return true;

                }
                if (menuItem.getItemId() == R.id.idtela03) {
                    drawerLayout.closeDrawers();
                    startActivity(new Intent(TelaQuiz.this, Tela03.class));
                    return true;
                }
                if (menuItem.getItemId() == R.id.idhome) {
                    drawerLayout.closeDrawers();
                    startActivity(new Intent(TelaQuiz.this, TelaHome.class));
                    return true;
                }
                if (menuItem.getItemId() == R.id.idTelaSobre) {
                    drawerLayout.closeDrawers();
                    startActivity(new Intent(TelaQuiz.this, TelaSobre.class));
                    return true;
                }
                return false;
            }



        });
        textoAcertos = findViewById(R.id.textView12);
        textoErros = findViewById(R.id.textView11);
        textoPerguntas = findViewById(R.id.textView14);
        perguntas = findViewById(R.id.textView19);
        progressBar = findViewById(R.id.progressBar);
        btnPular = findViewById(R.id.button3);
        btnVerificar = findViewById(R.id.button2);
        radioButton1 = findViewById(R.id.radioButton4);
        radioButton2 = findViewById(R.id.radioButton3);
        radioButton3 = findViewById(R.id.radioButton2);
        radioButton4 = findViewById(R.id.radioButton);
        radioGroup = findViewById(R.id.RadioGroup);
        textoProgresso = findViewById(R.id.textView15);

        btnVerificar.setOnClickListener(this);
        btnPular.setOnClickListener(this);
        radioGroup.setOnCheckedChangeListener(this);


        criarPerguntas();

        iniciarvariaveis();

        construirPerguntas();


    }

    public void criarPerguntas() {
        listaPerguntas = new ArrayList<>();
        listaPerguntas.add(new Perguntas("Qual rapper brasileira lançou o álbum Batuk Freak?", "Karol Conká", "Flora Matos", "Drik Barbosa", "Negra Li", 1));
        listaPerguntas.add(new Perguntas("Quem lançou a música Tombei?", "Tasha", "Karol Conká", "Bivolt", "MC Soffia", 2));
        listaPerguntas.add(new Perguntas("Qual dupla é formada pelas irmãs rappers?", "Tasha & Tracie", "Duquesa & Ajuliacosta", "Flora Matos & Drik Barbosa", "MC Soffia & Bivolt", 1));
        listaPerguntas.add(new Perguntas("Qual rapper lançou o álbum Rito de Passá?", "Negra Li", "Duquesa", "MC Soffia", "Bivolt", 2));
        listaPerguntas.add(new Perguntas("Qual rapper brasileira é conhecida pelo nome artístico Bivolt?", "Carolina", "Bruna", "Bivolt", "Mariana", 3));
        listaPerguntas.add(new Perguntas("Qual rapper lançou o álbum Abaixo de Zero: Hello Hell?", "Drik Barbosa", "Tássia Reis", "Flora Matos", "Karol Conká", 2));
        listaPerguntas.add(new Perguntas("Qual rapper ficou conhecida ainda criança por suas músicas sobre questões sociais?", "Duquesa", "MC Soffia", "Tasha", "Bivolt", 2));
        listaPerguntas.add(new Perguntas("Qual rapper brasileira lançou o álbum Flora de Controle?", "Negra Li", "Flora Matos", "Ajuliacosta", "Drik Barbosa", 2));
        listaPerguntas.add(new Perguntas("Qual rapper brasileira também é conhecida como Sara Donato?", "Tasha", "Duquesa", "Sara Donato", "Bivolt", 3));
        listaPerguntas.add(new Perguntas("Qual dupla brasileira é conhecida como Rap Plus Size?", "Tasha & Tracie", "Sara Donato & Jup do Bairro", "Flora Matos & Karol Conká", "Drik Barbosa & Bivolt", 2));
        listaPerguntas.add(new Perguntas("Qual rapper lançou o álbum Taurus?", "Duquesa", "Negra Li", "MC Soffia", "Tássia Reis", 1));
        listaPerguntas.add(new Perguntas("Qual rapper brasileira é considerada uma das pioneiras do rap nacional?", "Ajuliacosta", "Negra Li", "Tasha", "Duquesa", 2));
        listaPerguntas.add(new Perguntas("Qual é o nome de uma das integrantes da dupla Tasha & Tracie?", "Tracie", "Duquesa", "Souto MC", "Flora Matos", 1));
        listaPerguntas.add(new Perguntas("Qual rapper brasileira é conhecida artisticamente como Souto MC?", "Souto MC", "MC Soffia", "Bivolt", "Tássia Reis", 1));
        listaPerguntas.add(new Perguntas("Qual rapper brasileira lançou o álbum 2ª Via?", "Bivolt", "Duquesa", "Tasha", "Karol Conká", 1));
        listaPerguntas.add(new Perguntas("Qual rapper brasileira é conhecida como Ajuliacosta?", "Juliana Costa", "Júlia Costa", "Ana Costa", "Mariana Costa", 2));
        listaPerguntas.add(new Perguntas("Qual rapper brasileira fez parte do grupo RZO?", "Negra Li", "Duquesa", "Tasha", "Souto MC", 1));
        listaPerguntas.add(new Perguntas("Qual rapper brasileira lançou o álbum Alívio?", "Tássia Reis", "Karol Conká", "Bivolt", "Ajuliacosta", 1));
        listaPerguntas.add(new Perguntas("Qual rapper brasileira é conhecida pelo álbum Dela?", "Flora Matos", "Drik Barbosa", "Duquesa", "MC Soffia", 1));
        listaPerguntas.add(new Perguntas("O que caracteriza uma batalha de MCs?", "Disputas de improvisação e rimas", "Competições de dança clássica", "Apresentações sertanejas", "Concursos de canto lírico", 1));


    }

    public void iniciarvariaveis() {
        quantidadeAcertos = 0;
        quantidadeErros = 0;
        progresso = 0;
        indicePerguntas = 0;

    }

    public void construirPerguntas() {
        perguntas.setText(listaPerguntas.get(indicePerguntas).getPergunta());
        radioButton1.setText(listaPerguntas.get(indicePerguntas).getAlternativa1());
        radioButton2.setText(listaPerguntas.get(indicePerguntas).getAlternativa2());
        radioButton3.setText(listaPerguntas.get(indicePerguntas).getAlternativa3());
        radioButton4.setText(listaPerguntas.get(indicePerguntas).getAlternativa4());
    }

    public void atualizarPerguntas() {
        perguntas.setText(listaPerguntas.get(indicePerguntas).getPergunta());
        radioButton1.setText(listaPerguntas.get(indicePerguntas).getAlternativa1());
        radioButton2.setText(listaPerguntas.get(indicePerguntas).getAlternativa2());
        radioButton3.setText(listaPerguntas.get(indicePerguntas).getAlternativa3());
        radioButton4.setText(listaPerguntas.get(indicePerguntas).getAlternativa4());

        textoAcertos.setText("acertos:"+Integer.toString(quantidadeAcertos));
        textoErros.setText("erros:"+Integer.toString(quantidadeErros));
        textoPerguntas.setText("perguntas "+Integer.toString(indicePerguntas) + "/20");
        textoProgresso.setText(Integer.toString(progresso)+"%");
        progressBar.setProgress(progresso);

    }



    @Override
    public void onClick(View view) {
        if(view == btnVerificar) {
            if(respostaUsuario == listaPerguntas.get(indicePerguntas).getGabarito()) {
                quantidadeAcertos++;
                indicePerguntas++;
                progresso = indicePerguntas*100/20;

                if (radioButton1.isChecked()){
                    radioButton1.setBackgroundColor(Color.GREEN);
                    handler.postDelayed(this,2000);
                }
                if (radioButton2.isChecked()){
                    radioButton2.setBackgroundColor(Color.GREEN);
                    handler.postDelayed(this,2000);
                }
                if (radioButton3.isChecked()){
                    radioButton3.setBackgroundColor(Color.GREEN);
                    handler.postDelayed(this,2000);
                }
                if (radioButton4.isChecked()){
                    radioButton4.setBackgroundColor(Color.GREEN);
                    handler.postDelayed(this,2000);
                }



            }

            else {
                quantidadeErros++;
                indicePerguntas++;
                if (radioButton1.isChecked()){
                    radioButton1.setBackgroundColor(Color.RED);
                    handler.postDelayed(this,2000);
                }
                if (radioButton2.isChecked()){
                    radioButton2.setBackgroundColor(Color.RED);
                    handler.postDelayed(this,2000);
                }
                if (radioButton3.isChecked()){
                    radioButton3.setBackgroundColor(Color.RED);
                    handler.postDelayed(this,2000);
                }
                if (radioButton4.isChecked()){
                    radioButton4.setBackgroundColor(Color.RED);
                    handler.postDelayed(this,2000);
                }


            }

        }

        if (view==btnPular){
            indicePerguntas++;
            atualizarPerguntas();
        }
    }

    @Override
    public void onCheckedChanged(@NonNull RadioGroup radioGroup, int i) {
        if(i == R.id.radioButton4) {
            respostaUsuario = 1;
        }

        if(i == R.id.radioButton3) {
            respostaUsuario = 2;
        }

        if(i == R.id.radioButton2) {
            respostaUsuario = 3;
        }

        if(i == R.id.radioButton) {
            respostaUsuario = 4;
        }
    }

    @Override
    public void run() {
        atualizarPerguntas();
        radioButton1.setBackgroundColor(Color.WHITE);
        radioButton2.setBackgroundColor(Color.WHITE);
        radioButton3.setBackgroundColor(Color.WHITE);
        radioButton4.setBackgroundColor(Color.WHITE);

        radioButton1.setChecked(false);
        radioButton2.setChecked(false);
        radioButton3.setChecked(false);
        radioButton4.setChecked(false);





    }
}



