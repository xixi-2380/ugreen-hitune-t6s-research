package com.quick.qt.analytics.autotrack;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface PageAutoTracker {
    String getPageName();

    String getRefPageName();

    Map<String, String> getTrackProperties();
}
