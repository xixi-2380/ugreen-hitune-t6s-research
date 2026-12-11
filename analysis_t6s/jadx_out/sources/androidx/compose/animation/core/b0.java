package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f8220a = new a0(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$FloatToVector$1
        public final C0381i invoke(float f10) {
            return new C0381i(f10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).floatValue());
        }
    }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$FloatToVector$2
        @Override // kotlin.jvm.functions.Function1
        public final Float invoke(C0381i c0381i) {
            return Float.valueOf(c0381i.f8252a);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f8221b = new a0(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntToVector$1
        public final C0381i invoke(int i3) {
            return new C0381i(i3);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }
    }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntToVector$2
        @Override // kotlin.jvm.functions.Function1
        public final Integer invoke(C0381i c0381i) {
            return Integer.valueOf((int) c0381i.f8252a);
        }
    });
    public static final a0 c = new a0(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$DpToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m41invoke0680j_4(((T.e) obj).f4783a);
        }

        /* JADX INFO: renamed from: invoke-0680j_4, reason: not valid java name */
        public final C0381i m41invoke0680j_4(float f10) {
            return new C0381i(f10);
        }
    }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$DpToVector$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new T.e(m42invokeu2uoSUM((C0381i) obj));
        }

        /* JADX INFO: renamed from: invoke-u2uoSUM, reason: not valid java name */
        public final float m42invokeu2uoSUM(C0381i c0381i) {
            return c0381i.f8252a;
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a0 f8222d = new a0(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$DpOffsetToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m39invokejoFl9I(((T.f) obj).f4786a);
        }

        /* JADX INFO: renamed from: invoke-jo-Fl9I, reason: not valid java name */
        public final C0382j m39invokejoFl9I(long j) {
            return new C0382j(T.f.a(j), T.f.b(j));
        }
    }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$DpOffsetToVector$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new T.f(m40invokegVRvYmI((C0382j) obj));
        }

        /* JADX INFO: renamed from: invoke-gVRvYmI, reason: not valid java name */
        public final long m40invokegVRvYmI(C0382j c0382j) {
            return p195p6.a.b(c0382j.f8253a, c0382j.f8254b);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a0 f8223e = new a0(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$SizeToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m49invokeuvyYCjk(((F.f) obj).f1567a);
        }

        /* JADX INFO: renamed from: invoke-uvyYCjk, reason: not valid java name */
        public final C0382j m49invokeuvyYCjk(long j) {
            return new C0382j(F.f.d(j), F.f.b(j));
        }
    }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$SizeToVector$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new F.f(m50invoke7Ah8Wj8((C0382j) obj));
        }

        /* JADX INFO: renamed from: invoke-7Ah8Wj8, reason: not valid java name */
        public final long m50invoke7Ah8Wj8(C0382j c0382j) {
            return com.bumptech.glide.d.a(c0382j.f8253a, c0382j.f8254b);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a0 f8224f = new a0(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$OffsetToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m47invokek4lQ0M(((F.c) obj).f1553a);
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final C0382j m47invokek4lQ0M(long j) {
            return new C0382j(F.c.d(j), F.c.e(j));
        }
    }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$OffsetToVector$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new F.c(m48invoketuRUvjQ((C0382j) obj));
        }

        /* JADX INFO: renamed from: invoke-tuRUvjQ, reason: not valid java name */
        public final long m48invoketuRUvjQ(C0382j c0382j) {
            return p000a.a.b(c0382j.f8253a, c0382j.f8254b);
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a0 f8225g = new a0(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntOffsetToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m43invokegyyYBs(((T.i) obj).f4792a);
        }

        /* JADX INFO: renamed from: invoke--gyyYBs, reason: not valid java name */
        public final C0382j m43invokegyyYBs(long j) {
            int i3 = T.i.c;
            return new C0382j((int) (j >> 32), (int) (j & 4294967295L));
        }
    }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntOffsetToVector$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new T.i(m44invokeBjo55l4((C0382j) obj));
        }

        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
        public final long m44invokeBjo55l4(C0382j c0382j) {
            return ve.a.k(p078fc.b.X(c0382j.f8253a), p078fc.b.X(c0382j.f8254b));
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a0 f8226h = new a0(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntSizeToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m45invokeozmzZPI(((T.k) obj).f4796a);
        }

        /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
        public final C0382j m45invokeozmzZPI(long j) {
            return new C0382j((int) (j >> 32), (int) (j & 4294967295L));
        }
    }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntSizeToVector$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new T.k(m46invokeYEO4UFw((C0382j) obj));
        }

        /* JADX INFO: renamed from: invoke-YEO4UFw, reason: not valid java name */
        public final long m46invokeYEO4UFw(C0382j c0382j) {
            return F0.a.a(p078fc.b.X(c0382j.f8253a), p078fc.b.X(c0382j.f8254b));
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a0 f8227i = new a0(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$RectToVector$1
        @Override // kotlin.jvm.functions.Function1
        public final C0384l invoke(F.d dVar) {
            return new C0384l(dVar.f1555a, dVar.f1556b, dVar.c, dVar.f1557d);
        }
    }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$RectToVector$2
        @Override // kotlin.jvm.functions.Function1
        public final F.d invoke(C0384l c0384l) {
            return new F.d(c0384l.f8257a, c0384l.f8258b, c0384l.c, c0384l.f8259d);
        }
    });
}
