package Ee;

import com.doubaosdk.doubaoagentsdk.callback.IConnectCallback;
import com.startburst.sdk.api.IConnectionCallback;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements IConnectCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1443b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f1442a = i3;
        this.f1443b = obj;
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IConnectCallback
    public final void onAuthentication() {
        switch (this.f1442a) {
            case 0:
                String str = d.k;
                StringBuilder sb2 = new StringBuilder("onAuthentication--");
                d dVar = (d) this.f1443b;
                sb2.append(dVar.f1450e);
                p169n2.a.b(str, sb2.toString());
                IConnectionCallback iConnectionCallback = dVar.f1450e;
                if (iConnectionCallback != null) {
                    iConnectionCallback.onAuthentication();
                }
                break;
            default:
                String str2 = p082g1.e.j;
                StringBuilder sb3 = new StringBuilder("onAuthentication--");
                p082g1.e eVar = (p082g1.e) this.f1443b;
                sb3.append(eVar.f30472e);
                p169n2.a.b(str2, sb3.toString());
                IConnectionCallback iConnectionCallback2 = eVar.f30472e;
                if (iConnectionCallback2 != null) {
                    iConnectionCallback2.onAuthentication();
                }
                break;
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IConnectCallback
    public final void onIotConnectFailure(String str, int i3) {
        switch (this.f1442a) {
            case 0:
                IConnectionCallback iConnectionCallback = ((d) this.f1443b).f1450e;
                if (iConnectionCallback != null) {
                    iConnectionCallback.onIotConnectFailure(str, i3);
                }
                break;
            default:
                IConnectionCallback iConnectionCallback2 = ((p082g1.e) this.f1443b).f30472e;
                if (iConnectionCallback2 != null) {
                    iConnectionCallback2.onIotConnectFailure(str, i3);
                }
                break;
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IConnectCallback
    public final void onIotConnected() {
        switch (this.f1442a) {
            case 0:
                String str = d.k;
                StringBuilder sb2 = new StringBuilder("onIotConnected--");
                d dVar = (d) this.f1443b;
                sb2.append(dVar.f1450e);
                p169n2.a.b(str, sb2.toString());
                IConnectionCallback iConnectionCallback = dVar.f1450e;
                if (iConnectionCallback != null) {
                    iConnectionCallback.onIotConnected();
                }
                break;
            default:
                String str2 = p082g1.e.j;
                StringBuilder sb3 = new StringBuilder("onIotConnected--");
                p082g1.e eVar = (p082g1.e) this.f1443b;
                sb3.append(eVar.f30472e);
                p169n2.a.b(str2, sb3.toString());
                IConnectionCallback iConnectionCallback2 = eVar.f30472e;
                if (iConnectionCallback2 != null) {
                    iConnectionCallback2.onIotConnected();
                }
                break;
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IConnectCallback
    public final void onIotDisconnected() {
        switch (this.f1442a) {
            case 0:
                p169n2.a.b(d.k, "onIotDisconnected--");
                IConnectionCallback iConnectionCallback = ((d) this.f1443b).f1450e;
                if (iConnectionCallback != null) {
                    iConnectionCallback.onIotDisconnected();
                }
                break;
            default:
                p169n2.a.b(p082g1.e.j, "onIotDisconnected--");
                IConnectionCallback iConnectionCallback2 = ((p082g1.e) this.f1443b).f30472e;
                if (iConnectionCallback2 != null) {
                    iConnectionCallback2.onIotDisconnected();
                }
                break;
        }
    }
}
