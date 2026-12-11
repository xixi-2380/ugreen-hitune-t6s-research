package com.ugreen.common.aiutils.recorder;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.Build;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.pro.j;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\fJ\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\nJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b \u0010!JG\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00122\b\b\u0002\u0010#\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u0012H\u0007¢\u0006\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010,¨\u0006."}, d2 = {"Lcom/ugreen/common/aiutils/recorder/AudioSourceHelper;", "", "<init>", "()V", "Landroid/content/Context;", j.al, "Landroid/media/AudioManager;", "audioManager", "", "isBluetoothHeadsetConnected", "(Landroid/content/Context;Landroid/media/AudioManager;)Z", "isBtConnected", "(Landroid/content/Context;)Z", "", "getOsBrand", "()Ljava/lang/String;", "getHarmonyVersion", "isBluetoothScoOn", "", "selectAudioSource", "(ZLandroid/content/Context;)I", "isHarmonyOs4", "", "getDigitalGain", "(Landroid/content/Context;)F", "", MapBundleKey.MapObjKey.OBJ_SRC, "gain", "applyDigitalGain", "([BF)[B", "switchToBluetoothSource", "Lkotlin/m;", "switchToPhoneSource", "(Landroid/media/AudioManager;)V", "sampleRateInHz", "channelConfig", "audioFormat", "bufferSizeInBytes", "Landroid/media/AudioRecord;", "createAudioRecord", "(ZLandroid/content/Context;IIII)Landroid/media/AudioRecord;", "TAG", "Ljava/lang/String;", "CLEAN_GAIN", "F", "HW_LIMIT_GAIN", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioSourceHelper {
    private static final float CLEAN_GAIN = 2.0f;
    private static final float HW_LIMIT_GAIN = 4.0f;
    public static final AudioSourceHelper INSTANCE = new AudioSourceHelper();
    private static final String TAG = "AudioSourceHelper";

    private AudioSourceHelper() {
    }

    public static /* synthetic */ AudioRecord createAudioRecord$default(AudioSourceHelper audioSourceHelper, boolean z10, Context context, int i3, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i3 = 16000;
        }
        int i14 = i3;
        int i15 = (i13 & 8) != 0 ? 16 : i10;
        if ((i13 & 16) != 0) {
            i11 = 2;
        }
        return audioSourceHelper.createAudioRecord(z10, context, i14, i15, i11, i12);
    }

    private final String getHarmonyVersion() {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod(TmpConstant.PROPERTY_IDENTIFIER_GET, String.class).invoke(null, "hw_sc.build.platform.version");
            String str = objInvoke instanceof String ? (String) objInvoke : null;
            return str == null ? "" : str;
        } catch (Throwable unused) {
            return "";
        }
    }

    private final String getOsBrand() {
        try {
            Object objInvoke = Class.forName("com.huawei.system.BuildEx").getMethod("getOsBrand", null).invoke(null, null);
            String str = objInvoke instanceof String ? (String) objInvoke : null;
            return str == null ? "" : str;
        } catch (Throwable unused) {
            return "";
        }
    }

    private final boolean isBluetoothHeadsetConnected(Context context, AudioManager audioManager) {
        if (audioManager.isBluetoothScoOn() || audioManager.isBluetoothA2dpOn()) {
            return true;
        }
        return isBtConnected(context);
    }

    private final boolean isBtConnected(Context context) {
        BluetoothAdapter adapter;
        Object systemService = context.getSystemService("bluetooth");
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        if (bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null) {
            return false;
        }
        return adapter.getProfileConnectionState(1) == 2 || adapter.getProfileConnectionState(2) == 2;
    }

    public final byte[] applyDigitalGain(byte[] src, float gain) {
        h.g(src, "src");
        if (gain == 1.0f) {
            return src;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(src);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        ShortBuffer shortBufferAsShortBuffer = byteBufferWrap.order(byteOrder).asShortBuffer();
        byte[] bArr = new byte[src.length];
        ShortBuffer shortBufferAsShortBuffer2 = ByteBuffer.wrap(bArr).order(byteOrder).asShortBuffer();
        while (shortBufferAsShortBuffer.hasRemaining()) {
            int i3 = (int) (shortBufferAsShortBuffer.get() * gain);
            if (i3 > 32767) {
                i3 = 32767;
            }
            if (i3 < -32768) {
                i3 = -32768;
            }
            shortBufferAsShortBuffer2.put((short) i3);
        }
        return bArr;
    }

    public final AudioRecord createAudioRecord(boolean isBluetoothScoOn, Context context, int sampleRateInHz, int channelConfig, int audioFormat, int bufferSizeInBytes) {
        h.g(context, "context");
        try {
            int iSelectAudioSource = selectAudioSource(isBluetoothScoOn, context);
            AudioRecord audioRecord = new AudioRecord(iSelectAudioSource, sampleRateInHz, channelConfig, audioFormat, bufferSizeInBytes);
            if (audioRecord.getState() == 1) {
                boolean z10 = l.f27667a;
                Log.i(TAG, "AudioRecord initialized successfully with source: " + iSelectAudioSource);
                return audioRecord;
            }
            boolean z11 = l.f27667a;
            Log.e(TAG, "AudioRecord initialization failed, trying fallback source");
            try {
                audioRecord.release();
                AudioRecord audioRecord2 = new AudioRecord(1, sampleRateInHz, channelConfig, audioFormat, bufferSizeInBytes);
                if (audioRecord2.getState() == 1) {
                    Log.i(TAG, "AudioRecord initialized with fallback MIC source");
                    return audioRecord2;
                }
                Log.e(TAG, "Fallback AudioRecord initialization failed");
                audioRecord2.release();
                return null;
            } catch (Exception e10) {
                boolean z12 = l.f27667a;
                Log.e(TAG, "Fallback AudioRecord initialization failed: " + e10.getMessage());
                return null;
            }
        } catch (Exception e11) {
            boolean z13 = l.f27667a;
            AbstractC1141j.z("Error creating AudioRecord: ", e11.getMessage(), TAG);
            return null;
        }
    }

    public final float getDigitalGain(Context context) {
        h.g(context, "context");
        if (isHarmonyOs4(context)) {
            return 4.0f;
        }
        return CLEAN_GAIN;
    }

    public final boolean isHarmonyOs4(Context context) {
        h.g(context, "context");
        if (x.n0(Build.MANUFACTURER, "HUAWEI", true)) {
            String osBrand = getOsBrand();
            String harmonyVersion = getHarmonyVersion();
            if (x.n0(osBrand, "harmony", true) && x.v0(harmonyVersion, "4.", false)) {
                return true;
            }
        }
        return false;
    }

    public final int selectAudioSource(boolean isBluetoothScoOn, Context context) {
        h.g(context, "context");
        if (isHarmonyOs4(context)) {
            return 1;
        }
        return isBluetoothScoOn ? 7 : 6;
    }

    public final boolean switchToBluetoothSource(Context context, AudioManager audioManager) {
        h.g(context, "context");
        h.g(audioManager, "audioManager");
        if (!isBluetoothHeadsetConnected(context, audioManager)) {
            boolean z10 = l.f27667a;
            Log.w(TAG, "switchToBluetoothSource: no bluetooth headset connected");
            return false;
        }
        try {
            audioManager.stopBluetoothSco();
            audioManager.startBluetoothSco();
            audioManager.setBluetoothScoOn(true);
            audioManager.setMode(3);
            boolean z11 = l.f27667a;
            Log.d(TAG, "switchToBluetoothSource: success");
            return true;
        } catch (Exception e10) {
            boolean z12 = l.f27667a;
            AbstractC1141j.z("switchToBluetoothSource failed: ", e10.getMessage(), TAG);
            return false;
        }
    }

    public final void switchToPhoneSource(AudioManager audioManager) {
        h.g(audioManager, "audioManager");
        try {
            audioManager.stopBluetoothSco();
            audioManager.setBluetoothScoOn(false);
            audioManager.setMode(0);
            boolean z10 = l.f27667a;
            Log.d(TAG, "switchToPhoneSource: success");
        } catch (Exception e10) {
            boolean z11 = l.f27667a;
            AbstractC1141j.z("switchToPhoneSource failed: ", e10.getMessage(), TAG);
        }
    }
}
