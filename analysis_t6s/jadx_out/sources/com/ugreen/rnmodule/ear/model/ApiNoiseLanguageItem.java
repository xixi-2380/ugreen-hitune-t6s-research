package com.ugreen.rnmodule.ear.model;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/ApiNoiseLanguageItem;", "", "languageCode", "", "name", "remark", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLanguageCode", "()Ljava/lang/String;", "getName", "getRemark", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ApiNoiseLanguageItem {
    private final String languageCode;
    private final String name;
    private final String remark;

    public ApiNoiseLanguageItem(String languageCode, String name, String remark) {
        h.g(languageCode, "languageCode");
        h.g(name, "name");
        h.g(remark, "remark");
        this.languageCode = languageCode;
        this.name = name;
        this.remark = remark;
    }

    public static /* synthetic */ ApiNoiseLanguageItem copy$default(ApiNoiseLanguageItem apiNoiseLanguageItem, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = apiNoiseLanguageItem.languageCode;
        }
        if ((i3 & 2) != 0) {
            str2 = apiNoiseLanguageItem.name;
        }
        if ((i3 & 4) != 0) {
            str3 = apiNoiseLanguageItem.remark;
        }
        return apiNoiseLanguageItem.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLanguageCode() {
        return this.languageCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRemark() {
        return this.remark;
    }

    public final ApiNoiseLanguageItem copy(String languageCode, String name, String remark) {
        h.g(languageCode, "languageCode");
        h.g(name, "name");
        h.g(remark, "remark");
        return new ApiNoiseLanguageItem(languageCode, name, remark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiNoiseLanguageItem)) {
            return false;
        }
        ApiNoiseLanguageItem apiNoiseLanguageItem = (ApiNoiseLanguageItem) other;
        return h.b(this.languageCode, apiNoiseLanguageItem.languageCode) && h.b(this.name, apiNoiseLanguageItem.name) && h.b(this.remark, apiNoiseLanguageItem.remark);
    }

    public final String getLanguageCode() {
        return this.languageCode;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRemark() {
        return this.remark;
    }

    public int hashCode() {
        return this.remark.hashCode() + o.d(this.languageCode.hashCode() * 31, 31, this.name);
    }

    public String toString() {
        return d1.p(this.remark, ")", d.o("ApiNoiseLanguageItem(languageCode=", this.languageCode, ", name=", this.name, ", remark="));
    }
}
