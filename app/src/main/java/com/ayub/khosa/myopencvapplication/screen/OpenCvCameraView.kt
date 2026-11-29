package com.ayub.khosa.myopencvapplication.screen



import android.view.SurfaceView
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.ayub.khosa.myopencvapplication.viewmodel.HomeViewModel
import org.opencv.android.CameraBridgeViewBase
import org.opencv.android.JavaCameraView
import org.opencv.core.Mat
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun OpenCvCameraView(modifier: Modifier, init: (JavaCameraView) -> Unit = {}) {

    val viewModel: HomeViewModel = hiltViewModel()
    AndroidView(factory = {


        val view = JavaCameraView(it,org.opencv.android.CameraBridgeViewBase.CAMERA_ID_FRONT )
        view.visibility = SurfaceView.VISIBLE
        view.setCvCameraViewListener(object : CameraBridgeViewBase.CvCameraViewListener2 {
            var mwidth=0
            var mheight =0
            override fun onCameraViewStarted(width: Int, height: Int) {
                mwidth=width
                mheight=height
            }

            override fun onCameraViewStopped() {
            }

            override fun onCameraFrame(inputFrame: CameraBridgeViewBase.CvCameraViewFrame): Mat {
//                onUpdate(inputFrame)

                val  mRgba :Mat = inputFrame.rgba()
                val  mGray :Mat = inputFrame.gray();
                val   mProcessed :Mat = inputFrame.rgba()

                viewModel.FindFeatures(mGray=mGray.getNativeObjAddr(), mRgba = mProcessed.getNativeObjAddr());


                return mProcessed

            }
        })
        init(view)
        view.setCameraPermissionGranted()
        view.enableView()
        view
    }, modifier.fillMaxSize()
    )


}

