package org.pa1.herrada_pa1;

import org.pa1.herrada_pa1.R;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.*;

public class AcercaFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView (LayoutInflater inf, @Nullable ViewGroup c, @Nullable Bundle b) {
        return inf.inflate(R.layout.fragment_acerca, c, false);
    }
}
