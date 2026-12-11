package com.ugreen.iot.data;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import p051dc.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\\\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u001a\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b&\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u0011R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010(\u001a\u0004\b\t\u0010\u0017\"\u0004\b)\u0010*R\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010(\u001a\u0004\b\n\u0010\u0017\"\u0004\b+\u0010*R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b-\u0010\u001a¨\u0006."}, d2 = {"Lcom/ugreen/iot/data/ItemData;", "", "", "draId", "", "name", "des", "type", "", "isTop", "isBottom", "Lkotlin/Function0;", "Lkotlin/m;", ViewProps.ON_CLICK, "<init>", "(ILjava/lang/String;Ljava/lang/String;IZZLdc/a;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Z", "component6", "component7", "()Ldc/a;", "copy", "(ILjava/lang/String;Ljava/lang/String;IZZLdc/a;)Lcom/ugreen/iot/data/ItemData;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getDraId", "Ljava/lang/String;", "getName", "getDes", "getType", "Z", "setTop", "(Z)V", "setBottom", "Ldc/a;", "getOnClick", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ItemData {
    public static final int $stable = 8;
    private final String des;
    private final int draId;
    private boolean isBottom;
    private boolean isTop;
    private final String name;
    private final a onClick;
    private final int type;

    public ItemData(int i3, String name, String des, int i10, boolean z10, boolean z11, a onClick) {
        h.g(name, "name");
        h.g(des, "des");
        h.g(onClick, "onClick");
        this.draId = i3;
        this.name = name;
        this.des = des;
        this.type = i10;
        this.isTop = z10;
        this.isBottom = z11;
        this.onClick = onClick;
    }

    public static /* synthetic */ ItemData copy$default(ItemData itemData, int i3, String str, String str2, int i10, boolean z10, boolean z11, a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = itemData.draId;
        }
        if ((i11 & 2) != 0) {
            str = itemData.name;
        }
        if ((i11 & 4) != 0) {
            str2 = itemData.des;
        }
        if ((i11 & 8) != 0) {
            i10 = itemData.type;
        }
        if ((i11 & 16) != 0) {
            z10 = itemData.isTop;
        }
        if ((i11 & 32) != 0) {
            z11 = itemData.isBottom;
        }
        if ((i11 & 64) != 0) {
            aVar = itemData.onClick;
        }
        boolean z12 = z11;
        a aVar2 = aVar;
        boolean z13 = z10;
        String str3 = str2;
        return itemData.copy(i3, str, str3, i10, z13, z12, aVar2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDraId() {
        return this.draId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDes() {
        return this.des;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsTop() {
        return this.isTop;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsBottom() {
        return this.isBottom;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final a getOnClick() {
        return this.onClick;
    }

    public final ItemData copy(int draId, String name, String des, int type, boolean isTop, boolean isBottom, a onClick) {
        h.g(name, "name");
        h.g(des, "des");
        h.g(onClick, "onClick");
        return new ItemData(draId, name, des, type, isTop, isBottom, onClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemData)) {
            return false;
        }
        ItemData itemData = (ItemData) other;
        return this.draId == itemData.draId && h.b(this.name, itemData.name) && h.b(this.des, itemData.des) && this.type == itemData.type && this.isTop == itemData.isTop && this.isBottom == itemData.isBottom && h.b(this.onClick, itemData.onClick);
    }

    public final String getDes() {
        return this.des;
    }

    public final int getDraId() {
        return this.draId;
    }

    public final String getName() {
        return this.name;
    }

    public final a getOnClick() {
        return this.onClick;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return this.onClick.hashCode() + d1.e(d1.e(o.c(this.type, o.d(o.d(Integer.hashCode(this.draId) * 31, 31, this.name), 31, this.des), 31), 31, this.isTop), 31, this.isBottom);
    }

    public final boolean isBottom() {
        return this.isBottom;
    }

    public final boolean isTop() {
        return this.isTop;
    }

    public final void setBottom(boolean z10) {
        this.isBottom = z10;
    }

    public final void setTop(boolean z10) {
        this.isTop = z10;
    }

    public String toString() {
        int i3 = this.draId;
        String str = this.name;
        String str2 = this.des;
        int i10 = this.type;
        boolean z10 = this.isTop;
        boolean z11 = this.isBottom;
        a aVar = this.onClick;
        StringBuilder sbN = d.n("ItemData(draId=", i3, ", name=", str, ", des=");
        c.v(i10, str2, ", type=", ", isTop=", sbN);
        sbN.append(z10);
        sbN.append(", isBottom=");
        sbN.append(z11);
        sbN.append(", onClick=");
        sbN.append(aVar);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ ItemData(int i3, String str, String str2, int i10, boolean z10, boolean z11, a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, str, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? ItemType.Common.INSTANCE.getValue() : i10, (i11 & 16) != 0 ? false : z10, (i11 & 32) != 0 ? false : z11, (i11 & 64) != 0 ? new E9.a(0) : aVar);
    }
}
