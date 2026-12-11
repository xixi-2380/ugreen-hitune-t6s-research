package com.ReactNativeBlobUtil;

import java.net.SocketException;
import java.net.SocketTimeoutException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Request f14534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f14535b;

    public r(t tVar, Request request) {
        this.f14535b = tVar;
        this.f14534a = request;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        t tVar = this.f14535b;
        String str = tVar.f14542b;
        d dVar = tVar.f14541a;
        Response responseProceed = null;
        try {
            responseProceed = chain.proceed(this.f14534a);
            int iOrdinal = tVar.f14551n.ordinal();
            ResponseBody bVar = (iOrdinal == 0 || iOrdinal != 1) ? new p251u1.b(n.f14523b, str, responseProceed.body(), dVar.f14500l.booleanValue()) : new p251u1.d(n.f14523b, tVar.f14542b, responseProceed.body(), tVar.f14545f, dVar.j.booleanValue());
            return responseProceed.newBuilder().body(bVar).build();
        } catch (SocketException unused) {
            tVar.f14554q = true;
            if (responseProceed != null) {
                responseProceed.close();
            }
            return chain.proceed(chain.request());
        } catch (SocketTimeoutException unused2) {
            tVar.f14554q = true;
            if (responseProceed != null) {
                responseProceed.close();
            }
            return chain.proceed(chain.request());
        } catch (Exception unused3) {
            if (responseProceed != null) {
                responseProceed.close();
            }
            return chain.proceed(chain.request());
        }
    }
}
