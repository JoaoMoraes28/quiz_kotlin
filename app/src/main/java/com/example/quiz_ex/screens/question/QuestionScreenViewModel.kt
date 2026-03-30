package com.example.quiz_ex.screens.question

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class QuestionScreenViewModel {
    private val _buttonClicked = MutableLiveData<String>()
    var buttonClicked: LiveData<String> = _buttonClicked

    private val _resultQuestions = MutableLiveData<Int>(0)
    var resultQuestions: LiveData<Int> = _resultQuestions

    fun onButtonClicked(newClicked: String) {
        _buttonClicked.value = newClicked
    }

    fun resultQuestion(index: Int, buttonClicked: String) {
        if (index == 0 && buttonClicked == "b") {
            _resultQuestions.value = _resultQuestions.value!! + 1
            Log.i("ifTeste", "${_resultQuestions.value}")

        } else if (index == 1 && buttonClicked == "a") {
            _resultQuestions.value = _resultQuestions.value!! + 1
            Log.i("2ifTeste", "${_resultQuestions.value}")

        } else if (index == 2 && buttonClicked == "d") {
            _resultQuestions.value = _resultQuestions.value!! + 1
            Log.i("3ifTeste", "${_resultQuestions.value}")

        }
    }

}