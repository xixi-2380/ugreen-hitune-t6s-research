package p146l4;

import C4.AbstractC0166a;
import android.net.Uri;
import com.google.android.exoplayer2.A;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.E;
import com.google.android.exoplayer2.g0;
import com.google.android.exoplayer2.h0;
import com.google.android.exoplayer2.i0;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p157m4.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class J extends i0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f35549g = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35550b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C f35552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A f35553f;

    static {
        List list = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        E e10 = E.f20610s;
    }

    public J(long j, boolean z10, boolean z11, C c) {
        A a2 = z11 ? c.c : null;
        this.f35550b = j;
        this.c = j;
        this.f35551d = z10;
        c.getClass();
        this.f35552e = c;
        this.f35553f = a2;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int b(Object obj) {
        return f35549g.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.i0
    public final g0 f(int i3, g0 g0Var, boolean z10) {
        AbstractC0166a.h(i3, 1);
        Object obj = z10 ? f35549g : null;
        g0Var.getClass();
        b bVar = b.c;
        g0Var.f20796a = null;
        g0Var.f20797b = obj;
        g0Var.c = 0;
        g0Var.f20798d = this.f35550b;
        g0Var.f20799e = 0L;
        g0Var.f20801g = bVar;
        g0Var.f20800f = false;
        return g0Var;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int h() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.i0
    public final Object l(int i3) {
        AbstractC0166a.h(i3, 1);
        return f35549g;
    }

    @Override // com.google.android.exoplayer2.i0
    public final h0 m(int i3, h0 h0Var, long j) {
        AbstractC0166a.h(i3, 1);
        Object obj = h0.f20810p;
        h0Var.b(this.f35552e, this.f35551d, false, this.f35553f, 0L, this.c);
        return h0Var;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int n() {
        return 1;
    }
}
