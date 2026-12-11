package io.mimi.sdk.profile.personalized;

import io.mimi.sdk.ux.flow.NavigationEvent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31850a;

    static {
        int[] iArr = new int[NavigationEvent.values().length];
        try {
            iArr[NavigationEvent.AUTH_FLOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NavigationEvent.SIGNUP_FLOW.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NavigationEvent.TEST_FLOW.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[NavigationEvent.CONNECT_DEVICE_FLOW.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f31850a = iArr;
    }
}
