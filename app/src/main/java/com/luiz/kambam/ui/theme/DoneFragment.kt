package com.luiz.kambam.ui.theme



import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.seunome.task.databinding.FragmentDoneBinding

class DoneFragment : Fragment() {
    private var _b: FragmentDoneBinding? = null
    private val binding get() = _b!!
    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentDoneBinding.inflate(i, c, false); return binding.root
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
