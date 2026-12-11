package com.ugreen.data;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.facebook.react.modules.dialog.AlertFragment;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/ugreen/data/ProductSubGroupDto;", "", "id", "", "parentId", "name", "", AlertFragment.ARG_ITEMS, "", "Lcom/ugreen/data/ProductItemDto;", "<init>", "(IILjava/lang/String;Ljava/util/List;)V", "getId", "()I", "getParentId", "getName", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProductSubGroupDto {

    @SerializedName("productTypeId")
    private final int id;

    @SerializedName("childData")
    private final List<ProductItemDto> items;

    @SerializedName("productTypeName")
    private final String name;

    @SerializedName("parentProductTypeId")
    private final int parentId;

    public ProductSubGroupDto(int i3, int i10, String name, List<ProductItemDto> items) {
        h.g(name, "name");
        h.g(items, "items");
        this.id = i3;
        this.parentId = i10;
        this.name = name;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductSubGroupDto copy$default(ProductSubGroupDto productSubGroupDto, int i3, int i10, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = productSubGroupDto.id;
        }
        if ((i11 & 2) != 0) {
            i10 = productSubGroupDto.parentId;
        }
        if ((i11 & 4) != 0) {
            str = productSubGroupDto.name;
        }
        if ((i11 & 8) != 0) {
            list = productSubGroupDto.items;
        }
        return productSubGroupDto.copy(i3, i10, str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getParentId() {
        return this.parentId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<ProductItemDto> component4() {
        return this.items;
    }

    public final ProductSubGroupDto copy(int id2, int parentId, String name, List<ProductItemDto> items) {
        h.g(name, "name");
        h.g(items, "items");
        return new ProductSubGroupDto(id2, parentId, name, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductSubGroupDto)) {
            return false;
        }
        ProductSubGroupDto productSubGroupDto = (ProductSubGroupDto) other;
        return this.id == productSubGroupDto.id && this.parentId == productSubGroupDto.parentId && h.b(this.name, productSubGroupDto.name) && h.b(this.items, productSubGroupDto.items);
    }

    public final int getId() {
        return this.id;
    }

    public final List<ProductItemDto> getItems() {
        return this.items;
    }

    public final String getName() {
        return this.name;
    }

    public final int getParentId() {
        return this.parentId;
    }

    public int hashCode() {
        return this.items.hashCode() + o.d(o.c(this.parentId, Integer.hashCode(this.id) * 31, 31), 31, this.name);
    }

    public String toString() {
        int i3 = this.id;
        int i10 = this.parentId;
        String str = this.name;
        List<ProductItemDto> list = this.items;
        StringBuilder sbL = d.l(i3, i10, "ProductSubGroupDto(id=", ", parentId=", ", name=");
        sbL.append(str);
        sbL.append(", items=");
        sbL.append(list);
        sbL.append(")");
        return sbL.toString();
    }
}
