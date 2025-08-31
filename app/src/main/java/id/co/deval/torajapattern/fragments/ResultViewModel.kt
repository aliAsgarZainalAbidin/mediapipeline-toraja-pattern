package id.co.deval.torajapattern.fragments

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.co.deval.torajapattern.R
import id.co.deval.torajapattern.util.PatternType
import id.co.deval.torajapattern.util.jsonToMap
import id.co.deval.torajapattern.util.readJsonFromRaw
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ResultViewModel @Inject constructor(): ViewModel() {
    private lateinit var _uri: Uri
    private lateinit var _patternMap: Map<String, String>

    private val _patternList = MutableStateFlow<List<PatternType>>(emptyList())
    val patternList = _patternList.asStateFlow()

    private val _currentActivePattern = MutableStateFlow<PatternType?>(null)
    val currentActivePattern: StateFlow<PatternType?> = _currentActivePattern

    val patternMap: Map<String, String> get() = _patternMap
    val currentUri: Uri get() = _uri

    fun setPatternList(patterns: List<PatternType>) {
        val dummyPatternList = patternMap.map {
            PatternType(
                name = it.key,
                desc = it.value,
                conf = null
            )
        }.toList()

        val detectedPatterns = patterns.map { pattern ->
            val samePattern = dummyPatternList.find { it.name.lowercase() == pattern.name.lowercase() }
            if( samePattern != null){
                PatternType(
                    name = samePattern.name,
                    desc = samePattern.desc,
                    conf = pattern.conf,
                    bitmap = pattern.bitmap
                )
            } else {
                pattern
            }
        }
        _patternList.value = detectedPatterns

        if (patterns.isNotEmpty()) {
            _currentActivePattern.value = patterns[0]
        }
    }

    fun setUri(uri: Uri) {
        _uri = uri
    }

    fun loadPatternLabels(appContext: Context) {
        viewModelScope.launch {
            val jsonString = readJsonFromRaw(appContext, R.raw.label)
            if (jsonString != null) {
                _patternMap = jsonToMap(jsonString)
            }
        }
    }

    fun updateActivePattern(position: Int) {
        if (position >= 0 && position < _patternList.value.size) {
            _currentActivePattern.value = _patternList.value[position]
        }
    }

    companion object {
        const val TAG = "ResultViewModel"
    }
}