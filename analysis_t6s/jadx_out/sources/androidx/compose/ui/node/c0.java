package androidx.compose.ui.node;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0 f11711b = new c0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11712a;

    public /* synthetic */ c0(int i3) {
        this.f11712a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f11712a) {
            case 0:
                B b10 = (B) obj;
                B b11 = (B) obj2;
                int i3 = kotlin.jvm.internal.h.i(b11.f11565l, b10.f11565l);
                return i3 != 0 ? i3 : kotlin.jvm.internal.h.i(b10.hashCode(), b11.hashCode());
            default:
                B b12 = (B) obj;
                B b13 = (B) obj2;
                int i10 = kotlin.jvm.internal.h.i(b12.f11565l, b13.f11565l);
                return i10 != 0 ? i10 : kotlin.jvm.internal.h.i(b12.hashCode(), b13.hashCode());
        }
    }
}
