package p251u1;

import com.ReactNativeBlobUtil.o;
import com.ReactNativeBlobUtil.t;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedSource f37770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f37771b = 0;
    public final /* synthetic */ b c;

    public a(b bVar, BufferedSource bufferedSource) {
        this.c = bVar;
        this.f37770a = bufferedSource;
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) throws IOException {
        b bVar = this.c;
        String str = bVar.f37772a;
        ResponseBody responseBody = bVar.c;
        long j2 = this.f37770a.read(buffer, j);
        this.f37771b += j2 > 0 ? j2 : 0L;
        HashMap map = t.f14540z;
        o oVar = !map.containsKey(str) ? null : (o) map.get(str);
        long contentLength = responseBody.getContentLength();
        if (oVar != null && contentLength != 0 && oVar.a(this.f37771b / responseBody.getContentLength())) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("taskId", str);
            writableMapCreateMap.putString("written", String.valueOf(this.f37771b));
            writableMapCreateMap.putString("total", String.valueOf(responseBody.getContentLength()));
            if (bVar.f37774d) {
                writableMapCreateMap.putString("chunk", buffer.readString(Charset.defaultCharset()));
            } else {
                writableMapCreateMap.putString("chunk", "");
            }
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) bVar.f37773b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilProgress", writableMapCreateMap);
        }
        return j2;
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout */
    public final Timeout getTimeout() {
        return null;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
