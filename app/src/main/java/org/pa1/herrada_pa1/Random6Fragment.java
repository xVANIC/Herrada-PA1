package org.pa1.herrada_pa1;

import org.pa1.herrada_pa1.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import java.util.Random;

public class Random6Fragment extends Fragment {
    private TextView tvResultado;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_random6, container, false);
        tvResultado = view.findViewById(R.id.tvResultado);
        Button btnGenerar = view.findViewById(R.id.btnGenerar);

        btnGenerar.setOnClickListener(v -> generarNumero());
        return view;
    }

    private void generarNumero() {
        Random random = new Random();
        int numero = 100000 + random.nextInt(900000);
        String sNumero = String.valueOf(numero);
        int impares = 0;
        for (char c : sNumero.toCharArray()) {
            int digito = Character.getNumericValue(c);
            if (digito % 2 != 0) {
                impares++;
            }
        }

        String mensaje = "Número generado: " + sNumero + "\n"
                + "Cantidad de dígitos impares: " + impares + "\n"
                + (impares == 3 ? "Resultado: es correcto" : "Resultado: no es correcto");

        tvResultado.setText(mensaje);
    }
}
