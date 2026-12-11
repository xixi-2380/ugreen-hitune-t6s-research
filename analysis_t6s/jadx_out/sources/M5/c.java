package M5;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3393a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f3394b;

    public /* synthetic */ c() {
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        N5.b bVar;
        switch (this.f3393a) {
            case 0:
                d dVar = (d) this.f3394b.get();
                if (dVar == null || message.what != 0 || (bVar = (N5.b) message.obj) == null) {
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    try {
                        dVar.a(bVar);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                } else if (TextUtils.isEmpty(null)) {
                    dVar.a(bVar);
                    return;
                } else {
                    bVar.a();
                    throw null;
                }
            default:
                int i3 = message.what;
                if (i3 == -3 || i3 == -2 || i3 == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f3394b.get(), message.what);
                    return;
                } else {
                    if (i3 != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
        }
    }

    public c(Looper looper, d dVar) {
        super(looper);
        this.f3394b = new WeakReference(dVar);
    }
}
