package com.ayub.khosa.myopencvapplication.viewmodel


import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import com.ayub.khosa.myopencvapplication.MathUtils
import com.ayub.khosa.myopencvapplication.PrintLogs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(kotlinx.coroutines.FlowPreview::class)
@HiltViewModel
class HomeViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ImageUiState())
    val uiState: StateFlow<ImageUiState> = _uiState.asStateFlow()

    fun setBitmap(bitmap: Bitmap?) {
        PrintLogs.printInfo(" setBitmap in Homeview model  ")
        _uiState.update { it.copy(bitmap = bitmap, isLoading = false) }
    }


    fun setToast(string: String) {
        _uiState.update { it.copy(toastMessage = string) }
    }

    fun setLoading(isloading: Boolean) {
        _uiState.update { it.copy(isLoading = isloading) }
    }


    fun getdata() {
        // Inclusive range: generates a number from 1 to 10 (including 10)
        val randomInt = (1..10).random()

        PrintLogs.printInfo(" " + MathUtils.add(randomInt, randomInt))
        setToast(" " + MathUtils.add(randomInt, randomInt) + " ")
    }


     fun FindFeatures(
        mGray: Long,
        mRgba: Long
    ) =viewModelScope.launch(Dispatchers.IO) {
         try {

             MathUtils.FindFeatures(mGray,mRgba)
         } catch (e: Exception) {
             e.printStackTrace()
             PrintLogs.printE("negative_Bitmap  Exception " + e.message)
         }

    }


    @SuppressLint("SuspiciousIndentation")
    fun negative_Bitmap(bitmap: Bitmap?) =
        viewModelScope.launch(Dispatchers.IO) {
            try {
                if (bitmap != null) {
                    setLoading(true)
                    setBitmap(null)
                    val processedbitmap = MathUtils.negative_Bitmap(bitmap)
                    PrintLogs.printInfo("processImage negative_Bitmap-> width " + processedbitmap.width + " height " + processedbitmap.height)
                    setBitmap(processedbitmap)
                } else {
                    setToast(" bitmap is empty ")
                }
            } catch (e: Exception) {
                e.printStackTrace()
                PrintLogs.printE("negative_Bitmap  Exception " + e.message)
            }
        }

}


data class ImageUiState(
    val bitmap: Bitmap? = null,
    val toastMessage: String = "",
    val isLoading: Boolean = false
)