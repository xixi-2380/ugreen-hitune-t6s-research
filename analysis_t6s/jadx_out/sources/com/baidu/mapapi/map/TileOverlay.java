package com.baidu.mapapi.map;

import android.util.Log;
import com.baidu.mapapi.common.Logger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class TileOverlay {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17781b = "TileOverlay";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f17782f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    BaiduMap f17783a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TileProvider f17786g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap<String, Tile> f17784d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashSet<String> f17785e = new HashSet<>();
    private ExecutorService c = Executors.newFixedThreadPool(1);

    public TileOverlay(BaiduMap baiduMap, TileProvider tileProvider) {
        this.f17783a = baiduMap;
        this.f17786g = tileProvider;
    }

    public boolean clearTileCache() {
        BaiduMap baiduMap = this.f17783a;
        if (baiduMap == null) {
            return false;
        }
        return baiduMap.b();
    }

    public void removeTileOverlay() {
        BaiduMap baiduMap = this.f17783a;
        if (baiduMap == null) {
            return;
        }
        baiduMap.a(this);
    }

    private synchronized boolean b(String str) {
        return this.f17785e.contains(str);
    }

    private synchronized void c(String str) {
        this.f17785e.add(str);
    }

    private synchronized Tile a(String str) {
        if (!this.f17784d.containsKey(str)) {
            return null;
        }
        Tile tile = this.f17784d.get(str);
        this.f17784d.remove(str);
        return tile;
    }

    public void b() {
        this.c.shutdownNow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(String str, Tile tile) {
        this.f17784d.put(str, tile);
    }

    public synchronized void a() {
        Logger.logE(f17781b, "clearTaskSet");
        this.f17785e.clear();
        this.f17784d.clear();
    }

    public Tile a(int i3, int i10, int i11) {
        String str = i3 + "_" + i10 + "_" + i11;
        Tile tileA = a(str);
        if (tileA != null) {
            return tileA;
        }
        BaiduMap baiduMap = this.f17783a;
        if (baiduMap != null && f17782f == 0) {
            WinRound winRound = baiduMap.getMapStatus().f17514a.j;
            f17782f = (((winRound.bottom - winRound.top) / 256) + 2) * (((winRound.right - winRound.left) / 256) + 2);
        }
        if (this.f17784d.size() > f17782f) {
            a();
        }
        if (b(str) || this.c.isShutdown()) {
            return null;
        }
        try {
            c(str);
            this.c.execute(new af(this, i3, i10, i11, str));
            return null;
        } catch (RejectedExecutionException unused) {
            Log.e(f17781b, "ThreadPool excepiton");
            return null;
        } catch (Exception unused2) {
            Log.e(f17781b, "fileDir is not legal");
            return null;
        }
    }
}
