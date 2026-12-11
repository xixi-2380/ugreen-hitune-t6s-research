package com.ugreen.care.repo.local;

import com.google.gson.annotations.SerializedName;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/ugreen/care/repo/local/LocalDeviceBean;", "Ljava/io/Serializable;", "localDeviceName", "", "localIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLocalDeviceName", "()Ljava/lang/String;", "getLocalIcon", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "repository_prod"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LocalDeviceBean implements Serializable {

    @SerializedName("productName")
    private final String localDeviceName;

    @SerializedName(PictureMimeType.MIME_TYPE_PREFIX_IMAGE)
    private final String localIcon;

    public LocalDeviceBean(String localDeviceName, String localIcon) {
        h.g(localDeviceName, "localDeviceName");
        h.g(localIcon, "localIcon");
        this.localDeviceName = localDeviceName;
        this.localIcon = localIcon;
    }

    public static /* synthetic */ LocalDeviceBean copy$default(LocalDeviceBean localDeviceBean, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = localDeviceBean.localDeviceName;
        }
        if ((i3 & 2) != 0) {
            str2 = localDeviceBean.localIcon;
        }
        return localDeviceBean.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocalDeviceName() {
        return this.localDeviceName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocalIcon() {
        return this.localIcon;
    }

    public final LocalDeviceBean copy(String localDeviceName, String localIcon) {
        h.g(localDeviceName, "localDeviceName");
        h.g(localIcon, "localIcon");
        return new LocalDeviceBean(localDeviceName, localIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalDeviceBean)) {
            return false;
        }
        LocalDeviceBean localDeviceBean = (LocalDeviceBean) other;
        return h.b(this.localDeviceName, localDeviceBean.localDeviceName) && h.b(this.localIcon, localDeviceBean.localIcon);
    }

    public final String getLocalDeviceName() {
        return this.localDeviceName;
    }

    public final String getLocalIcon() {
        return this.localIcon;
    }

    public int hashCode() {
        return this.localIcon.hashCode() + (this.localDeviceName.hashCode() * 31);
    }

    public String toString() {
        return androidx.media3.common.d.i("LocalDeviceBean(localDeviceName=", this.localDeviceName, ", localIcon=", this.localIcon, ")");
    }
}
