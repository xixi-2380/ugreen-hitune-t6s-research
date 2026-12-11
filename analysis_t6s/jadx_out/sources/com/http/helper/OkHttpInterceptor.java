package com.http.helper;

import com.http.utils.LogUtils;
import java.io.IOException;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class OkHttpInterceptor {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ExceptionInterceptor implements Interceptor {
        private static final String TAG = "ExceptionInterceptor";

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) throws IOException {
            try {
                return chain.proceed(chain.request());
            } catch (SecurityException e10) {
                LogUtils.print(TAG, "OkHttpException " + e10);
                throw new IOException(e10);
            } catch (Exception e11) {
                LogUtils.print(TAG, "OkHttpException " + e11);
                throw new IOException(e11);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class HttpHeaderInterceptor implements Interceptor {
        private static final String TAG = "ExceptionInterceptor";

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) throws IOException {
            try {
                chain.request().newBuilder().headers(Headers.of(HttpUtils.getDefaultRequestHeader())).build();
                return chain.proceed(chain.request());
            } catch (SecurityException e10) {
                LogUtils.print(TAG, "OkHttpException " + e10);
                throw new IOException(e10);
            } catch (Exception e11) {
                LogUtils.print(TAG, "OkHttpException " + e11);
                throw new IOException(e11);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class RetryInterceptor implements Interceptor {
        private static final String TAG = "RetryInterceptor";
        private int maxCount;
        private int retryCount = 0;

        public RetryInterceptor(int i3) {
            this.maxCount = i3;
        }

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) throws IOException {
            int i3;
            Request request = chain.request();
            Response responseProceed = chain.proceed(request);
            while (!responseProceed.getIsSuccessful() && (i3 = this.retryCount) < this.maxCount) {
                this.retryCount = i3 + 1;
                LogUtils.print(TAG, "retry request: " + request.url().toString() + " count: " + this.retryCount);
                responseProceed = chain.proceed(request);
            }
            return responseProceed;
        }
    }
}
