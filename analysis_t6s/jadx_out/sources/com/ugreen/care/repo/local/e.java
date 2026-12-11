package com.ugreen.care.repo.local;

import com.google.gson.annotations.SerializedName;
import com.quick.qt.analytics.pro.az;
import com.ugreen.data.EnvData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/ugreen/care/repo/local/e;", "", "", "Lcom/ugreen/data/EnvData;", "dev", "Ljava/util/List;", "getDev", "()Ljava/util/List;", "product", az.av, "repository_prod"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class e {

    @SerializedName("dev")
    private final List<EnvData> dev;

    @SerializedName("product")
    private final List<EnvData> product;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getProduct() {
        return this.product;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return h.b(this.dev, eVar.dev) && h.b(this.product, eVar.product);
    }

    public final int hashCode() {
        return this.product.hashCode() + (this.dev.hashCode() * 31);
    }

    public final String toString() {
        return "AssetEnvData(dev=" + this.dev + ", product=" + this.product + ")";
    }
}
