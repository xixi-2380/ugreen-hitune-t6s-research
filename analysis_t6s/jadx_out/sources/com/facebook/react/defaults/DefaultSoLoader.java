package com.facebook.react.defaults;

import com.facebook.soloader.SoLoader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/facebook/react/defaults/DefaultSoLoader;", "", "<init>", "()V", "Lkotlin/m;", "maybeLoadSoLibrary", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultSoLoader {
    public static final DefaultSoLoader INSTANCE = new DefaultSoLoader();

    private DefaultSoLoader() {
    }

    public static final synchronized void maybeLoadSoLibrary() {
        SoLoader.m("react_newarchdefaults");
        try {
            SoLoader.m("appmodules");
        } catch (UnsatisfiedLinkError unused) {
        }
    }
}
