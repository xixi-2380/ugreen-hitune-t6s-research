package androidx.compose.ui.layout;

import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class U {
    public static void c(V v3, int i3, int i10, float f10) {
        long jK = ve.a.k(i3, i10);
        long j = v3.f11486e;
        int i11 = T.i.c;
        v3.a0(ve.a.k(((int) (jK >> 32)) + ((int) (j >> 32)), ((int) (jK & 4294967295L)) + ((int) (j & 4294967295L))), f10, null);
    }

    public static /* synthetic */ void d(U u3, V v3, int i3, int i10) {
        u3.getClass();
        c(v3, i3, i10, CropImageView.DEFAULT_ASPECT_RATIO);
    }

    public static void e(V v3, long j, float f10) {
        long j2 = v3.f11486e;
        int i3 = T.i.c;
        v3.a0(ve.a.k(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L))), f10, null);
    }

    public static /* synthetic */ void f(U u3, V v3, long j) {
        u3.getClass();
        e(v3, j, CropImageView.DEFAULT_ASPECT_RATIO);
    }

    public static void g(U u3, V v3, int i3, int i10) {
        u3.getClass();
        long jK = ve.a.k(i3, i10);
        if (u3.a() == LayoutDirection.Ltr || u3.b() == 0) {
            long j = v3.f11486e;
            int i11 = T.i.c;
            v3.a0(ve.a.k(((int) (jK >> 32)) + ((int) (j >> 32)), ((int) (jK & 4294967295L)) + ((int) (j & 4294967295L))), CropImageView.DEFAULT_ASPECT_RATIO, null);
        } else {
            int iB = u3.b() - v3.f11483a;
            int i12 = T.i.c;
            long jK2 = ve.a.k(iB - ((int) (jK >> 32)), (int) (jK & 4294967295L));
            long j2 = v3.f11486e;
            v3.a0(ve.a.k(((int) (jK2 >> 32)) + ((int) (j2 >> 32)), ((int) (jK2 & 4294967295L)) + ((int) (j2 & 4294967295L))), CropImageView.DEFAULT_ASPECT_RATIO, null);
        }
    }

    public static void h(U u3, V v3, int i3, int i10) {
        Function1 function1 = W.f11487a;
        u3.getClass();
        long jK = ve.a.k(i3, i10);
        if (u3.a() == LayoutDirection.Ltr || u3.b() == 0) {
            long j = v3.f11486e;
            int i11 = T.i.c;
            v3.a0(ve.a.k(((int) (jK >> 32)) + ((int) (j >> 32)), ((int) (jK & 4294967295L)) + ((int) (j & 4294967295L))), CropImageView.DEFAULT_ASPECT_RATIO, function1);
        } else {
            int iB = u3.b() - v3.f11483a;
            int i12 = T.i.c;
            long jK2 = ve.a.k(iB - ((int) (jK >> 32)), (int) (jK & 4294967295L));
            long j2 = v3.f11486e;
            v3.a0(ve.a.k(((int) (jK2 >> 32)) + ((int) (j2 >> 32)), ((int) (jK2 & 4294967295L)) + ((int) (j2 & 4294967295L))), CropImageView.DEFAULT_ASPECT_RATIO, function1);
        }
    }

    public static void i(U u3, V v3, long j, Function1 function1, int i3) {
        if ((i3 & 4) != 0) {
            function1 = W.f11487a;
        }
        if (u3.a() == LayoutDirection.Ltr || u3.b() == 0) {
            long j2 = v3.f11486e;
            int i10 = T.i.c;
            v3.a0(ve.a.k(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (4294967295L & j2))), CropImageView.DEFAULT_ASPECT_RATIO, function1);
        } else {
            int iB = u3.b() - v3.f11483a;
            int i11 = T.i.c;
            long jK = ve.a.k(iB - ((int) (j >> 32)), (int) (j & 4294967295L));
            long j3 = v3.f11486e;
            v3.a0(ve.a.k(((int) (jK >> 32)) + ((int) (j3 >> 32)), ((int) (jK & 4294967295L)) + ((int) (4294967295L & j3))), CropImageView.DEFAULT_ASPECT_RATIO, function1);
        }
    }

    public static void j(V v3, int i3, int i10, Function1 function1) {
        long jK = ve.a.k(i3, i10);
        long j = v3.f11486e;
        int i11 = T.i.c;
        v3.a0(ve.a.k(((int) (jK >> 32)) + ((int) (j >> 32)), ((int) (jK & 4294967295L)) + ((int) (j & 4294967295L))), CropImageView.DEFAULT_ASPECT_RATIO, function1);
    }

    public static /* synthetic */ void k(U u3, V v3, int i3, int i10, Function1 function1, int i11) {
        if ((i11 & 8) != 0) {
            function1 = W.f11487a;
        }
        u3.getClass();
        j(v3, i3, i10, function1);
    }

    public static void l(V v3, long j, float f10, Function1 function1) {
        long j2 = v3.f11486e;
        int i3 = T.i.c;
        v3.a0(ve.a.k(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L))), f10, function1);
    }

    public static /* synthetic */ void m(U u3, V v3, long j, Function1 function1, int i3) {
        if ((i3 & 4) != 0) {
            function1 = W.f11487a;
        }
        u3.getClass();
        l(v3, j, CropImageView.DEFAULT_ASPECT_RATIO, function1);
    }

    public abstract LayoutDirection a();

    public abstract int b();
}
