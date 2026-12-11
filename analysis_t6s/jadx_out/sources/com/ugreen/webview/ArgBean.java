package com.ugreen.webview;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\u0011HÆ\u0003Jw\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\nHÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0016\u0010\u000f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0016\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00065"}, d2 = {"Lcom/ugreen/webview/ArgBean;", "", "type", "", "action", "payload", "Lcom/ugreen/webview/PayloadBean;", "content", "Lcom/ugreen/webview/ContentBean;", "recordingType", "", "text", "from", "to", "filePath", "success", "data", "Lcom/ugreen/webview/DBRequest;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ugreen/webview/PayloadBean;Lcom/ugreen/webview/ContentBean;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/ugreen/webview/DBRequest;)V", "getType", "()Ljava/lang/String;", "getAction", "getPayload", "()Lcom/ugreen/webview/PayloadBean;", "getContent", "()Lcom/ugreen/webview/ContentBean;", "getRecordingType", "()I", "getText", "getFrom", "getTo", "getFilePath", "getSuccess", "getData", "()Lcom/ugreen/webview/DBRequest;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ArgBean {

    @SerializedName("action")
    private final String action;

    @SerializedName("content")
    private final ContentBean content;

    @SerializedName("data")
    private final DBRequest data;

    @SerializedName("filePath")
    private final String filePath;

    @SerializedName("from")
    private final String from;

    @SerializedName("payload")
    private final PayloadBean payload;

    @SerializedName("recordingType")
    private final int recordingType;

    @SerializedName("success")
    private final int success;

    @SerializedName("text")
    private final String text;

    @SerializedName("to")
    private final String to;

    @SerializedName("type")
    private final String type;

    public ArgBean(String type, String action, PayloadBean payload, ContentBean content, int i3, String text, String from, String to, String filePath, int i10, DBRequest data) {
        h.g(type, "type");
        h.g(action, "action");
        h.g(payload, "payload");
        h.g(content, "content");
        h.g(text, "text");
        h.g(from, "from");
        h.g(to, "to");
        h.g(filePath, "filePath");
        h.g(data, "data");
        this.type = type;
        this.action = action;
        this.payload = payload;
        this.content = content;
        this.recordingType = i3;
        this.text = text;
        this.from = from;
        this.to = to;
        this.filePath = filePath;
        this.success = i10;
        this.data = data;
    }

    public static /* synthetic */ ArgBean copy$default(ArgBean argBean, String str, String str2, PayloadBean payloadBean, ContentBean contentBean, int i3, String str3, String str4, String str5, String str6, int i10, DBRequest dBRequest, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = argBean.type;
        }
        if ((i11 & 2) != 0) {
            str2 = argBean.action;
        }
        if ((i11 & 4) != 0) {
            payloadBean = argBean.payload;
        }
        if ((i11 & 8) != 0) {
            contentBean = argBean.content;
        }
        if ((i11 & 16) != 0) {
            i3 = argBean.recordingType;
        }
        if ((i11 & 32) != 0) {
            str3 = argBean.text;
        }
        if ((i11 & 64) != 0) {
            str4 = argBean.from;
        }
        if ((i11 & 128) != 0) {
            str5 = argBean.to;
        }
        if ((i11 & 256) != 0) {
            str6 = argBean.filePath;
        }
        if ((i11 & 512) != 0) {
            i10 = argBean.success;
        }
        if ((i11 & 1024) != 0) {
            dBRequest = argBean.data;
        }
        int i12 = i10;
        DBRequest dBRequest2 = dBRequest;
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        int i13 = i3;
        PayloadBean payloadBean2 = payloadBean;
        return argBean.copy(str, str2, payloadBean2, contentBean, i13, str9, str10, str7, str8, i12, dBRequest2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final DBRequest getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PayloadBean getPayload() {
        return this.payload;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContentBean getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRecordingType() {
        return this.recordingType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    public final ArgBean copy(String type, String action, PayloadBean payload, ContentBean content, int recordingType, String text, String from, String to, String filePath, int success, DBRequest data) {
        h.g(type, "type");
        h.g(action, "action");
        h.g(payload, "payload");
        h.g(content, "content");
        h.g(text, "text");
        h.g(from, "from");
        h.g(to, "to");
        h.g(filePath, "filePath");
        h.g(data, "data");
        return new ArgBean(type, action, payload, content, recordingType, text, from, to, filePath, success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArgBean)) {
            return false;
        }
        ArgBean argBean = (ArgBean) other;
        return h.b(this.type, argBean.type) && h.b(this.action, argBean.action) && h.b(this.payload, argBean.payload) && h.b(this.content, argBean.content) && this.recordingType == argBean.recordingType && h.b(this.text, argBean.text) && h.b(this.from, argBean.from) && h.b(this.to, argBean.to) && h.b(this.filePath, argBean.filePath) && this.success == argBean.success && h.b(this.data, argBean.data);
    }

    public final String getAction() {
        return this.action;
    }

    public final ContentBean getContent() {
        return this.content;
    }

    public final DBRequest getData() {
        return this.data;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getFrom() {
        return this.from;
    }

    public final PayloadBean getPayload() {
        return this.payload;
    }

    public final int getRecordingType() {
        return this.recordingType;
    }

    public final int getSuccess() {
        return this.success;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTo() {
        return this.to;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.data.hashCode() + o.c(this.success, o.d(o.d(o.d(o.d(o.c(this.recordingType, (this.content.hashCode() + ((this.payload.hashCode() + o.d(this.type.hashCode() * 31, 31, this.action)) * 31)) * 31, 31), 31, this.text), 31, this.from), 31, this.to), 31, this.filePath), 31);
    }

    public String toString() {
        String str = this.type;
        String str2 = this.action;
        PayloadBean payloadBean = this.payload;
        ContentBean contentBean = this.content;
        int i3 = this.recordingType;
        String str3 = this.text;
        String str4 = this.from;
        String str5 = this.to;
        String str6 = this.filePath;
        int i10 = this.success;
        DBRequest dBRequest = this.data;
        StringBuilder sbO = d.o("ArgBean(type=", str, ", action=", str2, ", payload=");
        sbO.append(payloadBean);
        sbO.append(", content=");
        sbO.append(contentBean);
        sbO.append(", recordingType=");
        o.z(i3, ", text=", str3, ", from=", sbO);
        c.C(sbO, str4, ", to=", str5, ", filePath=");
        c.v(i10, str6, ", success=", ", data=", sbO);
        sbO.append(dBRequest);
        sbO.append(")");
        return sbO.toString();
    }
}
