package F8;

import io.reactivex.rxjava3.internal.observers.LambdaObserver;
import java.io.Serializable;
import java.net.HttpURLConnection;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Ob.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f1741b;

    public /* synthetic */ j(int i3, Serializable serializable) {
        this.f1740a = i3;
        this.f1741b = serializable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ob.f
    public final void cancel() {
        switch (this.f1740a) {
            case 0:
                ((LambdaObserver) this.f1741b).dispose();
                break;
            default:
                Ref$ObjectRef connection = (Ref$ObjectRef) this.f1741b;
                kotlin.jvm.internal.h.g(connection, "$connection");
                try {
                    ((HttpURLConnection) connection.element).disconnect();
                } catch (Exception e10) {
                    Ne.d.f3853a.m(e10);
                }
                break;
        }
    }
}
