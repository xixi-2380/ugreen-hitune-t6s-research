package com.ugreen.data;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/ugreen/data/ProductModelResource;", "", "resourceKey", "", "resourceId", "resourceName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getResourceKey", "()Ljava/lang/String;", "getResourceId", "getResourceName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProductModelResource {
    private final String resourceId;
    private final String resourceKey;
    private final String resourceName;

    public ProductModelResource(String resourceKey, String resourceId, String resourceName) {
        h.g(resourceKey, "resourceKey");
        h.g(resourceId, "resourceId");
        h.g(resourceName, "resourceName");
        this.resourceKey = resourceKey;
        this.resourceId = resourceId;
        this.resourceName = resourceName;
    }

    public static /* synthetic */ ProductModelResource copy$default(ProductModelResource productModelResource, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = productModelResource.resourceKey;
        }
        if ((i3 & 2) != 0) {
            str2 = productModelResource.resourceId;
        }
        if ((i3 & 4) != 0) {
            str3 = productModelResource.resourceName;
        }
        return productModelResource.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResourceKey() {
        return this.resourceKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResourceId() {
        return this.resourceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResourceName() {
        return this.resourceName;
    }

    public final ProductModelResource copy(String resourceKey, String resourceId, String resourceName) {
        h.g(resourceKey, "resourceKey");
        h.g(resourceId, "resourceId");
        h.g(resourceName, "resourceName");
        return new ProductModelResource(resourceKey, resourceId, resourceName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductModelResource)) {
            return false;
        }
        ProductModelResource productModelResource = (ProductModelResource) other;
        return h.b(this.resourceKey, productModelResource.resourceKey) && h.b(this.resourceId, productModelResource.resourceId) && h.b(this.resourceName, productModelResource.resourceName);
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

    public int hashCode() {
        return this.resourceName.hashCode() + o.d(this.resourceKey.hashCode() * 31, 31, this.resourceId);
    }

    public String toString() {
        return d1.p(this.resourceName, ")", d.o("ProductModelResource(resourceKey=", this.resourceKey, ", resourceId=", this.resourceId, ", resourceName="));
    }
}
