package com.ngen.styletock.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.ngen.styletock.ui.fragment.home.vpager.GiftsFragment
import com.ngen.styletock.ui.fragment.home.vpager.KidsFragment
import com.ngen.styletock.ui.fragment.home.vpager.TShirtsFragment
import com.ngen.styletock.ui.fragment.home.vpager.WatchesFragment

class ViewPagerAdapter(fragmentManager: Fragment) : FragmentStateAdapter(fragmentManager) {
    override fun getItemCount(): Int = 4

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> TShirtsFragment()
            1 -> WatchesFragment()
            2 -> KidsFragment()
            3 -> GiftsFragment()
            else -> TShirtsFragment()

        }
    }
}