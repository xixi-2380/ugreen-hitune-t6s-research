package coil.fetch;

import android.graphics.Bitmap;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import coil.decode.o;
import coil.decode.w;
import coil.decode.y;
import coil.network.HttpException;
import coil.request.m;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.io.IOException;
import java.util.Map;
import kotlin.Lazy;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.q;
import kotlin.text.x;
import kotlinx.coroutines.C2122k;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.FileSystem;
import okio.Okio;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CacheControl f14302f = new CacheControl.Builder().noCache().noStore().build();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CacheControl f14303g = new CacheControl.Builder().noCache().onlyIfCached().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f14305b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f14306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14307e;

    public k(String str, m mVar, Lazy lazy, Lazy lazy2, boolean z10) {
        this.f14304a = str;
        this.f14305b = mVar;
        this.c = lazy;
        this.f14306d = lazy2;
        this.f14307e = z10;
    }

    public static String d(String str, MediaType mediaType) {
        String strB;
        String string = mediaType != null ? mediaType.toString() : null;
        if ((string == null || x.v0(string, HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE, false)) && (strB = coil.util.k.b(MimeTypeMap.getSingleton(), str)) != null) {
            return strB;
        }
        if (string != null) {
            return q.g1(string, ';');
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0211 A[Catch: Exception -> 0x0195, TryCatch #3 {Exception -> 0x0195, blocks: (B:92:0x01df, B:94:0x01e7, B:96:0x0208, B:98:0x020d, B:97:0x020b, B:100:0x0211, B:101:0x0216, B:68:0x0165, B:71:0x0171, B:73:0x017d, B:75:0x018b, B:79:0x0197, B:81:0x019f, B:83:0x01bb, B:85:0x01c0, B:84:0x01be, B:87:0x01c4), top: B:114:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e7 A[Catch: Exception -> 0x0195, TryCatch #3 {Exception -> 0x0195, blocks: (B:92:0x01df, B:94:0x01e7, B:96:0x0208, B:98:0x020d, B:97:0x020b, B:100:0x0211, B:101:0x0216, B:68:0x0165, B:71:0x0171, B:73:0x017d, B:75:0x018b, B:79:0x0197, B:81:0x019f, B:83:0x01bb, B:85:0x01c0, B:84:0x01be, B:87:0x01c4), top: B:114:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0208 A[Catch: Exception -> 0x0195, TryCatch #3 {Exception -> 0x0195, blocks: (B:92:0x01df, B:94:0x01e7, B:96:0x0208, B:98:0x020d, B:97:0x020b, B:100:0x0211, B:101:0x0216, B:68:0x0165, B:71:0x0171, B:73:0x017d, B:75:0x018b, B:79:0x0197, B:81:0x019f, B:83:0x01bb, B:85:0x01c0, B:84:0x01be, B:87:0x01c4), top: B:114:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x020b A[Catch: Exception -> 0x0195, TryCatch #3 {Exception -> 0x0195, blocks: (B:92:0x01df, B:94:0x01e7, B:96:0x0208, B:98:0x020d, B:97:0x020b, B:100:0x0211, B:101:0x0216, B:68:0x0165, B:71:0x0171, B:73:0x017d, B:75:0x018b, B:79:0x0197, B:81:0x019f, B:83:0x01bb, B:85:0x01c0, B:84:0x01be, B:87:0x01c4), top: B:114:0x0165 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [coil.fetch.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r14v0, types: [coil.fetch.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [coil.disk.h] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v9, types: [coil.disk.h] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [coil.fetch.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // coil.fetch.h
    public final Object a(Continuation continuation) throws Exception {
        HttpUriFetcher$fetch$1 httpUriFetcher$fetch$1;
        ?? r8;
        coil.disk.h hVar;
        coil.network.d dVarA;
        coil.network.d dVar;
        ?? r10;
        coil.disk.b bVar;
        coil.disk.h hVar2;
        ?? r3;
        Response response;
        Exception e10;
        ?? r5;
        Response response2;
        ResponseBody responseBodyBody;
        DataSource dataSource;
        if (continuation instanceof HttpUriFetcher$fetch$1) {
            httpUriFetcher$fetch$1 = (HttpUriFetcher$fetch$1) continuation;
            int i3 = httpUriFetcher$fetch$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpUriFetcher$fetch$1.label = i3 - Integer.MIN_VALUE;
            } else {
                httpUriFetcher$fetch$1 = new HttpUriFetcher$fetch$1(this, continuation);
            }
        } else {
            httpUriFetcher$fetch$1 = new HttpUriFetcher$fetch$1(this, continuation);
        }
        Object obj = httpUriFetcher$fetch$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r11 = httpUriFetcher$fetch$1.label;
        try {
            if (r11 == 0) {
                kotlin.f.b(obj);
                m mVar = this.f14305b;
                boolean readEnabled = mVar.f14424n.getReadEnabled();
                String str = this.f14304a;
                if (!readEnabled || (bVar = (coil.disk.b) this.f14306d.getValue()) == null) {
                    hVar = null;
                } else {
                    String str2 = mVar.f14421i;
                    if (str2 == null) {
                        str2 = str;
                    }
                    coil.disk.d dVarD = ((coil.disk.i) bVar).f14281b.d(ByteString.INSTANCE.encodeUtf8(str2).sha256().hex());
                    if (dVarD != null) {
                        hVar2 = new coil.disk.h(dVarD);
                    } else {
                        hVar = null;
                    }
                }
                if (hVar != null) {
                    FileSystem fileSystemC = c();
                    coil.disk.d dVar2 = hVar.f14279a;
                    if (dVar2.f14262b) {
                        hVar = hVar2;
                        throw new IllegalStateException("snapshot is closed");
                    }
                    Long size = fileSystemC.metadata((Path) dVar2.f14261a.c.get(0)).getSize();
                    if (size == null) {
                        hVar = hVar2;
                    } else if (size.longValue() == 0) {
                        hVar = hVar2;
                        return new l(g(hVar), d(str, null), DataSource.DISK);
                    }
                    hVar = hVar2;
                    if (!this.f14307e) {
                        o oVarG = g(hVar);
                        coil.network.a aVarF = f(hVar);
                        return new l(oVarG, d(str, aVarF != null ? (MediaType) aVarF.f14333b.getValue() : null), DataSource.DISK);
                    }
                    dVarA = new coil.network.c(e(), f(hVar)).a();
                    coil.network.a aVar = dVarA.f14346b;
                    if (dVarA.f14345a == null && aVar != null) {
                        return new l(g(hVar), d(str, (MediaType) aVar.f14333b.getValue()), DataSource.DISK);
                    }
                } else {
                    hVar = hVar2;
                    dVarA = new coil.network.c(e(), null).a();
                }
                Request request = dVarA.f14345a;
                kotlin.jvm.internal.h.d(request);
                httpUriFetcher$fetch$1.L$0 = this;
                httpUriFetcher$fetch$1.L$1 = hVar;
                httpUriFetcher$fetch$1.L$2 = dVarA;
                httpUriFetcher$fetch$1.label = 1;
                Object objB = b(request, httpUriFetcher$fetch$1);
                if (objB != coroutineSingletons) {
                    dVar = dVarA;
                    obj = objB;
                    r10 = this;
                    r3 = hVar;
                }
                return coroutineSingletons;
            }
            if (r11 != 1) {
                if (r11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                response = (Response) httpUriFetcher$fetch$1.L$2;
                k kVar = (k) httpUriFetcher$fetch$1.L$0;
                try {
                    kotlin.f.b(obj);
                    r5 = kVar;
                    response2 = (Response) obj;
                    Bitmap.Config[] configArr = coil.util.k.f14464a;
                    responseBodyBody = response2.body();
                    if (responseBodyBody != null) {
                        throw new IllegalStateException("response body == null");
                    }
                    r5.getClass();
                    y yVarB = w.b(responseBodyBody.getBodySource(), r5.f14305b.f14414a);
                    String strD = d(r5.f14304a, responseBodyBody.get$contentType());
                    if (response2.networkResponse() != null) {
                        dataSource = DataSource.NETWORK;
                    } else {
                        dataSource = DataSource.DISK;
                    }
                    return new l(yVarB, strD, dataSource);
                } catch (Exception e11) {
                    e10 = e11;
                    coil.util.k.a(response);
                    throw e10;
                }
            }
            coil.network.d dVar3 = (coil.network.d) httpUriFetcher$fetch$1.L$2;
            r8 = (coil.disk.h) httpUriFetcher$fetch$1.L$1;
            k kVar2 = (k) httpUriFetcher$fetch$1.L$0;
            try {
                kotlin.f.b(obj);
                dVar = dVar3;
                r3 = r8;
                r10 = kVar2;
            } catch (Exception e12) {
                e = e12;
                if (r8 != 0) {
                    coil.util.k.a(r8);
                }
                throw e;
            }
            Response response3 = (Response) obj;
            Bitmap.Config[] configArr2 = coil.util.k.f14464a;
            ResponseBody responseBodyBody2 = response3.body();
            if (responseBodyBody2 == null) {
                throw new IllegalStateException("response body == null");
            }
            try {
                coil.disk.h hVarH = r10.h(r3, dVar.f14345a, response3, dVar.f14346b);
                String str3 = r10.f14304a;
                if (hVarH != null) {
                    o oVarG2 = r10.g(hVarH);
                    coil.network.a aVarF2 = r10.f(hVarH);
                    return new l(oVarG2, d(str3, aVarF2 != null ? (MediaType) aVarF2.f14333b.getValue() : null), DataSource.NETWORK);
                }
                if (responseBodyBody2.getContentLength() > 0) {
                    return new l(w.b(responseBodyBody2.getBodySource(), r10.f14305b.f14414a), d(str3, responseBodyBody2.get$contentType()), response3.networkResponse() != null ? DataSource.NETWORK : DataSource.DISK);
                }
                coil.util.k.a(response3);
                Request requestE = r10.e();
                httpUriFetcher$fetch$1.L$0 = r10;
                httpUriFetcher$fetch$1.L$1 = hVarH;
                httpUriFetcher$fetch$1.L$2 = response3;
                httpUriFetcher$fetch$1.label = 2;
                Object objB2 = r10.b(requestE, httpUriFetcher$fetch$1);
                if (objB2 != coroutineSingletons) {
                    response = response3;
                    obj = objB2;
                    r5 = r10;
                    response2 = (Response) obj;
                    Bitmap.Config[] configArr3 = coil.util.k.f14464a;
                    responseBodyBody = response2.body();
                    if (responseBodyBody != null) {
                        throw new IllegalStateException("response body == null");
                    }
                    r5.getClass();
                    y yVarB2 = w.b(responseBodyBody.getBodySource(), r5.f14305b.f14414a);
                    String strD2 = d(r5.f14304a, responseBodyBody.get$contentType());
                    if (response2.networkResponse() != null) {
                        dataSource = DataSource.NETWORK;
                    } else {
                        dataSource = DataSource.DISK;
                    }
                    return new l(yVarB2, strD2, dataSource);
                }
                return coroutineSingletons;
            } catch (Exception e13) {
                response = response3;
                e10 = e13;
                coil.util.k.a(response);
                throw e10;
            }
        } catch (Exception e14) {
            e = e14;
            r8 = r11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Request request, ContinuationImpl continuationImpl) throws IOException {
        HttpUriFetcher$executeNetworkRequest$1 httpUriFetcher$executeNetworkRequest$1;
        Response responseExecute;
        if (continuationImpl instanceof HttpUriFetcher$executeNetworkRequest$1) {
            httpUriFetcher$executeNetworkRequest$1 = (HttpUriFetcher$executeNetworkRequest$1) continuationImpl;
            int i3 = httpUriFetcher$executeNetworkRequest$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpUriFetcher$executeNetworkRequest$1.label = i3 - Integer.MIN_VALUE;
            } else {
                httpUriFetcher$executeNetworkRequest$1 = new HttpUriFetcher$executeNetworkRequest$1(this, continuationImpl);
            }
        } else {
            httpUriFetcher$executeNetworkRequest$1 = new HttpUriFetcher$executeNetworkRequest$1(this, continuationImpl);
        }
        Object objQ = httpUriFetcher$executeNetworkRequest$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = httpUriFetcher$executeNetworkRequest$1.label;
        int i11 = 1;
        if (i10 == 0) {
            kotlin.f.b(objQ);
            Bitmap.Config[] configArr = coil.util.k.f14464a;
            boolean zB = kotlin.jvm.internal.h.b(Looper.myLooper(), Looper.getMainLooper());
            Lazy lazy = this.c;
            if (!zB) {
                Call callNewCall = ((Call.Factory) lazy.getValue()).newCall(request);
                httpUriFetcher$executeNetworkRequest$1.label = 1;
                C2122k c2122k = new C2122k(1, J.c.J(httpUriFetcher$executeNetworkRequest$1));
                c2122k.r();
                Gc.k kVar = new Gc.k(i11, callNewCall, c2122k);
                callNewCall.enqueue(kVar);
                c2122k.t(kVar);
                objQ = c2122k.q();
                if (objQ == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (this.f14305b.f14425o.getReadEnabled()) {
                    throw new NetworkOnMainThreadException();
                }
                responseExecute = ((Call.Factory) lazy.getValue()).newCall(request).execute();
            }
            if (!responseExecute.getIsSuccessful() || responseExecute.code() == 304) {
                return responseExecute;
            }
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody != null) {
                coil.util.k.a(responseBodyBody);
            }
            throw new HttpException(responseExecute);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(objQ);
        responseExecute = (Response) objQ;
        if (responseExecute.getIsSuccessful()) {
        }
        return responseExecute;
    }

    public final FileSystem c() {
        Object value = this.f14306d.getValue();
        kotlin.jvm.internal.h.d(value);
        return ((coil.disk.i) ((coil.disk.b) value)).f14280a;
    }

    public final Request e() {
        Request.Builder builderUrl = new Request.Builder().url(this.f14304a);
        m mVar = this.f14305b;
        Request.Builder builderHeaders = builderUrl.headers(mVar.j);
        for (Map.Entry entry : mVar.k.f14435a.entrySet()) {
            Object key = entry.getKey();
            kotlin.jvm.internal.h.e(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            builderHeaders.tag((Class<? super Object>) key, entry.getValue());
        }
        boolean readEnabled = mVar.f14424n.getReadEnabled();
        boolean readEnabled2 = mVar.f14425o.getReadEnabled();
        if (!readEnabled2 && readEnabled) {
            builderHeaders.cacheControl(CacheControl.FORCE_CACHE);
        } else if (!readEnabled2 || readEnabled) {
            if (!readEnabled2 && !readEnabled) {
                builderHeaders.cacheControl(f14303g);
            }
        } else if (mVar.f14424n.getWriteEnabled()) {
            builderHeaders.cacheControl(CacheControl.FORCE_NETWORK);
        } else {
            builderHeaders.cacheControl(f14302f);
        }
        return builderHeaders.build();
    }

    public final coil.network.a f(coil.disk.h hVar) throws Throwable {
        Throwable th;
        coil.network.a aVar;
        try {
            FileSystem fileSystemC = c();
            coil.disk.d dVar = hVar.f14279a;
            if (dVar.f14262b) {
                throw new IllegalStateException("snapshot is closed");
            }
            BufferedSource bufferedSourceBuffer = Okio.buffer(fileSystemC.source((Path) dVar.f14261a.c.get(0)));
            try {
                aVar = new coil.network.a(bufferedSourceBuffer);
                try {
                    bufferedSourceBuffer.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                if (bufferedSourceBuffer != null) {
                    try {
                        bufferedSourceBuffer.close();
                    } catch (Throwable th4) {
                        kotlin.d.a(th3, th4);
                    }
                }
                th = th3;
                aVar = null;
            }
            if (th != null) {
                throw th;
            }
            kotlin.jvm.internal.h.d(aVar);
            return aVar;
        } catch (IOException unused) {
            return null;
        }
    }

    public final o g(coil.disk.h hVar) {
        coil.disk.d dVar = hVar.f14279a;
        if (dVar.f14262b) {
            throw new IllegalStateException("snapshot is closed");
        }
        Path path = (Path) dVar.f14261a.c.get(1);
        FileSystem fileSystemC = c();
        String str = this.f14305b.f14421i;
        if (str == null) {
            str = this.f14304a;
        }
        return new o(path, fileSystemC, str, hVar);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    public final coil.disk.h h(coil.disk.h hVar, Request request, Response response, coil.network.a aVar) {
        Ac.e eVar;
        Throwable th;
        kotlin.m mVar;
        Long lValueOf;
        kotlin.m mVar2;
        E4.c cVarC;
        Throwable th2 = null;
        if (this.f14305b.f14424n.getWriteEnabled() && (!this.f14307e || (!request.cacheControl().noStore() && !response.cacheControl().noStore() && !kotlin.jvm.internal.h.b(response.headers().get("Vary"), WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD)))) {
            int i3 = 27;
            if (hVar != null) {
                coil.disk.d dVar = hVar.f14279a;
                coil.disk.f fVar = dVar.c;
                synchronized (fVar) {
                    dVar.close();
                    cVarC = fVar.c(dVar.f14261a.f14253a);
                }
                if (cVarC != null) {
                    eVar = new Ac.e(cVarC, i3);
                } else {
                    eVar = null;
                }
            } else {
                coil.disk.b bVar = (coil.disk.b) this.f14306d.getValue();
                if (bVar == null) {
                    eVar = null;
                } else {
                    String str = this.f14305b.f14421i;
                    if (str == null) {
                        str = this.f14304a;
                    }
                    E4.c cVarC2 = ((coil.disk.i) bVar).f14281b.c(ByteString.INSTANCE.encodeUtf8(str).sha256().hex());
                    if (cVarC2 != null) {
                        eVar = new Ac.e(cVarC2, i3);
                    } else {
                        eVar = null;
                    }
                }
            }
            if (eVar != null) {
                try {
                    try {
                        if (response.code() != 304 || aVar == null) {
                            BufferedSink bufferedSinkBuffer = Okio.buffer(c().sink(((E4.c) eVar.f161b).e(0), false));
                            try {
                                new coil.network.a(response).a(bufferedSinkBuffer);
                                mVar = kotlin.m.f33901a;
                                try {
                                    bufferedSinkBuffer.close();
                                    th = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                if (bufferedSinkBuffer != null) {
                                    try {
                                        bufferedSinkBuffer.close();
                                    } catch (Throwable th5) {
                                        kotlin.d.a(th4, th5);
                                    }
                                }
                                th = th4;
                                mVar = null;
                            }
                            if (th != null) {
                                throw th;
                            }
                            kotlin.jvm.internal.h.d(mVar);
                            BufferedSink bufferedSinkBuffer2 = Okio.buffer(c().sink(((E4.c) eVar.f161b).e(1), false));
                            try {
                                ResponseBody responseBodyBody = response.body();
                                kotlin.jvm.internal.h.d(responseBodyBody);
                                lValueOf = Long.valueOf(responseBodyBody.getBodySource().readAll(bufferedSinkBuffer2));
                                if (bufferedSinkBuffer2 != null) {
                                    try {
                                        bufferedSinkBuffer2.close();
                                    } catch (Throwable th6) {
                                        th2 = th6;
                                    }
                                }
                            } catch (Throwable th7) {
                                if (bufferedSinkBuffer2 != null) {
                                    try {
                                        bufferedSinkBuffer2.close();
                                    } catch (Throwable th8) {
                                        kotlin.d.a(th7, th8);
                                    }
                                }
                                th2 = th7;
                                lValueOf = null;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                            kotlin.jvm.internal.h.d(lValueOf);
                        } else {
                            Response responseBuild = response.newBuilder().headers(coil.network.b.a(aVar.f14336f, response.headers())).build();
                            BufferedSink bufferedSinkBuffer3 = Okio.buffer(c().sink(((E4.c) eVar.f161b).e(0), false));
                            try {
                                new coil.network.a(responseBuild).a(bufferedSinkBuffer3);
                                mVar2 = kotlin.m.f33901a;
                                try {
                                    bufferedSinkBuffer3.close();
                                } catch (Throwable th9) {
                                    th2 = th9;
                                }
                            } catch (Throwable th10) {
                                if (bufferedSinkBuffer3 != null) {
                                    try {
                                        bufferedSinkBuffer3.close();
                                    } catch (Throwable th11) {
                                        kotlin.d.a(th10, th11);
                                    }
                                }
                                th2 = th10;
                                mVar2 = null;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                            kotlin.jvm.internal.h.d(mVar2);
                        }
                        coil.disk.h hVarX = eVar.x();
                        coil.util.k.a(response);
                        return hVarX;
                    } catch (Exception e10) {
                        Bitmap.Config[] configArr = coil.util.k.f14464a;
                        try {
                            ((E4.c) eVar.f161b).c(false);
                        } catch (Exception unused) {
                        }
                        throw e10;
                    }
                } catch (Throwable th12) {
                    coil.util.k.a(response);
                    throw th12;
                }
            }
        } else if (hVar != null) {
            coil.util.k.a(hVar);
        }
        return null;
    }
}
