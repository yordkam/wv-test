#include <jni.h>
#include <string>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_wv_test_service_JNIProvider_getApiBaseUrl(JNIEnv *env, jobject thiz) {
    std::string apiBaseUrl = "https://wv-interview.web.app/";
    return env->NewStringUTF(apiBaseUrl.c_str());
}
