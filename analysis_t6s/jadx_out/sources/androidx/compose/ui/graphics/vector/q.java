package androidx.compose.ui.graphics.vector;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import androidx.compose.ui.graphics.AbstractC0720c;
import androidx.compose.ui.graphics.AbstractC0724g;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.C0721d;
import androidx.compose.ui.graphics.C0723f;
import androidx.compose.ui.graphics.C0729l;
import androidx.compose.ui.graphics.C0731n;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.unit.LayoutDirection;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f11336b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f11338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Lambda f11339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0682i0 f11340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0729l f11341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0682i0 f11342i;
    public long j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f11343l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function1 f11344m;

    public q(b bVar) {
        this.f11336b = bVar;
        bVar.f11277i = new Function1() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((p) obj);
                return kotlin.m.f33901a;
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [dc.a, kotlin.jvm.internal.Lambda] */
            public final void invoke(p pVar) {
                q qVar = this.this$0;
                qVar.f11337d = true;
                qVar.f11339f.invoke();
            }
        };
        this.c = "";
        this.f11337d = true;
        this.f11338e = new a();
        this.f11339f = new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$invalidateCallback$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m301invoke() {
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m301invoke();
                return kotlin.m.f33901a;
            }
        };
        T t3 = T.f10671f;
        this.f11340g = C0663c.J(null, t3);
        this.f11342i = C0663c.J(new F.f(F.f.f1565b), t3);
        this.j = F.f.c;
        this.k = 1.0f;
        this.f11343l = 1.0f;
        this.f11344m = new Function1() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$drawVectorBlock$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((G.e) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(G.e eVar) {
                q qVar = this.this$0;
                b bVar2 = qVar.f11336b;
                float f10 = qVar.k;
                float f11 = qVar.f11343l;
                int i3 = F.c.f1552e;
                long j = F.c.f1550b;
                A3.a aVarN0 = eVar.n0();
                long jF0 = aVarN0.F0();
                aVarN0.B0().m();
                ((org.bouncycastle.jcajce.util.a) aVarN0.f49b).O(f10, f11, j);
                bVar2.a(eVar);
                aVarN0.B0().h();
                aVarN0.Q0(jF0);
            }
        };
    }

    @Override // androidx.compose.ui.graphics.vector.p
    public final void a(G.e eVar) {
        e(eVar, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:34:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:38:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0110  */
    public final void e(G.e eVar, float f10, AbstractC0738v abstractC0738v) {
        int i3;
        C0729l c0729l;
        C0723f c0723fE;
        char c;
        long j;
        long j2;
        ColorFilter porterDuffColorFilter;
        int i10;
        int i11;
        AbstractC0738v abstractC0738v2 = abstractC0738v;
        b bVar = this.f11336b;
        boolean z10 = bVar.f11272d;
        C0682i0 c0682i0 = this.f11340g;
        if (!z10 || bVar.f11273e == C0737u.f11263f) {
            i3 = 0;
        } else {
            AbstractC0738v abstractC0738v3 = (AbstractC0738v) c0682i0.getValue();
            EmptyList emptyList = v.f11349a;
            if (!(abstractC0738v3 instanceof C0729l) ? abstractC0738v3 == null : (i11 = ((C0729l) abstractC0738v3).c) == 5 || i11 == 3) {
                i3 = 0;
            } else if (!(abstractC0738v2 instanceof C0729l) ? abstractC0738v2 == null : (i10 = ((C0729l) abstractC0738v2).c) == 5 || i10 == 3) {
                i3 = 0;
            } else {
                i3 = 1;
            }
        }
        boolean z11 = this.f11337d;
        a aVar = this.f11338e;
        if (z11 || !F.f.a(this.j, eVar.c())) {
            if (i3 == 1) {
                j2 = bVar.f11273e;
                if (Build.VERSION.SDK_INT >= 29) {
                    porterDuffColorFilter = C0731n.f11246a.a(j2, 5);
                } else {
                    porterDuffColorFilter = new PorterDuffColorFilter(C.s(j2), AbstractC0720c.b(5));
                }
                c0729l = new C0729l(j2, 5, porterDuffColorFilter);
            } else {
                c0729l = null;
            }
            this.f11341h = c0729l;
            float fD = F.f.d(eVar.c());
            C0682i0 c0682i1 = this.f11342i;
            this.k = fD / F.f.d(((F.f) c0682i1.getValue()).f1567a);
            this.f11343l = F.f.b(eVar.c()) / F.f.b(((F.f) c0682i1.getValue()).f1567a);
            long jA = F0.a.a((int) Math.ceil(F.f.d(eVar.c())), (int) Math.ceil(F.f.b(eVar.c())));
            LayoutDirection layoutDirection = eVar.getLayoutDirection();
            c0723fE = aVar.f11267a;
            C0721d c0721dA = aVar.f11268b;
            if (c0723fE != null || c0721dA == null) {
                c = ' ';
                j = 4294967295L;
            } else {
                int i12 = (int) (jA >> 32);
                Bitmap bitmap = c0723fE.f11238a;
                c = ' ';
                j = 4294967295L;
                if (i12 > bitmap.getWidth() || ((int) (jA & 4294967295L)) > bitmap.getHeight() || aVar.f11269d != i3) {
                }
                aVar.c = jA;
                G.b bVar2 = aVar.f11270e;
                long jG0 = F0.a.g0(jA);
                G.a aVar2 = bVar2.f2092a;
                T.b bVar3 = aVar2.f2089a;
                LayoutDirection layoutDirection2 = aVar2.f2090b;
                InterfaceC0735s interfaceC0735s = aVar2.c;
                long j3 = aVar2.f2091d;
                aVar2.f2089a = eVar;
                aVar2.f2090b = layoutDirection;
                aVar2.c = c0721dA;
                aVar2.f2091d = jG0;
                c0721dA.m();
                G.e.m0(bVar2, C0737u.f11260b, 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, 62);
                this.f11344m.invoke(bVar2);
                c0721dA.h();
                G.a aVar3 = bVar2.f2092a;
                aVar3.f2089a = bVar3;
                aVar3.f2090b = layoutDirection2;
                aVar3.c = interfaceC0735s;
                aVar3.f2091d = j3;
                c0723fE.f11238a.prepareToDraw();
                this.f11337d = false;
                this.j = eVar.c();
            }
            c0723fE = C.e((int) (jA >> c), (int) (jA & j), i3);
            c0721dA = C.a(c0723fE);
            aVar.f11267a = c0723fE;
            aVar.f11268b = c0721dA;
            aVar.f11269d = i3;
            aVar.c = jA;
            G.b bVar4 = aVar.f11270e;
            long jG1 = F0.a.g0(jA);
            G.a aVar4 = bVar4.f2092a;
            T.b bVar5 = aVar4.f2089a;
            LayoutDirection layoutDirection3 = aVar4.f2090b;
            InterfaceC0735s interfaceC0735s2 = aVar4.c;
            long j9 = aVar4.f2091d;
            aVar4.f2089a = eVar;
            aVar4.f2090b = layoutDirection;
            aVar4.c = c0721dA;
            aVar4.f2091d = jG1;
            c0721dA.m();
            G.e.m0(bVar4, C0737u.f11260b, 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, 62);
            this.f11344m.invoke(bVar4);
            c0721dA.h();
            G.a aVar5 = bVar4.f2092a;
            aVar5.f2089a = bVar5;
            aVar5.f2090b = layoutDirection3;
            aVar5.c = interfaceC0735s2;
            aVar5.f2091d = j9;
            c0723fE.f11238a.prepareToDraw();
            this.f11337d = false;
            this.j = eVar.c();
        } else {
            C0723f c0723f = aVar.f11267a;
            if (i3 != (c0723f != null ? AbstractC0724g.c(c0723f.f11238a.getConfig()) : 0)) {
                if (i3 == 1) {
                    j2 = bVar.f11273e;
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = C0731n.f11246a.a(j2, 5);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(C.s(j2), AbstractC0720c.b(5));
                    }
                    c0729l = new C0729l(j2, 5, porterDuffColorFilter);
                } else {
                    c0729l = null;
                }
                this.f11341h = c0729l;
                float fD2 = F.f.d(eVar.c());
                C0682i0 c0682i2 = this.f11342i;
                this.k = fD2 / F.f.d(((F.f) c0682i2.getValue()).f1567a);
                this.f11343l = F.f.b(eVar.c()) / F.f.b(((F.f) c0682i2.getValue()).f1567a);
                long jA2 = F0.a.a((int) Math.ceil(F.f.d(eVar.c())), (int) Math.ceil(F.f.b(eVar.c())));
                LayoutDirection layoutDirection4 = eVar.getLayoutDirection();
                c0723fE = aVar.f11267a;
                C0721d c0721dA2 = aVar.f11268b;
                if (c0723fE != null) {
                    c = ' ';
                    j = 4294967295L;
                    c0723fE = C.e((int) (jA2 >> c), (int) (jA2 & j), i3);
                    c0721dA2 = C.a(c0723fE);
                    aVar.f11267a = c0723fE;
                    aVar.f11268b = c0721dA2;
                    aVar.f11269d = i3;
                } else {
                    c = ' ';
                    j = 4294967295L;
                    c0723fE = C.e((int) (jA2 >> c), (int) (jA2 & j), i3);
                    c0721dA2 = C.a(c0723fE);
                    aVar.f11267a = c0723fE;
                    aVar.f11268b = c0721dA2;
                    aVar.f11269d = i3;
                }
                aVar.c = jA2;
                G.b bVar6 = aVar.f11270e;
                long jG2 = F0.a.g0(jA2);
                G.a aVar6 = bVar6.f2092a;
                T.b bVar7 = aVar6.f2089a;
                LayoutDirection layoutDirection5 = aVar6.f2090b;
                InterfaceC0735s interfaceC0735s3 = aVar6.c;
                long j10 = aVar6.f2091d;
                aVar6.f2089a = eVar;
                aVar6.f2090b = layoutDirection4;
                aVar6.c = c0721dA2;
                aVar6.f2091d = jG2;
                c0721dA2.m();
                G.e.m0(bVar6, C0737u.f11260b, 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, 62);
                this.f11344m.invoke(bVar6);
                c0721dA2.h();
                G.a aVar7 = bVar6.f2092a;
                aVar7.f2089a = bVar7;
                aVar7.f2090b = layoutDirection5;
                aVar7.c = interfaceC0735s3;
                aVar7.f2091d = j10;
                c0723fE.f11238a.prepareToDraw();
                this.f11337d = false;
                this.j = eVar.c();
            }
        }
        if (abstractC0738v2 == null) {
            abstractC0738v2 = ((AbstractC0738v) c0682i0.getValue()) != null ? (AbstractC0738v) c0682i0.getValue() : this.f11341h;
        }
        AbstractC0738v abstractC0738v4 = abstractC0738v2;
        C0723f c0723f2 = aVar.f11267a;
        if (c0723f2 == null) {
            throw new IllegalStateException("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        G.e.E(eVar, c0723f2, 0L, aVar.c, 0L, f10, abstractC0738v4, 0, 858);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Params: \tname: ");
        sb2.append(this.c);
        sb2.append("\n\tviewportWidth: ");
        C0682i0 c0682i0 = this.f11342i;
        sb2.append(F.f.d(((F.f) c0682i0.getValue()).f1567a));
        sb2.append("\n\tviewportHeight: ");
        sb2.append(F.f.b(((F.f) c0682i0.getValue()).f1567a));
        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
