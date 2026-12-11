package com.facebook.react.uimanager;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f20376b;

    public /* synthetic */ a(int i3, ArrayList arrayList) {
        this.f20375a = i3;
        this.f20376b = arrayList;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f20375a) {
            case 0:
                return ViewManagerRegistry.invalidate$lambda$9(this.f20376b);
            default:
                return ViewManagerRegistry.onTrimMemory$lambda$12(this.f20376b);
        }
    }
}
