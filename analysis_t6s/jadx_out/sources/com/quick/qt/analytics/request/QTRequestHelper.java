package com.quick.qt.analytics.request;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.autotrack.o;
import com.quick.qt.analytics.pro.d;
import com.quick.qt.analytics.pro.e;
import com.quick.qt.analytics.pro.f;
import com.quick.qt.analytics.pro.g;
import com.quick.qt.commonsdk.statistics.common.MLog;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class QTRequestHelper {
    private static final int TIMEOUT = 3000;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {
        private QTRequestCallback callBack;
        private int connectionTimeout = 3000;
        private String httpUrl;
        private QTHttpMethod method;
        private JSONObject paramsMap;

        public Builder(QTHttpMethod qTHttpMethod, String str) {
            this.method = qTHttpMethod;
            this.httpUrl = str;
        }

        public Builder callback(QTRequestCallback qTRequestCallback) {
            this.callBack = qTRequestCallback;
            return this;
        }

        public Builder connectionTimeout(int i3) {
            this.connectionTimeout = i3;
            return this;
        }

        public void execute() {
            new QTRequestHelper(this.method, this.httpUrl, this.paramsMap, this.connectionTimeout, this.callBack);
        }

        public Builder params(JSONObject jSONObject) {
            this.paramsMap = jSONObject;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getErrorMsgFromResponse(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return "错误详情 [" + jSONObject.optInt(TmpConstant.PAYLOAD_CODE) + "]: " + jSONObject.optString("msg");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getResultCode(String str) {
        try {
            int iOptInt = new JSONObject(str).optInt(TmpConstant.PAYLOAD_CODE);
            if (iOptInt != -1) {
                return iOptInt;
            }
            return -1;
        } catch (Exception unused) {
        }
    }

    private void httpRequestGet(QTHttpMethod qTHttpMethod, final String str, JSONObject jSONObject, final int i3, final QTRequestCallback qTRequestCallback) {
        final String string = jSONObject.toString();
        QTHttpManager.execute(new Runnable() { // from class: com.quick.qt.analytics.request.QTRequestHelper.1
            @Override // java.lang.Runnable
            public void run() {
                HashMap map = new HashMap(1);
                map.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
                e eVar = new e(str, e.a.GET, map, new f() { // from class: com.quick.qt.analytics.request.QTRequestHelper.1.1
                    @Override // com.quick.qt.analytics.pro.f
                    public void onRequestFailed(Throwable th) {
                        MLog.e("request share params failed: " + th.getMessage());
                        qTRequestCallback.onResultFail(th);
                    }

                    @Override // com.quick.qt.analytics.pro.f
                    public void onRequestSuccess(String str2) {
                        MLog.i("request share params success: " + str2);
                        if (TextUtils.isEmpty(str2)) {
                            qTRequestCallback.onResultFail(new Throwable(d.EmptyResponse.a()));
                        }
                        int resultCode = QTRequestHelper.getResultCode(str2);
                        if (resultCode != g.OK.a()) {
                            qTRequestCallback.onResultFail(new Throwable(QTRequestHelper.getErrorMsgFromResponse(str2)));
                            return;
                        }
                        try {
                            qTRequestCallback.onResultSuccess(resultCode, new JSONObject(str2));
                        } catch (Exception e10) {
                            qTRequestCallback.onResultFail(e10);
                            MLog.e("parse share params result failed: " + str2);
                        }
                    }

                    @Override // com.quick.qt.analytics.pro.f
                    public void onStartRequest() {
                        MLog.i("QTRequestHelper httpRequestGet params: " + string);
                    }
                });
                int i10 = i3;
                eVar.a((i10 <= 0 || i10 > 10) ? 3000 : i10 * 1000, string);
            }
        });
    }

    private void httpRequestPost(QTHttpMethod qTHttpMethod, final String str, JSONObject jSONObject, final int i3, final QTRequestCallback qTRequestCallback) {
        final String string = jSONObject.toString();
        QTHttpManager.execute(new Runnable() { // from class: com.quick.qt.analytics.request.QTRequestHelper.2
            @Override // java.lang.Runnable
            public void run() {
                HashMap map = new HashMap(1);
                map.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
                e eVar = new e(str, e.a.POST, map, new f() { // from class: com.quick.qt.analytics.request.QTRequestHelper.2.1
                    @Override // com.quick.qt.analytics.pro.f
                    public void onRequestFailed(Throwable th) {
                        MLog.e("QTRequestHelper request failed: " + th.getMessage());
                        qTRequestCallback.onResultFail(th);
                    }

                    @Override // com.quick.qt.analytics.pro.f
                    public void onRequestSuccess(String str2) {
                        MLog.i("QTRequestHelper request success: " + o.a(str2));
                        if (TextUtils.isEmpty(str2)) {
                            qTRequestCallback.onResultFail(new Throwable(d.EmptyResponse.a()));
                        }
                        int resultCode = QTRequestHelper.getResultCode(str2);
                        if (resultCode != g.OK.a()) {
                            qTRequestCallback.onResultFail(new Throwable(QTRequestHelper.getErrorMsgFromResponse(str2)));
                            return;
                        }
                        try {
                            qTRequestCallback.onResultSuccess(resultCode, new JSONObject(str2));
                        } catch (Exception e10) {
                            qTRequestCallback.onResultFail(e10);
                            MLog.e("QTRequestHelper parse result failed: " + str2);
                        }
                    }

                    @Override // com.quick.qt.analytics.pro.f
                    public void onStartRequest() {
                        MLog.i("QTRequestHelper httpRequestGet start request: " + string);
                    }
                });
                int i10 = i3;
                eVar.a((i10 <= 0 || i10 > 10) ? 3000 : i10 * 1000, string);
            }
        });
    }

    private QTRequestHelper(QTHttpMethod qTHttpMethod, String str, JSONObject jSONObject, int i3, QTRequestCallback qTRequestCallback) {
        if (qTHttpMethod == QTHttpMethod.GET) {
            httpRequestGet(qTHttpMethod, str, jSONObject, i3, qTRequestCallback);
        } else if (qTHttpMethod == QTHttpMethod.POST) {
            httpRequestPost(qTHttpMethod, str, jSONObject, i3, qTRequestCallback);
        }
    }
}
