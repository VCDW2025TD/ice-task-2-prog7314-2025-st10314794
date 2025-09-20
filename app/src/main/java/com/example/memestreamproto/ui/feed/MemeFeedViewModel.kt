package com.example.memestreamproto.ui.feed

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.memestreamproto.db.entities.MemeEntity
import com.example.memestreamproto.db.repository.MemeRepository

class MemeFeedViewModel(
    private val repository: MemeRepository,
    private val context: Context
) : ViewModel() {


    private val _memes = MutableLiveData<List<MemeEntity>>()
    val memes: LiveData<List<MemeEntity>> = _memes

//    fun loadMemes() {
//        viewModelScope.launch {
//            val online = isOnline(context)
//            val result = repository.fetchMemes(online)
//            _memes.postValue(result)
//        }
//    }

}