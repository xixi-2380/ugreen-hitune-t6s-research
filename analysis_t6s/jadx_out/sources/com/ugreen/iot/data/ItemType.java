package com.ugreen.iot.data;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/ugreen/iot/data/ItemType;", "", TmpConstant.PROPERTY_VALUE, "", "<init>", "(I)V", "getValue", "()I", "isCommon", "", "isWeb", "Common", "Web", "Lcom/ugreen/iot/data/ItemType$Common;", "Lcom/ugreen/iot/data/ItemType$Web;", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ItemType {
    public static final int $stable = 0;
    private final int value;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/data/ItemType$Common;", "Lcom/ugreen/iot/data/ItemType;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Common extends ItemType {
        public static final int $stable = 0;
        public static final Common INSTANCE = new Common();

        private Common() {
            super(1, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/data/ItemType$Web;", "Lcom/ugreen/iot/data/ItemType;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Web extends ItemType {
        public static final int $stable = 0;
        public static final Web INSTANCE = new Web();

        private Web() {
            super(2, null);
        }
    }

    public /* synthetic */ ItemType(int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3);
    }

    public final int getValue() {
        return this.value;
    }

    public final boolean isCommon() {
        return equals(Common.INSTANCE);
    }

    public final boolean isWeb() {
        return equals(Web.INSTANCE);
    }

    private ItemType(int i3) {
        this.value = i3;
    }
}
