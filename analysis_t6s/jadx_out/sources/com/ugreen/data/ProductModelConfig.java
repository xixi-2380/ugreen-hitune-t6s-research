package com.ugreen.data;

import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/ugreen/data/ProductModelConfig;", "", "confKey", "", "productModelId", "", "<init>", "(Ljava/lang/String;I)V", "getConfKey", "()Ljava/lang/String;", "getProductModelId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProductModelConfig {
    private final String confKey;
    private final int productModelId;

    public ProductModelConfig(String confKey, int i3) {
        h.g(confKey, "confKey");
        this.confKey = confKey;
        this.productModelId = i3;
    }

    public static /* synthetic */ ProductModelConfig copy$default(ProductModelConfig productModelConfig, String str, int i3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productModelConfig.confKey;
        }
        if ((i10 & 2) != 0) {
            i3 = productModelConfig.productModelId;
        }
        return productModelConfig.copy(str, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfKey() {
        return this.confKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getProductModelId() {
        return this.productModelId;
    }

    public final ProductModelConfig copy(String confKey, int productModelId) {
        h.g(confKey, "confKey");
        return new ProductModelConfig(confKey, productModelId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductModelConfig)) {
            return false;
        }
        ProductModelConfig productModelConfig = (ProductModelConfig) other;
        return h.b(this.confKey, productModelConfig.confKey) && this.productModelId == productModelConfig.productModelId;
    }

    public final String getConfKey() {
        return this.confKey;
    }

    public final int getProductModelId() {
        return this.productModelId;
    }

    public int hashCode() {
        return Integer.hashCode(this.productModelId) + (this.confKey.hashCode() * 31);
    }

    public String toString() {
        return "ProductModelConfig(confKey=" + this.confKey + ", productModelId=" + this.productModelId + ")";
    }
}
