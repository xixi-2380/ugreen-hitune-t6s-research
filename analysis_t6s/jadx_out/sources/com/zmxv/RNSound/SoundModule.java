package com.zmxv.RNSound;

import android.media.MediaPlayer;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewProps;
import com.quick.qt.analytics.pro.j;
import com.startburst.sdk.req.WsAsrReq;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p294ya.e;
import p294ya.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u001c\u0010\u001bJ'\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\bH\u0017¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0012H\u0017¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010&\u001a\u00020\bH\u0017¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH\u0017¢\u0006\u0004\b*\u0010(J\u001f\u0010,\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010+\u001a\u00020\bH\u0017¢\u0006\u0004\b,\u0010(J\u001f\u0010-\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b-\u0010\u0017J\u001f\u0010/\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u0012H\u0017¢\u0006\u0004\b/\u0010%J\u0017\u00100\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\bH\u0017¢\u0006\u0004\b0\u0010\u001bJ\u0017\u00102\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u0006H\u0017¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\bH\u0017¢\u0006\u0004\b5\u0010\u001bJ\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/zmxv/RNSound/SoundModule;", "Lcom/zmxv/RNSound/SoundSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", j.al, "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "fileName", "", "key", "Lcom/facebook/react/bridge/ReadableMap;", "options", "Lcom/facebook/react/bridge/Callback;", "callback", "Lkotlin/m;", "prepare", "(Ljava/lang/String;DLcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;)V", TmpConstant.PROPERTY_VALUE, "", "mixWithOthers", "setCategory", "(Ljava/lang/String;Z)V", "play", "(DLcom/facebook/react/bridge/Callback;)V", "pause", WsAsrReq.TYPE_STOP, "reset", "(D)V", "release", ViewProps.LEFT, ViewProps.RIGHT, "setVolume", "(DDD)V", "getSystemVolume", "(Lcom/facebook/react/bridge/Callback;)V", "looping", "setLooping", "(DZ)V", "speed", "setSpeed", "(DD)V", "pitch", "setPitch", "sec", "setCurrentTime", "getCurrentTime", "speaker", "setSpeakerphoneOn", "setSystemVolume", AUserTrack.UTKEY_EVENT_NAME, "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "getName", "()Ljava/lang/String;", "Lya/e;", "module", "Lya/e;", "Companion", "ya/f", "react-native-sound_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SoundModule extends SoundSpec {
    public static final f Companion = new f();
    public static final String NAME = "RNSound";
    private e module;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoundModule(ReactApplicationContext context) {
        super(context);
        h.g(context, "context");
        this.module = new e(context);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void addListener(String eventName) {
        h.g(eventName, "eventName");
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void getCurrentTime(double key, Callback callback) {
        h.g(callback, "callback");
        this.module.a(Double.valueOf(key), callback);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSound";
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void getSystemVolume(Callback callback) {
        h.g(callback, "callback");
        this.module.b(callback);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void pause(double key, Callback callback) {
        h.g(callback, "callback");
        this.module.c(Double.valueOf(key), callback);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void play(double key, Callback callback) {
        h.g(callback, "callback");
        this.module.d(Double.valueOf(key), callback);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void prepare(String fileName, double key, ReadableMap options, Callback callback) {
        h.g(fileName, "fileName");
        h.g(options, "options");
        h.g(callback, "callback");
        this.module.e(fileName, Double.valueOf(key), options, callback);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void release(double key) {
        this.module.f(key);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void reset(double key) {
        e eVar = this.module;
        MediaPlayer mediaPlayer = (MediaPlayer) eVar.f39394a.get(Double.valueOf(key));
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setCategory(String value, boolean mixWithOthers) {
        h.g(value, "value");
        e eVar = this.module;
        eVar.c = value;
        eVar.f39396d = mixWithOthers;
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setCurrentTime(double key, double sec) {
        float f10 = (float) sec;
        MediaPlayer mediaPlayer = (MediaPlayer) this.module.f39394a.get(Double.valueOf(key));
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(Math.round(f10 * 1000));
        }
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setLooping(double key, boolean looping) {
        e eVar = this.module;
        MediaPlayer mediaPlayer = (MediaPlayer) eVar.f39394a.get(Double.valueOf(key));
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(looping);
        }
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setPitch(double key, double pitch) {
        e eVar = this.module;
        float f10 = (float) pitch;
        MediaPlayer mediaPlayer = (MediaPlayer) eVar.f39394a.get(Double.valueOf(key));
        if (mediaPlayer != null) {
            mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setPitch(f10));
        }
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setSpeakerphoneOn(double key, boolean speaker) {
        this.module.h(Double.valueOf(key), speaker);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setSpeed(double key, double speed) {
        e eVar = this.module;
        float f10 = (float) speed;
        MediaPlayer mediaPlayer = (MediaPlayer) eVar.f39394a.get(Double.valueOf(key));
        if (mediaPlayer != null) {
            mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(f10));
        }
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setSystemVolume(double value) {
        this.module.i((float) value);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void setVolume(double key, double left, double right) {
        e eVar = this.module;
        float f10 = (float) left;
        float f11 = (float) right;
        MediaPlayer mediaPlayer = (MediaPlayer) eVar.f39394a.get(Double.valueOf(key));
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f10, f11);
        }
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void stop(double key, Callback callback) {
        h.g(callback, "callback");
        this.module.j(key, callback);
    }

    @Override // com.zmxv.RNSound.SoundSpec, com.zmxv.RNSound.NativeSoundAndroidSpec
    @ReactMethod
    public void removeListeners(double count) {
    }
}
