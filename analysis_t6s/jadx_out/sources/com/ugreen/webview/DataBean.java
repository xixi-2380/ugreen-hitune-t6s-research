package com.ugreen.webview;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/ugreen/webview/DataBean;", "", "arg", "Lcom/ugreen/webview/ArgBean;", "<init>", "(Lcom/ugreen/webview/ArgBean;)V", "getArg", "()Lcom/ugreen/webview/ArgBean;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DataBean {

    @SerializedName("arg")
    private final ArgBean arg;

    public DataBean(ArgBean arg) {
        h.g(arg, "arg");
        this.arg = arg;
    }

    public static /* synthetic */ DataBean copy$default(DataBean dataBean, ArgBean argBean, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            argBean = dataBean.arg;
        }
        return dataBean.copy(argBean);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ArgBean getArg() {
        return this.arg;
    }

    public final DataBean copy(ArgBean arg) {
        h.g(arg, "arg");
        return new DataBean(arg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DataBean) && h.b(this.arg, ((DataBean) other).arg);
    }

    public final ArgBean getArg() {
        return this.arg;
    }

    public int hashCode() {
        return this.arg.hashCode();
    }

    public String toString() {
        return "DataBean(arg=" + this.arg + ")";
    }
}
