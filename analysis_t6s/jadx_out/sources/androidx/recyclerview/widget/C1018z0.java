package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.util.Set;

/* JADX INFO: renamed from: androidx.recyclerview.widget.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1018z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray f13580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13581b;
    public Set c;

    public final C1016y0 a(int i3) {
        SparseArray sparseArray = this.f13580a;
        C1016y0 c1016y0 = (C1016y0) sparseArray.get(i3);
        if (c1016y0 != null) {
            return c1016y0;
        }
        C1016y0 c1016y1 = new C1016y0();
        sparseArray.put(i3, c1016y1);
        return c1016y1;
    }
}
