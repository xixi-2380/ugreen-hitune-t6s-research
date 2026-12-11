package com.google.zxing.qrcode.decoder;

import C4.w;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f22233a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    public static void a(w wVar, StringBuilder sb2, int i3, boolean z10) throws FormatException {
        while (i3 > 1) {
            if (wVar.a() < 11) {
                throw FormatException.getFormatInstance();
            }
            int iD = wVar.d(11);
            sb2.append(f(iD / 45));
            sb2.append(f(iD % 45));
            i3 -= 2;
        }
        if (i3 == 1) {
            if (wVar.a() < 6) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(f(wVar.d(6)));
        }
        if (z10) {
            for (int length = sb2.length(); length < sb2.length(); length++) {
                if (sb2.charAt(length) == '%') {
                    if (length < sb2.length() - 1) {
                        int i10 = length + 1;
                        if (sb2.charAt(i10) == '%') {
                            sb2.deleteCharAt(i10);
                        } else {
                            sb2.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb2.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0147  */
    /* JADX WARN: Code duplicated, block: B:121:0x0153 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x0157  */
    /* JADX WARN: Code duplicated, block: B:125:0x015b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0160  */
    /* JADX WARN: Code duplicated, block: B:129:0x0164 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x016f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0178  */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:140:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x018e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0196  */
    /* JADX WARN: Code duplicated, block: B:155:0x0199  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00be  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1 A[PHI: r17
  0x00f1: PHI (r17v2 int) = (r17v1 int), (r17v1 int), (r17v4 int), (r17v1 int) binds: [B:68:0x00d5, B:74:0x00e1, B:81:0x00ef, B:80:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:93:0x0109 A[PHI: r28
  0x0109: PHI (r28v6 boolean) = (r28v5 boolean), (r28v5 boolean), (r28v5 boolean), (r28v7 boolean), (r28v7 boolean), (r28v7 boolean) binds: [B:95:0x010f, B:97:0x0113, B:99:0x0117, B:86:0x00fb, B:88:0x00ff, B:90:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x010b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    public static void b(w wVar, StringBuilder sb2, int i3, CharacterSetECI characterSetECI, ArrayList arrayList, Map map) throws FormatException {
        Charset charset;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z13;
        boolean z14;
        boolean z15;
        Charset charset2;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        byte b10;
        int i17;
        boolean z20;
        boolean z21;
        boolean z22;
        int i18;
        byte b11;
        if (i3 * 8 > wVar.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i3];
        int i19 = 0;
        for (int i20 = 0; i20 < i3; i20++) {
            bArr[i20] = (byte) wVar.d(8);
        }
        if (characterSetECI == null) {
            Charset charset3 = p208q5.f.f37425b;
            if (map != null) {
                DecodeHintType decodeHintType = DecodeHintType.CHARACTER_SET;
                if (map.containsKey(decodeHintType)) {
                    charset = Charset.forName(map.get(decodeHintType).toString());
                } else {
                    z10 = true;
                    if (i3 > 2 || !(((b11 = bArr[0]) == -2 && bArr[1] == -1) || (b11 == -1 && bArr[1] == -2))) {
                        if (charset3 != null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i3 <= 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        int i21 = 0;
                        int i22 = 0;
                        i10 = 0;
                        i11 = 0;
                        i12 = 0;
                        i13 = 0;
                        i14 = 0;
                        i15 = 0;
                        i16 = 0;
                        int i23 = 0;
                        int i24 = 0;
                        z13 = z11;
                        z14 = true;
                        while (i10 < i3 && (z10 || z13 || z14)) {
                            z19 = z10;
                            b10 = bArr[i10];
                            Charset charset4 = charset3;
                            i17 = b10 & 255;
                            if (z14) {
                                if (i11 > 0) {
                                    if ((b10 & 128) != 0) {
                                        i11--;
                                    }
                                    if (!z19) {
                                        z21 = z19;
                                    } else if (i17 > 127 || i17 >= 160) {
                                        if (i17 > 159 && (i17 < 192 || i17 == 215 || i17 == 247)) {
                                            i16++;
                                        }
                                        z21 = z19;
                                    } else {
                                        z21 = false;
                                    }
                                    if (z13) {
                                        z22 = z21;
                                    } else if (i12 > 0) {
                                        z22 = z21;
                                        if (i17 >= 64 || i17 == 127 || i17 > 252) {
                                            z13 = false;
                                        } else {
                                            i12--;
                                        }
                                    } else {
                                        z22 = z21;
                                        if (i17 != 128 || i17 == 160 || i17 > 239) {
                                            z13 = false;
                                        } else if (i17 <= 160 || i17 >= 224) {
                                            if (i17 > 127) {
                                                i12++;
                                                int i25 = i23 + 1;
                                                if (i25 > i21) {
                                                    i21 = i25;
                                                    i23 = i21;
                                                } else {
                                                    i23 = i25;
                                                }
                                            } else {
                                                i23 = 0;
                                            }
                                            i24 = 0;
                                        } else {
                                            i22++;
                                            int i26 = i24 + 1;
                                            if (i26 > i19) {
                                                i19 = i26;
                                                i24 = i19;
                                            } else {
                                                i24 = i26;
                                            }
                                            i23 = 0;
                                        }
                                    }
                                    i10++;
                                    z10 = z22;
                                    charset3 = charset4;
                                } else {
                                    z20 = z14;
                                    if ((b10 & 128) != 0) {
                                        if ((b10 & 64) != 0) {
                                            i18 = i11 + 1;
                                            if ((b10 & 32) == 0) {
                                                i13++;
                                            } else {
                                                i18 = i11 + 2;
                                                if ((b10 & 16) == 0) {
                                                    i14++;
                                                } else {
                                                    i11 += 3;
                                                    if ((b10 & 8) == 0) {
                                                        i15++;
                                                    }
                                                    if (!z19) {
                                                        z21 = z19;
                                                    } else {
                                                        if (i17 > 127) {
                                                        }
                                                        if (i17 > 159) {
                                                            i16++;
                                                        }
                                                        z21 = z19;
                                                    }
                                                    if (z13) {
                                                        z22 = z21;
                                                    } else if (i12 > 0) {
                                                        z22 = z21;
                                                        if (i17 >= 64) {
                                                            z13 = false;
                                                        } else {
                                                            z13 = false;
                                                        }
                                                    } else {
                                                        z22 = z21;
                                                        if (i17 != 128) {
                                                            z13 = false;
                                                        } else {
                                                            z13 = false;
                                                        }
                                                    }
                                                    i10++;
                                                    z10 = z22;
                                                    charset3 = charset4;
                                                }
                                            }
                                            i11 = i18;
                                        }
                                    }
                                }
                                z14 = false;
                                if (!z19) {
                                    z21 = z19;
                                } else {
                                    if (i17 > 127) {
                                    }
                                    if (i17 > 159) {
                                        i16++;
                                    }
                                    z21 = z19;
                                }
                                if (z13) {
                                    z22 = z21;
                                } else if (i12 > 0) {
                                    z22 = z21;
                                    if (i17 >= 64) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                } else {
                                    z22 = z21;
                                    if (i17 != 128) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                }
                                i10++;
                                z10 = z22;
                                charset3 = charset4;
                            } else {
                                z20 = z14;
                            }
                            z14 = z20;
                            if (!z19) {
                                z21 = z19;
                            } else {
                                if (i17 > 127) {
                                }
                                if (i17 > 159) {
                                    i16++;
                                }
                                z21 = z19;
                            }
                            if (z13) {
                                z22 = z21;
                            } else if (i12 > 0) {
                                z22 = z21;
                                if (i17 >= 64) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                            } else {
                                z22 = z21;
                                if (i17 != 128) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                            }
                            i10++;
                            z10 = z22;
                            charset3 = charset4;
                        }
                        z15 = z10;
                        charset2 = charset3;
                        z16 = z14;
                        if (z16 || i11 <= 0) {
                            z17 = z16;
                        } else {
                            z17 = false;
                        }
                        if (z13 || i12 <= 0) {
                            z18 = z13;
                        } else {
                            z18 = false;
                        }
                        if (!z17 && (z12 || i13 + i14 + i15 > 0)) {
                            charset = StandardCharsets.UTF_8;
                        } else if (!z18 && (p208q5.f.f37426d || i19 >= 3 || i21 >= 3)) {
                            charset = charset2;
                        } else if (z15 || !z18) {
                            if (z15) {
                                charset = StandardCharsets.ISO_8859_1;
                            } else if (z18) {
                                charset = charset2;
                            } else if (z17) {
                                charset = StandardCharsets.UTF_8;
                            } else {
                                charset = p208q5.f.f37424a;
                            }
                        } else if (!(i19 == 2 && i22 == 2) && i16 * 10 < i3) {
                            charset = StandardCharsets.ISO_8859_1;
                        } else {
                            charset = charset2;
                        }
                    } else {
                        charset = StandardCharsets.UTF_16;
                    }
                }
            } else {
                z10 = true;
                if (i3 > 2) {
                    if (charset3 != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i3 <= 3) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    int i27 = 0;
                    int i28 = 0;
                    i10 = 0;
                    i11 = 0;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    i15 = 0;
                    i16 = 0;
                    int i29 = 0;
                    int i210 = 0;
                    z13 = z11;
                    z14 = true;
                    while (i10 < i3) {
                        z19 = z10;
                        b10 = bArr[i10];
                        Charset charset5 = charset3;
                        i17 = b10 & 255;
                        if (z14) {
                            if (i11 > 0) {
                                if ((b10 & 128) != 0) {
                                    i11--;
                                }
                                if (!z19) {
                                    z21 = z19;
                                } else {
                                    if (i17 > 127) {
                                    }
                                    if (i17 > 159) {
                                        i16++;
                                    }
                                    z21 = z19;
                                }
                                if (z13) {
                                    z22 = z21;
                                } else if (i12 > 0) {
                                    z22 = z21;
                                    if (i17 >= 64) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                } else {
                                    z22 = z21;
                                    if (i17 != 128) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                }
                                i10++;
                                z10 = z22;
                                charset3 = charset5;
                            } else {
                                z20 = z14;
                                if ((b10 & 128) != 0) {
                                    if ((b10 & 64) != 0) {
                                        i18 = i11 + 1;
                                        if ((b10 & 32) == 0) {
                                            i13++;
                                        } else {
                                            i18 = i11 + 2;
                                            if ((b10 & 16) == 0) {
                                                i14++;
                                            } else {
                                                i11 += 3;
                                                if ((b10 & 8) == 0) {
                                                    i15++;
                                                }
                                                if (!z19) {
                                                    z21 = z19;
                                                } else {
                                                    if (i17 > 127) {
                                                    }
                                                    if (i17 > 159) {
                                                        i16++;
                                                    }
                                                    z21 = z19;
                                                }
                                                if (z13) {
                                                    z22 = z21;
                                                } else if (i12 > 0) {
                                                    z22 = z21;
                                                    if (i17 >= 64) {
                                                        z13 = false;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                } else {
                                                    z22 = z21;
                                                    if (i17 != 128) {
                                                        z13 = false;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                }
                                                i10++;
                                                z10 = z22;
                                                charset3 = charset5;
                                            }
                                        }
                                        i11 = i18;
                                    }
                                }
                            }
                            z14 = false;
                            if (!z19) {
                                z21 = z19;
                            } else {
                                if (i17 > 127) {
                                }
                                if (i17 > 159) {
                                    i16++;
                                }
                                z21 = z19;
                            }
                            if (z13) {
                                z22 = z21;
                            } else if (i12 > 0) {
                                z22 = z21;
                                if (i17 >= 64) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                            } else {
                                z22 = z21;
                                if (i17 != 128) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                            }
                            i10++;
                            z10 = z22;
                            charset3 = charset5;
                        } else {
                            z20 = z14;
                        }
                        z14 = z20;
                        if (!z19) {
                            z21 = z19;
                        } else {
                            if (i17 > 127) {
                            }
                            if (i17 > 159) {
                                i16++;
                            }
                            z21 = z19;
                        }
                        if (z13) {
                            z22 = z21;
                        } else if (i12 > 0) {
                            z22 = z21;
                            if (i17 >= 64) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                        } else {
                            z22 = z21;
                            if (i17 != 128) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                        }
                        i10++;
                        z10 = z22;
                        charset3 = charset5;
                    }
                    z15 = z10;
                    charset2 = charset3;
                    z16 = z14;
                    if (z16) {
                        z17 = z16;
                    } else {
                        z17 = z16;
                    }
                    if (z13) {
                        z18 = z13;
                    } else {
                        z18 = z13;
                    }
                    if (!z17) {
                        if (!z18) {
                            if (z15) {
                                if (z15) {
                                    charset = StandardCharsets.ISO_8859_1;
                                } else if (z18) {
                                    charset = charset2;
                                } else if (z17) {
                                    charset = StandardCharsets.UTF_8;
                                } else {
                                    charset = p208q5.f.f37424a;
                                }
                            } else if (z15) {
                                charset = StandardCharsets.ISO_8859_1;
                            } else if (z18) {
                                charset = charset2;
                            } else if (z17) {
                                charset = StandardCharsets.UTF_8;
                            } else {
                                charset = p208q5.f.f37424a;
                            }
                        } else if (z15) {
                            if (z15) {
                                charset = StandardCharsets.ISO_8859_1;
                            } else if (z18) {
                                charset = charset2;
                            } else if (z17) {
                                charset = StandardCharsets.UTF_8;
                            } else {
                                charset = p208q5.f.f37424a;
                            }
                        } else if (z15) {
                            charset = StandardCharsets.ISO_8859_1;
                        } else if (z18) {
                            charset = charset2;
                        } else if (z17) {
                            charset = StandardCharsets.UTF_8;
                        } else {
                            charset = p208q5.f.f37424a;
                        }
                    } else if (!z18) {
                        if (z15) {
                            if (z15) {
                                charset = StandardCharsets.ISO_8859_1;
                            } else if (z18) {
                                charset = charset2;
                            } else if (z17) {
                                charset = StandardCharsets.UTF_8;
                            } else {
                                charset = p208q5.f.f37424a;
                            }
                        } else if (z15) {
                            charset = StandardCharsets.ISO_8859_1;
                        } else if (z18) {
                            charset = charset2;
                        } else if (z17) {
                            charset = StandardCharsets.UTF_8;
                        } else {
                            charset = p208q5.f.f37424a;
                        }
                    } else if (z15) {
                        if (z15) {
                            charset = StandardCharsets.ISO_8859_1;
                        } else if (z18) {
                            charset = charset2;
                        } else if (z17) {
                            charset = StandardCharsets.UTF_8;
                        } else {
                            charset = p208q5.f.f37424a;
                        }
                    } else if (z15) {
                        charset = StandardCharsets.ISO_8859_1;
                    } else if (z18) {
                        charset = charset2;
                    } else if (z17) {
                        charset = StandardCharsets.UTF_8;
                    } else {
                        charset = p208q5.f.f37424a;
                    }
                } else {
                    if (charset3 != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i3 <= 3) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    int i211 = 0;
                    int i212 = 0;
                    i10 = 0;
                    i11 = 0;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    i15 = 0;
                    i16 = 0;
                    int i213 = 0;
                    int i214 = 0;
                    z13 = z11;
                    z14 = true;
                    while (i10 < i3) {
                        z19 = z10;
                        b10 = bArr[i10];
                        Charset charset6 = charset3;
                        i17 = b10 & 255;
                        if (z14) {
                            if (i11 > 0) {
                                if ((b10 & 128) != 0) {
                                    i11--;
                                }
                                if (!z19) {
                                    z21 = z19;
                                } else {
                                    if (i17 > 127) {
                                    }
                                    if (i17 > 159) {
                                        i16++;
                                    }
                                    z21 = z19;
                                }
                                if (z13) {
                                    z22 = z21;
                                } else if (i12 > 0) {
                                    z22 = z21;
                                    if (i17 >= 64) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                } else {
                                    z22 = z21;
                                    if (i17 != 128) {
                                        z13 = false;
                                    } else {
                                        z13 = false;
                                    }
                                }
                                i10++;
                                z10 = z22;
                                charset3 = charset6;
                            } else {
                                z20 = z14;
                                if ((b10 & 128) != 0) {
                                    if ((b10 & 64) != 0) {
                                        i18 = i11 + 1;
                                        if ((b10 & 32) == 0) {
                                            i13++;
                                        } else {
                                            i18 = i11 + 2;
                                            if ((b10 & 16) == 0) {
                                                i14++;
                                            } else {
                                                i11 += 3;
                                                if ((b10 & 8) == 0) {
                                                    i15++;
                                                }
                                                if (!z19) {
                                                    z21 = z19;
                                                } else {
                                                    if (i17 > 127) {
                                                    }
                                                    if (i17 > 159) {
                                                        i16++;
                                                    }
                                                    z21 = z19;
                                                }
                                                if (z13) {
                                                    z22 = z21;
                                                } else if (i12 > 0) {
                                                    z22 = z21;
                                                    if (i17 >= 64) {
                                                        z13 = false;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                } else {
                                                    z22 = z21;
                                                    if (i17 != 128) {
                                                        z13 = false;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                }
                                                i10++;
                                                z10 = z22;
                                                charset3 = charset6;
                                            }
                                        }
                                        i11 = i18;
                                    }
                                }
                            }
                            z14 = false;
                            if (!z19) {
                                z21 = z19;
                            } else {
                                if (i17 > 127) {
                                }
                                if (i17 > 159) {
                                    i16++;
                                }
                                z21 = z19;
                            }
                            if (z13) {
                                z22 = z21;
                            } else if (i12 > 0) {
                                z22 = z21;
                                if (i17 >= 64) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                            } else {
                                z22 = z21;
                                if (i17 != 128) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                            }
                            i10++;
                            z10 = z22;
                            charset3 = charset6;
                        } else {
                            z20 = z14;
                        }
                        z14 = z20;
                        if (!z19) {
                            z21 = z19;
                        } else {
                            if (i17 > 127) {
                            }
                            if (i17 > 159) {
                                i16++;
                            }
                            z21 = z19;
                        }
                        if (z13) {
                            z22 = z21;
                        } else if (i12 > 0) {
                            z22 = z21;
                            if (i17 >= 64) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                        } else {
                            z22 = z21;
                            if (i17 != 128) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                        }
                        i10++;
                        z10 = z22;
                        charset3 = charset6;
                    }
                    z15 = z10;
                    charset2 = charset3;
                    z16 = z14;
                    if (z16) {
                        z17 = z16;
                    } else {
                        z17 = z16;
                    }
                    if (z13) {
                        z18 = z13;
                    } else {
                        z18 = z13;
                    }
                    if (!z17) {
                        if (!z18) {
                            if (z15) {
                                if (z15) {
                                    charset = StandardCharsets.ISO_8859_1;
                                } else if (z18) {
                                    charset = charset2;
                                } else if (z17) {
                                    charset = StandardCharsets.UTF_8;
                                } else {
                                    charset = p208q5.f.f37424a;
                                }
                            } else if (z15) {
                                charset = StandardCharsets.ISO_8859_1;
                            } else if (z18) {
                                charset = charset2;
                            } else if (z17) {
                                charset = StandardCharsets.UTF_8;
                            } else {
                                charset = p208q5.f.f37424a;
                            }
                        } else if (z15) {
                            if (z15) {
                                charset = StandardCharsets.ISO_8859_1;
                            } else if (z18) {
                                charset = charset2;
                            } else if (z17) {
                                charset = StandardCharsets.UTF_8;
                            } else {
                                charset = p208q5.f.f37424a;
                            }
                        } else if (z15) {
                            charset = StandardCharsets.ISO_8859_1;
                        } else if (z18) {
                            charset = charset2;
                        } else if (z17) {
                            charset = StandardCharsets.UTF_8;
                        } else {
                            charset = p208q5.f.f37424a;
                        }
                    } else if (!z18) {
                        if (z15) {
                            if (z15) {
                                charset = StandardCharsets.ISO_8859_1;
                            } else if (z18) {
                                charset = charset2;
                            } else if (z17) {
                                charset = StandardCharsets.UTF_8;
                            } else {
                                charset = p208q5.f.f37424a;
                            }
                        } else if (z15) {
                            charset = StandardCharsets.ISO_8859_1;
                        } else if (z18) {
                            charset = charset2;
                        } else if (z17) {
                            charset = StandardCharsets.UTF_8;
                        } else {
                            charset = p208q5.f.f37424a;
                        }
                    } else if (z15) {
                        if (z15) {
                            charset = StandardCharsets.ISO_8859_1;
                        } else if (z18) {
                            charset = charset2;
                        } else if (z17) {
                            charset = StandardCharsets.UTF_8;
                        } else {
                            charset = p208q5.f.f37424a;
                        }
                    } else if (z15) {
                        charset = StandardCharsets.ISO_8859_1;
                    } else if (z18) {
                        charset = charset2;
                    } else if (z17) {
                        charset = StandardCharsets.UTF_8;
                    } else {
                        charset = p208q5.f.f37424a;
                    }
                }
            }
        } else {
            charset = characterSetECI.getCharset();
        }
        sb2.append(new String(bArr, charset));
        arrayList.add(bArr);
    }

    public static void c(w wVar, StringBuilder sb2, int i3) throws FormatException {
        if (p208q5.f.c == null) {
            throw FormatException.getFormatInstance();
        }
        if (i3 * 13 > wVar.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i3 * 2];
        int i10 = 0;
        while (i3 > 0) {
            int iD = wVar.d(13);
            int i11 = (iD % 96) | ((iD / 96) << 8);
            int i12 = i11 + (i11 < 2560 ? 41377 : 42657);
            bArr[i10] = (byte) ((i12 >> 8) & 255);
            bArr[i10 + 1] = (byte) (i12 & 255);
            i10 += 2;
            i3--;
        }
        sb2.append(new String(bArr, p208q5.f.c));
    }

    public static void d(w wVar, StringBuilder sb2, int i3) throws FormatException {
        if (p208q5.f.f37425b == null) {
            throw FormatException.getFormatInstance();
        }
        if (i3 * 13 > wVar.a()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i3 * 2];
        int i10 = 0;
        while (i3 > 0) {
            int iD = wVar.d(13);
            int i11 = (iD % 192) | ((iD / 192) << 8);
            int i12 = i11 + (i11 < 7936 ? 33088 : 49472);
            bArr[i10] = (byte) (i12 >> 8);
            bArr[i10 + 1] = (byte) i12;
            i10 += 2;
            i3--;
        }
        sb2.append(new String(bArr, p208q5.f.f37425b));
    }

    public static void e(w wVar, StringBuilder sb2, int i3) throws FormatException {
        while (i3 >= 3) {
            if (wVar.a() < 10) {
                throw FormatException.getFormatInstance();
            }
            int iD = wVar.d(10);
            if (iD >= 1000) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(f(iD / 100));
            sb2.append(f((iD / 10) % 10));
            sb2.append(f(iD % 10));
            i3 -= 3;
        }
        if (i3 == 2) {
            if (wVar.a() < 7) {
                throw FormatException.getFormatInstance();
            }
            int iD2 = wVar.d(7);
            if (iD2 >= 100) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(f(iD2 / 10));
            sb2.append(f(iD2 % 10));
            return;
        }
        if (i3 == 1) {
            if (wVar.a() < 4) {
                throw FormatException.getFormatInstance();
            }
            int iD3 = wVar.d(4);
            if (iD3 >= 10) {
                throw FormatException.getFormatInstance();
            }
            sb2.append(f(iD3));
        }
    }

    public static char f(int i3) throws FormatException {
        char[] cArr = f22233a;
        if (i3 < cArr.length) {
            return cArr[i3];
        }
        throw FormatException.getFormatInstance();
    }
}
