package A3;

import H1.F;
import I1.h;
import Qd.t;
import Qd.u;
import Qd.w;
import android.graphics.Color;
import android.util.Log;
import androidx.compose.animation.core.AbstractC0385m;
import androidx.compose.animation.core.e0;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.facebook.soloader.SoLoaderDSONotFoundError;
import com.facebook.soloader.SoLoaderULError;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.reflect.y;
import p045d6.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements d, F, t, p089gc.b, e0, v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f55b;

    public /* synthetic */ e(int i3) {
        this.f54a = i3;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
    @Override // H1.F
    public Object c(com.airbnb.lottie.parser.moshi.b bVar, float f10) {
        int i3;
        int iArgb;
        float f11;
        int iArgb2;
        float f12;
        float f13;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 0;
        boolean z10 = bVar.B() == JsonReader$Token.BEGIN_ARRAY;
        if (z10) {
            bVar.a();
        }
        while (bVar.m()) {
            arrayList.add(Float.valueOf((float) bVar.r()));
        }
        int i12 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f55b = 2;
        }
        if (z10) {
            bVar.d();
        }
        if (this.f55b == -1) {
            this.f55b = arrayList.size() / 4;
        }
        int i13 = this.f55b;
        float[] fArr = new float[i13];
        int[] iArr = new int[i13];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i3 = this.f55b * 4;
            if (i14 >= i3) {
                break;
            }
            int i17 = i14 / 4;
            double dFloatValue = ((Float) arrayList.get(i14)).floatValue();
            int i18 = i11;
            int i19 = i14 % 4;
            if (i19 != 0) {
                if (i19 == i10) {
                    i15 = (int) (dFloatValue * 255.0d);
                } else if (i19 == 2) {
                    i16 = (int) (dFloatValue * 255.0d);
                } else if (i19 == 3) {
                    iArr[i17] = Color.argb(255, i15, i16, (int) (dFloatValue * 255.0d));
                }
            } else if (i17 > 0) {
                float f14 = (float) dFloatValue;
                if (fArr[i17 - 1] >= f14) {
                    fArr[i17] = f14 + 0.01f;
                } else {
                    fArr[i17] = (float) dFloatValue;
                }
            } else {
                fArr[i17] = (float) dFloatValue;
            }
            i14++;
            i11 = i18;
            i10 = 1;
        }
        int i20 = i11;
        E1.c cVar = new E1.c(iArr, fArr);
        if (arrayList.size() <= i3) {
            return cVar;
        }
        int size = (arrayList.size() - i3) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i21 = i20;
        while (i3 < arrayList.size()) {
            if (i3 % 2 == 0) {
                fArr2[i21] = ((Float) arrayList.get(i3)).floatValue();
            } else {
                fArr3[i21] = ((Float) arrayList.get(i3)).floatValue();
                i21++;
            }
            i3++;
        }
        float[] fArrCopyOf = cVar.f1174a;
        if (fArrCopyOf.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size != 0) {
            int length = fArrCopyOf.length + size;
            float[] fArr4 = new float[length];
            int i22 = i20;
            int i23 = i22;
            int i24 = i23;
            int i25 = i24;
            while (i22 < length) {
                float f15 = i24 < fArrCopyOf.length ? fArrCopyOf[i24] : Float.NaN;
                float f16 = i25 < size ? fArr2[i25] : Float.NaN;
                if (Float.isNaN(f16) || f15 < f16) {
                    fArr4[i22] = f15;
                    i24++;
                } else if (Float.isNaN(f15) || f16 < f15) {
                    fArr4[i22] = f16;
                    i25++;
                } else {
                    fArr4[i22] = f15;
                    i24++;
                    i25++;
                    i23++;
                }
                i22++;
            }
            fArrCopyOf = i23 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i23);
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i26 = i20;
        while (i26 < length2) {
            float f17 = fArrCopyOf[i26];
            int iBinarySearch = Arrays.binarySearch(fArr, f17);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f17);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f18 = fArr3[iBinarySearch2];
                if (i13 < 2 || f17 == fArr[i20]) {
                    iArgb = iArr[i20];
                } else {
                    int i27 = 1;
                    while (true) {
                        if (i27 >= i13) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f11 = fArr[i27];
                        if (f11 >= f17 || i27 == i13 - 1) {
                            break;
                        }
                        i27++;
                    }
                    if (i27 != i13 - 1 || f17 < f11) {
                        int i28 = i27 - 1;
                        float f19 = fArr[i28];
                        int iS = com.ugreen.unisdk.h6magic.custom.ota.a.s(iArr[i28], (f17 - f19) / (f11 - f19), iArr[i27]);
                        iArgb = Color.argb((int) (f18 * 255.0f), Color.red(iS), Color.green(iS), Color.blue(iS));
                    } else {
                        iArgb = Color.argb((int) (f18 * 255.0f), Color.red(iArr[i27]), Color.green(iArr[i27]), Color.blue(iArr[i27]));
                    }
                }
                iArr2[i26] = iArgb;
            } else {
                int i29 = iArr[iBinarySearch];
                if (size < i12 || f17 <= fArr2[i20]) {
                    iArgb2 = Color.argb((int) (fArr3[i20] * 255.0f), Color.red(i29), Color.green(i29), Color.blue(i29));
                } else {
                    int i30 = 1;
                    while (true) {
                        if (i30 >= size) {
                            throw new IllegalArgumentException("Unreachable code.");
                        }
                        f12 = fArr2[i30];
                        if (f12 >= f17 || i30 == size - 1) {
                            break;
                        }
                        i30++;
                    }
                    if (f12 <= f17) {
                        f13 = fArr3[i30];
                    } else {
                        int i31 = i30 - 1;
                        float f20 = fArr2[i31];
                        f13 = h.f(fArr3[i31], fArr3[i30], (f17 - f20) / (f12 - f20));
                    }
                    iArgb2 = Color.argb((int) (f13 * 255.0f), Color.red(i29), Color.green(i29), Color.blue(i29));
                }
                iArr2[i26] = iArgb2;
            }
            i26++;
            i12 = 2;
        }
        return new E1.c(iArr2, fArrCopyOf);
    }

    @Override // p045d6.v
    public int d() {
        return this.f55b;
    }

    public void e(Object obj, Object obj2) {
        int i3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (this.f55b == 0 && obj != obj2) {
            if (obj == null) {
                this.f55b = -1;
                return;
            }
            if (obj2 == null) {
                this.f55b = 1;
                return;
            }
            if (!obj.getClass().isArray()) {
                this.f55b = ((Comparable) obj).compareTo(obj2);
                return;
            }
            int i17 = 0;
            if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                if (this.f55b == 0 && jArr != jArr2) {
                    if (jArr.length != jArr2.length) {
                        this.f55b = jArr.length >= jArr2.length ? 1 : -1;
                        return;
                    }
                    while (i17 < jArr.length && (i16 = this.f55b) == 0) {
                        long j = jArr[i17];
                        long j2 = jArr2[i17];
                        if (i16 == 0) {
                            this.f55b = Long.compare(j, j2);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                int[] iArr2 = (int[]) obj2;
                if (this.f55b == 0 && iArr != iArr2) {
                    if (iArr.length != iArr2.length) {
                        this.f55b = iArr.length >= iArr2.length ? 1 : -1;
                        return;
                    }
                    while (i17 < iArr.length && (i15 = this.f55b) == 0) {
                        int i18 = iArr[i17];
                        int i19 = iArr2[i17];
                        if (i15 == 0) {
                            this.f55b = Integer.compare(i18, i19);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                short[] sArr2 = (short[]) obj2;
                if (this.f55b == 0 && sArr != sArr2) {
                    if (sArr.length != sArr2.length) {
                        this.f55b = sArr.length >= sArr2.length ? 1 : -1;
                        return;
                    }
                    while (i17 < sArr.length && (i14 = this.f55b) == 0) {
                        short s10 = sArr[i17];
                        short s11 = sArr2[i17];
                        if (i14 == 0) {
                            this.f55b = Short.compare(s10, s11);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof char[]) {
                char[] cArr = (char[]) obj;
                char[] cArr2 = (char[]) obj2;
                if (this.f55b == 0 && cArr != cArr2) {
                    if (cArr.length != cArr2.length) {
                        this.f55b = cArr.length >= cArr2.length ? 1 : -1;
                        return;
                    }
                    while (i17 < cArr.length && (i13 = this.f55b) == 0) {
                        char c = cArr[i17];
                        char c10 = cArr2[i17];
                        if (i13 == 0) {
                            this.f55b = Character.compare(c, c10);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (this.f55b == 0 && bArr != bArr2) {
                    if (bArr.length != bArr2.length) {
                        this.f55b = bArr.length >= bArr2.length ? 1 : -1;
                        return;
                    }
                    while (i17 < bArr.length && (i12 = this.f55b) == 0) {
                        byte b10 = bArr[i17];
                        byte b11 = bArr2[i17];
                        if (i12 == 0) {
                            this.f55b = Byte.compare(b10, b11);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                if (this.f55b == 0 && dArr != dArr2) {
                    if (dArr.length != dArr2.length) {
                        this.f55b = dArr.length >= dArr2.length ? 1 : -1;
                        return;
                    }
                    while (i17 < dArr.length && (i11 = this.f55b) == 0) {
                        double d10 = dArr[i17];
                        double d11 = dArr2[i17];
                        if (i11 == 0) {
                            this.f55b = Double.compare(d10, d11);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                float[] fArr2 = (float[]) obj2;
                if (this.f55b == 0 && fArr != fArr2) {
                    if (fArr.length != fArr2.length) {
                        this.f55b = fArr.length >= fArr2.length ? 1 : -1;
                        return;
                    }
                    while (i17 < fArr.length && (i10 = this.f55b) == 0) {
                        float f10 = fArr[i17];
                        float f11 = fArr2[i17];
                        if (i10 == 0) {
                            this.f55b = Float.compare(f10, f11);
                        }
                        i17++;
                    }
                    return;
                }
                return;
            }
            if (!(obj instanceof boolean[])) {
                Object[] objArr = (Object[]) obj;
                Object[] objArr2 = (Object[]) obj2;
                if (this.f55b == 0 && objArr != objArr2) {
                    if (objArr.length != objArr2.length) {
                        this.f55b = objArr.length >= objArr2.length ? 1 : -1;
                        return;
                    }
                    while (i17 < objArr.length && this.f55b == 0) {
                        e(objArr[i17], objArr2[i17]);
                        i17++;
                    }
                    return;
                }
                return;
            }
            boolean[] zArr = (boolean[]) obj;
            boolean[] zArr2 = (boolean[]) obj2;
            if (this.f55b == 0 && zArr != zArr2) {
                if (zArr.length != zArr2.length) {
                    this.f55b = zArr.length >= zArr2.length ? 1 : -1;
                    return;
                }
                while (i17 < zArr.length && (i3 = this.f55b) == 0) {
                    boolean z10 = zArr[i17];
                    boolean z11 = zArr2[i17];
                    if (i3 == 0 && z10 != z11) {
                        if (z10) {
                            this.f55b = 1;
                        } else {
                            this.f55b = -1;
                        }
                    }
                    i17++;
                }
            }
        }
    }

    @Override // Qd.t
    public u g(u uVar) {
        int i3 = this.f55b;
        w wVar = uVar instanceof w ? (w) uVar : null;
        if (wVar != null && wVar.f4363a == i3) {
            return wVar;
        }
        w wVar2 = new w();
        wVar2.f4363a = i3;
        return wVar2;
    }

    @Override // p089gc.b
    public Object getValue(Object obj, y property) {
        Sc.d thisRef = (Sc.d) obj;
        kotlin.jvm.internal.h.g(thisRef, "thisRef");
        kotlin.jvm.internal.h.g(property, "property");
        return thisRef.f4713a.get(this.f55b);
    }

    @Override // androidx.compose.animation.core.e0
    public int i() {
        return this.f55b;
    }

    @Override // androidx.compose.animation.core.e0
    public int n() {
        return 0;
    }

    @Override // A3.d
    public boolean o(UnsatisfiedLinkError unsatisfiedLinkError, com.facebook.soloader.u[] uVarArr) {
        if (unsatisfiedLinkError instanceof SoLoaderULError) {
            SoLoaderULError soLoaderULError = (SoLoaderULError) unsatisfiedLinkError;
            String soName = soLoaderULError.getSoName();
            String message = soLoaderULError.getMessage();
            if (soName == null) {
                Log.e("SoLoader", "No so name provided in ULE, cannot recover");
                return false;
            }
            if (!(soLoaderULError instanceof SoLoaderDSONotFoundError)) {
                if (message != null && (message.contains("/app/") || message.contains("/mnt/"))) {
                    Log.e("SoLoader", "Reunpacking BackupSoSources due to " + soLoaderULError + ", retrying for specific library " + soName);
                    int length = uVarArr.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        com.facebook.soloader.u uVar = uVarArr[i3];
                        if (uVar instanceof com.facebook.soloader.b) {
                            com.facebook.soloader.b bVar = (com.facebook.soloader.b) uVar;
                            try {
                                Log.e("SoLoader", "Preparing BackupSoSource for the first time BackupSoSource");
                                bVar.d(0);
                                for (com.facebook.soloader.u uVar2 : uVarArr) {
                                    if ((uVar2 instanceof com.facebook.soloader.e) && !(uVar2 instanceof com.facebook.soloader.b)) {
                                        ((com.facebook.soloader.e) uVar2).f20424b |= 1;
                                    }
                                }
                                return true;
                            } catch (Exception e10) {
                                Log.e("SoLoader", "Encountered an exception while reunpacking BackupSoSource BackupSoSource for library " + soName + ": ", e10);
                                break;
                            }
                        }
                    }
                }
            } else if ((this.f55b & 1) != 0) {
                Log.e("SoLoader", "Reunpacking BackupSoSources due to " + soLoaderULError + ", retrying for specific library " + soName);
                try {
                    for (com.facebook.soloader.u uVar3 : uVarArr) {
                        if ((uVar3 instanceof com.facebook.soloader.b) && ((com.facebook.soloader.b) uVar3).j(soName)) {
                            return true;
                        }
                    }
                } catch (IOException e11) {
                    Log.e("SoLoader", "Failed to run recovery for backup so source due to: " + e11);
                    return false;
                }
            }
        }
        return false;
    }

    public String toString() {
        switch (this.f54a) {
            case 9:
                return String.format(null, "Status: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f55b)}, 1));
            default:
                return super.toString();
        }
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m w(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return j < ((long) this.f55b) * 1000000 ? abstractC0385m : abstractC0385m2;
    }

    public /* synthetic */ e(int i3, int i10) {
        this.f54a = i10;
        this.f55b = i3;
    }

    public e() {
        this.f54a = 10;
        this.f55b = 0;
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m r(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return abstractC0385m3;
    }
}
