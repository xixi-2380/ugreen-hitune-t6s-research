package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.OverlayItem;
import com.baidu.platform.comjni.tools.ParcelItem;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ItemizedOverlay<Item extends OverlayItem> extends Overlay implements Comparator<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ArrayList<OverlayItem> f18635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ArrayList<Integer> f18636b;
    protected Drawable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected MapSurfaceView f18637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected MapTextureView f18638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f18639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Drawable f18640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected OverlayItem f18641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f18642i = 0;
    protected int j;

    public ItemizedOverlay(Drawable drawable, MapSurfaceView mapSurfaceView) {
        this.mType = 27;
        this.c = drawable;
        this.f18635a = new ArrayList<>();
        this.f18636b = new ArrayList<>();
        this.f18637d = mapSurfaceView;
        this.mLayerID = 0L;
    }

    private void a(List<OverlayItem> list, boolean z10) {
        a(list, z10, false);
    }

    private int b(boolean z10) {
        ArrayList arrayList;
        if (this.f18635a == null) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.f18635a.size() == 0) {
                    return 0;
                }
                synchronized (this) {
                    arrayList = new ArrayList(this.f18635a);
                }
                Iterator it = arrayList.iterator();
                int i3 = Integer.MIN_VALUE;
                int i10 = Integer.MAX_VALUE;
                while (it.hasNext()) {
                    GeoPoint point = ((OverlayItem) it.next()).getPoint();
                    int latitude = (int) (z10 ? point.getLatitude() : point.getLongitude());
                    if (latitude > i3) {
                        i3 = latitude;
                    }
                    if (latitude < i10) {
                        i10 = latitude;
                    }
                }
                return i3 - i10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int c() {
        int i3 = this.j;
        if (i3 >= Integer.MAX_VALUE) {
            return 0;
        }
        int i10 = i3 + 1;
        this.j = i10;
        return i10;
    }

    public void addItem(OverlayItem overlayItem) {
        if (overlayItem != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(overlayItem);
            addItem(arrayList);
        }
    }

    public void addItemsByReplace(List<OverlayItem> list) {
        a(list, false, true);
    }

    public ArrayList<OverlayItem> getAllItem() {
        return this.f18635a;
    }

    public GeoPoint getCenter() {
        int iA = a(0);
        if (iA == -1) {
            return null;
        }
        return getItem(iA).getPoint();
    }

    public final OverlayItem getItem(int i3) {
        ArrayList arrayList;
        if (this.f18635a == null) {
            return null;
        }
        synchronized (this) {
            arrayList = new ArrayList(this.f18635a);
        }
        if (arrayList.size() <= i3 || i3 < 0) {
            return null;
        }
        return (OverlayItem) arrayList.get(i3);
    }

    public int getLatSpanE6() {
        return b(true);
    }

    public int getLonSpanE6() {
        return b(false);
    }

    public int getUpdateType() {
        return this.f18642i;
    }

    public void initLayer() {
        long jAddLayer = this.f18637d.getController().getBaseMap().AddLayer(0, 0, MapController.ITEM_LAYER_TAG);
        this.mLayerID = jAddLayer;
        if (jAddLayer == 0) {
            throw new RuntimeException("can not add new layer");
        }
    }

    public boolean onTap(int i3) {
        return false;
    }

    public boolean removeAll() {
        synchronized (this) {
            try {
                if (this.f18635a.isEmpty()) {
                    return false;
                }
                if (this.f18637d.getController() != null && this.f18637d.getController().getBaseMap() != null) {
                    this.f18637d.getController().getBaseMap().ClearLayer(this.mLayerID);
                }
                synchronized (this) {
                    this.f18635a.clear();
                    this.f18639f = true;
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean removeItem(OverlayItem overlayItem) {
        if (this.mLayerID == 0) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("itemaddr", this.mLayerID);
        if (overlayItem.getId().equals("")) {
            return false;
        }
        bundle.putString("id", overlayItem.getId());
        if (!this.f18637d.getController().getBaseMap().RemoveItemData(bundle)) {
            return false;
        }
        synchronized (this) {
            this.f18635a.remove(overlayItem);
            this.f18639f = true;
        }
        return true;
    }

    public boolean removeOneItem(Iterator<OverlayItem> it, OverlayItem overlayItem) {
        if (this.mLayerID == 0) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("itemaddr", this.mLayerID);
        if (overlayItem.getId().equals("")) {
            return false;
        }
        bundle.putString("id", overlayItem.getId());
        if (!this.f18637d.getController().getBaseMap().RemoveItemData(bundle)) {
            return false;
        }
        it.remove();
        synchronized (this) {
            this.f18639f = true;
        }
        return true;
    }

    public void setFocus(int i3, boolean z10) {
        OverlayItem item;
        ArrayList arrayList;
        if (this.f18641h == null || (item = getItem(i3)) == null) {
            return;
        }
        if (z10) {
            this.f18641h.setGeoPoint(new GeoPoint(item.getPoint().getLatitude(), item.getPoint().getLongitude()));
            synchronized (this) {
                arrayList = new ArrayList(this.f18635a);
            }
            if (arrayList.contains(this.f18641h)) {
                updateItem(this.f18641h);
            } else {
                addItem(this.f18641h);
            }
        } else {
            removeItem(this.f18641h);
        }
        MapSurfaceView mapSurfaceView = this.f18637d;
        if (mapSurfaceView != null) {
            mapSurfaceView.refresh(this);
        }
    }

    public void setFocusMarker(Drawable drawable) {
        this.f18640g = drawable;
        if (this.f18641h == null) {
            this.f18641h = new OverlayItem(null, "", "");
        }
        this.f18641h.setMarker(this.f18640g);
    }

    public void setUpdateType(int i3) {
        this.f18642i = i3;
    }

    public void setmMarker(Drawable drawable) {
        this.c = drawable;
    }

    public synchronized int size() {
        ArrayList<OverlayItem> arrayList;
        arrayList = this.f18635a;
        return arrayList == null ? 0 : arrayList.size();
    }

    public boolean updateItem(OverlayItem overlayItem) {
        ArrayList arrayList;
        if (overlayItem == null || overlayItem.getId().equals("")) {
            return false;
        }
        synchronized (this) {
            arrayList = new ArrayList(this.f18635a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (overlayItem.getId().equals(((OverlayItem) it.next()).getId())) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(overlayItem);
                a(arrayList2, true);
                return true;
            }
        }
        return false;
    }

    private void a(List<OverlayItem> list, boolean z10, boolean z11) {
        if (z11) {
            synchronized (this) {
                try {
                    ArrayList<OverlayItem> arrayList = this.f18635a;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (this.mLayerID == 0) {
            if (z10) {
                return;
            }
            synchronized (this) {
                try {
                    ArrayList<OverlayItem> arrayList2 = this.f18635a;
                    if (arrayList2 != null && list != null) {
                        arrayList2.addAll(list);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.clear();
        ArrayList arrayList3 = new ArrayList();
        bundle.putLong("itemaddr", this.mLayerID);
        bundle.putInt("bshow", 1);
        if (z10) {
            bundle.putString("extparam", "update");
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            OverlayItem overlayItem = list.get(i3);
            if (overlayItem.getMarker() == null) {
                overlayItem.setMarker(this.c);
            }
            if (TextUtils.isEmpty(overlayItem.getId())) {
                overlayItem.setId(ad.a());
            }
            ParcelItem parcelItem = new ParcelItem();
            Drawable marker = overlayItem.getMarker();
            byte[] gifData = overlayItem.getGifData();
            if (marker != null || gifData != null) {
                Bundle bundle2 = new Bundle();
                GeoPoint geoPointA = overlayItem.getCoordType() == OverlayItem.CoordType.CoordType_BD09LL ? z.a(overlayItem.getPoint()) : overlayItem.getPoint();
                bundle2.putDouble("x", geoPointA.getLongitude());
                bundle2.putDouble("y", geoPointA.getLatitude());
                bundle2.putFloat(MapBundleKey.MapObjKey.OBJ_GEO_Z, overlayItem.getGeoZ());
                bundle2.putInt(MapBundleKey.MapObjKey.OBJ_INDOOR_POI, overlayItem.getIndoorPoi());
                bundle2.putInt("showLR", 1);
                bundle2.putInt("iconwidth", 0);
                bundle2.putInt("iconlayer", 1);
                bundle2.putFloat("ax", overlayItem.getAnchorX());
                bundle2.putFloat("ay", overlayItem.getAnchorY());
                bundle2.putInt("bound", overlayItem.getBound());
                bundle2.putInt(MapBundleKey.MapObjKey.OBJ_LEVEL, overlayItem.getLevel());
                bundle2.putInt("mask", overlayItem.getMask());
                bundle2.putString("popname", "" + overlayItem.getId());
                if (gifData != null) {
                    bundle2.putFloat("gifscale", overlayItem.getScale());
                    bundle2.putInt("gifsize", gifData.length);
                    bundle2.putByteArray("imgdata", gifData);
                    bundle2.putInt("imgindex", c());
                } else {
                    Bitmap bitmapA = com.baidu.platform.comapi.util.d.a(marker);
                    if (bitmapA != null) {
                        bundle2.putInt("imgindex", overlayItem.getResId());
                        bundle2.putInt("imgW", bitmapA.getWidth());
                        bundle2.putInt("imgH", bitmapA.getHeight());
                        if (z10 || !a(overlayItem)) {
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapA.getHeight() * bitmapA.getWidth() * 4);
                            bitmapA.copyPixelsToBuffer(byteBufferAllocate);
                            bundle2.putByteArray("imgdata", byteBufferAllocate.array());
                        } else {
                            bundle2.putByteArray("imgdata", null);
                        }
                    }
                }
                String[] strArrA = a(overlayItem.getClickRect());
                if (strArrA != null && strArrA.length > 0) {
                    bundle2.putStringArray("clickrect", strArrA);
                }
                bundle2.putBundle("animate", overlayItem.getAnimate());
                bundle2.putBundle("delay", overlayItem.getDelay());
                parcelItem.setBundle(bundle2);
                arrayList3.add(parcelItem);
                if (!z10) {
                    this.f18635a.add(overlayItem);
                }
            }
        }
        if (arrayList3.size() > 0) {
            ParcelItem[] parcelItemArr = new ParcelItem[arrayList3.size()];
            for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                parcelItemArr[i10] = (ParcelItem) arrayList3.get(i10);
            }
            bundle.putParcelableArray("itemdatas", parcelItemArr);
            this.f18637d.getController().getBaseMap().AddItemData(bundle, z11);
        }
        synchronized (this) {
            this.f18639f = true;
        }
    }

    @Override // java.util.Comparator
    public int compare(Integer num, Integer num2) {
        GeoPoint point;
        GeoPoint point2;
        synchronized (this) {
            point = this.f18635a.get(num.intValue()).getPoint();
            point2 = this.f18635a.get(num2.intValue()).getPoint();
        }
        if (point.getLatitude() > point2.getLatitude()) {
            return -1;
        }
        if (point.getLatitude() < point2.getLatitude()) {
            return 1;
        }
        if (point.getLongitude() < point2.getLongitude()) {
            return -1;
        }
        return point.getLongitude() == point2.getLongitude() ? 0 : 1;
    }

    public boolean onTap(int i3, int i10, GeoPoint geoPoint) {
        return false;
    }

    public boolean onTap(GeoPoint geoPoint, MapSurfaceView mapSurfaceView) {
        return false;
    }

    public void addItem(List<OverlayItem> list) {
        a(list, false, false);
    }

    public void setFocusMarker(Drawable drawable, float f10, float f11) {
        this.f18640g = drawable;
        if (this.f18641h == null) {
            OverlayItem overlayItem = new OverlayItem(null, "", "");
            this.f18641h = overlayItem;
            overlayItem.setAnchor(f10, f11);
        }
        this.f18641h.setMarker(this.f18640g);
    }

    public ItemizedOverlay(Drawable drawable, MapTextureView mapTextureView) {
        this.mType = 27;
        this.c = drawable;
        this.f18635a = new ArrayList<>();
        this.f18636b = new ArrayList<>();
        this.f18638e = mapTextureView;
        this.mLayerID = 0L;
    }

    public boolean updateItem(List<OverlayItem> list) {
        if (list == null) {
            return false;
        }
        a(list, true);
        return true;
    }

    public boolean b() {
        return this.f18639f;
    }

    public String[] a(ArrayList<Bundle> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i3 = 0; i3 < size; i3++) {
            JSONObject jSONObject = new JSONObject();
            Bundle bundle = arrayList.get(i3);
            for (String str : bundle.keySet()) {
                try {
                    jSONObject.put(str, bundle.get(str));
                } catch (JSONException unused) {
                }
            }
            strArr[i3] = jSONObject.toString();
        }
        return strArr;
    }

    public int a(int i3) {
        synchronized (this) {
            try {
                ArrayList<OverlayItem> arrayList = this.f18635a;
                if (arrayList != null && arrayList.size() != 0) {
                    return i3;
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f18635a);
        }
        removeAll();
        addItem(arrayList);
    }

    public synchronized void a(boolean z10) {
        this.f18639f = z10;
    }

    public boolean a(OverlayItem overlayItem) {
        ArrayList<OverlayItem> arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f18635a);
        }
        for (OverlayItem overlayItem2 : arrayList) {
            if (overlayItem.getResId() == -1) {
                return false;
            }
            if (overlayItem2.getResId() != -1 && overlayItem.getResId() == overlayItem2.getResId()) {
                return true;
            }
        }
        return false;
    }
}
