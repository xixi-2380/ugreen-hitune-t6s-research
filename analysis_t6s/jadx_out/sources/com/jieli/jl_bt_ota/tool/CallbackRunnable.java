package com.jieli.jl_bt_ota.tool;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class CallbackRunnable<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<T> f22808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ICallbackHandler<T> f22809b;

    public CallbackRunnable(ArrayList<T> arrayList, ICallbackHandler<T> iCallbackHandler) {
        this.f22808a = arrayList;
        this.f22809b = iCallbackHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList<T> arrayList = this.f22808a;
        if (arrayList == null || arrayList.isEmpty() || this.f22809b == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.f22808a);
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            this.f22809b.onHandle((T) obj);
        }
    }
}
