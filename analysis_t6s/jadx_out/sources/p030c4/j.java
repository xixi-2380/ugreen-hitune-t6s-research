package p030c4;

import A.n;
import C4.G;
import C4.q;
import D4.b;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import androidx.compose.foundation.text.selection.F;
import androidx.media3.common.d;
import com.google.android.exoplayer2.C1155y;
import com.google.common.base.y;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f14059a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f14060b = new HashMap();
    public static int c = -1;

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (G.f575a < 26 && G.f576b.equals("R9") && arrayList.size() == 1 && ((c) arrayList.get(0)).f13985a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(c.g("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false));
            }
            Collections.sort(arrayList, new F(new e(1), 1));
        }
        int i3 = G.f575a;
        if (i3 < 21 && arrayList.size() > 1) {
            String str2 = ((c) arrayList.get(0)).f13985a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                Collections.sort(arrayList, new F(new e(2), 1));
            }
        }
        if (i3 >= 30 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((c) arrayList.get(0)).f13985a)) {
            return;
        }
        arrayList.add((c) arrayList.remove(0));
    }

    public static String b(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:103:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:106:0x01af  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:111:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:134:0x0203  */
    /* JADX WARN: Code duplicated, block: B:135:0x0205  */
    /* JADX WARN: Code duplicated, block: B:138:0x020d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0210  */
    /* JADX WARN: Code duplicated, block: B:142:0x0218  */
    /* JADX WARN: Code duplicated, block: B:143:0x021a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0222  */
    /* JADX WARN: Code duplicated, block: B:149:0x0229  */
    /* JADX WARN: Code duplicated, block: B:150:0x022b  */
    /* JADX WARN: Code duplicated, block: B:151:0x022d  */
    /* JADX WARN: Code duplicated, block: B:152:0x022f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0231  */
    /* JADX WARN: Code duplicated, block: B:154:0x0233  */
    /* JADX WARN: Code duplicated, block: B:155:0x0235  */
    /* JADX WARN: Code duplicated, block: B:156:0x0238  */
    /* JADX WARN: Code duplicated, block: B:157:0x023b  */
    /* JADX WARN: Code duplicated, block: B:158:0x023e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0241  */
    /* JADX WARN: Code duplicated, block: B:160:0x0244  */
    /* JADX WARN: Code duplicated, block: B:162:0x0248  */
    /* JADX WARN: Code duplicated, block: B:164:0x0254  */
    /* JADX WARN: Code duplicated, block: B:165:0x0259  */
    /* JADX WARN: Code duplicated, block: B:168:0x0262  */
    /* JADX WARN: Code duplicated, block: B:172:0x0276  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:302:0x03fd A[PHI: r1
  0x03fd: PHI (r1v59 int) = (r1v58 int), (r1v61 int), (r1v62 int), (r1v63 int), (r1v64 int) binds: [B:283:0x03d6, B:287:0x03de, B:289:0x03e2, B:291:0x03e6, B:293:0x03ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:337:0x048c  */
    /* JADX WARN: Code duplicated, block: B:340:0x0497  */
    /* JADX WARN: Code duplicated, block: B:525:0x073d  */
    /* JADX WARN: Code duplicated, block: B:527:0x0745  */
    /* JADX WARN: Code duplicated, block: B:528:0x0748  */
    /* JADX WARN: Code duplicated, block: B:529:0x074b  */
    /* JADX WARN: Code duplicated, block: B:530:0x074e  */
    /* JADX WARN: Code duplicated, block: B:531:0x0751  */
    /* JADX WARN: Code duplicated, block: B:532:0x0754  */
    /* JADX WARN: Code duplicated, block: B:534:0x0757  */
    /* JADX WARN: Code duplicated, block: B:535:0x075a  */
    /* JADX WARN: Code duplicated, block: B:536:0x075d  */
    /* JADX WARN: Code duplicated, block: B:537:0x0760  */
    /* JADX WARN: Code duplicated, block: B:538:0x0763  */
    /* JADX WARN: Code duplicated, block: B:539:0x0766  */
    /* JADX WARN: Code duplicated, block: B:540:0x0769  */
    /* JADX WARN: Code duplicated, block: B:541:0x076c  */
    /* JADX WARN: Code duplicated, block: B:542:0x076f  */
    /* JADX WARN: Code duplicated, block: B:543:0x0772  */
    /* JADX WARN: Code duplicated, block: B:544:0x0775  */
    /* JADX WARN: Code duplicated, block: B:545:0x0778  */
    /* JADX WARN: Code duplicated, block: B:546:0x077b  */
    /* JADX WARN: Code duplicated, block: B:547:0x077d  */
    /* JADX WARN: Code duplicated, block: B:548:0x0780  */
    /* JADX WARN: Code duplicated, block: B:550:0x0784  */
    /* JADX WARN: Code duplicated, block: B:552:0x078a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0160  */
    /* JADX WARN: Code duplicated, block: B:85:0x016c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0171  */
    /* JADX WARN: Code duplicated, block: B:89:0x017a  */
    /* JADX WARN: Code duplicated, block: B:91:0x017e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0182  */
    /* JADX WARN: Code duplicated, block: B:94:0x0189  */
    /* JADX WARN: Code duplicated, block: B:95:0x018c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0195  */
    /* JADX WARN: Code duplicated, block: B:99:0x0199  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Pair c(C1155y c1155y) {
        int i3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        char c10;
        Integer num;
        String str;
        byte b10;
        String strValueOf;
        String str2;
        String strValueOf2;
        String str3;
        Integer numValueOf = 1024;
        int i19 = 1;
        String str4 = c1155y.f20968i;
        String str5 = c1155y.f20968i;
        if (str4 == null) {
            return null;
        }
        String[] strArrSplit = str4.split("\\.");
        boolean zEquals = "video/dolby-vision".equals(c1155y.f20969l);
        Pattern pattern = f14059a;
        if (zEquals) {
            if (strArrSplit.length < 3) {
                String strValueOf3 = String.valueOf(str5);
                Log.w("MediaCodecUtil", strValueOf3.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf3) : new String("Ignoring malformed Dolby Vision codec string: "));
                return null;
            }
            Matcher matcher = pattern.matcher(strArrSplit[1]);
            if (!matcher.matches()) {
                String strValueOf4 = String.valueOf(str5);
                Log.w("MediaCodecUtil", strValueOf4.length() != 0 ? "Ignoring malformed Dolby Vision codec string: ".concat(strValueOf4) : new String("Ignoring malformed Dolby Vision codec string: "));
                return null;
            }
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                c10 = 2;
                switch (strGroup) {
                    case "00":
                        num = 1;
                        break;
                    case "01":
                        num = 2;
                        break;
                    case "02":
                        num = 4;
                        break;
                    case "03":
                        num = 8;
                        break;
                    case "04":
                        num = 16;
                        break;
                    case "05":
                        num = 32;
                        break;
                    case "06":
                        num = 64;
                        break;
                    case "07":
                        num = 128;
                        break;
                    case "08":
                        num = 256;
                        break;
                    case "09":
                        num = 512;
                        break;
                }
                if (num == null) {
                    strValueOf2 = String.valueOf(strGroup);
                    if (strValueOf2.length() != 0) {
                        str3 = "Unknown Dolby Vision profile string: ".concat(strValueOf2);
                    } else {
                        str3 = new String("Unknown Dolby Vision profile string: ");
                    }
                    Log.w("MediaCodecUtil", str3);
                    return null;
                }
                str = strArrSplit[c10];
                if (str == null) {
                    switch (str.hashCode()) {
                        case 1537:
                            if (str.equals("01")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 1538:
                            if (str.equals("02")) {
                                b10 = -1;
                            } else {
                                b10 = 1;
                            }
                            break;
                        case 1539:
                            if (str.equals("03")) {
                                b10 = -1;
                            } else {
                                b10 = c10;
                            }
                            break;
                        case 1540:
                            if (str.equals("04")) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        case 1541:
                            if (str.equals("05")) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case 1542:
                            if (str.equals("06")) {
                                b10 = -1;
                            } else {
                                b10 = 5;
                            }
                            break;
                        case 1543:
                            if (str.equals("07")) {
                                b10 = -1;
                            } else {
                                b10 = 6;
                            }
                            break;
                        case 1544:
                            if (str.equals("08")) {
                                b10 = -1;
                            } else {
                                b10 = 7;
                            }
                            break;
                        case 1545:
                            if (str.equals("09")) {
                                b10 = -1;
                            } else {
                                b10 = 8;
                            }
                            break;
                        case 1567:
                            if (str.equals("10")) {
                                b10 = -1;
                            } else {
                                b10 = 9;
                            }
                            break;
                        case 1568:
                            if (str.equals("11")) {
                                b10 = -1;
                            } else {
                                b10 = 10;
                            }
                            break;
                        case 1569:
                            if (str.equals("12")) {
                                b10 = -1;
                            } else {
                                b10 = 11;
                            }
                            break;
                        case 1570:
                            if (str.equals("13")) {
                                b10 = -1;
                            } else {
                                b10 = 12;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        case 0:
                            numValueOf = 1;
                            break;
                        case 1:
                            numValueOf = 2;
                            break;
                        case 2:
                            numValueOf = 4;
                            break;
                        case 3:
                            numValueOf = 8;
                            break;
                        case 4:
                            numValueOf = 16;
                            break;
                        case 5:
                            numValueOf = 32;
                            break;
                        case 6:
                            numValueOf = 64;
                            break;
                        case 7:
                            numValueOf = 128;
                            break;
                        case 8:
                            numValueOf = 256;
                            break;
                        case 9:
                            numValueOf = 512;
                            break;
                        case 10:
                            break;
                        case 11:
                            numValueOf = 2048;
                            break;
                        case 12:
                            numValueOf = 4096;
                            break;
                        default:
                            numValueOf = null;
                            break;
                    }
                } else {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    return new Pair(num, numValueOf);
                }
                strValueOf = String.valueOf(str);
                if (strValueOf.length() != 0) {
                    str2 = "Unknown Dolby Vision level string: ".concat(strValueOf);
                } else {
                    str2 = new String("Unknown Dolby Vision level string: ");
                }
                Log.w("MediaCodecUtil", str2);
                return null;
            }
            c10 = 2;
            num = null;
            if (num == null) {
                strValueOf2 = String.valueOf(strGroup);
                if (strValueOf2.length() != 0) {
                    str3 = "Unknown Dolby Vision profile string: ".concat(strValueOf2);
                } else {
                    str3 = new String("Unknown Dolby Vision profile string: ");
                }
                Log.w("MediaCodecUtil", str3);
                return null;
            }
            str = strArrSplit[c10];
            if (str == null) {
                switch (str.hashCode()) {
                    case 1537:
                        if (str.equals("01")) {
                            b10 = 0;
                        } else {
                            b10 = -1;
                        }
                        break;
                    case 1538:
                        if (str.equals("02")) {
                            b10 = 1;
                        } else {
                            b10 = -1;
                        }
                        break;
                    case 1539:
                        if (str.equals("03")) {
                            b10 = c10;
                        } else {
                            b10 = -1;
                        }
                        break;
                    case 1540:
                        if (str.equals("04")) {
                            b10 = 3;
                        } else {
                            b10 = -1;
                        }
                        break;
                    case 1541:
                        if (str.equals("05")) {
                            b10 = 4;
                        } else {
                            b10 = -1;
                        }
                        break;
                    case 1542:
                        if (str.equals("06")) {
                            b10 = 5;
                        } else {
                            b10 = -1;
                        }
                        break;
                    case 1543:
                        if (str.equals("07")) {
                            b10 = 6;
                        } else {
                            b10 = -1;
                        }
                        break;
                    case 1544:
                        if (str.equals("08")) {
                            b10 = 7;
                        } else {
                            b10 = -1;
                        }
                        break;
                    case 1545:
                        if (str.equals("09")) {
                            b10 = 8;
                        } else {
                            b10 = -1;
                        }
                        break;
                    case 1567:
                        if (str.equals("10")) {
                            b10 = 9;
                        } else {
                            b10 = -1;
                        }
                        break;
                    case 1568:
                        if (str.equals("11")) {
                            b10 = 10;
                        } else {
                            b10 = -1;
                        }
                        break;
                    case 1569:
                        if (str.equals("12")) {
                            b10 = 11;
                        } else {
                            b10 = -1;
                        }
                        break;
                    case 1570:
                        if (str.equals("13")) {
                            b10 = 12;
                        } else {
                            b10 = -1;
                        }
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                switch (b10) {
                    case 0:
                        numValueOf = 1;
                        break;
                    case 1:
                        numValueOf = 2;
                        break;
                    case 2:
                        numValueOf = 4;
                        break;
                    case 3:
                        numValueOf = 8;
                        break;
                    case 4:
                        numValueOf = 16;
                        break;
                    case 5:
                        numValueOf = 32;
                        break;
                    case 6:
                        numValueOf = 64;
                        break;
                    case 7:
                        numValueOf = 128;
                        break;
                    case 8:
                        numValueOf = 256;
                        break;
                    case 9:
                        numValueOf = 512;
                        break;
                    case 10:
                        break;
                    case 11:
                        numValueOf = 2048;
                        break;
                    case 12:
                        numValueOf = 4096;
                        break;
                    default:
                        numValueOf = null;
                        break;
                }
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                return new Pair(num, numValueOf);
            }
            strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                str2 = "Unknown Dolby Vision level string: ".concat(strValueOf);
            } else {
                str2 = new String("Unknown Dolby Vision level string: ");
            }
            Log.w("MediaCodecUtil", str2);
            return null;
        }
        String str6 = strArrSplit[0];
        str6.getClass();
        switch (str6) {
            case "av01":
                b bVar = c1155y.x;
                if (strArrSplit.length < 4) {
                    String strValueOf5 = String.valueOf(str5);
                    Log.w("MediaCodecUtil", strValueOf5.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf5) : new String("Ignoring malformed AV1 codec string: "));
                    return null;
                }
                try {
                    int i20 = Integer.parseInt(strArrSplit[1]);
                    int i21 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                    int i22 = Integer.parseInt(strArrSplit[3]);
                    if (i20 != 0) {
                        d.t(32, i20, "Unknown AV1 profile: ", "MediaCodecUtil");
                        return null;
                    }
                    if (i22 != 8 && i22 != 10) {
                        d.t(34, i22, "Unknown AV1 bit depth: ", "MediaCodecUtil");
                        return null;
                    }
                    int i23 = i22 == 8 ? 1 : (bVar == null || !(bVar.f821d != null || (i3 = bVar.c) == 7 || i3 == 6)) ? 2 : 4096;
                    switch (i21) {
                        case 0:
                            i10 = 1;
                            break;
                        case 1:
                            i10 = 2;
                            break;
                        case 2:
                            i10 = 4;
                            break;
                        case 3:
                            i10 = 8;
                            break;
                        case 4:
                            i10 = 16;
                            break;
                        case 5:
                            i10 = 32;
                            break;
                        case 6:
                            i10 = 64;
                            break;
                        case 7:
                            i10 = 128;
                            break;
                        case 8:
                            i10 = 256;
                            break;
                        case 9:
                            i10 = 512;
                            break;
                        case 10:
                            i10 = 1024;
                            break;
                        case 11:
                            i10 = 2048;
                            break;
                        case 12:
                            i10 = 4096;
                            break;
                        case 13:
                            i10 = 8192;
                            break;
                        case 14:
                            i10 = 16384;
                            break;
                        case 15:
                            i10 = 32768;
                            break;
                        case 16:
                            i10 = 65536;
                            break;
                        case 17:
                            i10 = 131072;
                            break;
                        case 18:
                            i10 = 262144;
                            break;
                        case 19:
                            i10 = 524288;
                            break;
                        case 20:
                            i10 = 1048576;
                            break;
                        case 21:
                            i10 = 2097152;
                            break;
                        case 22:
                            i10 = 4194304;
                            break;
                        case 23:
                            i10 = 8388608;
                            break;
                        default:
                            i10 = -1;
                            break;
                    }
                    if (i10 != -1) {
                        return new Pair(Integer.valueOf(i23), Integer.valueOf(i10));
                    }
                    d.t(30, i21, "Unknown AV1 level: ", "MediaCodecUtil");
                    return null;
                } catch (NumberFormatException unused) {
                    String strValueOf6 = String.valueOf(str5);
                    Log.w("MediaCodecUtil", strValueOf6.length() != 0 ? "Ignoring malformed AV1 codec string: ".concat(strValueOf6) : new String("Ignoring malformed AV1 codec string: "));
                    return null;
                }
            case "avc1":
            case "avc2":
                if (strArrSplit.length < 2) {
                    String strValueOf7 = String.valueOf(str5);
                    Log.w("MediaCodecUtil", strValueOf7.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf7) : new String("Ignoring malformed AVC codec string: "));
                    return null;
                }
                try {
                    if (strArrSplit[1].length() == 6) {
                        i11 = 16;
                        i12 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                        i13 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                    } else {
                        i11 = 16;
                        if (strArrSplit.length < 3) {
                            String strValueOf8 = String.valueOf(str5);
                            Log.w("MediaCodecUtil", strValueOf8.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf8) : new String("Ignoring malformed AVC codec string: "));
                            return null;
                        }
                        i12 = Integer.parseInt(strArrSplit[1]);
                        i13 = Integer.parseInt(strArrSplit[2]);
                    }
                    if (i12 != 66) {
                        if (i12 == 77) {
                            i15 = -1;
                            i14 = 2;
                        } else if (i12 == 88) {
                            i15 = -1;
                            i14 = 4;
                        } else if (i12 == 100) {
                            i15 = -1;
                            i14 = 8;
                        } else if (i12 == 110) {
                            i14 = i11;
                        } else if (i12 == 122) {
                            i15 = -1;
                            i14 = 32;
                        } else if (i12 != 244) {
                            i15 = -1;
                            i14 = -1;
                        } else {
                            i15 = -1;
                            i14 = 64;
                        }
                        if (i14 == i15) {
                            d.t(32, i12, "Unknown AVC profile: ", "MediaCodecUtil");
                            return null;
                        }
                        switch (i13) {
                            case 10:
                                break;
                            case 11:
                                i19 = 4;
                                break;
                            case 12:
                                i19 = 8;
                                break;
                            case 13:
                                i19 = i11;
                                break;
                            default:
                                switch (i13) {
                                    case 20:
                                        i19 = 32;
                                        break;
                                    case 21:
                                        i19 = 64;
                                        break;
                                    case 22:
                                        i19 = 128;
                                        break;
                                    default:
                                        switch (i13) {
                                            case 30:
                                                i19 = 256;
                                                break;
                                            case 31:
                                                i19 = 512;
                                                break;
                                            case 32:
                                                i19 = 1024;
                                                break;
                                            default:
                                                switch (i13) {
                                                    case 40:
                                                        i19 = 2048;
                                                        break;
                                                    case 41:
                                                        i19 = 4096;
                                                        break;
                                                    case 42:
                                                        i19 = 8192;
                                                        break;
                                                    default:
                                                        switch (i13) {
                                                            case 50:
                                                                i19 = 16384;
                                                                break;
                                                            case 51:
                                                                i19 = 32768;
                                                                break;
                                                            case 52:
                                                                i19 = 65536;
                                                                break;
                                                            default:
                                                                i19 = -1;
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        if (i19 == -1) {
                            return new Pair(Integer.valueOf(i14), Integer.valueOf(i19));
                        }
                        d.t(30, i13, "Unknown AVC level: ", "MediaCodecUtil");
                        return null;
                    }
                    i14 = 1;
                    i15 = -1;
                    if (i14 == i15) {
                        d.t(32, i12, "Unknown AVC profile: ", "MediaCodecUtil");
                        return null;
                    }
                    switch (i13) {
                        case 10:
                            break;
                        case 11:
                            i19 = 4;
                            break;
                        case 12:
                            i19 = 8;
                            break;
                        case 13:
                            i19 = i11;
                            break;
                        default:
                            switch (i13) {
                                case 20:
                                    i19 = 32;
                                    break;
                                case 21:
                                    i19 = 64;
                                    break;
                                case 22:
                                    i19 = 128;
                                    break;
                                default:
                                    switch (i13) {
                                        case 30:
                                            i19 = 256;
                                            break;
                                        case 31:
                                            i19 = 512;
                                            break;
                                        case 32:
                                            i19 = 1024;
                                            break;
                                        default:
                                            switch (i13) {
                                                case 40:
                                                    i19 = 2048;
                                                    break;
                                                case 41:
                                                    i19 = 4096;
                                                    break;
                                                case 42:
                                                    i19 = 8192;
                                                    break;
                                                default:
                                                    switch (i13) {
                                                        case 50:
                                                            i19 = 16384;
                                                            break;
                                                        case 51:
                                                            i19 = 32768;
                                                            break;
                                                        case 52:
                                                            i19 = 65536;
                                                            break;
                                                        default:
                                                            i19 = -1;
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    if (i19 == -1) {
                        return new Pair(Integer.valueOf(i14), Integer.valueOf(i19));
                    }
                    d.t(30, i13, "Unknown AVC level: ", "MediaCodecUtil");
                    return null;
                } catch (NumberFormatException unused2) {
                    String strValueOf9 = String.valueOf(str5);
                    Log.w("MediaCodecUtil", strValueOf9.length() != 0 ? "Ignoring malformed AVC codec string: ".concat(strValueOf9) : new String("Ignoring malformed AVC codec string: "));
                    return null;
                }
            case "hev1":
            case "hvc1":
                if (strArrSplit.length < 4) {
                    String strValueOf10 = String.valueOf(str5);
                    Log.w("MediaCodecUtil", strValueOf10.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf10) : new String("Ignoring malformed HEVC codec string: "));
                    return null;
                }
                Matcher matcher2 = pattern.matcher(strArrSplit[1]);
                if (!matcher2.matches()) {
                    String strValueOf11 = String.valueOf(str5);
                    Log.w("MediaCodecUtil", strValueOf11.length() != 0 ? "Ignoring malformed HEVC codec string: ".concat(strValueOf11) : new String("Ignoring malformed HEVC codec string: "));
                    return null;
                }
                String strGroup2 = matcher2.group(1);
                if ("1".equals(strGroup2)) {
                    i16 = 1;
                } else {
                    if (!"2".equals(strGroup2)) {
                        String strValueOf12 = String.valueOf(strGroup2);
                        Log.w("MediaCodecUtil", strValueOf12.length() != 0 ? "Unknown HEVC profile string: ".concat(strValueOf12) : new String("Unknown HEVC profile string: "));
                        return null;
                    }
                    i16 = 2;
                }
                String str7 = strArrSplit[3];
                if (str7 != null) {
                    switch (str7.hashCode()) {
                        case 70821:
                            if (!str7.equals("H30")) {
                                i17 = -1;
                            } else {
                                i17 = 0;
                            }
                            break;
                        case 70914:
                            if (!str7.equals("H60")) {
                                i17 = -1;
                            } else {
                                i17 = i19;
                            }
                            break;
                        case 70917:
                            if (!str7.equals("H63")) {
                                i17 = -1;
                            } else {
                                i17 = 2;
                            }
                            break;
                        case 71007:
                            if (!str7.equals("H90")) {
                                i17 = -1;
                            } else {
                                i17 = 3;
                            }
                            break;
                        case 71010:
                            if (!str7.equals("H93")) {
                                i17 = -1;
                            } else {
                                i17 = 4;
                            }
                            break;
                        case 74665:
                            if (!str7.equals("L30")) {
                                i17 = -1;
                            } else {
                                i17 = 5;
                            }
                            break;
                        case 74758:
                            if (!str7.equals("L60")) {
                                i17 = -1;
                            } else {
                                i17 = 6;
                            }
                            break;
                        case 74761:
                            if (!str7.equals("L63")) {
                                i17 = -1;
                            } else {
                                i17 = 7;
                            }
                            break;
                        case 74851:
                            if (!str7.equals("L90")) {
                                i17 = -1;
                            } else {
                                i17 = 8;
                            }
                            break;
                        case 74854:
                            if (!str7.equals("L93")) {
                                i17 = -1;
                            } else {
                                i17 = 9;
                            }
                            break;
                        case 2193639:
                            if (!str7.equals("H120")) {
                                i17 = -1;
                            } else {
                                i17 = 10;
                            }
                            break;
                        case 2193642:
                            if (!str7.equals("H123")) {
                                i17 = -1;
                            } else {
                                i17 = 11;
                            }
                            break;
                        case 2193732:
                            if (!str7.equals("H150")) {
                                i17 = -1;
                            } else {
                                i19 = 12;
                                i17 = i19;
                            }
                            break;
                        case 2193735:
                            if (!str7.equals("H153")) {
                                i17 = -1;
                            } else {
                                i19 = 13;
                                i17 = i19;
                            }
                            break;
                        case 2193738:
                            if (!str7.equals("H156")) {
                                i17 = -1;
                            } else {
                                i19 = 14;
                                i17 = i19;
                            }
                            break;
                        case 2193825:
                            if (!str7.equals("H180")) {
                                i17 = -1;
                            } else {
                                i19 = 15;
                                i17 = i19;
                            }
                            break;
                        case 2193828:
                            if (!str7.equals("H183")) {
                                i17 = -1;
                            } else {
                                i17 = 16;
                            }
                            break;
                        case 2193831:
                            if (!str7.equals("H186")) {
                                i17 = -1;
                            } else {
                                i19 = 17;
                                i17 = i19;
                            }
                            break;
                        case 2312803:
                            if (!str7.equals("L120")) {
                                i17 = -1;
                            } else {
                                i19 = 18;
                                i17 = i19;
                            }
                            break;
                        case 2312806:
                            if (!str7.equals("L123")) {
                                i17 = -1;
                            } else {
                                i19 = 19;
                                i17 = i19;
                            }
                            break;
                        case 2312896:
                            if (!str7.equals("L150")) {
                                i17 = -1;
                            } else {
                                i17 = 20;
                            }
                            break;
                        case 2312899:
                            if (!str7.equals("L153")) {
                                i17 = -1;
                            } else {
                                i19 = 21;
                                i17 = i19;
                            }
                            break;
                        case 2312902:
                            if (!str7.equals("L156")) {
                                i17 = -1;
                            } else {
                                i19 = 22;
                                i17 = i19;
                            }
                            break;
                        case 2312989:
                            if (!str7.equals("L180")) {
                                i17 = -1;
                            } else {
                                i19 = 23;
                                i17 = i19;
                            }
                            break;
                        case 2312992:
                            if (!str7.equals("L183")) {
                                i17 = -1;
                            } else {
                                i19 = 24;
                                i17 = i19;
                            }
                            break;
                        case 2312995:
                            if (!str7.equals("L186")) {
                                i17 = -1;
                            } else {
                                i19 = 25;
                                i17 = i19;
                            }
                            break;
                        default:
                            i17 = -1;
                            break;
                    }
                    switch (i17) {
                        case 0:
                            numValueOf = 2;
                            break;
                        case 1:
                            numValueOf = 8;
                            break;
                        case 2:
                            numValueOf = 32;
                            break;
                        case 3:
                            numValueOf = 128;
                            break;
                        case 4:
                            numValueOf = 512;
                            break;
                        case 5:
                            numValueOf = 1;
                            break;
                        case 6:
                            numValueOf = 4;
                            break;
                        case 7:
                            numValueOf = 16;
                            break;
                        case 8:
                            numValueOf = 64;
                            break;
                        case 9:
                            numValueOf = 256;
                            break;
                        case 10:
                            numValueOf = 2048;
                            break;
                        case 11:
                            numValueOf = 8192;
                            break;
                        case 12:
                            numValueOf = 32768;
                            break;
                        case 13:
                            numValueOf = 131072;
                            break;
                        case 14:
                            numValueOf = 524288;
                            break;
                        case 15:
                            numValueOf = 2097152;
                            break;
                        case 16:
                            numValueOf = 8388608;
                            break;
                        case 17:
                            numValueOf = 33554432;
                            break;
                        case 18:
                            break;
                        case 19:
                            numValueOf = 4096;
                            break;
                        case 20:
                            numValueOf = 16384;
                            break;
                        case 21:
                            numValueOf = Integer.valueOf(DataUtil.SIZE_64K);
                            break;
                        case 22:
                            numValueOf = 262144;
                            break;
                        case 23:
                            numValueOf = 1048576;
                            break;
                        case 24:
                            numValueOf = 4194304;
                            break;
                        case 25:
                            numValueOf = 16777216;
                            break;
                        default:
                            numValueOf = null;
                            break;
                    }
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    return new Pair(Integer.valueOf(i16), numValueOf);
                }
                String strValueOf13 = String.valueOf(str7);
                Log.w("MediaCodecUtil", strValueOf13.length() != 0 ? "Unknown HEVC level string: ".concat(strValueOf13) : new String("Unknown HEVC level string: "));
                return null;
            case "mp4a":
                if (strArrSplit.length != 3) {
                    String strValueOf14 = String.valueOf(str5);
                    Log.w("MediaCodecUtil", strValueOf14.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf14) : new String("Ignoring malformed MP4A codec string: "));
                    return null;
                }
                try {
                    if ("audio/mp4a-latm".equals(q.b(Integer.parseInt(strArrSplit[1], 16)))) {
                        int i24 = Integer.parseInt(strArrSplit[2]);
                        int i25 = 17;
                        if (i24 == 17) {
                            i19 = i25;
                        } else if (i24 != 20) {
                            i25 = 23;
                            if (i24 != 23) {
                                i25 = 29;
                                if (i24 != 29) {
                                    i25 = 39;
                                    if (i24 != 39) {
                                        i25 = 42;
                                        if (i24 != 42) {
                                            switch (i24) {
                                                case 1:
                                                    break;
                                                case 2:
                                                    i19 = 2;
                                                    break;
                                                case 3:
                                                    i19 = 3;
                                                    break;
                                                case 4:
                                                    i19 = 4;
                                                    break;
                                                case 5:
                                                    i19 = 5;
                                                    break;
                                                case 6:
                                                    i19 = 6;
                                                    break;
                                                default:
                                                    i19 = -1;
                                                    break;
                                            }
                                        } else {
                                            i19 = i25;
                                        }
                                    } else {
                                        i19 = i25;
                                    }
                                } else {
                                    i19 = i25;
                                }
                            } else {
                                i19 = i25;
                            }
                        } else {
                            i19 = 20;
                        }
                        if (i19 != -1) {
                            return new Pair(Integer.valueOf(i19), 0);
                        }
                    }
                } catch (NumberFormatException unused3) {
                    String strValueOf15 = String.valueOf(str5);
                    Log.w("MediaCodecUtil", strValueOf15.length() != 0 ? "Ignoring malformed MP4A codec string: ".concat(strValueOf15) : new String("Ignoring malformed MP4A codec string: "));
                }
                return null;
            case "vp09":
                if (strArrSplit.length < 3) {
                    String strValueOf16 = String.valueOf(str5);
                    Log.w("MediaCodecUtil", strValueOf16.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf16) : new String("Ignoring malformed VP9 codec string: "));
                    return null;
                }
                try {
                    int i26 = Integer.parseInt(strArrSplit[1]);
                    int i27 = Integer.parseInt(strArrSplit[2]);
                    if (i26 == 0) {
                        i18 = 1;
                    } else if (i26 == 1) {
                        i18 = 2;
                    } else if (i26 != 2) {
                        i18 = i26 != 3 ? -1 : 8;
                    } else {
                        i18 = 4;
                    }
                    if (i18 == -1) {
                        d.t(32, i26, "Unknown VP9 profile: ", "MediaCodecUtil");
                        return null;
                    }
                    if (i27 != 10) {
                        if (i27 == 11) {
                            i19 = 2;
                        } else if (i27 == 20) {
                            i19 = 4;
                        } else if (i27 == 21) {
                            i19 = 8;
                        } else if (i27 == 30) {
                            i19 = 16;
                        } else if (i27 == 31) {
                            i19 = 32;
                        } else if (i27 == 40) {
                            i19 = 64;
                        } else if (i27 == 41) {
                            i19 = 128;
                        } else if (i27 == 50) {
                            i19 = 256;
                        } else if (i27 != 51) {
                            switch (i27) {
                                case 60:
                                    i19 = 2048;
                                    break;
                                case 61:
                                    i19 = 4096;
                                    break;
                                case 62:
                                    i19 = 8192;
                                    break;
                                default:
                                    i19 = -1;
                                    break;
                            }
                        } else {
                            i19 = 512;
                        }
                    }
                    if (i19 != -1) {
                        return new Pair(Integer.valueOf(i18), Integer.valueOf(i19));
                    }
                    d.t(30, i27, "Unknown VP9 level: ", "MediaCodecUtil");
                    return null;
                } catch (NumberFormatException unused4) {
                    String strValueOf17 = String.valueOf(str5);
                    Log.w("MediaCodecUtil", strValueOf17.length() != 0 ? "Ignoring malformed VP9 codec string: ".concat(strValueOf17) : new String("Ignoring malformed VP9 codec string: "));
                    return null;
                }
            default:
                return null;
        }
    }

    public static synchronized List d(String str, boolean z10, boolean z11) {
        try {
            g gVar = new g(str, z10, z11);
            HashMap map = f14060b;
            List list = (List) map.get(gVar);
            if (list != null) {
                return list;
            }
            int i3 = G.f575a;
            ArrayList arrayListE = e(gVar, i3 >= 21 ? new n(z10, z11) : new l());
            if (z10 && arrayListE.isEmpty() && 21 <= i3 && i3 <= 23) {
                arrayListE = e(gVar, new l());
                if (!arrayListE.isEmpty()) {
                    String str2 = ((c) arrayListE.get(0)).f13985a;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
                    sb2.append("MediaCodecList API didn't list secure decoder for: ");
                    sb2.append(str);
                    sb2.append(". Assuming: ");
                    sb2.append(str2);
                    Log.w("MediaCodecUtil", sb2.toString());
                }
            }
            a(str, arrayListE);
            List listUnmodifiableList = Collections.unmodifiableList(arrayListE);
            map.put(gVar, listUnmodifiableList);
            return listUnmodifiableList;
        } catch (Throwable th) {
            throw th;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException.<init>(java.lang.Throwable, c4.f):void, class status: GENERATED_AND_UNLOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:309)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:224)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:93)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    public static java.util.ArrayList e(p030c4.g r18, p030c4.h r19) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p030c4.j.e(c4.g, c4.h):java.util.ArrayList");
    }

    public static boolean f(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
        if (mediaCodecInfo.isEncoder()) {
            return false;
        }
        if (!z10 && str.endsWith(".secure")) {
            return false;
        }
        int i3 = G.f575a;
        if (i3 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i3 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = G.f576b;
            if ("a70".equals(str3)) {
                return false;
            }
            if ("Xiaomi".equals(G.c) && str3.startsWith("HM")) {
                return false;
            }
        }
        if (i3 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = G.f576b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i3 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = G.f576b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i3 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(G.c))) {
            String str6 = G.f576b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i3 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(G.c)) {
            String str7 = G.f576b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i3 <= 19 && G.f576b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return ("audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    public static boolean g(MediaCodecInfo mediaCodecInfo) {
        if (G.f575a >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        String strB = y.B(mediaCodecInfo.getName());
        if (strB.startsWith("arc.")) {
            return false;
        }
        if (strB.startsWith("omx.google.") || strB.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strB.startsWith("omx.sec.") && strB.contains(".sw.")) || strB.equals("omx.qcom.video.decoder.hevcswvdec") || strB.startsWith("c2.android.") || strB.startsWith("c2.google.")) {
            return true;
        }
        return (strB.startsWith("omx.") || strB.startsWith("c2.")) ? false : true;
    }

    public static int h() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i3;
        if (c == -1) {
            int iMax = 0;
            List listD = d("video/avc", false, false);
            c cVar = listD.isEmpty() ? null : (c) listD.get(0);
            if (cVar != null) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = cVar.f13987d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                int length = codecProfileLevelArr.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i10 = codecProfileLevelArr[iMax].level;
                    if (i10 != 1 && i10 != 2) {
                        switch (i10) {
                            case 8:
                            case 16:
                            case 32:
                                i3 = 101376;
                                break;
                            case 64:
                                i3 = 202752;
                                break;
                            case 128:
                            case 256:
                                i3 = 414720;
                                break;
                            case 512:
                                i3 = 921600;
                                break;
                            case 1024:
                                i3 = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i3 = 2097152;
                                break;
                            case 8192:
                                i3 = 2228224;
                                break;
                            case 16384:
                                i3 = 5652480;
                                break;
                            case 32768:
                            case DataUtil.SIZE_64K /* 65536 */:
                                i3 = 9437184;
                                break;
                            case 131072:
                            case 262144:
                            case 524288:
                                i3 = 35651584;
                                break;
                            default:
                                i3 = -1;
                                break;
                        }
                    } else {
                        i3 = 25344;
                    }
                    iMax2 = Math.max(i3, iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, G.f575a >= 21 ? 345600 : 172800);
            }
            c = iMax;
        }
        return c;
    }
}
