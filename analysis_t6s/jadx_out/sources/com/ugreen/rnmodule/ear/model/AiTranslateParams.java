package com.ugreen.rnmodule.ear.model;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ8\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/AiTranslateParams;", "", "text", "", "from", "to", "timeout", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getText", "()Ljava/lang/String;", "getFrom", "getTo", "getTimeout", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/ugreen/rnmodule/ear/model/AiTranslateParams;", "equals", "", "other", "hashCode", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiTranslateParams {
    private final String from;
    private final String text;
    private final Integer timeout;
    private final String to;

    public AiTranslateParams(String text, String from, String to, Integer num) {
        h.g(text, "text");
        h.g(from, "from");
        h.g(to, "to");
        this.text = text;
        this.from = from;
        this.to = to;
        this.timeout = num;
    }

    public static /* synthetic */ AiTranslateParams copy$default(AiTranslateParams aiTranslateParams, String str, String str2, String str3, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = aiTranslateParams.text;
        }
        if ((i3 & 2) != 0) {
            str2 = aiTranslateParams.from;
        }
        if ((i3 & 4) != 0) {
            str3 = aiTranslateParams.to;
        }
        if ((i3 & 8) != 0) {
            num = aiTranslateParams.timeout;
        }
        return aiTranslateParams.copy(str, str2, str3, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTimeout() {
        return this.timeout;
    }

    public final AiTranslateParams copy(String text, String from, String to, Integer timeout) {
        h.g(text, "text");
        h.g(from, "from");
        h.g(to, "to");
        return new AiTranslateParams(text, from, to, timeout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiTranslateParams)) {
            return false;
        }
        AiTranslateParams aiTranslateParams = (AiTranslateParams) other;
        return h.b(this.text, aiTranslateParams.text) && h.b(this.from, aiTranslateParams.from) && h.b(this.to, aiTranslateParams.to) && h.b(this.timeout, aiTranslateParams.timeout);
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getTimeout() {
        return this.timeout;
    }

    public final String getTo() {
        return this.to;
    }

    public int hashCode() {
        int iD = o.d(o.d(this.text.hashCode() * 31, 31, this.from), 31, this.to);
        Integer num = this.timeout;
        return iD + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        String str = this.text;
        String str2 = this.from;
        String str3 = this.to;
        Integer num = this.timeout;
        StringBuilder sbO = d.o("AiTranslateParams(text=", str, ", from=", str2, ", to=");
        sbO.append(str3);
        sbO.append(", timeout=");
        sbO.append(num);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ AiTranslateParams(String str, String str2, String str3, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i3 & 8) != 0 ? null : num);
    }
}
