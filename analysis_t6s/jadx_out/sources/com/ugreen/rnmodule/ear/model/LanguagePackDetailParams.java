package com.ugreen.rnmodule.ear.model;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/LanguagePackDetailParams;", "", "softwarePackageSerialNo", "", "name", "softwareDtoList", "", "Lcom/ugreen/rnmodule/ear/model/LanguageResourceParams;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getSoftwarePackageSerialNo", "()Ljava/lang/String;", "getName", "getSoftwareDtoList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LanguagePackDetailParams {
    private final String name;
    private final List<LanguageResourceParams> softwareDtoList;
    private final String softwarePackageSerialNo;

    public LanguagePackDetailParams(String softwarePackageSerialNo, String name, List<LanguageResourceParams> softwareDtoList) {
        h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        h.g(name, "name");
        h.g(softwareDtoList, "softwareDtoList");
        this.softwarePackageSerialNo = softwarePackageSerialNo;
        this.name = name;
        this.softwareDtoList = softwareDtoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LanguagePackDetailParams copy$default(LanguagePackDetailParams languagePackDetailParams, String str, String str2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = languagePackDetailParams.softwarePackageSerialNo;
        }
        if ((i3 & 2) != 0) {
            str2 = languagePackDetailParams.name;
        }
        if ((i3 & 4) != 0) {
            list = languagePackDetailParams.softwareDtoList;
        }
        return languagePackDetailParams.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSoftwarePackageSerialNo() {
        return this.softwarePackageSerialNo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<LanguageResourceParams> component3() {
        return this.softwareDtoList;
    }

    public final LanguagePackDetailParams copy(String softwarePackageSerialNo, String name, List<LanguageResourceParams> softwareDtoList) {
        h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        h.g(name, "name");
        h.g(softwareDtoList, "softwareDtoList");
        return new LanguagePackDetailParams(softwarePackageSerialNo, name, softwareDtoList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanguagePackDetailParams)) {
            return false;
        }
        LanguagePackDetailParams languagePackDetailParams = (LanguagePackDetailParams) other;
        return h.b(this.softwarePackageSerialNo, languagePackDetailParams.softwarePackageSerialNo) && h.b(this.name, languagePackDetailParams.name) && h.b(this.softwareDtoList, languagePackDetailParams.softwareDtoList);
    }

    public final String getName() {
        return this.name;
    }

    public final List<LanguageResourceParams> getSoftwareDtoList() {
        return this.softwareDtoList;
    }

    public final String getSoftwarePackageSerialNo() {
        return this.softwarePackageSerialNo;
    }

    public int hashCode() {
        return this.softwareDtoList.hashCode() + o.d(this.softwarePackageSerialNo.hashCode() * 31, 31, this.name);
    }

    public String toString() {
        String str = this.softwarePackageSerialNo;
        String str2 = this.name;
        List<LanguageResourceParams> list = this.softwareDtoList;
        StringBuilder sbO = d.o("LanguagePackDetailParams(softwarePackageSerialNo=", str, ", name=", str2, ", softwareDtoList=");
        sbO.append(list);
        sbO.append(")");
        return sbO.toString();
    }
}
