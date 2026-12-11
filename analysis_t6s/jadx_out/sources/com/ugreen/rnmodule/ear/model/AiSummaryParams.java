package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\tHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/ugreen/rnmodule/ear/model/AiSummaryParams;", "", "recordId", "", "summaryTemplateId", az.f24034N, "targetLanguage", "text", "type", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getRecordId", "()Ljava/lang/String;", "getSummaryTemplateId", "getLanguage", "getTargetLanguage", "getText", "getType", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiSummaryParams {
    private final String language;
    private final String recordId;
    private final String summaryTemplateId;
    private final String targetLanguage;
    private final String text;
    private final int type;

    public AiSummaryParams(String recordId, String summaryTemplateId, String language, String str, String text, int i3) {
        h.g(recordId, "recordId");
        h.g(summaryTemplateId, "summaryTemplateId");
        h.g(language, "language");
        h.g(text, "text");
        this.recordId = recordId;
        this.summaryTemplateId = summaryTemplateId;
        this.language = language;
        this.targetLanguage = str;
        this.text = text;
        this.type = i3;
    }

    public static /* synthetic */ AiSummaryParams copy$default(AiSummaryParams aiSummaryParams, String str, String str2, String str3, String str4, String str5, int i3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aiSummaryParams.recordId;
        }
        if ((i10 & 2) != 0) {
            str2 = aiSummaryParams.summaryTemplateId;
        }
        if ((i10 & 4) != 0) {
            str3 = aiSummaryParams.language;
        }
        if ((i10 & 8) != 0) {
            str4 = aiSummaryParams.targetLanguage;
        }
        if ((i10 & 16) != 0) {
            str5 = aiSummaryParams.text;
        }
        if ((i10 & 32) != 0) {
            i3 = aiSummaryParams.type;
        }
        String str6 = str5;
        int i11 = i3;
        return aiSummaryParams.copy(str, str2, str3, str4, str6, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRecordId() {
        return this.recordId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSummaryTemplateId() {
        return this.summaryTemplateId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTargetLanguage() {
        return this.targetLanguage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public final AiSummaryParams copy(String recordId, String summaryTemplateId, String language, String targetLanguage, String text, int type) {
        h.g(recordId, "recordId");
        h.g(summaryTemplateId, "summaryTemplateId");
        h.g(language, "language");
        h.g(text, "text");
        return new AiSummaryParams(recordId, summaryTemplateId, language, targetLanguage, text, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiSummaryParams)) {
            return false;
        }
        AiSummaryParams aiSummaryParams = (AiSummaryParams) other;
        return h.b(this.recordId, aiSummaryParams.recordId) && h.b(this.summaryTemplateId, aiSummaryParams.summaryTemplateId) && h.b(this.language, aiSummaryParams.language) && h.b(this.targetLanguage, aiSummaryParams.targetLanguage) && h.b(this.text, aiSummaryParams.text) && this.type == aiSummaryParams.type;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getRecordId() {
        return this.recordId;
    }

    public final String getSummaryTemplateId() {
        return this.summaryTemplateId;
    }

    public final String getTargetLanguage() {
        return this.targetLanguage;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iD = o.d(o.d(this.recordId.hashCode() * 31, 31, this.summaryTemplateId), 31, this.language);
        String str = this.targetLanguage;
        return Integer.hashCode(this.type) + o.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.text);
    }

    public String toString() {
        String str = this.recordId;
        String str2 = this.summaryTemplateId;
        String str3 = this.language;
        String str4 = this.targetLanguage;
        String str5 = this.text;
        int i3 = this.type;
        StringBuilder sbO = d.o("AiSummaryParams(recordId=", str, ", summaryTemplateId=", str2, ", language=");
        c.C(sbO, str3, ", targetLanguage=", str4, ", text=");
        sbO.append(str5);
        sbO.append(", type=");
        sbO.append(i3);
        sbO.append(")");
        return sbO.toString();
    }
}
