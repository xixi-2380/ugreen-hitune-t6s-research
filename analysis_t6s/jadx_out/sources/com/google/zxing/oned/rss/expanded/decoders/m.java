package com.google.zxing.oned.rss.expanded.decoders;

import C4.C0171f;
import com.google.zxing.FormatException;
import com.jieli.jl_rcsp.constant.Command;
import io.netty.util.internal.StringUtil;
import org.apache.commons.codec.language.Soundex;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p208q5.a f22208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f22209b;
    public final StringBuilder c;

    public m(p208q5.a aVar) {
        g gVar = new g();
        gVar.f22198a = 0;
        gVar.f22199b = CurrentParsingState$State.NUMERIC;
        this.f22209b = gVar;
        this.c = new StringBuilder();
        this.f22208a = aVar;
    }

    public static int c(int i3, int i10, p208q5.a aVar) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (aVar.b(i3 + i12)) {
                i11 |= 1 << ((i10 - i12) - 1);
            }
        }
        return i11;
    }

    public final String a(StringBuilder sb2, int i3) throws FormatException {
        String str = null;
        while (true) {
            i iVarB = b(i3, str);
            String strA = l.a(iVarB.c);
            if (strA != null) {
                sb2.append(strA);
            }
            String strValueOf = iVarB.f22201e ? String.valueOf(iVarB.f22200d) : null;
            int i10 = iVarB.f3874b;
            if (i3 == i10) {
                return sb2.toString();
            }
            i3 = i10;
            str = strValueOf;
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x021c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0224  */
    /* JADX WARN: Code duplicated, block: B:142:0x0229  */
    /* JADX WARN: Code duplicated, block: B:209:0x0323  */
    /* JADX WARN: Code duplicated, block: B:210:0x0325  */
    /* JADX WARN: Code duplicated, block: B:214:0x032b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x0333  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e8  */
    public final i b(int i3, String str) throws FormatException {
        boolean zB;
        boolean z10;
        boolean z11;
        C0171f c0171f;
        boolean z12;
        j jVar;
        int i10;
        int i11;
        int i12;
        C0171f c0171f2;
        int iC;
        int iC2;
        int iC3;
        char c;
        h hVar;
        h hVar2;
        int i13;
        boolean z13;
        int i14;
        int iC4;
        int iC5;
        char c10;
        h hVar3;
        h hVar4;
        StringBuilder sb2 = this.c;
        sb2.setLength(0);
        if (str != null) {
            sb2.append(str);
        }
        g gVar = this.f22209b;
        gVar.f22198a = i3;
        do {
            int i15 = gVar.f22198a;
            CurrentParsingState$State currentParsingState$State = gVar.f22199b;
            CurrentParsingState$State currentParsingState$State2 = CurrentParsingState$State.ALPHA;
            p208q5.a aVar = this.f22208a;
            if (currentParsingState$State != currentParsingState$State2) {
                if (currentParsingState$State == CurrentParsingState$State.ISO_IEC_646) {
                    while (true) {
                        int i16 = gVar.f22198a;
                        int i17 = i16 + 5;
                        int i18 = aVar.f37400b;
                        if (i17 <= i18 && (((iC = c(i16, 5, aVar)) >= 5 && iC < 16) || (i16 + 7 <= i18 && (((iC2 = c(i16, 7, aVar)) >= 64 && iC2 < 116) || (i16 + 8 <= i18 && (iC3 = c(i16, 8, aVar)) >= 232 && iC3 < 253))))) {
                            int i19 = gVar.f22198a;
                            int iC6 = c(i19, 5, aVar);
                            if (iC6 == 15) {
                                hVar2 = new h(i19 + 5, '$');
                            } else {
                                if (iC6 < 5 || iC6 >= 15) {
                                    int iC7 = c(i19, 7, aVar);
                                    if (iC7 >= 64 && iC7 < 90) {
                                        hVar = new h(i19 + 7, (char) (iC7 + 1));
                                    } else if (iC7 < 90 || iC7 >= 116) {
                                        switch (c(i19, 8, aVar)) {
                                            case 232:
                                                c = '!';
                                                break;
                                            case 233:
                                                c = StringUtil.DOUBLE_QUOTE;
                                                break;
                                            case 234:
                                                c = '%';
                                                break;
                                            case 235:
                                                c = '&';
                                                break;
                                            case 236:
                                                c = '\'';
                                                break;
                                            case 237:
                                                c = '(';
                                                break;
                                            case 238:
                                                c = ')';
                                                break;
                                            case 239:
                                                c = '*';
                                                break;
                                            case 240:
                                                c = '+';
                                                break;
                                            case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
                                                c = StringUtil.COMMA;
                                                break;
                                            case Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE /* 242 */:
                                                c = Soundex.SILENT_MARKER;
                                                break;
                                            case 243:
                                                c = '.';
                                                break;
                                            case 244:
                                                c = '/';
                                                break;
                                            case 245:
                                                c = ':';
                                                break;
                                            case 246:
                                                c = ';';
                                                break;
                                            case 247:
                                                c = '<';
                                                break;
                                            case 248:
                                                c = '=';
                                                break;
                                            case 249:
                                                c = '>';
                                                break;
                                            case 250:
                                                c = '?';
                                                break;
                                            case 251:
                                                c = '_';
                                                break;
                                            case 252:
                                                c = ' ';
                                                break;
                                            default:
                                                throw FormatException.getFormatInstance();
                                        }
                                        hVar = new h(i19 + 8, c);
                                    } else {
                                        hVar = new h(i19 + 7, (char) (iC7 + 7));
                                    }
                                } else {
                                    hVar = new h(i19 + 5, (char) (iC6 + 43));
                                }
                                hVar2 = hVar;
                            }
                            int i20 = hVar2.f3874b;
                            gVar.f22198a = i20;
                            char c11 = hVar2.c;
                            if (c11 == '$') {
                                c0171f2 = new C0171f((Object) new i(i20, sb2.toString()), true, 6);
                            } else {
                                sb2.append(c11);
                            }
                        } else {
                            int i21 = gVar.f22198a;
                            int i22 = i21 + 3;
                            if (i22 <= aVar.f37400b) {
                                while (true) {
                                    if (i21 >= i22) {
                                        gVar.f22198a += 3;
                                        gVar.f22199b = CurrentParsingState$State.NUMERIC;
                                    } else if (!aVar.b(i21)) {
                                        i21++;
                                    } else if (d(gVar.f22198a)) {
                                        i10 = gVar.f22198a;
                                        i11 = i10 + 5;
                                        i12 = aVar.f37400b;
                                        if (i11 < i12) {
                                            gVar.f22198a = i10 + 5;
                                        } else {
                                            gVar.f22198a = i12;
                                        }
                                        gVar.f22199b = CurrentParsingState$State.ALPHA;
                                    }
                                }
                            } else if (d(gVar.f22198a)) {
                                i10 = gVar.f22198a;
                                i11 = i10 + 5;
                                i12 = aVar.f37400b;
                                if (i11 < i12) {
                                    gVar.f22198a = i10 + 5;
                                } else {
                                    gVar.f22198a = i12;
                                }
                                gVar.f22199b = CurrentParsingState$State.ALPHA;
                            }
                            c0171f2 = new C0171f(6);
                        }
                    }
                    c0171f = c0171f2;
                    z12 = c0171f.f600b;
                } else {
                    while (true) {
                        int i23 = gVar.f22198a;
                        int i24 = i23 + 7;
                        int i25 = aVar.f37400b;
                        if (i24 > i25) {
                            zB = i23 + 4 <= i25;
                        } else {
                            int i26 = i23;
                            while (true) {
                                int i27 = i23 + 3;
                                if (i26 >= i27) {
                                    zB = aVar.b(i27);
                                } else if (!aVar.b(i26)) {
                                    i26++;
                                }
                            }
                        }
                        if (zB) {
                            int i28 = gVar.f22198a;
                            int i29 = i28 + 7;
                            if (i29 > i25) {
                                int iC8 = c(i28, 4, aVar);
                                jVar = iC8 == 0 ? new j(i25, 10, 10) : new j(i25, iC8 - 1, 10);
                            } else {
                                int iC9 = c(i28, 7, aVar) - 8;
                                jVar = new j(i29, iC9 / 11, iC9 % 11);
                            }
                            int i30 = jVar.f3874b;
                            gVar.f22198a = i30;
                            int i31 = jVar.c;
                            boolean z14 = i31 == 10;
                            int i32 = jVar.f22202d;
                            if (z14) {
                                c0171f = new C0171f((Object) (i32 == 10 ? new i(i30, sb2.toString()) : new i(i30, sb2.toString(), i32)), true, 6);
                                z10 = true;
                            } else {
                                sb2.append(i31);
                                if (i32 == 10) {
                                    z10 = true;
                                    c0171f = new C0171f(new i(gVar.f22198a, sb2.toString()), z10, 6);
                                } else {
                                    sb2.append(i32);
                                }
                            }
                        } else {
                            z10 = true;
                            int i33 = gVar.f22198a;
                            if (i33 + 1 > i25) {
                                z11 = false;
                            } else {
                                int i34 = 0;
                                while (true) {
                                    if (i34 < 4) {
                                        int i35 = i34 + i33;
                                        if (i35 < i25) {
                                            if (aVar.b(i35)) {
                                                z11 = false;
                                            } else {
                                                i34++;
                                            }
                                        }
                                    }
                                    z11 = true;
                                }
                            }
                            if (z11) {
                                gVar.f22199b = CurrentParsingState$State.ALPHA;
                                gVar.f22198a += 4;
                            }
                            c0171f = new C0171f(6);
                        }
                    }
                    z12 = c0171f.f600b;
                }
                i13 = gVar.f22198a;
                if (i15 != i13) {
                    z13 = z10;
                } else {
                    z13 = false;
                }
                if (!z13 || z12) {
                }
                i iVar = (i) c0171f.c;
                return (iVar == null && iVar.f22201e) ? new i(i13, sb2.toString(), iVar.f22200d) : new i(i13, sb2.toString());
            }
            while (true) {
                int i36 = gVar.f22198a;
                int i37 = i36 + 5;
                int i38 = aVar.f37400b;
                if (i37 <= i38 && (((iC4 = c(i36, 5, aVar)) >= 5 && iC4 < 16) || (i36 + 6 <= i38 && (iC5 = c(i36, 6, aVar)) >= 16 && iC5 < 63))) {
                    int i39 = gVar.f22198a;
                    int iC10 = c(i39, 5, aVar);
                    if (iC10 == 15) {
                        hVar4 = new h(i39 + 5, '$');
                    } else {
                        if (iC10 < 5 || iC10 >= 15) {
                            int iC11 = c(i39, 6, aVar);
                            if (iC11 < 32 || iC11 >= 58) {
                                switch (iC11) {
                                    case 58:
                                        c10 = '*';
                                        break;
                                    case 59:
                                        c10 = StringUtil.COMMA;
                                        break;
                                    case 60:
                                        c10 = Soundex.SILENT_MARKER;
                                        break;
                                    case 61:
                                        c10 = '.';
                                        break;
                                    case 62:
                                        c10 = '/';
                                        break;
                                    default:
                                        throw new IllegalStateException(B.b(iC11, "Decoding invalid alphanumeric value: "));
                                }
                                hVar3 = new h(i39 + 6, c10);
                            } else {
                                hVar3 = new h(i39 + 6, (char) (iC11 + 33));
                            }
                        } else {
                            hVar3 = new h(i39 + 5, (char) (iC10 + 43));
                        }
                        hVar4 = hVar3;
                    }
                    int i40 = hVar4.f3874b;
                    gVar.f22198a = i40;
                    char c12 = hVar4.c;
                    if (c12 == '$') {
                        c0171f = new C0171f((Object) new i(i40, sb2.toString()), true, 6);
                    } else {
                        sb2.append(c12);
                    }
                } else {
                    int i41 = gVar.f22198a;
                    int i42 = i41 + 3;
                    if (i42 <= aVar.f37400b) {
                        while (true) {
                            if (i41 >= i42) {
                                gVar.f22198a += 3;
                                gVar.f22199b = CurrentParsingState$State.NUMERIC;
                            } else if (!aVar.b(i41)) {
                                i41++;
                            } else if (d(gVar.f22198a)) {
                                i14 = gVar.f22198a;
                                if (i14 + 5 < i38) {
                                    gVar.f22198a = i14 + 5;
                                } else {
                                    gVar.f22198a = i38;
                                }
                                gVar.f22199b = CurrentParsingState$State.ISO_IEC_646;
                            }
                        }
                    } else if (d(gVar.f22198a)) {
                        i14 = gVar.f22198a;
                        if (i14 + 5 < i38) {
                            gVar.f22198a = i14 + 5;
                        } else {
                            gVar.f22198a = i38;
                        }
                        gVar.f22199b = CurrentParsingState$State.ISO_IEC_646;
                    }
                    c0171f = new C0171f(6);
                }
            }
            z12 = c0171f.f600b;
            z10 = true;
            i13 = gVar.f22198a;
            if (i15 != i13) {
                z13 = z10;
            } else {
                z13 = false;
            }
            if (!z13) {
            }
            i iVar2 = (i) c0171f.c;
            if (iVar2 == null) {
            }
        } while (!z12);
        i iVar3 = (i) c0171f.c;
        if (iVar3 == null) {
        }
    }

    public final boolean d(int i3) {
        int i10;
        int i11 = i3 + 1;
        p208q5.a aVar = this.f22208a;
        if (i11 > aVar.f37400b) {
            return false;
        }
        for (int i12 = 0; i12 < 5 && (i10 = i12 + i3) < aVar.f37400b; i12++) {
            if (i12 == 2) {
                if (!aVar.b(i3 + 2)) {
                    return false;
                }
            } else if (aVar.b(i10)) {
                return false;
            }
        }
        return true;
    }
}
