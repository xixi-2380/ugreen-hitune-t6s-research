package com.jieli.jl_bt_ota.tool;

import com.jieli.jl_bt_ota.interfaces.CommandCallback;
import com.jieli.jl_bt_ota.model.DataInfo;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.BasePacket;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22892b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22893d;

    public /* synthetic */ i(int i3, Object obj, Object obj2, Object obj3) {
        this.f22891a = i3;
        this.f22892b = obj;
        this.c = obj2;
        this.f22893d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22891a) {
            case 0:
                ((DataHandler.DataHandlerThread) this.f22892b).a((BasePacket) this.c, (CommandCallback) this.f22893d);
                break;
            default:
                ((DataHandlerModify) this.f22892b).b((DataInfo) this.c, (BaseError) this.f22893d);
                break;
        }
    }
}
