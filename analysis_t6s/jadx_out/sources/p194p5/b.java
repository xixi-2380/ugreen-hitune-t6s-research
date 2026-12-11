package p194p5;

import Ac.c;
import com.facebook.hermes.intl.Constants;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.f;
import com.google.zxing.oned.e;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f37050f;

    public /* synthetic */ b(int i3) {
        this.f37050f = i3;
    }

    public static void g(ArrayList arrayList, ArrayList arrayList2, String str) {
        int iIndexOf = str.indexOf(59);
        if (iIndexOf < 0) {
            arrayList.add(str);
            arrayList2.add(null);
        } else {
            arrayList.add(str.substring(0, iIndexOf));
            String strSubstring = str.substring(iIndexOf + 1);
            arrayList2.add(strSubstring.startsWith("via=") ? strSubstring.substring(4) : null);
        }
    }

    public static String h(int i3, String str) {
        if (str.charAt(i3) != '(') {
            return null;
        }
        String strSubstring = str.substring(i3 + 1);
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < strSubstring.length(); i10++) {
            char cCharAt = strSubstring.charAt(i10);
            if (cCharAt == ')') {
                return sb2.toString();
            }
            if (cCharAt < '0' || cCharAt > '9') {
                return null;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    public static String[] i(String str, String str2) {
        ArrayList arrayList = null;
        for (int i3 = 1; i3 <= 3; i3++) {
            String[] strArrB = m.b(str + i3 + ':', str2, StringUtil.CARRIAGE_RETURN, true);
            String str3 = strArrB == null ? null : strArrB[0];
            if (str3 == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList(3);
            }
            arrayList.add(str3);
        }
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(m.f37096e);
    }

    public static String j(String str, String str2) {
        List listG = q.g(str, true, str2, false);
        if (listG == null || listG.isEmpty()) {
            return null;
        }
        return (String) listG.get(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:236:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:237:0x0402  */
    /* JADX WARN: Code duplicated, block: B:240:0x040b  */
    /* JADX WARN: Code duplicated, block: B:241:0x040f  */
    /* JADX WARN: Code duplicated, block: B:244:0x0418  */
    /* JADX WARN: Code duplicated, block: B:245:0x041c  */
    /* JADX WARN: Code duplicated, block: B:248:0x0425  */
    /* JADX WARN: Code duplicated, block: B:249:0x0429  */
    /* JADX WARN: Code duplicated, block: B:252:0x0432  */
    /* JADX WARN: Code duplicated, block: B:253:0x0436  */
    /* JADX WARN: Code duplicated, block: B:256:0x043f  */
    /* JADX WARN: Code duplicated, block: B:257:0x0443  */
    /* JADX WARN: Code duplicated, block: B:260:0x044c  */
    /* JADX WARN: Code duplicated, block: B:261:0x0450  */
    /* JADX WARN: Code duplicated, block: B:264:0x0459  */
    /* JADX WARN: Code duplicated, block: B:265:0x045d  */
    /* JADX WARN: Code duplicated, block: B:268:0x0466  */
    /* JADX WARN: Code duplicated, block: B:269:0x046a  */
    /* JADX WARN: Code duplicated, block: B:272:0x0473  */
    /* JADX WARN: Code duplicated, block: B:273:0x0477  */
    /* JADX WARN: Code duplicated, block: B:276:0x0481  */
    /* JADX WARN: Code duplicated, block: B:277:0x0485  */
    /* JADX WARN: Code duplicated, block: B:280:0x048f  */
    /* JADX WARN: Code duplicated, block: B:281:0x0493  */
    /* JADX WARN: Code duplicated, block: B:284:0x049d  */
    /* JADX WARN: Code duplicated, block: B:285:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:288:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:289:0x04af  */
    /* JADX WARN: Code duplicated, block: B:292:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:293:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:296:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:297:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:300:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:301:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:304:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:305:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:308:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:309:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:312:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:313:0x0503  */
    /* JADX WARN: Code duplicated, block: B:316:0x050d  */
    /* JADX WARN: Code duplicated, block: B:317:0x0511  */
    /* JADX WARN: Code duplicated, block: B:320:0x051b  */
    /* JADX WARN: Code duplicated, block: B:321:0x051f  */
    /* JADX WARN: Code duplicated, block: B:324:0x0529  */
    /* JADX WARN: Code duplicated, block: B:325:0x052c  */
    /* JADX WARN: Code duplicated, block: B:328:0x0536  */
    /* JADX WARN: Code duplicated, block: B:329:0x053a  */
    /* JADX WARN: Code duplicated, block: B:332:0x0544  */
    /* JADX WARN: Code duplicated, block: B:333:0x0548  */
    /* JADX WARN: Code duplicated, block: B:336:0x0552  */
    /* JADX WARN: Code duplicated, block: B:337:0x0556  */
    /* JADX WARN: Code duplicated, block: B:340:0x0560  */
    /* JADX WARN: Code duplicated, block: B:341:0x0564  */
    /* JADX WARN: Code duplicated, block: B:344:0x056e  */
    /* JADX WARN: Code duplicated, block: B:345:0x0572  */
    /* JADX WARN: Code duplicated, block: B:348:0x057c  */
    /* JADX WARN: Code duplicated, block: B:349:0x057e  */
    /* JADX WARN: Code duplicated, block: B:352:0x0588  */
    /* JADX WARN: Code duplicated, block: B:353:0x058a  */
    /* JADX WARN: Code duplicated, block: B:356:0x0594  */
    /* JADX WARN: Code duplicated, block: B:357:0x0596  */
    /* JADX WARN: Code duplicated, block: B:360:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:361:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:364:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:365:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:368:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:369:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:372:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:373:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:376:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:378:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:379:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:382:0x05df  */
    /* JADX WARN: Code duplicated, block: B:383:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:384:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:386:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:387:0x0603  */
    /* JADX WARN: Code duplicated, block: B:388:0x0606  */
    /* JADX WARN: Code duplicated, block: B:389:0x0609  */
    /* JADX WARN: Code duplicated, block: B:390:0x060c  */
    /* JADX WARN: Code duplicated, block: B:391:0x060f  */
    /* JADX WARN: Code duplicated, block: B:392:0x0612  */
    /* JADX WARN: Code duplicated, block: B:435:0x0625 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x0614 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p194p5.m
    public final c d(f fVar) {
        String string;
        byte b10;
        String strA;
        int length;
        String str;
        String str2;
        String strSubstring;
        String str3;
        int iIndexOf;
        String[] strArr;
        String strSubstring2;
        String strC;
        int i3 = 2;
        boolean z10 = false;
        String strSubstring3 = null;
        switch (this.f37050f) {
            case 0:
                String strA2 = m.a(fVar);
                if (!strA2.contains("MEMORY") || !strA2.contains("\r\n")) {
                    return null;
                }
                String[] strArrB = m.b("NAME1:", strA2, StringUtil.CARRIAGE_RETURN, true);
                String str4 = strArrB == null ? null : strArrB[0];
                String[] strArrB2 = m.b("NAME2:", strA2, StringUtil.CARRIAGE_RETURN, true);
                String str5 = strArrB2 == null ? null : strArrB2[0];
                String[] strArrI = i("TEL", strA2);
                String[] strArrI2 = i("MAIL", strA2);
                String[] strArrB3 = m.b("MEMORY:", strA2, StringUtil.CARRIAGE_RETURN, false);
                String str6 = strArrB3 == null ? null : strArrB3[0];
                String[] strArrB4 = m.b("ADD:", strA2, StringUtil.CARRIAGE_RETURN, true);
                String str7 = strArrB4 == null ? null : strArrB4[0];
                return new d(str4 == null ? null : new String[]{str4}, null, str5, strArrI, null, strArrI2, null, null, str6, str7 == null ? null : new String[]{str7}, null, null, null, null, null, null);
            case 1:
                if (fVar.f22154d != BarcodeFormat.RSS_EXPANDED) {
                    return null;
                }
                String strA3 = m.a(fVar);
                HashMap map = new HashMap();
                int length2 = 0;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String strSubstring4 = null;
                String strSubstring5 = null;
                String strSubstring6 = null;
                String strSubstring7 = null;
                while (length2 < strA3.length()) {
                    String strH = h(length2, strA3);
                    if (strH == null) {
                        return null;
                    }
                    int length3 = strH.length() + i3 + length2;
                    StringBuilder sb2 = new StringBuilder();
                    String strSubstring8 = strA3.substring(length3);
                    for (int i10 = 0; i10 < strSubstring8.length(); i10++) {
                        char cCharAt = strSubstring8.charAt(i10);
                        if (cCharAt != '(') {
                            sb2.append(cCharAt);
                        } else if (h(i10, strSubstring8) != null) {
                            string = sb2.toString();
                            length2 = string.length() + length3;
                            switch (strH.hashCode()) {
                                case 1536:
                                    if (strH.equals("00")) {
                                        b10 = 0;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1537:
                                    if (strH.equals("01")) {
                                        b10 = 1;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1567:
                                    if (strH.equals("10")) {
                                        b10 = 2;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1568:
                                    if (strH.equals("11")) {
                                        b10 = 3;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1570:
                                    if (strH.equals("13")) {
                                        b10 = 4;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1572:
                                    if (strH.equals("15")) {
                                        b10 = 5;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1574:
                                    if (strH.equals("17")) {
                                        b10 = 6;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1567966:
                                    if (strH.equals("3100")) {
                                        b10 = 7;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1567967:
                                    if (strH.equals("3101")) {
                                        b10 = 8;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1567968:
                                    if (strH.equals("3102")) {
                                        b10 = 9;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1567969:
                                    if (strH.equals("3103")) {
                                        b10 = 10;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1567970:
                                    if (strH.equals("3104")) {
                                        b10 = 11;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1567971:
                                    if (strH.equals("3105")) {
                                        b10 = 12;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1567972:
                                    if (strH.equals("3106")) {
                                        b10 = 13;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1567973:
                                    if (strH.equals("3107")) {
                                        b10 = 14;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1567974:
                                    if (strH.equals("3108")) {
                                        b10 = 15;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1567975:
                                    if (strH.equals("3109")) {
                                        b10 = 16;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1568927:
                                    if (strH.equals("3200")) {
                                        b10 = 17;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1568928:
                                    if (strH.equals("3201")) {
                                        b10 = 18;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1568929:
                                    if (strH.equals("3202")) {
                                        b10 = 19;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1568930:
                                    if (strH.equals("3203")) {
                                        b10 = 20;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1568931:
                                    if (strH.equals("3204")) {
                                        b10 = 21;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1568932:
                                    if (strH.equals("3205")) {
                                        b10 = 22;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1568933:
                                    if (strH.equals("3206")) {
                                        b10 = BinaryMemcacheOpcodes.QUITQ;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1568934:
                                    if (strH.equals("3207")) {
                                        b10 = BinaryMemcacheOpcodes.FLUSHQ;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1568935:
                                    if (strH.equals("3208")) {
                                        b10 = BinaryMemcacheOpcodes.APPENDQ;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1568936:
                                    if (strH.equals("3209")) {
                                        b10 = BinaryMemcacheOpcodes.PREPENDQ;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1575716:
                                    if (strH.equals("3920")) {
                                        b10 = 27;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1575717:
                                    if (strH.equals("3921")) {
                                        b10 = BinaryMemcacheOpcodes.TOUCH;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1575718:
                                    if (strH.equals("3922")) {
                                        b10 = BinaryMemcacheOpcodes.GAT;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1575719:
                                    if (strH.equals("3923")) {
                                        b10 = BinaryMemcacheOpcodes.GATQ;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1575747:
                                    if (strH.equals("3930")) {
                                        b10 = 31;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1575748:
                                    if (strH.equals("3931")) {
                                        b10 = 32;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1575749:
                                    if (strH.equals("3932")) {
                                        b10 = 33;
                                    } else {
                                        b10 = -1;
                                    }
                                    break;
                                case 1575750:
                                    if (strH.equals("3933")) {
                                        b10 = 34;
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
                                    str9 = string;
                                    continue;
                                    continue;
                                    i3 = 2;
                                    break;
                                case 1:
                                    str8 = string;
                                    continue;
                                    continue;
                                    i3 = 2;
                                    break;
                                case 2:
                                    str10 = string;
                                    continue;
                                    continue;
                                    i3 = 2;
                                    break;
                                case 3:
                                    str11 = string;
                                    continue;
                                    continue;
                                    i3 = 2;
                                    break;
                                case 4:
                                    continue;
                                    continue;
                                    i3 = 2;
                                    break;
                                case 5:
                                    str12 = string;
                                    continue;
                                    continue;
                                    i3 = 2;
                                    break;
                                case 6:
                                    str13 = string;
                                    continue;
                                    continue;
                                    i3 = 2;
                                    break;
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                    strSubstring4 = strH.substring(3);
                                    str15 = "KG";
                                    break;
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                case 26:
                                    strSubstring4 = strH.substring(3);
                                    str15 = "LB";
                                    break;
                                case 27:
                                case 28:
                                case 29:
                                case 30:
                                    strSubstring6 = strH.substring(3);
                                    strSubstring5 = string;
                                    continue;
                                    continue;
                                    i3 = 2;
                                    break;
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                    if (string.length() < 4) {
                                        return null;
                                    }
                                    strSubstring5 = string.substring(3);
                                    strSubstring7 = string.substring(0, 3);
                                    strSubstring6 = strH.substring(3);
                                    continue;
                                    continue;
                                    i3 = 2;
                                    break;
                                    break;
                                default:
                                    map.put(strH, string);
                                    continue;
                                    continue;
                                    i3 = 2;
                                    break;
                            }
                            str14 = string;
                            i3 = 2;
                        } else {
                            sb2.append('(');
                        }
                    }
                    string = sb2.toString();
                    length2 = string.length() + length3;
                    switch (strH.hashCode()) {
                        case 1536:
                            if (strH.equals("00")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 1537:
                            if (strH.equals("01")) {
                                b10 = -1;
                            } else {
                                b10 = 1;
                            }
                            break;
                        case 1567:
                            if (strH.equals("10")) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case 1568:
                            if (strH.equals("11")) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        case 1570:
                            if (strH.equals("13")) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case 1572:
                            if (strH.equals("15")) {
                                b10 = -1;
                            } else {
                                b10 = 5;
                            }
                            break;
                        case 1574:
                            if (strH.equals("17")) {
                                b10 = -1;
                            } else {
                                b10 = 6;
                            }
                            break;
                        case 1567966:
                            if (strH.equals("3100")) {
                                b10 = -1;
                            } else {
                                b10 = 7;
                            }
                            break;
                        case 1567967:
                            if (strH.equals("3101")) {
                                b10 = -1;
                            } else {
                                b10 = 8;
                            }
                            break;
                        case 1567968:
                            if (strH.equals("3102")) {
                                b10 = -1;
                            } else {
                                b10 = 9;
                            }
                            break;
                        case 1567969:
                            if (strH.equals("3103")) {
                                b10 = -1;
                            } else {
                                b10 = 10;
                            }
                            break;
                        case 1567970:
                            if (strH.equals("3104")) {
                                b10 = -1;
                            } else {
                                b10 = 11;
                            }
                            break;
                        case 1567971:
                            if (strH.equals("3105")) {
                                b10 = -1;
                            } else {
                                b10 = 12;
                            }
                            break;
                        case 1567972:
                            if (strH.equals("3106")) {
                                b10 = -1;
                            } else {
                                b10 = 13;
                            }
                            break;
                        case 1567973:
                            if (strH.equals("3107")) {
                                b10 = -1;
                            } else {
                                b10 = 14;
                            }
                            break;
                        case 1567974:
                            if (strH.equals("3108")) {
                                b10 = -1;
                            } else {
                                b10 = 15;
                            }
                            break;
                        case 1567975:
                            if (strH.equals("3109")) {
                                b10 = -1;
                            } else {
                                b10 = 16;
                            }
                            break;
                        case 1568927:
                            if (strH.equals("3200")) {
                                b10 = -1;
                            } else {
                                b10 = 17;
                            }
                            break;
                        case 1568928:
                            if (strH.equals("3201")) {
                                b10 = -1;
                            } else {
                                b10 = 18;
                            }
                            break;
                        case 1568929:
                            if (strH.equals("3202")) {
                                b10 = -1;
                            } else {
                                b10 = 19;
                            }
                            break;
                        case 1568930:
                            if (strH.equals("3203")) {
                                b10 = -1;
                            } else {
                                b10 = 20;
                            }
                            break;
                        case 1568931:
                            if (strH.equals("3204")) {
                                b10 = -1;
                            } else {
                                b10 = 21;
                            }
                            break;
                        case 1568932:
                            if (strH.equals("3205")) {
                                b10 = -1;
                            } else {
                                b10 = 22;
                            }
                            break;
                        case 1568933:
                            if (strH.equals("3206")) {
                                b10 = -1;
                            } else {
                                b10 = BinaryMemcacheOpcodes.QUITQ;
                            }
                            break;
                        case 1568934:
                            if (strH.equals("3207")) {
                                b10 = -1;
                            } else {
                                b10 = BinaryMemcacheOpcodes.FLUSHQ;
                            }
                            break;
                        case 1568935:
                            if (strH.equals("3208")) {
                                b10 = -1;
                            } else {
                                b10 = BinaryMemcacheOpcodes.APPENDQ;
                            }
                            break;
                        case 1568936:
                            if (strH.equals("3209")) {
                                b10 = -1;
                            } else {
                                b10 = BinaryMemcacheOpcodes.PREPENDQ;
                            }
                            break;
                        case 1575716:
                            if (strH.equals("3920")) {
                                b10 = -1;
                            } else {
                                b10 = 27;
                            }
                            break;
                        case 1575717:
                            if (strH.equals("3921")) {
                                b10 = -1;
                            } else {
                                b10 = BinaryMemcacheOpcodes.TOUCH;
                            }
                            break;
                        case 1575718:
                            if (strH.equals("3922")) {
                                b10 = -1;
                            } else {
                                b10 = BinaryMemcacheOpcodes.GAT;
                            }
                            break;
                        case 1575719:
                            if (strH.equals("3923")) {
                                b10 = -1;
                            } else {
                                b10 = BinaryMemcacheOpcodes.GATQ;
                            }
                            break;
                        case 1575747:
                            if (strH.equals("3930")) {
                                b10 = -1;
                            } else {
                                b10 = 31;
                            }
                            break;
                        case 1575748:
                            if (strH.equals("3931")) {
                                b10 = -1;
                            } else {
                                b10 = 32;
                            }
                            break;
                        case 1575749:
                            if (strH.equals("3932")) {
                                b10 = -1;
                            } else {
                                b10 = 33;
                            }
                            break;
                        case 1575750:
                            if (strH.equals("3933")) {
                                b10 = -1;
                            } else {
                                b10 = 34;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        case 0:
                            str9 = string;
                            continue;
                            continue;
                            i3 = 2;
                            break;
                        case 1:
                            str8 = string;
                            continue;
                            continue;
                            i3 = 2;
                            break;
                        case 2:
                            str10 = string;
                            continue;
                            continue;
                            i3 = 2;
                            break;
                        case 3:
                            str11 = string;
                            continue;
                            continue;
                            i3 = 2;
                            break;
                        case 4:
                            continue;
                            continue;
                            i3 = 2;
                            break;
                        case 5:
                            str12 = string;
                            continue;
                            continue;
                            i3 = 2;
                            break;
                        case 6:
                            str13 = string;
                            continue;
                            continue;
                            i3 = 2;
                            break;
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                            strSubstring4 = strH.substring(3);
                            str15 = "KG";
                            break;
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                            strSubstring4 = strH.substring(3);
                            str15 = "LB";
                            break;
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                            strSubstring6 = strH.substring(3);
                            strSubstring5 = string;
                            continue;
                            continue;
                            i3 = 2;
                            break;
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                            if (string.length() < 4) {
                                return null;
                            }
                            strSubstring5 = string.substring(3);
                            strSubstring7 = string.substring(0, 3);
                            strSubstring6 = strH.substring(3);
                            continue;
                            continue;
                            i3 = 2;
                            break;
                            break;
                        default:
                            map.put(strH, string);
                            continue;
                            continue;
                            i3 = 2;
                            break;
                    }
                    str14 = string;
                    i3 = 2;
                }
                return new i(strA3, str8, str9, str10, str11, str12, str13, str14, str15, strSubstring4, strSubstring5, strSubstring6, strSubstring7, map);
            case 2:
                if (fVar.f22154d != BarcodeFormat.EAN_13) {
                    return null;
                }
                String strA4 = m.a(fVar);
                if (strA4.length() != 13) {
                    return null;
                }
                if (strA4.startsWith("978") || strA4.startsWith("979")) {
                    return new l(strA4, 0);
                }
                return null;
            case 3:
                BarcodeFormat barcodeFormat = fVar.f22154d;
                if ((barcodeFormat != BarcodeFormat.UPC_A && barcodeFormat != BarcodeFormat.UPC_E && barcodeFormat != BarcodeFormat.EAN_8 && barcodeFormat != BarcodeFormat.EAN_13) || (length = (strA = m.a(fVar)).length()) <= 0 || length != strA.length() || !m.f37094b.matcher(strA).matches()) {
                    return null;
                }
                if (barcodeFormat == BarcodeFormat.UPC_E && strA.length() == 8) {
                    e.o(strA);
                }
                return new l(strA, 1);
            case 4:
                String strA5 = m.a(fVar);
                if (!strA5.startsWith("sms:") && !strA5.startsWith("SMS:") && !strA5.startsWith("mms:") && !strA5.startsWith("MMS:")) {
                    return null;
                }
                HashMap mapF = m.f(strA5);
                if (mapF == null || mapF.isEmpty()) {
                    str = null;
                    str2 = null;
                } else {
                    String str16 = (String) mapF.get("subject");
                    str2 = (String) mapF.get("body");
                    z10 = true;
                    str = str16;
                }
                int iIndexOf2 = strA5.indexOf(63, 4);
                String strSubstring9 = (iIndexOf2 < 0 || !z10) ? strA5.substring(4) : strA5.substring(4, iIndexOf2);
                ArrayList arrayList = new ArrayList(1);
                ArrayList arrayList2 = new ArrayList(1);
                int i11 = -1;
                while (true) {
                    int i12 = i11 + 1;
                    int iIndexOf3 = strSubstring9.indexOf(44, i12);
                    if (iIndexOf3 <= i11) {
                        g(arrayList, arrayList2, strSubstring9.substring(i12));
                        String[] strArr2 = m.f37096e;
                        String[] strArr3 = (String[]) arrayList.toArray(strArr2);
                        return new n(str, str2, strArr3);
                    }
                    g(arrayList, arrayList2, strSubstring9.substring(i12, iIndexOf3));
                    i11 = iIndexOf3;
                }
                break;
            case 5:
                String strA6 = m.a(fVar);
                if (!strA6.startsWith("smsto:") && !strA6.startsWith("SMSTO:") && !strA6.startsWith("mmsto:") && !strA6.startsWith("MMSTO:")) {
                    return null;
                }
                String strSubstring10 = strA6.substring(6);
                int iIndexOf4 = strSubstring10.indexOf(58);
                if (iIndexOf4 >= 0) {
                    strSubstring3 = strSubstring10.substring(iIndexOf4 + 1);
                    strSubstring10 = strSubstring10.substring(0, iIndexOf4);
                }
                return new n(strSubstring10, strSubstring3);
            case 6:
                String strA7 = m.a(fVar);
                if (!strA7.startsWith("smtp:") && !strA7.startsWith("SMTP:")) {
                    return null;
                }
                String strSubstring11 = strA7.substring(5);
                int iIndexOf5 = strSubstring11.indexOf(58);
                if (iIndexOf5 >= 0) {
                    String strSubstring12 = strSubstring11.substring(iIndexOf5 + 1);
                    strSubstring11 = strSubstring11.substring(0, iIndexOf5);
                    int iIndexOf6 = strSubstring12.indexOf(58);
                    if (iIndexOf6 >= 0) {
                        strSubstring3 = strSubstring12.substring(iIndexOf6 + 1);
                        strSubstring = strSubstring12.substring(0, iIndexOf6);
                    } else {
                        strSubstring = strSubstring12;
                    }
                    str3 = strSubstring3;
                } else {
                    strSubstring = null;
                    str3 = null;
                }
                return new f(new String[]{strSubstring11}, null, null, strSubstring, str3);
            case 7:
                String strA8 = m.a(fVar);
                if (!strA8.startsWith("tel:") && !strA8.startsWith("TEL:")) {
                    return null;
                }
                if (strA8.startsWith("TEL:")) {
                    strA8.substring(4);
                }
                int iIndexOf7 = strA8.indexOf(63, 4);
                return new l(iIndexOf7 < 0 ? strA8.substring(4) : strA8.substring(4, iIndexOf7), 2);
            case 8:
                String strA9 = m.a(fVar);
                if ((strA9.startsWith("urlto:") || strA9.startsWith("URLTO:")) && (iIndexOf = strA9.indexOf(58, 6)) >= 0) {
                    return new o(strA9.substring(iIndexOf + 1), iIndexOf > 6 ? strA9.substring(6, iIndexOf) : null);
                }
                return null;
            case 9:
                String strA10 = m.a(fVar);
                if (strA10.indexOf("BEGIN:VEVENT") < 0) {
                    return null;
                }
                String strJ = j("SUMMARY", strA10);
                String strJ2 = j("DTSTART", strA10);
                if (strJ2 == null) {
                    return null;
                }
                String strJ3 = j("DTEND", strA10);
                String strJ4 = j("DURATION", strA10);
                String strJ5 = j("LOCATION", strA10);
                String strJ6 = j("ORGANIZER", strA10);
                if (strJ6 != null && (strJ6.startsWith("mailto:") || strJ6.startsWith("MAILTO:"))) {
                    strJ6 = strJ6.substring(7);
                }
                String str17 = strJ6;
                ArrayList arrayListH = q.h("ATTENDEE", true, strA10, false);
                if (arrayListH == null || arrayListH.isEmpty()) {
                    strArr = null;
                } else {
                    int size = arrayListH.size();
                    strArr = new String[size];
                    for (int i13 = 0; i13 < size; i13++) {
                        strArr[i13] = (String) ((List) arrayListH.get(i13)).get(0);
                    }
                }
                if (strArr != null) {
                    for (int i14 = 0; i14 < strArr.length; i14++) {
                        String strSubstring13 = strArr[i14];
                        if (strSubstring13 != null && (strSubstring13.startsWith("mailto:") || strSubstring13.startsWith("MAILTO:"))) {
                            strSubstring13 = strSubstring13.substring(7);
                        }
                        strArr[i14] = strSubstring13;
                    }
                }
                String strJ7 = j("DESCRIPTION", strA10);
                String strJ8 = j("GEO", strA10);
                if (strJ8 != null) {
                    int iIndexOf8 = strJ8.indexOf(59);
                    if (iIndexOf8 < 0) {
                        return null;
                    }
                    try {
                        Double.parseDouble(strJ8.substring(0, iIndexOf8));
                        Double.parseDouble(strJ8.substring(iIndexOf8 + 1));
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                        return null;
                    }
                    break;
                }
                return new e(strJ, strJ2, strJ3, strJ4, strJ5, str17, strArr, strJ7);
            default:
                String strA11 = m.a(fVar);
                if (!strA11.startsWith("WIFI:") || (strC = m.c("S:", (strSubstring2 = strA11.substring(5)), ';', false)) == null || strC.isEmpty()) {
                    return null;
                }
                String[] strArrB5 = m.b("P:", strSubstring2, ';', false);
                String str18 = strArrB5 == null ? null : strArrB5[0];
                String[] strArrB6 = m.b("T:", strSubstring2, ';', false);
                String str19 = strArrB6 == null ? null : strArrB6[0];
                if (str19 == null) {
                    str19 = "nopass";
                }
                String[] strArrB7 = m.b("PH2:", strSubstring2, ';', false);
                String str20 = strArrB7 == null ? null : strArrB7[0];
                String[] strArrB8 = m.b("H:", strSubstring2, ';', false);
                String str21 = strArrB8 != null ? strArrB8[0] : null;
                boolean z11 = (str21 == null || !(str20 != null || "true".equalsIgnoreCase(str21) || Constants.CASEFIRST_FALSE.equalsIgnoreCase(str21))) ? false : Boolean.parseBoolean(str21);
                String[] strArrB9 = m.b("I:", strSubstring2, ';', false);
                if (strArrB9 != null) {
                    String str22 = strArrB9[0];
                }
                String[] strArrB10 = m.b("A:", strSubstring2, ';', false);
                if (strArrB10 != null) {
                    String str23 = strArrB10[0];
                }
                String[] strArrB11 = m.b("E:", strSubstring2, ';', false);
                if (strArrB11 != null) {
                    String str24 = strArrB11[0];
                }
                return new t(str19, strC, str18, z11);
        }
    }
}
