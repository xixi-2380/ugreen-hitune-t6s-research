package com.ugreen.data;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.luck.picture.lib.config.PictureMimeType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0003012Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00110\rj\b\u0012\u0004\u0012\u00020\u0011`\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0019\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fHÆ\u0003J\u0019\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00110\rj\b\u0012\u0004\u0012\u00020\u0011`\u000fHÆ\u0003J\u0085\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\u0018\b\u0002\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00110\rj\b\u0012\u0004\u0012\u00020\u0011`\u000fHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR!\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR!\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00110\rj\b\u0012\u0004\u0012\u00020\u0011`\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001f¨\u00063"}, d2 = {"Lcom/ugreen/data/Products;", "", "id", "", "serialNo", "", "productTypeId", "productTypeName", "name", PictureMimeType.MIME_TYPE_PREFIX_IMAGE, "productAiConfigDto", "Lcom/ugreen/data/Products$roductAiConfig;", "productModelConfigDtoList", "Ljava/util/ArrayList;", "Lcom/ugreen/data/Products$roductModelConfig;", "Lkotlin/collections/ArrayList;", "productModelResourceDtoList", "Lcom/ugreen/data/Products$productModelResource;", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ugreen/data/Products$roductAiConfig;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getId", "()I", "getSerialNo", "()Ljava/lang/String;", "getProductTypeId", "getProductTypeName", "getName", "getImage", "getProductAiConfigDto", "()Lcom/ugreen/data/Products$roductAiConfig;", "getProductModelConfigDtoList", "()Ljava/util/ArrayList;", "getProductModelResourceDtoList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "roductModelConfig", "productModelResource", "roductAiConfig", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Products {
    private final int id;
    private final String image;
    private final String name;
    private final roductAiConfig productAiConfigDto;
    private final ArrayList<roductModelConfig> productModelConfigDtoList;
    private final ArrayList<productModelResource> productModelResourceDtoList;
    private final int productTypeId;
    private final String productTypeName;
    private final String serialNo;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/ugreen/data/Products$productModelResource;", "", "resourceKey", "", "resourceId", "resourceName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getResourceKey", "()Ljava/lang/String;", "getResourceId", "getResourceName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class productModelResource {
        private final String resourceId;
        private final String resourceKey;
        private final String resourceName;

        public productModelResource(String resourceKey, String resourceId, String resourceName) {
            h.g(resourceKey, "resourceKey");
            h.g(resourceId, "resourceId");
            h.g(resourceName, "resourceName");
            this.resourceKey = resourceKey;
            this.resourceId = resourceId;
            this.resourceName = resourceName;
        }

        public static /* synthetic */ productModelResource copy$default(productModelResource productmodelresource, String str, String str2, String str3, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = productmodelresource.resourceKey;
            }
            if ((i3 & 2) != 0) {
                str2 = productmodelresource.resourceId;
            }
            if ((i3 & 4) != 0) {
                str3 = productmodelresource.resourceName;
            }
            return productmodelresource.copy(str, str2, str3);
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

        public final productModelResource copy(String resourceKey, String resourceId, String resourceName) {
            h.g(resourceKey, "resourceKey");
            h.g(resourceId, "resourceId");
            h.g(resourceName, "resourceName");
            return new productModelResource(resourceKey, resourceId, resourceName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof productModelResource)) {
                return false;
            }
            productModelResource productmodelresource = (productModelResource) other;
            return h.b(this.resourceKey, productmodelresource.resourceKey) && h.b(this.resourceId, productmodelresource.resourceId) && h.b(this.resourceName, productmodelresource.resourceName);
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
            return d1.p(this.resourceName, ")", d.o("productModelResource(resourceKey=", this.resourceKey, ", resourceId=", this.resourceId, ", resourceName="));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/ugreen/data/Products$roductAiConfig;", "", "supportAi", "", "supportAiModelList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "<init>", "(ZLjava/util/ArrayList;)V", "getSupportAi", "()Z", "getSupportAiModelList", "()Ljava/util/ArrayList;", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class roductAiConfig {
        private final boolean supportAi;
        private final ArrayList<Integer> supportAiModelList;

        public roductAiConfig(boolean z10, ArrayList<Integer> supportAiModelList) {
            h.g(supportAiModelList, "supportAiModelList");
            this.supportAi = z10;
            this.supportAiModelList = supportAiModelList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ roductAiConfig copy$default(roductAiConfig roductaiconfig, boolean z10, ArrayList arrayList, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z10 = roductaiconfig.supportAi;
            }
            if ((i3 & 2) != 0) {
                arrayList = roductaiconfig.supportAiModelList;
            }
            return roductaiconfig.copy(z10, arrayList);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSupportAi() {
            return this.supportAi;
        }

        public final ArrayList<Integer> component2() {
            return this.supportAiModelList;
        }

        public final roductAiConfig copy(boolean supportAi, ArrayList<Integer> supportAiModelList) {
            h.g(supportAiModelList, "supportAiModelList");
            return new roductAiConfig(supportAi, supportAiModelList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof roductAiConfig)) {
                return false;
            }
            roductAiConfig roductaiconfig = (roductAiConfig) other;
            return this.supportAi == roductaiconfig.supportAi && h.b(this.supportAiModelList, roductaiconfig.supportAiModelList);
        }

        public final boolean getSupportAi() {
            return this.supportAi;
        }

        public final ArrayList<Integer> getSupportAiModelList() {
            return this.supportAiModelList;
        }

        public int hashCode() {
            return this.supportAiModelList.hashCode() + (Boolean.hashCode(this.supportAi) * 31);
        }

        public String toString() {
            return "roductAiConfig(supportAi=" + this.supportAi + ", supportAiModelList=" + this.supportAiModelList + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/ugreen/data/Products$roductModelConfig;", "", "confKey", "", "productModelId", "", "<init>", "(Ljava/lang/String;I)V", "getConfKey", "()Ljava/lang/String;", "getProductModelId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class roductModelConfig {
        private final String confKey;
        private final int productModelId;

        public roductModelConfig(String confKey, int i3) {
            h.g(confKey, "confKey");
            this.confKey = confKey;
            this.productModelId = i3;
        }

        public static /* synthetic */ roductModelConfig copy$default(roductModelConfig roductmodelconfig, String str, int i3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = roductmodelconfig.confKey;
            }
            if ((i10 & 2) != 0) {
                i3 = roductmodelconfig.productModelId;
            }
            return roductmodelconfig.copy(str, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getConfKey() {
            return this.confKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getProductModelId() {
            return this.productModelId;
        }

        public final roductModelConfig copy(String confKey, int productModelId) {
            h.g(confKey, "confKey");
            return new roductModelConfig(confKey, productModelId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof roductModelConfig)) {
                return false;
            }
            roductModelConfig roductmodelconfig = (roductModelConfig) other;
            return h.b(this.confKey, roductmodelconfig.confKey) && this.productModelId == roductmodelconfig.productModelId;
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
            return "roductModelConfig(confKey=" + this.confKey + ", productModelId=" + this.productModelId + ")";
        }
    }

    public Products(int i3, String serialNo, int i10, String productTypeName, String name, String image, roductAiConfig roductaiconfig, ArrayList<roductModelConfig> productModelConfigDtoList, ArrayList<productModelResource> productModelResourceDtoList) {
        h.g(serialNo, "serialNo");
        h.g(productTypeName, "productTypeName");
        h.g(name, "name");
        h.g(image, "image");
        h.g(productModelConfigDtoList, "productModelConfigDtoList");
        h.g(productModelResourceDtoList, "productModelResourceDtoList");
        this.id = i3;
        this.serialNo = serialNo;
        this.productTypeId = i10;
        this.productTypeName = productTypeName;
        this.name = name;
        this.image = image;
        this.productAiConfigDto = roductaiconfig;
        this.productModelConfigDtoList = productModelConfigDtoList;
        this.productModelResourceDtoList = productModelResourceDtoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Products copy$default(Products products, int i3, String str, int i10, String str2, String str3, String str4, roductAiConfig roductaiconfig, ArrayList arrayList, ArrayList arrayList2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = products.id;
        }
        if ((i11 & 2) != 0) {
            str = products.serialNo;
        }
        if ((i11 & 4) != 0) {
            i10 = products.productTypeId;
        }
        if ((i11 & 8) != 0) {
            str2 = products.productTypeName;
        }
        if ((i11 & 16) != 0) {
            str3 = products.name;
        }
        if ((i11 & 32) != 0) {
            str4 = products.image;
        }
        if ((i11 & 64) != 0) {
            roductaiconfig = products.productAiConfigDto;
        }
        if ((i11 & 128) != 0) {
            arrayList = products.productModelConfigDtoList;
        }
        if ((i11 & 256) != 0) {
            arrayList2 = products.productModelResourceDtoList;
        }
        ArrayList arrayList3 = arrayList;
        ArrayList arrayList4 = arrayList2;
        String str5 = str4;
        roductAiConfig roductaiconfig2 = roductaiconfig;
        String str6 = str3;
        int i12 = i10;
        return products.copy(i3, str, i12, str2, str6, str5, roductaiconfig2, arrayList3, arrayList4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSerialNo() {
        return this.serialNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getProductTypeId() {
        return this.productTypeId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductTypeName() {
        return this.productTypeName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final roductAiConfig getProductAiConfigDto() {
        return this.productAiConfigDto;
    }

    public final ArrayList<roductModelConfig> component8() {
        return this.productModelConfigDtoList;
    }

    public final ArrayList<productModelResource> component9() {
        return this.productModelResourceDtoList;
    }

    public final Products copy(int id2, String serialNo, int productTypeId, String productTypeName, String name, String image, roductAiConfig productAiConfigDto, ArrayList<roductModelConfig> productModelConfigDtoList, ArrayList<productModelResource> productModelResourceDtoList) {
        h.g(serialNo, "serialNo");
        h.g(productTypeName, "productTypeName");
        h.g(name, "name");
        h.g(image, "image");
        h.g(productModelConfigDtoList, "productModelConfigDtoList");
        h.g(productModelResourceDtoList, "productModelResourceDtoList");
        return new Products(id2, serialNo, productTypeId, productTypeName, name, image, productAiConfigDto, productModelConfigDtoList, productModelResourceDtoList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Products)) {
            return false;
        }
        Products products = (Products) other;
        return this.id == products.id && h.b(this.serialNo, products.serialNo) && this.productTypeId == products.productTypeId && h.b(this.productTypeName, products.productTypeName) && h.b(this.name, products.name) && h.b(this.image, products.image) && h.b(this.productAiConfigDto, products.productAiConfigDto) && h.b(this.productModelConfigDtoList, products.productModelConfigDtoList) && h.b(this.productModelResourceDtoList, products.productModelResourceDtoList);
    }

    public final int getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final roductAiConfig getProductAiConfigDto() {
        return this.productAiConfigDto;
    }

    public final ArrayList<roductModelConfig> getProductModelConfigDtoList() {
        return this.productModelConfigDtoList;
    }

    public final ArrayList<productModelResource> getProductModelResourceDtoList() {
        return this.productModelResourceDtoList;
    }

    public final int getProductTypeId() {
        return this.productTypeId;
    }

    public final String getProductTypeName() {
        return this.productTypeName;
    }

    public final String getSerialNo() {
        return this.serialNo;
    }

    public int hashCode() {
        int iD = o.d(o.d(o.d(o.c(this.productTypeId, o.d(Integer.hashCode(this.id) * 31, 31, this.serialNo), 31), 31, this.productTypeName), 31, this.name), 31, this.image);
        roductAiConfig roductaiconfig = this.productAiConfigDto;
        return this.productModelResourceDtoList.hashCode() + ((this.productModelConfigDtoList.hashCode() + ((iD + (roductaiconfig == null ? 0 : roductaiconfig.hashCode())) * 31)) * 31);
    }

    public String toString() {
        int i3 = this.id;
        String str = this.serialNo;
        int i10 = this.productTypeId;
        String str2 = this.productTypeName;
        String str3 = this.name;
        String str4 = this.image;
        roductAiConfig roductaiconfig = this.productAiConfigDto;
        ArrayList<roductModelConfig> arrayList = this.productModelConfigDtoList;
        ArrayList<productModelResource> arrayList2 = this.productModelResourceDtoList;
        StringBuilder sbN = d.n("Products(id=", i3, ", serialNo=", str, ", productTypeId=");
        o.z(i10, ", productTypeName=", str2, ", name=", sbN);
        c.C(sbN, str3, ", image=", str4, ", productAiConfigDto=");
        sbN.append(roductaiconfig);
        sbN.append(", productModelConfigDtoList=");
        sbN.append(arrayList);
        sbN.append(", productModelResourceDtoList=");
        sbN.append(arrayList2);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ Products(int i3, String str, int i10, String str2, String str3, String str4, roductAiConfig roductaiconfig, ArrayList arrayList, ArrayList arrayList2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, str, i10, str2, str3, str4, (i11 & 64) != 0 ? null : roductaiconfig, arrayList, arrayList2);
    }
}
