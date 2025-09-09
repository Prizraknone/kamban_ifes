package com.luiz.kambam.ui.theme



import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.seunome.task.databinding.FragmentDoingBinding

class DoingFragment : Fragment() {
    private var _b: FragmentDoingBinding? = null
    private val binding get() = _b!!
    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentDoingBinding.inflate(i, c, false); return binding.root
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
