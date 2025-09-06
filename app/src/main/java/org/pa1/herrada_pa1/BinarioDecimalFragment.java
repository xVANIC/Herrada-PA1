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

public class BinarioDecimalFragment extends Fragment {
    private EditText etBinario;
    private TextView tvResultado;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_binario_decimal, container, false);
        etBinario = view.findViewById(R.id.etBinario);
        tvResultado = view.findViewById(R.id.tvResultado);
        Button btnConvertir = view.findViewById(R.id.btnConvertir);

        btnConvertir.setOnClickListener(v -> convertirBinarioADecimal());
        return view;
    }

    private void convertirBinarioADecimal() {
        String binario = etBinario.getText().toString().trim();
        if (binario.isEmpty() || !binario.matches("[01]+")) {
            Toast.makeText(getContext(), "Ingresa un número binario válido.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int decimal = Integer.parseInt(binario, 2);
            tvResultado.setText("El número decimal es: " + decimal);
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Error al convertir, número demasiado grande.", Toast.LENGTH_SHORT).show();
        }
    }
}
