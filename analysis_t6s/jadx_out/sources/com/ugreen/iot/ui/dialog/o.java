package com.ugreen.iot.ui.dialog;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.fragment.app.AbstractC0924k0;
import com.jieli.component.utils.Constants;
import com.ugreen.common.map.CoordType;
import com.ugreen.iot.R;
import com.ugreen.uikit.dialog.C1709h;
import com.ugreen.uikit.dialog.J;
import com.ugreen.uikit.dialog.O;
import com.ugreen.uikit.dialog.UActionSheet;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f28633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f28634b;
    public final CoordType c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28635d;

    public o(double d10, double d11, CoordType coordType, String str) {
        this.f28633a = d10;
        this.f28634b = d11;
        this.c = coordType;
        this.f28635d = str;
    }

    public final void a(final Context context, AbstractC0924k0 abstractC0924k0, androidx.p011lifecycle.C c) {
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList = new ArrayList();
        try {
            packageManager.getPackageInfo(Constants.PACKAGE_NAME_MAP_BAIDU, 0);
            String string = context.getString(R.string.map_baidu_map);
            kotlin.jvm.internal.h.f(string, "getString(...)");
            arrayList.add(new m(string, ChooseMapAppDialog$MapType.BAIDU));
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
        try {
            packageManager.getPackageInfo(Constants.PACKAGE_NAME_MAP_GAODE, 0);
            String string2 = context.getString(R.string.map_gaode_map);
            kotlin.jvm.internal.h.f(string2, "getString(...)");
            arrayList.add(new m(string2, ChooseMapAppDialog$MapType.AMAP));
        } catch (PackageManager.NameNotFoundException | Exception unused2) {
        }
        try {
            packageManager.getPackageInfo(Constants.PACKAGE_NAME_MAP_TENCENT, 0);
            String string3 = context.getString(R.string.map_tencent_map);
            kotlin.jvm.internal.h.f(string3, "getString(...)");
            arrayList.add(new m(string3, ChooseMapAppDialog$MapType.TENCENT));
        } catch (PackageManager.NameNotFoundException | Exception unused3) {
        }
        try {
            packageManager.getPackageInfo(Constants.PACKAGE_NAME_MAP_GOOGLE, 0);
            String string4 = context.getString(R.string.map_google_map);
            kotlin.jvm.internal.h.f(string4, "getString(...)");
            arrayList.add(new m(string4, ChooseMapAppDialog$MapType.GOOGLE));
        } catch (PackageManager.NameNotFoundException | Exception unused4) {
        }
        if (arrayList.isEmpty()) {
            String string5 = context.getString(R.string.map_no_nav_app_installed);
            kotlin.jvm.internal.h.f(string5, "getString(...)");
            ga.m.b(context, string5);
            return;
        }
        int iM = kotlin.collections.E.M(kotlin.collections.u.h0(arrayList));
        if (iM < 16) {
            iM = 16;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
        for (Object obj : arrayList) {
            linkedHashMap.put(((m) obj).f28630b.name(), obj);
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(arrayList));
        int i3 = 0;
        for (Object obj2 : arrayList) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            m mVar = (m) obj2;
            arrayList2.add(new com.ugreen.uikit.dialog.A(mVar.f28630b.name(), 0, mVar.f28629a, i3 == 0, 18));
            i3 = i10;
        }
        UActionSheet uActionSheetA = J.a(arrayList2, null, R.string.map_select_map, null, UActionSheet.Mode.SINGLE, 27386);
        O o3 = new O();
        o3.f29681e = new Function1() { // from class: com.ugreen.iot.ui.dialog.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                Intent intent;
                Pair pairT;
                o oVar = this.f28627a;
                CoordType coordType = oVar.c;
                List selectedItems = (List) obj3;
                kotlin.jvm.internal.h.g(selectedItems, "selectedItems");
                com.ugreen.uikit.dialog.A a2 = (com.ugreen.uikit.dialog.A) kotlin.collections.s.E0(selectedItems);
                if (a2 != null) {
                    m mVar2 = (m) linkedHashMap.get(a2.f29651a);
                    if (mVar2 != null) {
                        String str = oVar.f28635d;
                        if (str == null) {
                            str = "";
                        }
                        String str2 = str;
                        int i11 = n.f28632b[mVar2.f28630b.ordinal()];
                        Context context2 = context;
                        if (i11 == 1) {
                            Pair pairT2 = p000a.a.t(oVar.f28633a, oVar.f28634b, coordType, CoordType.BD09);
                            intent = new Intent("android.intent.action.VIEW", Uri.parse("baidumap://map/direction?destination=latlng:" + ((Number) pairT2.component1()).doubleValue() + "," + ((Number) pairT2.component2()).doubleValue() + "|name:" + str2 + "&mode=walking")).setPackage(Constants.PACKAGE_NAME_MAP_BAIDU);
                            kotlin.jvm.internal.h.d(intent);
                        } else if (i11 == 2) {
                            Pair pairT3 = p000a.a.t(oVar.f28633a, oVar.f28634b, coordType, CoordType.GCJ02);
                            double dDoubleValue = ((Number) pairT3.component1()).doubleValue();
                            double dDoubleValue2 = ((Number) pairT3.component2()).doubleValue();
                            intent = new Intent("android.intent.action.VIEW", Uri.parse("androidamap://route/plan/?sourceApplication=" + context2.getPackageName() + "&dlat=" + dDoubleValue + "&dlon=" + dDoubleValue2 + "&dname=" + str2 + "&dev=0&t=2")).setPackage(Constants.PACKAGE_NAME_MAP_GAODE);
                            kotlin.jvm.internal.h.d(intent);
                        } else if (i11 == 3) {
                            Pair pairT4 = p000a.a.t(oVar.f28633a, oVar.f28634b, coordType, CoordType.GCJ02);
                            intent = new Intent("android.intent.action.VIEW", Uri.parse("qqmap://map/routeplan?type=walk&tocoord=" + ((Number) pairT4.component1()).doubleValue() + "," + ((Number) pairT4.component2()).doubleValue() + "&to=" + str2)).setPackage(Constants.PACKAGE_NAME_MAP_TENCENT);
                            kotlin.jvm.internal.h.d(intent);
                        } else {
                            if (i11 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (n.f28631a[coordType.ordinal()] == 1) {
                                double d10 = oVar.f28633a;
                                double d11 = oVar.f28634b;
                                pairT = (d10 < 3.5d || d10 > 55.5d || d11 < 73.0d || d11 > 135.5d || (33.0d <= d10 && d10 <= 39.0d && d11 > 125.0d) || ((39.0d <= d10 && d10 <= 43.0d && d11 > 127.0d) || ((24.0d <= d10 && d10 <= 30.0d && d11 > 127.0d) || ((21.5d <= d10 && d10 <= 26.0d && 119.0d <= d11 && d11 <= 122.5d) || ((d10 < 35.0d && d11 < 80.0d) || ((d10 < 28.0d && 80.0d <= d11 && d11 <= 97.0d) || (d10 >= 22.0d || 97.0d > d11 || d11 > 120.0d ? !(d10 >= 21.0d || d11 <= 117.0d) : !(18.0d <= d10 && d10 <= 20.5d && 108.0d <= d11 && d11 <= 112.0d)))))))) ? new Pair(Double.valueOf(d10), Double.valueOf(d11)) : p000a.a.h(d10, d11);
                            } else {
                                pairT = p000a.a.t(oVar.f28633a, oVar.f28634b, coordType, CoordType.GCJ02);
                            }
                            intent = new Intent("android.intent.action.VIEW", Uri.parse("google.navigation:q=" + ((Number) pairT.component1()).doubleValue() + "," + ((Number) pairT.component2()).doubleValue() + "&mode=w")).setPackage(Constants.PACKAGE_NAME_MAP_GOOGLE);
                            kotlin.jvm.internal.h.d(intent);
                        }
                        try {
                            context2.startActivity(intent);
                        } catch (ActivityNotFoundException unused5) {
                            ga.m.b(context2, mVar2.f28629a.concat(" 未安装"));
                        }
                    }
                }
                return kotlin.m.f33901a;
            }
        };
        o3.f29763a = new C1709h(1, o3, uActionSheetA, o3.f29763a);
        uActionSheetA.f29702v = o3;
        uActionSheetA.G(abstractC0924k0, "ChooseMapAppDialog", c, o3);
    }
}
