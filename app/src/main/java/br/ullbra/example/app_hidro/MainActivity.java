package br.ullbra.example.app_hidro;

import android.os.Bundle;
import android.view.View; // IMPORTANTE: adicionar esta linha
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RadioGroup rdAtividade;
    EditText txtPeso, txtIdade, txtQuantidade;
    Button btnCalcular;
    TextView txtMeta, txtRestante, txtSugestao;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        txtPeso = findViewById(R.id.edtPeso);
        txtIdade = findViewById(R.id.edtIdade);
        txtQuantidade = findViewById(R.id.edtQuantidade);
        btnCalcular = findViewById(R.id.btnCalcular);
        txtMeta = findViewById(R.id.txtMeta);
        txtRestante = findViewById(R.id.txtRestante);
        txtSugestao = findViewById(R.id.txtSugestao);
        rdAtividade = findViewById(R.id.rdAtividade);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                // Verifica se os campos foram preenchidos
                if (txtPeso.getText().toString().isEmpty() ||
                        txtIdade.getText().toString().isEmpty() ||
                        txtQuantidade.getText().toString().isEmpty()) {
                    txtSugestao.setText("Por favor, preencha todos os campos.");
                    return;
                }


                // Coleta os dados inseridos
                double peso = Double.parseDouble(txtPeso.getText().toString());
                int idade = Integer.parseInt(txtIdade.getText().toString());
                int quantidadeAtual = Integer.parseInt(txtQuantidade.getText().toString());
                if (idade >= 18) {
                    // Calcula consumo base
                    int consumoBase = (int) (peso * 35);

                    // Verifica o nível de atividade
                    int extra = 0;
                    int checkedId = rdAtividade.getCheckedRadioButtonId();
                    if (checkedId == R.id.rdSedentario) {
                        extra = 0;
                    } else if (checkedId == R.id.rdModerado) {
                        extra = 300;
                    } else if (checkedId == R.id.rdIntenso) {
                        extra = 600;
                    }

                    int consumoTotal = consumoBase + extra;
                    int restante = consumoTotal - quantidadeAtual;

                    // Exibe os resultados
                    txtMeta.setText("Meta diária: " + consumoTotal + " ml");
                    txtRestante.setText("Faltam: " + Math.max(restante, 0) + " ml");

                    // Sugestão
                    if (restante > 0) {
                        txtSugestao.setText("Continue se hidratando!");
                    } else {
                        txtSugestao.setText("Parabéns! Meta atingida.");
                    }

                } else {
                    // Mostra um AlertDialog informando que o usuário é menor de idade
                    new android.app.AlertDialog.Builder(MainActivity.this)
                            .setTitle("Aviso")
                            .setMessage("Este aplicativo é recomendado para maiores de 18 anos.")
                            .setPositiveButton("OK", null)
                            .show();
                }
            }
        });
    }
}



