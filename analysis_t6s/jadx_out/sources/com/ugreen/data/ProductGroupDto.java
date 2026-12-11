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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/ugreen/data/ProductGroupDto;", "", "id", "", "name", "", AlertFragment.ARG_ITEMS, "", "Lcom/ugreen/data/ProductItemDto;", "subGroups", "Lcom/ugreen/data/ProductSubGroupDto;", "<init>", "(ILjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getSubGroups", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProductGroupDto {

    @SerializedName("productTypeId")
    private final int id;

    @SerializedName("childData")
    private final List<ProductItemDto> items;

    @SerializedName("productTypeName")
    private final String name;

    @SerializedName("childProductType")
    private final List<ProductSubGroupDto> subGroups;

    public ProductGroupDto(int i3, String name, List<ProductItemDto> items, List<ProductSubGroupDto> subGroups) {
        h.g(name, "name");
        h.g(items, "items");
        h.g(subGroups, "subGroups");
        this.id = i3;
        this.name = name;
        this.items = items;
        this.subGroups = subGroups;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductGroupDto copy$default(ProductGroupDto productGroupDto, int i3, String str, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = productGroupDto.id;
        }
        if ((i10 & 2) != 0) {
            str = productGroupDto.name;
        }
        if ((i10 & 4) != 0) {
            list = productGroupDto.items;
        }
        if ((i10 & 8) != 0) {
            list2 = productGroupDto.subGroups;
        }
        return productGroupDto.copy(i3, str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<ProductItemDto> component3() {
        return this.items;
    }

    public final List<ProductSubGroupDto> component4() {
        return this.subGroups;
    }

    public final ProductGroupDto copy(int id2, String name, List<ProductItemDto> items, List<ProductSubGroupDto> subGroups) {
        h.g(name, "name");
        h.g(items, "items");
        h.g(subGroups, "subGroups");
        return new ProductGroupDto(id2, name, items, subGroups);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductGroupDto)) {
            return false;
        }
        ProductGroupDto productGroupDto = (ProductGroupDto) other;
        return this.id == productGroupDto.id && h.b(this.name, productGroupDto.name) && h.b(this.items, productGroupDto.items) && h.b(this.subGroups, productGroupDto.subGroups);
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

    public final List<ProductSubGroupDto> getSubGroups() {
        return this.subGroups;
    }

    public int hashCode() {
        return this.subGroups.hashCode() + o.e(this.items, o.d(Integer.hashCode(this.id) * 31, 31, this.name), 31);
    }

    public String toString() {
        int i3 = this.id;
        String str = this.name;
        List<ProductItemDto> list = this.items;
        List<ProductSubGroupDto> list2 = this.subGroups;
        StringBuilder sbN = d.n("ProductGroupDto(id=", i3, ", name=", str, ", items=");
        sbN.append(list);
        sbN.append(", subGroups=");
        sbN.append(list2);
        sbN.append(")");
        return sbN.toString();
    }
}
