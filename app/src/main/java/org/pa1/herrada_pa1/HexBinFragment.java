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
import android.text.TextUtils;

public class HexBinFragment extends Fragment {
    private EditText etHexadecimal;
    private TextView tvResultado;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_hex_bin, container, false);
        etHexadecimal = view.findViewById(R.id.etHexadecimal);
        tvResultado = view.findViewById(R.id.tvResultado);
        Button btnConvertir = view.findViewById(R.id.btnConvertir);

        btnConvertir.setOnClickListener(v -> convertirHexadecimalABinario());
        return view;
    }

    private void convertirHexadecimalABinario() {
        String hexadecimal = etHexadecimal.getText().toString().trim().toUpperCase();
        if (TextUtils.isEmpty(hexadecimal) || !hexadecimal.matches("[0-9A-F]+")) {
            Toast.makeText(getContext(), "Ingresa un número hexadecimal válido (0-9, A-F).", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder binario = new StringBuilder();
        for (char ch : hexadecimal.toCharArray()) {
            int valor = Character.digit(ch, 16);
            binario.append(String.format("%4s", Integer.toBinaryString(valor)).replace(' ', '0'));
        }
        tvResultado.setText("El número binario es: " + binario.toString());
    }
}
