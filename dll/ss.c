#include<jni.h>
#include<stdio.h>
#include"ss.h"
JNIEXPORT int JNICALL Java_ss_add1(JNIEnv *env ,jobject obj,jint a, jint b){
    printf("\n%d + %d=%d\n",a,b,(a+b));
    return a+b;
}
JNIEXPORT int JNICALL Java_ss_sub1(JNIEnv *env ,jobject obj,jint a, jint b){
    printf("\n%d - %d=%d\n",a,b,(a-b));
    return a-b;
}
JNIEXPORT int JNICALL Java_ss_mult1(JNIEnv *env ,jobject obj,jint a, jint b){
    printf("\n%d * %d=%d\n",a,b,(a*b));
    return a*b;
}
JNIEXPORT int JNICALL Java_ss_div1(JNIEnv *env ,jobject obj,jint a, jint b){
    printf("\n%d / %d=%d\n",a,b,(a/b));
    return a/b;
}
