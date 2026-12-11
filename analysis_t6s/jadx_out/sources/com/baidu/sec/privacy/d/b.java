package com.baidu.sec.privacy.d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.bbpro.params.StatusIndex;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f19150a = a(new byte[]{Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, 112, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, 110, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, 32, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMI_AV_PLAY_PAUSE, 45, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_AUDIO_PASS_THROUGH, 32, Mmi.AU_MMI_AUDIO_EQ_SWITCH});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f19151b = {34, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, Mmi.BBLiteCCut.AU_MMI_FORCE_ROLE_SWAP, BinaryMemcacheOpcodes.TOUCH, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.AU_MMI_RWS_SYNC_LK_PRI, 58, -72, Mmi.AU_MMI_OUTPUT_INDICATION_2, -79, 40, Mmi.AU_MMI_RWS_SYNC_LK_PRI, 82, -26, StatusIndex.ANC_MODE, Mmi.AU_MMI_RWS_LOAD_CFG, -100, -25, BinaryMemcacheOpcodes.APPENDQ, 17, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, -127, -116, -8, 0, 33, 70, -4, -1, Mmi.AU_MMI_AUDIO_APT_VOL_UP, -69, StatusIndex.ANC_MODE, 5, 81, -70, -27, -98, -7, 42, Mmi.AU_MMI_RWS_LOAD_CFG, -74, 47, Mmi.AU_MMI_AUDIO_VAD_CLOSE, Mmi.AU_MMI_RWS_LOAD_CFG, 20, -14, 74, Mmi.AU_MMI_APT_VOLUME_RWS_SYNC, -69, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, -101, -8, StatusIndex.AVP_CONTROL_SET, -71, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH, 9, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AUDIO_EQ_SWITCH, -18, -114, 5, -79, 58, 64, Mmi.AU_MMI_AUDIO_APT_VOL_UP, -51, 78, -29, 69, -51, Utf8.REPLACEMENT_BYTE, -77, -73, Mmi.AU_MMI_MIC_SWITCH, 43, 10, -95, -98, -112, -50, -87, -98, StatusIndex.AVP_MULTI_LINK_STATE, Mmi.AU_MMI_SD_PLAYBACK_BWD, -39, Mmi.AU_MMI_AV_EQ_MODE_DOWN, -75, -31, StatusIndex.ANC_MODE, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, 42, -25, 45, Mmi.AU_MMI_AUDIO_DUAL_EFFECT_SWITCH, -18, StatusIndex.AVP_PROFILE_CONNECT, -56, -101, -23, 59, StatusIndex.AVP_MULTI_LINK_STATE, -52, Mmi.AU_MMI_RWS_LOAD_CFG, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, 61, -20, Mmi.AU_MMI_RWS_POWER_OFF, -105, -74, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, -27, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, 17, Mmi.AU_MMI_ENTER_SINGLE_MODE, Mmi.AU_MMI_AUDIO_APT_VOL_UP, 75, Mmi.AU_MMI_SD_PLAYBACK_BWD_PLAYLIST, Mmi.AU_MMI_RWS_SAVE_CFG, -24, 42, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, 48, 11, 11, -127, 9, 12, -57, Mmi.BBLiteCCut.AU_MMI_FORCE_ROLE_SWAP, StatusIndex.AVP_RWS_VER, -30, Mmi.AU_MMI_LISTENING_MODE_CYCLE, -4, Mmi.AU_MMI_LED2_SWITCH, -67, Mmi.AU_MMI_AUDIO_PASS_THROUGH, 38, StatusIndex.AVP_MULTI_LINK_STATE, -73, -75, -25, 66, -41, -43, -28, -84, -50, 33, -65, 10, -94, 5, -49, -36, 64, -101, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, -12, 78, BinaryMemcacheOpcodes.GATK, Mmi.AU_MMI_AIRPLANE_MODE, 94, -53, -28, Mmi.AU_MMI_RWS_DISCONNECT, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, -81, -6, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, 40, Mmi.AU_MMI_AUDIO_APT_VOICE_FOCUS, Mmi.AU_MMI_ALEXA_WAKEWORD, 110, -71, -30, -9, 49, -49, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AV_PLAY_PAUSE, -41, 20, -97, 32, -34, -14, Mmi.AU_MMI_AV_REWIND_RELEASE, -25, Mmi.AU_MMI_AV_BWD, -97, BinaryMemcacheOpcodes.GATK, -37, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN, Mmi.AU_MMI_ALEXA_WAKEWORD, 41, Mmi.AU_MMI_AV_FASTFORWARD, 0, -9, -111, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, 17, 41, 82, -49, -73, Mmi.AU_MMI_AV_STOP, 9, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_ENTER_DUT_FROM_SPP, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, -126, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, 4, -114, Mmi.AU_MMI_ANC_ON_OFF, Mmi.AU_MMI_LED2_SWITCH, -57, Mmi.AU_MMI_AUDIO_EQ_NEXT, -31, -102, -71, -87, -76, -77, -52, 58, Mmi.AU_MMI_AUDIO_EQ_SWITCH, 66, -103, BinaryMemcacheOpcodes.GATK, 5, 47, -112, 39, -58, Mmi.AU_MMI_AUDIO_PASS_THROUGH, 77, -21, 4, Mmi.AU_MMI_SD_PLAYBACK_BWD_PLAYLIST, 41, -3, BinaryMemcacheOpcodes.GATK, -36, HttpConstants.COMMA, Mmi.AU_MMI_LED2_SWITCH, 40, -111, Mmi.AU_MMI_RWS_DISCONNECT, BinaryMemcacheOpcodes.QUITQ};
    public static final byte[] c = {0, -70, 42, -20, Mmi.AU_MMI_ANC_CYCLE, -12, -1, -114, 74, Mmi.AU_MMI_LISTENING_MODE_CYCLE, Mmi.AU_MMI_RWS_SYNC_LK_SEC, StatusIndex.AVP_PROFILE_CONNECT, BinaryMemcacheOpcodes.QUITQ, -7, -79, -117, StatusIndex.AVP_PROFILE_CONNECT, 82, 94, 22, -56, 34, -71, -22, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_OUTPUT_INDICATION_1, -86, StatusIndex.AVP_PROFILE_CONNECT, -58, -3, Mmi.AU_MMI_AV_REWIND_RELEASE, Mmi.AU_MMI_START_ROLESWAP, Mmi.AU_MMI_ENTER_DUT_FROM_SPP, Mmi.AU_MMI_AV_REWIND, 73, -24, 47, Mmi.AU_MMI_AUDIO_ANC_APT_ALL_OFF, 16, 17, -96, -42, Mmi.AU_MMI_AUDIO_EQ_NEXT, Mmi.BBLiteCCut.AU_MMI_FORCE_ROLE_SWAP, 61, StatusIndex.AVP_PROFILE_CONNECT, 43, -72, Mmi.AU_MMI_LISTENING_MODE_CYCLE, 68, 59, -106, Mmi.AU_MMI_SD_PLAYBACK_BWD_PLAYLIST, 67, Mmi.AU_MMI_OUTPUT_INDICATION_1, 34, 69, StatusIndex.AVP_CLICK_SET, StatusIndex.AVP_RWS_VER, -19, Mmi.AU_MMI_ENTER_SINGLE_MODE, -112, 58, 17, 94, 38, Mmi.AU_MMI_ANC_ON_OFF, BinaryMemcacheOpcodes.GATK, Mmi.AU_MMI_SD_PLAYBACK_FWD, BinaryMemcacheOpcodes.QUITQ, -56, -65, -2, 43, 65, Mmi.AU_MMI_AUDIO_DUAL_EFFECT_SWITCH, -50, Mmi.AU_MMI_SD_PLAYBACK_BWD_PLAYLIST, StatusIndex.AVP_PROFILE_CONNECT, Mmi.AU_MMI_AUDIO_DUAL_EFFECT_SWITCH, 17, -66, -99, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, -71, -111, Mmi.AU_MMI_SD_PLAYBACK_SWITCH, 10, -30, Mmi.AU_MMI_SD_PLAYBACK_SWITCH, 70, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, 33, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_ENTER_SINGLE_MODE, Utf8.REPLACEMENT_BYTE, 71, -54, -54, -76, -6, 79, -53, BinaryMemcacheOpcodes.FLUSHQ, 79, -81, BinaryMemcacheOpcodes.FLUSHQ, Mmi.AU_MMI_ANC_ON_OFF, 1, BinaryMemcacheOpcodes.QUITQ, Mmi.AU_MMI_SD_PLAYPACK_PAUSE, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, -86, -83, -121, -1, 42, Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT, Mmi.AU_MMI_ANC_CYCLE, Mmi.BBLiteCCut.AU_MMI_FORCE_ROLE_SWAP, 3, 77, -39, -81, Mmi.AU_MMI_RWS_SAVE_CFG, Mmi.AU_MMI_RWS_CANCEL_PAIRING, 20, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f19152d = {0, -113, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_AV_BWD, -39, -71, -86, -23, -65, StatusIndex.ANC_MODE, -19, Mmi.AU_MMI_AUDIO_VAD_CLOSE, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, -49, 73, 81, -74, -13, 46, Mmi.AU_MMI_SD_PLAYBACK_BWD_PLAYLIST, -98, 59, -81, Mmi.AU_MMI_AV_REWIND, BinaryMemcacheOpcodes.FLUSHQ, -24, -22, Mmi.AU_MMI_SD_PLAYBACK_FWD_PLAYLIST, -106, 31, Mmi.AU_MMI_DEV_SPK_UNMUTE, -3, Mmi.AU_MMI_AV_FASTFORWARD, 6, -25, 67, 81, -87, Mmi.AU_MMI_SD_PLAYBACK_FWD_PLAYLIST, BinaryMemcacheOpcodes.FLUSHQ, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, -72, 9, -25, Mmi.AU_MMI_SD_PLAYBACK_FWD, -82, BinaryMemcacheOpcodes.TOUCH, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, -101, StatusIndex.AVP_CONTROL_SET, 71, Mmi.AU_MMI_DEV_RWS_FACTORY_BY_SPP, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_UP, Mmi.AU_MMI_ANC_ON_OFF, 17, -83, -72, -76, Mmi.AU_MMI_RWS_SYNC_RINGTONE, -121, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, 73, Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_ENTER_DUT_FROM_SPP, -84, 14, -113, 20, -77, Mmi.AU_MMI_AV_FASTFORWARD, 8, 40, -94, 47, -6, 39, 17, 10, 61, Mmi.AU_MMI_NFC_DETECT, -87, Mmi.AU_MMI_AUDIO_APT_VOL_DOWN, 69, Mmi.AU_MMAU_MMI_AV_FWD, 9, -96, -2, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, 70, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, -8, 75, -35, 32, -127, -100, Mmi.AU_MMI_AV_REWIND, 9, -96, 16, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, -79, Mmi.AU_MMI_APT_VOLUME_RWS_SYNC, -83, -51, 0, BinaryMemcacheOpcodes.GATK, 61, -70, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH, -74, 41, 31, -99, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, -114, -8, Mmi.AU_MMI_AUDIO_ANC_APT_ALL_OFF, 68, Mmi.AU_MMI_AUDIO_PASS_THROUGH_VOL_DOWN, Mmi.AU_MMI_RWS_POWER_OFF, -105, -100, -20, 4, -76, Mmi.AU_MMAU_MMI_AV_FWD, StatusIndex.AVP_PROFILE_CONNECT, -84, 46, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, -23, -104, Mmi.BBLiteCCut.AU_MMI_FORCE_ROLE_SWAP, -30, 61, Mmi.AU_MMI_ALEXA_WAKEWORD, 41, 47, Mmi.AU_MMI_SD_PLAYPACK_PAUSE, 17, -116, -97, -6, -99, -127, -127, -25, Mmi.AU_MMI_AV_STOP, -115, -73, Mmi.AU_MMI_AUDIO_APT_VOL_UP, -73, 48, -41, -71, -29, 73, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, 47, Mmi.AU_MMI_OUTPUT_INDICATION_2, 9, -104, Mmi.AU_MMI_RWS_CANCEL_PAIRING, 21, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 21, -22, 61, Mmi.AU_MMI_AUDIO_EQ_SWITCH, -117, 70, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, -58, Mmi.AU_MMI_AV_STOP, 69, -113, -128, 59, Mmi.AU_MMI_AV_PLAY_PAUSE, StatusIndex.AVP_RWS_VER, Mmi.AU_MMI_SD_PLAYBACK_FWD, -32, -14, Mmi.AU_MMI_RWS_CANCEL_PAIRING, -112, 37, 110, 78, Utf8.REPLACEMENT_BYTE, -118, 59, 8, Mmi.AU_MMI_AV_EQ_MODE_UP, -95, Mmi.AU_MMI_SD_PLAYBACK_FWD_PLAYLIST, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, -28, -31, -116, BinaryMemcacheOpcodes.PREPENDQ, 41, StatusIndex.STATUS_INDEX_LIGHT_SENSOR, Mmi.AU_MMI_RWS_SYNC_LK_PRI, -33, 94, -95, 67, -34, 75, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, -1, 4, -112, Mmi.AU_MMI_DEV_SPK_UNMUTE, -43, -49, 22, BinaryMemcacheOpcodes.GATK, -31, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, Mmi.AU_MMI_AIRPLANE_MODE, -121, -58, 8, -23, Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT, 33, BinaryMemcacheOpcodes.TOUCH, -40, BinaryMemcacheOpcodes.GAT, -54, BinaryMemcacheOpcodes.GATK, -53, 110, Mmi.AU_MMI_AV_EQ_MODE_UP, 7, Mmi.AU_MMI_AUDIO_PASS_THROUGH, -8, 34, -29, 66, -66, 72, 76, 5, Mmi.AU_MMI_RWS_RESET_TO_DEFAULT, Mmi.AU_MMI_AV_EQ_MODE_DOWN, Mmi.AU_MMI_AV_EQ_MODE_DOWN, Mmi.AU_MMI_AUDIO_EQ_NEXT, BinaryMemcacheOpcodes.TOUCH, -42, Mmi.AU_MMI_OUTPUT_INDICATION_1};

    public static int a(int i3, int i10) {
        return (i3 >>> (-i10)) | (i3 << i10);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0082 A[Catch: all -> 0x007e, FINALLY_INSNS, TRY_LEAVE, TryCatch #5 {all -> 0x007e, blocks: (B:35:0x007a, B:39:0x0082), top: B:53:0x007a }] */
    public static String b(Context context) {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream = null;
        try {
            File fileA = com.baidu.sec.privacy.a.b.a(context).a(context.getFilesDir().getParent() + "/.helios/ids/aid/aid.dat");
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileA);
                try {
                    byte[] bArr = new byte[32];
                    while (true) {
                        int i3 = fileInputStream2.read(bArr);
                        if (i3 <= 0) {
                            String str = new String(a(ByteBuffer.wrap(byteArrayOutputStream.toByteArray())), "UTF-8");
                            try {
                                fileInputStream2.close();
                                byteArrayOutputStream.close();
                                return str;
                            } catch (Throwable th) {
                                c.a(th);
                                return str;
                            }
                        }
                        byteArrayOutputStream.write(bArr, 0, i3);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    try {
                        c.a(th);
                        if (fileInputStream != null) {
                            try {
                            } catch (Throwable th3) {
                                return "";
                            }
                        }
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                            } catch (Throwable th4) {
                                c.a(th4);
                            }
                        } else if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            byteArrayOutputStream = null;
        }
    }

    @SuppressLint({"NewApi"})
    public static String a(Context context) {
        try {
            IBinder binder = context.getContentResolver().call(Uri.parse("content://" + context.getPackageName() + ".helios.ipc.default"), "_method_get_bridge", "", new Bundle()).getBinder("bridge_binder");
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeInterfaceToken("com.baidu.helios.bridge.multiprocess.IMultiProcessBridge");
            parcelObtain.writeString("aid");
            binder.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (parcelObtain2.readInt() != 0) {
                return ((Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2)).getString("id");
            }
        } catch (Throwable th) {
            c.a(th);
        }
        return "";
    }

    public static byte[] a(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() >= 12) {
            byte[] bArr = new byte[12];
            byteBuffer.get(bArr);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            a(bArr, a(), byteBufferAllocate, byteBuffer);
            return byteBufferAllocate.array();
        }
        throw new GeneralSecurityException("data too short");
    }

    public static void a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i3) {
        if (i3 < 0 || byteBuffer2.remaining() < i3 || byteBuffer3.remaining() < i3 || byteBuffer.remaining() < i3) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i10 = 0; i10 < i3; i10++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    public static void a(byte[] bArr, byte[] bArr2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iRemaining = byteBuffer2.remaining();
        int i3 = iRemaining / 64;
        int i10 = i3 + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            ByteBuffer byteBufferA = a(bArr, bArr2, i11 + 32);
            if (i11 == i3) {
                a(byteBuffer, byteBuffer2, byteBufferA, iRemaining % 64);
            } else {
                a(byteBuffer, byteBuffer2, byteBufferA, 64);
            }
        }
    }

    public static ByteBuffer a(byte[] bArr, byte[] bArr2, int i3) {
        int[] iArrA = a(a(bArr), a(bArr2), i3);
        int[] iArr = (int[]) iArrA.clone();
        a(iArr);
        for (int i10 = 0; i10 < iArrA.length; i10++) {
            iArrA[i10] = iArrA[i10] + iArr[i10];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrA, 0, 16);
        return byteBufferOrder;
    }

    public static void a(int[] iArr) {
        for (int i3 = 0; i3 < 10; i3++) {
            a(iArr, 0, 4, 8, 12);
            a(iArr, 1, 5, 9, 13);
            a(iArr, 2, 6, 10, 14);
            a(iArr, 3, 7, 11, 15);
            a(iArr, 0, 5, 10, 15);
            a(iArr, 1, 6, 11, 12);
            a(iArr, 2, 7, 8, 13);
            a(iArr, 3, 4, 9, 14);
        }
    }

    public static void a(int[] iArr, int i3, int i10, int i11, int i12) {
        int i13 = iArr[i3] + iArr[i10];
        iArr[i3] = i13;
        int iA = a(i13 ^ iArr[i12], 16);
        iArr[i12] = iA;
        int i14 = iArr[i11] + iA;
        iArr[i11] = i14;
        int iA2 = a(iArr[i10] ^ i14, 12);
        iArr[i10] = iA2;
        int i15 = iArr[i3] + iA2;
        iArr[i3] = i15;
        int iA3 = a(iArr[i12] ^ i15, 8);
        iArr[i12] = iA3;
        int i16 = iArr[i11] + iA3;
        iArr[i11] = i16;
        iArr[i10] = a(iArr[i10] ^ i16, 7);
    }

    public static byte[] a() {
        return new BigInteger(f19151b).modPow(new BigInteger(c), new BigInteger(f19152d)).toByteArray();
    }

    public static int[] a(int[] iArr, int[] iArr2, int i3) {
        if (iArr.length == 3) {
            int[] iArr3 = new int[16];
            a(iArr3, iArr2);
            iArr3[12] = i3;
            System.arraycopy(iArr, 0, iArr3, 13, iArr.length);
            return iArr3;
        }
        throw new IllegalArgumentException(String.format("need 96-bit param, but got a %d-bit param", Integer.valueOf(iArr.length * 32)));
    }

    public static int[] a(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    public static void a(int[] iArr, int[] iArr2) {
        int[] iArr3 = f19150a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }
}
