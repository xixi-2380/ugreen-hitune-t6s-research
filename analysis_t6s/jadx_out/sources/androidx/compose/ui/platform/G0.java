package androidx.compose.ui.platform;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G0 implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f11837b;
    public Float c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f11838d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.ui.semantics.i f11839e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.ui.semantics.i f11840f = null;

    public G0(int i3, ArrayList arrayList) {
        this.f11836a = i3;
        this.f11837b = arrayList;
    }

    @Override // androidx.compose.ui.node.g0
    public final boolean R() {
        return this.f11837b.contains(this);
    }
}
