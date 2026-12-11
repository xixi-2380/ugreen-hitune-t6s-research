package com.jieli.jl_rcsp.impl;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23124b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f23123a = i3;
        this.f23124b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f23123a) {
            case 0:
                return ((DataTransferOpImpl) this.f23124b).a(message);
            case 1:
                return ((NetworkOpImpl) this.f23124b).a(message);
            default:
                return ((RTCOpImpl) this.f23124b).a(message);
        }
    }
}
