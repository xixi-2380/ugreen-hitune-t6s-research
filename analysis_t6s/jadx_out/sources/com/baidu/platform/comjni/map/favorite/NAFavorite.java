package com.baidu.platform.comjni.map.favorite;

import android.os.Bundle;
import com.baidu.platform.comjni.JNIBaseApi;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class NAFavorite extends JNIBaseApi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f19115a = 0;

    private native boolean nativeAdd(long j, String str, String str2);

    private native boolean nativeClear(long j);

    private native boolean nativeCloseCache(long j);

    private native long nativeCreate();

    private native boolean nativeDelete(long j);

    private native int nativeGetAll(long j, Bundle bundle);

    private native int nativeGetLength(long j);

    private native int nativeGetRelations(long j, String str, Bundle bundle, int i3);

    private native String nativeGetValue(long j, String str);

    private native boolean nativeIsExist(long j, String str);

    private native boolean nativeLoad(long j, String str, String str2, String str3, int i3, int i10, int i11);

    private native int nativeRelease(long j);

    private native boolean nativeRemove(long j, String str);

    private native boolean nativeResumeCache(long j);

    private native boolean nativeSaveCache(long j);

    private native boolean nativeSetType(long j, int i3);

    private native boolean nativeUpdate(long j, String str, String str2);

    private native boolean nativeUpdateInOrder(long j, String str, String str2);

    public long a() {
        long jNativeCreate = nativeCreate();
        this.f19115a = jNativeCreate;
        return jNativeCreate;
    }

    public int b() {
        return nativeRelease(this.f19115a);
    }

    public boolean c() {
        return nativeClear(this.f19115a);
    }

    public boolean d() {
        return nativeSaveCache(this.f19115a);
    }

    public boolean a(String str, String str2, String str3, int i3, int i10, int i11) {
        return nativeLoad(this.f19115a, str, str2, str3, i3, i10, i11);
    }

    public boolean b(String str, String str2) {
        return nativeUpdate(this.f19115a, str, str2);
    }

    public boolean c(String str) {
        try {
            return nativeIsExist(this.f19115a, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean a(int i3) {
        return nativeSetType(this.f19115a, i3);
    }

    public String b(String str) {
        try {
            return nativeGetValue(this.f19115a, str);
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean a(String str, String str2) {
        return nativeAdd(this.f19115a, str, str2);
    }

    public boolean a(String str) {
        return nativeRemove(this.f19115a, str);
    }

    public int a(Bundle bundle) {
        try {
            return nativeGetAll(this.f19115a, bundle);
        } catch (Throwable unused) {
            return 0;
        }
    }
}
