package com.ugreen.data;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u0019\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005HÆ\u0003J=\u0010\u000f\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/ugreen/data/EnvInfo;", "", "productModelConfigDtoList", "Ljava/util/ArrayList;", "Lcom/ugreen/data/productModelConfigBean;", "Lkotlin/collections/ArrayList;", "productModelResourceDtoList", "Lcom/ugreen/data/productModelResourceBean;", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getProductModelConfigDtoList", "()Ljava/util/ArrayList;", "getProductModelResourceDtoList", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EnvInfo {
    private final ArrayList<productModelConfigBean> productModelConfigDtoList;
    private final ArrayList<productModelResourceBean> productModelResourceDtoList;

    public EnvInfo(ArrayList<productModelConfigBean> productModelConfigDtoList, ArrayList<productModelResourceBean> productModelResourceDtoList) {
        h.g(productModelConfigDtoList, "productModelConfigDtoList");
        h.g(productModelResourceDtoList, "productModelResourceDtoList");
        this.productModelConfigDtoList = productModelConfigDtoList;
        this.productModelResourceDtoList = productModelResourceDtoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EnvInfo copy$default(EnvInfo envInfo, ArrayList arrayList, ArrayList arrayList2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            arrayList = envInfo.productModelConfigDtoList;
        }
        if ((i3 & 2) != 0) {
            arrayList2 = envInfo.productModelResourceDtoList;
        }
        return envInfo.copy(arrayList, arrayList2);
    }

    public final ArrayList<productModelConfigBean> component1() {
        return this.productModelConfigDtoList;
    }

    public final ArrayList<productModelResourceBean> component2() {
        return this.productModelResourceDtoList;
    }

    public final EnvInfo copy(ArrayList<productModelConfigBean> productModelConfigDtoList, ArrayList<productModelResourceBean> productModelResourceDtoList) {
        h.g(productModelConfigDtoList, "productModelConfigDtoList");
        h.g(productModelResourceDtoList, "productModelResourceDtoList");
        return new EnvInfo(productModelConfigDtoList, productModelResourceDtoList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnvInfo)) {
            return false;
        }
        EnvInfo envInfo = (EnvInfo) other;
        return h.b(this.productModelConfigDtoList, envInfo.productModelConfigDtoList) && h.b(this.productModelResourceDtoList, envInfo.productModelResourceDtoList);
    }

    public final ArrayList<productModelConfigBean> getProductModelConfigDtoList() {
        return this.productModelConfigDtoList;
    }

    public final ArrayList<productModelResourceBean> getProductModelResourceDtoList() {
        return this.productModelResourceDtoList;
    }

    public int hashCode() {
        return this.productModelResourceDtoList.hashCode() + (this.productModelConfigDtoList.hashCode() * 31);
    }

    public String toString() {
        return "EnvInfo(productModelConfigDtoList=" + this.productModelConfigDtoList + ", productModelResourceDtoList=" + this.productModelResourceDtoList + ")";
    }
}
