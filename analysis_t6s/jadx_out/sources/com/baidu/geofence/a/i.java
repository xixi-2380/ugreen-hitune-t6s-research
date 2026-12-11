package com.baidu.geofence.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f15972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ArrayList f15973b;
    final /* synthetic */ f c;

    public i(f fVar, int i3, ArrayList arrayList) {
        this.c = fVar;
        this.f15972a = i3;
        this.f15973b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.c.f15969z != null) {
            this.c.f15969z.a(this.f15972a, this.f15973b);
        }
    }
}
