package com.ugreen.webview;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.google.gson.annotations.SerializedName;
import com.iflytek.sparkchain.utils.DataUtil;
import com.quick.qt.analytics.pro.az;
import io.netty.handler.codec.rtsp.RtspHeaders;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\bT\b\u0086\b\u0018\u00002\u00020\u0001BÓ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001\u0012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010 \u0012\b\u0010!\u001a\u0004\u0018\u00010\n\u0012\b\u0010\"\u001a\u0004\u0018\u00010#\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'\u0012\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'¢\u0006\u0004\b)\u0010*J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\u0010\u0010[\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u00103J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\rHÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\u0010\u0010a\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010b\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010c\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010d\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010e\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010f\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010g\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010<J\u000b\u0010h\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0010\u0010i\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010j\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010k\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010l\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u00103J\u000b\u0010m\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0011\u0010n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010 HÆ\u0003J\u0010\u0010o\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010p\u001a\u0004\u0018\u00010#HÆ\u0003¢\u0006\u0002\u0010NJ\u0010\u0010q\u001a\u0004\u0018\u00010#HÆ\u0003¢\u0006\u0002\u0010NJ\u000b\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010s\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'HÆ\u0003J\u0019\u0010t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'HÆ\u0003J\u009a\u0003\u0010u\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'2\u0018\b\u0002\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'HÆ\u0001¢\u0006\u0002\u0010vJ\u0013\u0010w\u001a\u00020\n2\b\u0010x\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010y\u001a\u00020\u0012HÖ\u0001J\t\u0010z\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010,R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010,R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010,R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010,R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010,R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010,R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010,R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010,R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\b;\u0010<R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\b>\u0010<R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\b?\u0010<R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\b@\u0010<R\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\bA\u0010<R\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\bB\u0010<R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\bC\u0010<R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u001a\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00104\u001a\u0004\bF\u00103R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00104\u001a\u0004\bG\u00103R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\bH\u0010<R\u001a\u0010\u001d\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00104\u001a\u0004\b\u001d\u00103R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010ER\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u001a\u0010!\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00104\u001a\u0004\bL\u00103R\u001a\u0010\"\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010O\u001a\u0004\bM\u0010NR\u001a\u0010$\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010O\u001a\u0004\bP\u0010NR\u0018\u0010%\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010,R&\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR&\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010S¨\u0006{"}, d2 = {"Lcom/ugreen/webview/PayloadBean;", "", "type", "", "dataBuffer", "version", "name", "text", "sourceFilePath", "initOTA", "", "url", "info", "Lcom/ugreen/webview/InfoBean;", "deviceId", "lyricColor", "wallpaper", "wallpaperID", "", "preset", az.f24045Z, "right_battery", "box_battery", "EQ_mode", "game_mode", "noise_mode", "windNoise", "ai_control_state", RtspHeaders.Values.MODE, "isLink", "double_link_mode", "args", "", "space_acoustics", AUserTrack.UTKEY_START_TIME, "", AUserTrack.UTKEY_END_TIME, AUserTrack.UTKEY_EVENT_NAME, TmpConstant.DEVICE_MODEL_PROPERTIES, "", "options", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ugreen/webview/InfoBean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getType", "()Ljava/lang/String;", "getDataBuffer", "getVersion", "getName", "getText", "getSourceFilePath", "getInitOTA", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUrl", "getInfo", "()Lcom/ugreen/webview/InfoBean;", "getDeviceId", "getLyricColor", "getWallpaper", "getWallpaperID", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPreset", "getBattery", "getRight_battery", "getBox_battery", "getEQ_mode", "getGame_mode", "getNoise_mode", "()Ljava/lang/Object;", "getWindNoise", "getAi_control_state", "getMode", "getDouble_link_mode", "getArgs", "()Ljava/util/List;", "getSpace_acoustics", "getStartTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndTime", "getEventName", "getProperties", "()Ljava/util/Map;", "getOptions", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ugreen/webview/InfoBean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)Lcom/ugreen/webview/PayloadBean;", "equals", "other", "hashCode", "toString", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayloadBean {

    @SerializedName("EQ_mode")
    private final Integer EQ_mode;

    @SerializedName("ai_control_state")
    private final Boolean ai_control_state;

    @SerializedName("args")
    private final List<Object> args;

    @SerializedName(az.f24045Z)
    private final Integer battery;

    @SerializedName("box_battery")
    private final Integer box_battery;

    @SerializedName("dataBuffer")
    private final String dataBuffer;

    @SerializedName("deviceId")
    private final String deviceId;

    @SerializedName("double_link_mode")
    private final Object double_link_mode;

    @SerializedName(AUserTrack.UTKEY_END_TIME)
    private final Long endTime;

    @SerializedName(AUserTrack.UTKEY_EVENT_NAME)
    private final String eventName;

    @SerializedName("game_mode")
    private final Integer game_mode;

    @SerializedName("info")
    private final InfoBean info;

    @SerializedName("initOTA")
    private final Boolean initOTA;

    @SerializedName("isLink")
    private final Boolean isLink;

    @SerializedName("lyricColor")
    private final String lyricColor;

    @SerializedName(RtspHeaders.Values.MODE)
    private final Integer mode;

    @SerializedName("name")
    private final String name;

    @SerializedName("noise_mode")
    private final Object noise_mode;

    @SerializedName("options")
    private final Map<String, Object> options;

    @SerializedName("preset")
    private final Integer preset;

    @SerializedName(TmpConstant.DEVICE_MODEL_PROPERTIES)
    private final Map<String, Object> properties;

    @SerializedName("right_battery")
    private final Integer right_battery;

    @SerializedName("sourceFilePath")
    private final String sourceFilePath;

    @SerializedName("space_acoustics")
    private final Boolean space_acoustics;

    @SerializedName(AUserTrack.UTKEY_START_TIME)
    private final Long startTime;

    @SerializedName("text")
    private final String text;

    @SerializedName("type")
    private final String type;

    @SerializedName("url")
    private final String url;

    @SerializedName("version")
    private final String version;

    @SerializedName("wallpaper")
    private final String wallpaper;

    @SerializedName("wallpaperID")
    private final Integer wallpaperID;

    @SerializedName("windNoise")
    private final Boolean windNoise;

    public PayloadBean(String type, String dataBuffer, String version, String name, String text, String sourceFilePath, Boolean bool, String url, InfoBean info, String deviceId, String lyricColor, String wallpaper, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Object obj, Boolean bool2, Boolean bool3, Integer num8, Boolean bool4, Object obj2, List<? extends Object> list, Boolean bool5, Long l3, Long l10, String str, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        h.g(type, "type");
        h.g(dataBuffer, "dataBuffer");
        h.g(version, "version");
        h.g(name, "name");
        h.g(text, "text");
        h.g(sourceFilePath, "sourceFilePath");
        h.g(url, "url");
        h.g(info, "info");
        h.g(deviceId, "deviceId");
        h.g(lyricColor, "lyricColor");
        h.g(wallpaper, "wallpaper");
        this.type = type;
        this.dataBuffer = dataBuffer;
        this.version = version;
        this.name = name;
        this.text = text;
        this.sourceFilePath = sourceFilePath;
        this.initOTA = bool;
        this.url = url;
        this.info = info;
        this.deviceId = deviceId;
        this.lyricColor = lyricColor;
        this.wallpaper = wallpaper;
        this.wallpaperID = num;
        this.preset = num2;
        this.battery = num3;
        this.right_battery = num4;
        this.box_battery = num5;
        this.EQ_mode = num6;
        this.game_mode = num7;
        this.noise_mode = obj;
        this.windNoise = bool2;
        this.ai_control_state = bool3;
        this.mode = num8;
        this.isLink = bool4;
        this.double_link_mode = obj2;
        this.args = list;
        this.space_acoustics = bool5;
        this.startTime = l3;
        this.endTime = l10;
        this.eventName = str;
        this.properties = map;
        this.options = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayloadBean copy$default(PayloadBean payloadBean, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, InfoBean infoBean, String str8, String str9, String str10, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Object obj, Boolean bool2, Boolean bool3, Integer num8, Boolean bool4, Object obj2, List list, Boolean bool5, Long l3, Long l10, String str11, Map map, Map map2, int i3, Object obj3) {
        Map map3;
        Map map4;
        String str12 = (i3 & 1) != 0 ? payloadBean.type : str;
        String str13 = (i3 & 2) != 0 ? payloadBean.dataBuffer : str2;
        String str14 = (i3 & 4) != 0 ? payloadBean.version : str3;
        String str15 = (i3 & 8) != 0 ? payloadBean.name : str4;
        String str16 = (i3 & 16) != 0 ? payloadBean.text : str5;
        String str17 = (i3 & 32) != 0 ? payloadBean.sourceFilePath : str6;
        Boolean bool6 = (i3 & 64) != 0 ? payloadBean.initOTA : bool;
        String str18 = (i3 & 128) != 0 ? payloadBean.url : str7;
        InfoBean infoBean2 = (i3 & 256) != 0 ? payloadBean.info : infoBean;
        String str19 = (i3 & 512) != 0 ? payloadBean.deviceId : str8;
        String str20 = (i3 & 1024) != 0 ? payloadBean.lyricColor : str9;
        String str21 = (i3 & 2048) != 0 ? payloadBean.wallpaper : str10;
        Integer num9 = (i3 & 4096) != 0 ? payloadBean.wallpaperID : num;
        Integer num10 = (i3 & 8192) != 0 ? payloadBean.preset : num2;
        String str22 = str12;
        Integer num11 = (i3 & 16384) != 0 ? payloadBean.battery : num3;
        Integer num12 = (i3 & 32768) != 0 ? payloadBean.right_battery : num4;
        Integer num13 = (i3 & DataUtil.SIZE_64K) != 0 ? payloadBean.box_battery : num5;
        Integer num14 = (i3 & 131072) != 0 ? payloadBean.EQ_mode : num6;
        Integer num15 = (i3 & 262144) != 0 ? payloadBean.game_mode : num7;
        Object obj4 = (i3 & 524288) != 0 ? payloadBean.noise_mode : obj;
        Boolean bool7 = (i3 & 1048576) != 0 ? payloadBean.windNoise : bool2;
        Boolean bool8 = (i3 & 2097152) != 0 ? payloadBean.ai_control_state : bool3;
        Integer num16 = (i3 & 4194304) != 0 ? payloadBean.mode : num8;
        Boolean bool9 = (i3 & 8388608) != 0 ? payloadBean.isLink : bool4;
        Object obj5 = (i3 & 16777216) != 0 ? payloadBean.double_link_mode : obj2;
        List list2 = (i3 & 33554432) != 0 ? payloadBean.args : list;
        Boolean bool10 = (i3 & 67108864) != 0 ? payloadBean.space_acoustics : bool5;
        Long l11 = (i3 & 134217728) != 0 ? payloadBean.startTime : l3;
        Long l12 = (i3 & ClientDefaults.MAX_MSG_SIZE) != 0 ? payloadBean.endTime : l10;
        String str23 = (i3 & 536870912) != 0 ? payloadBean.eventName : str11;
        Map map5 = (i3 & Pow2.MAX_POW2) != 0 ? payloadBean.properties : map;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            map4 = map5;
            map3 = payloadBean.options;
        } else {
            map3 = map2;
            map4 = map5;
        }
        return payloadBean.copy(str22, str13, str14, str15, str16, str17, bool6, str18, infoBean2, str19, str20, str21, num9, num10, num11, num12, num13, num14, num15, obj4, bool7, bool8, num16, bool9, obj5, list2, bool10, l11, l12, str23, map4, map3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getLyricColor() {
        return this.lyricColor;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getWallpaper() {
        return this.wallpaper;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getWallpaperID() {
        return this.wallpaperID;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getPreset() {
        return this.preset;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getBattery() {
        return this.battery;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getRight_battery() {
        return this.right_battery;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getBox_battery() {
        return this.box_battery;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getEQ_mode() {
        return this.EQ_mode;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getGame_mode() {
        return this.game_mode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDataBuffer() {
        return this.dataBuffer;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Object getNoise_mode() {
        return this.noise_mode;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Boolean getWindNoise() {
        return this.windNoise;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Boolean getAi_control_state() {
        return this.ai_control_state;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Integer getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Boolean getIsLink() {
        return this.isLink;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Object getDouble_link_mode() {
        return this.double_link_mode;
    }

    public final List<Object> component26() {
        return this.args;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Boolean getSpace_acoustics() {
        return this.space_acoustics;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    public final Map<String, Object> component31() {
        return this.properties;
    }

    public final Map<String, Object> component32() {
        return this.options;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSourceFilePath() {
        return this.sourceFilePath;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getInitOTA() {
        return this.initOTA;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final InfoBean getInfo() {
        return this.info;
    }

    public final PayloadBean copy(String type, String dataBuffer, String version, String name, String text, String sourceFilePath, Boolean initOTA, String url, InfoBean info, String deviceId, String lyricColor, String wallpaper, Integer wallpaperID, Integer preset, Integer battery, Integer right_battery, Integer box_battery, Integer EQ_mode, Integer game_mode, Object noise_mode, Boolean windNoise, Boolean ai_control_state, Integer mode, Boolean isLink, Object double_link_mode, List<? extends Object> args, Boolean space_acoustics, Long startTime, Long endTime, String eventName, Map<String, ? extends Object> properties, Map<String, ? extends Object> options) {
        h.g(type, "type");
        h.g(dataBuffer, "dataBuffer");
        h.g(version, "version");
        h.g(name, "name");
        h.g(text, "text");
        h.g(sourceFilePath, "sourceFilePath");
        h.g(url, "url");
        h.g(info, "info");
        h.g(deviceId, "deviceId");
        h.g(lyricColor, "lyricColor");
        h.g(wallpaper, "wallpaper");
        return new PayloadBean(type, dataBuffer, version, name, text, sourceFilePath, initOTA, url, info, deviceId, lyricColor, wallpaper, wallpaperID, preset, battery, right_battery, box_battery, EQ_mode, game_mode, noise_mode, windNoise, ai_control_state, mode, isLink, double_link_mode, args, space_acoustics, startTime, endTime, eventName, properties, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayloadBean)) {
            return false;
        }
        PayloadBean payloadBean = (PayloadBean) other;
        return h.b(this.type, payloadBean.type) && h.b(this.dataBuffer, payloadBean.dataBuffer) && h.b(this.version, payloadBean.version) && h.b(this.name, payloadBean.name) && h.b(this.text, payloadBean.text) && h.b(this.sourceFilePath, payloadBean.sourceFilePath) && h.b(this.initOTA, payloadBean.initOTA) && h.b(this.url, payloadBean.url) && h.b(this.info, payloadBean.info) && h.b(this.deviceId, payloadBean.deviceId) && h.b(this.lyricColor, payloadBean.lyricColor) && h.b(this.wallpaper, payloadBean.wallpaper) && h.b(this.wallpaperID, payloadBean.wallpaperID) && h.b(this.preset, payloadBean.preset) && h.b(this.battery, payloadBean.battery) && h.b(this.right_battery, payloadBean.right_battery) && h.b(this.box_battery, payloadBean.box_battery) && h.b(this.EQ_mode, payloadBean.EQ_mode) && h.b(this.game_mode, payloadBean.game_mode) && h.b(this.noise_mode, payloadBean.noise_mode) && h.b(this.windNoise, payloadBean.windNoise) && h.b(this.ai_control_state, payloadBean.ai_control_state) && h.b(this.mode, payloadBean.mode) && h.b(this.isLink, payloadBean.isLink) && h.b(this.double_link_mode, payloadBean.double_link_mode) && h.b(this.args, payloadBean.args) && h.b(this.space_acoustics, payloadBean.space_acoustics) && h.b(this.startTime, payloadBean.startTime) && h.b(this.endTime, payloadBean.endTime) && h.b(this.eventName, payloadBean.eventName) && h.b(this.properties, payloadBean.properties) && h.b(this.options, payloadBean.options);
    }

    public final Boolean getAi_control_state() {
        return this.ai_control_state;
    }

    public final List<Object> getArgs() {
        return this.args;
    }

    public final Integer getBattery() {
        return this.battery;
    }

    public final Integer getBox_battery() {
        return this.box_battery;
    }

    public final String getDataBuffer() {
        return this.dataBuffer;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final Object getDouble_link_mode() {
        return this.double_link_mode;
    }

    public final Integer getEQ_mode() {
        return this.EQ_mode;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final Integer getGame_mode() {
        return this.game_mode;
    }

    public final InfoBean getInfo() {
        return this.info;
    }

    public final Boolean getInitOTA() {
        return this.initOTA;
    }

    public final String getLyricColor() {
        return this.lyricColor;
    }

    public final Integer getMode() {
        return this.mode;
    }

    public final String getName() {
        return this.name;
    }

    public final Object getNoise_mode() {
        return this.noise_mode;
    }

    public final Map<String, Object> getOptions() {
        return this.options;
    }

    public final Integer getPreset() {
        return this.preset;
    }

    public final Map<String, Object> getProperties() {
        return this.properties;
    }

    public final Integer getRight_battery() {
        return this.right_battery;
    }

    public final String getSourceFilePath() {
        return this.sourceFilePath;
    }

    public final Boolean getSpace_acoustics() {
        return this.space_acoustics;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getWallpaper() {
        return this.wallpaper;
    }

    public final Integer getWallpaperID() {
        return this.wallpaperID;
    }

    public final Boolean getWindNoise() {
        return this.windNoise;
    }

    public int hashCode() {
        int iD = o.d(o.d(o.d(o.d(o.d(this.type.hashCode() * 31, 31, this.dataBuffer), 31, this.version), 31, this.name), 31, this.text), 31, this.sourceFilePath);
        Boolean bool = this.initOTA;
        int iD2 = o.d(o.d(o.d((this.info.hashCode() + o.d((iD + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.url)) * 31, 31, this.deviceId), 31, this.lyricColor), 31, this.wallpaper);
        Integer num = this.wallpaperID;
        int iHashCode = (iD2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.preset;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.battery;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.right_battery;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.box_battery;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.EQ_mode;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.game_mode;
        int iHashCode7 = (iHashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Object obj = this.noise_mode;
        int iHashCode8 = (iHashCode7 + (obj == null ? 0 : obj.hashCode())) * 31;
        Boolean bool2 = this.windNoise;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.ai_control_state;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num8 = this.mode;
        int iHashCode11 = (iHashCode10 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Boolean bool4 = this.isLink;
        int iHashCode12 = (iHashCode11 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Object obj2 = this.double_link_mode;
        int iHashCode13 = (iHashCode12 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        List<Object> list = this.args;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool5 = this.space_acoustics;
        int iHashCode15 = (iHashCode14 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Long l3 = this.startTime;
        int iHashCode16 = (iHashCode15 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l10 = this.endTime;
        int iHashCode17 = (iHashCode16 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.eventName;
        int iHashCode18 = (iHashCode17 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.properties;
        int iHashCode19 = (iHashCode18 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.options;
        return iHashCode19 + (map2 != null ? map2.hashCode() : 0);
    }

    public final Boolean isLink() {
        return this.isLink;
    }

    public String toString() {
        String str = this.type;
        String str2 = this.dataBuffer;
        String str3 = this.version;
        String str4 = this.name;
        String str5 = this.text;
        String str6 = this.sourceFilePath;
        Boolean bool = this.initOTA;
        String str7 = this.url;
        InfoBean infoBean = this.info;
        String str8 = this.deviceId;
        String str9 = this.lyricColor;
        String str10 = this.wallpaper;
        Integer num = this.wallpaperID;
        Integer num2 = this.preset;
        Integer num3 = this.battery;
        Integer num4 = this.right_battery;
        Integer num5 = this.box_battery;
        Integer num6 = this.EQ_mode;
        Integer num7 = this.game_mode;
        Object obj = this.noise_mode;
        Boolean bool2 = this.windNoise;
        Boolean bool3 = this.ai_control_state;
        Integer num8 = this.mode;
        Boolean bool4 = this.isLink;
        Object obj2 = this.double_link_mode;
        List<Object> list = this.args;
        Boolean bool5 = this.space_acoustics;
        Long l3 = this.startTime;
        Long l10 = this.endTime;
        String str11 = this.eventName;
        Map<String, Object> map = this.properties;
        Map<String, Object> map2 = this.options;
        StringBuilder sbO = d.o("PayloadBean(type=", str, ", dataBuffer=", str2, ", version=");
        c.C(sbO, str3, ", name=", str4, ", text=");
        c.C(sbO, str5, ", sourceFilePath=", str6, ", initOTA=");
        sbO.append(bool);
        sbO.append(", url=");
        sbO.append(str7);
        sbO.append(", info=");
        sbO.append(infoBean);
        sbO.append(", deviceId=");
        sbO.append(str8);
        sbO.append(", lyricColor=");
        c.C(sbO, str9, ", wallpaper=", str10, ", wallpaperID=");
        sbO.append(num);
        sbO.append(", preset=");
        sbO.append(num2);
        sbO.append(", battery=");
        sbO.append(num3);
        sbO.append(", right_battery=");
        sbO.append(num4);
        sbO.append(", box_battery=");
        sbO.append(num5);
        sbO.append(", EQ_mode=");
        sbO.append(num6);
        sbO.append(", game_mode=");
        sbO.append(num7);
        sbO.append(", noise_mode=");
        sbO.append(obj);
        sbO.append(", windNoise=");
        sbO.append(bool2);
        sbO.append(", ai_control_state=");
        sbO.append(bool3);
        sbO.append(", mode=");
        sbO.append(num8);
        sbO.append(", isLink=");
        sbO.append(bool4);
        sbO.append(", double_link_mode=");
        sbO.append(obj2);
        sbO.append(", args=");
        sbO.append(list);
        sbO.append(", space_acoustics=");
        sbO.append(bool5);
        sbO.append(", startTime=");
        sbO.append(l3);
        sbO.append(", endTime=");
        sbO.append(l10);
        sbO.append(", eventName=");
        sbO.append(str11);
        sbO.append(", properties=");
        sbO.append(map);
        sbO.append(", options=");
        sbO.append(map2);
        sbO.append(")");
        return sbO.toString();
    }
}
