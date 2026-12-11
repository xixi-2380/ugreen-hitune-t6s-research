package org.apache.commons.codec.binary;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class Base32 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 5;
    private static final int BYTES_PER_ENCODED_BLOCK = 8;
    private static final int BYTES_PER_UNENCODED_BLOCK = 5;
    private static final byte[] CHUNK_SEPARATOR = {13, 10};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ};
    private static final byte[] ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 81, 82, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND};
    private static final byte[] HEX_DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31};
    private static final byte[] HEX_ENCODE_TABLE = {48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 81, 82, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS};
    private static final int MASK_5BITS = 31;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;

    public Base32() {
        this(false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0092  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21, types: [int] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v21 */
    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void decode(byte[] bArr, int i3, int i10, BaseNCodec.Context context) {
        ?? r15;
        byte b10;
        if (context.eof) {
            return;
        }
        ?? r3 = 1;
        if (i10 < 0) {
            context.eof = true;
        }
        int i11 = 0;
        int i12 = i3;
        while (i11 < i10) {
            int i13 = i12 + 1;
            byte b11 = bArr[i12];
            if (b11 == this.pad) {
                context.eof = r3;
                break;
            }
            byte[] bArrEnsureBufferSize = ensureBufferSize(this.decodeSize, context);
            if (b11 >= 0) {
                byte[] bArr2 = this.decodeTable;
                if (b11 >= bArr2.length || (b10 = bArr2[b11]) < 0) {
                    r15 = r3;
                } else {
                    int i14 = (context.modulus + r3) % 8;
                    context.modulus = i14;
                    r15 = r3;
                    long j = (context.lbitWorkArea << 5) + ((long) b10);
                    context.lbitWorkArea = j;
                    if (i14 == 0) {
                        int i15 = context.pos;
                        int i16 = i15 + 1;
                        context.pos = i16;
                        bArrEnsureBufferSize[i15] = (byte) ((j >> 32) & 255);
                        int i17 = i15 + 2;
                        context.pos = i17;
                        bArrEnsureBufferSize[i16] = (byte) ((j >> 24) & 255);
                        int i18 = i15 + 3;
                        context.pos = i18;
                        bArrEnsureBufferSize[i17] = (byte) ((j >> 16) & 255);
                        int i19 = i15 + 4;
                        context.pos = i19;
                        bArrEnsureBufferSize[i18] = (byte) ((j >> 8) & 255);
                        context.pos = i15 + 5;
                        bArrEnsureBufferSize[i19] = (byte) (j & 255);
                    }
                }
            } else {
                r15 = r3;
            }
            i11++;
            i12 = i13;
            r3 = r15;
        }
        ?? r16 = r3;
        if (!context.eof || context.modulus < 2) {
            return;
        }
        byte[] bArrEnsureBufferSize2 = ensureBufferSize(this.decodeSize, context);
        switch (context.modulus) {
            case 2:
                int i20 = context.pos;
                context.pos = i20 + 1;
                bArrEnsureBufferSize2[i20] = (byte) ((context.lbitWorkArea >> 2) & 255);
                return;
            case 3:
                int i21 = context.pos;
                context.pos = i21 + 1;
                bArrEnsureBufferSize2[i21] = (byte) ((context.lbitWorkArea >> 7) & 255);
                return;
            case 4:
                long j2 = context.lbitWorkArea;
                long j3 = j2 >> 4;
                context.lbitWorkArea = j3;
                int i22 = context.pos;
                int i23 = i22 + 1;
                context.pos = i23;
                bArrEnsureBufferSize2[i22] = (byte) ((j2 >> 12) & 255);
                context.pos = i22 + 2;
                bArrEnsureBufferSize2[i23] = (byte) (j3 & 255);
                return;
            case 5:
                long j9 = context.lbitWorkArea;
                long j10 = j9 >> (r16 == true ? 1L : 0L);
                context.lbitWorkArea = j10;
                int i24 = context.pos;
                int i25 = i24 + 1;
                context.pos = i25;
                bArrEnsureBufferSize2[i24] = (byte) ((j9 >> 17) & 255);
                int i26 = i24 + 2;
                context.pos = i26;
                bArrEnsureBufferSize2[i25] = (byte) ((j9 >> 9) & 255);
                context.pos = i24 + 3;
                bArrEnsureBufferSize2[i26] = (byte) (j10 & 255);
                return;
            case 6:
                long j11 = context.lbitWorkArea;
                long j12 = j11 >> 6;
                context.lbitWorkArea = j12;
                int i27 = context.pos;
                int i28 = i27 + 1;
                context.pos = i28;
                bArrEnsureBufferSize2[i27] = (byte) ((j11 >> 22) & 255);
                int i29 = i27 + 2;
                context.pos = i29;
                bArrEnsureBufferSize2[i28] = (byte) ((j11 >> 14) & 255);
                context.pos = i27 + 3;
                bArrEnsureBufferSize2[i29] = (byte) (j12 & 255);
                return;
            case 7:
                long j13 = context.lbitWorkArea;
                long j14 = j13 >> 3;
                context.lbitWorkArea = j14;
                int i30 = context.pos;
                int i31 = i30 + 1;
                context.pos = i31;
                bArrEnsureBufferSize2[i30] = (byte) ((j13 >> 27) & 255);
                int i32 = i30 + 2;
                context.pos = i32;
                bArrEnsureBufferSize2[i31] = (byte) ((j13 >> 19) & 255);
                int i33 = i30 + 3;
                context.pos = i33;
                bArrEnsureBufferSize2[i32] = (byte) ((j13 >> 11) & 255);
                context.pos = i30 + 4;
                bArrEnsureBufferSize2[i33] = (byte) (j14 & 255);
                return;
            default:
                throw new IllegalStateException("Impossible modulus " + context.modulus);
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void encode(byte[] bArr, int i3, int i10, BaseNCodec.Context context) {
        int i11;
        if (context.eof) {
            return;
        }
        int i12 = 1;
        if (i10 >= 0) {
            int i13 = i3;
            int i14 = 0;
            while (i14 < i10) {
                byte[] bArrEnsureBufferSize = ensureBufferSize(this.encodeSize, context);
                int i15 = (context.modulus + i12) % 5;
                context.modulus = i15;
                int i16 = i13 + 1;
                int i17 = bArr[i13];
                if (i17 < 0) {
                    i17 += 256;
                }
                long j = (context.lbitWorkArea << 8) + ((long) i17);
                context.lbitWorkArea = j;
                if (i15 == 0) {
                    int i18 = context.pos;
                    int i19 = i18 + 1;
                    context.pos = i19;
                    byte[] bArr2 = this.encodeTable;
                    bArrEnsureBufferSize[i18] = bArr2[((int) (j >> 35)) & 31];
                    int i20 = i18 + 2;
                    context.pos = i20;
                    i11 = i16;
                    bArrEnsureBufferSize[i19] = bArr2[((int) (j >> 30)) & 31];
                    int i21 = i18 + 3;
                    context.pos = i21;
                    bArrEnsureBufferSize[i20] = bArr2[((int) (j >> 25)) & 31];
                    int i22 = i18 + 4;
                    context.pos = i22;
                    bArrEnsureBufferSize[i21] = bArr2[((int) (j >> 20)) & 31];
                    int i23 = i18 + 5;
                    context.pos = i23;
                    bArrEnsureBufferSize[i22] = bArr2[((int) (j >> 15)) & 31];
                    int i24 = i18 + 6;
                    context.pos = i24;
                    bArrEnsureBufferSize[i23] = bArr2[((int) (j >> 10)) & 31];
                    int i25 = i18 + 7;
                    context.pos = i25;
                    bArrEnsureBufferSize[i24] = bArr2[((int) (j >> 5)) & 31];
                    int i26 = i18 + 8;
                    context.pos = i26;
                    bArrEnsureBufferSize[i25] = bArr2[((int) j) & 31];
                    int i27 = context.currentLinePos + 8;
                    context.currentLinePos = i27;
                    int i28 = this.lineLength;
                    if (i28 > 0 && i28 <= i27) {
                        byte[] bArr3 = this.lineSeparator;
                        System.arraycopy(bArr3, 0, bArrEnsureBufferSize, i26, bArr3.length);
                        context.pos += this.lineSeparator.length;
                        context.currentLinePos = 0;
                    }
                } else {
                    i11 = i16;
                }
                i14++;
                i13 = i11;
                i12 = 1;
            }
            return;
        }
        context.eof = true;
        if (context.modulus == 0 && this.lineLength == 0) {
            return;
        }
        byte[] bArrEnsureBufferSize2 = ensureBufferSize(this.encodeSize, context);
        int i29 = context.pos;
        int i30 = context.modulus;
        if (i30 != 0) {
            if (i30 == 1) {
                int i31 = i29 + 1;
                context.pos = i31;
                byte[] bArr4 = this.encodeTable;
                long j2 = context.lbitWorkArea;
                bArrEnsureBufferSize2[i29] = bArr4[((int) (j2 >> 3)) & 31];
                int i32 = i29 + 2;
                context.pos = i32;
                bArrEnsureBufferSize2[i31] = bArr4[((int) (j2 << 2)) & 31];
                int i33 = i29 + 3;
                context.pos = i33;
                byte b10 = this.pad;
                bArrEnsureBufferSize2[i32] = b10;
                int i34 = i29 + 4;
                context.pos = i34;
                bArrEnsureBufferSize2[i33] = b10;
                int i35 = i29 + 5;
                context.pos = i35;
                bArrEnsureBufferSize2[i34] = b10;
                int i36 = i29 + 6;
                context.pos = i36;
                bArrEnsureBufferSize2[i35] = b10;
                int i37 = i29 + 7;
                context.pos = i37;
                bArrEnsureBufferSize2[i36] = b10;
                context.pos = i29 + 8;
                bArrEnsureBufferSize2[i37] = b10;
            } else if (i30 == 2) {
                int i38 = i29 + 1;
                context.pos = i38;
                byte[] bArr5 = this.encodeTable;
                long j3 = context.lbitWorkArea;
                bArrEnsureBufferSize2[i29] = bArr5[((int) (j3 >> 11)) & 31];
                int i39 = i29 + 2;
                context.pos = i39;
                bArrEnsureBufferSize2[i38] = bArr5[((int) (j3 >> 6)) & 31];
                int i40 = i29 + 3;
                context.pos = i40;
                bArrEnsureBufferSize2[i39] = bArr5[((int) (j3 >> 1)) & 31];
                int i41 = i29 + 4;
                context.pos = i41;
                bArrEnsureBufferSize2[i40] = bArr5[((int) (j3 << 4)) & 31];
                int i42 = i29 + 5;
                context.pos = i42;
                byte b11 = this.pad;
                bArrEnsureBufferSize2[i41] = b11;
                int i43 = i29 + 6;
                context.pos = i43;
                bArrEnsureBufferSize2[i42] = b11;
                int i44 = i29 + 7;
                context.pos = i44;
                bArrEnsureBufferSize2[i43] = b11;
                context.pos = i29 + 8;
                bArrEnsureBufferSize2[i44] = b11;
            } else if (i30 == 3) {
                int i45 = i29 + 1;
                context.pos = i45;
                byte[] bArr6 = this.encodeTable;
                long j9 = context.lbitWorkArea;
                bArrEnsureBufferSize2[i29] = bArr6[((int) (j9 >> 19)) & 31];
                int i46 = i29 + 2;
                context.pos = i46;
                bArrEnsureBufferSize2[i45] = bArr6[((int) (j9 >> 14)) & 31];
                int i47 = i29 + 3;
                context.pos = i47;
                bArrEnsureBufferSize2[i46] = bArr6[((int) (j9 >> 9)) & 31];
                int i48 = i29 + 4;
                context.pos = i48;
                bArrEnsureBufferSize2[i47] = bArr6[((int) (j9 >> 4)) & 31];
                int i49 = i29 + 5;
                context.pos = i49;
                bArrEnsureBufferSize2[i48] = bArr6[((int) (j9 << 1)) & 31];
                int i50 = i29 + 6;
                context.pos = i50;
                byte b12 = this.pad;
                bArrEnsureBufferSize2[i49] = b12;
                int i51 = i29 + 7;
                context.pos = i51;
                bArrEnsureBufferSize2[i50] = b12;
                context.pos = i29 + 8;
                bArrEnsureBufferSize2[i51] = b12;
            } else {
                if (i30 != 4) {
                    throw new IllegalStateException("Impossible modulus " + context.modulus);
                }
                int i52 = i29 + 1;
                context.pos = i52;
                byte[] bArr7 = this.encodeTable;
                long j10 = context.lbitWorkArea;
                bArrEnsureBufferSize2[i29] = bArr7[((int) (j10 >> 27)) & 31];
                int i53 = i29 + 2;
                context.pos = i53;
                bArrEnsureBufferSize2[i52] = bArr7[((int) (j10 >> 22)) & 31];
                int i54 = i29 + 3;
                context.pos = i54;
                bArrEnsureBufferSize2[i53] = bArr7[((int) (j10 >> 17)) & 31];
                int i55 = i29 + 4;
                context.pos = i55;
                bArrEnsureBufferSize2[i54] = bArr7[((int) (j10 >> 12)) & 31];
                int i56 = i29 + 5;
                context.pos = i56;
                bArrEnsureBufferSize2[i55] = bArr7[((int) (j10 >> 7)) & 31];
                int i57 = i29 + 6;
                context.pos = i57;
                bArrEnsureBufferSize2[i56] = bArr7[((int) (j10 >> 2)) & 31];
                int i58 = i29 + 7;
                context.pos = i58;
                bArrEnsureBufferSize2[i57] = bArr7[((int) (j10 << 3)) & 31];
                context.pos = i29 + 8;
                bArrEnsureBufferSize2[i58] = this.pad;
            }
        }
        int i59 = context.currentLinePos;
        int i60 = context.pos;
        int i61 = (i60 - i29) + i59;
        context.currentLinePos = i61;
        if (this.lineLength <= 0 || i61 <= 0) {
            return;
        }
        byte[] bArr8 = this.lineSeparator;
        System.arraycopy(bArr8, 0, bArrEnsureBufferSize2, i60, bArr8.length);
        context.pos += this.lineSeparator.length;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public boolean isInAlphabet(byte b10) {
        if (b10 < 0) {
            return false;
        }
        byte[] bArr = this.decodeTable;
        return b10 < bArr.length && bArr[b10] != -1;
    }

    public Base32(byte b10) {
        this(false, b10);
    }

    public Base32(boolean z10) {
        this(0, null, z10, (byte) 61);
    }

    public Base32(boolean z10, byte b10) {
        this(0, null, z10, b10);
    }

    public Base32(int i3) {
        this(i3, CHUNK_SEPARATOR);
    }

    public Base32(int i3, byte[] bArr) {
        this(i3, bArr, false, (byte) 61);
    }

    public Base32(int i3, byte[] bArr, boolean z10) {
        this(i3, bArr, z10, (byte) 61);
    }

    public Base32(int i3, byte[] bArr, boolean z10, byte b10) {
        super(5, 8, i3, bArr == null ? 0 : bArr.length, b10);
        if (z10) {
            this.encodeTable = HEX_ENCODE_TABLE;
            this.decodeTable = HEX_DECODE_TABLE;
        } else {
            this.encodeTable = ENCODE_TABLE;
            this.decodeTable = DECODE_TABLE;
        }
        if (i3 <= 0) {
            this.encodeSize = 8;
            this.lineSeparator = null;
        } else if (bArr != null) {
            if (!containsAlphabetOrPad(bArr)) {
                this.encodeSize = bArr.length + 8;
                byte[] bArr2 = new byte[bArr.length];
                this.lineSeparator = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                throw new IllegalArgumentException(o.C("lineSeparator must not contain Base32 characters: [", StringUtils.newStringUtf8(bArr), "]"));
            }
        } else {
            throw new IllegalArgumentException(d1.m(i3, "lineLength ", " > 0, but lineSeparator is null"));
        }
        this.decodeSize = this.encodeSize - 1;
        if (isInAlphabet(b10) || BaseNCodec.isWhiteSpace(b10)) {
            throw new IllegalArgumentException("pad must not be in alphabet or whitespace");
        }
    }
}
