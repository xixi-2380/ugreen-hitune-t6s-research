package com.startburst.sdk.core.model;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/startburst/sdk/core/model/VoiceChatIntent;", "", "()V", "intent", "", "getIntent", "()Ljava/lang/String;", "setIntent", "(Ljava/lang/String;)V", "query", "getQuery", "setQuery", "requestId", "getRequestId", "setRequestId", TmpConstant.PROPERTY_VALUE, "getValue", "setValue", "toString", "StarburstSdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VoiceChatIntent {
    private String intent;
    private String query;
    private String requestId;
    private String value;

    public final String getIntent() {
        return this.intent;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getValue() {
        return this.value;
    }

    public final void setIntent(String str) {
        this.intent = str;
    }

    public final void setQuery(String str) {
        this.query = str;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "intent = " + this.intent + " ,query = " + this.query + " ,requestId = " + this.requestId + " ,value = " + this.value;
    }
}
