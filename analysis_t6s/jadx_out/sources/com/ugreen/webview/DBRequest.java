package com.ugreen.webview;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010$\u001a\u0004\u0018\u00010\u0001HÆ\u0003Jh\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u000bHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014¨\u0006,"}, d2 = {"Lcom/ugreen/webview/DBRequest;", "", "requestId", "", "operation", "table", "data", "id", "", "where", "type", "", "params", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Long;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Object;)V", "getRequestId", "()Ljava/lang/String;", "getOperation", "getTable", "getData", "()Ljava/lang/Object;", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWhere", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getParams", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Long;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Object;)Lcom/ugreen/webview/DBRequest;", "equals", "", "other", "hashCode", "toString", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DBRequest {

    @SerializedName("data")
    private final Object data;

    @SerializedName("id")
    private final Long id;

    @SerializedName("operation")
    private final String operation;

    @SerializedName("params")
    private final Object params;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("table")
    private final String table;

    @SerializedName("type")
    private final Integer type;

    @SerializedName("where")
    private final Object where;

    public DBRequest(String requestId, String operation, String table, Object obj, Long l3, Object obj2, Integer num, Object obj3) {
        h.g(requestId, "requestId");
        h.g(operation, "operation");
        h.g(table, "table");
        this.requestId = requestId;
        this.operation = operation;
        this.table = table;
        this.data = obj;
        this.id = l3;
        this.where = obj2;
        this.type = num;
        this.params = obj3;
    }

    public static /* synthetic */ DBRequest copy$default(DBRequest dBRequest, String str, String str2, String str3, Object obj, Long l3, Object obj2, Integer num, Object obj3, int i3, Object obj4) {
        if ((i3 & 1) != 0) {
            str = dBRequest.requestId;
        }
        if ((i3 & 2) != 0) {
            str2 = dBRequest.operation;
        }
        if ((i3 & 4) != 0) {
            str3 = dBRequest.table;
        }
        if ((i3 & 8) != 0) {
            obj = dBRequest.data;
        }
        if ((i3 & 16) != 0) {
            l3 = dBRequest.id;
        }
        if ((i3 & 32) != 0) {
            obj2 = dBRequest.where;
        }
        if ((i3 & 64) != 0) {
            num = dBRequest.type;
        }
        if ((i3 & 128) != 0) {
            obj3 = dBRequest.params;
        }
        Integer num2 = num;
        Object obj5 = obj3;
        Long l10 = l3;
        Object obj6 = obj2;
        return dBRequest.copy(str, str2, str3, obj, l10, obj6, num2, obj5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOperation() {
        return this.operation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTable() {
        return this.table;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Object getWhere() {
        return this.where;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Object getParams() {
        return this.params;
    }

    public final DBRequest copy(String requestId, String operation, String table, Object data, Long id2, Object where, Integer type, Object params) {
        h.g(requestId, "requestId");
        h.g(operation, "operation");
        h.g(table, "table");
        return new DBRequest(requestId, operation, table, data, id2, where, type, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBRequest)) {
            return false;
        }
        DBRequest dBRequest = (DBRequest) other;
        return h.b(this.requestId, dBRequest.requestId) && h.b(this.operation, dBRequest.operation) && h.b(this.table, dBRequest.table) && h.b(this.data, dBRequest.data) && h.b(this.id, dBRequest.id) && h.b(this.where, dBRequest.where) && h.b(this.type, dBRequest.type) && h.b(this.params, dBRequest.params);
    }

    public final Object getData() {
        return this.data;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final Object getParams() {
        return this.params;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getTable() {
        return this.table;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Object getWhere() {
        return this.where;
    }

    public int hashCode() {
        int iD = o.d(o.d(this.requestId.hashCode() * 31, 31, this.operation), 31, this.table);
        Object obj = this.data;
        int iHashCode = (iD + (obj == null ? 0 : obj.hashCode())) * 31;
        Long l3 = this.id;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        Object obj2 = this.where;
        int iHashCode3 = (iHashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Integer num = this.type;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Object obj3 = this.params;
        return iHashCode4 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public String toString() {
        String str = this.requestId;
        String str2 = this.operation;
        String str3 = this.table;
        Object obj = this.data;
        Long l3 = this.id;
        Object obj2 = this.where;
        Integer num = this.type;
        Object obj3 = this.params;
        StringBuilder sbO = d.o("DBRequest(requestId=", str, ", operation=", str2, ", table=");
        sbO.append(str3);
        sbO.append(", data=");
        sbO.append(obj);
        sbO.append(", id=");
        sbO.append(l3);
        sbO.append(", where=");
        sbO.append(obj2);
        sbO.append(", type=");
        sbO.append(num);
        sbO.append(", params=");
        sbO.append(obj3);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ DBRequest(String str, String str2, String str3, Object obj, Long l3, Object obj2, Integer num, Object obj3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i3 & 8) != 0 ? null : obj, (i3 & 16) != 0 ? null : l3, (i3 & 32) != 0 ? null : obj2, (i3 & 64) != 0 ? null : num, (i3 & 128) != 0 ? null : obj3);
    }
}
