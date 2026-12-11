package com.ugreen.iot.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/ugreen/iot/data/AssetEnvData;", "", "dev", "", "Lcom/ugreen/iot/data/EnvData;", "product", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getDev", "()Ljava/util/List;", "getProduct", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AssetEnvData {
    public static final int $stable = 8;
    private final List<EnvData> dev;
    private final List<EnvData> product;

    public AssetEnvData(List<EnvData> dev, List<EnvData> product) {
        h.g(dev, "dev");
        h.g(product, "product");
        this.dev = dev;
        this.product = product;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AssetEnvData copy$default(AssetEnvData assetEnvData, List list, List list2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = assetEnvData.dev;
        }
        if ((i3 & 2) != 0) {
            list2 = assetEnvData.product;
        }
        return assetEnvData.copy(list, list2);
    }

    public final List<EnvData> component1() {
        return this.dev;
    }

    public final List<EnvData> component2() {
        return this.product;
    }

    public final AssetEnvData copy(List<EnvData> dev, List<EnvData> product) {
        h.g(dev, "dev");
        h.g(product, "product");
        return new AssetEnvData(dev, product);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetEnvData)) {
            return false;
        }
        AssetEnvData assetEnvData = (AssetEnvData) other;
        return h.b(this.dev, assetEnvData.dev) && h.b(this.product, assetEnvData.product);
    }

    public final List<EnvData> getDev() {
        return this.dev;
    }

    public final List<EnvData> getProduct() {
        return this.product;
    }

    public int hashCode() {
        return this.product.hashCode() + (this.dev.hashCode() * 31);
    }

    public String toString() {
        return "AssetEnvData(dev=" + this.dev + ", product=" + this.product + ")";
    }
}
