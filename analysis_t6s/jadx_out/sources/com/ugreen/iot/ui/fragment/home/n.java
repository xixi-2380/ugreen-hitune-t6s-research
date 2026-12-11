package com.ugreen.iot.ui.fragment.home;

import com.facebook.react.bridge.Promise;
import com.tencent.mars.xlog.Log;
import com.ugreen.iot.adapter.G;
import com.ugreen.rnmodule.ear.UGRNDataManagerModule;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.InterfaceC2135y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends kotlin.coroutines.a implements InterfaceC2135y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28766b = 0;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28767d;

    /* JADX WARN: Illegal instructions before constructor call */
    public n(UGRNDataManagerModule uGRNDataManagerModule, Promise promise) {
        C2134x c2134x = C2134x.f35417a;
        this.c = uGRNDataManagerModule;
        this.f28767d = promise;
        super(c2134x);
    }

    @Override // kotlinx.coroutines.InterfaceC2135y
    public final void F(Throwable exception, kotlin.coroutines.h context) {
        int i3 = this.f28766b;
        Object obj = this.f28767d;
        Object obj2 = this.c;
        switch (i3) {
            case 0:
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.e("DevicesFragment", "排序设备列表失败: " + exception.getMessage());
                exception.printStackTrace();
                G g3 = ((DevicesFragment) obj2).k;
                if (g3 != null) {
                    g3.a(kotlin.collections.s.t0((CopyOnWriteArrayList) obj), null);
                }
                break;
            default:
                kotlin.jvm.internal.h.g(context, "context");
                kotlin.jvm.internal.h.g(exception, "exception");
                ((UGRNDataManagerModule) obj2).handleExceptionSafely((Promise) obj, exception);
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n(DevicesFragment devicesFragment, CopyOnWriteArrayList copyOnWriteArrayList) {
        C2134x c2134x = C2134x.f35417a;
        this.c = devicesFragment;
        this.f28767d = copyOnWriteArrayList;
        super(c2134x);
    }
}
