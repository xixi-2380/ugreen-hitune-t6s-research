package U8;

import R8.e;
import android.content.Context;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.io.IOException;
import kotlin.jvm.internal.h;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends ForwardingSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f5241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f5242b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(BufferedSource bufferedSource, c cVar) {
        super(bufferedSource);
        this.f5242b = cVar;
    }

    @Override // okio.ForwardingSource, okio.Source
    public final long read(Buffer sink, long j) throws IOException {
        h.g(sink, "sink");
        long j2 = super.read(sink, j);
        long j3 = this.f5241a + (j2 != -1 ? j2 : 0L);
        this.f5241a = j3;
        c cVar = this.f5242b;
        org.bouncycastle.jcajce.util.a aVar = cVar.f5244b;
        long contentLength = cVar.f5243a.getContentLength();
        e eVar = (e) aVar.f36565b;
        Context context = eVar.getContext();
        h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        EventDispatcher eventDispatcher = UIManagerHelper.getEventDispatcher(reactContext, eVar.getId());
        if (eventDispatcher != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble("completed", j3);
            writableMapCreateMap.putDouble("total", contentLength);
            eventDispatcher.dispatchEvent(new De.a(UIManagerHelper.getSurfaceId(reactContext), eVar.getId(), writableMapCreateMap, 3));
        }
        return j2;
    }
}
