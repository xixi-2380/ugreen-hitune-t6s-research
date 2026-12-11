package com.ugreen.rnmodule.ear.model;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.facebook.hermes.intl.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/OtaCheckParams;", "", "currentVersion", "", "deviceModel", Constants.LOCALE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCurrentVersion", "()Ljava/lang/String;", "getDeviceModel", "getLocale", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OtaCheckParams {
    private final String currentVersion;
    private final String deviceModel;
    private final String locale;

    public OtaCheckParams(String currentVersion, String deviceModel, String str) {
        h.g(currentVersion, "currentVersion");
        h.g(deviceModel, "deviceModel");
        this.currentVersion = currentVersion;
        this.deviceModel = deviceModel;
        this.locale = str;
    }

    public static /* synthetic */ OtaCheckParams copy$default(OtaCheckParams otaCheckParams, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = otaCheckParams.currentVersion;
        }
        if ((i3 & 2) != 0) {
            str2 = otaCheckParams.deviceModel;
        }
        if ((i3 & 4) != 0) {
            str3 = otaCheckParams.locale;
        }
        return otaCheckParams.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrentVersion() {
        return this.currentVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    public final OtaCheckParams copy(String currentVersion, String deviceModel, String locale) {
        h.g(currentVersion, "currentVersion");
        h.g(deviceModel, "deviceModel");
        return new OtaCheckParams(currentVersion, deviceModel, locale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OtaCheckParams)) {
            return false;
        }
        OtaCheckParams otaCheckParams = (OtaCheckParams) other;
        return h.b(this.currentVersion, otaCheckParams.currentVersion) && h.b(this.deviceModel, otaCheckParams.deviceModel) && h.b(this.locale, otaCheckParams.locale);
    }

    public final String getCurrentVersion() {
        return this.currentVersion;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getLocale() {
        return this.locale;
    }

    public int hashCode() {
        int iD = o.d(this.currentVersion.hashCode() * 31, 31, this.deviceModel);
        String str = this.locale;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return d1.p(this.locale, ")", d.o("OtaCheckParams(currentVersion=", this.currentVersion, ", deviceModel=", this.deviceModel, ", locale="));
    }

    public /* synthetic */ OtaCheckParams(String str, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? null : str3);
    }
}
