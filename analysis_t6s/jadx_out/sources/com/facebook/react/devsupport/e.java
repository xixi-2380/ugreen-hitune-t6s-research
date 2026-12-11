package com.facebook.react.devsupport;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CxxInspectorPackagerConnection.WebSocketDelegate f20267b;

    public /* synthetic */ e(CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate, int i3) {
        this.f20266a = i3;
        this.f20267b = webSocketDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20266a) {
            case 0:
                CxxInspectorPackagerConnection$DelegateImpl$connectWebSocket$webSocket$1.onClosed$lambda$3(this.f20267b);
                break;
            default:
                this.f20267b.didOpen();
                break;
        }
    }
}
