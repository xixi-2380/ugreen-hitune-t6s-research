package com.baidu.bbalbscesium.e;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f15877a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 81, 82, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, Mmi.AU_MMI_OUTPUT_INDICATION_1, Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, Mmi.AU_MMI_LED2_SWITCH, 110, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, 112, Mmi.AU_MMI_RWS_LINKBACK, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_RWS_DISCONNECT, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, Mmi.AU_MMI_RWS_RESET_TO_DEFAULT, Mmi.AU_MMI_RWS_POWER_OFF, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, 48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 43, 47};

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
}
