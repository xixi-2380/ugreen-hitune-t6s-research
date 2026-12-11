package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class R3 implements com.google.common.base.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Synchronized$SynchronizedTable f21735b;

    public /* synthetic */ R3(Synchronized$SynchronizedTable synchronized$SynchronizedTable, int i3) {
        this.f21734a = i3;
        this.f21735b = synchronized$SynchronizedTable;
    }

    @Override // com.google.common.base.p
    public final Object apply(Object obj) {
        switch (this.f21734a) {
            case 0:
                break;
        }
        return new Synchronized$SynchronizedMap((Map) obj, this.f21735b.mutex);
    }
}
