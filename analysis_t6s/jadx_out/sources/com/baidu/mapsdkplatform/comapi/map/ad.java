package com.baidu.mapsdkplatform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.baidu.mapapi.common.SysOSUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ad extends LinearLayout implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f18158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f18159b;
    private Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bitmap f18160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Bitmap f18161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f18162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f18163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Bitmap f18164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Bitmap f18165i;
    private Bitmap j;
    private Bitmap k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f18166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f18167m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18168n;

    @Deprecated
    public ad(Context context) {
        super(context);
        this.f18167m = false;
        this.f18168n = false;
        this.c = context;
        c();
        if (this.f18160d == null || this.f18161e == null || this.f18162f == null || this.f18163g == null) {
            return;
        }
        this.f18158a = new ImageView(this.c);
        this.f18159b = new ImageView(this.c);
        this.f18158a.setImageBitmap(this.f18160d);
        this.f18159b.setImageBitmap(this.f18162f);
        this.f18166l = a(this.f18162f.getHeight() / 6);
        a(this.f18158a, "main_topbtn_up.9.png");
        a(this.f18159b, "main_bottombtn_up.9.png");
        this.f18158a.setId(0);
        this.f18159b.setId(1);
        this.f18158a.setClickable(true);
        this.f18159b.setClickable(true);
        this.f18158a.setOnTouchListener(this);
        this.f18159b.setOnTouchListener(this);
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        addView(this.f18158a);
        addView(this.f18159b);
        this.f18168n = true;
    }

    private void c() {
        this.f18160d = a("main_icon_zoomin.png");
        this.f18161e = a("main_icon_zoomin_dis.png");
        this.f18162f = a("main_icon_zoomout.png");
        this.f18163g = a("main_icon_zoomout_dis.png");
    }

    private void d() {
        this.f18164h = a("wear_zoom_in.png");
        this.f18165i = a("wear_zoom_in_pressed.png");
        this.j = a("wear_zoon_out.png");
        this.k = a("wear_zoom_out_pressed.png");
    }

    public boolean a() {
        return this.f18168n;
    }

    public void b(boolean z10) {
        ImageView imageView = this.f18159b;
        if (imageView == null) {
            return;
        }
        imageView.setEnabled(z10);
        if (z10) {
            this.f18159b.setImageBitmap(this.f18162f);
        } else {
            this.f18159b.setImageBitmap(this.f18163g);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!(view instanceof ImageView)) {
            return false;
        }
        int id2 = ((ImageView) view).getId();
        if (id2 == 0) {
            if (motionEvent.getAction() == 0) {
                if (this.f18167m) {
                    this.f18158a.setImageBitmap(this.f18165i);
                    return false;
                }
                a(this.f18158a, "main_topbtn_down.9.png");
                return false;
            }
            if (motionEvent.getAction() != 1) {
                return false;
            }
            if (this.f18167m) {
                this.f18158a.setImageBitmap(this.f18164h);
                return false;
            }
            a(this.f18158a, "main_topbtn_up.9.png");
            return false;
        }
        if (id2 != 1) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            if (this.f18167m) {
                this.f18159b.setImageBitmap(this.k);
                return false;
            }
            a(this.f18159b, "main_bottombtn_down.9.png");
            return false;
        }
        if (motionEvent.getAction() != 1) {
            return false;
        }
        if (this.f18167m) {
            this.f18159b.setImageBitmap(this.j);
            return false;
        }
        a(this.f18159b, "main_bottombtn_up.9.png");
        return false;
    }

    private void a(View view, String str) {
        Bitmap bitmapA = com.baidu.mapsdkplatform.comapi.commonutils.a.a(str, this.c);
        byte[] ninePatchChunk = bitmapA.getNinePatchChunk();
        NinePatch.isNinePatchChunk(ninePatchChunk);
        view.setBackgroundDrawable(new NinePatchDrawable(bitmapA, ninePatchChunk, new Rect(), null));
        int i3 = this.f18166l;
        view.setPadding(i3, i3, i3, i3);
    }

    public void b(View.OnClickListener onClickListener) {
        this.f18159b.setOnClickListener(onClickListener);
    }

    public void b() {
        Bitmap bitmap = this.f18160d;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f18160d.recycle();
            this.f18160d = null;
        }
        Bitmap bitmap2 = this.f18161e;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f18161e.recycle();
            this.f18161e = null;
        }
        Bitmap bitmap3 = this.f18162f;
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            this.f18162f.recycle();
            this.f18162f = null;
        }
        Bitmap bitmap4 = this.f18163g;
        if (bitmap4 != null && !bitmap4.isRecycled()) {
            this.f18163g.recycle();
            this.f18163g = null;
        }
        Bitmap bitmap5 = this.f18164h;
        if (bitmap5 != null && !bitmap5.isRecycled()) {
            this.f18164h.recycle();
            this.f18164h = null;
        }
        Bitmap bitmap6 = this.f18165i;
        if (bitmap6 != null && !bitmap6.isRecycled()) {
            this.f18165i.recycle();
            this.f18165i = null;
        }
        Bitmap bitmap7 = this.j;
        if (bitmap7 != null && !bitmap7.isRecycled()) {
            this.j.recycle();
            this.j = null;
        }
        Bitmap bitmap8 = this.k;
        if (bitmap8 == null || bitmap8.isRecycled()) {
            return;
        }
        this.k.recycle();
        this.k = null;
    }

    public void a(boolean z10) {
        ImageView imageView = this.f18158a;
        if (imageView == null) {
            return;
        }
        imageView.setEnabled(z10);
        if (!z10) {
            this.f18158a.setImageBitmap(this.f18161e);
        } else {
            this.f18158a.setImageBitmap(this.f18160d);
        }
    }

    public void a(View.OnClickListener onClickListener) {
        this.f18158a.setOnClickListener(onClickListener);
    }

    private Bitmap a(String str) {
        Matrix matrix = new Matrix();
        int densityDpi = SysOSUtil.getDensityDpi();
        if (densityDpi > 480) {
            matrix.postScale(1.8f, 1.8f);
        } else if (densityDpi > 320 && densityDpi <= 480) {
            matrix.postScale(1.5f, 1.5f);
        } else {
            matrix.postScale(1.2f, 1.2f);
        }
        Bitmap bitmapA = com.baidu.mapsdkplatform.comapi.commonutils.a.a(str, this.c);
        if (bitmapA == null) {
            return null;
        }
        return Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix, true);
    }

    private int a(int i3) {
        return (int) ((this.c.getResources().getDisplayMetrics().density * i3) + 0.5f);
    }

    public ad(Context context, boolean z10) {
        super(context);
        this.f18168n = false;
        this.c = context;
        this.f18167m = z10;
        this.f18158a = new ImageView(this.c);
        this.f18159b = new ImageView(this.c);
        if (z10) {
            d();
            if (this.f18164h == null || this.f18165i == null || this.j == null || this.k == null) {
                return;
            }
            this.f18158a.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.f18159b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.f18158a.setImageBitmap(this.f18164h);
            this.f18159b.setImageBitmap(this.j);
            setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            setOrientation(0);
        } else {
            c();
            Bitmap bitmap = this.f18160d;
            if (bitmap == null || this.f18161e == null || this.f18162f == null || this.f18163g == null) {
                return;
            }
            this.f18158a.setImageBitmap(bitmap);
            this.f18159b.setImageBitmap(this.f18162f);
            this.f18166l = a(this.f18162f.getHeight() / 6);
            a(this.f18158a, "main_topbtn_up.9.png");
            a(this.f18159b, "main_bottombtn_up.9.png");
            setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            setOrientation(1);
        }
        this.f18158a.setId(0);
        this.f18159b.setId(1);
        this.f18158a.setClickable(true);
        this.f18159b.setClickable(true);
        this.f18158a.setOnTouchListener(this);
        this.f18159b.setOnTouchListener(this);
        addView(this.f18158a);
        addView(this.f18159b);
        this.f18168n = true;
    }
}
