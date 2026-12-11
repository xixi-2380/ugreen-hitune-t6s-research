package p072f3;

import T2.d;
import T2.e;
import Z2.g;
import com.facebook.common.internal.ImmutableList;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ImmutableList f30310a;

    static {
        ImmutableList immutableListOf = ImmutableList.of((Object[]) new Integer[]{2, 7, 4, 5});
        h.f(immutableListOf, "of(...)");
        f30310a = immutableListOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int a(e eVar, g encodedImage) {
        int i3;
        h.g(encodedImage, "encodedImage");
        encodedImage.C();
        Integer numValueOf = Integer.valueOf(encodedImage.f6489d);
        ImmutableList immutableList = f30310a;
        int iIndexOf = immutableList.indexOf(numValueOf);
        if (iIndexOf < 0) {
            throw new IllegalArgumentException("Only accepts inverted exif orientations");
        }
        if (eVar.a()) {
            i3 = 0;
        } else {
            if (eVar.a()) {
                throw new IllegalStateException("Rotation is set to use EXIF");
            }
            i3 = eVar.f4817a;
        }
        E e10 = immutableList.get(((i3 / 90) + iIndexOf) % immutableList.size());
        h.f(e10, "get(...)");
        return ((Number) e10).intValue();
    }

    public static final int b(e eVar, g encodedImage) {
        h.g(encodedImage, "encodedImage");
        int i3 = eVar.f4817a;
        int i10 = 0;
        if (i3 == -2) {
            return 0;
        }
        encodedImage.C();
        int i11 = encodedImage.c;
        if (i11 == 90 || i11 == 180 || i11 == 270) {
            encodedImage.C();
            i10 = encodedImage.c;
        }
        if (eVar.a()) {
            return i10;
        }
        if (eVar.a()) {
            throw new IllegalStateException("Rotation is set to use EXIF");
        }
        return (i3 + i10) % 360;
    }

    public static final int c(e eVar, d dVar, g encodedImage, boolean z10) {
        int i3;
        int i10;
        h.g(encodedImage, "encodedImage");
        if (z10 && dVar != null) {
            int iB = b(eVar, encodedImage);
            encodedImage.C();
            int iA = f30310a.contains(Integer.valueOf(encodedImage.f6489d)) ? a(eVar, encodedImage) : 0;
            boolean z11 = iB == 90 || iB == 270 || iA == 5 || iA == 7;
            if (z11) {
                encodedImage.C();
                i3 = encodedImage.f6491f;
            } else {
                encodedImage.C();
                i3 = encodedImage.f6490e;
            }
            if (z11) {
                encodedImage.C();
                i10 = encodedImage.f6490e;
            } else {
                encodedImage.C();
                i10 = encodedImage.f6491f;
            }
            float f10 = i3;
            float f11 = i10;
            float fMax = Math.max(dVar.f4814a / f10, dVar.f4815b / f11);
            if (f10 * fMax > 2048.0f) {
                fMax = 2048.0f / f10;
            }
            if (f11 * fMax > 2048.0f) {
                fMax = 2048.0f / f11;
            }
            int i11 = (int) ((fMax * 8) + 0.6666667f);
            if (i11 <= 8) {
                if (i11 < 1) {
                    return 1;
                }
                return i11;
            }
        }
        return 8;
    }
}
