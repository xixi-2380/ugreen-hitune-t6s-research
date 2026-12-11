package com.facebook.react;

import android.content.Context;
import com.facebook.react.defaults.DefaultNewArchitectureEntryPoint;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import com.facebook.soloader.SoLoader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReactNativeApplicationEntryPoint {
    public static void loadReactNative(Context context) {
        try {
            OpenSourceMergedSoMapping openSourceMergedSoMapping = OpenSourceMergedSoMapping.INSTANCE;
            boolean z10 = SoLoader.f20403a;
            synchronized (SoLoader.class) {
                SoLoader.f20414o = openSourceMergedSoMapping;
            }
            SoLoader.init(context, 0);
            DefaultNewArchitectureEntryPoint.load();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}
