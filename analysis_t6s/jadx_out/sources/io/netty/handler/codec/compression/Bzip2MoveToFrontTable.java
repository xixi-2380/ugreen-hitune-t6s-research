package io.netty.handler.codec.compression;

import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.bbpro.params.StatusIndex;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class Bzip2MoveToFrontTable {
    private final byte[] mtf = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31, 32, 33, 34, BinaryMemcacheOpcodes.GATK, BinaryMemcacheOpcodes.GATKQ, 37, 38, 39, 40, 41, 42, 43, HttpConstants.COMMA, 45, 46, 47, 48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 58, 59, Mmi.AU_MMI_AV_REWIND_RELEASE, 61, Mmi.AU_MMI_DEV_SPK_UNMUTE, Utf8.REPLACEMENT_BYTE, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 81, 82, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, Mmi.AU_MMI_DEV_RWS_FACTORY_BY_SPP, Mmi.AU_MMI_ENTER_DUT_FROM_SPP, Mmi.BBLiteCCut.AU_MMI_FORCE_ROLE_SWAP, 94, 95, Mmi.AU_MMI_AUDIO_EQ_NEXT, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, Mmi.AU_MMI_OUTPUT_INDICATION_1, Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, Mmi.AU_MMI_LED2_SWITCH, 110, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, 112, Mmi.AU_MMI_RWS_LINKBACK, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_RWS_DISCONNECT, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, Mmi.AU_MMI_RWS_RESET_TO_DEFAULT, Mmi.AU_MMI_RWS_POWER_OFF, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, Mmi.AU_MMI_RWS_SAVE_CFG, Mmi.AU_MMI_RWS_LOAD_CFG, Mmi.AU_MMI_RWS_SYNC_LK_PRI, Mmi.AU_MMI_RWS_SYNC_LK_SEC, Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT, -128, -127, -126, Mmi.AU_MMI_AUDIO_ANC_APT_ALL_OFF, Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_UP, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN, -121, Mmi.AU_MMI_AUDIO_VAD_CLOSE, Mmi.AU_MMI_AUDIO_DUAL_EFFECT_SWITCH, -118, -117, -116, -115, -114, -113, -112, -111, Mmi.AU_MMI_AUDIO_APT_VOL_UP, Mmi.AU_MMI_AUDIO_APT_VOL_DOWN, Mmi.AU_MMI_AUDIO_APT_VOICE_FOCUS, Mmi.AU_MMI_APT_VOLUME_RWS_SYNC, -106, -105, -104, -103, -102, -101, -100, -99, -98, -97, -96, -95, -94, StatusIndex.STATUS_INDEX_LIGHT_SENSOR, StatusIndex.AVP_RWS_VER, StatusIndex.AVP_MULTI_LINK_STATE, StatusIndex.AVP_PROFILE_CONNECT, StatusIndex.AVP_CONTROL_SET, StatusIndex.AVP_CLICK_SET, -87, -86, StatusIndex.ANC_MODE, -84, -83, -82, -81, Mmi.AU_MMI_ALEXA_WAKEWORD, -79, Mmi.AU_MMI_XIAOAI_WAKEWORD, -77, -76, -75, -74, -73, -72, -71, -70, -69, -68, -67, -66, -65, Mmi.AU_MMI_SD_PLAYBACK_SWITCH, Mmi.AU_MMI_SD_PLAYPACK_PAUSE, Mmi.AU_MMI_SD_PLAYBACK_FWD, Mmi.AU_MMI_SD_PLAYBACK_BWD, Mmi.AU_MMI_SD_PLAYBACK_FWD_PLAYLIST, Mmi.AU_MMI_SD_PLAYBACK_BWD_PLAYLIST, -58, -57, -56, -55, -54, -53, -52, -51, -50, -49, Mmi.AU_MMI_ANC_ON_OFF, Mmi.AU_MMI_LISTENING_MODE_CYCLE, Mmi.AU_MMI_ANC_CYCLE, Mmi.AU_MMI_LIGHT_SENSOR_ON_OFF, Mmi.AU_MMI_AIRPLANE_MODE, -43, -42, -41, -40, -39, -38, -37, -36, -35, -34, -33, -32, -31, -30, -29, -28, -27, -26, -25, -24, -23, -22, -21, -20, -19, -18, -17, Mmi.AU_MMI_START_ROLESWAP, Mmi.AU_MMI_ENTER_SINGLE_MODE, -14, -13, -12, -11, -10, -9, -8, -7, -6, -5, -4, -3, -2, -1};

    public byte indexToFront(int i3) {
        byte[] bArr = this.mtf;
        byte b10 = bArr[i3];
        System.arraycopy(bArr, 0, bArr, 1, i3);
        this.mtf[0] = b10;
        return b10;
    }

    public int valueToFront(byte b10) {
        byte[] bArr = this.mtf;
        int i3 = 0;
        byte b11 = bArr[0];
        if (b10 != b11) {
            bArr[0] = b10;
            while (b10 != b11) {
                i3++;
                byte[] bArr2 = this.mtf;
                byte b12 = bArr2[i3];
                bArr2[i3] = b11;
                b11 = b12;
            }
        }
        return i3;
    }
}
