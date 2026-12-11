package androidx.recyclerview.widget;

import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.recyclerview.widget.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0995n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC0991l0 f13500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f13501b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f13502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f13503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f13504f;

    public static void b(M0 m2) {
        int i3 = m2.mFlags;
        if (!m2.isInvalid() && (i3 & 4) == 0) {
            m2.getOldPosition();
            m2.getAbsoluteAdapterPosition();
        }
    }

    public abstract boolean a(M0 m2, M0 m3, C0993m0 c0993m0, C0993m0 c0993m1);

    public final void c(M0 m2) {
        InterfaceC0991l0 interfaceC0991l0 = this.f13500a;
        if (interfaceC0991l0 != null) {
            RecyclerView recyclerView = ((C0977e0) interfaceC0991l0).f13461a;
            m2.setIsRecyclable(true);
            if (m2.mShadowedHolder != null && m2.mShadowingHolder == null) {
                m2.mShadowedHolder = null;
            }
            m2.mShadowingHolder = null;
            if (m2.shouldBeKeptAsChild() || recyclerView.removeAnimatingView(m2.itemView) || !m2.isTmpDetached()) {
                return;
            }
            recyclerView.removeDetachedView(m2.itemView, false);
        }
    }

    public abstract void d(M0 m2);

    public abstract void e();

    public abstract boolean f();
}
