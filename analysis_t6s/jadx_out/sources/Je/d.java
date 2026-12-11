package Je;

import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f3020b;

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        if (this.f3020b != null) {
            c.c(this.f3019a);
        } else {
            Log.e("VMS_SDK_Observer", "mIdentifierIdClient is null");
        }
    }
}
