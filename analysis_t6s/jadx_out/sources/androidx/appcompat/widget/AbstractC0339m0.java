package androidx.appcompat.widget;

import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.ViewProps;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.appcompat.widget.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0339m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f7909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f7910b;
    public static final Field c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Field f7911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Field f7912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Field f7913f;

    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    static {
        Method method;
        Field field;
        Field field2;
        Field field3;
        Field field4;
        boolean z10;
        try {
            Class<?> cls = Class.forName("android.graphics.Insets");
            method = Drawable.class.getMethod("getOpticalInsets", null);
            try {
                field = cls.getField(ViewProps.LEFT);
                try {
                    field2 = cls.getField(ViewProps.TOP);
                    try {
                        field3 = cls.getField(ViewProps.RIGHT);
                        try {
                            field4 = cls.getField(ViewProps.BOTTOM);
                            z10 = true;
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                            field4 = null;
                            z10 = false;
                        }
                    } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                        field3 = null;
                    }
                } catch (ClassNotFoundException unused3) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f7910b = method;
                        c = field;
                        f7911d = field2;
                        f7912e = field3;
                        f7913f = field4;
                        f7909a = true;
                        return;
                    }
                    f7910b = null;
                    c = null;
                    f7911d = null;
                    f7912e = null;
                    f7913f = null;
                    f7909a = false;
                } catch (NoSuchFieldException unused4) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f7910b = method;
                        c = field;
                        f7911d = field2;
                        f7912e = field3;
                        f7913f = field4;
                        f7909a = true;
                        return;
                    }
                    f7910b = null;
                    c = null;
                    f7911d = null;
                    f7912e = null;
                    f7913f = null;
                    f7909a = false;
                } catch (NoSuchMethodException unused5) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f7910b = method;
                        c = field;
                        f7911d = field2;
                        f7912e = field3;
                        f7913f = field4;
                        f7909a = true;
                        return;
                    }
                    f7910b = null;
                    c = null;
                    f7911d = null;
                    f7912e = null;
                    f7913f = null;
                    f7909a = false;
                }
            } catch (ClassNotFoundException unused6) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z10 = false;
                if (z10) {
                    f7910b = method;
                    c = field;
                    f7911d = field2;
                    f7912e = field3;
                    f7913f = field4;
                    f7909a = true;
                    return;
                }
                f7910b = null;
                c = null;
                f7911d = null;
                f7912e = null;
                f7913f = null;
                f7909a = false;
            } catch (NoSuchFieldException unused7) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z10 = false;
                if (z10) {
                    f7910b = method;
                    c = field;
                    f7911d = field2;
                    f7912e = field3;
                    f7913f = field4;
                    f7909a = true;
                    return;
                }
                f7910b = null;
                c = null;
                f7911d = null;
                f7912e = null;
                f7913f = null;
                f7909a = false;
            } catch (NoSuchMethodException unused8) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z10 = false;
                if (z10) {
                    f7910b = method;
                    c = field;
                    f7911d = field2;
                    f7912e = field3;
                    f7913f = field4;
                    f7909a = true;
                    return;
                }
                f7910b = null;
                c = null;
                f7911d = null;
                f7912e = null;
                f7913f = null;
                f7909a = false;
            }
        } catch (ClassNotFoundException unused9) {
            method = null;
            field = null;
        } catch (NoSuchFieldException unused10) {
            method = null;
            field = null;
        } catch (NoSuchMethodException unused11) {
            method = null;
            field = null;
        }
        if (z10) {
            f7910b = method;
            c = field;
            f7911d = field2;
            f7912e = field3;
            f7913f = field4;
            f7909a = true;
            return;
        }
        f7910b = null;
        c = null;
        f7911d = null;
        f7912e = null;
        f7913f = null;
        f7909a = false;
    }
}
