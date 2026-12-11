package com.facebook.react.devsupport;

import com.facebook.react.devsupport.interfaces.PackagerStatusCallback;
import com.facebook.react.devsupport.perfmonitor.PerfMonitorUpdateListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20265b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(int i3, Object obj, Object obj2) {
        this.f20264a = i3;
        this.c = obj;
        this.f20265b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20264a) {
            case 0:
                CxxInspectorPackagerConnection$DelegateImpl$connectWebSocket$webSocket$1.onFailure$lambda$0((Throwable) this.c, (CxxInspectorPackagerConnection.WebSocketDelegate) this.f20265b);
                break;
            case 1:
                ((CxxInspectorPackagerConnection.WebSocketDelegate) this.f20265b).didReceiveMessage((String) this.c);
                break;
            case 2:
                ((DefaultDevLoadingViewImplementation) this.c).showInternal((String) this.f20265b);
                break;
            case 3:
                DevSupportManagerBase.reportBundleLoadingFailure$lambda$29((Exception) this.c, (DevSupportManagerBase) this.f20265b);
                break;
            case 4:
                DevSupportManagerBase.isPackagerRunning$lambda$28((DevSupportManagerBase) this.c, (PackagerStatusCallback) this.f20265b);
                break;
            default:
                PerfMonitorOverlayViewManager.onNewFocusedEvent$lambda$4((PerfMonitorOverlayViewManager) this.c, (PerfMonitorUpdateListener.LongTaskEventData) this.f20265b);
                break;
        }
    }

    public /* synthetic */ d(CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate, String str) {
        this.f20264a = 1;
        this.f20265b = webSocketDelegate;
        this.c = str;
    }
}
