package com.ugreen.iot.base;

import androidx.fragment.app.M;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static final d c = a.f28342a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28347a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f28348b = new ArrayList();

    public final M a() {
        WeakReference weakReference = (WeakReference) kotlin.collections.s.M0(this.f28348b);
        if (weakReference != null) {
            return (M) weakReference.get();
        }
        return null;
    }
}
