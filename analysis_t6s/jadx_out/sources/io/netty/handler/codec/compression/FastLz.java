package io.netty.handler.codec.compression;

import androidx.appcompat.widget.d1;
import com.baidu.mapapi.UIMsg;
import io.netty.handler.codec.http2.Http2CodecUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FastLz {
    static final byte BLOCK_TYPE_COMPRESSED = 1;
    static final byte BLOCK_TYPE_NON_COMPRESSED = 0;
    static final byte BLOCK_WITHOUT_CHECKSUM = 0;
    static final byte BLOCK_WITH_CHECKSUM = 16;
    static final int CHECKSUM_OFFSET = 4;
    private static final int HASH_LOG = 13;
    private static final int HASH_MASK = 8191;
    private static final int HASH_SIZE = 8192;
    static final int LEVEL_1 = 1;
    static final int LEVEL_2 = 2;
    static final int LEVEL_AUTO = 0;
    static final int MAGIC_NUMBER = 4607066;
    static final int MAX_CHUNK_LENGTH = 65535;
    private static final int MAX_COPY = 32;
    private static final int MAX_DISTANCE = 8191;
    private static final int MAX_FARDISTANCE = 73725;
    private static final int MAX_LEN = 264;
    static final int MIN_LENGTH_TO_COMPRESSION = 32;
    private static final int MIN_RECOMENDED_LENGTH_FOR_LEVEL_2 = 65536;
    static final int OPTIONS_OFFSET = 3;

    private FastLz() {
    }

    public static int calculateOutputBufferLength(int i3) {
        return Math.max((int) (((double) i3) * 1.06d), 66);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:102:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:103:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f8 A[LOOP:7: B:104:0x01e7->B:108:0x01f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:111:0x0208  */
    /* JADX WARN: Code duplicated, block: B:114:0x0218  */
    /* JADX WARN: Code duplicated, block: B:116:0x0220 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0222  */
    /* JADX WARN: Code duplicated, block: B:118:0x023f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0251 A[LOOP:4: B:119:0x024f->B:120:0x0251, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x026d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x026f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0297  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a5 A[LOOP:5: B:125:0x02a3->B:126:0x02a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:130:0x02d4 A[LOOP:6: B:130:0x02d4->B:132:0x02d8, LOOP_START, PHI: r10 r13
  0x02d4: PHI (r10v26 int) = (r10v15 int), (r10v27 int) binds: [B:129:0x02d2, B:132:0x02d8] A[DONT_GENERATE, DONT_INLINE]
  0x02d4: PHI (r13v15 int) = (r13v11 int), (r13v16 int) binds: [B:129:0x02d2, B:132:0x02d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:132:0x02d8 A[LOOP:6: B:130:0x02d4->B:132:0x02d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:135:0x0312  */
    /* JADX WARN: Code duplicated, block: B:154:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01fb A[EDGE_INSN: B:165:0x01fb->B:109:0x01fb BREAK  A[LOOP:3: B:74:0x0157->B:78:0x0163], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0130  */
    /* JADX WARN: Code duplicated, block: B:73:0x014f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159  */
    /* JADX WARN: Code duplicated, block: B:78:0x0163 A[LOOP:3: B:74:0x0157->B:78:0x0163, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0167  */
    /* JADX WARN: Code duplicated, block: B:81:0x0177 A[PHI: r15
  0x0177: PHI (r15v11 int) = (r15v0 int), (r15v3 int), (r15v6 int), (r15v9 int) binds: [B:80:0x0175, B:86:0x0197, B:92:0x01b5, B:98:0x01d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x017a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0188 A[PHI: r11
  0x0188: PHI (r11v17 int) = (r11v6 int), (r11v9 int), (r11v12 int), (r11v16 int) binds: [B:83:0x0186, B:89:0x01a6, B:95:0x01c4, B:170:0x0188] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x018b  */
    /* JADX WARN: Code duplicated, block: B:88:0x019a  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c7  */
    public static int compress(byte[] bArr, int i3, int i10, byte[] bArr2, int i11, int i12) {
        int i13;
        long j;
        int i14;
        boolean z10;
        int i15;
        int i16;
        long j2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        byte b10;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        byte b11;
        int i35;
        long j3;
        int i36;
        int i37;
        int i38 = 2;
        boolean z11 = true;
        int i39 = i12 == 0 ? i10 < 65536 ? 1 : 2 : i12;
        int i40 = i10 - 2;
        int i41 = i10 - 12;
        int[] iArr = new int[8192];
        if (i10 < 4) {
            if (i10 == 0) {
                return 0;
            }
            bArr2[i11] = (byte) (i10 - 1);
            int i42 = i10 - 1;
            int i43 = 1;
            for (int i44 = 0; i44 <= i42; i44++) {
                bArr2[i43 + i11] = bArr[i3 + i44];
                i43++;
            }
            return i10 + 1;
        }
        for (int i45 = 0; i45 < 8192; i45++) {
            iArr[i45] = 0;
        }
        byte b12 = 31;
        bArr2[i11] = 31;
        bArr2[i11 + 1] = bArr[i3];
        bArr2[i11 + 2] = bArr[i3 + 1];
        int i46 = 2;
        int i47 = 2;
        int i48 = 3;
        while (i46 < i41) {
            if (i39 == i38) {
                int i49 = i3 + i46;
                b12 = b12;
                int i50 = i49 - 1;
                if (bArr[i49] == bArr[i50] && readU16(bArr, i50) == readU16(bArr, i49 + 1)) {
                    i13 = i46 + 3;
                    i14 = i46 + 2;
                    z10 = z11;
                    j = 1;
                }
                if (!z10) {
                    int i51 = i3 + i13;
                    int iHashFunction = hashFunction(bArr, i51);
                    int i52 = iArr[iHashFunction];
                    j3 = i46 - i52;
                    iArr[iHashFunction] = i46;
                    if (j3 != 0 || (i39 != 1 ? j3 >= 73725 : j3 >= 8191)) {
                        i36 = i48 + 1;
                        i37 = i46 + 1;
                        bArr2[i11 + i48] = bArr[i3 + i46];
                        i47++;
                        if (i47 == 32) {
                            i48 += 2;
                            bArr2[i36 + i11] = b12;
                            b12 = b12;
                            i46 = i37;
                            i38 = 2;
                            z11 = true;
                            i47 = 0;
                        } else {
                            i48 = i36;
                            i46 = i37;
                            i38 = 2;
                            z11 = true;
                        }
                    } else {
                        int i53 = i52 + 1;
                        int i54 = i13 + 1;
                        if (bArr[i3 + i52] == bArr[i51]) {
                            int i55 = i52 + 2;
                            int i56 = i13 + 2;
                            if (bArr[i3 + i53] == bArr[i3 + i54]) {
                                int i57 = i52 + 3;
                                int i58 = i13 + 3;
                                if (bArr[i3 + i55] != bArr[i3 + i56]) {
                                    i36 = i48 + 1;
                                    i37 = i46 + 1;
                                    bArr2[i11 + i48] = bArr[i3 + i46];
                                    i47++;
                                    if (i47 == 32) {
                                        i48 += 2;
                                        bArr2[i36 + i11] = b12;
                                        b12 = b12;
                                        i46 = i37;
                                        i38 = 2;
                                        z11 = true;
                                        i47 = 0;
                                    } else {
                                        i48 = i36;
                                        i46 = i37;
                                        i38 = 2;
                                        z11 = true;
                                    }
                                } else {
                                    if (i39 != 2 || j3 < 8191) {
                                        i14 = i57;
                                        j = j3;
                                    } else {
                                        int i59 = i13 + 4;
                                        byte b13 = bArr[i3 + i58];
                                        int i60 = i52 + 4;
                                        if (b13 == bArr[i3 + i57]) {
                                            i14 = i52 + 5;
                                            if (bArr[i3 + i59] == bArr[i3 + i60]) {
                                                i15 = 5;
                                                j = j3;
                                            }
                                        }
                                        i36 = i48 + 1;
                                        i37 = i46 + 1;
                                        bArr2[i11 + i48] = bArr[i3 + i46];
                                        i47++;
                                        if (i47 == 32) {
                                            i48 += 2;
                                            bArr2[i36 + i11] = b12;
                                            b12 = b12;
                                            i46 = i37;
                                            i38 = 2;
                                            z11 = true;
                                            i47 = 0;
                                        } else {
                                            i48 = i36;
                                            i46 = i37;
                                            i38 = 2;
                                            z11 = true;
                                        }
                                    }
                                    i16 = i15 + i46;
                                    j2 = j - 1;
                                    if (j2 == 0) {
                                        b11 = bArr[(i3 + i16) - 1];
                                        while (i16 < i40) {
                                            i35 = i14 + 1;
                                            if (bArr[i3 + i14] != b11) {
                                                break;
                                            }
                                            i16++;
                                            i14 = i35;
                                        }
                                    } else {
                                        i17 = i14 + 1;
                                        i18 = i16 + 1;
                                        if (bArr[i3 + i14] != bArr[i3 + i16]) {
                                            i16 = i18;
                                        } else {
                                            i19 = i14 + 2;
                                            i20 = i16 + 2;
                                            if (bArr[i3 + i17] != bArr[i3 + i18]) {
                                                i16 = i20;
                                                break;
                                            }
                                            i21 = i14 + 3;
                                            i18 = i16 + 3;
                                            if (bArr[i3 + i19] != bArr[i3 + i20]) {
                                                i16 = i18;
                                            } else {
                                                i22 = i14 + 4;
                                                i20 = i16 + 4;
                                                if (bArr[i3 + i21] != bArr[i3 + i18]) {
                                                    i16 = i20;
                                                    break;
                                                }
                                                i23 = i14 + 5;
                                                i18 = i16 + 5;
                                                if (bArr[i3 + i22] != bArr[i3 + i20]) {
                                                    i16 = i18;
                                                } else {
                                                    i24 = i14 + 6;
                                                    i20 = i16 + 6;
                                                    if (bArr[i3 + i23] != bArr[i3 + i18]) {
                                                        i16 = i20;
                                                        break;
                                                    }
                                                    i25 = i14 + 7;
                                                    i18 = i16 + 7;
                                                    if (bArr[i3 + i24] != bArr[i3 + i20]) {
                                                        i16 = i18;
                                                    } else {
                                                        i26 = i14 + 8;
                                                        b10 = bArr[i3 + i25];
                                                        i27 = i16 + 8;
                                                        if (b10 != bArr[i3 + i18]) {
                                                            i16 = i27;
                                                        } else {
                                                            i16 = i27;
                                                            while (i16 < i40) {
                                                                i28 = i26 + 1;
                                                                i20 = i16 + 1;
                                                                if (bArr[i3 + i26] != bArr[i3 + i16]) {
                                                                    i16 = i20;
                                                                    break;
                                                                }
                                                                i26 = i28;
                                                                i16 = i20;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (i47 != 0) {
                                        bArr2[d1.c(i11, i48, i47, 1)] = (byte) (i47 - 1);
                                    } else {
                                        i48--;
                                    }
                                    int i61 = i16 - 3;
                                    i29 = i61 - i46;
                                    if (i39 != 2) {
                                        if (i29 > 262) {
                                            while (i29 > 262) {
                                                bArr2[i11 + i48] = (byte) ((j2 >>> 8) + 224);
                                                int i62 = i48 + 2;
                                                bArr2[i48 + 1 + i11] = -3;
                                                i48 += 3;
                                                bArr2[i11 + i62] = (byte) (j2 & 255);
                                                i29 -= 262;
                                            }
                                        }
                                        if (i29 < 7) {
                                            int i63 = i48 + 1;
                                            bArr2[i11 + i48] = (byte) (((long) (i29 << 5)) + (j2 >>> 8));
                                            i30 = i48 + 2;
                                            bArr2[i63 + i11] = (byte) (j2 & 255);
                                        } else {
                                            bArr2[i11 + i48] = (byte) ((j2 >>> 8) + 224);
                                            int i64 = i48 + 2;
                                            bArr2[i48 + 1 + i11] = (byte) (i29 - 7);
                                            i30 = i48 + 3;
                                            bArr2[i11 + i64] = (byte) (j2 & 255);
                                        }
                                    } else if (j2 < 8191) {
                                        if (i29 < 7) {
                                            int i65 = i48 + 1;
                                            bArr2[i11 + i48] = (byte) (((long) (i29 << 5)) + (j2 >>> 8));
                                            i30 = i48 + 2;
                                            bArr2[i11 + i65] = (byte) (j2 & 255);
                                        } else {
                                            i33 = i48 + 1;
                                            bArr2[i11 + i48] = (byte) ((j2 >>> 8) + 224);
                                            i34 = i29 - 7;
                                            while (i34 >= 255) {
                                                bArr2[i33 + i11] = -1;
                                                i34 += UIMsg.m_AppUI.V_WM_ADDLISTUPDATE;
                                                i33++;
                                            }
                                            bArr2[i11 + i33] = (byte) i34;
                                            i30 = i33 + 2;
                                            bArr2[i11 + i33 + 1] = (byte) (j2 & 255);
                                        }
                                    } else if (i29 < 7) {
                                        long j9 = j - Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE;
                                        bArr2[i11 + i48] = (byte) ((i29 << 5) + 31);
                                        bArr2[i48 + 1 + i11] = -1;
                                        int i66 = i48 + 3;
                                        bArr2[i48 + 2 + i11] = (byte) (j9 >>> 8);
                                        i30 = i48 + 4;
                                        bArr2[i66 + i11] = (byte) (j9 & 255);
                                    } else {
                                        long j10 = j - Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE;
                                        i31 = i48 + 1;
                                        bArr2[i11 + i48] = -1;
                                        i32 = i29 - 7;
                                        while (i32 >= 255) {
                                            bArr2[i31 + i11] = -1;
                                            i32 += UIMsg.m_AppUI.V_WM_ADDLISTUPDATE;
                                            i31++;
                                        }
                                        bArr2[i11 + i31] = (byte) i32;
                                        bArr2[i31 + 1 + i11] = -1;
                                        bArr2[i31 + 2 + i11] = (byte) (j10 >>> 8);
                                        i30 = i31 + 4;
                                        bArr2[i11 + i31 + 3] = (byte) (j10 & 255);
                                    }
                                    int i67 = i16 - 2;
                                    iArr[hashFunction(bArr, i3 + i61)] = i61;
                                    i46 = i16 - 1;
                                    iArr[hashFunction(bArr, i3 + i67)] = i67;
                                    bArr2[i11 + i30] = b12;
                                    i48 = i30 + 1;
                                    i38 = 2;
                                    z11 = true;
                                    i47 = 0;
                                }
                            } else {
                                i36 = i48 + 1;
                                i37 = i46 + 1;
                                bArr2[i11 + i48] = bArr[i3 + i46];
                                i47++;
                                if (i47 == 32) {
                                    i48 += 2;
                                    bArr2[i36 + i11] = b12;
                                    b12 = b12;
                                    i46 = i37;
                                    i38 = 2;
                                    z11 = true;
                                    i47 = 0;
                                } else {
                                    i48 = i36;
                                    i46 = i37;
                                    i38 = 2;
                                    z11 = true;
                                }
                            }
                        } else {
                            i36 = i48 + 1;
                            i37 = i46 + 1;
                            bArr2[i11 + i48] = bArr[i3 + i46];
                            i47++;
                            if (i47 == 32) {
                                i48 += 2;
                                bArr2[i36 + i11] = b12;
                                b12 = b12;
                                i46 = i37;
                                i38 = 2;
                                z11 = true;
                                i47 = 0;
                            } else {
                                i48 = i36;
                                i46 = i37;
                                i38 = 2;
                                z11 = true;
                            }
                        }
                    }
                }
                i15 = 3;
                i16 = i15 + i46;
                j2 = j - 1;
                if (j2 == 0) {
                    b11 = bArr[(i3 + i16) - 1];
                    while (i16 < i40) {
                        i35 = i14 + 1;
                        if (bArr[i3 + i14] != b11) {
                            break;
                            break;
                        }
                        i16++;
                        i14 = i35;
                    }
                } else {
                    i17 = i14 + 1;
                    i18 = i16 + 1;
                    if (bArr[i3 + i14] != bArr[i3 + i16]) {
                        i16 = i18;
                    } else {
                        i19 = i14 + 2;
                        i20 = i16 + 2;
                        if (bArr[i3 + i17] != bArr[i3 + i18]) {
                            i16 = i20;
                            break;
                        }
                        i21 = i14 + 3;
                        i18 = i16 + 3;
                        if (bArr[i3 + i19] != bArr[i3 + i20]) {
                            i16 = i18;
                        } else {
                            i22 = i14 + 4;
                            i20 = i16 + 4;
                            if (bArr[i3 + i21] != bArr[i3 + i18]) {
                                i16 = i20;
                                break;
                            }
                            i23 = i14 + 5;
                            i18 = i16 + 5;
                            if (bArr[i3 + i22] != bArr[i3 + i20]) {
                                i16 = i18;
                            } else {
                                i24 = i14 + 6;
                                i20 = i16 + 6;
                                if (bArr[i3 + i23] != bArr[i3 + i18]) {
                                    i16 = i20;
                                    break;
                                }
                                i25 = i14 + 7;
                                i18 = i16 + 7;
                                if (bArr[i3 + i24] != bArr[i3 + i20]) {
                                    i16 = i18;
                                } else {
                                    i26 = i14 + 8;
                                    b10 = bArr[i3 + i25];
                                    i27 = i16 + 8;
                                    if (b10 != bArr[i3 + i18]) {
                                        i16 = i27;
                                    } else {
                                        i16 = i27;
                                        while (i16 < i40) {
                                            i28 = i26 + 1;
                                            i20 = i16 + 1;
                                            if (bArr[i3 + i26] != bArr[i3 + i16]) {
                                                i16 = i20;
                                                break;
                                            }
                                            i26 = i28;
                                            i16 = i20;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (i47 != 0) {
                    bArr2[d1.c(i11, i48, i47, 1)] = (byte) (i47 - 1);
                } else {
                    i48--;
                }
                int i68 = i16 - 3;
                i29 = i68 - i46;
                if (i39 != 2) {
                    if (i29 > 262) {
                        while (i29 > 262) {
                            bArr2[i11 + i48] = (byte) ((j2 >>> 8) + 224);
                            int i69 = i48 + 2;
                            bArr2[i48 + 1 + i11] = -3;
                            i48 += 3;
                            bArr2[i11 + i69] = (byte) (j2 & 255);
                            i29 -= 262;
                        }
                    }
                    if (i29 < 7) {
                        int i610 = i48 + 1;
                        bArr2[i11 + i48] = (byte) (((long) (i29 << 5)) + (j2 >>> 8));
                        i30 = i48 + 2;
                        bArr2[i610 + i11] = (byte) (j2 & 255);
                    } else {
                        bArr2[i11 + i48] = (byte) ((j2 >>> 8) + 224);
                        int i611 = i48 + 2;
                        bArr2[i48 + 1 + i11] = (byte) (i29 - 7);
                        i30 = i48 + 3;
                        bArr2[i11 + i611] = (byte) (j2 & 255);
                    }
                } else if (j2 < 8191) {
                    if (i29 < 7) {
                        int i612 = i48 + 1;
                        bArr2[i11 + i48] = (byte) (((long) (i29 << 5)) + (j2 >>> 8));
                        i30 = i48 + 2;
                        bArr2[i11 + i612] = (byte) (j2 & 255);
                    } else {
                        i33 = i48 + 1;
                        bArr2[i11 + i48] = (byte) ((j2 >>> 8) + 224);
                        i34 = i29 - 7;
                        while (i34 >= 255) {
                            bArr2[i33 + i11] = -1;
                            i34 += UIMsg.m_AppUI.V_WM_ADDLISTUPDATE;
                            i33++;
                        }
                        bArr2[i11 + i33] = (byte) i34;
                        i30 = i33 + 2;
                        bArr2[i11 + i33 + 1] = (byte) (j2 & 255);
                    }
                } else if (i29 < 7) {
                    long j11 = j - Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE;
                    bArr2[i11 + i48] = (byte) ((i29 << 5) + 31);
                    bArr2[i48 + 1 + i11] = -1;
                    int i613 = i48 + 3;
                    bArr2[i48 + 2 + i11] = (byte) (j11 >>> 8);
                    i30 = i48 + 4;
                    bArr2[i613 + i11] = (byte) (j11 & 255);
                } else {
                    long j12 = j - Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE;
                    i31 = i48 + 1;
                    bArr2[i11 + i48] = -1;
                    i32 = i29 - 7;
                    while (i32 >= 255) {
                        bArr2[i31 + i11] = -1;
                        i32 += UIMsg.m_AppUI.V_WM_ADDLISTUPDATE;
                        i31++;
                    }
                    bArr2[i11 + i31] = (byte) i32;
                    bArr2[i31 + 1 + i11] = -1;
                    bArr2[i31 + 2 + i11] = (byte) (j12 >>> 8);
                    i30 = i31 + 4;
                    bArr2[i11 + i31 + 3] = (byte) (j12 & 255);
                }
                int i614 = i16 - 2;
                iArr[hashFunction(bArr, i3 + i68)] = i68;
                i46 = i16 - 1;
                iArr[hashFunction(bArr, i3 + i614)] = i614;
                bArr2[i11 + i30] = b12;
                i48 = i30 + 1;
                i38 = 2;
                z11 = true;
                i47 = 0;
            } else {
                b12 = b12;
            }
            i13 = i46;
            j = 0;
            i14 = 0;
            z10 = false;
            if (!z10) {
                int i510 = i3 + i13;
                int iHashFunction2 = hashFunction(bArr, i510);
                int i511 = iArr[iHashFunction2];
                j3 = i46 - i511;
                iArr[iHashFunction2] = i46;
                if (j3 != 0) {
                    i36 = i48 + 1;
                    i37 = i46 + 1;
                    bArr2[i11 + i48] = bArr[i3 + i46];
                    i47++;
                    if (i47 == 32) {
                        i48 += 2;
                        bArr2[i36 + i11] = b12;
                        b12 = b12;
                        i46 = i37;
                        i38 = 2;
                        z11 = true;
                        i47 = 0;
                    } else {
                        i48 = i36;
                        i46 = i37;
                        i38 = 2;
                        z11 = true;
                    }
                } else {
                    i36 = i48 + 1;
                    i37 = i46 + 1;
                    bArr2[i11 + i48] = bArr[i3 + i46];
                    i47++;
                    if (i47 == 32) {
                        i48 += 2;
                        bArr2[i36 + i11] = b12;
                        b12 = b12;
                        i46 = i37;
                        i38 = 2;
                        z11 = true;
                        i47 = 0;
                    } else {
                        i48 = i36;
                        i46 = i37;
                        i38 = 2;
                        z11 = true;
                    }
                }
            }
            i15 = 3;
            i16 = i15 + i46;
            j2 = j - 1;
            if (j2 == 0) {
                b11 = bArr[(i3 + i16) - 1];
                while (i16 < i40) {
                    i35 = i14 + 1;
                    if (bArr[i3 + i14] != b11) {
                        break;
                        break;
                    }
                    i16++;
                    i14 = i35;
                }
            } else {
                i17 = i14 + 1;
                i18 = i16 + 1;
                if (bArr[i3 + i14] != bArr[i3 + i16]) {
                    i16 = i18;
                } else {
                    i19 = i14 + 2;
                    i20 = i16 + 2;
                    if (bArr[i3 + i17] != bArr[i3 + i18]) {
                        i16 = i20;
                        break;
                    }
                    i21 = i14 + 3;
                    i18 = i16 + 3;
                    if (bArr[i3 + i19] != bArr[i3 + i20]) {
                        i16 = i18;
                    } else {
                        i22 = i14 + 4;
                        i20 = i16 + 4;
                        if (bArr[i3 + i21] != bArr[i3 + i18]) {
                            i16 = i20;
                            break;
                        }
                        i23 = i14 + 5;
                        i18 = i16 + 5;
                        if (bArr[i3 + i22] != bArr[i3 + i20]) {
                            i16 = i18;
                        } else {
                            i24 = i14 + 6;
                            i20 = i16 + 6;
                            if (bArr[i3 + i23] != bArr[i3 + i18]) {
                                i16 = i20;
                                break;
                            }
                            i25 = i14 + 7;
                            i18 = i16 + 7;
                            if (bArr[i3 + i24] != bArr[i3 + i20]) {
                                i16 = i18;
                            } else {
                                i26 = i14 + 8;
                                b10 = bArr[i3 + i25];
                                i27 = i16 + 8;
                                if (b10 != bArr[i3 + i18]) {
                                    i16 = i27;
                                } else {
                                    i16 = i27;
                                    while (i16 < i40) {
                                        i28 = i26 + 1;
                                        i20 = i16 + 1;
                                        if (bArr[i3 + i26] != bArr[i3 + i16]) {
                                            i16 = i20;
                                            break;
                                        }
                                        i26 = i28;
                                        i16 = i20;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (i47 != 0) {
                bArr2[d1.c(i11, i48, i47, 1)] = (byte) (i47 - 1);
            } else {
                i48--;
            }
            int i615 = i16 - 3;
            i29 = i615 - i46;
            if (i39 != 2) {
                if (i29 > 262) {
                    while (i29 > 262) {
                        bArr2[i11 + i48] = (byte) ((j2 >>> 8) + 224);
                        int i616 = i48 + 2;
                        bArr2[i48 + 1 + i11] = -3;
                        i48 += 3;
                        bArr2[i11 + i616] = (byte) (j2 & 255);
                        i29 -= 262;
                    }
                }
                if (i29 < 7) {
                    int i617 = i48 + 1;
                    bArr2[i11 + i48] = (byte) (((long) (i29 << 5)) + (j2 >>> 8));
                    i30 = i48 + 2;
                    bArr2[i617 + i11] = (byte) (j2 & 255);
                } else {
                    bArr2[i11 + i48] = (byte) ((j2 >>> 8) + 224);
                    int i618 = i48 + 2;
                    bArr2[i48 + 1 + i11] = (byte) (i29 - 7);
                    i30 = i48 + 3;
                    bArr2[i11 + i618] = (byte) (j2 & 255);
                }
            } else if (j2 < 8191) {
                if (i29 < 7) {
                    int i619 = i48 + 1;
                    bArr2[i11 + i48] = (byte) (((long) (i29 << 5)) + (j2 >>> 8));
                    i30 = i48 + 2;
                    bArr2[i11 + i619] = (byte) (j2 & 255);
                } else {
                    i33 = i48 + 1;
                    bArr2[i11 + i48] = (byte) ((j2 >>> 8) + 224);
                    i34 = i29 - 7;
                    while (i34 >= 255) {
                        bArr2[i33 + i11] = -1;
                        i34 += UIMsg.m_AppUI.V_WM_ADDLISTUPDATE;
                        i33++;
                    }
                    bArr2[i11 + i33] = (byte) i34;
                    i30 = i33 + 2;
                    bArr2[i11 + i33 + 1] = (byte) (j2 & 255);
                }
            } else if (i29 < 7) {
                long j13 = j - Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE;
                bArr2[i11 + i48] = (byte) ((i29 << 5) + 31);
                bArr2[i48 + 1 + i11] = -1;
                int i6110 = i48 + 3;
                bArr2[i48 + 2 + i11] = (byte) (j13 >>> 8);
                i30 = i48 + 4;
                bArr2[i6110 + i11] = (byte) (j13 & 255);
            } else {
                long j14 = j - Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE;
                i31 = i48 + 1;
                bArr2[i11 + i48] = -1;
                i32 = i29 - 7;
                while (i32 >= 255) {
                    bArr2[i31 + i11] = -1;
                    i32 += UIMsg.m_AppUI.V_WM_ADDLISTUPDATE;
                    i31++;
                }
                bArr2[i11 + i31] = (byte) i32;
                bArr2[i31 + 1 + i11] = -1;
                bArr2[i31 + 2 + i11] = (byte) (j14 >>> 8);
                i30 = i31 + 4;
                bArr2[i11 + i31 + 3] = (byte) (j14 & 255);
            }
            int i6111 = i16 - 2;
            iArr[hashFunction(bArr, i3 + i615)] = i615;
            i46 = i16 - 1;
            iArr[hashFunction(bArr, i3 + i6111)] = i6111;
            bArr2[i11 + i30] = b12;
            i48 = i30 + 1;
            i38 = 2;
            z11 = true;
            i47 = 0;
        }
        byte b14 = b12;
        int i70 = i10 - 1;
        while (i46 <= i70) {
            int i71 = i48 + 1;
            i46++;
            bArr2[i11 + i48] = bArr[i3 + i46];
            i47++;
            if (i47 == 32) {
                i48 += 2;
                bArr2[i71 + i11] = b14;
                i47 = 0;
            } else {
                i48 = i71;
            }
        }
        if (i47 != 0) {
            bArr2[d1.c(i11, i48, i47, 1)] = (byte) (i47 - 1);
        } else {
            i48--;
        }
        if (i39 == 2) {
            bArr2[i11] = (byte) (bArr2[i11] | 32);
        }
        return i48;
    }

    public static int decompress(byte[] bArr, int i3, int i10, byte[] bArr2, int i11, int i12) {
        boolean z10;
        byte b10;
        int i13;
        int i14;
        int i15;
        char c = 5;
        boolean z11 = true;
        int i16 = (bArr[i3] >> 5) + 1;
        if (i16 != 1 && i16 != 2) {
            throw new DecompressionException(String.format("invalid level: %d (expected: %d or %d)", Integer.valueOf(i16), 1, 2));
        }
        long j = bArr[i3] & 31;
        int i17 = 1;
        boolean z12 = true;
        int i18 = 0;
        while (true) {
            long j2 = j >> c;
            long j3 = (31 & j) << 8;
            if (j >= 32) {
                long j9 = j2 - 1;
                long j10 = i18;
                int i19 = i18;
                int i20 = (int) (j10 - j3);
                if (j9 != 6) {
                    b10 = 255;
                } else if (i16 == 1) {
                    b10 = 255;
                    j9 += (long) (bArr[i3 + i17] & 255);
                    i17++;
                } else {
                    b10 = 255;
                    do {
                        i15 = bArr[i3 + i17] & 255;
                        j9 += (long) i15;
                        i17++;
                    } while (i15 == 255);
                }
                if (i16 == 1) {
                    i13 = i17 + 1;
                    i14 = i20 - (bArr[i3 + i17] & b10);
                } else {
                    i13 = i17 + 1;
                    int i21 = bArr[i3 + i17] & b10;
                    i14 = i20 - i21;
                    if (i21 == b10 && j3 == 7936) {
                        long j11 = (bArr[i3 + i13] & b10) << 8;
                        i13 = i17 + 3;
                        i14 = (int) ((j10 - (j11 + ((long) (bArr[i3 + (i17 + 2)] & b10)))) - 8191);
                    }
                }
                if (j10 + j9 + 3 > i12 || i14 - 1 < 0) {
                    return 0;
                }
                if (i13 < i10) {
                    j = bArr[i3 + i13] & 255;
                    i13++;
                } else {
                    z12 = false;
                }
                if (i14 == i19) {
                    z10 = true;
                    byte b11 = bArr2[(i11 + i14) - 1];
                    bArr2[i11 + i19] = b11;
                    bArr2[i11 + i19 + 1] = b11;
                    i18 = i19 + 3;
                    bArr2[i11 + i19 + 2] = b11;
                    while (j9 != 0) {
                        bArr2[i11 + i18] = b11;
                        j9--;
                        i18++;
                    }
                    i17 = i13;
                } else {
                    z10 = true;
                    bArr2[i11 + i19] = bArr2[i11 + (i14 - 1)];
                    int i22 = i14 + 1;
                    bArr2[i11 + i19 + 1] = bArr2[i11 + i14];
                    int i23 = i19 + 3;
                    int i24 = i14 + 2;
                    bArr2[i11 + i19 + 2] = bArr2[i11 + i22];
                    while (j9 != 0) {
                        bArr2[i11 + i23] = bArr2[i11 + i24];
                        j9--;
                        i23++;
                        i24++;
                    }
                    i17 = i13;
                    i18 = i23;
                }
            } else {
                z10 = z11;
                int i25 = i18;
                long j12 = j + 1;
                if (((long) i25) + j12 > i12 || ((long) i17) + j12 > i10) {
                    return 0;
                }
                i18 = i25 + 1;
                int i26 = i11 + i25;
                int i27 = i17 + 1;
                bArr2[i26] = bArr[i3 + i17];
                while (j != 0) {
                    bArr2[i11 + i18] = bArr[i3 + i27];
                    j--;
                    i18++;
                    i27++;
                }
                boolean z13 = i27 < i10 ? z10 : false;
                if (z13) {
                    z12 = z13;
                    i17 = i27 + 1;
                    j = bArr[i3 + i27] & 255;
                } else {
                    z12 = z13;
                    i17 = i27;
                }
            }
            if (!z12) {
                return i18;
            }
            z11 = z10;
            c = 5;
        }
    }

    private static int hashFunction(byte[] bArr, int i3) {
        int u16 = readU16(bArr, i3);
        return ((readU16(bArr, i3 + 1) ^ (u16 >> 3)) ^ u16) & 8191;
    }

    private static int readU16(byte[] bArr, int i3) {
        int i10 = i3 + 1;
        if (i10 >= bArr.length) {
            return bArr[i3] & 255;
        }
        return (bArr[i3] & 255) | ((bArr[i10] & 255) << 8);
    }
}
