package com.ugreen.iot.ui;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f28672a;

    public e(MainActivity mainActivity) {
        this.f28672a = mainActivity;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        MainActivity mainActivity = this.f28672a;
        return R5.a.l(Integer.valueOf(MainActivity.C(mainActivity, (String) obj)), Integer.valueOf(MainActivity.C(mainActivity, (String) obj2)));
    }
}
