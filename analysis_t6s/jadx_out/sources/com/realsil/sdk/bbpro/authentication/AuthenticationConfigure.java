package com.realsil.sdk.bbpro.authentication;

import com.th3rdwave.safeareacontext.g;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class AuthenticationConfigure {
    public byte[] authenticationKey;
    public boolean forceExchangeEnabled;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f25258a = new byte[126];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f25259b = false;

        public Builder authenticationKey(byte[] bArr) {
            this.f25258a = bArr;
            return this;
        }

        public AuthenticationConfigure build() {
            return new AuthenticationConfigure(this.f25258a, this.f25259b);
        }

        public Builder forceExchange(boolean z10) {
            this.f25259b = z10;
            return this;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AuthenticationConfigure {");
        sb2.append("forceExchange=" + this.forceExchangeEnabled);
        byte[] bArr = this.authenticationKey;
        if (bArr != null) {
            Locale locale = Locale.US;
            sb2.append("\n\tauthenticationKey=(" + bArr.length + ")" + g.d(this.authenticationKey));
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    public AuthenticationConfigure(byte[] bArr, boolean z10) {
        this.authenticationKey = bArr;
        this.forceExchangeEnabled = z10;
    }
}
