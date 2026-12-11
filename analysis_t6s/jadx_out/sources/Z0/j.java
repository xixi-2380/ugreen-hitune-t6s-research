package Z0;

import android.graphics.Matrix;
import android.graphics.Paint;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f6409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6410b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f6414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f6416i;
    public final Matrix j;
    public String k;

    public j() {
        this.f6409a = new Matrix();
        this.f6410b = new ArrayList();
        this.c = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6411d = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6412e = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6413f = 1.0f;
        this.f6414g = 1.0f;
        this.f6415h = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6416i = CropImageView.DEFAULT_ASPECT_RATIO;
        this.j = new Matrix();
        this.k = null;
    }

    @Override // Z0.k
    public final boolean a() {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f6410b;
            if (i3 >= arrayList.size()) {
                return false;
            }
            if (((k) arrayList.get(i3)).a()) {
                return true;
            }
            i3++;
        }
    }

    @Override // Z0.k
    public final boolean b(int[] iArr) {
        int i3 = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.f6410b;
            if (i3 >= arrayList.size()) {
                return zB;
            }
            zB |= ((k) arrayList.get(i3)).b(iArr);
            i3++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.f6411d, -this.f6412e);
        matrix.postScale(this.f6413f, this.f6414g);
        matrix.postRotate(this.c, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        matrix.postTranslate(this.f6415h + this.f6411d, this.f6416i + this.f6412e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.f6411d;
    }

    public float getPivotY() {
        return this.f6412e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f6413f;
    }

    public float getScaleY() {
        return this.f6414g;
    }

    public float getTranslateX() {
        return this.f6415h;
    }

    public float getTranslateY() {
        return this.f6416i;
    }

    public void setPivotX(float f10) {
        if (f10 != this.f6411d) {
            this.f6411d = f10;
            c();
        }
    }

    public void setPivotY(float f10) {
        if (f10 != this.f6412e) {
            this.f6412e = f10;
            c();
        }
    }

    public void setRotation(float f10) {
        if (f10 != this.c) {
            this.c = f10;
            c();
        }
    }

    public void setScaleX(float f10) {
        if (f10 != this.f6413f) {
            this.f6413f = f10;
            c();
        }
    }

    public void setScaleY(float f10) {
        if (f10 != this.f6414g) {
            this.f6414g = f10;
            c();
        }
    }

    public void setTranslateX(float f10) {
        if (f10 != this.f6415h) {
            this.f6415h = f10;
            c();
        }
    }

    public void setTranslateY(float f10) {
        if (f10 != this.f6416i) {
            this.f6416i = f10;
            c();
        }
    }

    public j(j jVar, androidx.collection.f fVar) {
        l hVar;
        this.f6409a = new Matrix();
        this.f6410b = new ArrayList();
        this.c = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6411d = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6412e = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6413f = 1.0f;
        this.f6414g = 1.0f;
        this.f6415h = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f6416i = CropImageView.DEFAULT_ASPECT_RATIO;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = jVar.c;
        this.f6411d = jVar.f6411d;
        this.f6412e = jVar.f6412e;
        this.f6413f = jVar.f6413f;
        this.f6414g = jVar.f6414g;
        this.f6415h = jVar.f6415h;
        this.f6416i = jVar.f6416i;
        String str = jVar.k;
        this.k = str;
        if (str != null) {
            fVar.put(str, this);
        }
        matrix.set(jVar.j);
        ArrayList arrayList = jVar.f6410b;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Object obj = arrayList.get(i3);
            if (obj instanceof j) {
                this.f6410b.add(new j((j) obj, fVar));
            } else {
                if (obj instanceof i) {
                    i iVar = (i) obj;
                    i iVar2 = new i(iVar);
                    iVar2.f6401e = CropImageView.DEFAULT_ASPECT_RATIO;
                    iVar2.f6403g = 1.0f;
                    iVar2.f6404h = 1.0f;
                    iVar2.f6405i = CropImageView.DEFAULT_ASPECT_RATIO;
                    iVar2.j = 1.0f;
                    iVar2.k = CropImageView.DEFAULT_ASPECT_RATIO;
                    iVar2.f6406l = Paint.Cap.BUTT;
                    iVar2.f6407m = Paint.Join.MITER;
                    iVar2.f6408n = 4.0f;
                    iVar2.f6400d = iVar.f6400d;
                    iVar2.f6401e = iVar.f6401e;
                    iVar2.f6403g = iVar.f6403g;
                    iVar2.f6402f = iVar.f6402f;
                    iVar2.c = iVar.c;
                    iVar2.f6404h = iVar.f6404h;
                    iVar2.f6405i = iVar.f6405i;
                    iVar2.j = iVar.j;
                    iVar2.k = iVar.k;
                    iVar2.f6406l = iVar.f6406l;
                    iVar2.f6407m = iVar.f6407m;
                    iVar2.f6408n = iVar.f6408n;
                    hVar = iVar2;
                } else if (obj instanceof h) {
                    hVar = new h((h) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f6410b.add(hVar);
                Object obj2 = hVar.f6418b;
                if (obj2 != null) {
                    fVar.put(obj2, hVar);
                }
            }
        }
    }
}
