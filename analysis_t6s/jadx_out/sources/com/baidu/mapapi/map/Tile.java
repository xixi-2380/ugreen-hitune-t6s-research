package com.baidu.mapapi.map;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Tile {
    public final byte[] data;
    public final int height;
    public final int width;

    public Tile(int i3, int i10, byte[] bArr) {
        this.width = i3;
        this.height = i10;
        this.data = bArr;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("image_width", this.width);
        bundle.putInt("image_height", this.height);
        bundle.putByteArray("image_data", this.data);
        return bundle;
    }
}
