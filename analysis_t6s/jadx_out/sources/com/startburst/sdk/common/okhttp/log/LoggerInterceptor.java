package com.startburst.sdk.common.okhttp.log;

import android.text.TextUtils;
import java.io.IOException;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import p169n2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class LoggerInterceptor implements Interceptor {
    public static final String TAG = "OkHttpUtils";
    private boolean showResponse;
    private String tag;

    public LoggerInterceptor(String str) {
        this(str, false);
    }

    private String bodyToString(Request request) {
        try {
            Request requestBuild = request.newBuilder().build();
            Buffer buffer = new Buffer();
            requestBuild.body().writeTo(buffer);
            return buffer.readUtf8();
        } catch (IOException unused) {
            return "something error when show requestBody.";
        }
    }

    private boolean isText(MediaType mediaType) {
        if (mediaType.type() != null && mediaType.type().equals("text")) {
            return true;
        }
        if (mediaType.subtype() != null) {
            return mediaType.subtype().equals("json") || mediaType.subtype().equals("xml") || mediaType.subtype().equals("html") || mediaType.subtype().equals("webviewhtml");
        }
        return false;
    }

    private void logForRequest(Request request) {
        MediaType contentType;
        String str;
        String str2;
        try {
            String string = request.url().toString();
            Headers headers = request.headers();
            a.b(this.tag, "========request'log=======");
            a.b(this.tag, "method : " + request.method());
            a.b(this.tag, "url : " + string);
            if (headers != null && headers.size() > 0) {
                a.b(this.tag, "headers : " + headers.toString());
            }
            RequestBody requestBodyBody = request.body();
            if (requestBodyBody != null && (contentType = requestBodyBody.getContentType()) != null) {
                a.b(this.tag, "requestBody's contentType : " + contentType.toString());
                if (isText(contentType)) {
                    str = this.tag;
                    str2 = "requestBody's content : " + bodyToString(request);
                } else {
                    str = this.tag;
                    str2 = "requestBody's content :  maybe [file part] , too large too print , ignored!";
                }
                a.b(str, str2);
            }
            a.b(this.tag, "========request'log=======end");
        } catch (Exception unused) {
        }
    }

    private Response logForResponse(Response response) {
        ResponseBody responseBodyBody;
        MediaType mediaType;
        try {
            a.b(this.tag, "========response'log=======");
            Response responseBuild = response.newBuilder().build();
            a.b(this.tag, "url : " + responseBuild.request().url());
            a.b(this.tag, "code : " + responseBuild.code());
            a.b(this.tag, "protocol : " + responseBuild.protocol());
            if (!TextUtils.isEmpty(responseBuild.message())) {
                a.b(this.tag, "message : " + responseBuild.message());
            }
            if (this.showResponse && (responseBodyBody = responseBuild.body()) != null && (mediaType = responseBodyBody.getMediaType()) != null) {
                a.b(this.tag, "responseBody's contentType : " + mediaType.toString());
                if (isText(mediaType)) {
                    String strString = responseBodyBody.string();
                    a.b(this.tag, "responseBody's content : " + strString);
                    return response.newBuilder().body(ResponseBody.create(mediaType, strString)).build();
                }
                a.b(this.tag, "responseBody's content :  maybe [file part] , too large too print , ignored!");
            }
            a.b(this.tag, "========response'log=======end");
        } catch (Exception unused) {
        }
        return response;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        logForRequest(request);
        return logForResponse(chain.proceed(request));
    }

    public LoggerInterceptor(String str, boolean z10) {
        str = TextUtils.isEmpty(str) ? TAG : str;
        this.showResponse = z10;
        this.tag = str;
    }
}
