package p207q4;

import C4.G;
import C4.v;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.jieli.lib.gif.GifError;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f37391h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f37392i = {0, Mmi.AU_MMI_RWS_POWER_OFF, Mmi.AU_MMI_AUDIO_VAD_CLOSE, -1};
    public static final byte[] j = {0, 17, 34, Mmi.AU_MMI_AV_STOP, 68, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, Mmi.AU_MMI_RWS_POWER_OFF, Mmi.AU_MMI_AUDIO_VAD_CLOSE, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f37393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f37394b;
    public final Canvas c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f37395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f37396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f37397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f37398g;

    public i(int i3, int i10) {
        Paint paint = new Paint();
        this.f37393a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f37394b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.c = new Canvas();
        this.f37395d = new c(719, 575, 0, 719, 0, 575);
        this.f37396e = new b(0, new int[]{0, -1, -16777216, -8421505}, b(), c());
        this.f37397f = new h(i3, i10);
    }

    public static byte[] a(int i3, int i10, v vVar) {
        byte[] bArr = new byte[i3];
        for (int i11 = 0; i11 < i3; i11++) {
            bArr[i11] = (byte) vVar.h(i10);
        }
        return bArr;
    }

    public static int[] b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i3 = 1; i3 < 16; i3++) {
            if (i3 < 8) {
                iArr[i3] = d(255, (i3 & 1) != 0 ? 255 : 0, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i3] = d(255, (i3 & 1) != 0 ? 127 : 0, (i3 & 2) != 0 ? 127 : 0, (i3 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] c() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            if (i3 < 8) {
                iArr[i3] = d(63, (i3 & 1) != 0 ? 255 : 0, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) == 0 ? 0 : 255);
            } else {
                int i10 = i3 & OptionNumberRegistry.RESERVED_3;
                if (i10 == 0) {
                    iArr[i3] = d(255, ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? 170 : 0), ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0), ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170));
                } else if (i10 == 8) {
                    iArr[i3] = d(127, ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? 170 : 0), ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0), ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170));
                } else if (i10 == 128) {
                    iArr[i3] = d(255, ((i3 & 1) != 0 ? 43 : 0) + 127 + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + 127 + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + 127 + ((i3 & 64) == 0 ? 0 : 85));
                } else if (i10 == 136) {
                    iArr[i3] = d(255, ((i3 & 1) != 0 ? 43 : 0) + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + ((i3 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int d(int i3, int i10, int i11, int i12) {
        return (i3 << 24) | (i10 << 16) | (i11 << 8) | i12;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:119:0x0203 A[LOOP:3: B:87:0x0156->B:119:0x0203, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ff A[SYNTHETIC] */
    public static void e(byte[] bArr, int[] iArr, int i3, int i10, int i11, Paint paint, Canvas canvas) {
        byte[] bArr2;
        char c;
        char c10;
        int iH;
        int iH2;
        boolean z10;
        int iH3;
        int iH4;
        int iH5;
        int i12;
        int i13;
        boolean z11;
        int iH6;
        v vVar = new v(bArr, bArr.length);
        int i14 = i10;
        int i15 = i11;
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        byte[] bArrA3 = null;
        while (vVar.b() != 0) {
            int i16 = 8;
            int iH7 = vVar.h(8);
            if (iH7 != 240) {
                int i17 = 3;
                int i18 = 2;
                int i19 = 4;
                switch (iH7) {
                    case 16:
                        if (i3 == 3) {
                            bArr2 = bArrA == null ? f37392i : bArrA;
                        } else if (i3 == 2) {
                            bArr2 = bArrA3 == null ? f37391h : bArrA3;
                        } else {
                            bArr2 = null;
                        }
                        boolean z12 = false;
                        while (true) {
                            int iH8 = vVar.h(2);
                            if (iH8 != 0) {
                                iH = iH8;
                                iH2 = 1;
                            } else {
                                if (vVar.g()) {
                                    int iH9 = vVar.h(3) + 3;
                                    iH = vVar.h(2);
                                    iH2 = iH9;
                                } else {
                                    if (vVar.g()) {
                                        iH2 = 1;
                                        c = '\b';
                                        c10 = 4;
                                    } else {
                                        int iH10 = vVar.h(2);
                                        if (iH10 == 0) {
                                            c = '\b';
                                            c10 = 4;
                                            z12 = true;
                                        } else if (iH10 == 1) {
                                            c = '\b';
                                            c10 = 4;
                                            iH2 = 2;
                                        } else if (iH10 == 2) {
                                            c = '\b';
                                            c10 = 4;
                                            iH2 = vVar.h(4) + 12;
                                            iH = vVar.h(2);
                                            z12 = z12;
                                        } else if (iH10 != 3) {
                                            z12 = z12;
                                            c = '\b';
                                            c10 = 4;
                                        } else {
                                            c = '\b';
                                            int iH11 = vVar.h(8) + 29;
                                            iH = vVar.h(2);
                                            z12 = z12;
                                            iH2 = iH11;
                                            c10 = 4;
                                        }
                                        iH = 0;
                                        iH2 = 0;
                                    }
                                    iH = 0;
                                }
                                if (iH2 == 0 && paint != null) {
                                    if (bArr2 != 0) {
                                        iH = bArr2[iH];
                                    }
                                    paint.setColor(iArr[iH]);
                                    canvas.drawRect(i14, i15, i14 + iH2, i15 + 1, paint);
                                }
                                i14 += iH2;
                                if (z12) {
                                    vVar.c();
                                } else {
                                    paint = paint;
                                    z12 = z12;
                                }
                            }
                            c = '\b';
                            c10 = 4;
                            if (iH2 == 0) {
                            }
                            i14 += iH2;
                            if (z12) {
                                vVar.c();
                            } else {
                                paint = paint;
                                z12 = z12;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr3 = i3 == 3 ? bArrA2 == null ? j : bArrA2 : null;
                        boolean z13 = false;
                        while (true) {
                            int iH12 = vVar.h(i19);
                            if (iH12 != 0) {
                                z10 = z13;
                                iH5 = iH12;
                                iH3 = 1;
                            } else if (vVar.g()) {
                                if (vVar.g()) {
                                    int iH13 = vVar.h(i18);
                                    if (iH13 == 0) {
                                        z10 = z13;
                                        iH3 = 1;
                                    } else if (iH13 != 1) {
                                        if (iH13 == i18) {
                                            iH3 = vVar.h(i19) + 9;
                                            iH4 = vVar.h(i19);
                                        } else if (iH13 != i17) {
                                            z10 = z13;
                                            iH3 = 0;
                                        } else {
                                            iH3 = vVar.h(i16) + 25;
                                            iH4 = vVar.h(i19);
                                        }
                                        iH5 = iH4;
                                    } else {
                                        z10 = z13;
                                        iH3 = i18;
                                    }
                                    iH5 = 0;
                                } else {
                                    iH3 = vVar.h(i18) + 4;
                                    iH5 = vVar.h(i19);
                                }
                                z10 = z13;
                            } else {
                                int iH14 = vVar.h(i17);
                                if (iH14 != 0) {
                                    iH3 = iH14 + 2;
                                    z10 = z13;
                                } else {
                                    z10 = true;
                                    iH3 = 0;
                                }
                                iH5 = 0;
                            }
                            if (iH3 == 0 || paint == 0) {
                                i12 = i17;
                                i13 = i18;
                            } else {
                                if (bArr3 != 0) {
                                    iH5 = bArr3[iH5];
                                }
                                paint.setColor(iArr[iH5]);
                                i12 = i17;
                                i13 = 2;
                                canvas.drawRect(i14, i15, i14 + iH3, i15 + 1, paint);
                            }
                            i14 += iH3;
                            if (z10) {
                                vVar.c();
                            } else {
                                z13 = z10;
                                i17 = i12;
                                i18 = i13;
                                i19 = 4;
                                i16 = 8;
                            }
                            break;
                        }
                        break;
                    case 18:
                        boolean z14 = false;
                        while (true) {
                            int iH15 = vVar.h(8);
                            if (iH15 != 0) {
                                z11 = z14;
                                iH6 = 1;
                            } else if (vVar.g()) {
                                z11 = z14;
                                iH6 = vVar.h(7);
                                iH15 = vVar.h(8);
                            } else {
                                int iH16 = vVar.h(7);
                                if (iH16 != 0) {
                                    z11 = z14;
                                    iH6 = iH16;
                                    iH15 = 0;
                                } else {
                                    z11 = true;
                                    iH15 = 0;
                                    iH6 = 0;
                                }
                            }
                            if (iH6 != 0 && paint != 0) {
                                paint.setColor(iArr[iH15]);
                                canvas.drawRect(i14, i15, i14 + iH6, i15 + 1, paint);
                            }
                            i14 += iH6;
                            if (!z11) {
                                z14 = z11;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iH7) {
                            case 32:
                                bArrA3 = a(4, 4, vVar);
                                break;
                            case 33:
                                bArrA = a(4, 8, vVar);
                                break;
                            case 34:
                                bArrA2 = a(16, 8, vVar);
                                break;
                        }
                        break;
                }
            } else {
                i15 += 2;
                i14 = i10;
            }
        }
    }

    public static b f(v vVar, int i3) {
        int[] iArr;
        int iH;
        int i10;
        int iH2;
        int iH3;
        int iH4;
        int i11 = 8;
        int iH5 = vVar.h(8);
        vVar.q(8);
        int i12 = 2;
        int i13 = i3 - 2;
        int i14 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrB = b();
        int[] iArrC = c();
        while (i13 > 0) {
            int iH6 = vVar.h(i11);
            int iH7 = vVar.h(i11);
            if ((iH7 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (iH7 & 64) != 0 ? iArrB : iArrC;
            }
            if ((iH7 & 1) != 0) {
                iH3 = vVar.h(i11);
                iH4 = vVar.h(i11);
                iH = vVar.h(i11);
                iH2 = vVar.h(i11);
                i10 = i13 - 6;
            } else {
                int iH8 = vVar.h(6) << i12;
                int iH9 = vVar.h(4) << 4;
                iH = vVar.h(4) << 4;
                i10 = i13 - 4;
                iH2 = vVar.h(i12) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH4 = i14;
                iH = iH4;
                iH2 = 255;
            }
            double d10 = iH3;
            double d11 = iH4 + GifError.ERR_UNKNOWN_MODE;
            double d12 = iH + GifError.ERR_UNKNOWN_MODE;
            iArr[iH6] = d((byte) (255 - (iH2 & 255)), G.g((int) ((1.402d * d11) + d10), 0, 255), G.g((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255), G.g((int) ((d12 * 1.772d) + d10), 0, 255));
            i13 = i10;
            i14 = 0;
            iH5 = iH5;
            iArrC = iArrC;
            i11 = 8;
            i12 = 2;
        }
        return new b(iH5, iArr2, iArrB, iArrC);
    }

    public static d g(v vVar) {
        byte[] bArr;
        int iH = vVar.h(16);
        vVar.q(4);
        int iH2 = vVar.h(2);
        boolean zG = vVar.g();
        vVar.q(1);
        byte[] bArr2 = G.f579f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = vVar.h(16);
                int iH4 = vVar.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    vVar.j(iH3, bArr2);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    vVar.j(iH4, bArr);
                }
            }
            return new d(iH, zG, bArr2, bArr);
        }
        vVar.q(vVar.h(8) * 16);
        bArr = bArr2;
        return new d(iH, zG, bArr2, bArr);
    }
}
