package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.Point;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface NaviMapViewListener {
    void onAction(int i3, Object obj);

    boolean onItemClick(String str, int i3, int i10);

    void onMapAnimationFinish();

    void onMapRenderModeChange(int i3);

    Point onTapInterception(Point point);

    void resizeScreen(int i3, int i10);
}
