package com.example.pedrapapeletesoura;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView tvPlacarJogador, tvPlacarComputador;
    private TextView tvJogadaComputador, tvResultado;
    private Button btnPedra, btnPapel, btnTesoura;
    private Button btnNovaJogada, btnFinalizar;

    private int pontosJogador = 0;
    private int pontosComputador = 0;
    private final String[] opcoes = {"Pedra", "Papel", "Tesoura"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar os componentes da tela
        tvPlacarJogador = findViewById(R.id.tvPlacarJogador);
        tvPlacarComputador = findViewById(R.id.tvPlacarComputador);
        tvJogadaComputador = findViewById(R.id.tvJogadaComputador);
        tvResultado = findViewById(R.id.tvResultado);
        btnPedra = findViewById(R.id.btnPedra);
        btnPapel = findViewById(R.id.btnPapel);
        btnTesoura = findViewById(R.id.btnTesoura);
        btnNovaJogada = findViewById(R.id.btnNovaJogada);
        btnFinalizar = findViewById(R.id.btnFinalizar);

        // Ações dos botões de jogada
        btnPedra.setOnClickListener(v -> jogar("Pedra"));
        btnPapel.setOnClickListener(v -> jogar("Papel"));
        btnTesoura.setOnClickListener(v -> jogar("Tesoura"));

        // Botão para limpar a rodada atual
        btnNovaJogada.setOnClickListener(v -> {
            tvJogadaComputador.setText("Computador: ---");
            tvResultado.setText("Faça sua escolha!");
        });

        // Botão para mostrar placar final e encerrar
        btnFinalizar.setOnClickListener(v -> mostrarResultadoFinal());
    }

    private void jogar(String escolhaJogador) {
        String escolhaComputador = opcoes[new Random().nextInt(3)];
        tvJogadaComputador.setText("Computador: " + escolhaComputador);

        String resultado;
        if (escolhaJogador.equals(escolhaComputador)) {
            resultado = "Empate!";
        } else if (
                (escolhaJogador.equals("Pedra") && escolhaComputador.equals("Tesoura")) ||
                        (escolhaJogador.equals("Papel") && escolhaComputador.equals("Pedra")) ||
                        (escolhaJogador.equals("Tesoura") && escolhaComputador.equals("Papel"))
        ) {
            resultado = "Você venceu!";
            pontosJogador++;
        } else {
            resultado = "Você perdeu!";
            pontosComputador++;
        }

        tvResultado.setText(resultado);
        tvPlacarJogador.setText(String.valueOf(pontosJogador));
        tvPlacarComputador.setText(String.valueOf(pontosComputador));
    }

    private void mostrarResultadoFinal() {
        String mensagem = "Fim do Jogo!\n\nJogador: " + pontosJogador + "\nComputador: " + pontosComputador;

        new AlertDialog.Builder(this)
                .setTitle("Resultado Final")
                .setMessage(mensagem)
                .setPositiveButton("Jogar de novo", (dialog, which) -> {
                    pontosJogador = 0;
                    pontosComputador = 0;
                    resetarInterface();
                })
                .setNegativeButton("Sair", (dialog, which) -> finish())
                .show();
    }

    private void resetarInterface() {
        tvPlacarJogador.setText("0");
        tvPlacarComputador.setText("0");
        tvJogadaComputador.setText("Computador: ---");
        tvResultado.setText("Faça sua escolha!");
    }
}