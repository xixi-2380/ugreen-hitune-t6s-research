package com.baidu.mshield.rp;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f18390a;

    public a(Receiver receiver, Context context) {
        this.f18390a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(this.f18390a);
        com.baidu.mshield.utility.a.a(this.f18390a, aVarA.v() * 3600000);
        aVarA.a(System.currentTimeMillis());
    }
}
