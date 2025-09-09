package com.luiz.kambam.ui.theme


import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.seunome.task.R
import com.seunome.task.databinding.FragmentTodoBinding

class TodoFragment : Fragment() {
    private var _b: FragmentTodoBinding? = null
    private val binding get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentTodoBinding.inflate(i, c, false)
        return binding.root
    }

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        binding.actionFloat.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_formTask)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
