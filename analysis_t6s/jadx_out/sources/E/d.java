package E;

import android.view.ViewStructure;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f1162a = new d();

    public final int a(ViewStructure viewStructure, int i3) {
        return viewStructure.addChildCount(i3);
    }

    public final ViewStructure b(ViewStructure viewStructure, int i3) {
        return viewStructure.newChild(i3);
    }

    public final void c(ViewStructure viewStructure, int i3, int i10, int i11, int i12, int i13, int i14) {
        viewStructure.setDimens(i3, i10, i11, i12, i13, i14);
    }

    public final void d(ViewStructure viewStructure, int i3, String str, String str2, String str3) {
        viewStructure.setId(i3, str, str2, str3);
    }
}
