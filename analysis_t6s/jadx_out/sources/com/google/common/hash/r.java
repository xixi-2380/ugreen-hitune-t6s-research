package com.google.common.hash;

import com.google.common.base.C;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f22009a;

    static {
        C qVar;
        try {
            new LongAdder();
            qVar = new p();
        } catch (Throwable unused) {
            qVar = new q();
        }
        f22009a = qVar;
    }
}
