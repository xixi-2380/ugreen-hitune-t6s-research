package androidx.compose.material3;

import androidx.compose.material3.tokens.TypographyKeyTokens;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.R0 f9996a = new androidx.compose.runtime.R0(new p051dc.a() { // from class: androidx.compose.material3.TypographyKt$LocalTypography$1
        @Override // p051dc.a
        public final O3 invoke() {
            return new O3();
        }
    });

    public static final androidx.compose.ui.text.B a(O3 o3, TypographyKeyTokens typographyKeyTokens) {
        switch (P3.f9988a[typographyKeyTokens.ordinal()]) {
            case 1:
                return o3.f9963a;
            case 2:
                return o3.f9964b;
            case 3:
                return o3.c;
            case 4:
                return o3.f9965d;
            case 5:
                return o3.f9966e;
            case 6:
                return o3.f9967f;
            case 7:
                return o3.f9968g;
            case 8:
                return o3.f9969h;
            case 9:
                return o3.f9970i;
            case 10:
                return o3.j;
            case 11:
                return o3.k;
            case 12:
                return o3.f9971l;
            case 13:
                return o3.f9972m;
            case 14:
                return o3.f9973n;
            case 15:
                return o3.f9974o;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
