package com.luiz.kambam.ui.theme


import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayoutMediator
import com.seunome.task.R
import com.seunome.task.adapter.ViewPagerAdapter
import com.seunome.task.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _b: FragmentHomeBinding? = null
    private val binding get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentHomeBinding.inflate(i, c, false)
        return binding.root
    }

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        initTabs()
    }

    private fun initTabs() {
        val pager = ViewPagerAdapter(requireActivity())
        pager.addFragment(TodoFragment(), R.string.status_task_todo)
        pager.addFragment(DoingFragment(), R.string.status_task_doing)
        pager.addFragment(DoneFragment(), R.string.status_task_done)

        binding.viewPager.adapter = pager
        binding.viewPager.offscreenPageLimit = 3

        TabLayoutMediator(binding.tabs, binding.viewPager) { tab, position ->
            tab.text = getString(pager.getTitle(position))
        }.attach()
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
