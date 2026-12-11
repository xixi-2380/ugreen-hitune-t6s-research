package com.baidu.mapapi.map.offline;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.mapsdkplatform.comapi.map.j;
import com.baidu.mapsdkplatform.comapi.map.n;
import com.baidu.mapsdkplatform.comapi.map.o;
import com.baidu.mapsdkplatform.comapi.map.q;
import com.baidu.mapsdkplatform.comapi.map.r;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.platform.comapi.a.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MKOfflineMap {
    public static final int TYPE_DOWNLOAD_UPDATE = 0;
    public static final int TYPE_NETWORK_ERROR = 2;
    public static final int TYPE_NEW_OFFLINE = 6;
    public static final int TYPE_VER_UPDATE = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f17869a = "MKOfflineMap";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f17870b;
    private MKOfflineMapListener c;

    public void destroy() {
        h.a().a("B", "OFF", "1", null);
        this.f17870b.d(0);
        this.f17870b.b((s) null);
        this.f17870b.b();
        j.b();
    }

    public ArrayList<MKOLUpdateElement> getAllUpdateInfo() {
        ArrayList<r> arrayListE = this.f17870b.e();
        if (arrayListE == null) {
            return null;
        }
        ArrayList<MKOLUpdateElement> arrayList = new ArrayList<>();
        Iterator<r> it = arrayListE.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getUpdatElementFromLocalMapElement(it.next().a()));
        }
        return arrayList;
    }

    public ArrayList<MKOLSearchRecord> getHotCityList() {
        ArrayList<n> arrayListC = this.f17870b.c();
        if (arrayListC == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<n> it = arrayListC.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public ArrayList<MKOLSearchRecord> getOfflineCityList() {
        ArrayList<n> arrayListD = this.f17870b.d();
        if (arrayListD == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<n> it = arrayListD.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public MKOLUpdateElement getUpdateInfo(int i3) {
        r rVarG = this.f17870b.g(i3);
        if (rVarG == null) {
            return null;
        }
        return OfflineMapUtil.getUpdatElementFromLocalMapElement(rVarG.a());
    }

    @Deprecated
    public int importOfflineData() {
        return importOfflineData(false);
    }

    public boolean init(MKOfflineMapListener mKOfflineMapListener) {
        j.a();
        o oVarA = o.a();
        this.f17870b = oVarA;
        if (oVarA == null) {
            return false;
        }
        oVarA.a(new a(this));
        this.c = mKOfflineMapListener;
        h.a().a("B", "OFF", "0", null);
        return true;
    }

    public boolean pause(int i3) {
        HashMap map = new HashMap();
        map.put("I", Integer.valueOf(i3));
        h.a().a("B", "OFF", "4", map);
        return this.f17870b.c(i3);
    }

    public boolean remove(int i3) {
        HashMap map = new HashMap();
        map.put("I", Integer.valueOf(i3));
        h.a().a("B", "OFF", "5", map);
        return this.f17870b.e(i3);
    }

    public ArrayList<MKOLSearchRecord> searchCity(String str) {
        ArrayList<n> arrayListA = this.f17870b.a(str);
        if (arrayListA == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<n> it = arrayListA.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public boolean start(int i3) {
        int i10;
        HashMap map = new HashMap();
        if (this.f17870b == null) {
            map.put("I", TmpConstant.GROUP_ROLE_UNKNOWN);
            h.a().a("B", "OFF", "2", map);
            return false;
        }
        map.put("I", Integer.valueOf(i3));
        h.a().a("B", "OFF", "2", map);
        if (this.f17870b.e() != null) {
            Iterator<r> it = this.f17870b.e().iterator();
            while (it.hasNext()) {
                q qVar = it.next().f18257a;
                if (qVar.f18248a == i3) {
                    if (qVar.j || (i10 = qVar.f18256l) == 2 || i10 == 3 || i10 == 6) {
                        return this.f17870b.b(i3);
                    }
                    return false;
                }
            }
        }
        return this.f17870b.a(i3);
    }

    public boolean update(int i3) {
        HashMap map = new HashMap();
        if (this.f17870b == null) {
            map.put("I", TmpConstant.GROUP_ROLE_UNKNOWN);
            h.a().a("B", "OFF", "3", map);
            return false;
        }
        map.put("I", Integer.valueOf(i3));
        h.a().a("B", "OFF", "3", map);
        if (this.f17870b.e() != null) {
            Iterator<r> it = this.f17870b.e().iterator();
            while (it.hasNext()) {
                q qVar = it.next().f18257a;
                if (qVar.f18248a == i3) {
                    if (!qVar.j) {
                        break;
                    }
                    return this.f17870b.f(i3);
                }
            }
        }
        return false;
    }

    @Deprecated
    public int importOfflineData(boolean z10) {
        ArrayList<r> arrayListE = this.f17870b.e();
        int size = arrayListE != null ? arrayListE.size() : 0;
        int size2 = size;
        this.f17870b.a(z10, true);
        ArrayList<r> arrayListE2 = this.f17870b.e();
        if (arrayListE2 != null) {
            size2 = arrayListE2.size();
        }
        return size2 - size;
    }
}
