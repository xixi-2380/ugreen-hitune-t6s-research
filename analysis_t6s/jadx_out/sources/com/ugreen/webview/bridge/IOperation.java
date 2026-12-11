package com.ugreen.webview.bridge;

import com.ugreen.webview.DBRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\tJ\u001e\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\t¨\u0006\f"}, d2 = {"Lcom/ugreen/webview/bridge/IOperation;", "", "onInsert", "jsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDelete", "request", "Lcom/ugreen/webview/DBRequest;", "(Lcom/ugreen/webview/DBRequest;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onUpdate", "onQuery", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IOperation {
    Object onDelete(DBRequest dBRequest, JSONObject jSONObject, Continuation<Object> continuation);

    Object onInsert(JSONObject jSONObject, Continuation<Object> continuation);

    Object onQuery(DBRequest dBRequest, JSONObject jSONObject, Continuation<Object> continuation);

    Object onUpdate(DBRequest dBRequest, JSONObject jSONObject, Continuation<Object> continuation);
}
