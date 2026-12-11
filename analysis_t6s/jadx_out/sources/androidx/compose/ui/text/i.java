package androidx.compose.ui.text;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.graphics.U;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.graphics.Y;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f12271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12272b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f12273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f12274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f12276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f12277h;

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    public i(j jVar, long j, int i3, boolean z10) {
        boolean z11;
        int iH;
        this.f12271a = jVar;
        this.f12272b = i3;
        if (T.a.k(j) != 0 || T.a.j(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = jVar.f12353e;
        int size = arrayList2.size();
        int i10 = 0;
        int i11 = 0;
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        while (true) {
            if (i10 >= size) {
                z11 = false;
                break;
            }
            l lVar = (l) arrayList2.get(i10);
            androidx.compose.ui.text.platform.c cVar = lVar.f12360a;
            int i12 = T.a.i(j);
            if (T.a.d(j)) {
                iH = T.a.h(j) - ((int) Math.ceil(f10));
                if (iH < 0) {
                    iH = 0;
                }
            } else {
                iH = T.a.h(j);
            }
            C0846b c0846b = new C0846b(cVar, this.f12272b - i11, z10, kotlin.reflect.full.a.b(i12, iH, 5));
            float fB = c0846b.b() + f10;
            androidx.compose.ui.text.android.t tVar = c0846b.f12224d;
            int i13 = i11 + tVar.f12211d;
            arrayList.add(new k(c0846b, lVar.f12361b, lVar.c, i11, i13, f10, fB));
            if (tVar.f12210b || (i13 == this.f12272b && i10 != kotlin.collections.t.a0(this.f12271a.f12353e))) {
                z11 = true;
                i11 = i13;
                f10 = fB;
                break;
            } else {
                i10++;
                i11 = i13;
                f10 = fB;
            }
        }
        this.f12274e = f10;
        this.f12275f = i11;
        this.c = z11;
        this.f12277h = arrayList;
        this.f12273d = T.a.i(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i14 = 0; i14 < size2; i14++) {
            k kVar = (k) arrayList.get(i14);
            ?? r8 = kVar.f12354a.f12226f;
            ArrayList arrayList4 = new ArrayList(r8.size());
            int size3 = r8.size();
            for (int i15 = 0; i15 < size3; i15++) {
                F.d dVar = (F.d) r8.get(i15);
                arrayList4.add(dVar != null ? dVar.k(p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, kVar.f12358f)) : null);
            }
            kotlin.collections.y.l0(arrayList4, arrayList3);
        }
        if (arrayList3.size() < this.f12271a.f12351b.size()) {
            int size4 = this.f12271a.f12351b.size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i16 = 0; i16 < size4; i16++) {
                arrayList5.add(null);
            }
            arrayList3 = kotlin.collections.s.P0(arrayList5, arrayList3);
        }
        this.f12276g = arrayList3;
    }

    public static void c(i iVar, InterfaceC0735s interfaceC0735s, long j, V v3, androidx.compose.ui.text.style.i iVar2, G.f fVar) {
        interfaceC0735s.m();
        ArrayList arrayList = iVar.f12277h;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            k kVar = (k) arrayList.get(i3);
            kVar.f12354a.e(interfaceC0735s, j, v3, iVar2, fVar);
            interfaceC0735s.g(CropImageView.DEFAULT_ASPECT_RATIO, kVar.f12354a.b());
        }
        interfaceC0735s.h();
    }

    public static void d(i iVar, InterfaceC0735s interfaceC0735s, AbstractC0734q abstractC0734q, float f10, V v3, androidx.compose.ui.text.style.i iVar2, G.f fVar) {
        interfaceC0735s.m();
        ArrayList arrayList = iVar.f12277h;
        if (arrayList.size() <= 1 || (abstractC0734q instanceof Y)) {
            androidx.compose.ui.text.platform.h.a(iVar, interfaceC0735s, abstractC0734q, f10, v3, iVar2, fVar);
        } else if (abstractC0734q instanceof U) {
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i3 = 0; i3 < size; i3++) {
                k kVar = (k) arrayList.get(i3);
                fB += kVar.f12354a.b();
                fMax = Math.max(fMax, kVar.f12354a.c());
            }
            Shader shaderB = ((U) abstractC0734q).b(com.bumptech.glide.d.a(fMax, fB));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i10 = 0; i10 < size2; i10++) {
                C0846b c0846b = ((k) arrayList.get(i10)).f12354a;
                c0846b.f(interfaceC0735s, new androidx.compose.ui.graphics.r(shaderB), f10, v3, iVar2, fVar);
                interfaceC0735s.g(CropImageView.DEFAULT_ASPECT_RATIO, c0846b.b());
                matrix.setTranslate(CropImageView.DEFAULT_ASPECT_RATIO, -c0846b.b());
                shaderB.setLocalMatrix(matrix);
            }
        }
        interfaceC0735s.h();
    }

    public final void a(final long j, final float[] fArr) {
        e(A.f(j));
        f(A.e(j));
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = 0;
        final Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        x.i(this.f12277h, j, new Function1() { // from class: androidx.compose.ui.text.MultiParagraph$fillBoundingBoxes$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((k) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(k kVar) {
                long j2;
                int i3;
                boolean z10;
                float fA;
                float fA2;
                long j3 = j;
                float[] fArr2 = fArr;
                Ref$IntRef ref$IntRef2 = ref$IntRef;
                Ref$FloatRef ref$FloatRef2 = ref$FloatRef;
                int i10 = kVar.f12355b;
                C0846b c0846b = kVar.f12354a;
                int iE = kVar.c;
                int iF = i10 > A.f(j3) ? kVar.f12355b : A.f(j3);
                if (iE >= A.e(j3)) {
                    iE = A.e(j3);
                }
                long jB = x.b(kVar.a(iF), kVar.a(iE));
                int i11 = ref$IntRef2.element;
                androidx.compose.ui.text.android.t tVar = c0846b.f12224d;
                int iF2 = A.f(jB);
                int iE2 = A.e(jB);
                Layout layout = tVar.c;
                int length = layout.getText().length();
                if (iF2 < 0) {
                    throw new IllegalArgumentException("startOffset must be > 0");
                }
                if (iF2 >= length) {
                    throw new IllegalArgumentException("startOffset must be less than text length");
                }
                if (iE2 <= iF2) {
                    throw new IllegalArgumentException("endOffset must be greater than startOffset");
                }
                if (iE2 > length) {
                    throw new IllegalArgumentException("endOffset must be smaller or equal to text length");
                }
                if (fArr2.length - i11 < (iE2 - iF2) * 4) {
                    throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout.getLineForOffset(iF2);
                int lineForOffset2 = layout.getLineForOffset(iE2 - 1);
                androidx.compose.ui.text.android.e eVar = new androidx.compose.ui.text.android.e(tVar);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int iE3 = tVar.e(lineForOffset);
                        int iMax = Math.max(iF2, lineStart);
                        int iMin = Math.min(iE2, iE3);
                        float f10 = tVar.f(lineForOffset);
                        float fD = tVar.d(lineForOffset);
                        j2 = jB;
                        int i12 = i11;
                        boolean z11 = false;
                        boolean z12 = layout.getParagraphDirection(lineForOffset) == 1;
                        int i13 = iMax;
                        int i14 = i12;
                        while (i13 < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(i13);
                            if (!z12 || zIsRtlCharAt) {
                                i3 = iMin;
                                if (z12 && zIsRtlCharAt) {
                                    z11 = false;
                                    float fA3 = eVar.a(false, false, i13, false);
                                    z10 = z12;
                                    fA = eVar.a(true, true, i13 + 1, false);
                                    fA2 = fA3;
                                } else {
                                    z10 = z12;
                                    z11 = false;
                                    if (z10 || !zIsRtlCharAt) {
                                        fA = eVar.a(false, false, i13, false);
                                        fA2 = eVar.a(true, true, i13 + 1, false);
                                    } else {
                                        fA2 = eVar.a(false, false, i13, true);
                                        fA = eVar.a(true, true, i13 + 1, true);
                                    }
                                }
                                fArr2[i14] = fA;
                                fArr2[i14 + 1] = f10;
                                fArr2[i14 + 2] = fA2;
                                fArr2[i14 + 3] = fD;
                                i14 += 4;
                                i13++;
                                z12 = z10;
                                iMin = i3;
                            } else {
                                i3 = iMin;
                                fA = eVar.a(z11, z11, i13, true);
                                z10 = z12;
                                fA2 = eVar.a(true, true, i13 + 1, true);
                            }
                            z11 = false;
                            fArr2[i14] = fA;
                            fArr2[i14 + 1] = f10;
                            fArr2[i14 + 2] = fA2;
                            fArr2[i14 + 3] = fD;
                            i14 += 4;
                            i13++;
                            z12 = z10;
                            iMin = i3;
                        }
                        if (lineForOffset == lineForOffset2) {
                            break;
                        }
                        lineForOffset++;
                        i11 = i14;
                        jB = j2;
                    }
                } else {
                    j2 = jB;
                }
                int iD = (A.d(j2) * 4) + ref$IntRef2.element;
                for (int i15 = ref$IntRef2.element; i15 < iD; i15 += 4) {
                    int i16 = i15 + 1;
                    float f11 = fArr2[i16];
                    float f12 = ref$FloatRef2.element;
                    fArr2[i16] = f11 + f12;
                    int i17 = i15 + 3;
                    fArr2[i17] = fArr2[i17] + f12;
                }
                ref$IntRef2.element = iD;
                ref$FloatRef2.element = c0846b.b() + ref$FloatRef2.element;
            }
        });
    }

    public final int b(long j) {
        int iA0;
        float fE = F.c.e(j);
        ArrayList arrayList = this.f12277h;
        if (fE <= CropImageView.DEFAULT_ASPECT_RATIO) {
            iA0 = 0;
        } else {
            iA0 = F.c.e(j) >= this.f12274e ? kotlin.collections.t.a0(arrayList) : x.h(arrayList, F.c.e(j));
        }
        k kVar = (k) arrayList.get(iA0);
        int i3 = kVar.c;
        int i10 = kVar.f12355b;
        if (i3 - i10 == 0) {
            return i10;
        }
        C0846b c0846b = kVar.f12354a;
        long jB = p000a.a.b(F.c.d(j), F.c.e(j) - kVar.f12358f);
        androidx.compose.ui.text.android.t tVar = c0846b.f12224d;
        int lineForVertical = tVar.c.getLineForVertical(((int) F.c.e(jB)) - tVar.f12212e);
        return tVar.c.getOffsetForHorizontal(lineForVertical, (tVar.b(lineForVertical) * (-1)) + F.c.d(jB)) + i10;
    }

    public final void e(int i3) {
        j jVar = this.f12271a;
        if (i3 < 0 || i3 >= jVar.f12350a.f12237a.length()) {
            StringBuilder sbP = D0.c.p(i3, "offset(", ") is out of bounds [0, ");
            sbP.append(jVar.f12350a.f12237a.length());
            sbP.append(')');
            throw new IllegalArgumentException(sbP.toString().toString());
        }
    }

    public final void f(int i3) {
        j jVar = this.f12271a;
        if (i3 < 0 || i3 > jVar.f12350a.f12237a.length()) {
            StringBuilder sbP = D0.c.p(i3, "offset(", ") is out of bounds [0, ");
            sbP.append(jVar.f12350a.f12237a.length());
            sbP.append(']');
            throw new IllegalArgumentException(sbP.toString().toString());
        }
    }

    public final void g(int i3) {
        int i10 = this.f12275f;
        if (i3 < 0 || i3 >= i10) {
            throw new IllegalArgumentException(("lineIndex(" + i3 + ") is out of bounds [0, " + i10 + ')').toString());
        }
    }
}
