package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: androidx.appcompat.widget.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0357w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f7980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.swmansion.rnscreens.Y f7981b;

    public C0357w(EditText editText) {
        this.f7980a = editText;
        this.f7981b = new com.swmansion.rnscreens.Y(editText);
    }

    public final KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((kotlin.reflect.jvm.internal.impl.load.java.z) this.f7981b.f26121b).getClass();
        if (keyListener instanceof p275x0.d) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new p275x0.d(keyListener);
    }

    public final void b(AttributeSet attributeSet, int i3) {
        TypedArray typedArrayObtainStyledAttributes = this.f7980a.getContext().obtainStyledAttributes(attributeSet, p092h.a.f30698i, i3, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final p275x0.b c(InputConnection inputConnection, EditorInfo editorInfo) {
        com.swmansion.rnscreens.Y y6 = this.f7981b;
        if (inputConnection == null) {
            y6.getClass();
            inputConnection = null;
        } else {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar = (kotlin.reflect.jvm.internal.impl.load.java.z) y6.f26121b;
            zVar.getClass();
            if (!(inputConnection instanceof p275x0.b)) {
                inputConnection = new p275x0.b((EditText) zVar.f34331b, inputConnection, editorInfo);
            }
        }
        return (p275x0.b) inputConnection;
    }

    public final void d(boolean z10) {
        p275x0.i iVar = (p275x0.i) ((kotlin.reflect.jvm.internal.impl.load.java.z) this.f7981b.f26121b).c;
        if (iVar.c != z10) {
            if (iVar.f38359b != null) {
                p268w0.i iVarA = p268w0.i.a();
                p275x0.h hVar = iVar.f38359b;
                iVarA.getClass();
                com.bumptech.glide.e.g(hVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = iVarA.f38010a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    iVarA.f38011b.remove(hVar);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            iVar.c = z10;
            if (z10) {
                p275x0.i.a(iVar.f38358a, p268w0.i.a().b());
            }
        }
    }
}
