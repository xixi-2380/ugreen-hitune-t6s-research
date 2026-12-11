package io.netty.handler.codec.smtp;

import D0.c;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class DefaultSmtpResponse implements SmtpResponse {
    private final int code;
    private final List<CharSequence> details;

    public DefaultSmtpResponse(int i3) {
        this(i3, (List<CharSequence>) null);
    }

    @Override // io.netty.handler.codec.smtp.SmtpResponse
    public int code() {
        return this.code;
    }

    @Override // io.netty.handler.codec.smtp.SmtpResponse
    public List<CharSequence> details() {
        return this.details;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DefaultSmtpResponse)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        DefaultSmtpResponse defaultSmtpResponse = (DefaultSmtpResponse) obj;
        return code() == defaultSmtpResponse.code() && details().equals(defaultSmtpResponse.details());
    }

    public int hashCode() {
        return this.details.hashCode() + (this.code * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DefaultSmtpResponse{code=");
        sb2.append(this.code);
        sb2.append(", details=");
        return c.o(sb2, this.details, '}');
    }

    public DefaultSmtpResponse(int i3, CharSequence... charSequenceArr) {
        this(i3, SmtpUtils.toUnmodifiableList(charSequenceArr));
    }

    public DefaultSmtpResponse(int i3, List<CharSequence> list) {
        if (i3 >= 100 && i3 <= 599) {
            this.code = i3;
            if (list == null) {
                this.details = Collections.EMPTY_LIST;
                return;
            } else {
                this.details = Collections.unmodifiableList(list);
                return;
            }
        }
        throw new IllegalArgumentException("code must be 100 <= code <= 599");
    }
}
