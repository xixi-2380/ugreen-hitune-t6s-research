package com.realsil.sdk.bbpro.authentication;

import com.th3rdwave.safeareacontext.g;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class AuthenticationState {
    public byte[] authenticationKey;
    public boolean deviceVerified;

    public AuthenticationState(boolean z10, byte[] bArr) {
        this.deviceVerified = z10;
        this.authenticationKey = bArr;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AuthenticationState {");
        sb2.append("\n\tdeviceVerified=" + this.deviceVerified);
        byte[] bArr = this.authenticationKey;
        if (bArr != null) {
            Locale locale = Locale.US;
            sb2.append("\n\tauthenticationKey=(" + bArr.length + ")" + g.d(this.authenticationKey));
        }
        return sb2.toString();
    }
}
