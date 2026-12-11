package com.jieli.jl_bt_ota.tool;

import com.jieli.jl_bt_ota.interfaces.CommandCallback;
import com.jieli.jl_bt_ota.model.DataInfo;
import com.jieli.jl_bt_ota.model.base.CommandBase;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22890b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h(int i3, Object obj, Object obj2) {
        this.f22889a = i3;
        this.f22890b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22889a) {
            case 0:
                ((DataHandler.DataHandlerThread) this.f22890b).a((CommandCallback) this.c);
                break;
            default:
                DataHandlerModify.b((DataInfo) this.f22890b, (CommandBase) this.c);
                break;
        }
    }
}
