package io.mimi.sdk.core.model.tests;

import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiTestResultIssue;", "", TmpConstant.PAYLOAD_CODE, "", "message", "", "(ILjava/lang/String;)V", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiTestResultIssue {
    private final int code;
    private final String message;

    public MimiTestResultIssue(int i3, String message) {
        h.g(message, "message");
        this.code = i3;
        this.message = message;
    }

    public static /* synthetic */ MimiTestResultIssue copy$default(MimiTestResultIssue mimiTestResultIssue, int i3, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = mimiTestResultIssue.code;
        }
        if ((i10 & 2) != 0) {
            str = mimiTestResultIssue.message;
        }
        return mimiTestResultIssue.copy(i3, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final MimiTestResultIssue copy(int code, String message) {
        h.g(message, "message");
        return new MimiTestResultIssue(code, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiTestResultIssue)) {
            return false;
        }
        MimiTestResultIssue mimiTestResultIssue = (MimiTestResultIssue) other;
        return this.code == mimiTestResultIssue.code && h.b(this.message, mimiTestResultIssue.message);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return this.message.hashCode() + (Integer.hashCode(this.code) * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MimiTestResultIssue(code=");
        sb2.append(this.code);
        sb2.append(", message=");
        return o.t(sb2, this.message, ')');
    }
}
