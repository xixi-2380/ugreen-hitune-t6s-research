package androidx.compose.animation.core;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f8142a = new androidx.compose.runtime.collection.d(new C[16]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f8143b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0682i0 f8144d;

    public D() {
        Boolean bool = Boolean.FALSE;
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f8143b = C0663c.J(bool, t3);
        this.c = Long.MIN_VALUE;
        this.f8144d = C0663c.J(Boolean.TRUE, t3);
    }

    public final void a(InterfaceC0683j interfaceC0683j, final int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-318043801);
        c0691n.U(-492369756);
        Object objJ = c0691n.J();
        if (objJ == C0681i.f10754a) {
            objJ = C0663c.J(null, androidx.compose.runtime.T.f10671f);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
        if (((Boolean) this.f8144d.getValue()).booleanValue() || ((Boolean) this.f8143b.getValue()).booleanValue()) {
            C0663c.e(c0691n, this, new InfiniteTransition$run$1(interfaceC0662b0, this, null));
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.animation.core.InfiniteTransition$run$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i10) {
                    this.$tmp0_rcvr.a(interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
