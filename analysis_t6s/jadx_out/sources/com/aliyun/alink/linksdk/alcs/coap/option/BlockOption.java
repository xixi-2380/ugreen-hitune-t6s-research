package com.aliyun.alink.linksdk.alcs.coap.option;

import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BlockOption {
    private static final String TAG = "BlockOption";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f15145m;
    private final int num;
    private final int szx;

    public BlockOption(int i3, boolean z10, int i10) {
        if (i3 < 0 || 7 < i3) {
            ALog.e(TAG, "Block option's szx must be between 0 and 7 inclusive");
        } else if (i10 < 0 || 1048575 < i10) {
            ALog.e(TAG, "Block option's num must be between 0 and 524288 inclusive");
        }
        this.szx = i3;
        this.f15145m = z10;
        this.num = i10;
    }

    public static int size2Szx(int i3) {
        if (i3 >= 1024) {
            return 6;
        }
        if (i3 <= 16) {
            return 0;
        }
        return Integer.numberOfTrailingZeros(Integer.highestOneBit(i3)) - 4;
    }

    public static int szx2Size(int i3) {
        if (i3 <= 0) {
            return 16;
        }
        if (i3 >= 6) {
            return 1024;
        }
        return 1 << (i3 + 4);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BlockOption)) {
            return false;
        }
        BlockOption blockOption = (BlockOption) obj;
        return this.szx == blockOption.szx && this.num == blockOption.num && this.f15145m == blockOption.f15145m;
    }

    public int getNum() {
        return this.num;
    }

    public int getOffset() {
        return szx2Size(this.szx) * this.num;
    }

    public int getSize() {
        return 1 << (this.szx + 4);
    }

    public int getSzx() {
        return this.szx;
    }

    public byte[] getValue() {
        int i3 = this.szx;
        boolean z10 = this.f15145m;
        int i10 = (z10 ? 8 : 0) | i3;
        int i11 = this.num;
        if (i11 == 0 && !z10 && i3 == 0) {
            return new byte[0];
        }
        if (i11 < 16) {
            return new byte[]{(byte) ((i11 << 4) | i10)};
        }
        return i11 < 4096 ? new byte[]{(byte) (i11 >> 4), (byte) (i10 | (i11 << 4))} : new byte[]{(byte) (i11 >> 12), (byte) (i11 >> 4), (byte) (i10 | (i11 << 4))};
    }

    public int hashCode() {
        return (((this.szx * 31) + (this.f15145m ? 1 : 0)) * 31) + this.num;
    }

    public boolean isM() {
        return this.f15145m;
    }

    public String toString() {
        return String.format("(szx=%d/%d, m=%b, num=%d)", Integer.valueOf(this.szx), Integer.valueOf(szx2Size(this.szx)), Boolean.valueOf(this.f15145m), Integer.valueOf(this.num));
    }

    public BlockOption(BlockOption blockOption) {
        if (blockOption == null) {
            ALog.e(TAG, "origin empty");
            this.szx = 0;
            this.f15145m = false;
            this.num = 0;
            return;
        }
        this.szx = blockOption.getSzx();
        this.f15145m = blockOption.isM();
        this.num = blockOption.getNum();
    }

    public BlockOption(byte[] bArr) {
        if (bArr == null || bArr.length > 3) {
            ALog.e(TAG, "value emtpy");
            byte b10 = bArr[bArr.length - 1];
            this.szx = b10 & 7;
            this.f15145m = ((b10 >> 3) & 1) == 1;
            int i3 = (b10 & 255) >> 4;
            for (int i10 = 1; i10 < bArr.length; i10++) {
                i3 += (bArr[(bArr.length - i10) - 1] & 255) << ((i10 * 8) - 4);
            }
            this.num = i3;
            return;
        }
        if (bArr.length > 3) {
            ALog.e(TAG, "Block option's length must at most 3 bytes inclusive");
            byte b11 = bArr[bArr.length - 1];
            this.szx = b11 & 7;
            this.f15145m = ((b11 >> 3) & 1) == 1;
            int i11 = (b11 & 255) >> 4;
            for (int i12 = 1; i12 < bArr.length; i12++) {
                i11 += (bArr[(bArr.length - i12) - 1] & 255) << ((i12 * 8) - 4);
            }
            this.num = i11;
            return;
        }
        if (bArr.length == 0) {
            this.szx = 0;
            this.f15145m = false;
            this.num = 0;
            return;
        }
        byte b12 = bArr[bArr.length - 1];
        this.szx = b12 & 7;
        this.f15145m = ((b12 >> 3) & 1) == 1;
        int i13 = (b12 & 255) >> 4;
        for (int i14 = 1; i14 < bArr.length; i14++) {
            i13 += (bArr[(bArr.length - i14) - 1] & 255) << ((i14 * 8) - 4);
        }
        this.num = i13;
    }
}
