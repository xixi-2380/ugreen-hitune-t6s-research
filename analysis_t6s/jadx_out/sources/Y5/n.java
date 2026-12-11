package Y5;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends a {
    @Override // Y5.b
    public final void a(List permissions) {
        kotlin.jvm.internal.h.g(permissions, "permissions");
        l lVar = this.f6242a;
        i iVarC = lVar.c();
        iVarC.c = lVar;
        iVarC.f6257d = this;
        if (Build.VERSION.SDK_INT < 26) {
            if (iVarC.l()) {
                iVarC.n(new d(iVarC, 0));
            }
        } else {
            Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
            intent.setData(Uri.parse("package:" + iVarC.requireActivity().getPackageName()));
            iVarC.j.a(intent);
        }
    }

    @Override // Y5.b
    public final void request() throws IllegalAccessException, NoSuchFieldException {
        l lVar = this.f6242a;
        if (!lVar.f6273e.contains("android.permission.REQUEST_INSTALL_PACKAGES") || Build.VERSION.SDK_INT < 26 || lVar.d() < 26) {
            b();
            return;
        }
        if (lVar.a().getPackageManager().canRequestPackageInstalls()) {
            b();
            return;
        }
        if (lVar.f6282p == null) {
            b();
            return;
        }
        ArrayList arrayListD0 = t.d0("android.permission.REQUEST_INSTALL_PACKAGES");
        I2.b bVar = lVar.f6282p;
        if (bVar != null) {
            bVar.c(this.c, arrayListD0, true);
        } else {
            kotlin.jvm.internal.h.d(null);
            throw null;
        }
    }
}
