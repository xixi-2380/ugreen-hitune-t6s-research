package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/OtaStartParams;", "", "md5", "", "filePath", "productName", "version", "otaUpgradeType", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getMd5", "()Ljava/lang/String;", "getFilePath", "getProductName", "getVersion", "getOtaUpgradeType", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OtaStartParams {
    private final String filePath;
    private final String md5;
    private final int otaUpgradeType;
    private final String productName;
    private final String version;

    public OtaStartParams(String md5, String str, String str2, String str3, int i3) {
        h.g(md5, "md5");
        this.md5 = md5;
        this.filePath = str;
        this.productName = str2;
        this.version = str3;
        this.otaUpgradeType = i3;
    }

    public static /* synthetic */ OtaStartParams copy$default(OtaStartParams otaStartParams, String str, String str2, String str3, String str4, int i3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = otaStartParams.md5;
        }
        if ((i10 & 2) != 0) {
            str2 = otaStartParams.filePath;
        }
        if ((i10 & 4) != 0) {
            str3 = otaStartParams.productName;
        }
        if ((i10 & 8) != 0) {
            str4 = otaStartParams.version;
        }
        if ((i10 & 16) != 0) {
            i3 = otaStartParams.otaUpgradeType;
        }
        int i11 = i3;
        String str5 = str3;
        return otaStartParams.copy(str, str2, str5, str4, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOtaUpgradeType() {
        return this.otaUpgradeType;
    }

    public final OtaStartParams copy(String md5, String filePath, String productName, String version, int otaUpgradeType) {
        h.g(md5, "md5");
        return new OtaStartParams(md5, filePath, productName, version, otaUpgradeType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OtaStartParams)) {
            return false;
        }
        OtaStartParams otaStartParams = (OtaStartParams) other;
        return h.b(this.md5, otaStartParams.md5) && h.b(this.filePath, otaStartParams.filePath) && h.b(this.productName, otaStartParams.productName) && h.b(this.version, otaStartParams.version) && this.otaUpgradeType == otaStartParams.otaUpgradeType;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final int getOtaUpgradeType() {
        return this.otaUpgradeType;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = this.md5.hashCode() * 31;
        String str = this.filePath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.version;
        return Integer.hashCode(this.otaUpgradeType) + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.md5;
        String str2 = this.filePath;
        String str3 = this.productName;
        String str4 = this.version;
        int i3 = this.otaUpgradeType;
        StringBuilder sbO = d.o("OtaStartParams(md5=", str, ", filePath=", str2, ", productName=");
        c.C(sbO, str3, ", version=", str4, ", otaUpgradeType=");
        return o.p(sbO, i3, ")");
    }

    public /* synthetic */ OtaStartParams(String str, String str2, String str3, String str4, int i3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, i3);
    }
}
