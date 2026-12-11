package com.ugreen.iot.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"itemType", "Lcom/ugreen/iot/data/ItemType;", "", "getItemType", "(I)Lcom/ugreen/iot/data/ItemType;", "app_domesticProd"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MineDataKt {
    public static final ItemType getItemType(int i3) {
        ItemType.Web web = ItemType.Web.INSTANCE;
        return i3 == web.getValue() ? web : ItemType.Common.INSTANCE;
    }
}
