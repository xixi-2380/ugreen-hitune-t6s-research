package com.facebook.soloader;

import android.os.StrictMode;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.bumptech.glide.load.resource.bitmap.y f20421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashSet f20422b;

    @Override // com.facebook.soloader.u
    public final String b() {
        return "DirectSplitSoSource";
    }

    @Override // com.facebook.soloader.u
    public final int c(String str, int i3, StrictMode.ThreadPolicy threadPolicy) {
        String strU;
        HashSet hashSet = this.f20422b;
        if (hashSet == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (!hashSet.contains(str)) {
            return 0;
        }
        HashSet hashSet2 = this.f20422b;
        if (hashSet2 == null || this.f20421a == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (hashSet2.contains(str)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(SoLoader.f20405d.getApplicationInfo().sourceDir);
            sb2.append("!/lib/");
            strU = androidx.compose.foundation.text.o.u(sb2, (String) this.f20421a.f19568b, "/", str);
        } else {
            strU = null;
        }
        strU.getClass();
        System.load(strU);
        return 1;
    }

    @Override // com.facebook.soloader.u
    public final void d(int i3) throws IOException {
        InputStream inputStreamOpen = SoLoader.f20405d.getAssets().open("base.soloader-manifest");
        try {
            this.f20421a = com.bumptech.glide.load.resource.bitmap.y.A(inputStreamOpen);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            this.f20422b = new HashSet((List) this.f20421a.c);
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
