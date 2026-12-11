package com.ugreen.data;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.google.gson.annotations.SerializedName;
import com.luck.picture.lib.config.PictureMimeType;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100\rHÆ\u0003J{\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0003HÖ\u0001J\t\u00102\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010 \u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u00063"}, d2 = {"Lcom/ugreen/data/ProductItemDto;", "", "id", "", "categoryId", "serialNo", "", "name", PictureMimeType.MIME_TYPE_PREFIX_IMAGE, "supportAppOffline", "supportIot", "deviceType", "productModelConfigDtoList", "", "Lcom/ugreen/data/ProductModelConfig;", "productModelResourceDtoList", "Lcom/ugreen/data/ProductModelResource;", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()I", "getCategoryId", "getSerialNo", "()Ljava/lang/String;", "getName", "getImage", "getSupportAppOffline", "getSupportIot", "getDeviceType", "getProductModelConfigDtoList", "()Ljava/util/List;", "getProductModelResourceDtoList", "productType", "getProductType", "()Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProductItemDto {

    @SerializedName("productTypeId")
    private final int categoryId;
    private final String deviceType;
    private final int id;
    private final String image;
    private final String name;
    private final List<ProductModelConfig> productModelConfigDtoList;
    private final List<ProductModelResource> productModelResourceDtoList;
    private final String serialNo;
    private final int supportAppOffline;
    private final int supportIot;

    public ProductItemDto(int i3, int i10, String serialNo, String name, String image, int i11, int i12, String str, List<ProductModelConfig> productModelConfigDtoList, List<ProductModelResource> productModelResourceDtoList) {
        h.g(serialNo, "serialNo");
        h.g(name, "name");
        h.g(image, "image");
        h.g(productModelConfigDtoList, "productModelConfigDtoList");
        h.g(productModelResourceDtoList, "productModelResourceDtoList");
        this.id = i3;
        this.categoryId = i10;
        this.serialNo = serialNo;
        this.name = name;
        this.image = image;
        this.supportAppOffline = i11;
        this.supportIot = i12;
        this.deviceType = str;
        this.productModelConfigDtoList = productModelConfigDtoList;
        this.productModelResourceDtoList = productModelResourceDtoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductItemDto copy$default(ProductItemDto productItemDto, int i3, int i10, String str, String str2, String str3, int i11, int i12, String str4, List list, List list2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i3 = productItemDto.id;
        }
        if ((i13 & 2) != 0) {
            i10 = productItemDto.categoryId;
        }
        if ((i13 & 4) != 0) {
            str = productItemDto.serialNo;
        }
        if ((i13 & 8) != 0) {
            str2 = productItemDto.name;
        }
        if ((i13 & 16) != 0) {
            str3 = productItemDto.image;
        }
        if ((i13 & 32) != 0) {
            i11 = productItemDto.supportAppOffline;
        }
        if ((i13 & 64) != 0) {
            i12 = productItemDto.supportIot;
        }
        if ((i13 & 128) != 0) {
            str4 = productItemDto.deviceType;
        }
        if ((i13 & 256) != 0) {
            list = productItemDto.productModelConfigDtoList;
        }
        if ((i13 & 512) != 0) {
            list2 = productItemDto.productModelResourceDtoList;
        }
        List list3 = list;
        List list4 = list2;
        int i14 = i12;
        String str5 = str4;
        String str6 = str3;
        int i15 = i11;
        return productItemDto.copy(i3, i10, str, str2, str6, i15, i14, str5, list3, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final List<ProductModelResource> component10() {
        return this.productModelResourceDtoList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCategoryId() {
        return this.categoryId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSerialNo() {
        return this.serialNo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSupportAppOffline() {
        return this.supportAppOffline;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSupportIot() {
        return this.supportIot;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    public final List<ProductModelConfig> component9() {
        return this.productModelConfigDtoList;
    }

    public final ProductItemDto copy(int id2, int categoryId, String serialNo, String name, String image, int supportAppOffline, int supportIot, String deviceType, List<ProductModelConfig> productModelConfigDtoList, List<ProductModelResource> productModelResourceDtoList) {
        h.g(serialNo, "serialNo");
        h.g(name, "name");
        h.g(image, "image");
        h.g(productModelConfigDtoList, "productModelConfigDtoList");
        h.g(productModelResourceDtoList, "productModelResourceDtoList");
        return new ProductItemDto(id2, categoryId, serialNo, name, image, supportAppOffline, supportIot, deviceType, productModelConfigDtoList, productModelResourceDtoList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductItemDto)) {
            return false;
        }
        ProductItemDto productItemDto = (ProductItemDto) other;
        return this.id == productItemDto.id && this.categoryId == productItemDto.categoryId && h.b(this.serialNo, productItemDto.serialNo) && h.b(this.name, productItemDto.name) && h.b(this.image, productItemDto.image) && this.supportAppOffline == productItemDto.supportAppOffline && this.supportIot == productItemDto.supportIot && h.b(this.deviceType, productItemDto.deviceType) && h.b(this.productModelConfigDtoList, productItemDto.productModelConfigDtoList) && h.b(this.productModelResourceDtoList, productItemDto.productModelResourceDtoList);
    }

    public final int getCategoryId() {
        return this.categoryId;
    }

    public final String getDeviceType() {
        return this.deviceType;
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

    public final List<ProductModelConfig> getProductModelConfigDtoList() {
        return this.productModelConfigDtoList;
    }

    public final List<ProductModelResource> getProductModelResourceDtoList() {
        return this.productModelResourceDtoList;
    }

    public final Integer getProductType() {
        Object next;
        Iterator<T> it = this.productModelConfigDtoList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!h.b(((ProductModelConfig) next).getConfKey(), "product_type"));
        ProductModelConfig productModelConfig = (ProductModelConfig) next;
        if (productModelConfig != null) {
            return Integer.valueOf(productModelConfig.getProductModelId());
        }
        return null;
    }

    public final String getSerialNo() {
        return this.serialNo;
    }

    public final int getSupportAppOffline() {
        return this.supportAppOffline;
    }

    public final int getSupportIot() {
        return this.supportIot;
    }

    public int hashCode() {
        int iC = o.c(this.supportIot, o.c(this.supportAppOffline, o.d(o.d(o.d(o.c(this.categoryId, Integer.hashCode(this.id) * 31, 31), 31, this.serialNo), 31, this.name), 31, this.image), 31), 31);
        String str = this.deviceType;
        return this.productModelResourceDtoList.hashCode() + o.e(this.productModelConfigDtoList, (iC + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public String toString() {
        int i3 = this.id;
        int i10 = this.categoryId;
        String str = this.serialNo;
        String str2 = this.name;
        String str3 = this.image;
        int i11 = this.supportAppOffline;
        int i12 = this.supportIot;
        String str4 = this.deviceType;
        List<ProductModelConfig> list = this.productModelConfigDtoList;
        List<ProductModelResource> list2 = this.productModelResourceDtoList;
        StringBuilder sbL = d.l(i3, i10, "ProductItemDto(id=", ", categoryId=", ", serialNo=");
        c.C(sbL, str, ", name=", str2, ", image=");
        c.v(i11, str3, ", supportAppOffline=", ", supportIot=", sbL);
        o.z(i12, ", deviceType=", str4, ", productModelConfigDtoList=", sbL);
        sbL.append(list);
        sbL.append(", productModelResourceDtoList=");
        sbL.append(list2);
        sbL.append(")");
        return sbL.toString();
    }
}
