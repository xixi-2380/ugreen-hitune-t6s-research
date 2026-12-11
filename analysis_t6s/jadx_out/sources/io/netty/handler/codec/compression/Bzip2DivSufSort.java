package io.netty.handler.codec.compression;

import com.realsil.sdk.dfu.DfuException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class Bzip2DivSufSort {
    private static final int BUCKET_A_SIZE = 256;
    private static final int BUCKET_B_SIZE = 65536;
    private static final int INSERTIONSORT_THRESHOLD = 8;
    private static final int[] LOG_2_TABLE = {-1, 0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7};
    private static final int SS_BLOCKSIZE = 1024;
    private static final int STACK_SIZE = 64;
    private final int[] SA;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final byte[] f32643T;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f32644n;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class PartitionResult {
        final int first;
        final int last;

        public PartitionResult(int i3, int i10) {
            this.first = i3;
            this.last = i10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class StackEntry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f32645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f32646b;
        final int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f32647d;

        public StackEntry(int i3, int i10, int i11, int i12) {
            this.f32645a = i3;
            this.f32646b = i10;
            this.c = i11;
            this.f32647d = i12;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class TRBudget {
        int budget;
        int chance;

        public TRBudget(int i3, int i10) {
            this.budget = i3;
            this.chance = i10;
        }

        public boolean update(int i3, int i10) {
            int i11 = this.budget - i10;
            this.budget = i11;
            if (i11 <= 0) {
                int i12 = this.chance - 1;
                this.chance = i12;
                if (i12 == 0) {
                    return false;
                }
                this.budget = i11 + i3;
            }
            return true;
        }
    }

    public Bzip2DivSufSort(byte[] bArr, int[] iArr, int i3) {
        this.f32643T = bArr;
        this.SA = iArr;
        this.f32644n = i3;
    }

    private static int BUCKET_B(int i3, int i10) {
        return i3 | (i10 << 8);
    }

    private static int BUCKET_BSTAR(int i3, int i10) {
        return (i3 << 8) | i10;
    }

    private int constructBWT(int[] iArr, int[] iArr2) {
        byte[] bArr = this.f32643T;
        int[] iArr3 = this.SA;
        int i3 = this.f32644n;
        int i10 = 254;
        int i11 = 0;
        int i12 = 0;
        while (i10 >= 0) {
            int i13 = i10 + 1;
            int i14 = iArr2[BUCKET_BSTAR(i10, i13)];
            int i15 = -1;
            int i16 = 0;
            for (int i17 = iArr[i13]; i14 <= i17; i17--) {
                int i18 = iArr3[i17];
                if (i18 >= 0) {
                    int i19 = i18 - 1;
                    if (i19 < 0) {
                        i19 = i3 - 1;
                    }
                    int i20 = bArr[i19] & 255;
                    if (i20 <= i10) {
                        iArr3[i17] = ~i18;
                        if (i19 > 0 && (bArr[i19 - 1] & 255) > i20) {
                            i19 = ~i19;
                        }
                        if (i15 == i20) {
                            i16--;
                            iArr3[i16] = i19;
                        } else {
                            if (i15 >= 0) {
                                iArr2[BUCKET_B(i15, i10)] = i16;
                            }
                            i16 = iArr2[BUCKET_B(i20, i10)] - 1;
                            iArr3[i16] = i19;
                            i15 = i20;
                        }
                    }
                } else {
                    iArr3[i17] = ~i18;
                }
            }
            i10--;
            i11 = i16;
            i12 = i15;
        }
        int i21 = -1;
        for (int i22 = 0; i22 < i3; i22++) {
            int i23 = iArr3[i22];
            if (i23 >= 0) {
                int i24 = i23 - 1;
                if (i24 < 0) {
                    i24 = i3 - 1;
                }
                int i25 = bArr[i24] & 255;
                if (i25 >= (bArr[i24 + 1] & 255)) {
                    if (i24 > 0 && (bArr[i24 - 1] & 255) < i25) {
                        i24 = ~i24;
                    }
                    if (i25 == i12) {
                        i11++;
                        iArr3[i11] = i24;
                    } else {
                        if (i12 != -1) {
                            iArr[i12] = i11;
                        }
                        i11 = iArr[i25] + 1;
                        iArr3[i11] = i24;
                        i12 = i25;
                    }
                }
            } else {
                i23 = ~i23;
            }
            if (i23 == 0) {
                iArr3[i22] = bArr[i3 - 1];
                i21 = i22;
            } else {
                iArr3[i22] = bArr[i23 - 1];
            }
        }
        return i21;
    }

    private static int getIDX(int i3) {
        return i3 >= 0 ? i3 : ~i3;
    }

    private void lsIntroSort(int i3, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        this = this;
        int[] iArr = this.SA;
        StackEntry[] stackEntryArr = new StackEntry[64];
        int iTrLog = trLog(i13 - i12);
        int i18 = i12;
        int i19 = i13;
        int i20 = 0;
        int iTrGetC = 0;
        while (true) {
            int i21 = i19 - i18;
            int i22 = 1;
            if (i21 <= 8) {
                if (1 < i21) {
                    this.trInsertionSort(i3, i10, i11, i18, i19);
                    this.lsUpdateGroup(i3, i18, i19);
                } else if (i21 == 1) {
                    iArr[i18] = -1;
                }
                if (i20 == 0) {
                    return;
                }
                i20--;
                StackEntry stackEntry = stackEntryArr[i20];
                i18 = stackEntry.f32645a;
                i19 = stackEntry.f32646b;
                iTrLog = stackEntry.c;
            } else {
                int i23 = i19;
                int i24 = iTrLog - 1;
                if (iTrLog == 0) {
                    this.trHeapSort(i3, i10, i11, i18, i21);
                    int i25 = i23 - 1;
                    while (i18 < i25) {
                        iTrGetC = this.trGetC(i3, i10, i11, iArr[i25]);
                        i25--;
                        while (i18 <= i25 && this.trGetC(i3, i10, i11, iArr[i25]) == iTrGetC) {
                            iArr[i25] = ~iArr[i25];
                            i25--;
                        }
                    }
                    this.lsUpdateGroup(i3, i18, i23);
                    if (i20 == 0) {
                        return;
                    }
                    i20--;
                    StackEntry stackEntry2 = stackEntryArr[i20];
                    int i26 = stackEntry2.f32645a;
                    int i27 = stackEntry2.f32646b;
                    iTrLog = stackEntry2.c;
                    i18 = i26;
                    i19 = i27;
                } else {
                    i19 = i23;
                    swapElements(iArr, i18, iArr, this.trPivot(i3, i10, i11, i18, i19));
                    int iTrGetC2 = this.trGetC(i3, i10, i11, iArr[i18]);
                    int i28 = i18 + 1;
                    while (i28 < i19) {
                        iTrGetC = this.trGetC(i3, i10, i11, iArr[i28]);
                        if (iTrGetC != iTrGetC2) {
                            break;
                        } else {
                            i28++;
                        }
                    }
                    if (i28 >= i19 || iTrGetC >= iTrGetC2) {
                        i14 = -1;
                        i15 = i28;
                    } else {
                        i14 = -1;
                        i15 = i28;
                        while (true) {
                            i28++;
                            if (i28 >= i19 || (iTrGetC = this.trGetC(i3, i10, i11, iArr[i28])) > iTrGetC2) {
                                break;
                            } else if (iTrGetC == iTrGetC2) {
                                swapElements(iArr, i28, iArr, i15);
                                i15++;
                            }
                        }
                    }
                    int i29 = i19 - 1;
                    while (i28 < i29) {
                        iTrGetC = this.trGetC(i3, i10, i11, iArr[i29]);
                        if (iTrGetC != iTrGetC2) {
                            break;
                        } else {
                            i29--;
                        }
                    }
                    if (i28 < i29 && iTrGetC > iTrGetC2) {
                        int i30 = iTrGetC;
                        i17 = i29;
                        while (true) {
                            i29--;
                            i16 = i22;
                            if (i28 >= i29) {
                                iTrGetC = i30;
                                break;
                            }
                            iTrGetC = this.trGetC(i3, i10, i11, iArr[i29]);
                            if (iTrGetC < iTrGetC2) {
                                break;
                            }
                            if (iTrGetC == iTrGetC2) {
                                swapElements(iArr, i29, iArr, i17);
                                i17--;
                            }
                            i30 = iTrGetC;
                            i22 = i16;
                        }
                    } else {
                        i16 = 1;
                        iTrGetC = iTrGetC;
                        i17 = i29;
                    }
                    while (i28 < i29) {
                        swapElements(iArr, i28, iArr, i29);
                        while (true) {
                            i28++;
                            if (i28 >= i29 || (iTrGetC = this.trGetC(i3, i10, i11, iArr[i28])) > iTrGetC2) {
                                break;
                            } else if (iTrGetC == iTrGetC2) {
                                swapElements(iArr, i28, iArr, i15);
                                i15++;
                            }
                        }
                        while (true) {
                            i29--;
                            if (i28 >= i29 || (iTrGetC = this.trGetC(i3, i10, i11, iArr[i29])) < iTrGetC2) {
                                break;
                            } else if (iTrGetC == iTrGetC2) {
                                swapElements(iArr, i29, iArr, i17);
                                i17--;
                            }
                        }
                    }
                    if (i15 <= i17) {
                        int i31 = i28 - 1;
                        int i32 = i15 - i18;
                        int i33 = i28 - i15;
                        if (i32 > i33) {
                            i32 = i33;
                        }
                        int i34 = i28 - i32;
                        int i35 = i32;
                        int i36 = i18;
                        while (i35 > 0) {
                            swapElements(iArr, i36, iArr, i34);
                            i35--;
                            i36++;
                            i34++;
                        }
                        int i37 = i17 - i31;
                        int i38 = (i19 - i17) - 1;
                        if (i37 <= i38) {
                            i38 = i37;
                        }
                        int i39 = i19 - i38;
                        while (i38 > 0) {
                            swapElements(iArr, i28, iArr, i39);
                            i38--;
                            i28++;
                            i39++;
                        }
                        i19 = i18 + i33;
                        i18 = i19 - i37;
                        int i40 = i19 - 1;
                        for (int i41 = i18; i41 < i19; i41++) {
                            iArr[iArr[i41] + i3] = i40;
                        }
                        if (i18 < i19) {
                            int i42 = i18 - 1;
                            for (int i43 = i19; i43 < i18; i43++) {
                                iArr[iArr[i43] + i3] = i42;
                            }
                        }
                        if (i18 - i19 == i16) {
                            iArr[i19] = i14;
                        }
                        if (i19 - i18 <= i19 - i18) {
                            if (i18 < i19) {
                                stackEntryArr[i20] = new StackEntry(i18, i19, i24, 0);
                                i20++;
                                iTrGetC = iTrGetC;
                                iTrLog = i24;
                            } else {
                                iTrLog = i24;
                            }
                        } else if (i18 < i19) {
                            stackEntryArr[i20] = new StackEntry(i18, i19, i24, 0);
                            i20++;
                            iTrLog = i24;
                        } else {
                            iTrGetC = iTrGetC;
                            iTrLog = i24;
                        }
                    } else {
                        if (i20 == 0) {
                            return;
                        }
                        i20--;
                        StackEntry stackEntry3 = stackEntryArr[i20];
                        i18 = stackEntry3.f32645a;
                        i19 = stackEntry3.f32646b;
                        iTrLog = stackEntry3.c;
                    }
                    this = this;
                }
            }
        }
    }

    private void lsSort(int i3, int i10, int i11) {
        int i12;
        int[] iArr = this.SA;
        int i13 = i11 + i3;
        while (true) {
            int i14 = 0;
            if ((-i10) >= iArr[0]) {
                return;
            }
            int i15 = 0;
            int i16 = 0;
            while (true) {
                int i17 = iArr[i16];
                if (i17 < 0) {
                    i16 -= i17;
                    i15 += i17;
                    i12 = i3;
                } else {
                    if (i15 != 0) {
                        iArr[i16 + i15] = i15;
                        i15 = 0;
                    }
                    int i18 = iArr[i17 + i3] + 1;
                    i12 = i3;
                    lsIntroSort(i12, i13, i3 + i10, i16, i18);
                    i16 = i18;
                }
                if (i16 >= i10) {
                    break;
                } else {
                    i3 = i12;
                }
            }
            if (i15 != 0) {
                iArr[i16 + i15] = i15;
            }
            int i19 = i13 - i12;
            if (i10 < i19) {
                do {
                    int i20 = iArr[i14];
                    if (i20 < 0) {
                        i14 -= i20;
                    } else {
                        int i21 = iArr[i20 + i12] + 1;
                        while (i14 < i21) {
                            iArr[iArr[i14] + i12] = i14;
                            i14++;
                        }
                        i14 = i21;
                    }
                } while (i14 < i10);
                return;
            }
            i13 += i19;
            i3 = i12;
        }
    }

    private void lsUpdateGroup(int i3, int i10, int i11) {
        int i12;
        int[] iArr = this.SA;
        while (i10 < i11) {
            if (iArr[i10] >= 0) {
                int i13 = i10;
                do {
                    iArr[iArr[i13] + i3] = i13;
                    i13++;
                    if (i13 >= i11) {
                        break;
                    }
                } while (iArr[i13] >= 0);
                iArr[i10] = i10 - i13;
                if (i11 <= i13) {
                    return;
                } else {
                    i10 = i13;
                }
            }
            int i14 = i10;
            while (true) {
                iArr[i14] = ~iArr[i14];
                i12 = i14 + 1;
                if (iArr[i12] >= 0) {
                    break;
                } else {
                    i14 = i12;
                }
            }
            do {
                iArr[iArr[i10] + i3] = i12;
                i10++;
            } while (i10 <= i12);
            i10 = i14 + 2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int sortTypeBstar(int[] iArr, int[] iArr2) {
        boolean z10;
        int i3;
        Object[] objArr;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int[] iArr3;
        int i19;
        int i20;
        int i21;
        int i22;
        byte[] bArr = this.f32643T;
        int[] iArr4 = this.SA;
        int i23 = this.f32644n;
        int[] iArr5 = new int[256];
        int i24 = 1;
        while (true) {
            z10 = false;
            i3 = 255;
            if (i24 < i23) {
                int i25 = bArr[i24 - 1];
                int i26 = bArr[i24];
                if (i25 != i26) {
                    if ((i25 & 255) > (i26 & 255)) {
                        objArr = false;
                        break;
                    }
                } else {
                    i24++;
                }
            }
            objArr = true;
            break;
        }
        int i27 = i23 - 1;
        byte b10 = bArr[i27];
        int i28 = b10 & 255;
        byte b11 = bArr[0];
        int i29 = b11 & 255;
        if (i28 >= i29 && (b10 != b11 || objArr != true)) {
            i10 = i23;
            i11 = i27;
            break;
        }
        if (objArr == true) {
            int iBUCKET_B = BUCKET_B(i28, i29);
            iArr2[iBUCKET_B] = iArr2[iBUCKET_B] + 1;
            i10 = i23;
        } else {
            int iBUCKET_BSTAR = BUCKET_BSTAR(i28, i29);
            iArr2[iBUCKET_BSTAR] = iArr2[iBUCKET_BSTAR] + 1;
            i10 = i23 - 1;
            iArr4[i10] = i27;
        }
        i11 = i23 - 2;
        while (i11 >= 0) {
            int i30 = bArr[i11] & 255;
            int i31 = bArr[i11 + 1] & 255;
            if (i30 > i31) {
                break;
            }
            int iBUCKET_B2 = BUCKET_B(i30, i31);
            iArr2[iBUCKET_B2] = iArr2[iBUCKET_B2] + 1;
            i11--;
        }
        while (i11 >= 0) {
            while (true) {
                int i32 = bArr[i11] & 255;
                iArr[i32] = iArr[i32] + 1;
                i22 = i11 - 1;
                if (i22 < 0 || (bArr[i22] & 255) < (bArr[i11] & 255)) {
                    break;
                }
                i11 = i22;
            }
            if (i22 >= 0) {
                int iBUCKET_BSTAR2 = BUCKET_BSTAR(bArr[i22] & 255, bArr[i11] & 255);
                iArr2[iBUCKET_BSTAR2] = iArr2[iBUCKET_BSTAR2] + 1;
                i10--;
                iArr4[i10] = i22;
                i11 -= 2;
                while (i11 >= 0) {
                    int i33 = bArr[i11] & 255;
                    int i34 = bArr[i11 + 1] & 255;
                    if (i33 > i34) {
                        break;
                    }
                    int iBUCKET_B3 = BUCKET_B(i33, i34);
                    iArr2[iBUCKET_B3] = iArr2[iBUCKET_B3] + 1;
                    i11--;
                }
            } else {
                i11 = i22;
            }
        }
        int i35 = i23 - i10;
        if (i35 == 0) {
            for (int i36 = 0; i36 < i23; i36++) {
                iArr4[i36] = i36;
            }
            return 0;
        }
        int i37 = -1;
        int i38 = 0;
        int i39 = 0;
        while (i38 < 256) {
            int i40 = iArr[i38] + i37;
            iArr[i38] = i37 + i39;
            int i41 = i40 + iArr2[BUCKET_B(i38, i38)];
            int i42 = i38 + 1;
            for (int i43 = i42; i43 < 256; i43++) {
                i39 += iArr2[BUCKET_BSTAR(i38, i43)];
                iArr2[(i38 << 8) | i43] = i39;
                i41 += iArr2[BUCKET_B(i38, i43)];
            }
            i38 = i42;
            i37 = i41;
        }
        int i44 = i23 - i35;
        for (int i45 = i35 - 2; i45 >= 0; i45--) {
            int i46 = iArr4[i44 + i45];
            int iBUCKET_BSTAR3 = BUCKET_BSTAR(bArr[i46] & 255, bArr[i46 + 1] & 255);
            int i47 = iArr2[iBUCKET_BSTAR3] - 1;
            iArr2[iBUCKET_BSTAR3] = i47;
            iArr4[i47] = i45;
        }
        int i48 = iArr4[(i44 + i35) - 1];
        int iBUCKET_BSTAR4 = BUCKET_BSTAR(bArr[i48] & 255, bArr[i48 + 1] & 255);
        int i49 = iArr2[iBUCKET_BSTAR4] - 1;
        iArr2[iBUCKET_BSTAR4] = i49;
        int i50 = i35 - 1;
        iArr4[i49] = i50;
        int i51 = i23 - (i35 * 2);
        if (i51 <= 256) {
            i51 = 256;
            i12 = 0;
        } else {
            i12 = i35;
            iArr5 = iArr4;
        }
        int i52 = i35;
        int i53 = 255;
        while (i52 > 0) {
            boolean z11 = z10;
            int i54 = i3;
            while (i53 < i54) {
                int i55 = iArr2[BUCKET_BSTAR(i53, i54)];
                if (1 < i52 - i55) {
                    boolean z12 = iArr4[i55] == i50 ? true : z11;
                    int i56 = i50;
                    i17 = i12;
                    i18 = i44;
                    iArr3 = iArr5;
                    i19 = i55;
                    i20 = i56;
                    i21 = i35;
                    subStringSort(i18, i19, i52, iArr3, i17, i51, 2, z12, i23);
                } else {
                    int i57 = i50;
                    i17 = i12;
                    i18 = i44;
                    iArr3 = iArr5;
                    i19 = i55;
                    i20 = i57;
                    i21 = i35;
                }
                i54--;
                i52 = i19;
                iArr5 = iArr3;
                i35 = i21;
                i53 = i53;
                i44 = i18;
                i12 = i17;
                i50 = i20;
            }
            i53--;
            i35 = i35;
            z10 = z11;
            i3 = 255;
            i44 = i44;
            i12 = i12;
            i50 = i50;
        }
        int i58 = i35;
        int i59 = i50;
        boolean z13 = z10;
        while (i50 >= 0) {
            if (iArr4[i50] >= 0) {
                int i60 = i50;
                while (true) {
                    iArr4[i58 + iArr4[i60]] = i60;
                    i16 = i60 - 1;
                    if (i16 < 0 || iArr4[i16] < 0) {
                        break;
                    }
                    i60 = i16;
                }
                iArr4[i60] = i16 - i50;
                if (i16 <= 0) {
                    break;
                }
                i50 = i16;
            }
            int i61 = i50;
            while (true) {
                int i62 = ~iArr4[i61];
                iArr4[i61] = i62;
                iArr4[i58 + i62] = i50;
                int i63 = i61 - 1;
                i15 = iArr4[i63];
                if (i15 >= 0) {
                    break;
                }
                i61 = i63;
            }
            iArr4[i15 + i58] = i50;
            i50 = i61 - 2;
        }
        trSort(i58, i58, 1);
        int i64 = bArr[i27];
        int i65 = i64 & 255;
        int i66 = bArr[z13 ? 1 : 0];
        if (i65 < (i66 & 255) || (i64 == i66 && objArr == true)) {
            if (objArr == true) {
                i13 = i58;
            } else {
                i13 = i58 - 1;
                iArr4[iArr4[i58 + i13]] = i27;
            }
            i14 = i23 - 2;
            while (i14 >= 0 && (bArr[i14] & 255) <= (bArr[i14 + 1] & 255)) {
                i14--;
            }
        } else {
            i13 = i58;
            i14 = i27;
        }
        while (i14 >= 0) {
            do {
                i14--;
                if (i14 < 0) {
                    break;
                }
            } while ((bArr[i14] & 255) >= (bArr[i14 + 1] & 255));
            if (i14 >= 0) {
                i13--;
                iArr4[iArr4[i58 + i13]] = i14;
                do {
                    i14--;
                    if (i14 < 0) {
                        break;
                    }
                } while ((bArr[i14] & 255) <= (bArr[i14 + 1] & 255));
            }
        }
        int i67 = i59;
        for (int i68 = 255; i68 >= 0; i68--) {
            for (int i69 = 255; i68 < i69; i69--) {
                int i70 = i27 - iArr2[BUCKET_B(i68, i69)];
                iArr2[BUCKET_B(i68, i69)] = i27 + 1;
                int i71 = iArr2[BUCKET_BSTAR(i68, i69)];
                i27 = i70;
                while (i71 <= i67) {
                    iArr4[i27] = iArr4[i67];
                    i27--;
                    i67--;
                }
            }
            int i72 = i27 - iArr2[BUCKET_B(i68, i68)];
            iArr2[BUCKET_B(i68, i68)] = i27 + 1;
            if (i68 < 255) {
                iArr2[BUCKET_BSTAR(i68, i68 + 1)] = i72 + 1;
            }
            i27 = iArr[i68];
        }
        return i58;
    }

    private static void ssBlockSwap(int[] iArr, int i3, int[] iArr2, int i10, int i11) {
        while (i11 > 0) {
            swapElements(iArr, i3, iArr2, i10);
            i11--;
            i3++;
            i10++;
        }
    }

    private int ssCompare(int i3, int i10, int i11) {
        int[] iArr = this.SA;
        byte[] bArr = this.f32643T;
        int i12 = iArr[i3 + 1] + 2;
        int i13 = iArr[i10 + 1] + 2;
        int i14 = iArr[i3] + i11;
        int i15 = i11 + iArr[i10];
        while (i14 < i12 && i15 < i13 && bArr[i14] == bArr[i15]) {
            i14++;
            i15++;
        }
        if (i14 >= i12) {
            return i15 < i13 ? -1 : 0;
        }
        if (i15 < i13) {
            return (bArr[i14] & 255) - (bArr[i15] & 255);
        }
        return 1;
    }

    private int ssCompareLast(int i3, int i10, int i11, int i12, int i13) {
        int i14;
        byte b10;
        int[] iArr = this.SA;
        byte[] bArr = this.f32643T;
        int i15 = iArr[i10] + i12;
        int i16 = i12 + iArr[i11];
        int i17 = iArr[i11 + 1] + 2;
        while (i15 < i13 && i16 < i17 && bArr[i15] == bArr[i16]) {
            i15++;
            i16++;
        }
        if (i15 < i13) {
            if (i16 >= i17) {
                return 1;
            }
            i14 = bArr[i15] & 255;
            b10 = bArr[i16];
        } else {
            if (i16 == i17) {
                return 1;
            }
            int i18 = i15 % i13;
            int i19 = iArr[i3] + 2;
            while (i18 < i19 && i16 < i17 && bArr[i18] == bArr[i16]) {
                i18++;
                i16++;
            }
            if (i18 >= i19) {
                return i16 < i17 ? -1 : 0;
            }
            if (i16 >= i17) {
                return 1;
            }
            i14 = bArr[i18] & 255;
            b10 = bArr[i16];
        }
        return i14 - (b10 & 255);
    }

    private void ssFixdown(int i3, int i10, int i11, int i12, int i13) {
        int[] iArr = this.SA;
        byte[] bArr = this.f32643T;
        int i14 = iArr[i11 + i12];
        int i15 = bArr[iArr[i10 + i14] + i3] & 255;
        while (true) {
            int i16 = i12 * 2;
            int i17 = i16 + 1;
            if (i17 >= i13) {
                break;
            }
            int i18 = i16 + 2;
            int i19 = bArr[iArr[iArr[i11 + i17] + i10] + i3] & 255;
            int i20 = bArr[iArr[iArr[i11 + i18] + i10] + i3] & 255;
            if (i19 < i20) {
                i19 = i20;
            } else {
                i18 = i17;
            }
            if (i19 <= i15) {
                break;
            }
            iArr[i12 + i11] = iArr[i11 + i18];
            i12 = i18;
        }
        iArr[i11 + i12] = i14;
    }

    private void ssHeapSort(int i3, int i10, int i11, int i12) {
        int i13;
        int[] iArr = this.SA;
        byte[] bArr = this.f32643T;
        int i14 = i12 % 2;
        if (i14 == 0) {
            int i15 = i12 - 1;
            int i16 = (i15 / 2) + i11;
            int i17 = i11 + i15;
            if ((bArr[iArr[iArr[i16] + i10] + i3] & 255) < (bArr[iArr[iArr[i17] + i10] + i3] & 255)) {
                swapElements(iArr, i17, iArr, i16);
            }
            i13 = i15;
        } else {
            i13 = i12;
        }
        for (int i18 = (i13 / 2) - 1; i18 >= 0; i18--) {
            ssFixdown(i3, i10, i11, i18, i13);
        }
        if (i14 == 0) {
            swapElements(iArr, i11, iArr, i11 + i13);
            ssFixdown(i3, i10, i11, 0, i13);
        }
        for (int i19 = i13 - 1; i19 > 0; i19--) {
            int i20 = iArr[i11];
            int i21 = i11 + i19;
            iArr[i11] = iArr[i21];
            ssFixdown(i3, i10, i11, 0, i19);
            iArr[i21] = i20;
        }
    }

    private void ssInsertionSort(int i3, int i10, int i11, int i12) {
        int iSsCompare;
        int[] iArr = this.SA;
        for (int i13 = i11 - 2; i10 <= i13; i13--) {
            int i14 = iArr[i13];
            int i15 = i13 + 1;
            do {
                iSsCompare = ssCompare(i3 + i14, iArr[i15] + i3, i12);
                if (iSsCompare <= 0) {
                    break;
                }
                do {
                    iArr[i15 - 1] = iArr[i15];
                    i15++;
                    if (i15 >= i11) {
                        break;
                    }
                } while (iArr[i15] < 0);
            } while (i11 > i15);
            if (iSsCompare == 0) {
                iArr[i15] = ~iArr[i15];
            }
            iArr[i15 - 1] = i14;
        }
    }

    private static int ssLog(int i3) {
        return (65280 & i3) != 0 ? LOG_2_TABLE[(i3 >> 8) & 255] + 8 : LOG_2_TABLE[i3 & 255];
    }

    private int ssMedian3(int i3, int i10, int i11, int i12, int i13) {
        int[] iArr = this.SA;
        byte[] bArr = this.f32643T;
        int i14 = bArr[iArr[iArr[i11] + i10] + i3] & 255;
        int i15 = bArr[iArr[iArr[i12] + i10] + i3] & 255;
        int i16 = bArr[i3 + iArr[i10 + iArr[i13]]] & 255;
        if (i14 <= i15) {
            i12 = i11;
            i11 = i12;
            i15 = i14;
            i14 = i15;
        }
        if (i14 > i16) {
            return i15 > i16 ? i12 : i13;
        }
        return i11;
    }

    private int ssMedian5(int i3, int i10, int i11, int i12, int i13, int i14, int i15) {
        int[] iArr = this.SA;
        byte[] bArr = this.f32643T;
        int i16 = bArr[iArr[iArr[i11] + i10] + i3] & 255;
        int i17 = bArr[iArr[iArr[i12] + i10] + i3] & 255;
        int i18 = bArr[iArr[iArr[i13] + i10] + i3] & 255;
        int i19 = bArr[iArr[iArr[i14] + i10] + i3] & 255;
        int i20 = bArr[i3 + iArr[i10 + iArr[i15]]] & 255;
        if (i17 > i18) {
            i13 = i12;
            i12 = i13;
            i18 = i17;
            i17 = i18;
        }
        if (i19 > i20) {
            i19 = i20;
            i20 = i19;
        } else {
            i15 = i14;
            i14 = i15;
        }
        if (i17 > i19) {
            int i21 = i18;
            i18 = i20;
            i20 = i21;
            int i22 = i14;
            i14 = i13;
            i13 = i22;
        } else {
            i12 = i15;
            i17 = i19;
        }
        if (i16 > i18) {
            int i23 = i13;
            i13 = i11;
            i11 = i23;
            int i24 = i18;
            i18 = i16;
            i16 = i24;
        }
        if (i16 > i17) {
            i12 = i11;
            i17 = i16;
        } else {
            i14 = i13;
            i20 = i18;
        }
        return i20 > i17 ? i12 : i14;
    }

    private void ssMerge(int i3, int i10, int i11, int i12, int[] iArr, int i13, int i14, int i15) {
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21 = i14;
        int[] iArr2 = this.SA;
        StackEntry[] stackEntryArr = new StackEntry[64];
        int i22 = i10;
        int i23 = i11;
        int i24 = i12;
        int i25 = 0;
        int i26 = 0;
        while (true) {
            int i27 = i24 - i23;
            if (i27 <= i21) {
                if (i22 >= i23 || i23 >= i24) {
                    i16 = i3;
                    i17 = i15;
                } else {
                    i17 = i15;
                    ssMergeBackward(i3, iArr, i13, i22, i23, i24, i17);
                    i16 = i3;
                }
                if ((i25 & 1) != 0) {
                    ssMergeCheckEqual(i16, i17, i22);
                }
                if ((i25 & 2) != 0) {
                    ssMergeCheckEqual(i16, i17, i24);
                }
                if (i26 == 0) {
                    return;
                }
                i26--;
                StackEntry stackEntry = stackEntryArr[i26];
                i22 = stackEntry.f32645a;
                i23 = stackEntry.f32646b;
                i24 = stackEntry.c;
                i25 = stackEntry.f32647d;
            } else {
                int i28 = i3;
                int i29 = i23 - i22;
                if (i29 <= i21) {
                    if (i22 < i23) {
                        ssMergeForward(i28, iArr, i13, i22, i23, i24, i15);
                        i28 = i28;
                    }
                    if ((i25 & 1) != 0) {
                        ssMergeCheckEqual(i28, i15, i22);
                    }
                    if ((i25 & 2) != 0) {
                        ssMergeCheckEqual(i28, i15, i24);
                    }
                    if (i26 == 0) {
                        return;
                    }
                    i26--;
                    StackEntry stackEntry2 = stackEntryArr[i26];
                    i22 = stackEntry2.f32645a;
                    i23 = stackEntry2.f32646b;
                    i24 = stackEntry2.c;
                    i25 = stackEntry2.f32647d;
                } else {
                    int iMin = Math.min(i29, i27);
                    int i30 = iMin >> 1;
                    int i31 = 0;
                    while (iMin > 0) {
                        if (ssCompare(i28 + getIDX(iArr2[i23 + i31 + i30]), i28 + getIDX(iArr2[((i23 - i31) - i30) - 1]), i15) < 0) {
                            i31 += i30 + 1;
                            i30 -= (iMin & 1) ^ 1;
                        }
                        iMin = i30;
                        i30 = iMin >> 1;
                    }
                    if (i31 > 0) {
                        int i32 = i23 - i31;
                        ssBlockSwap(iArr2, i32, iArr2, i23, i31);
                        int i33 = i23 + i31;
                        if (i33 < i24) {
                            if (iArr2[i33] < 0) {
                                i18 = i23;
                                while (iArr2[i18 - 1] < 0) {
                                    i18--;
                                }
                                iArr2[i33] = ~iArr2[i33];
                            } else {
                                i18 = i23;
                            }
                            i19 = i23;
                            while (iArr2[i19] < 0) {
                                i19++;
                            }
                            i20 = 1;
                        } else {
                            i18 = i23;
                            i19 = i18;
                            i20 = 0;
                        }
                        int[] iArr3 = iArr2;
                        if (i18 - i22 <= i24 - i19) {
                            stackEntryArr[i26] = new StackEntry(i19, i33, i24, (i25 & 2) | i20);
                            i25 &= 1;
                            i21 = i14;
                            i26++;
                            i24 = i18;
                            iArr2 = iArr3;
                            i23 = i32;
                        } else {
                            if (i18 == i23 && i23 == i19) {
                                i20 <<= 1;
                            }
                            stackEntryArr[i26] = new StackEntry(i22, i32, i18, (i25 & 1) | (i20 & 2));
                            i25 = (i25 & 2) | (i20 & 1);
                            i21 = i14;
                            i26++;
                            i22 = i19;
                            iArr2 = iArr3;
                            i23 = i33;
                        }
                    } else {
                        int[] iArr4 = iArr2;
                        if ((i25 & 1) != 0) {
                            ssMergeCheckEqual(i28, i15, i22);
                        }
                        ssMergeCheckEqual(i28, i15, i23);
                        if ((i25 & 2) != 0) {
                            ssMergeCheckEqual(i28, i15, i24);
                        }
                        if (i26 == 0) {
                            return;
                        }
                        i26--;
                        StackEntry stackEntry3 = stackEntryArr[i26];
                        i22 = stackEntry3.f32645a;
                        i23 = stackEntry3.f32646b;
                        i24 = stackEntry3.c;
                        i25 = stackEntry3.f32647d;
                        i21 = i14;
                        iArr2 = iArr4;
                    }
                }
            }
        }
    }

    private void ssMergeBackward(int i3, int[] iArr, int i10, int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int[] iArr2 = this.SA;
        int i26 = i13 - i12;
        ssBlockSwap(iArr, i10, iArr2, i12, i26);
        int i27 = (i10 + i26) - 1;
        int i28 = iArr[i27];
        if (i28 < 0) {
            i15 = (~i28) + i3;
            i16 = 1;
        } else {
            i15 = i28 + i3;
            i16 = 0;
        }
        int i29 = i12 - 1;
        int i30 = iArr2[i29];
        if (i30 < 0) {
            i16 |= 2;
            i30 = ~i30;
        }
        int i31 = i30 + i3;
        int i32 = i13 - 1;
        int i33 = iArr2[i32];
        while (true) {
            int iSsCompare = ssCompare(i15, i31, i14);
            if (iSsCompare > 0) {
                if ((i16 & 1) != 0) {
                    while (true) {
                        i17 = i32 - 1;
                        iArr2[i32] = iArr[i27];
                        i18 = i27 - 1;
                        iArr[i27] = iArr2[i17];
                        if (iArr[i18] >= 0) {
                            break;
                        }
                        i27 = i18;
                        i32 = i17;
                    }
                    i16 ^= 1;
                    i27 = i18;
                    i32 = i17;
                }
                int i34 = i32 - 1;
                iArr2[i32] = iArr[i27];
                if (i27 <= i10) {
                    iArr[i27] = i33;
                    return;
                }
                int i35 = i27 - 1;
                iArr[i27] = iArr2[i34];
                int i36 = iArr[i35];
                if (i36 < 0) {
                    i16 |= 1;
                    i36 = ~i36;
                }
                int i37 = i36 + i3;
                i27 = i35;
                i32 = i34;
                i15 = i37;
            } else {
                if (iSsCompare < 0) {
                    if ((i16 & 2) != 0) {
                        while (true) {
                            i24 = i32 - 1;
                            iArr2[i32] = iArr2[i29];
                            i25 = i29 - 1;
                            iArr2[i29] = iArr2[i24];
                            if (iArr2[i25] >= 0) {
                                break;
                            }
                            i29 = i25;
                            i32 = i24;
                        }
                        i16 ^= 2;
                        i29 = i25;
                        i32 = i24;
                    }
                    int i38 = i32 - 1;
                    iArr2[i32] = iArr2[i29];
                    int i39 = i29 - 1;
                    iArr2[i29] = iArr2[i38];
                    if (i39 < i11) {
                        while (i10 < i27) {
                            int i40 = i38 - 1;
                            iArr2[i38] = iArr[i27];
                            iArr[i27] = iArr2[i40];
                            i38 = i40;
                            i27--;
                        }
                        iArr2[i38] = iArr[i27];
                        iArr[i27] = i33;
                        return;
                    }
                    int i41 = iArr2[i39];
                    if (i41 < 0) {
                        i16 |= 2;
                        i41 = ~i41;
                    }
                    i19 = i38;
                    i31 = i41 + i3;
                    i29 = i39;
                } else {
                    if ((i16 & 1) != 0) {
                        while (true) {
                            i22 = i32 - 1;
                            iArr2[i32] = iArr[i27];
                            i23 = i27 - 1;
                            iArr[i27] = iArr2[i22];
                            if (iArr[i23] >= 0) {
                                break;
                            }
                            i27 = i23;
                            i32 = i22;
                        }
                        i16 ^= 1;
                        i27 = i23;
                        i32 = i22;
                    }
                    int i42 = i32 - 1;
                    iArr2[i32] = ~iArr[i27];
                    if (i27 <= i10) {
                        iArr[i27] = i33;
                        return;
                    }
                    int i43 = i27 - 1;
                    iArr[i27] = iArr2[i42];
                    if ((i16 & 2) != 0) {
                        while (true) {
                            i20 = i42 - 1;
                            iArr2[i42] = iArr2[i29];
                            i21 = i29 - 1;
                            iArr2[i29] = iArr2[i20];
                            if (iArr2[i21] >= 0) {
                                break;
                            }
                            i29 = i21;
                            i42 = i20;
                        }
                        i16 ^= 2;
                        i29 = i21;
                        i42 = i20;
                    }
                    int i44 = i42 - 1;
                    iArr2[i42] = iArr2[i29];
                    int i45 = i29 - 1;
                    iArr2[i29] = iArr2[i44];
                    if (i45 < i11) {
                        while (i10 < i43) {
                            int i46 = i44 - 1;
                            iArr2[i44] = iArr[i43];
                            iArr[i43] = iArr2[i46];
                            i44 = i46;
                            i43--;
                        }
                        iArr2[i44] = iArr[i43];
                        iArr[i43] = i33;
                        return;
                    }
                    int i47 = iArr[i43];
                    if (i47 < 0) {
                        i16 |= 1;
                        i47 = ~i47;
                    }
                    int i48 = i47 + i3;
                    int i49 = iArr2[i45];
                    if (i49 < 0) {
                        i16 |= 2;
                        i49 = ~i49;
                    }
                    i31 = i49 + i3;
                    i15 = i48;
                    i29 = i45;
                    i19 = i44;
                    i27 = i43;
                }
                i32 = i19;
            }
        }
    }

    private void ssMergeCheckEqual(int i3, int i10, int i11) {
        int[] iArr = this.SA;
        if (iArr[i11] < 0 || ssCompare(getIDX(iArr[i11 - 1]) + i3, i3 + iArr[i11], i10) != 0) {
            return;
        }
        iArr[i11] = ~iArr[i11];
    }

    private void ssMergeForward(int i3, int[] iArr, int i10, int i11, int i12, int i13, int i14) {
        int i15;
        int[] iArr2 = this.SA;
        int i16 = i12 - i11;
        int i17 = (i10 + i16) - 1;
        ssBlockSwap(iArr, i10, iArr2, i11, i16);
        int i18 = iArr2[i11];
        while (true) {
            int iSsCompare = ssCompare(iArr[i10] + i3, iArr2[i12] + i3, i14);
            if (iSsCompare < 0) {
                while (true) {
                    i15 = i11 + 1;
                    iArr2[i11] = iArr[i10];
                    if (i17 <= i10) {
                        iArr[i10] = i18;
                        return;
                    }
                    int i19 = i10 + 1;
                    iArr[i10] = iArr2[i15];
                    if (iArr[i19] >= 0) {
                        i10 = i19;
                        break;
                    } else {
                        i10 = i19;
                        i11 = i15;
                    }
                }
            } else if (iSsCompare > 0) {
                while (true) {
                    i15 = i11 + 1;
                    iArr2[i11] = iArr2[i12];
                    int i20 = i12 + 1;
                    iArr2[i12] = iArr2[i15];
                    if (i13 <= i20) {
                        while (i10 < i17) {
                            int i21 = i15 + 1;
                            iArr2[i15] = iArr[i10];
                            iArr[i10] = iArr2[i21];
                            i15 = i21;
                            i10++;
                        }
                        iArr2[i15] = iArr[i10];
                        iArr[i10] = i18;
                        return;
                    }
                    if (iArr2[i20] >= 0) {
                        i12 = i20;
                        break;
                    } else {
                        i12 = i20;
                        i11 = i15;
                    }
                }
            } else {
                iArr2[i12] = ~iArr2[i12];
                while (true) {
                    int i22 = i11 + 1;
                    iArr2[i11] = iArr[i10];
                    if (i17 <= i10) {
                        iArr[i10] = i18;
                        return;
                    }
                    int i23 = i10 + 1;
                    iArr[i10] = iArr2[i22];
                    if (iArr[i23] >= 0) {
                        while (true) {
                            int i24 = i22 + 1;
                            iArr2[i22] = iArr2[i12];
                            int i25 = i12 + 1;
                            iArr2[i12] = iArr2[i24];
                            if (i13 <= i25) {
                                while (i23 < i17) {
                                    int i26 = i24 + 1;
                                    iArr2[i24] = iArr[i23];
                                    iArr[i23] = iArr2[i26];
                                    i23++;
                                    i24 = i26;
                                }
                                iArr2[i24] = iArr[i23];
                                iArr[i23] = i18;
                                return;
                            }
                            if (iArr2[i25] >= 0) {
                                i11 = i24;
                                i10 = i23;
                                i12 = i25;
                                break;
                            }
                            i12 = i25;
                            i22 = i24;
                        }
                    } else {
                        i10 = i23;
                        i11 = i22;
                    }
                }
            }
            i11 = i15;
        }
    }

    private void ssMultiKeyIntroSort(int i3, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        StackEntry[] stackEntryArr;
        int iSsLog;
        int[] iArr = this.SA;
        byte[] bArr = this.f32643T;
        StackEntry[] stackEntryArr2 = new StackEntry[64];
        int i16 = i12;
        int iSsLog2 = ssLog(i11 - i10);
        int i17 = 0;
        int i18 = 0;
        int i19 = i10;
        int i20 = i11;
        while (true) {
            int i21 = i20 - i19;
            if (i21 <= 8) {
                if (1 < i21) {
                    ssInsertionSort(i3, i19, i20, i16);
                }
                if (i17 == 0) {
                    return;
                }
                i17--;
                StackEntry stackEntry = stackEntryArr2[i17];
                int i22 = stackEntry.f32645a;
                int i23 = stackEntry.f32646b;
                int i24 = stackEntry.c;
                iSsLog2 = stackEntry.f32647d;
                i19 = i22;
                i20 = i23;
                i16 = i24;
            } else {
                int i25 = iSsLog2 - 1;
                if (iSsLog2 == 0) {
                    ssHeapSort(i16, i3, i19, i21);
                }
                if (i25 < 0) {
                    int i26 = bArr[iArr[iArr[i19] + i3] + i16] & 255;
                    int iSsSubstringPartition = i19;
                    i19++;
                    while (i19 < i20) {
                        i18 = bArr[iArr[iArr[i19] + i3] + i16] & 255;
                        if (i18 != i26) {
                            if (1 < i19 - iSsSubstringPartition) {
                                break;
                            }
                            iSsSubstringPartition = i19;
                            i26 = i18;
                        }
                        i19++;
                    }
                    if ((bArr[(iArr[iArr[iSsSubstringPartition] + i3] + i16) - 1] & 255) < i26) {
                        iSsSubstringPartition = ssSubstringPartition(i3, iSsSubstringPartition, i19, i16);
                    }
                    int i27 = i19 - iSsSubstringPartition;
                    int i28 = i20 - i19;
                    if (i27 <= i28) {
                        if (1 < i27) {
                            i13 = i17 + 1;
                            stackEntryArr2[i17] = new StackEntry(i19, i20, i16, -1);
                            i16++;
                            i20 = i19;
                            i19 = iSsSubstringPartition;
                            iSsLog2 = ssLog(i27);
                            i17 = i13;
                        } else {
                            iSsLog2 = -1;
                        }
                    } else if (1 < i28) {
                        i13 = i17 + 1;
                        stackEntryArr2[i17] = new StackEntry(iSsSubstringPartition, i19, i16 + 1, ssLog(i27));
                        iSsLog2 = -1;
                        i17 = i13;
                    } else {
                        i16++;
                        i20 = i19;
                        i19 = iSsSubstringPartition;
                        iSsLog2 = ssLog(i27);
                    }
                } else {
                    int iSsPivot = ssPivot(i16, i3, i19, i20);
                    int i29 = bArr[iArr[iArr[iSsPivot] + i3] + i16] & 255;
                    swapElements(iArr, i19, iArr, iSsPivot);
                    int i30 = i19 + 1;
                    while (i30 < i20) {
                        i18 = bArr[iArr[iArr[i30] + i3] + i16] & 255;
                        if (i18 != i29) {
                            break;
                        } else {
                            i30++;
                        }
                    }
                    if (i30 >= i20 || i18 >= i29) {
                        i14 = i30;
                    } else {
                        i14 = i30;
                        while (true) {
                            i30++;
                            if (i30 >= i20 || (i18 = bArr[iArr[iArr[i30] + i3] + i16] & 255) > i29) {
                                break;
                            } else if (i18 == i29) {
                                swapElements(iArr, i30, iArr, i14);
                                i14++;
                            }
                        }
                    }
                    int i31 = i20 - 1;
                    while (i30 < i31) {
                        i18 = bArr[iArr[iArr[i31] + i3] + i16] & 255;
                        if (i18 != i29) {
                            break;
                        } else {
                            i31--;
                        }
                    }
                    if (i30 >= i31 || i18 <= i29) {
                        bArr = bArr;
                        i15 = i31;
                    } else {
                        bArr = bArr;
                        i15 = i31;
                        while (true) {
                            i31--;
                            if (i30 >= i31 || (i18 = bArr[iArr[iArr[i31] + i3] + i16] & 255) < i29) {
                                break;
                            } else if (i18 == i29) {
                                swapElements(iArr, i31, iArr, i15);
                                i15--;
                            }
                        }
                    }
                    while (i30 < i31) {
                        swapElements(iArr, i30, iArr, i31);
                        while (true) {
                            i30++;
                            if (i30 >= i31 || (i18 = bArr[iArr[iArr[i30] + i3] + i16] & 255) > i29) {
                                break;
                            } else if (i18 == i29) {
                                swapElements(iArr, i30, iArr, i14);
                                i14++;
                            }
                        }
                        while (true) {
                            i31--;
                            if (i30 >= i31 || (i18 = bArr[iArr[iArr[i31] + i3] + i16] & 255) < i29) {
                                break;
                            } else if (i18 == i29) {
                                swapElements(iArr, i31, iArr, i15);
                                i15--;
                            }
                        }
                    }
                    if (i14 <= i15) {
                        int i32 = i30 - 1;
                        int i33 = i14 - i19;
                        int i34 = i30 - i14;
                        if (i33 > i34) {
                            i33 = i34;
                        }
                        int i35 = i15;
                        int i36 = i30 - i33;
                        stackEntryArr = stackEntryArr2;
                        int i37 = i19;
                        while (i33 > 0) {
                            swapElements(iArr, i37, iArr, i36);
                            i33--;
                            i37++;
                            i36++;
                        }
                        int i38 = i35 - i32;
                        int i39 = (i20 - i35) - 1;
                        if (i38 <= i39) {
                            i39 = i38;
                        }
                        int i40 = i20 - i39;
                        while (i39 > 0) {
                            swapElements(iArr, i30, iArr, i40);
                            i39--;
                            i30++;
                            i40++;
                        }
                        int i41 = i19 + i34;
                        int i42 = i20 - i38;
                        int iSsSubstringPartition2 = i29 <= (bArr[(iArr[iArr[i41] + i3] + i16) + (-1)] & 255) ? i41 : ssSubstringPartition(i3, i41, i42, i16);
                        int i43 = i41 - i19;
                        int i44 = i20 - i42;
                        if (i43 <= i44) {
                            int i45 = i42 - iSsSubstringPartition2;
                            if (i44 <= i45) {
                                int i46 = i17 + 1;
                                stackEntryArr[i17] = new StackEntry(iSsSubstringPartition2, i42, i16 + 1, ssLog(i45));
                                i17 += 2;
                                stackEntryArr[i46] = new StackEntry(i42, i20, i16, i25);
                            } else if (i43 <= i45) {
                                int i47 = i17 + 1;
                                stackEntryArr[i17] = new StackEntry(i42, i20, i16, i25);
                                i17 += 2;
                                stackEntryArr[i47] = new StackEntry(iSsSubstringPartition2, i42, i16 + 1, ssLog(i45));
                            } else {
                                int i48 = i17 + 1;
                                stackEntryArr[i17] = new StackEntry(i42, i20, i16, i25);
                                i17 += 2;
                                stackEntryArr[i48] = new StackEntry(i19, i41, i16, i25);
                                i16++;
                                iSsLog = ssLog(i45);
                                i20 = i42;
                                i19 = iSsSubstringPartition2;
                                iSsLog2 = iSsLog;
                                stackEntryArr2 = stackEntryArr;
                            }
                            i20 = i41;
                            iSsLog2 = i25;
                        } else {
                            int i49 = i42 - iSsSubstringPartition2;
                            if (i43 <= i49) {
                                int i50 = i17 + 1;
                                stackEntryArr[i17] = new StackEntry(iSsSubstringPartition2, i42, i16 + 1, ssLog(i49));
                                i17 += 2;
                                stackEntryArr[i50] = new StackEntry(i19, i41, i16, i25);
                            } else if (i44 <= i49) {
                                int i51 = i17 + 1;
                                stackEntryArr[i17] = new StackEntry(i19, i41, i16, i25);
                                i17 += 2;
                                stackEntryArr[i51] = new StackEntry(iSsSubstringPartition2, i42, i16 + 1, ssLog(i49));
                            } else {
                                int i52 = i17 + 1;
                                stackEntryArr[i17] = new StackEntry(i19, i41, i16, i25);
                                i17 += 2;
                                stackEntryArr[i52] = new StackEntry(i42, i20, i16, i25);
                                i16++;
                                iSsLog = ssLog(i49);
                                i20 = i42;
                                i19 = iSsSubstringPartition2;
                                iSsLog2 = iSsLog;
                                stackEntryArr2 = stackEntryArr;
                            }
                            i19 = i42;
                            iSsLog2 = i25;
                        }
                    } else {
                        stackEntryArr = stackEntryArr2;
                        if ((bArr[(iArr[iArr[i19] + i3] + i16) - 1] & 255) < i29) {
                            int iSsSubstringPartition3 = ssSubstringPartition(i3, i19, i20, i16);
                            i19 = iSsSubstringPartition3;
                            iSsLog2 = ssLog(i20 - iSsSubstringPartition3);
                        }
                        i16++;
                    }
                    stackEntryArr2 = stackEntryArr;
                }
            }
        }
    }

    private int ssPivot(int i3, int i10, int i11, int i12) {
        int i13 = i12 - i11;
        int i14 = (i13 / 2) + i11;
        if (i13 <= 512) {
            if (i13 <= 32) {
                return ssMedian3(i3, i10, i11, i14, i12 - 1);
            }
            int i15 = i13 >> 2;
            int i16 = i12 - 1;
            return ssMedian5(i3, i10, i11, i11 + i15, i14, i16 - i15, i16);
        }
        int i17 = i13 >> 3;
        int i18 = i17 << 1;
        int i19 = i12 - 1;
        return ssMedian3(i3, i10, ssMedian3(i3, i10, i11, i11 + i17, i11 + i18), ssMedian3(i3, i10, i14 - i17, i14, i14 + i17), ssMedian3(i3, i10, i19 - i18, i19 - i17, i19));
    }

    private int ssSubstringPartition(int i3, int i10, int i11, int i12) {
        int i13;
        int[] iArr = this.SA;
        int i14 = i10 - 1;
        while (true) {
            i14++;
            if (i14 < i11) {
                int i15 = iArr[i14];
                if (iArr[i3 + i15] + i12 >= iArr[i3 + i15 + 1] + 1) {
                    iArr[i14] = ~i15;
                }
            }
            do {
                i11--;
                if (i14 >= i11) {
                    break;
                }
                i13 = iArr[i11];
            } while (iArr[i3 + i13] + i12 < iArr[i13 + i3 + 1] + 1);
            if (i11 <= i14) {
                break;
            }
            int i16 = ~iArr[i11];
            iArr[i11] = iArr[i14];
            iArr[i14] = i16;
        }
        if (i10 < i14) {
            iArr[i10] = ~iArr[i10];
        }
        return i14;
    }

    private void subStringSort(int i3, int i10, int i11, int[] iArr, int i12, int i13, int i14, boolean z10, int i15) {
        int i16;
        int[] iArr2;
        int i17;
        Bzip2DivSufSort bzip2DivSufSort = this;
        int i18 = i3;
        int i19 = i14;
        int[] iArr3 = bzip2DivSufSort.SA;
        int i20 = z10 ? i10 + 1 : i10;
        int i21 = 0;
        int i22 = i20;
        while (true) {
            int i23 = i22 + 1024;
            if (i23 >= i11) {
                break;
            }
            bzip2DivSufSort.ssMultiKeyIntroSort(i18, i22, i23, i19);
            int i24 = i11 - i23;
            if (i24 <= i13) {
                iArr2 = iArr;
                i17 = i12;
                i16 = i13;
            } else {
                i16 = i24;
                iArr2 = iArr3;
                i17 = i23;
            }
            int i25 = 1024;
            int i26 = i21;
            while (true) {
                int i27 = i22;
                if ((i26 & 1) != 0) {
                    i22 = i27 - i25;
                    bzip2DivSufSort.ssMerge(i18, i22, i27, i27 + i25, iArr2, i17, i16, i19);
                    i25 <<= 1;
                    i26 >>>= 1;
                }
            }
            i21++;
            i22 = i23;
        }
        bzip2DivSufSort.ssMultiKeyIntroSort(i18, i22, i11, i19);
        int i28 = i21;
        int i29 = 1024;
        int i30 = i22;
        while (i28 != 0) {
            if ((i28 & 1) != 0) {
                int i31 = i30 - i29;
                bzip2DivSufSort.ssMerge(i18, i31, i30, i11, iArr, i12, i13, i19);
                i30 = i31;
            }
            i29 <<= 1;
            i28 >>= 1;
            bzip2DivSufSort = this;
            i18 = i3;
            i19 = i14;
        }
        if (z10) {
            int i32 = iArr3[i20 - 1];
            int i33 = 1;
            while (i20 < i11) {
                int i34 = iArr3[i20];
                if (i34 >= 0) {
                    int iSsCompareLast = ssCompareLast(i3, i3 + i32, i3 + i34, i14, i15);
                    i33 = iSsCompareLast;
                    if (iSsCompareLast <= 0) {
                        break;
                    }
                }
                iArr3[i20 - 1] = iArr3[i20];
                i20++;
            }
            if (i33 == 0) {
                iArr3[i20] = ~iArr3[i20];
            }
            iArr3[i20 - 1] = i32;
        }
    }

    private static void swapElements(int[] iArr, int i3, int[] iArr2, int i10) {
        int i11 = iArr[i3];
        iArr[i3] = iArr2[i10];
        iArr2[i10] = i11;
    }

    private void trCopy(int i3, int i10, int i11, int i12, int i13, int i14, int i15) {
        int[] iArr = this.SA;
        int i16 = i13 - 1;
        int i17 = i12 - 1;
        while (i11 <= i17) {
            int i18 = iArr[i11] - i15;
            if (i18 < 0) {
                i18 += i10 - i3;
            }
            int i19 = i3 + i18;
            if (iArr[i19] == i16) {
                i17++;
                iArr[i17] = i18;
                iArr[i19] = i17;
            }
            i11++;
        }
        int i20 = i14 - 1;
        int i21 = i17 + 1;
        while (i21 < i13) {
            int i22 = iArr[i20] - i15;
            if (i22 < 0) {
                i22 += i10 - i3;
            }
            int i23 = i3 + i22;
            if (iArr[i23] == i16) {
                i13--;
                iArr[i13] = i22;
                iArr[i23] = i13;
            }
            i20--;
        }
    }

    private void trFixdown(int i3, int i10, int i11, int i12, int i13, int i14) {
        int[] iArr = this.SA;
        int i15 = iArr[i12 + i13];
        int iTrGetC = trGetC(i3, i10, i11, i15);
        while (true) {
            int i16 = i13 * 2;
            int i17 = i16 + 1;
            if (i17 >= i14) {
                break;
            }
            int i18 = i16 + 2;
            int iTrGetC2 = trGetC(i3, i10, i11, iArr[i12 + i17]);
            int iTrGetC3 = trGetC(i3, i10, i11, iArr[i12 + i18]);
            if (iTrGetC2 < iTrGetC3) {
                iTrGetC2 = iTrGetC3;
            } else {
                i18 = i17;
            }
            if (iTrGetC2 <= iTrGetC) {
                break;
            }
            iArr[i13 + i12] = iArr[i12 + i18];
            i13 = i18;
        }
        iArr[i12 + i13] = i15;
    }

    private int trGetC(int i3, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        return i13 < i11 ? this.SA[i13] : this.SA[(((i10 - i3) + i12) % (i11 - i3)) + i3];
    }

    private void trHeapSort(int i3, int i10, int i11, int i12, int i13) {
        int i14;
        int[] iArr = this.SA;
        int i15 = i13 % 2;
        if (i15 == 0) {
            int i16 = i13 - 1;
            int i17 = (i16 / 2) + i12;
            int i18 = i12 + i16;
            if (trGetC(i3, i10, i11, iArr[i17]) < trGetC(i3, i10, i11, iArr[i18])) {
                swapElements(iArr, i18, iArr, i17);
            }
            i14 = i16;
        } else {
            i14 = i13;
        }
        for (int i19 = (i14 / 2) - 1; i19 >= 0; i19--) {
            trFixdown(i3, i10, i11, i12, i19, i14);
        }
        if (i15 == 0) {
            swapElements(iArr, i12, iArr, i12 + i14);
            trFixdown(i3, i10, i11, i12, 0, i14);
        }
        for (int i20 = i14 - 1; i20 > 0; i20--) {
            int i21 = iArr[i12];
            int i22 = i12 + i20;
            iArr[i12] = iArr[i22];
            trFixdown(i3, i10, i11, i12, 0, i20);
            iArr[i22] = i21;
        }
    }

    private void trInsertionSort(int i3, int i10, int i11, int i12, int i13) {
        int iTrGetC;
        int[] iArr = this.SA;
        for (int i14 = i12 + 1; i14 < i13; i14++) {
            int i15 = iArr[i14];
            int i16 = i14 - 1;
            do {
                iTrGetC = trGetC(i3, i10, i11, i15) - trGetC(i3, i10, i11, iArr[i16]);
                if (iTrGetC >= 0) {
                    break;
                }
                do {
                    iArr[i16 + 1] = iArr[i16];
                    i16--;
                    if (i12 > i16) {
                        break;
                    }
                } while (iArr[i16] < 0);
            } while (i16 >= i12);
            if (iTrGetC == 0) {
                iArr[i16] = ~iArr[i16];
            }
            iArr[i16 + 1] = i15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:148:0x02da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:319:0x02ea A[EDGE_INSN: B:319:0x02ea->B:325:? BREAK  A[LOOP:6: B:144:0x02cc->B:150:0x02e1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x02e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:155:0x02f6 -> B:139:0x02b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    private void trIntroSort(int r24, int r25, int r26, int r27, int r28, io.netty.handler.codec.compression.Bzip2DivSufSort.TRBudget r29, int r30) {
        /*
            Method dump skipped, instruction units count: 1252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Bzip2DivSufSort.trIntroSort(int, int, int, int, int, io.netty.handler.codec.compression.Bzip2DivSufSort$TRBudget, int):void");
    }

    private static int trLog(int i3) {
        if (((-65536) & i3) != 0) {
            return ((-16777216) & i3) != 0 ? LOG_2_TABLE[(i3 >> 24) & 255] + 24 : LOG_2_TABLE[(i3 >> 16) & DfuException.ERROR_READ_APP_INFO_ERROR];
        }
        return (65280 & i3) != 0 ? LOG_2_TABLE[(i3 >> 8) & 255] + 8 : LOG_2_TABLE[i3 & 255];
    }

    private int trMedian3(int i3, int i10, int i11, int i12, int i13, int i14) {
        int[] iArr = this.SA;
        int iTrGetC = trGetC(i3, i10, i11, iArr[i12]);
        int iTrGetC2 = trGetC(i3, i10, i11, iArr[i13]);
        int iTrGetC3 = trGetC(i3, i10, i11, iArr[i14]);
        if (iTrGetC <= iTrGetC2) {
            i13 = i12;
            i12 = i13;
            iTrGetC2 = iTrGetC;
            iTrGetC = iTrGetC2;
        }
        if (iTrGetC > iTrGetC3) {
            return iTrGetC2 > iTrGetC3 ? i13 : i14;
        }
        return i12;
    }

    private int trMedian5(int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        int[] iArr = this.SA;
        int iTrGetC = trGetC(i3, i10, i11, iArr[i12]);
        int iTrGetC2 = trGetC(i3, i10, i11, iArr[i13]);
        int iTrGetC3 = trGetC(i3, i10, i11, iArr[i14]);
        int iTrGetC4 = trGetC(i3, i10, i11, iArr[i15]);
        int iTrGetC5 = trGetC(i3, i10, i11, iArr[i16]);
        if (iTrGetC2 > iTrGetC3) {
            i14 = i13;
            i13 = i14;
            iTrGetC3 = iTrGetC2;
            iTrGetC2 = iTrGetC3;
        }
        if (iTrGetC4 > iTrGetC5) {
            iTrGetC4 = iTrGetC5;
            iTrGetC5 = iTrGetC4;
        } else {
            i16 = i15;
            i15 = i16;
        }
        if (iTrGetC2 > iTrGetC4) {
            int i17 = iTrGetC3;
            iTrGetC3 = iTrGetC5;
            iTrGetC5 = i17;
            int i18 = i15;
            i15 = i14;
            i14 = i18;
        } else {
            i13 = i16;
            iTrGetC2 = iTrGetC4;
        }
        if (iTrGetC > iTrGetC3) {
            int i19 = i14;
            i14 = i12;
            i12 = i19;
            int i20 = iTrGetC3;
            iTrGetC3 = iTrGetC;
            iTrGetC = i20;
        }
        if (iTrGetC > iTrGetC2) {
            i13 = i12;
            iTrGetC2 = iTrGetC;
        } else {
            i15 = i14;
            iTrGetC5 = iTrGetC3;
        }
        return iTrGetC5 > iTrGetC2 ? i13 : i15;
    }

    private PartitionResult trPartition(int i3, int i10, int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int iTrGetC;
        int iTrGetC2;
        int iTrGetC3;
        int[] iArr = this.SA;
        int iTrGetC4 = 0;
        int i17 = i12;
        while (i17 < i13) {
            iTrGetC4 = trGetC(i3, i10, i11, iArr[i17]);
            if (iTrGetC4 != i14) {
                break;
            }
            i17++;
        }
        if (i17 >= i13 || iTrGetC4 >= i14) {
            i15 = i17;
        } else {
            i15 = i17;
            while (true) {
                i17++;
                if (i17 >= i13 || (iTrGetC4 = trGetC(i3, i10, i11, iArr[i17])) > i14) {
                    break;
                }
                if (iTrGetC4 == i14) {
                    swapElements(iArr, i17, iArr, i15);
                    i15++;
                }
            }
        }
        int i18 = i13 - 1;
        while (i17 < i18) {
            iTrGetC4 = trGetC(i3, i10, i11, iArr[i18]);
            if (iTrGetC4 != i14) {
                break;
            }
            i18--;
        }
        if (i17 >= i18 || iTrGetC4 <= i14) {
            i16 = i18;
        } else {
            i16 = i18;
            while (true) {
                i18--;
                if (i17 >= i18 || (iTrGetC3 = trGetC(i3, i10, i11, iArr[i18])) < i14) {
                    break;
                }
                if (iTrGetC3 == i14) {
                    swapElements(iArr, i18, iArr, i16);
                    i16--;
                }
            }
        }
        while (i17 < i18) {
            swapElements(iArr, i17, iArr, i18);
            while (true) {
                i17++;
                if (i17 >= i18 || (iTrGetC2 = trGetC(i3, i10, i11, iArr[i17])) > i14) {
                    break;
                }
                if (iTrGetC2 == i14) {
                    swapElements(iArr, i17, iArr, i15);
                    i15++;
                }
            }
            while (true) {
                i18--;
                if (i17 >= i18 || (iTrGetC = trGetC(i3, i10, i11, iArr[i18])) < i14) {
                    break;
                }
                if (iTrGetC == i14) {
                    swapElements(iArr, i18, iArr, i16);
                    i16--;
                }
            }
        }
        if (i15 <= i16) {
            int i19 = i17 - 1;
            int i20 = i15 - i12;
            int i21 = i17 - i15;
            if (i20 > i21) {
                i20 = i21;
            }
            int i22 = i17 - i20;
            int i23 = i12;
            while (i20 > 0) {
                swapElements(iArr, i23, iArr, i22);
                i20--;
                i23++;
                i22++;
            }
            int i24 = i16 - i19;
            int i25 = (i13 - i16) - 1;
            if (i24 <= i25) {
                i25 = i24;
            }
            int i26 = i13 - i25;
            while (i25 > 0) {
                swapElements(iArr, i17, iArr, i26);
                i25--;
                i17++;
                i26++;
            }
            i12 += i21;
            i13 -= i24;
        }
        return new PartitionResult(i12, i13);
    }

    private int trPivot(int i3, int i10, int i11, int i12, int i13) {
        int i14 = i13 - i12;
        int i15 = (i14 / 2) + i12;
        if (i14 <= 512) {
            if (i14 <= 32) {
                return trMedian3(i3, i10, i11, i12, i15, i13 - 1);
            }
            int i16 = i14 >> 2;
            int i17 = i13 - 1;
            return trMedian5(i3, i10, i11, i12, i12 + i16, i15, i17 - i16, i17);
        }
        int i18 = i14 >> 3;
        int i19 = i18 << 1;
        int i20 = i13 - 1;
        return trMedian3(i3, i10, i11, trMedian3(i3, i10, i11, i12, i12 + i18, i12 + i19), trMedian3(i3, i10, i11, i15 - i18, i15, i15 + i18), trMedian3(i3, i10, i11, i20 - i19, i20 - i18, i20));
    }

    private void trSort(int i3, int i10, int i11) {
        int i12;
        int i13;
        int[] iArr = this.SA;
        if ((-i10) >= iArr[0]) {
            return;
        }
        TRBudget tRBudget = new TRBudget(i10, ((trLog(i10) * 2) / 3) + 1);
        int i14 = 0;
        while (true) {
            int i15 = iArr[i14];
            if (i15 < 0) {
                i14 -= i15;
                i12 = i3;
                i13 = i10;
            } else {
                int i16 = iArr[i15 + i3] + 1;
                if (1 < i16 - i14) {
                    i12 = i3;
                    i13 = i10;
                    trIntroSort(i12, i3 + i11, i3 + i10, i14, i16, tRBudget, i13);
                    if (tRBudget.chance == 0) {
                        if (i14 > 0) {
                            iArr[0] = -i14;
                        }
                        lsSort(i12, i13, i11);
                        return;
                    }
                } else {
                    i12 = i3;
                    i13 = i10;
                }
                i14 = i16;
            }
            if (i14 >= i13) {
                return;
            }
            i3 = i12;
            i10 = i13;
        }
    }

    public int bwt() {
        int[] iArr = this.SA;
        byte[] bArr = this.f32643T;
        int i3 = this.f32644n;
        int[] iArr2 = new int[256];
        int[] iArr3 = new int[65536];
        if (i3 == 0) {
            return 0;
        }
        if (i3 == 1) {
            iArr[0] = bArr[0];
            return 0;
        }
        if (sortTypeBstar(iArr2, iArr3) > 0) {
            return constructBWT(iArr2, iArr3);
        }
        return 0;
    }
}
