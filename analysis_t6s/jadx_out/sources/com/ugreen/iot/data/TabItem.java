package com.ugreen.iot.data;

import androidx.compose.foundation.text.o;
import com.ugreen.iot.viewModel.MainTab;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J8\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/ugreen/iot/data/TabItem;", "", "tab", "Lcom/ugreen/iot/viewModel/MainTab;", "title", "", "iconRes", "selectedIconRes", "<init>", "(Lcom/ugreen/iot/viewModel/MainTab;IILjava/lang/Integer;)V", "getTab", "()Lcom/ugreen/iot/viewModel/MainTab;", "getTitle", "()I", "getIconRes", "getSelectedIconRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Lcom/ugreen/iot/viewModel/MainTab;IILjava/lang/Integer;)Lcom/ugreen/iot/data/TabItem;", "equals", "", "other", "hashCode", "toString", "", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TabItem {
    public static final int $stable = 0;
    private final int iconRes;
    private final Integer selectedIconRes;
    private final MainTab tab;
    private final int title;

    public TabItem(MainTab tab, int i3, int i10, Integer num) {
        h.g(tab, "tab");
        this.tab = tab;
        this.title = i3;
        this.iconRes = i10;
        this.selectedIconRes = num;
    }

    public static /* synthetic */ TabItem copy$default(TabItem tabItem, MainTab mainTab, int i3, int i10, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            mainTab = tabItem.tab;
        }
        if ((i11 & 2) != 0) {
            i3 = tabItem.title;
        }
        if ((i11 & 4) != 0) {
            i10 = tabItem.iconRes;
        }
        if ((i11 & 8) != 0) {
            num = tabItem.selectedIconRes;
        }
        return tabItem.copy(mainTab, i3, i10, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MainTab getTab() {
        return this.tab;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public final TabItem copy(MainTab tab, int title, int iconRes, Integer selectedIconRes) {
        h.g(tab, "tab");
        return new TabItem(tab, title, iconRes, selectedIconRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabItem)) {
            return false;
        }
        TabItem tabItem = (TabItem) other;
        return this.tab == tabItem.tab && this.title == tabItem.title && this.iconRes == tabItem.iconRes && h.b(this.selectedIconRes, tabItem.selectedIconRes);
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final Integer getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public final MainTab getTab() {
        return this.tab;
    }

    public final int getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iC = o.c(this.iconRes, o.c(this.title, this.tab.hashCode() * 31, 31), 31);
        Integer num = this.selectedIconRes;
        return iC + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "TabItem(tab=" + this.tab + ", title=" + this.title + ", iconRes=" + this.iconRes + ", selectedIconRes=" + this.selectedIconRes + ")";
    }

    public /* synthetic */ TabItem(MainTab mainTab, int i3, int i10, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(mainTab, i3, i10, (i11 & 8) != 0 ? null : num);
    }
}
