package p231s4;

import C4.G;
import C4.w;
import android.graphics.Bitmap;
import com.jieli.lib.gif.GifError;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import p182o4.c;
import p182o4.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f37589m = new w(0, (byte) 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final w f37590n = new w(0, (byte) 0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a f37591o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Inflater f37592p;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x007e  */
    @Override // p182o4.c
    public final e f(int i3, byte[] bArr, boolean z10) {
        char c;
        int[] iArr;
        p182o4.b bVar;
        int i10;
        int i11;
        int iQ;
        int i12;
        int i13;
        int iS;
        w wVar = this.f37589m;
        wVar.y(i3, bArr);
        char c10 = 255;
        if (wVar.b() > 0 && (wVar.f646b[wVar.c] & 255) == 120) {
            if (this.f37592p == null) {
                this.f37592p = new Inflater();
            }
            Inflater inflater = this.f37592p;
            w wVar2 = this.f37590n;
            if (G.o(wVar, wVar2, inflater)) {
                wVar.y(wVar2.f647d, wVar2.f646b);
            }
        }
        a aVar = this.f37591o;
        int i14 = 0;
        aVar.f37583d = 0;
        int[] iArr2 = aVar.f37582b;
        w wVar3 = aVar.f37581a;
        aVar.f37584e = 0;
        aVar.f37585f = 0;
        aVar.f37586g = 0;
        aVar.f37587h = 0;
        aVar.f37588i = 0;
        wVar3.x(0);
        aVar.c = false;
        ArrayList arrayList = new ArrayList();
        while (wVar.b() >= 3) {
            int i15 = wVar.f647d;
            int iQ2 = wVar.q();
            int iV = wVar.v();
            int i16 = wVar.c + iV;
            if (i16 > i15) {
                wVar.A(i15);
                c = c10;
                i10 = i14;
                iArr = iArr2;
                bVar = null;
            } else {
                char c11 = 128;
                if (iQ2 != 128) {
                    switch (iQ2) {
                        case 20:
                            if (iV % 5 == 2) {
                                wVar.B(2);
                                Arrays.fill(iArr2, i14);
                                int i17 = iV / 5;
                                int i18 = i14;
                                while (i18 < i17) {
                                    int iQ3 = wVar.q();
                                    int iQ4 = wVar.q();
                                    int iQ5 = wVar.q();
                                    int iQ6 = wVar.q();
                                    int iQ7 = wVar.q();
                                    char c12 = c11;
                                    double d10 = iQ4;
                                    double d11 = iQ5 + GifError.ERR_UNKNOWN_MODE;
                                    int i19 = iQ6 + GifError.ERR_UNKNOWN_MODE;
                                    int[] iArr3 = iArr2;
                                    double d12 = i19;
                                    iArr3[iQ3] = (G.g((int) ((1.402d * d11) + d10), 0, 255) << 16) | (iQ7 << 24) | (G.g((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255) << 8) | G.g((int) ((d12 * 1.772d) + d10), 0, 255);
                                    i18++;
                                    c11 = c12;
                                    c10 = 255;
                                    iArr2 = iArr3;
                                }
                                c = c10;
                                iArr = iArr2;
                                aVar.c = true;
                            } else {
                                c = c10;
                                iArr = iArr2;
                            }
                            break;
                        case 21:
                            if (iV >= 4) {
                                wVar.B(3);
                                int i20 = iV - 4;
                                if (((128 & wVar.q()) != 0 ? 1 : i14) == 0) {
                                    i12 = wVar3.c;
                                    i13 = wVar3.f647d;
                                    if (i12 < i13 && i20 > 0) {
                                        int iMin = Math.min(i20, i13 - i12);
                                        wVar.e(i12, iMin, wVar3.f646b);
                                        wVar3.A(i12 + iMin);
                                    }
                                } else if (i20 >= 7 && (iS = wVar.s()) >= 4) {
                                    aVar.f37587h = wVar.v();
                                    aVar.f37588i = wVar.v();
                                    wVar3.x(iS - 4);
                                    i20 = iV - 11;
                                    i12 = wVar3.c;
                                    i13 = wVar3.f647d;
                                    if (i12 < i13) {
                                        int iMin2 = Math.min(i20, i13 - i12);
                                        wVar.e(i12, iMin2, wVar3.f646b);
                                        wVar3.A(i12 + iMin2);
                                    }
                                }
                            }
                            c = c10;
                            iArr = iArr2;
                            break;
                        case 22:
                            if (iV >= 19) {
                                aVar.f37583d = wVar.v();
                                aVar.f37584e = wVar.v();
                                wVar.B(11);
                                aVar.f37585f = wVar.v();
                                aVar.f37586g = wVar.v();
                            }
                            c = c10;
                            iArr = iArr2;
                            break;
                        default:
                            c = c10;
                            iArr = iArr2;
                            break;
                    }
                    i10 = 0;
                    bVar = null;
                } else {
                    c = c10;
                    iArr = iArr2;
                    if (aVar.f37583d == 0 || aVar.f37584e == 0 || aVar.f37587h == 0 || aVar.f37588i == 0 || (i11 = wVar3.f647d) == 0 || wVar3.c != i11 || !aVar.c) {
                        bVar = null;
                    } else {
                        wVar3.A(0);
                        int i21 = aVar.f37587h * aVar.f37588i;
                        int[] iArr4 = new int[i21];
                        int i22 = 0;
                        while (i22 < i21) {
                            int iQ8 = wVar3.q();
                            if (iQ8 != 0) {
                                iQ = i22 + 1;
                                iArr4[i22] = iArr[iQ8];
                            } else {
                                int iQ9 = wVar3.q();
                                if (iQ9 != 0) {
                                    iQ = ((iQ9 & 64) == 0 ? iQ9 & 63 : ((iQ9 & 63) << 8) | wVar3.q()) + i22;
                                    Arrays.fill(iArr4, i22, iQ, (iQ9 & 128) == 0 ? 0 : iArr[wVar3.q()]);
                                }
                            }
                            i22 = iQ;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr4, aVar.f37587h, aVar.f37588i, Bitmap.Config.ARGB_8888);
                        float f10 = aVar.f37585f;
                        float f11 = aVar.f37583d;
                        float f12 = f10 / f11;
                        float f13 = aVar.f37586g;
                        float f14 = aVar.f37584e;
                        bVar = new p182o4.b(null, null, null, bitmapCreateBitmap, f13 / f14, 0, 0, f12, 0, Integer.MIN_VALUE, -3.4028235E38f, aVar.f37587h / f11, aVar.f37588i / f14, false, -16777216, Integer.MIN_VALUE, CropImageView.DEFAULT_ASPECT_RATIO);
                    }
                    i10 = 0;
                    aVar.f37583d = 0;
                    aVar.f37584e = 0;
                    aVar.f37585f = 0;
                    aVar.f37586g = 0;
                    aVar.f37587h = 0;
                    aVar.f37588i = 0;
                    wVar3.x(0);
                    aVar.c = false;
                }
                wVar.A(i16);
            }
            if (bVar != null) {
                arrayList.add(bVar);
            }
            i14 = i10;
            c10 = c;
            iArr2 = iArr;
        }
        return new com.ugreen.unisdk.h6magic.custom.ota.e(Collections.unmodifiableList(arrayList), 21);
    }
}
