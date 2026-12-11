package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23132b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f23133d;

    public /* synthetic */ e(int i3, Object obj, Object obj2, Object obj3) {
        this.f23131a = i3;
        this.f23132b = obj;
        this.c = obj2;
        this.f23133d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23131a) {
            case 0:
                ((RcspAuth) this.f23132b).lambda$startAuth$0((BluetoothDevice) this.c, (RcspAuth.AuthTask) this.f23133d);
                break;
            case 1:
                ((NetworkOpImpl) this.f23132b).a((String) this.c, (OnOperationCallback) this.f23133d);
                break;
            case 2:
                ((RcspCommandCallback) this.f23132b).onErrCode((BluetoothDevice) this.c, (BaseError) this.f23133d);
                break;
            default:
                ((WatchOpImpl) this.f23132b).a((BluetoothDevice) this.c, (ExternalFlashMsgResponse) this.f23133d);
                break;
        }
    }
}
