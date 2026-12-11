package coil.network;

import android.graphics.Bitmap;
import coil.util.k;
import java.io.IOException;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Response;
import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f14332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f14333b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f14334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Headers f14336f;

    public a(BufferedSource bufferedSource) throws IOException {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f14332a = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: coil.network.CacheResponse$cacheControl$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final CacheControl invoke() {
                return CacheControl.INSTANCE.parse(this.this$0.f14336f);
            }
        });
        this.f14333b = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: coil.network.CacheResponse$contentType$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final MediaType invoke() {
                String str = this.this$0.f14336f.get("Content-Type");
                if (str != null) {
                    return MediaType.INSTANCE.parse(str);
                }
                return null;
            }
        });
        this.c = Long.parseLong(bufferedSource.readUtf8LineStrict());
        this.f14334d = Long.parseLong(bufferedSource.readUtf8LineStrict());
        this.f14335e = Integer.parseInt(bufferedSource.readUtf8LineStrict()) > 0;
        int i3 = Integer.parseInt(bufferedSource.readUtf8LineStrict());
        Headers.Builder builder = new Headers.Builder();
        for (int i10 = 0; i10 < i3; i10++) {
            String utf8LineStrict = bufferedSource.readUtf8LineStrict();
            Bitmap.Config[] configArr = k.f14464a;
            int iK0 = q.K0(utf8LineStrict, ':', 0, 6);
            if (iK0 == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(utf8LineStrict).toString());
            }
            String strSubstring = utf8LineStrict.substring(0, iK0);
            h.f(strSubstring, "substring(...)");
            String string = q.l1(strSubstring).toString();
            String strSubstring2 = utf8LineStrict.substring(iK0 + 1);
            h.f(strSubstring2, "substring(...)");
            builder.addUnsafeNonAscii(string, strSubstring2);
        }
        this.f14336f = builder.build();
    }

    public final void a(BufferedSink bufferedSink) throws IOException {
        bufferedSink.writeDecimalLong(this.c).writeByte(10);
        bufferedSink.writeDecimalLong(this.f14334d).writeByte(10);
        bufferedSink.writeDecimalLong(this.f14335e ? 1L : 0L).writeByte(10);
        Headers headers = this.f14336f;
        bufferedSink.writeDecimalLong(headers.size()).writeByte(10);
        int size = headers.size();
        for (int i3 = 0; i3 < size; i3++) {
            bufferedSink.writeUtf8(headers.name(i3)).writeUtf8(": ").writeUtf8(headers.value(i3)).writeByte(10);
        }
    }

    public a(Response response) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f14332a = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: coil.network.CacheResponse$cacheControl$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final CacheControl invoke() {
                return CacheControl.INSTANCE.parse(this.this$0.f14336f);
            }
        });
        this.f14333b = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: coil.network.CacheResponse$contentType$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final MediaType invoke() {
                String str = this.this$0.f14336f.get("Content-Type");
                if (str != null) {
                    return MediaType.INSTANCE.parse(str);
                }
                return null;
            }
        });
        this.c = response.sentRequestAtMillis();
        this.f14334d = response.receivedResponseAtMillis();
        this.f14335e = response.handshake() != null;
        this.f14336f = response.headers();
    }
}
