package C4;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f564b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f565a;

    public C(Handler handler) {
        this.f565a = handler;
    }

    public static B b() {
        B b10;
        ArrayList arrayList = f564b;
        synchronized (arrayList) {
            try {
                b10 = arrayList.isEmpty() ? new B() : (B) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return b10;
    }

    public final B a(int i3, Object obj) {
        B b10 = b();
        b10.f563a = this.f565a.obtainMessage(i3, obj);
        return b10;
    }

    public final boolean c(int i3) {
        return this.f565a.sendEmptyMessage(i3);
    }
}
