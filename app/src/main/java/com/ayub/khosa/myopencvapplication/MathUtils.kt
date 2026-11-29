package com.ayub.khosa.myopencvapplication

import android.graphics.Bitmap

class MathUtils {
    companion object {
        // Load the native library when the class is loaded
        init {
            System.loadLibrary("opencv_java5");
            System.loadLibrary("myopencvapplication")
        }

        /**
         * Adds two integers using native code.
         *
         * @param a First integer
         * @param b Second integer
         * @return Sum of a and b
         */
        @JvmStatic
        private external fun nativeAdd(a: Int, b: Int): Int

        /**
         * Kotlin wrapper for the native add function
         */
        fun add(a: Int, b: Int): Int {
            return nativeAdd(a, b)
        }

        @JvmStatic
        private external fun negative_bitmap(input: IntArray, width: Int, height: Int): IntArray



        @JvmStatic
        private external fun findfeatures(mGray: Long, mRgba: Long)

        fun FindFeatures(mGray: Long, mRgba: Long) {
            findfeatures(mGray, mRgba)

        }
        fun negative_Bitmap(bitmap: Bitmap): Bitmap {
            var width = bitmap.width
            var height = bitmap.height
            PrintLogs.printInfo("negative_Bitmap width " + width + " height " + height )
            val pixels = bitmap_to_intarray(bitmap, width, height)
            val resultArry = negative_bitmap(pixels, width, height)
            PrintLogs.printInfo("negative_Bitmap width " + width + " height " + height+" resultArry size "+resultArry.size )
            val resultbitmap = intarray_to_bitmap(resultArry,width,height)
            PrintLogs.printInfo("negative_Bitmap resultbitmap-> width " + resultbitmap.width + " height " + resultbitmap.height )
            return resultbitmap
        }
        private fun bitmap_to_intarray(bitmap: Bitmap, width: Int, height: Int): IntArray {
            val pixels = IntArray(width * height)
            bitmap.getPixels(pixels, 0, width, 0, 0, width, height)
            PrintLogs.printInfo("bitmap_to_intarray width " + width + " height " + height + "  Pixels size " + pixels.size)
            return pixels

        }

        private fun intarray_to_bitmap(arraypixels: IntArray, width: Int, height: Int): Bitmap {
            val resultbitmap = Bitmap.createBitmap(arraypixels, width, height, Bitmap.Config.ARGB_8888)
            return resultbitmap

        }





    }
}