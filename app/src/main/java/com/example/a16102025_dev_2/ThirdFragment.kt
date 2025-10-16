package com.example.a16102025_dev_2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button

class ThirdFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_third, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val button = view.findViewById<Button>(R.id.finishBtn)

        button.setOnClickListener {

            //parentFragmentTransaction ვარიანტი
           replaceFragment(FirstFragment.newInstance())

        }

    }

    //parentFragmentTransaction ვარიანტი
    private fun replaceFragment(f: Fragment){
        parentFragmentManager.beginTransaction().replace(
            R.id.fragmentContainerView, f
        ).commit()
    }

    companion object {
        @JvmStatic
        fun newInstance() = ThirdFragment()
    }
}