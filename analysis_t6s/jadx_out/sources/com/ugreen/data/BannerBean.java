package com.ugreen.data;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\n\"\u0004\b\u0013\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/ugreen/data/BannerBean;", "", "type", "", MapBundleKey.MapObjKey.OBJ_SRC, "", "resId", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "getType", "()Ljava/lang/Integer;", "setType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSrc", "()Ljava/lang/String;", "setSrc", "(Ljava/lang/String;)V", "getResId", "setResId", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BannerBean {
    private Integer resId;
    private String src;
    private Integer type;

    public BannerBean() {
        this(null, null, null, 7, null);
    }

    public final Integer getResId() {
        return this.resId;
    }

    public final String getSrc() {
        return this.src;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setResId(Integer num) {
        this.resId = num;
    }

    public final void setSrc(String str) {
        this.src = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public BannerBean(Integer num, String str, Integer num2) {
        this.type = num;
        this.src = str;
        this.resId = num2;
    }

    public /* synthetic */ BannerBean(Integer num, String str, Integer num2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : num, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : num2);
    }
}
