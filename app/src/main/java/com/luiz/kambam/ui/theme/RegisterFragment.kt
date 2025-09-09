package com.luiz.kambam.ui.theme


import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.seunome.task.databinding.FragmentRegisterBinding
import com.seunome.task.util.initToolbar

class RegisterFragment : Fragment() {
    private var _b: FragmentRegisterBinding? = null
    private val binding get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentRegisterBinding.inflate(i, c, false)
        return binding.root
    }

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        initToolbar(binding.toolbar, "Criar conta")
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
