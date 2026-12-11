package com.baidu.platform.comapi.location;

import android.os.Bundle;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.basestruct.a;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comjni.tools.ParcelItem;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CoordinateUtil {
    public static native Point bd09llTobd09mc(double d10, double d11);

    public static native Point bd09llTogcj02ll(double d10, double d11);

    public static native Point bd09mcTobd09ll(double d10, double d11);

    public static Point bd09mcTogcj02ll(double d10, double d11) {
        Point pointBd09mcTobd09ll = bd09mcTobd09ll(d10, d11);
        if (pointBd09mcTobd09ll != null) {
            return bd09llTogcj02ll(pointBd09mcTobd09ll.getDoubleX(), pointBd09mcTobd09ll.getDoubleY());
        }
        return null;
    }

    public static Point complexPtToPoint(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return nativeComplexPtToPoint(str);
    }

    public static native Point gcj02Tobd09ll(double d10, double d11);

    public static Point gcj02Tobd09mc(double d10, double d11) {
        Point pointGcj02Tobd09ll = gcj02Tobd09ll(d10, d11);
        if (pointGcj02Tobd09ll != null) {
            return bd09llTobd09mc(pointGcj02Tobd09ll.getDoubleX(), pointGcj02Tobd09ll.getDoubleY());
        }
        return null;
    }

    public static a geoStringToComplexPt(String str) {
        if (str != null && !str.equals("")) {
            Bundle bundle = new Bundle();
            if (nativeGeoStringToComplexPt(str, bundle)) {
                a aVar = new a();
                Bundle bundle2 = bundle.getBundle("map_bound");
                if (bundle2 != null) {
                    Bundle bundle3 = bundle2.getBundle("ll");
                    if (bundle3 != null) {
                        aVar.f18614b = new Point((int) bundle3.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle3.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                    }
                    Bundle bundle4 = bundle2.getBundle("ru");
                    if (bundle4 != null) {
                        aVar.c = new Point((int) bundle4.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle4.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                    }
                }
                for (ParcelItem parcelItem : (ParcelItem[]) bundle.getParcelableArray("poly_line")) {
                    if (aVar.f18615d == null) {
                        aVar.f18615d = new ArrayList<>();
                    }
                    Bundle bundle5 = parcelItem.getBundle();
                    if (bundle5 != null) {
                        ParcelItem[] parcelItemArr = (ParcelItem[]) bundle5.getParcelableArray("point_array");
                        ArrayList<Point> arrayList = new ArrayList<>();
                        for (ParcelItem parcelItem2 : parcelItemArr) {
                            Bundle bundle6 = parcelItem2.getBundle();
                            if (bundle6 != null) {
                                arrayList.add(new Point((int) bundle6.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle6.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY)));
                            }
                        }
                        arrayList.trimToSize();
                        aVar.f18615d.add(arrayList);
                    }
                }
                aVar.f18615d.trimToSize();
                aVar.f18613a = (int) bundle.getDouble("type");
                return aVar;
            }
        }
        return null;
    }

    public static a geoStringToComplexPtBound(String str) {
        if (str != null && !str.equals("")) {
            Bundle bundle = new Bundle();
            if (nativeGeoStringToComplexPtBound(str, bundle)) {
                a aVar = new a();
                Bundle bundle2 = bundle.getBundle("map_bound");
                if (bundle2 != null) {
                    Bundle bundle3 = bundle2.getBundle("ll");
                    if (bundle3 != null) {
                        aVar.f18614b = new Point((int) bundle3.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle3.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                    }
                    Bundle bundle4 = bundle2.getBundle("ru");
                    if (bundle4 != null) {
                        aVar.c = new Point((int) bundle4.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle4.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                    }
                }
                aVar.f18613a = (int) bundle.getDouble("type");
                return aVar;
            }
        }
        return null;
    }

    public static Point geoStringToPoint(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        return nativeGeoStringToPoint(str);
    }

    public static native double getDistanceByMc(double d10, double d11, double d12, double d13);

    private static native Point nativeComplexPtToPoint(String str);

    private static native boolean nativeGeoStringToComplexPt(String str, Bundle bundle);

    private static native boolean nativeGeoStringToComplexPtBound(String str, Bundle bundle);

    private static native Point nativeGeoStringToPoint(String str);

    private static native String nativePointToGeoString(double d10, double d11);

    public static String pointToGeoString(Point point) {
        return point == null ? "" : nativePointToGeoString(point.getDoubleX(), point.getDoubleY());
    }

    public static Point wgs84Tobd09ll(double d10, double d11) {
        Point pointWgs84Togcj02 = wgs84Togcj02(d10, d11);
        if (pointWgs84Togcj02 != null) {
            return gcj02Tobd09ll(pointWgs84Togcj02.getDoubleX(), pointWgs84Togcj02.getDoubleY());
        }
        return null;
    }

    public static Point wgs84Tobd09mc(double d10, double d11) {
        Point pointGcj02Tobd09ll;
        Point pointWgs84Togcj02 = wgs84Togcj02(d10, d11);
        if (pointWgs84Togcj02 == null || (pointGcj02Tobd09ll = gcj02Tobd09ll(pointWgs84Togcj02.getDoubleX(), pointWgs84Togcj02.getDoubleY())) == null) {
            return null;
        }
        return bd09llTobd09mc(pointGcj02Tobd09ll.getDoubleX(), pointGcj02Tobd09ll.getDoubleY());
    }

    public static native Point wgs84Togcj02(double d10, double d11);
}
