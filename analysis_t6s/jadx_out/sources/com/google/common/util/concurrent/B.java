package com.google.common.util.concurrent;

import com.google.common.collect.C1192b2;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f22070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f22071b;

    static {
        C1192b2 c1192b2 = new C1192b2();
        c1192b2.e();
        c1192b2.c();
        f22070a = new M(B.class);
        f22071b = new y();
    }

    public static void a(z zVar) {
        if (zVar.isAcquiredByCurrentThread()) {
            return;
        }
        ArrayList arrayList = (ArrayList) f22071b.get();
        Objects.requireNonNull(arrayList);
        zVar.getLockGraphNode();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
                return;
            }
        }
    }
}
