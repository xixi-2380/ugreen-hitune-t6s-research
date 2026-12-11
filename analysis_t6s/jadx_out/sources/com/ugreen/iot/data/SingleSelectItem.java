package com.ugreen.iot.data;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/ugreen/iot/data/SingleSelectItem;", "", "name", "", "subName", TmpConstant.PAYLOAD_CODE, "isSelected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getSubName", "getCode", "()Z", "setSelected", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SingleSelectItem {
    public static final int $stable = 8;
    private final String code;
    private boolean isSelected;
    private final String name;
    private final String subName;

    public SingleSelectItem(String name, String subName, String code, boolean z10) {
        h.g(name, "name");
        h.g(subName, "subName");
        h.g(code, "code");
        this.name = name;
        this.subName = subName;
        this.code = code;
        this.isSelected = z10;
    }

    public static /* synthetic */ SingleSelectItem copy$default(SingleSelectItem singleSelectItem, String str, String str2, String str3, boolean z10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = singleSelectItem.name;
        }
        if ((i3 & 2) != 0) {
            str2 = singleSelectItem.subName;
        }
        if ((i3 & 4) != 0) {
            str3 = singleSelectItem.code;
        }
        if ((i3 & 8) != 0) {
            z10 = singleSelectItem.isSelected;
        }
        return singleSelectItem.copy(str, str2, str3, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubName() {
        return this.subName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final SingleSelectItem copy(String name, String subName, String code, boolean isSelected) {
        h.g(name, "name");
        h.g(subName, "subName");
        h.g(code, "code");
        return new SingleSelectItem(name, subName, code, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleSelectItem)) {
            return false;
        }
        SingleSelectItem singleSelectItem = (SingleSelectItem) other;
        return h.b(this.name, singleSelectItem.name) && h.b(this.subName, singleSelectItem.subName) && h.b(this.code, singleSelectItem.code) && this.isSelected == singleSelectItem.isSelected;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSubName() {
        return this.subName;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isSelected) + o.d(o.d(this.name.hashCode() * 31, 31, this.subName), 31, this.code);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public String toString() {
        String str = this.name;
        String str2 = this.subName;
        String str3 = this.code;
        boolean z10 = this.isSelected;
        StringBuilder sbO = d.o("SingleSelectItem(name=", str, ", subName=", str2, ", code=");
        sbO.append(str3);
        sbO.append(", isSelected=");
        sbO.append(z10);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ SingleSelectItem(String str, String str2, String str3, boolean z10, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i3 & 8) != 0 ? false : z10);
    }
}
