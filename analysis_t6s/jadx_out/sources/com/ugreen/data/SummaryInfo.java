package com.ugreen.data;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/ugreen/data/SummaryInfo;", "", TmpConstant.PAYLOAD_CODE, "", TmpConstant.SERVICE_DESC, "data", "Lcom/ugreen/data/Data;", az.bq, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ugreen/data/Data;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getDesc", "getData", "()Lcom/ugreen/data/Data;", "getSid", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SummaryInfo {
    private final String code;
    private final Data data;
    private final String desc;
    private final String sid;

    public SummaryInfo(String code, String desc, Data data, String sid) {
        h.g(code, "code");
        h.g(desc, "desc");
        h.g(sid, "sid");
        this.code = code;
        this.desc = desc;
        this.data = data;
        this.sid = sid;
    }

    public static /* synthetic */ SummaryInfo copy$default(SummaryInfo summaryInfo, String str, String str2, Data data, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = summaryInfo.code;
        }
        if ((i3 & 2) != 0) {
            str2 = summaryInfo.desc;
        }
        if ((i3 & 4) != 0) {
            data = summaryInfo.data;
        }
        if ((i3 & 8) != 0) {
            str3 = summaryInfo.sid;
        }
        return summaryInfo.copy(str, str2, data, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Data getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSid() {
        return this.sid;
    }

    public final SummaryInfo copy(String code, String desc, Data data, String sid) {
        h.g(code, "code");
        h.g(desc, "desc");
        h.g(sid, "sid");
        return new SummaryInfo(code, desc, data, sid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SummaryInfo)) {
            return false;
        }
        SummaryInfo summaryInfo = (SummaryInfo) other;
        return h.b(this.code, summaryInfo.code) && h.b(this.desc, summaryInfo.desc) && h.b(this.data, summaryInfo.data) && h.b(this.sid, summaryInfo.sid);
    }

    public final String getCode() {
        return this.code;
    }

    public final Data getData() {
        return this.data;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getSid() {
        return this.sid;
    }

    public int hashCode() {
        int iD = o.d(this.code.hashCode() * 31, 31, this.desc);
        Data data = this.data;
        return this.sid.hashCode() + ((iD + (data == null ? 0 : data.hashCode())) * 31);
    }

    public String toString() {
        String str = this.code;
        String str2 = this.desc;
        Data data = this.data;
        String str3 = this.sid;
        StringBuilder sbO = d.o("SummaryInfo(code=", str, ", desc=", str2, ", data=");
        sbO.append(data);
        sbO.append(", sid=");
        sbO.append(str3);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ SummaryInfo(String str, String str2, Data data, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? null : data, str3);
    }
}
