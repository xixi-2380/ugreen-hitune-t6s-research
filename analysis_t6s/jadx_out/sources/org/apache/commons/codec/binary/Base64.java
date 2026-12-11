package org.apache.commons.codec.binary;

import androidx.compose.foundation.text.o;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.math.BigInteger;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class Base64 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 6;
    private static final int BYTES_PER_ENCODED_BLOCK = 4;
    private static final int BYTES_PER_UNENCODED_BLOCK = 3;
    private static final int MASK_6BITS = 63;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;
    static final byte[] CHUNK_SEPARATOR = {13, 10};
    private static final byte[] STANDARD_ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 81, 82, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, Mmi.AU_MMI_OUTPUT_INDICATION_1, Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, Mmi.AU_MMI_LED2_SWITCH, 110, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, 112, Mmi.AU_MMI_RWS_LINKBACK, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_RWS_DISCONNECT, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, Mmi.AU_MMI_RWS_RESET_TO_DEFAULT, Mmi.AU_MMI_RWS_POWER_OFF, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, 48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 43, 47};
    private static final byte[] URL_SAFE_ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 81, 82, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, Mmi.AU_MMI_OUTPUT_INDICATION_1, Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, Mmi.AU_MMI_LED2_SWITCH, 110, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, 112, Mmi.AU_MMI_RWS_LINKBACK, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_RWS_DISCONNECT, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, Mmi.AU_MMI_RWS_RESET_TO_DEFAULT, Mmi.AU_MMI_RWS_POWER_OFF, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, 48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 45, 95};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, Mmi.AU_MMI_DEV_SPK_UNMUTE, -1, Mmi.AU_MMI_DEV_SPK_UNMUTE, -1, Utf8.REPLACEMENT_BYTE, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 58, 59, Mmi.AU_MMI_AV_REWIND_RELEASE, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31, 32, 33, 34, BinaryMemcacheOpcodes.GATK, BinaryMemcacheOpcodes.GATKQ, 37, 38, 39, 40, 41, 42, 43, HttpConstants.COMMA, 45, 46, 47, 48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP};

    public Base64() {
        this(0);
    }

    public static byte[] decodeBase64(String str) {
        return new Base64().decode(str);
    }

    public static BigInteger decodeInteger(byte[] bArr) {
        return new BigInteger(1, decodeBase64(bArr));
    }

    public static byte[] encodeBase64(byte[] bArr) {
        return encodeBase64(bArr, false);
    }

    public static byte[] encodeBase64Chunked(byte[] bArr) {
        return encodeBase64(bArr, true);
    }

    public static String encodeBase64String(byte[] bArr) {
        return StringUtils.newStringUsAscii(encodeBase64(bArr, false));
    }

    public static byte[] encodeBase64URLSafe(byte[] bArr) {
        return encodeBase64(bArr, false, true);
    }

    public static String encodeBase64URLSafeString(byte[] bArr) {
        return StringUtils.newStringUsAscii(encodeBase64(bArr, false, true));
    }

    public static byte[] encodeInteger(BigInteger bigInteger) {
        if (bigInteger != null) {
            return encodeBase64(toIntegerBytes(bigInteger), false);
        }
        throw new NullPointerException("encodeInteger called with null parameter");
    }

    @Deprecated
    public static boolean isArrayByteBase64(byte[] bArr) {
        return isBase64(bArr);
    }

    public static boolean isBase64(byte b10) {
        if (b10 == 61) {
            return true;
        }
        if (b10 < 0) {
            return false;
        }
        byte[] bArr = DECODE_TABLE;
        return b10 < bArr.length && bArr[b10] != -1;
    }

    public static byte[] toIntegerBytes(BigInteger bigInteger) {
        int iBitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i3 = 1;
        if (bigInteger.bitLength() % 8 != 0 && (bigInteger.bitLength() / 8) + 1 == iBitLength / 8) {
            return byteArray;
        }
        int length = byteArray.length;
        if (bigInteger.bitLength() % 8 == 0) {
            length--;
        } else {
            i3 = 0;
        }
        int i10 = iBitLength / 8;
        int i11 = i10 - length;
        byte[] bArr = new byte[i10];
        System.arraycopy(byteArray, i3, bArr, i11, length);
        return bArr;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void decode(byte[] bArr, int i3, int i10, BaseNCodec.Context context) {
        byte b10;
        if (context.eof) {
            return;
        }
        if (i10 < 0) {
            context.eof = true;
        }
        int i11 = 0;
        while (i11 < i10) {
            byte[] bArrEnsureBufferSize = ensureBufferSize(this.decodeSize, context);
            int i12 = i3 + 1;
            byte b11 = bArr[i3];
            if (b11 == this.pad) {
                context.eof = true;
                break;
            }
            if (b11 >= 0) {
                byte[] bArr2 = DECODE_TABLE;
                if (b11 < bArr2.length && (b10 = bArr2[b11]) >= 0) {
                    int i13 = (context.modulus + 1) % 4;
                    context.modulus = i13;
                    int i14 = (context.ibitWorkArea << 6) + b10;
                    context.ibitWorkArea = i14;
                    if (i13 == 0) {
                        int i15 = context.pos;
                        int i16 = i15 + 1;
                        context.pos = i16;
                        bArrEnsureBufferSize[i15] = (byte) ((i14 >> 16) & 255);
                        int i17 = i15 + 2;
                        context.pos = i17;
                        bArrEnsureBufferSize[i16] = (byte) ((i14 >> 8) & 255);
                        context.pos = i15 + 3;
                        bArrEnsureBufferSize[i17] = (byte) (i14 & 255);
                    }
                }
            }
            i11++;
            i3 = i12;
        }
        if (!context.eof || context.modulus == 0) {
            return;
        }
        byte[] bArrEnsureBufferSize2 = ensureBufferSize(this.decodeSize, context);
        int i18 = context.modulus;
        if (i18 != 1) {
            if (i18 == 2) {
                int i19 = context.ibitWorkArea >> 4;
                context.ibitWorkArea = i19;
                int i20 = context.pos;
                context.pos = i20 + 1;
                bArrEnsureBufferSize2[i20] = (byte) (i19 & 255);
                return;
            }
            if (i18 != 3) {
                throw new IllegalStateException("Impossible modulus " + context.modulus);
            }
            int i21 = context.ibitWorkArea;
            int i22 = i21 >> 2;
            context.ibitWorkArea = i22;
            int i23 = context.pos;
            int i24 = i23 + 1;
            context.pos = i24;
            bArrEnsureBufferSize2[i23] = (byte) ((i21 >> 10) & 255);
            context.pos = i23 + 2;
            bArrEnsureBufferSize2[i24] = (byte) (i22 & 255);
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void encode(byte[] bArr, int i3, int i10, BaseNCodec.Context context) {
        if (context.eof) {
            return;
        }
        if (i10 >= 0) {
            int i11 = 0;
            while (i11 < i10) {
                byte[] bArrEnsureBufferSize = ensureBufferSize(this.encodeSize, context);
                int i12 = (context.modulus + 1) % 3;
                context.modulus = i12;
                int i13 = i3 + 1;
                int i14 = bArr[i3];
                if (i14 < 0) {
                    i14 += 256;
                }
                int i15 = (context.ibitWorkArea << 8) + i14;
                context.ibitWorkArea = i15;
                if (i12 == 0) {
                    int i16 = context.pos;
                    int i17 = i16 + 1;
                    context.pos = i17;
                    byte[] bArr2 = this.encodeTable;
                    bArrEnsureBufferSize[i16] = bArr2[(i15 >> 18) & 63];
                    int i18 = i16 + 2;
                    context.pos = i18;
                    bArrEnsureBufferSize[i17] = bArr2[(i15 >> 12) & 63];
                    int i19 = i16 + 3;
                    context.pos = i19;
                    bArrEnsureBufferSize[i18] = bArr2[(i15 >> 6) & 63];
                    int i20 = i16 + 4;
                    context.pos = i20;
                    bArrEnsureBufferSize[i19] = bArr2[i15 & 63];
                    int i21 = context.currentLinePos + 4;
                    context.currentLinePos = i21;
                    int i22 = this.lineLength;
                    if (i22 > 0 && i22 <= i21) {
                        byte[] bArr3 = this.lineSeparator;
                        System.arraycopy(bArr3, 0, bArrEnsureBufferSize, i20, bArr3.length);
                        context.pos += this.lineSeparator.length;
                        context.currentLinePos = 0;
                    }
                }
                i11++;
                i3 = i13;
            }
            return;
        }
        context.eof = true;
        if (context.modulus == 0 && this.lineLength == 0) {
            return;
        }
        byte[] bArrEnsureBufferSize2 = ensureBufferSize(this.encodeSize, context);
        int i23 = context.pos;
        int i24 = context.modulus;
        if (i24 != 0) {
            if (i24 == 1) {
                int i25 = i23 + 1;
                context.pos = i25;
                byte[] bArr4 = this.encodeTable;
                int i26 = context.ibitWorkArea;
                bArrEnsureBufferSize2[i23] = bArr4[(i26 >> 2) & 63];
                int i27 = i23 + 2;
                context.pos = i27;
                bArrEnsureBufferSize2[i25] = bArr4[(i26 << 4) & 63];
                if (bArr4 == STANDARD_ENCODE_TABLE) {
                    int i28 = i23 + 3;
                    context.pos = i28;
                    byte b10 = this.pad;
                    bArrEnsureBufferSize2[i27] = b10;
                    context.pos = i23 + 4;
                    bArrEnsureBufferSize2[i28] = b10;
                }
            } else {
                if (i24 != 2) {
                    throw new IllegalStateException("Impossible modulus " + context.modulus);
                }
                int i29 = i23 + 1;
                context.pos = i29;
                byte[] bArr5 = this.encodeTable;
                int i30 = context.ibitWorkArea;
                bArrEnsureBufferSize2[i23] = bArr5[(i30 >> 10) & 63];
                int i31 = i23 + 2;
                context.pos = i31;
                bArrEnsureBufferSize2[i29] = bArr5[(i30 >> 4) & 63];
                int i32 = i23 + 3;
                context.pos = i32;
                bArrEnsureBufferSize2[i31] = bArr5[(i30 << 2) & 63];
                if (bArr5 == STANDARD_ENCODE_TABLE) {
                    context.pos = i23 + 4;
                    bArrEnsureBufferSize2[i32] = this.pad;
                }
            }
        }
        int i33 = context.currentLinePos;
        int i34 = context.pos;
        int i35 = (i34 - i23) + i33;
        context.currentLinePos = i35;
        if (this.lineLength <= 0 || i35 <= 0) {
            return;
        }
        byte[] bArr6 = this.lineSeparator;
        System.arraycopy(bArr6, 0, bArrEnsureBufferSize2, i34, bArr6.length);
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

    public boolean isUrlSafe() {
        return this.encodeTable == URL_SAFE_ENCODE_TABLE;
    }

    public Base64(boolean z10) {
        this(76, CHUNK_SEPARATOR, z10);
    }

    public static byte[] decodeBase64(byte[] bArr) {
        return new Base64().decode(bArr);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z10) {
        return encodeBase64(bArr, z10, false);
    }

    public static boolean isBase64(String str) {
        return isBase64(StringUtils.getBytesUtf8(str));
    }

    public Base64(int i3) {
        this(i3, CHUNK_SEPARATOR);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z10, boolean z11) {
        return encodeBase64(bArr, z10, z11, Integer.MAX_VALUE);
    }

    public static boolean isBase64(byte[] bArr) {
        for (int i3 = 0; i3 < bArr.length; i3++) {
            if (!isBase64(bArr[i3]) && !BaseNCodec.isWhiteSpace(bArr[i3])) {
                return false;
            }
        }
        return true;
    }

    public Base64(int i3, byte[] bArr) {
        this(i3, bArr, false);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z10, boolean z11, int i3) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Base64 base64 = z10 ? new Base64(z11) : new Base64(0, CHUNK_SEPARATOR, z11);
        long encodedLength = base64.getEncodedLength(bArr);
        if (encodedLength <= i3) {
            return base64.encode(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + encodedLength + ") than the specified maximum size of " + i3);
    }

    public Base64(int i3, byte[] bArr, boolean z10) {
        super(3, 4, i3, bArr == null ? 0 : bArr.length);
        this.decodeTable = DECODE_TABLE;
        if (bArr != null) {
            if (containsAlphabetOrPad(bArr)) {
                throw new IllegalArgumentException(o.C("lineSeparator must not contain base64 characters: [", StringUtils.newStringUtf8(bArr), "]"));
            }
            if (i3 > 0) {
                this.encodeSize = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.lineSeparator = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.encodeSize = 4;
                this.lineSeparator = null;
            }
        } else {
            this.encodeSize = 4;
            this.lineSeparator = null;
        }
        this.decodeSize = this.encodeSize - 1;
        this.encodeTable = z10 ? URL_SAFE_ENCODE_TABLE : STANDARD_ENCODE_TABLE;
    }
}
