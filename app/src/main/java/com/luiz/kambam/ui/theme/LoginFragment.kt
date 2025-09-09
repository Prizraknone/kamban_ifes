package com.luiz.kambam.ui.theme


import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.seunome.task.R
import com.seunome.task.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _binding = FragmentLoginBinding.inflate(i, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, s: Bundle?) {
        super.onViewCreated(view, s)
        initListeners()
    }

    private fun initListeners() {
        binding.txtCreateAccount.setOnClickListener {
            findNavController().navigate(R.id.action_login_to_register)
        }
        binding.txtRecoverAccount.setOnClickListener {
            findNavController().navigate(R.id.action_login_to_recover)
        }
        binding.btnLogin.setOnClickListener {
            if (validateData()) {
                binding.progressBar.visibility = View.VISIBLE
                // aqui você chamaria sua API/autenticação...
                findNavController().navigate(R.id.action_login_to_home)
            }
        }
    }

    private fun validateData(): Boolean {
        val email = binding.edtEmail.text?.toString()?.trim().orEmpty()
        val pass = binding.edtPassword.text?.toString()?.trim().orEmpty()
        if (email.isEmpty() || !email.contains("@")) {
            Toast.makeText(requireContext(), "E-mail inválido", Toast.LENGTH_SHORT).show()
            return false
        }
        if (pass.length < 6) {
            Toast.makeText(requireContext(), "Senha deve ter 6+ caracteres", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
