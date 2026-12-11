package com.baidu.mapapi.map;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class af implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f17838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f17839b;
    final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f17840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ TileOverlay f17841e;

    public af(TileOverlay tileOverlay, int i3, int i10, int i11, String str) {
        this.f17841e = tileOverlay;
        this.f17838a = i3;
        this.f17839b = i10;
        this.c = i11;
        this.f17840d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Tile tile = ((FileTileProvider) this.f17841e.f17786g).getTile(this.f17838a, this.f17839b, this.c);
        if (tile == null) {
            Log.e(TileOverlay.f17781b, "FileTile pic is null");
        } else if (tile.width == 256 && tile.height == 256) {
            this.f17841e.a(this.f17838a + "_" + this.f17839b + "_" + this.c, tile);
        } else {
            Log.e(TileOverlay.f17781b, "FileTile pic must be 256 * 256");
        }
        this.f17841e.f17785e.remove(this.f17840d);
    }
}
