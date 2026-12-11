package com.ugreen.common.aiutils.recorder;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import androidx.media3.common.d;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.pro.j;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\r\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\bJ\r\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\bJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\bJ\u0017\u0010!\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\bJ\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00103R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001c\u0010@\u001a\b\u0018\u00010?R\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006D"}, d2 = {"Lcom/ugreen/common/aiutils/recorder/RecordingResourceHelper;", "", "Landroid/content/Context;", j.al, "<init>", "(Landroid/content/Context;)V", "Lkotlin/m;", "initWakeLock", "()V", "startExternalRecordingDetection", "", "Landroid/media/AudioRecordingConfiguration;", "configs", "handleRecordingConfigChanged", "(Ljava/util/List;)V", "", "focusChange", "handleAudioFocusChange", "(I)V", "", "isCallback", "isWhiteNoise", "Lkotlin/Function0;", "callback", "setAudioFocusLostCallback", "(ZZLdc/a;)V", "clearAudioFocusLostCallback", "requestAudioFocus", "()Z", "abandonAudioFocus", "stopExternalRecordingDetection", "", "timeoutMillis", "acquireWakeLock", "(J)Z", "releaseWakeLock", "release", "Landroid/content/Context;", "", "TAG", "Ljava/lang/String;", "Landroid/media/AudioManager;", "audioManager", "Landroid/media/AudioManager;", "Landroid/os/PowerManager;", "powerManager", "Landroid/os/PowerManager;", "Landroid/media/AudioFocusRequest;", "audioFocusRequest", "Landroid/media/AudioFocusRequest;", "hasAudioFocus", "Z", "focusRequestTime", "J", "isExternalRecordingDetectionRunning", "Landroid/os/Handler;", "recordingCallbackHandler", "Landroid/os/Handler;", "Landroid/media/AudioManager$AudioRecordingCallback;", "recordingCallback", "Landroid/media/AudioManager$AudioRecordingCallback;", "lastExternalRecordingDetected", "Ljava/lang/Boolean;", "Landroid/os/PowerManager$WakeLock;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "audioFocusLostCallback", "Ldc/a;", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecordingResourceHelper {
    private final String TAG;
    private p051dc.a audioFocusLostCallback;
    private AudioFocusRequest audioFocusRequest;
    private final AudioManager audioManager;
    private final Context context;
    private long focusRequestTime;
    private boolean hasAudioFocus;
    private volatile boolean isExternalRecordingDetectionRunning;
    private Boolean lastExternalRecordingDetected;
    private final PowerManager powerManager;
    private AudioManager.AudioRecordingCallback recordingCallback;
    private final Handler recordingCallbackHandler;
    private PowerManager.WakeLock wakeLock;

    public RecordingResourceHelper(Context context) {
        h.g(context, "context");
        this.context = context;
        this.TAG = "RecordingResourceHelper";
        Object systemService = context.getSystemService("audio");
        h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService;
        Object systemService2 = context.getSystemService("power");
        h.e(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
        this.powerManager = (PowerManager) systemService2;
        this.recordingCallbackHandler = new Handler(Looper.getMainLooper());
        initWakeLock();
    }

    public static /* synthetic */ boolean acquireWakeLock$default(RecordingResourceHelper recordingResourceHelper, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = 3600000;
        }
        return recordingResourceHelper.acquireWakeLock(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAudioFocusChange(int focusChange) {
        if (System.currentTimeMillis() - this.focusRequestTime <= 1000) {
            boolean z10 = l.f27667a;
            Log.w(this.TAG, "设置音频焦点不到 1s, 就报焦点丢失，忽略此次上报...");
            return;
        }
        if (focusChange == -3) {
            boolean z11 = l.f27667a;
            Log.w(this.TAG, "Audio focus lost transiently (can duck)");
            return;
        }
        if (focusChange == -2) {
            boolean z12 = l.f27667a;
            Log.w(this.TAG, "Audio focus lost transiently");
        } else if (focusChange == -1) {
            boolean z13 = l.f27667a;
            Log.w(this.TAG, "Audio focus lost permanently");
        } else {
            if (focusChange != 1) {
                return;
            }
            boolean z14 = l.f27667a;
            Log.i(this.TAG, "Audio focus gained");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRecordingConfigChanged(List<AudioRecordingConfiguration> configs) {
        if (this.isExternalRecordingDetectionRunning) {
            int size = configs.size();
            boolean z10 = size > 0;
            if (!h.b(this.lastExternalRecordingDetected, Boolean.valueOf(z10))) {
                boolean z11 = l.f27667a;
                String str = this.TAG;
                StringBuilder sbL = d.l(configs.size(), size, "录音配置变化: activeCount=", ", externalCount=", ", externalDetected=");
                sbL.append(z10);
                Log.i(str, sbL.toString());
                this.lastExternalRecordingDetected = Boolean.valueOf(z10);
            }
            if (z10) {
                boolean z12 = l.f27667a;
                Log.w(this.TAG, "检测到系统录音机或其他 App 占用麦克风，按录音中断通知上层");
                p051dc.a aVar = this.audioFocusLostCallback;
                if (aVar != null) {
                    aVar.invoke();
                }
            }
        }
    }

    private final void initWakeLock() {
        try {
            PowerManager.WakeLock wakeLockNewWakeLock = this.powerManager.newWakeLock(1, "UGreenCare:AudioRecording");
            wakeLockNewWakeLock.setReferenceCounted(false);
            this.wakeLock = wakeLockNewWakeLock;
            boolean z10 = l.f27667a;
            Log.d(this.TAG, "WakeLock initialized for background recording");
        } catch (Exception e10) {
            boolean z11 = l.f27667a;
            AbstractC1141j.z("Failed to initialize WakeLock: ", e10.getMessage(), this.TAG);
        }
    }

    public static /* synthetic */ void setAudioFocusLostCallback$default(RecordingResourceHelper recordingResourceHelper, boolean z10, boolean z11, p051dc.a aVar, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z11 = false;
        }
        recordingResourceHelper.setAudioFocusLostCallback(z10, z11, aVar);
    }

    private final void startExternalRecordingDetection() {
        if (this.isExternalRecordingDetectionRunning) {
            boolean z10 = l.f27667a;
            Log.i(this.TAG, "外部录音检测已在运行，忽略重复启动");
            return;
        }
        try {
            AudioManager.AudioRecordingCallback audioRecordingCallback = new AudioManager.AudioRecordingCallback() { // from class: com.ugreen.common.aiutils.recorder.RecordingResourceHelper$startExternalRecordingDetection$callback$1
                @Override // android.media.AudioManager.AudioRecordingCallback
                public void onRecordingConfigChanged(List<AudioRecordingConfiguration> configs) {
                    h.g(configs, "configs");
                    this.this$0.handleRecordingConfigChanged(configs);
                }
            };
            this.isExternalRecordingDetectionRunning = true;
            this.lastExternalRecordingDetected = null;
            this.recordingCallback = audioRecordingCallback;
            this.audioManager.registerAudioRecordingCallback(audioRecordingCallback, this.recordingCallbackHandler);
            boolean z11 = l.f27667a;
            Log.i(this.TAG, "外部录音检测启动: package=" + this.context.getPackageName() + ", hasAudioFocus=" + this.hasAudioFocus + ", mode=" + this.audioManager.getMode());
        } catch (Exception e10) {
            this.isExternalRecordingDetectionRunning = false;
            this.recordingCallback = null;
            boolean z12 = l.f27667a;
            AbstractC1141j.z("外部录音检测启动失败: ", e10.getMessage(), this.TAG);
        }
    }

    public final void abandonAudioFocus() {
        AudioFocusRequest audioFocusRequest;
        if (this.hasAudioFocus) {
            try {
                if (Build.VERSION.SDK_INT < 26 || (audioFocusRequest = this.audioFocusRequest) == null) {
                    this.audioManager.abandonAudioFocus(new a());
                } else {
                    AudioManager audioManager = this.audioManager;
                    h.d(audioFocusRequest);
                    audioManager.abandonAudioFocusRequest(audioFocusRequest);
                    this.audioFocusRequest = null;
                }
                this.hasAudioFocus = false;
                boolean z10 = l.f27667a;
                Log.d(this.TAG, "释放音频焦点成功");
            } catch (Exception e10) {
                boolean z11 = l.f27667a;
                AbstractC1141j.z("Failed to abandon audio focus: ", e10.getMessage(), this.TAG);
            }
        }
    }

    public final boolean acquireWakeLock(long timeoutMillis) {
        try {
            PowerManager.WakeLock wakeLock = this.wakeLock;
            if (wakeLock == null || !wakeLock.isHeld()) {
                PowerManager.WakeLock wakeLock2 = this.wakeLock;
                if (wakeLock2 != null) {
                    wakeLock2.acquire(timeoutMillis);
                }
                boolean z10 = l.f27667a;
                Log.i(this.TAG, "WakeLock acquired for recording");
            }
            return true;
        } catch (Exception e10) {
            boolean z11 = l.f27667a;
            AbstractC1141j.z("Failed to acquire WakeLock: ", e10.getMessage(), this.TAG);
            return false;
        }
    }

    public final void clearAudioFocusLostCallback() {
        this.audioFocusLostCallback = null;
    }

    public final void release() {
        abandonAudioFocus();
        releaseWakeLock();
        clearAudioFocusLostCallback();
    }

    public final void releaseWakeLock() {
        try {
            PowerManager.WakeLock wakeLock = this.wakeLock;
            if (wakeLock == null || !wakeLock.isHeld()) {
                return;
            }
            PowerManager.WakeLock wakeLock2 = this.wakeLock;
            if (wakeLock2 != null) {
                wakeLock2.release();
            }
            boolean z10 = l.f27667a;
            Log.i(this.TAG, "WakeLock released");
        } catch (Exception e10) {
            boolean z11 = l.f27667a;
            AbstractC1141j.z("Failed to release WakeLock: ", e10.getMessage(), this.TAG);
        }
    }

    public final boolean requestAudioFocus() {
        final int i3 = 0;
        try {
            this.focusRequestTime = System.currentTimeMillis();
            String str = "成功";
            boolean z10 = true;
            boolean z11 = true;
            if (Build.VERSION.SDK_INT < 26) {
                AudioManager audioManager = this.audioManager;
                final int i10 = z10 ? 1 : 0;
                int iRequestAudioFocus = audioManager.requestAudioFocus(new AudioManager.OnAudioFocusChangeListener(this) { // from class: com.ugreen.common.aiutils.recorder.b

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ RecordingResourceHelper f27549b;

                    {
                        this.f27549b = this;
                    }

                    @Override // android.media.AudioManager.OnAudioFocusChangeListener
                    public final void onAudioFocusChange(int i11) {
                        switch (i10) {
                            case 0:
                                this.f27549b.handleAudioFocusChange(i11);
                                break;
                            default:
                                this.f27549b.handleAudioFocusChange(i11);
                                break;
                        }
                    }
                }, 0, 4);
                if (iRequestAudioFocus != 1) {
                    z10 = false;
                }
                this.hasAudioFocus = z10;
                boolean z12 = l.f27667a;
                String str2 = this.TAG;
                if (!z10) {
                    str = "失败(code=" + iRequestAudioFocus + ")";
                }
                Log.d(str2, "传统API请求音频焦点结果: " + str);
                return this.hasAudioFocus;
            }
            AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(4).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setAcceptsDelayedFocusGain(false).setWillPauseWhenDucked(false).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener(this) { // from class: com.ugreen.common.aiutils.recorder.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ RecordingResourceHelper f27549b;

                {
                    this.f27549b = this;
                }

                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i11) {
                    switch (i3) {
                        case 0:
                            this.f27549b.handleAudioFocusChange(i11);
                            break;
                        default:
                            this.f27549b.handleAudioFocusChange(i11);
                            break;
                    }
                }
            }).build();
            this.audioFocusRequest = audioFocusRequestBuild;
            AudioManager audioManager2 = this.audioManager;
            h.d(audioFocusRequestBuild);
            int iRequestAudioFocus2 = audioManager2.requestAudioFocus(audioFocusRequestBuild);
            if (iRequestAudioFocus2 != 1) {
                z11 = false;
            }
            this.hasAudioFocus = z11;
            boolean z13 = l.f27667a;
            String str3 = this.TAG;
            if (!z11) {
                str = "失败(code=" + iRequestAudioFocus2 + ")";
            }
            Log.d(str3, "现代API请求音频焦点结果: " + str);
            return this.hasAudioFocus;
        } catch (Exception e10) {
            boolean z14 = l.f27667a;
            AbstractC1141j.z("Failed to request audio focus: ", e10.getMessage(), this.TAG);
            return false;
        }
    }

    public final void setAudioFocusLostCallback(boolean isCallback, boolean isWhiteNoise, p051dc.a callback) {
        this.audioFocusLostCallback = callback;
        if (!isCallback) {
            this.audioFocusLostCallback = null;
        }
        if (isWhiteNoise) {
            startExternalRecordingDetection();
        }
    }

    public final void stopExternalRecordingDetection() {
        if (this.isExternalRecordingDetectionRunning || this.recordingCallback != null) {
            AudioManager.AudioRecordingCallback audioRecordingCallback = this.recordingCallback;
            if (audioRecordingCallback != null) {
                try {
                    this.audioManager.unregisterAudioRecordingCallback(audioRecordingCallback);
                } catch (Exception e10) {
                    boolean z10 = l.f27667a;
                    AbstractC1141j.z("外部录音检测注销失败: ", e10.getMessage(), this.TAG);
                }
            }
            this.isExternalRecordingDetectionRunning = false;
            this.recordingCallback = null;
            this.lastExternalRecordingDetected = null;
            boolean z11 = l.f27667a;
            Log.i(this.TAG, "外部录音检测已停止");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void abandonAudioFocus$lambda$3(int i3) {
    }
}
