package com.quick.qt.analytics.autotrack;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface ExpandableListViewItemTrackProperties {
    JSONObject getChildItemTrackProperties(int i3, int i10) throws JSONException;

    JSONObject getGroupItemTrackProperties(int i3) throws JSONException;
}
