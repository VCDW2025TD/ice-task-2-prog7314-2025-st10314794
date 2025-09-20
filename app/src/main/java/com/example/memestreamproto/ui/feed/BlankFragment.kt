package com.example.memestreamproto.ui.feed

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.memestreamproto.R

class BlankFragment : Fragment() {

    companion object {
        fun newInstance() = BlankFragment()
    }

//    private val viewModel: MemeFeedViewModel by viewModels()
        private lateinit var viewModel: MemeFeedViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        viewModel()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_blank, container, false)
    }
}