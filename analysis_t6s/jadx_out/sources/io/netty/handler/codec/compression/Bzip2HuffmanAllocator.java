package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class Bzip2HuffmanAllocator {
    private Bzip2HuffmanAllocator() {
    }

    public static void allocateHuffmanCodeLengths(int[] iArr, int i3) {
        int length = iArr.length;
        if (length != 1) {
            if (length != 2) {
                setExtendedParentPointers(iArr);
                int iFindNodesToRelocate = findNodesToRelocate(iArr, i3);
                if (iArr[0] % iArr.length >= iFindNodesToRelocate) {
                    allocateNodeLengths(iArr);
                    return;
                } else {
                    allocateNodeLengthsWithRelocation(iArr, iFindNodesToRelocate, i3 - (32 - Integer.numberOfLeadingZeros(iFindNodesToRelocate - 1)));
                    return;
                }
            }
            iArr[1] = 1;
        }
        iArr[0] = 1;
    }

    private static void allocateNodeLengths(int[] iArr) {
        int i3 = 2;
        int length = iArr.length - 2;
        int i10 = 1;
        int length2 = iArr.length - 1;
        while (i3 > 0) {
            int iFirst = first(iArr, length - 1, 0);
            int i11 = length - iFirst;
            int i12 = i3 - i11;
            while (i12 > 0) {
                iArr[length2] = i10;
                i12--;
                length2--;
            }
            i3 = i11 << 1;
            i10++;
            length = iFirst;
        }
    }

    private static void allocateNodeLengthsWithRelocation(int[] iArr, int i3, int i10) {
        int iMin;
        int length = iArr.length - 2;
        int length2 = iArr.length - 1;
        int i11 = i10 != 1 ? 1 : 2;
        int i12 = i10 == 1 ? i3 - 2 : i3;
        int i13 = i11 << 1;
        while (i13 > 0) {
            int iFirst = length <= i3 ? length : first(iArr, length - 1, i3);
            if (i11 >= i10) {
                iMin = Math.min(i12, 1 << (i11 - i10));
            } else if (i11 == i10 - 1) {
                if (iArr[iFirst] == length) {
                    iFirst++;
                }
                iMin = 1;
            } else {
                iMin = 0;
            }
            int i14 = (length - iFirst) + iMin;
            int i15 = i13 - i14;
            while (i15 > 0) {
                iArr[length2] = i11;
                i15--;
                length2--;
            }
            i12 -= iMin;
            i13 = i14 << 1;
            i11++;
            length = iFirst;
        }
    }

    private static int findNodesToRelocate(int[] iArr, int i3) {
        int length = iArr.length - 2;
        for (int i10 = 1; i10 < i3 - 1 && length > 1; i10++) {
            length = first(iArr, length - 1, 0);
        }
        return length;
    }

    private static int first(int[] iArr, int i3, int i10) {
        int length = iArr.length;
        int length2 = iArr.length - 2;
        int i11 = i3;
        while (i11 >= i10 && iArr[i11] % length > i3) {
            length2 = i11;
            i11 -= (i3 - i11) + 1;
        }
        int iMax = Math.max(i10 - 1, i11);
        while (length2 > iMax + 1) {
            int i12 = (iMax + length2) >>> 1;
            if (iArr[i12] % length > i3) {
                length2 = i12;
            } else {
                iMax = i12;
            }
        }
        return length2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    private static void setExtendedParentPointers(int[] iArr) {
        int i3;
        int i10;
        int length = iArr.length;
        int i11 = 0;
        iArr[0] = iArr[0] + iArr[1];
        int i12 = 2;
        for (int i13 = 1; i13 < length - 1; i13++) {
            if (i12 < length) {
                int i14 = iArr[i11];
                i3 = iArr[i12];
                if (i14 < i3) {
                    i3 = iArr[i11];
                    iArr[i11] = i13;
                    i11++;
                } else {
                    i12++;
                }
            } else {
                i3 = iArr[i11];
                iArr[i11] = i13;
                i11++;
            }
            if (i12 >= length || (i11 < i13 && iArr[i11] < iArr[i12])) {
                i10 = i3 + iArr[i11];
                iArr[i11] = i13 + length;
                i11++;
            } else {
                i10 = i3 + iArr[i12];
                i12++;
            }
            iArr[i13] = i10;
        }
    }
}
