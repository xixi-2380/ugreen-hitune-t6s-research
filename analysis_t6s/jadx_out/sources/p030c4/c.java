package p030c4;

import C4.G;
import C4.p;
import C4.q;
import O3.d;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.C1155y;
import com.google.common.base.y;
import com.luck.picture.lib.config.PictureMimeType;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13986b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f13987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13990g;

    public c(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11) {
        str.getClass();
        this.f13985a = str;
        this.f13986b = str2;
        this.c = str3;
        this.f13987d = codecCapabilities;
        this.f13988e = z10;
        this.f13989f = z11;
        this.f13990g = PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str2));
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i3, int i10, double d10) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(G.e(i3, widthAlignment) * widthAlignment, G.e(i10, heightAlignment) * heightAlignment);
        int i11 = point.x;
        int i12 = point.y;
        return (d10 == -1.0d || d10 < 1.0d) ? videoCapabilities.isSizeSupported(i11, i12) : videoCapabilities.areSizeAndRateSupported(i11, i12, Math.floor(d10));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    public static c g(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10) {
        boolean z11;
        int i3;
        if (codecCapabilities == null || (i3 = G.f575a) < 19 || !codecCapabilities.isFeatureSupported("adaptive-playback")) {
            z11 = false;
        } else {
            if (i3 <= 22) {
                String str4 = G.f577d;
                if (("ODROID-XU3".equals(str4) || "Nexus 10".equals(str4)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                    z11 = false;
                }
            }
            z11 = true;
        }
        if (codecCapabilities != null && G.f575a >= 21) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        return new c(str, str2, str3, codecCapabilities, z11, z10 || (codecCapabilities != null && G.f575a >= 21 && codecCapabilities.isFeatureSupported("secure-playback")));
    }

    public final d b(C1155y c1155y, C1155y c1155y2) {
        C1155y c1155y3;
        C1155y c1155y4;
        int i3 = !G.a(c1155y.f20969l, c1155y2.f20969l) ? 8 : 0;
        if (this.f13990g) {
            if (c1155y.f20977t != c1155y2.f20977t) {
                i3 |= 1024;
            }
            if (!this.f13988e && (c1155y.f20974q != c1155y2.f20974q || c1155y.f20975r != c1155y2.f20975r)) {
                i3 |= 512;
            }
            if (!G.a(c1155y.x, c1155y2.x)) {
                i3 |= 2048;
            }
            if (G.f577d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f13985a) && !c1155y.b(c1155y2)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new d(this.f13985a, c1155y, c1155y2, c1155y.b(c1155y2) ? 3 : 2, 0);
            }
            c1155y3 = c1155y;
            c1155y4 = c1155y2;
        } else {
            c1155y3 = c1155y;
            c1155y4 = c1155y2;
            if (c1155y3.f20980y != c1155y4.f20980y) {
                i3 |= 4096;
            }
            if (c1155y3.f20981z != c1155y4.f20981z) {
                i3 |= 8192;
            }
            if (c1155y3.f20955A != c1155y4.f20955A) {
                i3 |= 16384;
            }
            String str = this.f13986b;
            if (i3 == 0 && "audio/mp4a-latm".equals(str)) {
                Pair pairC = j.c(c1155y3);
                Pair pairC2 = j.c(c1155y4);
                if (pairC != null && pairC2 != null) {
                    int iIntValue = ((Integer) pairC.first).intValue();
                    int iIntValue2 = ((Integer) pairC2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new d(this.f13985a, c1155y3, c1155y4, 3, 0);
                    }
                }
            }
            if (!c1155y3.b(c1155y4)) {
                i3 |= 32;
            }
            if ("audio/opus".equals(str)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new d(this.f13985a, c1155y3, c1155y4, 1, 0);
            }
        }
        return new d(this.f13985a, c1155y3, c1155y4, 0, i3);
    }

    /* JADX WARN: Code duplicated, block: B:202:0x032b  */
    /* JADX WARN: Code duplicated, block: B:216:0x036b  */
    /* JADX WARN: Code duplicated, block: B:218:0x036f  */
    /* JADX WARN: Code duplicated, block: B:220:0x0374 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x0376  */
    /* JADX WARN: Code duplicated, block: B:223:0x037e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0386  */
    /* JADX WARN: Code duplicated, block: B:227:0x038c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0392  */
    /* JADX WARN: Code duplicated, block: B:231:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:234:0x03af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:237:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:239:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:241:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:272:0x042f  */
    /* JADX WARN: Code duplicated, block: B:273:0x0431  */
    /* JADX WARN: Code duplicated, block: B:275:0x0439  */
    /* JADX WARN: Code duplicated, block: B:276:0x043c  */
    /* JADX WARN: Code duplicated, block: B:279:0x0474  */
    /* JADX WARN: Code duplicated, block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:? A[RETURN, SYNTHETIC] */
    public final boolean c(C1155y c1155y) {
        String str;
        String str2;
        boolean z10;
        int i3;
        int i10;
        boolean z11;
        int i11;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        int maxInputChannelCount;
        int i12;
        MediaCodecInfo.AudioCapabilities audioCapabilities2;
        String strB;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i13;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        p pVarC;
        String str3 = c1155y.f20968i;
        int i14 = c1155y.f20975r;
        int i15 = c1155y.f20974q;
        String str4 = "audio/ac3";
        String str5 = "audio/opus";
        boolean z12 = this.f13990g;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f13987d;
        String str6 = this.f13986b;
        if (str3 == null || str6 == null) {
            str4 = "audio/ac3";
            str = "audio/eac3";
            str2 = "audio/flac";
            z10 = z12;
        } else {
            ArrayList arrayList = q.f620a;
            String strB2 = y.B(str3.trim());
            z10 = z12;
            if (strB2.startsWith("avc1") || strB2.startsWith("avc3")) {
                strB = "video/avc";
            } else if (strB2.startsWith("hev1") || strB2.startsWith("hvc1")) {
                strB = "video/hevc";
            } else if (strB2.startsWith("dvav") || strB2.startsWith("dva1") || strB2.startsWith("dvhe") || strB2.startsWith("dvh1")) {
                strB = "video/dolby-vision";
            } else if (strB2.startsWith("av01")) {
                strB = "video/av01";
            } else if (strB2.startsWith("vp9") || strB2.startsWith("vp09")) {
                strB = "video/x-vnd.on2.vp9";
            } else if (strB2.startsWith("vp8") || strB2.startsWith("vp08")) {
                strB = "video/x-vnd.on2.vp8";
            } else if (strB2.startsWith("mp4a")) {
                strB = (!strB2.startsWith("mp4a.") || (pVarC = q.c(strB2)) == null) ? null : q.b(pVarC.f619b);
                if (strB == null) {
                    strB = "audio/mp4a-latm";
                }
            } else if (strB2.startsWith("mha1")) {
                strB = "audio/mha1";
            } else if (strB2.startsWith("mhm1")) {
                strB = "audio/mhm1";
            } else if (strB2.startsWith("ac-3") || strB2.startsWith("dac3")) {
                strB = "audio/ac3";
            } else if (strB2.startsWith("ec-3") || strB2.startsWith("dec3")) {
                strB = "audio/eac3";
            } else if (strB2.startsWith("ec+3")) {
                strB = "audio/eac3-joc";
            } else if (strB2.startsWith("ac-4") || strB2.startsWith("dac4")) {
                strB = "audio/ac4";
            } else if (strB2.startsWith("dtsc")) {
                strB = "audio/vnd.dts";
            } else if (strB2.startsWith("dtse")) {
                strB = "audio/vnd.dts.hd;profile=lbr";
            } else if (strB2.startsWith("dtsh") || strB2.startsWith("dtsl")) {
                strB = "audio/vnd.dts.hd";
            } else if (strB2.startsWith("dtsx")) {
                strB = "audio/vnd.dts.uhd";
            } else if (strB2.startsWith("opus")) {
                strB = "audio/opus";
            } else if (strB2.startsWith("vorbis")) {
                strB = "audio/vorbis";
            } else if (strB2.startsWith("flac")) {
                strB = "audio/flac";
            } else if (strB2.startsWith("stpp")) {
                strB = "application/ttml+xml";
            } else if (strB2.startsWith("wvtt")) {
                strB = "text/vtt";
            } else if (strB2.contains("cea708")) {
                strB = "application/cea-708";
            } else if (strB2.contains("eia608") || strB2.contains("cea608")) {
                strB = "application/cea-608";
            } else {
                ArrayList arrayList2 = q.f620a;
                if (arrayList2.size() > 0) {
                    arrayList2.get(0).getClass();
                    throw new ClassCastException();
                }
                strB = null;
            }
            if (strB != null) {
                if (!str6.equals(strB)) {
                    StringBuilder sb2 = new StringBuilder(strB.length() + str3.length() + 13);
                    sb2.append("codec.mime ");
                    sb2.append(str3);
                    sb2.append(", ");
                    sb2.append(strB);
                    f(sb2.toString());
                    return false;
                }
                str = "audio/eac3";
                Pair pairC = j.c(c1155y);
                if (pairC != null) {
                    str4 = "audio/ac3";
                    int iIntValue = ((Integer) pairC.first).intValue();
                    int iIntValue2 = ((Integer) pairC.second).intValue();
                    str2 = "audio/flac";
                    if (z10 || iIntValue == 42) {
                        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        }
                        str5 = "audio/opus";
                        if (G.f575a <= 23 && "video/x-vnd.on2.vp9".equals(str6) && codecProfileLevelArr.length == 0) {
                            int iIntValue3 = (codecCapabilities == 0 || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
                            if (iIntValue3 >= 180000000) {
                                i13 = 1024;
                            } else if (iIntValue3 >= 120000000) {
                                i13 = 512;
                            } else if (iIntValue3 >= 60000000) {
                                i13 = 256;
                            } else if (iIntValue3 >= 30000000) {
                                i13 = 128;
                            } else if (iIntValue3 >= 18000000) {
                                i13 = 64;
                            } else if (iIntValue3 >= 12000000) {
                                i13 = 32;
                            } else if (iIntValue3 >= 7200000) {
                                i13 = 16;
                            } else if (iIntValue3 >= 3600000) {
                                i13 = 8;
                            } else if (iIntValue3 >= 1800000) {
                                i13 = 4;
                            } else {
                                i13 = iIntValue3 >= 800000 ? 2 : 1;
                            }
                            MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                            codecProfileLevel.profile = 1;
                            codecProfileLevel.level = i13;
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
                        }
                        int length = codecProfileLevelArr.length;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= length) {
                                StringBuilder sb3 = new StringBuilder(strB.length() + str3.length() + 22);
                                sb3.append("codec.profileLevel, ");
                                sb3.append(str3);
                                sb3.append(", ");
                                sb3.append(strB);
                                f(sb3.toString());
                                return false;
                            }
                            MediaCodecInfo.CodecProfileLevel codecProfileLevel2 = codecProfileLevelArr[i16];
                            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr2 = codecProfileLevelArr;
                            if (codecProfileLevel2.profile == iIntValue && codecProfileLevel2.level >= iIntValue2) {
                                break;
                            }
                            i16++;
                            codecProfileLevelArr = codecProfileLevelArr2;
                        }
                    }
                }
                if (z10) {
                    if (i15 <= 0 && i14 > 0) {
                        if (G.f575a >= 21) {
                            return e(i15, i14, c1155y.f20976s);
                        }
                        boolean z13 = i15 * i14 <= j.h();
                        if (!z13) {
                            StringBuilder sb4 = new StringBuilder(40);
                            sb4.append("legacyFrameSize, ");
                            sb4.append(i15);
                            sb4.append("x");
                            sb4.append(i14);
                            f(sb4.toString());
                        }
                        return z13;
                    }
                }
                i3 = G.f575a;
                if (i3 >= 21) {
                    return true;
                }
                i10 = c1155y.f20981z;
                if (i10 != -1) {
                    z11 = false;
                } else {
                    if (codecCapabilities == null) {
                        f("sampleRate.caps");
                        return false;
                    }
                    z11 = false;
                    audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities2 == null) {
                        f("sampleRate.aCaps");
                        return false;
                    }
                    if (!audioCapabilities2.isSampleRateSupported(i10)) {
                        StringBuilder sb5 = new StringBuilder(31);
                        sb5.append("sampleRate.support, ");
                        sb5.append(i10);
                        f(sb5.toString());
                        return false;
                    }
                }
                i11 = c1155y.f20980y;
                if (i11 != -1) {
                    return true;
                }
                if (codecCapabilities == null) {
                    f("channelCount.caps");
                    return z11;
                }
                audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    f("channelCount.aCaps");
                    return z11;
                }
                maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((i3 < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str6) && !"audio/3gpp".equals(str6) && !"audio/amr-wb".equals(str6) && !"audio/mp4a-latm".equals(str6) && !"audio/vorbis".equals(str6) && !str5.equals(str6) && !"audio/raw".equals(str6) && !str2.equals(str6) && !"audio/g711-alaw".equals(str6) && !"audio/g711-mlaw".equals(str6) && !"audio/gsm".equals(str6))) {
                    if (str4.equals(str6)) {
                        i12 = 6;
                    } else if (str.equals(str6)) {
                        i12 = 16;
                    } else {
                        i12 = 30;
                    }
                    String str7 = this.f13985a;
                    StringBuilder sb6 = new StringBuilder(AbstractC1141j.b(59, str7));
                    sb6.append("AssumedMaxChannelAdjustment: ");
                    sb6.append(str7);
                    sb6.append(", [");
                    sb6.append(maxInputChannelCount);
                    sb6.append(" to ");
                    sb6.append(i12);
                    sb6.append("]");
                    Log.w("MediaCodecInfo", sb6.toString());
                    maxInputChannelCount = i12;
                }
                if (maxInputChannelCount < i11) {
                    return true;
                }
                StringBuilder sb7 = new StringBuilder(33);
                sb7.append("channelCount.support, ");
                sb7.append(i11);
                f(sb7.toString());
                return false;
            }
            str = "audio/eac3";
            str2 = "audio/flac";
        }
        codecCapabilities = codecCapabilities;
        if (z10) {
            return i15 <= 0 ? true : true;
        }
        i3 = G.f575a;
        if (i3 >= 21) {
            return true;
        }
        i10 = c1155y.f20981z;
        if (i10 != -1) {
            z11 = false;
        } else {
            if (codecCapabilities == null) {
                f("sampleRate.caps");
                return false;
            }
            z11 = false;
            audioCapabilities2 = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities2 == null) {
                f("sampleRate.aCaps");
                return false;
            }
            if (!audioCapabilities2.isSampleRateSupported(i10)) {
                StringBuilder sb8 = new StringBuilder(31);
                sb8.append("sampleRate.support, ");
                sb8.append(i10);
                f(sb8.toString());
                return false;
            }
        }
        i11 = c1155y.f20980y;
        if (i11 != -1) {
            return true;
        }
        if (codecCapabilities == null) {
            f("channelCount.caps");
            return z11;
        }
        audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            f("channelCount.aCaps");
            return z11;
        }
        maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
        if (maxInputChannelCount <= 1) {
            if (str4.equals(str6)) {
                i12 = 6;
            } else if (str.equals(str6)) {
                i12 = 16;
            } else {
                i12 = 30;
            }
            String str8 = this.f13985a;
            StringBuilder sb9 = new StringBuilder(AbstractC1141j.b(59, str8));
            sb9.append("AssumedMaxChannelAdjustment: ");
            sb9.append(str8);
            sb9.append(", [");
            sb9.append(maxInputChannelCount);
            sb9.append(" to ");
            sb9.append(i12);
            sb9.append("]");
            Log.w("MediaCodecInfo", sb9.toString());
            maxInputChannelCount = i12;
        }
        if (maxInputChannelCount < i11) {
            return true;
        }
        StringBuilder sb10 = new StringBuilder(33);
        sb10.append("channelCount.support, ");
        sb10.append(i11);
        f(sb10.toString());
        return false;
    }

    public final boolean d(C1155y c1155y) {
        if (this.f13990g) {
            return this.f13988e;
        }
        Pair pairC = j.c(c1155y);
        return pairC != null && ((Integer) pairC.first).intValue() == 42;
    }

    public final boolean e(int i3, int i10, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f13987d;
        if (codecCapabilities == null) {
            f("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            f("sizeAndRate.vCaps");
            return false;
        }
        if (a(videoCapabilities, i3, i10, d10)) {
            return true;
        }
        if (i3 < i10) {
            String str = this.f13985a;
            if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(G.f576b)) && a(videoCapabilities, i10, i3, d10)) {
                StringBuilder sb2 = new StringBuilder(69);
                sb2.append("sizeAndRate.rotated, ");
                sb2.append(i3);
                sb2.append("x");
                sb2.append(i10);
                sb2.append("x");
                sb2.append(d10);
                String string = sb2.toString();
                String str2 = G.f578e;
                int iB = AbstractC1141j.b(AbstractC1141j.b(25, string), str);
                String str3 = this.f13986b;
                StringBuilder sb3 = new StringBuilder(AbstractC1141j.b(AbstractC1141j.b(iB, str3), str2));
                sb3.append("AssumedSupport [");
                sb3.append(string);
                sb3.append("] [");
                sb3.append(str);
                D0.c.C(sb3, ", ", str3, "] [", str2);
                sb3.append("]");
                Log.d("MediaCodecInfo", sb3.toString());
                return true;
            }
        }
        StringBuilder sb4 = new StringBuilder(69);
        sb4.append("sizeAndRate.support, ");
        sb4.append(i3);
        sb4.append("x");
        sb4.append(i10);
        sb4.append("x");
        sb4.append(d10);
        f(sb4.toString());
        return false;
    }

    public final void f(String str) {
        String str2 = G.f578e;
        int iB = AbstractC1141j.b(20, str);
        String str3 = this.f13985a;
        int iB2 = AbstractC1141j.b(iB, str3);
        String str4 = this.f13986b;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(AbstractC1141j.b(iB2, str4), str2));
        sb2.append("NoSupport [");
        sb2.append(str);
        sb2.append("] [");
        sb2.append(str3);
        D0.c.C(sb2, ", ", str4, "] [", str2);
        sb2.append("]");
        Log.d("MediaCodecInfo", sb2.toString());
    }

    public final String toString() {
        return this.f13985a;
    }
}
