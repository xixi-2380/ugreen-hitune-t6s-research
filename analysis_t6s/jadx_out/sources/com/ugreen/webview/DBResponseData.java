package com.ugreen.webview;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.google.gson.annotations.SerializedName;
import com.quick.qt.analytics.pro.j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/ugreen/webview/DBResponseData;", "", "requestId", "", "success", "", j.ai, "data", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Object;)V", "getRequestId", "()Ljava/lang/String;", "getSuccess", "()Z", "getError", "getData", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DBResponseData {

    @SerializedName("data")
    private final Object data;

    @SerializedName(j.ai)
    private final String error;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("success")
    private final boolean success;

    public DBResponseData(String requestId, boolean z10, String error, Object obj) {
        h.g(requestId, "requestId");
        h.g(error, "error");
        this.requestId = requestId;
        this.success = z10;
        this.error = error;
        this.data = obj;
    }

    public static /* synthetic */ DBResponseData copy$default(DBResponseData dBResponseData, String str, boolean z10, String str2, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            str = dBResponseData.requestId;
        }
        if ((i3 & 2) != 0) {
            z10 = dBResponseData.success;
        }
        if ((i3 & 4) != 0) {
            str2 = dBResponseData.error;
        }
        if ((i3 & 8) != 0) {
            obj = dBResponseData.data;
        }
        return dBResponseData.copy(str, z10, str2, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    public final DBResponseData copy(String requestId, boolean success, String error, Object data) {
        h.g(requestId, "requestId");
        h.g(error, "error");
        return new DBResponseData(requestId, success, error, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBResponseData)) {
            return false;
        }
        DBResponseData dBResponseData = (DBResponseData) other;
        return h.b(this.requestId, dBResponseData.requestId) && this.success == dBResponseData.success && h.b(this.error, dBResponseData.error) && h.b(this.data, dBResponseData.data);
    }

    public final Object getData() {
        return this.data;
    }

    public final String getError() {
        return this.error;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iD = o.d(d1.e(this.requestId.hashCode() * 31, 31, this.success), 31, this.error);
        Object obj = this.data;
        return iD + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        String str = this.requestId;
        boolean z10 = this.success;
        String str2 = this.error;
        Object obj = this.data;
        StringBuilder sbP = d.p("DBResponseData(requestId=", str, ", success=", z10, ", error=");
        sbP.append(str2);
        sbP.append(", data=");
        sbP.append(obj);
        sbP.append(")");
        return sbP.toString();
    }

    public /* synthetic */ DBResponseData(String str, boolean z10, String str2, Object obj, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? true : z10, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? null : obj);
    }
}
