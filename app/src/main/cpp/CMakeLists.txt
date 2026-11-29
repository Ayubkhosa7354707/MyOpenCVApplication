
# Sets the minimum CMake version required for this project.
cmake_minimum_required(VERSION 3.22.1)

# Declares the project name.
project("myopencvapplication")

# Find the OpenCV package
if(NOT OpenCV_DIR)
    get_filename_component(OpenCV_DIR "${CMAKE_CURRENT_SOURCE_DIR}/../../../../opencvsdk/native/jni" REALPATH)
endif()

find_package(OpenCV REQUIRED)

# Creates and names a library, sets it as SHARED
add_library(${CMAKE_PROJECT_NAME} SHARED
    myopencvapplication.cpp)

# Specifies libraries CMake should link to your target library.
target_link_libraries(${CMAKE_PROJECT_NAME}
    ${OpenCV_LIBS}
    android
    log)
