package com.luiz.kambam.ui.theme



import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.seunome.task.databinding.FragmentFormTaskBinding
import com.seunome.task.util.initToolbar

class FormTaskFragment : Fragment() {
    private var _b: FragmentFormTaskBinding? = null
    private val binding get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentFormTaskBinding.inflate(i, c, false)
        return binding.root
    }

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        initToolbar(binding.toolbar, "Nova tarefa")
        // aqui você salvaria a tarefa em repo/banco…
        binding.btnSave.setOnClickListener { requireActivity().onBackPressedDispatcher.onBackPressed() }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
