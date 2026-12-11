package p294ya;

import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BridgeReactContext;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReactApplicationContext f39395b;
    public String c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Double f39397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f39398f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f39394a = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f39396d = true;

    public e(ReactApplicationContext reactApplicationContext) {
        this.f39395b = reactApplicationContext;
    }

    public final void a(Double d10, Callback callback) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f39394a.get(d10);
        if (mediaPlayer == null) {
            callback.invoke(-1, Boolean.FALSE);
        } else {
            callback.invoke(Double.valueOf(((double) mediaPlayer.getCurrentPosition()) * 0.001d), Boolean.valueOf(mediaPlayer.isPlaying()));
        }
    }

    public final void b(Callback callback) {
        try {
            Object systemService = this.f39395b.getSystemService("audio");
            h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            callback.invoke(Float.valueOf(audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3)));
        } catch (Exception e10) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, -1);
            writableMapCreateMap.putString("message", e10.getMessage());
            callback.invoke(writableMapCreateMap);
        }
    }

    public final void c(Double d10, Callback callback) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f39394a.get(d10);
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
        if (callback != null) {
            callback.invoke(new Object[0]);
        }
    }

    public final void d(Double d10, Callback callback) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f39394a.get(d10);
        if (mediaPlayer == null) {
            if (d10 != null) {
                g(false, d10.doubleValue());
            }
            if (callback != null) {
                callback.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (mediaPlayer.isPlaying()) {
            return;
        }
        if (!this.f39396d) {
            Object systemService = this.f39395b.getSystemService("audio");
            h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).requestAudioFocus(this, 3, 1);
            this.f39397e = d10;
        }
        mediaPlayer.setOnCompletionListener(new a(d10, this, callback));
        mediaPlayer.setOnErrorListener(new b(d10, this, callback));
        mediaPlayer.start();
        if (d10 != null) {
            g(true, d10.doubleValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00da  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:45:0x0104  */
    /* JADX WARN: Code duplicated, block: B:46:0x010a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0113  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:53:0x0121  */
    /* JADX WARN: Code duplicated, block: B:54:0x0127  */
    /* JADX WARN: Code duplicated, block: B:57:0x0130  */
    /* JADX WARN: Code duplicated, block: B:58:0x0136  */
    /* JADX WARN: Code duplicated, block: B:61:0x013f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0146  */
    /* JADX WARN: Code duplicated, block: B:70:0x016d A[Catch: Exception -> 0x0170, TRY_LEAVE, TryCatch #0 {Exception -> 0x0170, blocks: (B:65:0x015d, B:67:0x0163, B:69:0x0169, B:70:0x016d), top: B:75:0x015d }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void e(String str, Double d10, ReadableMap readableMap, Callback callback) {
        String str2;
        ReactApplicationContext reactApplicationContext = this.f39395b;
        int identifier = reactApplicationContext.getResources().getIdentifier(str, "raw", reactApplicationContext.getPackageName());
        MediaPlayer mediaPlayer = new MediaPlayer();
        Integer num = null;
        try {
            if (identifier != 0) {
                AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = reactApplicationContext.getResources().openRawResourceFd(identifier);
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
            } else if (x.v0(str, "http://", false) || x.v0(str, "https://", false)) {
                mediaPlayer.setAudioStreamType(3);
                mediaPlayer.setDataSource(str);
            } else if (x.v0(str, "asset:/", false)) {
                AssetFileDescriptor assetFileDescriptorOpenFd = reactApplicationContext.getAssets().openFd(x.s0(str, "asset:/", ""));
                h.f(assetFileDescriptorOpenFd, "openFd(...)");
                mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                assetFileDescriptorOpenFd.close();
            } else {
                if (!x.v0(str, "file:/", false)) {
                    if (new File(str).exists()) {
                        mediaPlayer.setAudioStreamType(3);
                        mediaPlayer.setDataSource(str);
                    } else {
                        mediaPlayer = null;
                    }
                    if (readableMap.hasKey("speed")) {
                        h.d(mediaPlayer);
                        mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed((float) readableMap.getDouble("speed")));
                    }
                    if (mediaPlayer == null) {
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, -1);
                        writableMapCreateMap.putString("message", "resource not found");
                        callback.invoke(writableMapCreateMap, null);
                        return;
                    }
                    this.f39394a.put(d10, mediaPlayer);
                    str2 = this.c;
                    if (str2 != null) {
                        switch (str2.hashCode()) {
                            case -1803461041:
                                if (str2.equals("System")) {
                                    num = 1;
                                }
                                break;
                            case 2547280:
                                if (str2.equals("Ring")) {
                                    num = 2;
                                }
                                break;
                            case 63343153:
                                if (str2.equals("Alarm")) {
                                    num = 4;
                                }
                                break;
                            case 82833682:
                                if (str2.equals("Voice")) {
                                    num = 0;
                                }
                                break;
                            case 772508280:
                                if (str2.equals("Ambient")) {
                                    num = 5;
                                }
                                break;
                            case 1943812667:
                                if (str2.equals("Playback")) {
                                    num = 3;
                                }
                                break;
                        }
                        if (num != null) {
                            mediaPlayer.setAudioStreamType(num.intValue());
                        }
                    }
                    mediaPlayer.setOnPreparedListener(new c(callback));
                    mediaPlayer.setOnErrorListener(new d(callback));
                    try {
                        if (readableMap.hasKey("loadSync") || !readableMap.getBoolean("loadSync")) {
                            mediaPlayer.prepareAsync();
                        } else {
                            mediaPlayer.prepare();
                        }
                    } catch (Exception unused) {
                        return;
                    }
                }
                mediaPlayer.setDataSource(str);
            }
        } catch (IOException unused2) {
        }
        if (readableMap.hasKey("speed")) {
            h.d(mediaPlayer);
            mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed((float) readableMap.getDouble("speed")));
        }
        if (mediaPlayer == null) {
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putInt(TmpConstant.PAYLOAD_CODE, -1);
            writableMapCreateMap2.putString("message", "resource not found");
            callback.invoke(writableMapCreateMap2, null);
            return;
        }
        this.f39394a.put(d10, mediaPlayer);
        str2 = this.c;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1803461041:
                    if (str2.equals("System")) {
                        num = 1;
                    }
                    break;
                case 2547280:
                    if (str2.equals("Ring")) {
                        num = 2;
                    }
                    break;
                case 63343153:
                    if (str2.equals("Alarm")) {
                        num = 4;
                    }
                    break;
                case 82833682:
                    if (str2.equals("Voice")) {
                        num = 0;
                    }
                    break;
                case 772508280:
                    if (str2.equals("Ambient")) {
                        num = 5;
                    }
                    break;
                case 1943812667:
                    if (str2.equals("Playback")) {
                        num = 3;
                    }
                    break;
            }
            if (num != null) {
                mediaPlayer.setAudioStreamType(num.intValue());
            }
        }
        mediaPlayer.setOnPreparedListener(new c(callback));
        mediaPlayer.setOnErrorListener(new d(callback));
        if (readableMap.hasKey("loadSync")) {
            mediaPlayer.prepareAsync();
        } else {
            mediaPlayer.prepareAsync();
        }
    }

    public final void f(double d10) {
        Double dValueOf = Double.valueOf(d10);
        LinkedHashMap linkedHashMap = this.f39394a;
        MediaPlayer mediaPlayer = (MediaPlayer) linkedHashMap.get(dValueOf);
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            mediaPlayer.release();
            linkedHashMap.remove(Double.valueOf(d10));
            if (this.f39396d || Double.valueOf(d10) != this.f39397e) {
                return;
            }
            Object systemService = this.f39395b.getSystemService("audio");
            h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).abandonAudioFocus(this);
        }
    }

    public final void g(boolean z10, double d10) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("isPlaying", z10);
        writableMapCreateMap.putDouble("playerKey", d10);
        BridgeReactContext.RCTDeviceEventEmitter rCTDeviceEventEmitter = (BridgeReactContext.RCTDeviceEventEmitter) this.f39395b.getJSModule(BridgeReactContext.RCTDeviceEventEmitter.class);
        if (rCTDeviceEventEmitter != null) {
            rCTDeviceEventEmitter.emit("onPlayChange", writableMapCreateMap);
        }
    }

    public final void h(Double d10, boolean z10) {
        if (((MediaPlayer) this.f39394a.get(d10)) != null) {
            Object systemService = this.f39395b.getSystemService("audio");
            h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            if (z10) {
                audioManager.setMode(3);
            } else {
                audioManager.setMode(0);
            }
            audioManager.setSpeakerphoneOn(z10);
        }
    }

    public final void i(float f10) {
        Object systemService = this.f39395b.getSystemService("audio");
        h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        audioManager.setStreamVolume(3, Math.round(audioManager.getStreamMaxVolume(3) * f10), 0);
    }

    public final void j(double d10, Callback callback) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f39394a.get(Double.valueOf(d10));
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            mediaPlayer.seekTo(0);
        }
        if (!this.f39396d && Double.valueOf(d10) == this.f39397e) {
            Object systemService = this.f39395b.getSystemService("audio");
            h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).abandonAudioFocus(this);
        }
        callback.invoke(new Object[0]);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i3) {
        MediaPlayer mediaPlayer;
        if (this.f39396d || (mediaPlayer = (MediaPlayer) this.f39394a.get(this.f39397e)) == null) {
            return;
        }
        if (i3 > 0) {
            if (this.f39398f) {
                d(this.f39397e, null);
                this.f39398f = false;
                return;
            }
            return;
        }
        boolean zIsPlaying = mediaPlayer.isPlaying();
        this.f39398f = zIsPlaying;
        if (zIsPlaying) {
            c(this.f39397e, null);
        }
    }
}
