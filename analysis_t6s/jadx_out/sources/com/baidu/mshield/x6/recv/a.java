package com.baidu.mshield.x6.recv;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends com.baidu.mshield.x6.e.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f18586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f18587b;

    public a(MyReceiver myReceiver, Context context, Intent intent) {
        this.f18586a = context;
        this.f18587b = intent;
    }

    @Override // com.baidu.mshield.x6.e.a.a
    public void a() {
        MyReceiver.a(this.f18586a, this.f18587b);
    }
}
