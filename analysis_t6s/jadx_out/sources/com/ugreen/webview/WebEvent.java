package com.ugreen.webview;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ugreen/webview/WebEvent;", "", "type", "", "args", "Lcom/ugreen/webview/ArgsBean;", "<init>", "(Ljava/lang/String;Lcom/ugreen/webview/ArgsBean;)V", "getType", "()Ljava/lang/String;", "getArgs", "()Lcom/ugreen/webview/ArgsBean;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WebEvent {

    @SerializedName("args")
    private final ArgsBean args;

    @SerializedName("type")
    private final String type;

    public WebEvent(String type, ArgsBean args) {
        h.g(type, "type");
        h.g(args, "args");
        this.type = type;
        this.args = args;
    }

    public static /* synthetic */ WebEvent copy$default(WebEvent webEvent, String str, ArgsBean argsBean, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = webEvent.type;
        }
        if ((i3 & 2) != 0) {
            argsBean = webEvent.args;
        }
        return webEvent.copy(str, argsBean);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ArgsBean getArgs() {
        return this.args;
    }

    public final WebEvent copy(String type, ArgsBean args) {
        h.g(type, "type");
        h.g(args, "args");
        return new WebEvent(type, args);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebEvent)) {
            return false;
        }
        WebEvent webEvent = (WebEvent) other;
        return h.b(this.type, webEvent.type) && h.b(this.args, webEvent.args);
    }

    public final ArgsBean getArgs() {
        return this.args;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.args.hashCode() + (this.type.hashCode() * 31);
    }

    public String toString() {
        return "WebEvent(type=" + this.type + ", args=" + this.args + ")";
    }
}
