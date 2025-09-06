package org.pa1.herrada_pa1;

import org.pa1.herrada_pa1.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import java.util.Locale;

public class TrianguloFragment extends Fragment {
    private EditText etLadoA, etLadoB, etLadoC;
    private TextView tvResultado;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_triangulo, container, false);
        etLadoA = view.findViewById(R.id.etLadoA);
        etLadoB = view.findViewById(R.id.etLadoB);
        etLadoC = view.findViewById(R.id.etLadoC);
        tvResultado = view.findViewById(R.id.tvResultado);
        Button btnCalcular = view.findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(v -> calcularArea());
        return view;
    }

    private void calcularArea() {
        try {
            double a = Double.parseDouble(etLadoA.getText().toString());
            double b = Double.parseDouble(etLadoB.getText().toString());
            double c = Double.parseDouble(etLadoC.getText().toString());

            if (a <= 0 || b <= 0 || c <= 0) {
                Toast.makeText(getContext(), "Los lados deben ser números positivos.", Toast.LENGTH_SHORT).show();
                return;
            }
            if (a + b <= c || a + c <= b || b + c <= a) {
                Toast.makeText(getContext(), "Los lados no forman un triángulo válido.", Toast.LENGTH_SHORT).show();
                return;
            }

            double s = (a + b + c) / 2;
            double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
            tvResultado.setText(String.format(Locale.getDefault(), "El área del triángulo es: %.4f", area));
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Ingresa valores numéricos válidos.", Toast.LENGTH_SHORT).show();
        }
    }
}
