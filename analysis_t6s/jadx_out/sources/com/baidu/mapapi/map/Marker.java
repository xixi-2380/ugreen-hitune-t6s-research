package com.baidu.mapapi.map;

import android.animation.TypeEvaluator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comjni.tools.ParcelItem;
import com.facebook.react.uimanager.ViewProps;
import com.yalantis.ucrop.view.CropImageView;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Marker extends Overlay {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    InfoWindow f17574A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    InfoWindow.a f17575B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LatLng f17580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    BitmapDescriptor f17581b;
    float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f17582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f17583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f17584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f17585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f17586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f17587i;
    int j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f17589m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f17590n;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f17595s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ArrayList<BitmapDescriptor> f17596t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Animation f17598v;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    Point f17600z;
    boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f17588l = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f17591o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f17592p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f17593q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f17594r = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f17597u = 20;
    float w = 1.0f;
    float x = 1.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f17599y = 1.0f;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    boolean f17576C = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f17577D = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    int f17578E = 4;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    int f17579F = 22;

    public Marker() {
        this.type = com.baidu.mapsdkplatform.comapi.map.i.marker;
    }

    private void a(InfoWindow infoWindow, InfoWindow infoWindow2) {
        infoWindow.f17491b = infoWindow2.getBitmapDescriptor();
        infoWindow.f17492d = infoWindow2.getPosition();
        infoWindow.f17490a = infoWindow2.getTag();
        infoWindow.c = infoWindow2.getView();
        infoWindow.f17495g = infoWindow2.getYOffset();
        infoWindow.k = infoWindow2.k;
        infoWindow.f17493e = infoWindow2.f17493e;
    }

    public void cancelAnimation() {
        Animation animation = this.f17598v;
        if (animation != null) {
            animation.bdAnimation.b();
        }
    }

    public float getAlpha() {
        return this.f17589m;
    }

    public float getAnchorX() {
        return this.c;
    }

    public float getAnchorY() {
        return this.f17582d;
    }

    public int getEndLevel() {
        return this.f17579F;
    }

    public Point getFixedPosition() {
        return this.f17600z;
    }

    public BitmapDescriptor getIcon() {
        return this.f17581b;
    }

    public ArrayList<BitmapDescriptor> getIcons() {
        return this.f17596t;
    }

    public String getId() {
        return this.f17646G;
    }

    public InfoWindow getInfoWindow() {
        return this.f17574A;
    }

    public int getPeriod() {
        return this.f17597u;
    }

    public LatLng getPosition() {
        return this.f17580a;
    }

    public int getPriority() {
        return this.f17577D;
    }

    public float getRotate() {
        return this.f17585g;
    }

    public float getScale() {
        return this.f17599y;
    }

    public float getScaleX() {
        return this.w;
    }

    public float getScaleY() {
        return this.x;
    }

    public int getStartLevel() {
        return this.f17578E;
    }

    public String getTitle() {
        return this.f17586h;
    }

    public int getXOffset() {
        return this.j;
    }

    public int getYOffset() {
        return this.f17587i;
    }

    public void hideInfoWindow() {
        InfoWindow.a aVar = this.f17575B;
        if (aVar != null) {
            aVar.a(this.f17574A);
            this.f17576C = false;
        }
        this.f17574A = null;
    }

    public boolean isClickable() {
        return this.f17592p;
    }

    public boolean isDraggable() {
        return this.f17584f;
    }

    public boolean isFixed() {
        return this.f17591o;
    }

    public boolean isFlat() {
        return this.k;
    }

    public boolean isForceDisplay() {
        return this.f17594r;
    }

    public boolean isInfoWindowEnabled() {
        return this.f17576C;
    }

    public boolean isJoinCollision() {
        return this.f17593q;
    }

    public boolean isPerspective() {
        return this.f17583e;
    }

    public void setAlpha(float f10) {
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO || f10 > 1.0d) {
            this.f17589m = 1.0f;
        } else {
            this.f17589m = f10;
            this.listener.c(this);
        }
    }

    public void setAnchor(float f10, float f11) {
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO || f10 > 1.0f || f11 < CropImageView.DEFAULT_ASPECT_RATIO || f11 > 1.0f) {
            return;
        }
        this.c = f10;
        this.f17582d = f11;
        this.listener.c(this);
    }

    public void setAnimateType(int i3) {
        this.f17590n = i3;
        this.listener.c(this);
    }

    public void setAnimation(Animation animation) {
        if (animation != null) {
            this.f17598v = animation;
            animation.bdAnimation.a(this, animation);
        }
    }

    public void setClickable(boolean z10) {
        this.f17592p = z10;
        this.listener.c(this);
    }

    public void setDraggable(boolean z10) {
        this.f17584f = z10;
        this.listener.c(this);
    }

    public void setEndLevel(int i3) {
        this.f17579F = i3;
        this.listener.c(this);
    }

    public void setFixedScreenPosition(Point point) {
        if (point == null) {
            throw new IllegalArgumentException("BDMapSDKException: the screenPosition can not be null");
        }
        this.f17600z = point;
        this.f17591o = true;
        this.listener.c(this);
    }

    public void setFlat(boolean z10) {
        this.k = z10;
        this.listener.c(this);
    }

    public void setForceDisplay(boolean z10) {
        this.f17594r = z10;
        this.listener.c(this);
    }

    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's icon can not be null");
        }
        this.f17581b = bitmapDescriptor;
        this.listener.c(this);
    }

    public void setIcons(ArrayList<BitmapDescriptor> arrayList) {
        if (arrayList == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's icons can not be null");
        }
        if (arrayList.size() == 0) {
            return;
        }
        if (arrayList.size() == 1) {
            this.f17581b = arrayList.get(0);
        } else {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (arrayList.get(i3) == null || arrayList.get(i3).f17383a == null) {
                    return;
                }
            }
            this.f17596t = (ArrayList) arrayList.clone();
            this.f17581b = null;
        }
        this.listener.c(this);
    }

    public void setJoinCollision(boolean z10) {
        this.f17593q = z10;
        this.listener.c(this);
    }

    public void setPeriod(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("BDMapSDKException: marker's period must be greater than zero ");
        }
        this.f17597u = i3;
        this.listener.c(this);
    }

    public void setPerspective(boolean z10) {
        this.f17583e = z10;
        this.listener.c(this);
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's position can not be null");
        }
        this.f17580a = latLng;
        this.listener.c(this);
    }

    public void setPositionWithInfoWindow(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: marker's position can not be null");
        }
        this.f17580a = latLng;
        this.listener.c(this);
        InfoWindow infoWindow = this.f17574A;
        if (infoWindow != null) {
            infoWindow.setPosition(latLng);
        }
    }

    public void setPriority(int i3) {
        this.f17577D = i3;
        this.listener.c(this);
    }

    public void setRotate(float f10) {
        while (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            f10 += 360.0f;
        }
        this.f17585g = f10 % 360.0f;
        this.listener.c(this);
    }

    public void setScale(float f10) {
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            f10 = 0.0f;
        }
        this.w = f10;
        this.x = f10;
        this.listener.c(this);
    }

    public void setScaleX(float f10) {
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            f10 = 0.0f;
        }
        this.w = f10;
        this.listener.c(this);
    }

    public void setScaleY(float f10) {
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            f10 = 0.0f;
        }
        this.x = f10;
        this.listener.c(this);
    }

    public void setStartLevel(int i3) {
        this.f17578E = i3;
        this.listener.c(this);
    }

    public void setTitle(String str) {
        this.f17586h = str;
    }

    public void setToTop() {
        this.f17588l = true;
        this.listener.c(this);
    }

    public void setXOffset(int i3) {
        this.j = i3;
        this.listener.c(this);
    }

    public void setYOffset(int i3) {
        this.f17587i = i3;
        this.listener.c(this);
    }

    public void showInfoWindow(InfoWindow infoWindow) {
        if (infoWindow == null) {
            throw new IllegalArgumentException("BDMapSDKException: the InfoWindow can not be null");
        }
        InfoWindow infoWindow2 = this.f17574A;
        if (infoWindow2 == null) {
            this.f17574A = infoWindow;
        } else {
            InfoWindow.a aVar = this.f17575B;
            if (aVar != null) {
                aVar.a(infoWindow2);
            }
            a(this.f17574A, infoWindow);
        }
        InfoWindow.a aVar2 = this.f17575B;
        if (aVar2 != null) {
            aVar2.b(this.f17574A);
            this.f17576C = true;
        }
    }

    public void showSmoothMoveInfoWindow(InfoWindow infoWindow) {
        if (infoWindow == null) {
            return;
        }
        if (!infoWindow.k) {
            throw new IllegalArgumentException("BDMapSDKException: the SmoothMoveInfoWindow must build with View");
        }
        if (infoWindow.c == null) {
            throw new IllegalArgumentException("BDMapSDKException: the SmoothMoveInfoWindow's View can not be null");
        }
        InfoWindow infoWindow2 = this.f17574A;
        if (infoWindow2 == null) {
            this.f17574A = infoWindow;
        } else {
            a(infoWindow2, infoWindow);
        }
        InfoWindow infoWindow3 = this.f17574A;
        infoWindow3.j = true;
        InfoWindow.a aVar = this.f17575B;
        if (aVar != null) {
            aVar.b(infoWindow3);
            this.f17576C = true;
        }
    }

    public void startAnimation() {
        Animation animation = this.f17598v;
        if (animation != null) {
            animation.bdAnimation.a();
        }
    }

    public void updateInfoWindowBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        InfoWindow infoWindow = this.f17574A;
        if (infoWindow == null || infoWindow.f17498l) {
            return;
        }
        infoWindow.setBitmapDescriptor(bitmapDescriptor);
    }

    public void updateInfoWindowPosition(LatLng latLng) {
        InfoWindow infoWindow = this.f17574A;
        if (infoWindow != null) {
            infoWindow.setPosition(latLng);
        }
    }

    public void updateInfoWindowView(View view) {
        InfoWindow infoWindow = this.f17574A;
        if (infoWindow == null || !infoWindow.k) {
            return;
        }
        infoWindow.setView(view);
    }

    public void updateInfoWindowYOffset(int i3) {
        InfoWindow infoWindow = this.f17574A;
        if (infoWindow != null) {
            infoWindow.setYOffset(i3);
        }
    }

    public void setAnimation(Animation animation, TypeEvaluator typeEvaluator) {
        if (animation != null) {
            this.f17598v = animation;
            animation.bdAnimation.a(typeEvaluator);
            this.f17598v.bdAnimation.a(this, animation);
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public Bundle a(Bundle bundle) {
        super.a(bundle);
        Bundle bundle2 = new Bundle();
        BitmapDescriptor bitmapDescriptor = this.f17581b;
        if (bitmapDescriptor != null) {
            bundle.putBundle("image_info", bitmapDescriptor.b());
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f17580a);
        bundle.putInt("animatetype", this.f17590n);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("perspective", this.f17583e ? 1 : 0);
        bundle.putFloat("anchor_x", this.c);
        bundle.putFloat("anchor_y", this.f17582d);
        bundle.putFloat("rotate", this.f17585g);
        bundle.putInt("y_offset", this.f17587i);
        bundle.putInt("x_offset", this.j);
        bundle.putInt("isflat", this.k ? 1 : 0);
        bundle.putInt("istop", this.f17588l ? 1 : 0);
        bundle.putInt("period", this.f17597u);
        bundle.putFloat("alpha", this.f17589m);
        bundle.putInt("m_height", this.f17595s);
        bundle.putFloat(ViewProps.SCALE_X, this.w);
        bundle.putFloat(ViewProps.SCALE_Y, this.x);
        bundle.putInt("isClickable", this.f17592p ? 1 : 0);
        bundle.putInt("priority", this.f17577D);
        bundle.putInt("isJoinCollision", this.f17593q ? 1 : 0);
        bundle.putInt("isForceDisplay", this.f17594r ? 1 : 0);
        bundle.putInt("startLevel", this.f17578E);
        bundle.putInt("endLevel", this.f17579F);
        Point point = this.f17600z;
        if (point != null) {
            bundle.putInt("fix_x", point.x);
            bundle.putInt("fix_y", this.f17600z.y);
        }
        bundle.putInt("isfixed", this.f17591o ? 1 : 0);
        ArrayList<BitmapDescriptor> arrayList = this.f17596t;
        if (arrayList != null && arrayList.size() > 0) {
            a(this.f17596t, bundle);
        }
        bundle2.putBundle("param", bundle);
        return bundle;
    }

    private void a(ArrayList<BitmapDescriptor> arrayList, Bundle bundle) {
        int i3;
        MessageDigest messageDigest;
        ArrayList arrayList2 = new ArrayList();
        Iterator<BitmapDescriptor> it = arrayList.iterator();
        while (true) {
            i3 = 0;
            if (!it.hasNext()) {
                break;
            }
            BitmapDescriptor next = it.next();
            ParcelItem parcelItem = new ParcelItem();
            Bundle bundle2 = new Bundle();
            Bitmap bitmap = next.f17383a;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getHeight() * bitmap.getWidth() * 4);
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            bundle2.putByteArray("image_data", bArrArray);
            bundle2.putInt("image_width", bitmap.getWidth());
            bundle2.putInt("image_height", bitmap.getHeight());
            try {
                messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            } catch (NoSuchAlgorithmException e10) {
                e10.printStackTrace();
                messageDigest = null;
            }
            if (messageDigest != null) {
                messageDigest.update(bArrArray, 0, bArrArray.length);
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb2 = new StringBuilder("");
                while (i3 < bArrDigest.length) {
                    sb2.append(Integer.toString((bArrDigest[i3] & 255) + 256, 16).substring(1));
                    i3++;
                }
                bundle2.putString("image_hashcode", sb2.toString());
            }
            parcelItem.setBundle(bundle2);
            arrayList2.add(parcelItem);
        }
        if (arrayList2.size() > 0) {
            ParcelItem[] parcelItemArr = new ParcelItem[arrayList2.size()];
            while (i3 < arrayList2.size()) {
                parcelItemArr[i3] = (ParcelItem) arrayList2.get(i3);
                i3++;
            }
            bundle.putParcelableArray("icons", parcelItemArr);
        }
    }
}
