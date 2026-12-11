package com.baidu.lbsapi.auth;

import com.realsil.sdk.bbpro.params.Mmi;
import java.io.UnsupportedEncodingException;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f16002a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 81, 82, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, Mmi.AU_MMI_OUTPUT_INDICATION_1, Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, Mmi.AU_MMI_LED2_SWITCH, 110, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, 112, Mmi.AU_MMI_RWS_LINKBACK, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_RWS_DISCONNECT, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, Mmi.AU_MMI_RWS_RESET_TO_DEFAULT, Mmi.AU_MMI_RWS_POWER_OFF, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, 48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 43, 47};

    public static byte[] a(byte[] bArr) {
        return a(bArr, bArr.length);
    }

    public static byte[] a(byte[] bArr, int i3) {
        byte b10;
        int i10;
        int i11 = (i3 / 4) * 3;
        if (i11 == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[i11];
        int i12 = i3;
        int i13 = 0;
        while (true) {
            byte b11 = bArr[i12 - 1];
            b10 = 10;
            if (b11 != 10 && b11 != 13 && b11 != 32 && b11 != 9) {
                if (b11 != 61) {
                    break;
                }
                i13++;
            }
            i12--;
        }
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i14 < i12) {
            byte b12 = bArr[i14];
            if (b12 != b10 && b12 != 13 && b12 != 32 && b12 != 9) {
                if (b12 >= 65 && b12 <= 90) {
                    i10 = b12 - 65;
                } else if (b12 >= 97 && b12 <= 122) {
                    i10 = b12 - 71;
                } else if (b12 >= 48 && b12 <= 57) {
                    i10 = b12 + 4;
                } else if (b12 == 43) {
                    i10 = 62;
                } else {
                    if (b12 != 47) {
                        return null;
                    }
                    i10 = 63;
                }
                i15 = ((byte) i10) | (i15 << 6);
                if (i17 % 4 == 3) {
                    bArr2[i16] = (byte) ((16711680 & i15) >> 16);
                    int i18 = i16 + 2;
                    bArr2[i16 + 1] = (byte) ((65280 & i15) >> 8);
                    i16 += 3;
                    bArr2[i18] = (byte) (i15 & 255);
                }
                i17++;
            }
            i14++;
            b10 = 10;
        }
        if (i13 > 0) {
            int i19 = i15 << (i13 * 6);
            int i20 = i16 + 1;
            bArr2[i16] = (byte) ((i19 & 16711680) >> 16);
            if (i13 == 1) {
                i16 += 2;
                bArr2[i20] = (byte) ((i19 & 65280) >> 8);
            } else {
                i16 = i20;
            }
        }
        byte[] bArr3 = new byte[i16];
        System.arraycopy(bArr2, 0, bArr3, 0, i16);
        return bArr3;
    }

    public static String a(byte[] bArr, String str) throws UnsupportedEncodingException {
        int length = (bArr.length * 4) / 3;
        byte[] bArr2 = new byte[(length / 76) + 3 + length];
        int length2 = bArr.length - (bArr.length % 3);
        int i3 = 0;
        for (int i10 = 0; i10 < length2; i10 += 3) {
            byte[] bArr3 = f16002a;
            bArr2[i3] = bArr3[(bArr[i10] & 255) >> 2];
            int i11 = i10 + 1;
            bArr2[i3 + 1] = bArr3[((bArr[i10] & 3) << 4) | ((bArr[i11] & 255) >> 4)];
            int i12 = i3 + 3;
            int i13 = i10 + 2;
            bArr2[i3 + 2] = bArr3[((bArr[i11] & 15) << 2) | ((bArr[i13] & 255) >> 6)];
            i3 += 4;
            bArr2[i12] = bArr3[bArr[i13] & Utf8.REPLACEMENT_BYTE];
        }
        int length3 = bArr.length % 3;
        if (length3 == 1) {
            byte[] bArr4 = f16002a;
            bArr2[i3] = bArr4[(bArr[length2] & 255) >> 2];
            bArr2[i3 + 1] = bArr4[(bArr[length2] & 3) << 4];
            int i14 = i3 + 3;
            bArr2[i3 + 2] = 61;
            i3 += 4;
            bArr2[i14] = 61;
        } else if (length3 == 2) {
            byte[] bArr5 = f16002a;
            bArr2[i3] = bArr5[(bArr[length2] & 255) >> 2];
            int i15 = (bArr[length2] & 3) << 4;
            int i16 = length2 + 1;
            bArr2[i3 + 1] = bArr5[((bArr[i16] & 255) >> 4) | i15];
            int i17 = i3 + 3;
            bArr2[i3 + 2] = bArr5[(bArr[i16] & 15) << 2];
            i3 += 4;
            bArr2[i17] = 61;
        }
        return new String(bArr2, 0, i3, str);
    }
}
