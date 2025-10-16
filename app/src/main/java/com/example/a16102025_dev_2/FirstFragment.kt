package com.example.a16102025_dev_2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController

class FirstFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_first, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nextBtn = view.findViewById<Button>(R.id.firstFragmentNextBtn)
        val inputNameET = view.findViewById<EditText>(R.id.firstFragmentNameInputET)

        //ნავიგაციის ვარიანტი
        val controller = Navigation.findNavController(requireView())

        nextBtn.setOnClickListener {

            val inputName = inputNameET.text.toString()

            controller.navigate(FirstFragmentDirections.actionFirstFragmentToSecondFragment(inputName))
        }

    }

    companion object {
        @JvmStatic
        fun newInstance() = FirstFragment()
    }
}