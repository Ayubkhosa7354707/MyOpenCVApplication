#include <jni.h>
#include <string>
#include <android/log.h>
#include <opencv2/opencv.hpp>
#include <opencv2/core.hpp>
#include <opencv2/imgproc.hpp>
#include <opencv2/features.hpp>
#include <vector>
#include <android/asset_manager.h>
#include <android/asset_manager_jni.h>


using namespace std;
using namespace cv;


#define LOG_TAG "AYUB"
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, LOG_TAG, __VA_ARGS__)
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)


extern "C"
JNIEXPORT jint JNICALL
Java_com_ayub_khosa_myopencvapplication_MathUtils_nativeAdd(JNIEnv *env, jclass clazz, jint a, jint b) {
    LOGI("Native add called with %d and %d", a, b);
    return a + b;
}
extern "C"
JNIEXPORT jintArray JNICALL
Java_com_ayub_khosa_myopencvapplication_MathUtils_negative_1bitmap(JNIEnv *env, jclass clazz, jintArray pixels, jint width, jint height) {
    LOGI("Native negative_bitmap called with  " );
    LOGI("Native negative_bitmap called    ");

    jsize pixelslength = env->GetArrayLength(pixels);
    jint *pixeldata = env->GetIntArrayElements(pixels, nullptr);
    LOGI("Native negative_bitmap  pixelslength  =>   %d", pixelslength);
    LOGI("Native negative_bitmap  pixeldata     =>   %d", *pixeldata);

    jintArray resultpixels = env->NewIntArray(pixelslength);
    jsize resultpixelslength = env->GetArrayLength(resultpixels);
    jint *resultpixelsdata = env->GetIntArrayElements(resultpixels, nullptr);
    LOGI("Native negative_bitmap  resultpixelslength   =>   %d", resultpixelslength);
    LOGI("Native negative_bitmap  resultpixelsdata     =>   %d", *resultpixelsdata);

    for (int i = 0; i < pixelslength; ++i) {


        jint pixel = pixeldata[i];
        jint r = (pixel >> 0) & 0xFF;
        jint g = (pixel >> 8) & 0xFF;
        jint b = (pixel >> 16) & 0xFF;
        jint a = (pixel >> 24) & 0xFF;

        r = 255 - r;
        g = 255 - g;
        b = 255 - b;

        jint newpixel = ((a & 0xFF) << 24) |
                ((r & 0xFF) << 16) |
                ((g & 0xFF) << 8) |
                (b & 0xFF);
//        pixeldata[i] = pixel;
        resultpixelsdata[i] = newpixel;
    }


    // Set the processed resultpixelsdata to the new array
    env->SetIntArrayRegion(resultpixels, 0, resultpixelslength, resultpixelsdata);

    // Release the original array
    env->ReleaseIntArrayElements(pixels, pixeldata, 0);

    return resultpixels;




}
extern "C"
JNIEXPORT void JNICALL
Java_com_ayub_khosa_myopencvapplication_MathUtils_findfeatures(JNIEnv *env, jclass clazz, jlong addrGray, jlong addrRgba) {
    LOGI("Native findfeatures called with  " );

    Mat& mGr  = *(Mat*)addrGray;
    Mat& mRgb = *(Mat*)addrRgba;
    vector<KeyPoint> v;
    Ptr<FeatureDetector> detector = FastFeatureDetector::create(50);
    detector->detect(mGr, v);
    for( unsigned int i = 0; i < v.size(); i++ )
    {
        const KeyPoint& kp = v[i];
        circle(mRgb, Point(kp.pt.x, kp.pt.y), 10, Scalar(255,0,0,255));
    }


}