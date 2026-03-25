package eia.academy.eiacare.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;

import eia.academy.eiacare.R;

public class RegisterFragment extends Fragment {

    private TextInputEditText etEmail, etPassword, etConfirmPassword;
    private Button btnRegister, btnGoogleRegister;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_register, container, false);
        etEmail = view.findViewById(R.id.etEmailRegister);
        etPassword = view.findViewById(R.id.etPasswordRegister);
        etConfirmPassword = view.findViewById(R.id.etConfirmPassword);
        btnRegister = view.findViewById(R.id.btnRegister);
        btnGoogleRegister = view.findViewById(R.id.btnGoogleRegister);

        btnRegister.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirm = etConfirmPassword.getText().toString().trim();
            if (!email.isEmpty() && !password.isEmpty() && !confirm.isEmpty()) {
                if (password.equals(confirm)) {
                    ((MainActivity) requireActivity()).registerWithEmail(email, password);
                } else {
                    Toast.makeText(getContext(), "كلمة المرور غير متطابقة", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(getContext(), "يرجى ملء جميع الحقول", Toast.LENGTH_SHORT).show();
            }
        });

        btnGoogleRegister.setOnClickListener(v -> ((MainActivity) requireActivity()).signInWithGoogle());
        return view;
    }
}