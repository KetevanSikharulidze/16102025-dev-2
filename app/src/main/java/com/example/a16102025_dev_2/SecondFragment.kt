package com.example.a16102025_dev_2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

class SecondFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_second, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //ნავიგაციის ვარიანტი
        val nameTV = view.findViewById<TextView>(R.id.secondFragmentNameInputTV)

        nameTV.text = SecondFragmentArgs.fromBundle(requireArguments()).name

    }

    companion object {
        @JvmStatic
        fun newInstance() = SecondFragment()
    }
}