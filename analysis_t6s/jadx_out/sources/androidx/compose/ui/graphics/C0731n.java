package androidx.compose.ui.graphics;

import android.graphics.BlendModeColorFilter;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0731n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0731n f11246a = new C0731n();

    public final BlendModeColorFilter a(long j, int i3) {
        AbstractC0730m.e();
        return AbstractC0730m.a(C.s(j), AbstractC0720c.a(i3));
    }

    public final C0729l b(BlendModeColorFilter blendModeColorFilter) {
        int i3;
        long color = ((long) blendModeColorFilter.getColor()) << 32;
        int i10 = C0737u.f11264g;
        switch (AbstractC0719b.f11160a[blendModeColorFilter.getMode().ordinal()]) {
            case 1:
                i3 = 0;
                break;
            case 2:
                i3 = 1;
                break;
            case 3:
                i3 = 2;
                break;
            case 4:
            default:
                i3 = 3;
                break;
            case 5:
                i3 = 4;
                break;
            case 6:
                i3 = 5;
                break;
            case 7:
                i3 = 6;
                break;
            case 8:
                i3 = 7;
                break;
            case 9:
                i3 = 8;
                break;
            case 10:
                i3 = 9;
                break;
            case 11:
                i3 = 10;
                break;
            case 12:
                i3 = 11;
                break;
            case 13:
                i3 = 12;
                break;
            case 14:
                i3 = 13;
                break;
            case 15:
                i3 = 14;
                break;
            case 16:
                i3 = 15;
                break;
            case 17:
                i3 = 16;
                break;
            case 18:
                i3 = 17;
                break;
            case 19:
                i3 = 18;
                break;
            case 20:
                i3 = 19;
                break;
            case 21:
                i3 = 20;
                break;
            case 22:
                i3 = 21;
                break;
            case 23:
                i3 = 22;
                break;
            case 24:
                i3 = 23;
                break;
            case 25:
                i3 = 24;
                break;
            case 26:
                i3 = 25;
                break;
            case 27:
                i3 = 26;
                break;
            case 28:
                i3 = 27;
                break;
            case 29:
                i3 = 28;
                break;
        }
        return new C0729l(color, i3, blendModeColorFilter);
    }
}
