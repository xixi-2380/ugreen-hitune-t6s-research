package com.jieli.jl_filebrowse.tool;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class CallbackRunnable<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<T> f22987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CallbackImpl<T> f22988b;

    public CallbackRunnable(ArrayList<T> arrayList, CallbackImpl<T> callbackImpl) {
        this.f22987a = arrayList;
        this.f22988b = callbackImpl;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList<T> arrayList = this.f22987a;
        if (arrayList == null || this.f22988b == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.f22987a).iterator();
        while (it.hasNext()) {
            this.f22988b.onCallback((T) it.next());
        }
    }
}
