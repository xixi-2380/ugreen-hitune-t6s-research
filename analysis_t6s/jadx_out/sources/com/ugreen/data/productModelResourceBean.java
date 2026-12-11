package com.ugreen.data;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/ugreen/data/productModelResourceBean;", "", "id", "", "resourceName", "", "resourceKey", "resourceId", "resourceVersion", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()I", "getResourceName", "()Ljava/lang/String;", "getResourceKey", "getResourceId", "getResourceVersion", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class productModelResourceBean {
    private final int id;
    private final String resourceId;
    private final String resourceKey;
    private final String resourceName;
    private final int resourceVersion;

    public productModelResourceBean(int i3, String resourceName, String resourceKey, String resourceId, int i10) {
        h.g(resourceName, "resourceName");
        h.g(resourceKey, "resourceKey");
        h.g(resourceId, "resourceId");
        this.id = i3;
        this.resourceName = resourceName;
        this.resourceKey = resourceKey;
        this.resourceId = resourceId;
        this.resourceVersion = i10;
    }

    public static /* synthetic */ productModelResourceBean copy$default(productModelResourceBean productmodelresourcebean, int i3, String str, String str2, String str3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = productmodelresourcebean.id;
        }
        if ((i11 & 2) != 0) {
            str = productmodelresourcebean.resourceName;
        }
        if ((i11 & 4) != 0) {
            str2 = productmodelresourcebean.resourceKey;
        }
        if ((i11 & 8) != 0) {
            str3 = productmodelresourcebean.resourceId;
        }
        if ((i11 & 16) != 0) {
            i10 = productmodelresourcebean.resourceVersion;
        }
        int i12 = i10;
        String str4 = str2;
        return productmodelresourcebean.copy(i3, str, str4, str3, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResourceName() {
        return this.resourceName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResourceKey() {
        return this.resourceKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResourceId() {
        return this.resourceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getResourceVersion() {
        return this.resourceVersion;
    }

    public final productModelResourceBean copy(int id2, String resourceName, String resourceKey, String resourceId, int resourceVersion) {
        h.g(resourceName, "resourceName");
        h.g(resourceKey, "resourceKey");
        h.g(resourceId, "resourceId");
        return new productModelResourceBean(id2, resourceName, resourceKey, resourceId, resourceVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof productModelResourceBean)) {
            return false;
        }
        productModelResourceBean productmodelresourcebean = (productModelResourceBean) other;
        return this.id == productmodelresourcebean.id && h.b(this.resourceName, productmodelresourcebean.resourceName) && h.b(this.resourceKey, productmodelresourcebean.resourceKey) && h.b(this.resourceId, productmodelresourcebean.resourceId) && this.resourceVersion == productmodelresourcebean.resourceVersion;
    }

    public final int getId() {
        return this.id;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getResourceKey() {
        return this.resourceKey;
    }

    public final String getResourceName() {
        return this.resourceName;
    }

    public final int getResourceVersion() {
        return this.resourceVersion;
    }

    public int hashCode() {
        return Integer.hashCode(this.resourceVersion) + o.d(o.d(o.d(Integer.hashCode(this.id) * 31, 31, this.resourceName), 31, this.resourceKey), 31, this.resourceId);
    }

    public String toString() {
        int i3 = this.id;
        String str = this.resourceName;
        String str2 = this.resourceKey;
        String str3 = this.resourceId;
        int i10 = this.resourceVersion;
        StringBuilder sbN = d.n("productModelResourceBean(id=", i3, ", resourceName=", str, ", resourceKey=");
        c.C(sbN, str2, ", resourceId=", str3, ", resourceVersion=");
        return o.p(sbN, i10, ")");
    }
}
