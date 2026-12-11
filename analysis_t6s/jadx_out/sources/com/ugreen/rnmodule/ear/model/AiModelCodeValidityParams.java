package com.ugreen.rnmodule.ear.model;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/AiModelCodeValidityParams;", "", "type", "", "languageCode", "", "productSerialNo", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getType", "()I", "getLanguageCode", "()Ljava/lang/String;", "getProductSerialNo", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiModelCodeValidityParams {
    private final String languageCode;
    private final String productSerialNo;
    private final int type;

    public AiModelCodeValidityParams(int i3, String languageCode, String str) {
        h.g(languageCode, "languageCode");
        this.type = i3;
        this.languageCode = languageCode;
        this.productSerialNo = str;
    }

    public static /* synthetic */ AiModelCodeValidityParams copy$default(AiModelCodeValidityParams aiModelCodeValidityParams, int i3, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = aiModelCodeValidityParams.type;
        }
        if ((i10 & 2) != 0) {
            str = aiModelCodeValidityParams.languageCode;
        }
        if ((i10 & 4) != 0) {
            str2 = aiModelCodeValidityParams.productSerialNo;
        }
        return aiModelCodeValidityParams.copy(i3, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLanguageCode() {
        return this.languageCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    public final AiModelCodeValidityParams copy(int type, String languageCode, String productSerialNo) {
        h.g(languageCode, "languageCode");
        return new AiModelCodeValidityParams(type, languageCode, productSerialNo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiModelCodeValidityParams)) {
            return false;
        }
        AiModelCodeValidityParams aiModelCodeValidityParams = (AiModelCodeValidityParams) other;
        return this.type == aiModelCodeValidityParams.type && h.b(this.languageCode, aiModelCodeValidityParams.languageCode) && h.b(this.productSerialNo, aiModelCodeValidityParams.productSerialNo);
    }

    public final String getLanguageCode() {
        return this.languageCode;
    }

    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iD = o.d(Integer.hashCode(this.type) * 31, 31, this.languageCode);
        String str = this.productSerialNo;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return d1.p(this.productSerialNo, ")", d.n("AiModelCodeValidityParams(type=", this.type, ", languageCode=", this.languageCode, ", productSerialNo="));
    }
}
