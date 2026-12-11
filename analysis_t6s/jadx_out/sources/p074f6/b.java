package p074f6;

import A.n;
import F8.m;
import Nb.o;
import Ob.h;
import Z5.q;
import com.ugreen.unisdk.h6magic.custom.ota.e;
import io.reactivex.rxjava3.internal.functions.c;
import io.reactivex.rxjava3.internal.operators.observable.r;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f30339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f30340b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f30341d;

    public b(q qVar, n nVar, int i3, ByteBuffer byteBuffer) {
        this.f30339a = qVar;
        this.f30340b = nVar;
        this.c = i3;
        this.f30341d = byteBuffer;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        return new r(((o) obj).g(new m(this, 8), Integer.MAX_VALUE), new e(this, 4), c.f32733d, c.c).a(this.f30339a);
    }
}
