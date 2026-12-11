package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f20416b;

    public a(Context context, int i3) {
        this.f20415a = i3;
        this.f20416b = new e(new File(context.getApplicationInfo().nativeLibraryDir), i3);
    }

    @Override // com.facebook.soloader.t
    public final u a(Context context) {
        this.f20416b = new e(new File(context.getApplicationInfo().nativeLibraryDir), this.f20415a | 1);
        return this;
    }

    @Override // com.facebook.soloader.u
    public final String b() {
        return "ApplicationSoSource";
    }

    @Override // com.facebook.soloader.u
    public final int c(String str, int i3, StrictMode.ThreadPolicy threadPolicy) {
        return this.f20416b.c(str, i3, threadPolicy);
    }

    @Override // com.facebook.soloader.u
    public final void d(int i3) {
        this.f20416b.getClass();
    }

    @Override // com.facebook.soloader.u
    public final String toString() {
        return "ApplicationSoSource[" + this.f20416b.toString() + "]";
    }
}
