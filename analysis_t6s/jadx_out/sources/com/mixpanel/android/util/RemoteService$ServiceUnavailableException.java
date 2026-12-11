package com.mixpanel.android.util;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class RemoteService$ServiceUnavailableException extends Exception {
    private final int mRetryAfter;

    public RemoteService$ServiceUnavailableException(String str, String str2) {
        int i3;
        super(str);
        try {
            i3 = Integer.parseInt(str2);
        } catch (NumberFormatException unused) {
            i3 = 0;
        }
        this.mRetryAfter = i3;
    }

    public int getRetryAfter() {
        return this.mRetryAfter;
    }
}
