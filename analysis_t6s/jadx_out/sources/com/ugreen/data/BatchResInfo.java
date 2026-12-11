package com.ugreen.data;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.facebook.hermes.intl.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006!"}, d2 = {"Lcom/ugreen/data/BatchResInfo;", "", "id", "", "url", "", "linkUrl", Constants.SORT, "resourceContent", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getId", "()I", "getUrl", "()Ljava/lang/String;", "getLinkUrl", "getSort", "getResourceContent", "getContent", "contentType", "Lcom/ugreen/data/ResourceContentType;", "getImageUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BatchResInfo {
    private final int id;
    private final String linkUrl;
    private final String resourceContent;
    private final int sort;
    private final String url;

    public BatchResInfo(int i3, String url, String str, int i10, String str2) {
        h.g(url, "url");
        this.id = i3;
        this.url = url;
        this.linkUrl = str;
        this.sort = i10;
        this.resourceContent = str2;
    }

    public static /* synthetic */ BatchResInfo copy$default(BatchResInfo batchResInfo, int i3, String str, String str2, int i10, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = batchResInfo.id;
        }
        if ((i11 & 2) != 0) {
            str = batchResInfo.url;
        }
        if ((i11 & 4) != 0) {
            str2 = batchResInfo.linkUrl;
        }
        if ((i11 & 8) != 0) {
            i10 = batchResInfo.sort;
        }
        if ((i11 & 16) != 0) {
            str3 = batchResInfo.resourceContent;
        }
        String str4 = str3;
        String str5 = str2;
        return batchResInfo.copy(i3, str, str5, i10, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSort() {
        return this.sort;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResourceContent() {
        return this.resourceContent;
    }

    public final BatchResInfo copy(int id2, String url, String linkUrl, int sort, String resourceContent) {
        h.g(url, "url");
        return new BatchResInfo(id2, url, linkUrl, sort, resourceContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatchResInfo)) {
            return false;
        }
        BatchResInfo batchResInfo = (BatchResInfo) other;
        return this.id == batchResInfo.id && h.b(this.url, batchResInfo.url) && h.b(this.linkUrl, batchResInfo.linkUrl) && this.sort == batchResInfo.sort && h.b(this.resourceContent, batchResInfo.resourceContent);
    }

    public final String getContent(ResourceContentType contentType) {
        h.g(contentType, "contentType");
        if (contentType != ResourceContentType.TEXT) {
            return "";
        }
        String str = this.resourceContent;
        return (str == null && (str = this.linkUrl) == null) ? "" : str;
    }

    public final int getId() {
        return this.id;
    }

    public final String getImageUrl(ResourceContentType contentType) {
        h.g(contentType, "contentType");
        return contentType == ResourceContentType.URL ? this.url : "";
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final String getResourceContent() {
        return this.resourceContent;
    }

    public final int getSort() {
        return this.sort;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iD = o.d(Integer.hashCode(this.id) * 31, 31, this.url);
        String str = this.linkUrl;
        int iC = o.c(this.sort, (iD + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.resourceContent;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        int i3 = this.id;
        String str = this.url;
        String str2 = this.linkUrl;
        int i10 = this.sort;
        String str3 = this.resourceContent;
        StringBuilder sbN = d.n("BatchResInfo(id=", i3, ", url=", str, ", linkUrl=");
        c.v(i10, str2, ", sort=", ", resourceContent=", sbN);
        return d1.p(str3, ")", sbN);
    }
}
