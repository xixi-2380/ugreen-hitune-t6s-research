package p251u1;

import com.ReactNativeBlobUtil.o;
import com.ReactNativeBlobUtil.t;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.IOException;
import java.util.HashMap;
import okio.Buffer;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f37775a;

    public c(d dVar) {
        this.f37775a = dVar;
    }

    public final void a(long j, long j2, String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("taskId", str);
        writableMapCreateMap.putString("written", String.valueOf(j));
        writableMapCreateMap.putString("total", String.valueOf(j2));
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.f37775a.f37778d.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilProgress", writableMapCreateMap);
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f37775a.f37779e.close();
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) {
        d dVar = this.f37775a;
        int i3 = (int) j;
        try {
            byte[] bArr = new byte[i3];
            long j2 = dVar.f37777b.byteStream().read(bArr, 0, i3);
            dVar.c += j2 > 0 ? j2 : 0L;
            if (j2 > 0) {
                dVar.f37779e.write(bArr, 0, (int) j2);
            } else if (dVar.getContentLength() == -1 && j2 == -1) {
                dVar.f37780f = true;
            }
            String str = dVar.f37776a;
            HashMap map = t.f14540z;
            o oVar = !map.containsKey(str) ? null : (o) map.get(str);
            if (dVar.getContentLength() != 0) {
                float contentLength = dVar.getContentLength() != -1 ? dVar.c / dVar.getContentLength() : dVar.f37780f ? 1.0f : 0.0f;
                if (oVar != null && oVar.a(contentLength)) {
                    if (dVar.getContentLength() != -1) {
                        a(dVar.c, dVar.getContentLength(), dVar.f37776a);
                        return j2;
                    }
                    if (!dVar.f37780f) {
                        a(0L, dVar.getContentLength(), dVar.f37776a);
                        return j2;
                    }
                    String str2 = dVar.f37776a;
                    long j3 = dVar.c;
                    a(j3, j3, str2);
                }
            }
            return j2;
        } catch (Exception unused) {
            return -1L;
        }
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout */
    public final Timeout getTimeout() {
        return null;
    }
}
