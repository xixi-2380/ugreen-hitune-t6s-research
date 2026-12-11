package N3;

import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.luck.picture.lib.config.Crop;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: renamed from: N3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0236a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f3563a = {com.realsil.sdk.bbpro.equalizer.e.FS_96K, 88200, 64000, com.realsil.sdk.bbpro.equalizer.e.FS_48K, com.realsil.sdk.bbpro.equalizer.e.FS_441K, 32000, ErrorCode.ERROR_TTS_INVALID_PARA, 22050, 16000, ErrorCode.MSP_ERROR_HTTP_BASE, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f3564b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    public static final int[] c = {1, 2, 3, 6};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f3565d = {com.realsil.sdk.bbpro.equalizer.e.FS_48K, com.realsil.sdk.bbpro.equalizer.e.FS_441K, 32000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f3566e = {ErrorCode.ERROR_TTS_INVALID_PARA, 22050, 16000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f3567f = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f3568g = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f3569h = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, HttpStatusCodesKt.HTTP_EXPECTATION_FAILED, 487, 557, Crop.REQUEST_EDIT_CROP, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f3570i = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};
    public static final int[] j = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] k = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, com.realsil.sdk.bbpro.equalizer.e.FS_441K, -1, -1, ErrorCode.MSP_ERROR_HTTP_BASE, ErrorCode.ERROR_TTS_INVALID_PARA, com.realsil.sdk.bbpro.equalizer.e.FS_48K, -1, -1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f3571l = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f3572m = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f3573n = {com.realsil.sdk.bbpro.equalizer.e.FS_441K, com.realsil.sdk.bbpro.equalizer.e.FS_48K, 32000};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f3574o = {32000, 64000, com.realsil.sdk.bbpro.equalizer.e.FS_96K, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f3575p = {32000, com.realsil.sdk.bbpro.equalizer.e.FS_48K, 56000, 64000, 80000, com.realsil.sdk.bbpro.equalizer.e.FS_96K, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f3576q = {32000, com.realsil.sdk.bbpro.equalizer.e.FS_48K, 56000, 64000, 80000, com.realsil.sdk.bbpro.equalizer.e.FS_96K, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f3577r = {32000, BluetoothConstant.CONNECT_TIMEOUT, com.realsil.sdk.bbpro.equalizer.e.FS_48K, 56000, 64000, 80000, com.realsil.sdk.bbpro.equalizer.e.FS_96K, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f3578s = {8000, 16000, ErrorCode.ERROR_TTS_INVALID_PARA, 32000, BluetoothConstant.CONNECT_TIMEOUT, com.realsil.sdk.bbpro.equalizer.e.FS_48K, 56000, 64000, 80000, com.realsil.sdk.bbpro.equalizer.e.FS_96K, 112000, 128000, 144000, 160000};

    public static ArrayList a(byte[] bArr) {
        long j2 = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * 1000000000) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j2).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static int b(int i3, int i10) {
        int i11 = i10 / 2;
        if (i3 < 0 || i3 >= 3 || i10 < 0 || i11 >= 19) {
            return -1;
        }
        int i12 = f3565d[i3];
        if (i12 == 44100) {
            return ((i10 % 2) + f3569h[i11]) * 2;
        }
        int i13 = f3568g[i11];
        return i12 == 32000 ? i13 * 6 : i13 * 4;
    }

    public static void c(int i3, C4.w wVar) {
        wVar.x(7);
        byte[] bArr = wVar.f646b;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i3 >> 16) & 255);
        bArr[5] = (byte) ((i3 >> 8) & 255);
        bArr[6] = (byte) (i3 & 255);
    }

    public static int d(int i3) {
        if (i3 == 2) {
            return 10;
        }
        if (i3 == 5) {
            return 11;
        }
        if (i3 == 29) {
            return 12;
        }
        if (i3 == 42) {
            return 16;
        }
        if (i3 != 22) {
            return i3 != 23 ? 0 : 15;
        }
        return Pow2.MAX_POW2;
    }

    public static int e(int i3) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        if ((i3 & (-2097152)) != -2097152 || (i10 = (i3 >>> 19) & 3) == 1 || (i11 = (i3 >>> 17) & 3) == 0 || (i12 = (i3 >>> 12) & 15) == 0 || i12 == 15 || (i13 = (i3 >>> 10) & 3) == 3) {
            return -1;
        }
        int i15 = f3573n[i13];
        if (i10 == 2) {
            i15 /= 2;
        } else if (i10 == 0) {
            i15 /= 4;
        }
        int i16 = (i3 >>> 9) & 1;
        if (i11 == 3) {
            return ((((i10 == 3 ? f3574o[i12 - 1] : f3575p[i12 - 1]) * 12) / i15) + i16) * 4;
        }
        if (i10 == 3) {
            i14 = i11 == 2 ? f3576q[i12 - 1] : f3577r[i12 - 1];
        } else {
            i14 = f3578s[i12 - 1];
        }
        if (i10 == 3) {
            return ((i14 * 144) / i15) + i16;
        }
        return (((i11 == 1 ? 72 : 144) * i14) / i15) + i16;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static D4.g f(C4.v vVar) {
        int i3;
        int i10;
        int iH = vVar.h(16);
        int iH2 = vVar.h(16);
        if (iH2 == 65535) {
            iH2 = vVar.h(24);
            i3 = 7;
        } else {
            i3 = 4;
        }
        int i11 = iH2 + i3;
        if (iH == 44097) {
            i11 += 2;
        }
        if (vVar.h(2) == 3) {
            do {
                vVar.h(2);
            } while (vVar.g());
        }
        int iH3 = vVar.h(10);
        if (vVar.g() && vVar.h(3) > 0) {
            vVar.q(2);
        }
        int i12 = vVar.g() ? 48000 : 44100;
        int iH4 = vVar.h(4);
        int[] iArr = f3570i;
        if (i12 == 44100 && iH4 == 13) {
            i10 = iArr[iH4];
        } else if (i12 != 48000 || iH4 >= 14) {
            i10 = 0;
        } else {
            int i13 = iArr[iH4];
            int i14 = iH3 % 5;
            if (i14 == 1) {
                if (iH4 != 3 || iH4 == 8) {
                    i10 = i13 + 1;
                } else {
                    i10 = i13;
                }
            } else if (i14 != 2) {
                if (i14 == 3) {
                    if (iH4 != 3) {
                    }
                    i10 = i13 + 1;
                } else if (i14 == 4 && (iH4 == 3 || iH4 == 8 || iH4 == 11)) {
                    i10 = i13 + 1;
                } else {
                    i10 = i13;
                }
            } else if (iH4 == 8 || iH4 == 11) {
                i10 = i13 + 1;
            } else {
                i10 = i13;
            }
        }
        return new D4.g(i12, i11, i10);
    }

    public static B4.r g(C4.v vVar, boolean z10) throws ParserException {
        int iH;
        int iH2;
        int iH3 = vVar.h(5);
        if (iH3 == 31) {
            iH3 = vVar.h(6) + 32;
        }
        int iH4 = vVar.h(4);
        int[] iArr = f3563a;
        if (iH4 == 15) {
            iH = vVar.h(24);
        } else {
            if (iH4 >= 13) {
                throw ParserException.createForMalformedContainer(null, null);
            }
            iH = iArr[iH4];
        }
        int iH5 = vVar.h(4);
        String strI = D0.c.i(19, iH3, "mp4a.40.");
        if (iH3 == 5 || iH3 == 29) {
            int iH6 = vVar.h(4);
            if (iH6 == 15) {
                iH2 = vVar.h(24);
            } else {
                if (iH6 >= 13) {
                    throw ParserException.createForMalformedContainer(null, null);
                }
                iH2 = iArr[iH6];
            }
            iH = iH2;
            int iH7 = vVar.h(5);
            if (iH7 == 31) {
                iH7 = vVar.h(6) + 32;
            }
            iH3 = iH7;
            if (iH3 == 22) {
                iH5 = vVar.h(4);
            }
        }
        if (z10) {
            if (iH3 != 1 && iH3 != 2 && iH3 != 3 && iH3 != 4 && iH3 != 6 && iH3 != 7 && iH3 != 17) {
                switch (iH3) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder(42);
                        sb2.append("Unsupported audio object type: ");
                        sb2.append(iH3);
                        throw ParserException.createForUnsupportedContainerFeature(sb2.toString());
                }
            }
            if (vVar.g()) {
                Log.w("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (vVar.g()) {
                vVar.q(14);
            }
            boolean zG = vVar.g();
            if (iH5 == 0) {
                throw new UnsupportedOperationException();
            }
            if (iH3 == 6 || iH3 == 20) {
                vVar.q(3);
            }
            if (zG) {
                if (iH3 == 22) {
                    vVar.q(16);
                }
                if (iH3 == 17 || iH3 == 19 || iH3 == 20 || iH3 == 23) {
                    vVar.q(3);
                }
                vVar.q(1);
            }
            switch (iH3) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iH8 = vVar.h(2);
                    if (iH8 == 2 || iH8 == 3) {
                        StringBuilder sb3 = new StringBuilder(33);
                        sb3.append("Unsupported epConfig: ");
                        sb3.append(iH8);
                        throw ParserException.createForUnsupportedContainerFeature(sb3.toString());
                    }
                    break;
            }
        }
        int i3 = f3564b[iH5];
        if (i3 != -1) {
            return new B4.r(iH, i3, strI);
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static int h(int i3) {
        int i10;
        int i11;
        if ((i3 & (-2097152)) == -2097152 && (i10 = (i3 >>> 19) & 3) != 1 && (i11 = (i3 >>> 17) & 3) != 0) {
            int i12 = (i3 >>> 12) & 15;
            int i13 = (i3 >>> 10) & 3;
            if (i12 != 0 && i12 != 15 && i13 != 3) {
                if (i11 == 1) {
                    return i10 == 3 ? 1152 : 576;
                }
                if (i11 == 2) {
                    return 1152;
                }
                if (i11 == 3) {
                    return 384;
                }
                throw new IllegalArgumentException();
            }
        }
        return -1;
    }
}
