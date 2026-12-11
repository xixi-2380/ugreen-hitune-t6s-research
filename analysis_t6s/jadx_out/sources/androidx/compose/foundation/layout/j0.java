package androidx.compose.foundation.layout;

import androidx.compose.ui.platform.AbstractC0825p0;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FillElement f8717a = new FillElement(Direction.Horizontal);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FillElement f8718b;
    public static final FillElement c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final WrapContentElement f8719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final WrapContentElement f8720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final WrapContentElement f8721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final WrapContentElement f8722g;

    static {
        Direction direction = Direction.Vertical;
        f8718b = new FillElement(direction);
        Direction direction2 = Direction.Both;
        c = new FillElement(direction2);
        final androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
        new Function2() { // from class: androidx.compose.foundation.layout.WrapContentElement$Companion$width$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return new T.i(m97invoke5SAbXVA(((T.k) obj).f4796a, (LayoutDirection) obj2));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m97invoke5SAbXVA(long j, LayoutDirection layoutDirection) {
                return ve.a.k(gVar.a(0, (int) (j >> 32), layoutDirection), 0);
            }
        };
        final androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f11025l;
        new Function2() { // from class: androidx.compose.foundation.layout.WrapContentElement$Companion$width$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return new T.i(m97invoke5SAbXVA(((T.k) obj).f4796a, (LayoutDirection) obj2));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m97invoke5SAbXVA(long j, LayoutDirection layoutDirection) {
                return ve.a.k(gVar2.a(0, (int) (j >> 32), layoutDirection), 0);
            }
        };
        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
        f8719d = new WrapContentElement(direction, new WrapContentElement$Companion$height$1(hVar), hVar);
        androidx.compose.ui.h hVar2 = androidx.compose.ui.b.f11024i;
        f8720e = new WrapContentElement(direction, new WrapContentElement$Companion$height$1(hVar2), hVar2);
        androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
        f8721f = new WrapContentElement(direction2, new WrapContentElement$Companion$size$1(iVar), iVar);
        androidx.compose.ui.i iVar2 = androidx.compose.ui.b.f11017a;
        f8722g = new WrapContentElement(direction2, new WrapContentElement$Companion$size$1(iVar2), iVar2);
    }

    public static final androidx.compose.ui.p a(androidx.compose.ui.p pVar, float f10, float f11) {
        return pVar.f0(new UnspecifiedConstraintsElement(f10, f11));
    }

    public static /* synthetic */ androidx.compose.ui.p b(androidx.compose.ui.p pVar, float f10, float f11, int i3) {
        if ((i3 & 1) != 0) {
            f10 = Float.NaN;
        }
        if ((i3 & 2) != 0) {
            f11 = Float.NaN;
        }
        return a(pVar, f10, f11);
    }

    public static final androidx.compose.ui.p c(androidx.compose.ui.p pVar, float f10) {
        return pVar.f0(new SizeElement(CropImageView.DEFAULT_ASPECT_RATIO, f10, CropImageView.DEFAULT_ASPECT_RATIO, f10, true, AbstractC0825p0.f11982a, 5));
    }

    public static final androidx.compose.ui.p d(androidx.compose.ui.p pVar, float f10, float f11) {
        return pVar.f0(new SizeElement(CropImageView.DEFAULT_ASPECT_RATIO, f10, CropImageView.DEFAULT_ASPECT_RATIO, f11, true, AbstractC0825p0.f11982a, 5));
    }

    public static /* synthetic */ androidx.compose.ui.p e(androidx.compose.ui.p pVar, float f10, float f11, int i3) {
        if ((i3 & 1) != 0) {
            f10 = Float.NaN;
        }
        if ((i3 & 2) != 0) {
            f11 = Float.NaN;
        }
        return d(pVar, f10, f11);
    }

    public static final androidx.compose.ui.p f(androidx.compose.ui.p pVar, float f10) {
        return pVar.f0(new SizeElement(CropImageView.DEFAULT_ASPECT_RATIO, f10, CropImageView.DEFAULT_ASPECT_RATIO, f10, false, AbstractC0825p0.f11982a, 5));
    }

    public static androidx.compose.ui.p g(androidx.compose.ui.p pVar, float f10) {
        return pVar.f0(new SizeElement(CropImageView.DEFAULT_ASPECT_RATIO, f10, CropImageView.DEFAULT_ASPECT_RATIO, Float.NaN, false, AbstractC0825p0.f11982a, 5));
    }

    public static final androidx.compose.ui.p h(androidx.compose.ui.p pVar, float f10) {
        return pVar.f0(new SizeElement(f10, f10, f10, f10, false, AbstractC0825p0.f11982a));
    }

    public static final androidx.compose.ui.p i(androidx.compose.ui.p pVar, float f10, float f11) {
        return pVar.f0(new SizeElement(f10, f11, f10, f11, false, AbstractC0825p0.f11982a));
    }

    public static androidx.compose.ui.p j(androidx.compose.ui.p pVar, float f10, float f11) {
        return pVar.f0(new SizeElement(f10, f11, Float.NaN, Float.NaN, false, AbstractC0825p0.f11982a));
    }

    public static final androidx.compose.ui.p k(androidx.compose.ui.p pVar, float f10) {
        return pVar.f0(new SizeElement(f10, CropImageView.DEFAULT_ASPECT_RATIO, f10, CropImageView.DEFAULT_ASPECT_RATIO, false, AbstractC0825p0.f11982a, 10));
    }

    public static final androidx.compose.ui.p l(androidx.compose.ui.p pVar, float f10) {
        return pVar.f0(new SizeElement(f10, f10, f10, f10, true, AbstractC0825p0.f11982a));
    }

    public static final androidx.compose.ui.p m(androidx.compose.ui.p pVar, float f10, float f11) {
        return pVar.f0(new SizeElement(f10, f11, f10, f11, true, AbstractC0825p0.f11982a));
    }

    public static androidx.compose.ui.p n(androidx.compose.ui.p pVar, float f10, float f11, float f12, int i3) {
        return pVar.f0(new SizeElement(f10, (i3 & 2) != 0 ? Float.NaN : f11, (i3 & 4) != 0 ? Float.NaN : f12, Float.NaN, true, AbstractC0825p0.f11982a));
    }

    public static final androidx.compose.ui.p o(androidx.compose.ui.p pVar, float f10) {
        return pVar.f0(new SizeElement(f10, CropImageView.DEFAULT_ASPECT_RATIO, f10, CropImageView.DEFAULT_ASPECT_RATIO, true, AbstractC0825p0.f11982a, 10));
    }

    public static androidx.compose.ui.p p(androidx.compose.ui.p pVar, float f10, float f11, int i3) {
        return pVar.f0(new SizeElement((i3 & 1) != 0 ? Float.NaN : f10, CropImageView.DEFAULT_ASPECT_RATIO, (i3 & 2) != 0 ? Float.NaN : f11, CropImageView.DEFAULT_ASPECT_RATIO, true, AbstractC0825p0.f11982a, 10));
    }

    public static androidx.compose.ui.p q(androidx.compose.ui.p pVar) {
        WrapContentElement wrapContentElement;
        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
        if (kotlin.jvm.internal.h.b(hVar, hVar)) {
            wrapContentElement = f8719d;
        } else {
            wrapContentElement = kotlin.jvm.internal.h.b(hVar, androidx.compose.ui.b.f11024i) ? f8720e : new WrapContentElement(Direction.Vertical, new WrapContentElement$Companion$height$1(hVar), hVar);
        }
        return pVar.f0(wrapContentElement);
    }

    public static androidx.compose.ui.p r(androidx.compose.ui.p pVar, androidx.compose.ui.i iVar, int i3) {
        WrapContentElement wrapContentElement;
        androidx.compose.ui.i iVar2 = androidx.compose.ui.b.f11019d;
        if ((i3 & 1) != 0) {
            iVar = iVar2;
        }
        if (iVar.equals(iVar2)) {
            wrapContentElement = f8721f;
        } else {
            wrapContentElement = iVar.equals(androidx.compose.ui.b.f11017a) ? f8722g : new WrapContentElement(Direction.Both, new WrapContentElement$Companion$size$1(iVar), iVar);
        }
        return pVar.f0(wrapContentElement);
    }
}
