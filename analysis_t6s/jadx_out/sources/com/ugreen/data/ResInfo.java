package com.ugreen.data;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.facebook.hermes.intl.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/ugreen/data/ResInfo;", "", "id", "", "url", "", "linkUrl", Constants.SORT, "<init>", "(ILjava/lang/String;Ljava/lang/String;I)V", "getId", "()I", "getUrl", "()Ljava/lang/String;", "getLinkUrl", "getSort", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResInfo {
    private final int id;
    private final String linkUrl;
    private final int sort;
    private final String url;

    public ResInfo(int i3, String url, String linkUrl, int i10) {
        h.g(url, "url");
        h.g(linkUrl, "linkUrl");
        this.id = i3;
        this.url = url;
        this.linkUrl = linkUrl;
        this.sort = i10;
    }

    public static /* synthetic */ ResInfo copy$default(ResInfo resInfo, int i3, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = resInfo.id;
        }
        if ((i11 & 2) != 0) {
            str = resInfo.url;
        }
        if ((i11 & 4) != 0) {
            str2 = resInfo.linkUrl;
        }
        if ((i11 & 8) != 0) {
            i10 = resInfo.sort;
        }
        return resInfo.copy(i3, str, str2, i10);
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

    public final ResInfo copy(int id2, String url, String linkUrl, int sort) {
        h.g(url, "url");
        h.g(linkUrl, "linkUrl");
        return new ResInfo(id2, url, linkUrl, sort);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResInfo)) {
            return false;
        }
        ResInfo resInfo = (ResInfo) other;
        return this.id == resInfo.id && h.b(this.url, resInfo.url) && h.b(this.linkUrl, resInfo.linkUrl) && this.sort == resInfo.sort;
    }

    public final int getId() {
        return this.id;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final int getSort() {
        return this.sort;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Integer.hashCode(this.sort) + o.d(o.d(Integer.hashCode(this.id) * 31, 31, this.url), 31, this.linkUrl);
    }

    public String toString() {
        int i3 = this.id;
        String str = this.url;
        String str2 = this.linkUrl;
        int i10 = this.sort;
        StringBuilder sbN = d.n("ResInfo(id=", i3, ", url=", str, ", linkUrl=");
        sbN.append(str2);
        sbN.append(", sort=");
        sbN.append(i10);
        sbN.append(")");
        return sbN.toString();
    }
}
