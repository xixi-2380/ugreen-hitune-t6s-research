package Y5;

import android.os.Build;
import android.os.Environment;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends a {
    @Override // Y5.b
    public final void a(List permissions) {
        kotlin.jvm.internal.h.g(permissions, "permissions");
        l lVar = this.f6242a;
        lVar.c().o(lVar, this);
    }

    @Override // Y5.b
    public final void request() throws IllegalAccessException, NoSuchFieldException {
        l lVar = this.f6242a;
        if (!lVar.f6273e.contains("android.permission.MANAGE_EXTERNAL_STORAGE") || Build.VERSION.SDK_INT < 30) {
            b();
            return;
        }
        if (Environment.isExternalStorageManager()) {
            b();
            return;
        }
        if (lVar.f6282p == null) {
            b();
            return;
        }
        ArrayList arrayListD0 = t.d0("android.permission.MANAGE_EXTERNAL_STORAGE");
        I2.b bVar = lVar.f6282p;
        if (bVar != null) {
            bVar.c(this.c, arrayListD0, true);
        } else {
            kotlin.jvm.internal.h.d(null);
            throw null;
        }
    }
}
