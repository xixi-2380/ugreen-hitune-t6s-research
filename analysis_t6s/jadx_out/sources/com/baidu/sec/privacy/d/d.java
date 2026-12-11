package com.baidu.sec.privacy.d;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.bbpro.params.StatusIndex;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okio.Utf8;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f19155a = new String(b.a(new byte[]{77, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, 65, Mmi.AU_MMI_RWS_SYNC_RINGTONE, 77, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, 73, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, 77, 68, 73, 61})).concat(new String(b.a(new byte[]{Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, 71, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, 82, 112, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, 73, 61})));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f19156b;
    public final Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PublicKey f19157d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class a {
        public static byte[] a(String str, String str2, byte[] bArr) throws Exception {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(str.getBytes()));
            return cipher.doFinal(bArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {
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
                    i16 = ((byte) i10) | (i16 << 6);
                    if (i17 % 4 == 3) {
                        bArr2[i15] = (byte) ((16711680 & i16) >> 16);
                        int i18 = i15 + 2;
                        bArr2[i15 + 1] = (byte) ((65280 & i16) >> 8);
                        i15 += 3;
                        bArr2[i18] = (byte) (i16 & 255);
                    }
                    i17++;
                }
                i14++;
                b10 = 10;
            }
            if (i13 > 0) {
                int i19 = i16 << (i13 * 6);
                int i20 = i15 + 1;
                bArr2[i15] = (byte) ((i19 & 16711680) >> 16);
                if (i13 == 1) {
                    i15 += 2;
                    bArr2[i20] = (byte) ((i19 & 65280) >> 8);
                } else {
                    i15 = i20;
                }
            }
            byte[] bArr3 = new byte[i15];
            System.arraycopy(bArr2, 0, bArr3, 0, i15);
            return bArr3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ApplicationInfo f19158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f19159b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f19160d;

        public /* synthetic */ c(com.baidu.sec.privacy.d.e eVar) {
            this();
        }

        public c() {
            this.c = 0;
            this.f19160d = false;
            this.f19159b = false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.d.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0112d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f19161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f19162b;
        public int c = 0;

        public static boolean a(int i3) {
            return i3 >= 14;
        }

        public String c() {
            String str = this.f19162b;
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return o.u(new StringBuilder(), this.f19161a, "|", str);
        }

        public static C0112d b(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                String str2 = "0";
                String strOptString = "0";
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!d.b("ZGV2aWNlaWQ=").equals(next) && !d.b("dmVy").equals(next)) {
                        strOptString = jSONObject.optString(next, "0");
                    }
                }
                String string = jSONObject.getString(d.b("ZGV2aWNlaWQ="));
                jSONObject.getInt(d.b("dmVy"));
                int length = TextUtils.isEmpty(strOptString) ? 0 : strOptString.length();
                if (!TextUtils.isEmpty(string)) {
                    C0112d c0112d = new C0112d();
                    c0112d.f19161a = string;
                    c0112d.c = length;
                    if (length >= 14) {
                        return c0112d;
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        str2 = strOptString;
                    }
                    c0112d.f19162b = str2;
                    return c0112d;
                }
            } catch (Exception e10) {
                com.baidu.sec.privacy.d.c.a(e10);
            }
            return null;
        }

        public boolean a() {
            return a(this.f19162b);
        }

        public static boolean a(String str) {
            return TextUtils.isEmpty(str);
        }

        public static C0112d a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            C0112d c0112d = new C0112d();
            c0112d.f19161a = str;
            int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
            c0112d.c = length;
            if (length >= 14) {
                return c0112d;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "0";
            }
            c0112d.f19162b = str2;
            return c0112d;
        }

        public boolean b() {
            return a(this.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class e {
        public static byte[] a() {
            return new byte[]{48, -126, 3, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, 48, -126, 2, 75, -96, 3, 2, 1, 2, 2, 4, Mmi.AU_MMI_MIC_SWITCH, StatusIndex.STATUS_INDEX_LIGHT_SENSOR, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, 48, 13, 6, 9, 42, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN, 72, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN, -9, 13, 1, 1, 11, 5, 0, 48, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, 49, 11, 48, 9, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, 6, 19, 2, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, 110, 49, 16, 48, 14, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, 8, 19, 7, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_OUTPUT_INDICATION_3, 110, Mmi.AU_MMI_OUTPUT_INDICATION_1, 49, 16, 48, 14, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, 7, 19, 7, Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, 110, 49, 14, 48, 12, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, 10, 19, 5, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, 49, 14, 48, 12, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, 11, 19, 5, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, 49, 14, 48, 12, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, 3, 19, 5, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, 48, 32, BinaryMemcacheOpcodes.QUITQ, 13, 49, Mmi.AU_MMI_AV_BWD, 49, 48, Mmi.AU_MMI_AV_PLAY_PAUSE, 49, 48, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, BinaryMemcacheOpcodes.FLUSHQ, 15, Mmi.AU_MMI_AV_PLAY_PAUSE, 48, Mmi.AU_MMI_AV_REWIND, 48, 48, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMAU_MMI_AV_FWD, 48, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, 48, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, 49, 11, 48, 9, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, 6, 19, 2, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, 110, 49, 16, 48, 14, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, 8, 19, 7, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_OUTPUT_INDICATION_3, 110, Mmi.AU_MMI_OUTPUT_INDICATION_1, 49, 16, 48, 14, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, 7, 19, 7, Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, 110, 49, 14, 48, 12, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, 10, 19, 5, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, 49, 14, 48, 12, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, 11, 19, 5, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, 49, 14, 48, 12, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, 3, 19, 5, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, 48, -126, 1, 34, 48, 13, 6, 9, 42, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN, 72, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN, -9, 13, 1, 1, 1, 5, 0, 3, -126, 1, 15, 0, 48, -126, 1, 10, 2, -126, 1, 1, 0, -86, StatusIndex.AVP_MULTI_LINK_STATE, -2, -41, Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT, 37, -25, -33, Mmi.BBLiteCCut.AU_MMI_FORCE_ROLE_SWAP, Mmi.AU_MMI_AV_STOP, -73, 32, -81, 61, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, 37, Mmi.AU_MMI_RWS_SYNC_LK_SEC, 14, Mmi.AU_MMI_AUDIO_ANC_APT_ALL_OFF, Mmi.AU_MMI_RWS_SYNC_LK_PRI, -55, -29, 34, Mmi.AU_MMI_SD_PLAYBACK_FWD_PLAYLIST, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, -67, Mmi.AU_MMI_ANC_CYCLE, Mmi.AU_MMI_RWS_SYNC_LK_PRI, StatusIndex.STATUS_INDEX_LIGHT_SENSOR, -67, -27, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_AV_FASTFORWARD, BinaryMemcacheOpcodes.GATK, 0, -6, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, 67, -116, 43, -24, BinaryMemcacheOpcodes.PREPENDQ, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, -5, 33, 27, -105, 49, 76, -70, -32, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_ANC_ON_OFF, 67, 69, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, -111, -81, Mmi.BBLiteCCut.AU_MMI_FORCE_ROLE_SWAP, -103, -18, 17, Mmi.AU_MMI_AV_REWIND, 81, -34, Mmi.AU_MMI_ALEXA_WAKEWORD, -76, -13, -84, 6, Mmi.AU_MMI_DEV_RWS_FACTORY_BY_SPP, 10, 48, -56, -1, 45, 9, BinaryMemcacheOpcodes.QUITQ, 34, 6, Mmi.AU_MMI_OUTPUT_INDICATION_1, BinaryMemcacheOpcodes.GATK, -51, BinaryMemcacheOpcodes.GAT, 70, -19, -51, 20, -39, -43, -97, 75, BinaryMemcacheOpcodes.QUITQ, Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH, -101, -71, -75, Mmi.AU_MMI_APT_VOLUME_RWS_SYNC, StatusIndex.AVP_CLICK_SET, -13, -71, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, -76, Mmi.AU_MMI_AUDIO_DUAL_EFFECT_SWITCH, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMI_ALEXA_WAKEWORD, Mmi.AU_MMI_RWS_RESET_TO_DEFAULT, -128, -12, Mmi.AU_MMI_AUDIO_APT_VOICE_FOCUS, Mmi.AU_MMI_NFC_DETECT, -29, -27, Mmi.AU_MMI_AV_REWIND_RELEASE, Mmi.AU_MMI_AUDIO_DUAL_EFFECT_SWITCH, -74, 110, 61, Mmi.AU_MMI_AV_STOP, -22, Mmi.AU_MMI_AV_BWD, 66, -99, Mmi.AU_MMI_LIGHT_SENSOR_ON_OFF, -25, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, -121, BinaryMemcacheOpcodes.APPENDQ, -72, Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT, 3, Mmi.AU_MMI_AV_STOP, -100, Mmi.AU_MMI_AV_EQ_MODE_DOWN, StatusIndex.AVP_PROFILE_CONNECT, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_SD_PLAYBACK_BWD_PLAYLIST, -117, 74, -71, Mmi.AU_MMI_RWS_SYNC_RINGTONE, 59, 19, -8, Mmi.AU_MMI_AUDIO_APT_VOL_DOWN, 33, -14, 76, -105, -127, -23, 5, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, -82, 22, -99, Mmi.AU_MMI_AV_STOP, 78, -26, 77, -52, -29, Mmi.AU_MMI_RWS_SYNC_RINGTONE, 42, -76, 20, 2, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, -76, 2, Mmi.AU_MMI_XIAOAI_WAKEWORD, StatusIndex.AVP_PROFILE_CONNECT, -54, 81, Mmi.AU_MMI_RWS_DISCONNECT, 82, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_RWS_LOAD_CFG, -83, Mmi.AU_MMI_AUDIO_EQ_NEXT, 20, -40, -118, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, -70, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, -33, Mmi.AU_MMI_AUDIO_APT_VOL_UP, 12, Mmi.AU_MMI_ENTER_SINGLE_MODE, 38, 34, Mmi.AU_MMI_AUDIO_ANC_APT_ALL_OFF, -116, 69, -54, -103, Mmi.AU_MMI_AUDIO_APT_VOL_DOWN, Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH, BinaryMemcacheOpcodes.PREPENDQ, 94, StatusIndex.AVP_CONTROL_SET, -98, -11, -66, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, 48, -68, -51, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_SD_PLAYBACK_FWD_PLAYLIST, 12, Mmi.AU_MMI_RWS_CANCEL_PAIRING, -71, Mmi.AU_MMI_RWS_POWER_OFF, 49, -31, -65, Mmi.AU_MMI_RWS_LINKBACK, -99, 3, StatusIndex.AVP_PROFILE_CONNECT, 79, StatusIndex.AVP_CLICK_SET, -38, -87, -25, -38, 41, 110, -25, BinaryMemcacheOpcodes.GAT, 49, Mmi.AU_MMI_RWS_LOAD_CFG, -76, StatusIndex.AVP_MULTI_LINK_STATE, 77, -11, StatusIndex.AVP_PROFILE_CONNECT, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_SD_PLAYPACK_PAUSE, Mmi.AU_MMI_RWS_RESET_TO_DEFAULT, -22, -5, Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH, 19, 22, -74, -75, 78, BinaryMemcacheOpcodes.TOUCH, 47, -69, 2, 3, 1, 0, 1, StatusIndex.STATUS_INDEX_LIGHT_SENSOR, 33, 48, 31, 48, BinaryMemcacheOpcodes.GAT, 6, 3, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, BinaryMemcacheOpcodes.GAT, 14, 4, 22, 4, 20, -41, Mmi.AU_MMI_AUDIO_APT_VOICE_FOCUS, 33, -126, -103, BinaryMemcacheOpcodes.GATK, Mmi.AU_MMI_RWS_DISCONNECT, -83, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, 110, -39, 110, Mmi.AU_MMI_AUDIO_ANC_APT_ALL_OFF, -118, -69, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, -103, BinaryMemcacheOpcodes.GATQ, 12, -53, 48, 13, 6, 9, 42, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN, 72, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN, -9, 13, 1, 1, 11, 5, 0, 3, -126, 1, 1, 0, 0, -117, 0, -28, Mmi.AU_MMI_AV_STOP, BinaryMemcacheOpcodes.PREPENDQ, -4, Mmi.AU_MMI_ENTER_SINGLE_MODE, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT, 14, -101, Mmi.AU_MMI_ANC_ON_OFF, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_RWS_DISCONNECT, -53, -72, -22, 4, -83, 49, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_ENTER_SINGLE_MODE, Mmi.AU_MMI_AIRPLANE_MODE, -116, -105, 19, 65, -32, 65, Mmi.AU_MMI_ENTER_DUT_FROM_SPP, 21, Mmi.AU_MMI_AV_STOP, 61, -21, -74, 71, Mmi.AU_MMI_DEV_RWS_FACTORY_BY_SPP, 64, 75, -72, Mmi.AU_MMI_ANC_ON_OFF, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, 17, Mmi.AU_MMI_AUDIO_VAD_CLOSE, -23, -68, Mmi.AU_MMI_AV_STOP, BinaryMemcacheOpcodes.QUITQ, -104, Mmi.AU_MMI_AUDIO_EQ_SWITCH, 65, -30, Mmi.AU_MMI_LED2_SWITCH, -6, 46, Mmi.AU_MMI_AIRPLANE_MODE, Mmi.AU_MMI_ANC_CYCLE, -73, -54, -55, Utf8.REPLACEMENT_BYTE, 77, -54, -11, -51, 27, -1, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.AU_MMI_ALEXA_WAKEWORD, BinaryMemcacheOpcodes.TOUCH, StatusIndex.AVP_CONTROL_SET, BinaryMemcacheOpcodes.GAT, -20, 49, -8, Mmi.AU_MMI_AV_EQ_MODE_DOWN, -7, -30, 61, Mmi.AU_MMI_AUDIO_APT_VOICE_FOCUS, -6, Mmi.AU_MMI_SD_PLAYBACK_FWD_PLAYLIST, Mmi.AU_MMI_RWS_LINKBACK, 45, -32, StatusIndex.STATUS_INDEX_LIGHT_SENSOR, 19, Mmi.AU_MMI_SD_PLAYBACK_FWD, StatusIndex.AVP_CONTROL_SET, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_DEV_RWS_FACTORY_BY_SPP, Mmi.AU_MMI_AUDIO_EQ_NEXT, Mmi.AU_MMI_ANC_ON_OFF, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, Mmi.AU_MMI_SD_PLAYBACK_BWD_PLAYLIST, 46, Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, StatusIndex.AVP_CLICK_SET, Mmi.AU_MMI_AV_STOP, -39, 40, -36, -113, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, StatusIndex.AVP_RWS_VER, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.GATQ, 94, -13, Mmi.AU_MMI_ENTER_SINGLE_MODE, -57, 59, -21, -111, Mmi.AU_MMI_OUTPUT_INDICATION_2, -50, -3, -121, StatusIndex.AVP_PROFILE_CONNECT, -43, 61, Mmi.AU_MMI_OUTPUT_INDICATION_3, -3, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 69, Mmi.AU_MMI_AV_STOP, -3, -31, Mmi.AU_MMI_OUTPUT_INDICATION_3, -12, 19, 77, -82, Mmi.AU_MMI_AUDIO_VAD_CLOSE, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, Mmi.AU_MMI_SD_PLAYPACK_PAUSE, -126, 46, -43, 14, -56, 21, 47, Utf8.REPLACEMENT_BYTE, -104, -7, Mmi.AU_MMI_RWS_LINKBACK, Mmi.AU_MMI_AV_EQ_MODE_DOWN, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, -9, -12, -101, Mmi.AU_MMI_AUDIO_EQ_SWITCH, -77, Mmi.AU_MMI_SD_PLAYBACK_SWITCH, Mmi.AU_MMI_DEV_RWS_FACTORY_BY_SPP, -104, Mmi.AU_MMI_SD_PLAYBACK_BWD, 0, -7, -72, -19, 75, 12, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT, -115, Mmi.AU_MMI_ANC_CYCLE, -99, -111, StatusIndex.STATUS_INDEX_LIGHT_SENSOR, -67, -42, -66, 32, 81, 70, Mmi.AU_MMI_LED2_SWITCH, -57, 10, 19, -49, Mmi.AU_MMI_AIRPLANE_MODE, 59, 21, 31, Mmi.AU_MMI_SD_PLAYBACK_BWD, Mmi.AU_MMI_SD_PLAYBACK_BWD_PLAYLIST, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, -14, 43, 73, StatusIndex.AVP_CLICK_SET, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, -58, Mmi.AU_MMI_ANC_CYCLE, 46, 66, 41, -2, -70, -6, -42, Mmi.AU_MMI_OUTPUT_INDICATION_1, 8, 4, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, 110, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN, 68, -86, Mmi.AU_MMI_DEV_SPK_UNMUTE, -68, 13, -117, BinaryMemcacheOpcodes.GATK, -52, -6, Mmi.AU_MMI_MIC_SWITCH, StatusIndex.AVP_MULTI_LINK_STATE, Mmi.AU_MMI_DEV_RWS_FACTORY_BY_SPP, Mmi.AU_MMI_SD_PLAYBACK_FWD, -56, -26, -41, Mmi.AU_MMI_AUDIO_APT_VOL_DOWN, 68, -102, -43, -29, Mmi.AU_MMI_RWS_LINKBACK, 43, -126, -127, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, Mmi.AU_MMI_LISTENING_MODE_CYCLE, -30, -96, -2, 78, HttpConstants.COMMA, StatusIndex.AVP_RWS_VER, -38, Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH, -102, 73, -105, -66, 5, StatusIndex.ANC_MODE, -7, Mmi.AU_MMI_AV_EQ_MODE_UP};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class f {
        public static byte[] a(byte[] bArr) {
            try {
                return MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1).digest(bArr);
            } catch (Exception e10) {
                d.a(e10);
                return new byte[0];
            }
        }
    }

    public d(Context context) throws Throwable {
        this.c = context.getApplicationContext();
        a();
    }

    public static void a(Throwable th) {
    }

    public final C0112d d() throws Throwable {
        File file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid2");
        if (!file.exists()) {
            return null;
        }
        String strA = a(file);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        try {
            String str = f19155a;
            return C0112d.b(new String(a.a(str, str, b.a(strA.getBytes()))));
        } catch (Exception e10) {
            a(e10);
            return null;
        }
    }

    public final boolean e(String str) {
        return this.c.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    public final C0112d f(String str) {
        String str2;
        String str3 = "";
        File file = new File(Environment.getExternalStorageDirectory(), "baidu/.cuid");
        if (!file.exists()) {
            file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid");
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append("\r\n");
                a(e);
                return C0112d.a(str3, str2);
            }
            bufferedReader.close();
            String str4 = f19155a;
            String[] strArrSplit = new String(a.a(str4, str4, b.a(sb2.toString().getBytes()))).split("=");
            if (strArrSplit == null || strArrSplit.length != 2) {
                str2 = "";
            } else {
                str2 = strArrSplit[0];
                try {
                    str3 = strArrSplit[1];
                } catch (Exception e10) {
                    e = e10;
                    a(e);
                }
            }
        } catch (Exception e11) {
            e = e11;
            str2 = "";
        }
        return C0112d.a(str3, str2);
    }

    public final String g(String str) {
        return "0";
    }

    public static String a(Context context) {
        C0112d c0112dB = b(context);
        return c0112dB != null ? c0112dB.c() : "";
    }

    public static String b(String str) {
        return new String(b.a(str.getBytes()));
    }

    public final C0112d c() {
        return C0112d.a(d("com.baidu.deviceid"), d("bd_setting_i"));
    }

    public static C0112d b(Context context) {
        return new d(context).b();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a() throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Exception e10;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            try {
                try {
                    byteArrayInputStream = new ByteArrayInputStream(e.a());
                    try {
                        this.f19157d = CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream).getPublicKey();
                        byteArrayInputStream.close();
                    } catch (Exception e11) {
                        e10 = e11;
                        a(e10);
                        if (byteArrayInputStream != null) {
                            byteArrayInputStream.close();
                        }
                    }
                } catch (Throwable th) {
                    ByteArrayInputStream byteArrayInputStream3 = byteArrayInputStream;
                    th = th;
                    byteArrayInputStream2 = byteArrayInputStream3;
                    if (byteArrayInputStream2 != null) {
                        try {
                            byteArrayInputStream2.close();
                        } catch (Exception e12) {
                            a(e12);
                        }
                    }
                    throw th;
                }
            } catch (Exception e13) {
                byteArrayInputStream = null;
                e10 = e13;
            } catch (Throwable th2) {
                th = th2;
                if (byteArrayInputStream2 != null) {
                    byteArrayInputStream2.close();
                }
                throw th;
            }
        } catch (Exception e14) {
            a(e14);
        }
    }

    public final C0112d b() throws Throwable {
        List<c> listA = a(new Intent("com.baidu.intent.action.GALAXY").setPackage(this.c.getPackageName()), true);
        boolean z10 = false;
        if (listA == null || listA.size() == 0) {
            for (int i3 = 0; i3 < 3; i3++) {
            }
        } else {
            boolean z11 = listA.get(0).f19160d;
            if (!z11) {
                for (int i10 = 0; i10 < 3; i10++) {
                }
            }
            z10 = z11;
        }
        File file = new File(this.c.getFilesDir(), "libcuid.so");
        C0112d c0112dB = file.exists() ? C0112d.b(a(a(file))) : null;
        if (c0112dB == null) {
            f19156b |= 16;
            List<c> listA2 = a(new Intent("com.baidu.intent.action.GALAXY"), z10);
            if (listA2 != null) {
                File filesDir = this.c.getFilesDir();
                String name = "files".equals(filesDir.getName()) ? "files" : filesDir.getName();
                for (c cVar : listA2) {
                    if (!cVar.f19159b) {
                        File file2 = new File(new File(cVar.f19158a.dataDir, name), "libcuid.so");
                        if (file2.exists() && (c0112dB = C0112d.b(a(a(file2)))) != null) {
                            break;
                        }
                    }
                }
            }
        }
        if (c0112dB == null) {
            c0112dB = C0112d.b(a(d("com.baidu.deviceid.v2")));
        }
        boolean zE = e(PermissionConfig.READ_EXTERNAL_STORAGE);
        if (c0112dB == null && zE) {
            f19156b |= 2;
            c0112dB = d();
        }
        if (c0112dB == null) {
            f19156b |= 8;
            c0112dB = c();
        }
        if (c0112dB == null && zE) {
            f19156b |= 1;
            c0112dB = f(g(""));
        }
        a(c0112dB);
        return c0112dB;
    }

    public final String d(String str) {
        try {
            return Settings.System.getString(this.c.getContentResolver(), str);
        } catch (Exception e10) {
            a(e10);
            return null;
        }
    }

    public static String a(byte[] bArr) {
        if (bArr != null) {
            String strM = "";
            for (byte b10 : bArr) {
                String hexString = Integer.toHexString(b10 & 255);
                if (hexString.length() == 1) {
                    strM = o.o(strM, "0", hexString);
                } else {
                    strM = o.m(strM, hexString);
                }
            }
            return strM.toLowerCase();
        }
        throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str2 = f19155a;
            return new String(a.a(str2, str2, b.a(str.getBytes())));
        } catch (Exception e10) {
            a(e10);
            return "";
        }
    }

    public final String[] a(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            strArr[i3] = a(f.a(signatureArr[i3].toByteArray()));
        }
        return strArr;
    }

    public static byte[] a(byte[] bArr, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, publicKey);
        return cipher.doFinal(bArr);
    }

    public final List<c> a(Intent intent, boolean z10) {
        byte[] bArrA;
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = this.c.getPackageManager();
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null) {
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && activityInfo.applicationInfo != null) {
                    try {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        Bundle bundle = packageManager.getReceiverInfo(new ComponentName(activityInfo2.packageName, activityInfo2.name), 128).metaData;
                        if (bundle != null) {
                            String string = bundle.getString("galaxy_data");
                            if (!TextUtils.isEmpty(string)) {
                                byte[] bArrA2 = b.a(string.getBytes("utf-8"));
                                JSONObject jSONObject = new JSONObject(new String(bArrA2));
                                c cVar = new c(null);
                                cVar.c = jSONObject.getInt("priority");
                                cVar.f19158a = resolveInfo.activityInfo.applicationInfo;
                                if (this.c.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    cVar.f19159b = true;
                                }
                                if (z10) {
                                    String string2 = bundle.getString("galaxy_sf");
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, 64);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i3 = 0; i3 < length; i3++) {
                                            strArr[i3] = jSONArray.getString(i3);
                                        }
                                        if (a(strArr, a(packageInfo.signatures)) && (bArrA = a(b.a(string2.getBytes()), this.f19157d)) != null && Arrays.equals(bArrA, f.a(bArrA2))) {
                                            cVar.f19160d = true;
                                        }
                                    }
                                }
                                arrayList.add(cVar);
                            }
                        }
                    } catch (Exception e10) {
                        a(e10);
                    }
                }
            }
        }
        Collections.sort(arrayList, new com.baidu.sec.privacy.d.e(this));
        return arrayList;
    }

    public final boolean a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(str);
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : strArr2) {
            hashSet2.add(str2);
        }
        return hashSet.equals(hashSet2);
    }

    public static String a(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                try {
                    char[] cArr = new char[8192];
                    CharArrayWriter charArrayWriter = new CharArrayWriter();
                    while (true) {
                        int i3 = fileReader.read(cArr);
                        if (i3 > 0) {
                            charArrayWriter.write(cArr, 0, i3);
                        } else {
                            String string = charArrayWriter.toString();
                            try {
                                fileReader.close();
                                return string;
                            } catch (Exception e10) {
                                a(e10);
                                return string;
                            }
                        }
                        th = th;
                        fileReader2 = fileReader;
                        if (fileReader2 != null) {
                            try {
                                fileReader2.close();
                            } catch (Exception e11) {
                                a(e11);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                    a(e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Exception e13) {
                            a(e13);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileReader2 = fileReader;
            }
        } catch (Exception e14) {
            e = e14;
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean a(C0112d c0112d) {
        if (c0112d == null) {
            return false;
        }
        if (c0112d.b()) {
            c0112d.f19162b = "O";
            return true;
        }
        if (!c0112d.a()) {
            return false;
        }
        c0112d.f19162b = "0";
        return true;
    }
}
