package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.C0674e0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f9082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Orientation f9083b;

    public a(o oVar, Orientation orientation) {
        this.f9082a = oVar;
        this.f9083b = orientation;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long A(int i3, long j) {
        if (i3 == 1) {
            o oVar = this.f9082a;
            Oe.b bVar = oVar.f9129e;
            Oe.b bVar2 = oVar.f9129e;
            if (Math.abs(((C0674e0) bVar.f3956d).k()) > 0.0d) {
                float fK = ((C0674e0) bVar2.f3956d).k() * oVar.k();
                float f10 = ((oVar.i().f9111b + oVar.i().c) * (-Math.signum(((C0674e0) bVar2.f3956d).k()))) + fK;
                if (((C0674e0) bVar2.f3956d).k() > CropImageView.DEFAULT_ASPECT_RATIO) {
                    f10 = fK;
                    fK = f10;
                }
                Orientation orientation = Orientation.Horizontal;
                Orientation orientation2 = this.f9083b;
                float fE = -oVar.k.e(-p000a.a.o(orientation2 == orientation ? F.c.d(j) : F.c.e(j), fK, f10));
                float fD = orientation2 == orientation ? fE : F.c.d(j);
                if (orientation2 != Orientation.Vertical) {
                    fE = F.c.e(j);
                }
                return p000a.a.b(fD, fE);
            }
        }
        return F.c.f1550b;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long K(int i3, long j, long j2) {
        if (i3 == 2) {
            if ((this.f9083b == Orientation.Horizontal ? F.c.d(j2) : F.c.e(j2)) != CropImageView.DEFAULT_ASPECT_RATIO) {
                throw new CancellationException();
            }
        }
        int i10 = F.c.f1552e;
        return F.c.f1550b;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object i(long j, long j2, Continuation continuation) {
        return new T.o(this.f9083b == Orientation.Vertical ? T.o.a(j2, 2, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO) : T.o.a(j2, 1, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO));
    }
}
