package D9;

import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.dbmigr.e;
import com.ugreen.common.l;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.h;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f929b;
    public final p051dc.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f930d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CompletableFuture f931e;

    public d(e eVar, p051dc.a aVar, p051dc.a aVar2) {
        this.f928a = eVar;
        this.f929b = aVar;
        this.c = aVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String str;
        h.g(chain, "chain");
        Request request = chain.request();
        try {
            Response responseProceed = chain.proceed(request);
            try {
                if (new JSONObject(responseProceed.peekBody(Long.MAX_VALUE).string()).optInt(TmpConstant.PAYLOAD_CODE) == 100003) {
                    synchronized (this.f930d) {
                        try {
                            if (this.f931e != null) {
                                boolean z10 = l.f27667a;
                                Log.d("TokenRefresh", "锁内检查：已有token刷新请求在进行，跳过当前请求");
                            } else {
                                boolean z11 = l.f27667a;
                                Log.d("TokenRefresh", "开始创建token刷新请求");
                                this.f931e = CompletableFuture.supplyAsync(new c(this, 0 == true ? 1 : 0));
                                try {
                                    Log.d("TokenRefresh", "等待token刷新完成");
                                    CompletableFuture completableFuture = this.f931e;
                                    h.d(completableFuture);
                                    str = (String) completableFuture.get(30L, TimeUnit.SECONDS);
                                    Log.d("TokenRefresh", "token刷新完成，结果: " + (str != null));
                                    this.f931e = null;
                                } catch (Exception e10) {
                                    boolean z12 = l.f27667a;
                                    Log.e("TokenRefresh", "刷新token超时: " + e10.getMessage());
                                    this.f931e = null;
                                    str = null;
                                }
                            }
                            str = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (str != null && str.length() != 0) {
                        Request.Builder builderNewBuilder = request.newBuilder();
                        builderNewBuilder.removeHeader("Authorization");
                        builderNewBuilder.addHeader("Authorization", str);
                        Request requestBuild = builderNewBuilder.build();
                        this.f928a.invoke(str);
                        responseProceed.close();
                        return chain.proceed(requestBuild);
                    }
                }
            } catch (Exception unused) {
            }
            return responseProceed;
        } catch (Exception e11) {
            String str2 = "网络请求失败";
            if (e11 instanceof SocketTimeoutException) {
                str2 = "连接超时，请检查网络";
            } else if (e11 instanceof ConnectException) {
                str2 = "无法连接到服务器";
            } else if (e11 instanceof UnknownHostException) {
                str2 = "无法解析主机地址";
            }
            return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(400).message(str2).body(ResponseBody.Companion.create$default(ResponseBody.INSTANCE, o.C("{\"error\":\"", str2, "\"}"), (MediaType) null, 1, (Object) null)).build();
        }
    }
}
