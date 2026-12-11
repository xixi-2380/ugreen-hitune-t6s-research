package com.ugreen.skin;

import Q3.l;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.ViewProps;
import java.lang.reflect.Method;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class SkinReplace {
    private final String mName;
    public static final SkinReplace ANDROID_SRC = new AnonymousClass1();
    public static final SkinReplace ANDROID_TEXT = new AnonymousClass2();
    public static final SkinReplace ANDROID_TEXT_COLOR = new AnonymousClass3();
    public static final SkinReplace ANDROID_TEXT_SIZE = new AnonymousClass4();
    public static final SkinReplace ANDROID_BACKGROUND = new AnonymousClass5();
    public static final SkinReplace ANDROID_FONT_FAMILY = new AnonymousClass6();
    public static final SkinReplace ANDROID_DRAWABLE_LEFT = new AnonymousClass7();
    public static final SkinReplace ANDROID_DRAWABLE_RIGHT = new AnonymousClass8();
    public static final SkinReplace ANDROID_DRAWABLE_Top = new AnonymousClass9();
    public static final SkinReplace ANDROID_DRAWABLE_Bottom = new AnonymousClass10();
    public static final SkinReplace CUSTOM_SKIN_VIEW_BACKGROUND = new AnonymousClass11();
    public static final SkinReplace CUSTOM_SKIN_VIEW_FONT_COLOR = new AnonymousClass12();
    public static final SkinReplace CUSTOM_SKIN_VIEW_FONT_SIZE = new AnonymousClass13();
    public static final SkinReplace CUSTOM_SKIN_VIEW_FONT_TEXT = new AnonymousClass14();
    private static final /* synthetic */ SkinReplace[] $VALUES = $values();

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass1 extends SkinReplace {
        public /* synthetic */ AnonymousClass1() {
            this("ANDROID_SRC", 0, MapBundleKey.MapObjKey.OBJ_SRC);
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            l.E("szjANDROID_SRC:", view + "\tattr:" + aVar);
            if (!(view instanceof ImageView) || view.getVisibility() == 8 || view.getVisibility() == 4) {
                return;
            }
            try {
                throw null;
            } catch (Exception e10) {
                e10.printStackTrace();
                l.s("换肤失败(src)10009:name:" + view.getClass().getName() + "\tattr:" + aVar);
            }
        }

        private AnonymousClass1(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$10, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass10 extends SkinReplace {
        public /* synthetic */ AnonymousClass10() {
            this("ANDROID_DRAWABLE_Bottom", 9, "drawableBottom");
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            if (view instanceof TextView) {
                drawableView((TextView) view, aVar);
            }
        }

        private AnonymousClass10(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$11, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass11 extends SkinReplace {
        public /* synthetic */ AnonymousClass11() {
            this("CUSTOM_SKIN_VIEW_BACKGROUND", 10, "skin_background");
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            b.a();
            throw null;
        }

        private AnonymousClass11(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$12, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass12 extends SkinReplace {
        public /* synthetic */ AnonymousClass12() {
            this("CUSTOM_SKIN_VIEW_FONT_COLOR", 11, "skin_font_color");
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            b.a();
            throw null;
        }

        private AnonymousClass12(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$13, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass13 extends SkinReplace {
        public /* synthetic */ AnonymousClass13() {
            this("CUSTOM_SKIN_VIEW_FONT_SIZE", 12, "skin_font_size");
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            b.a();
            throw null;
        }

        private AnonymousClass13(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$14, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass14 extends SkinReplace {
        public /* synthetic */ AnonymousClass14() {
            this("CUSTOM_SKIN_VIEW_FONT_TEXT", 13, "skin_text");
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            b.a();
            throw null;
        }

        private AnonymousClass14(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass2 extends SkinReplace {
        public /* synthetic */ AnonymousClass2() {
            this("ANDROID_TEXT", 1, "text");
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            l.E("szjANDROID_TEXT:", view);
            if (view instanceof TextView) {
                try {
                    b.a();
                    throw null;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    l.s("换肤失败(text)10009:name:" + view.getClass().getName() + "\tattr:" + aVar);
                }
            }
        }

        private AnonymousClass2(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass3 extends SkinReplace {
        public /* synthetic */ AnonymousClass3() {
            this("ANDROID_TEXT_COLOR", 2, "textColor");
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            l.E("szjANDROID_TEXT_COLOR:", view + "\tattr:" + aVar);
            if (view instanceof TextView) {
                try {
                    throw null;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    l.s("换肤失败(Color)10009:name:" + view.getClass().getName() + "\tattr:" + aVar);
                }
            }
        }

        private AnonymousClass3(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass4 extends SkinReplace {
        public /* synthetic */ AnonymousClass4() {
            this("ANDROID_TEXT_SIZE", 3, "textSize");
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            l.E("szjANDROID_TEXT_SIZE:", view + "\tattr:" + aVar);
            if (view instanceof TextView) {
                try {
                    b.a();
                    throw null;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    l.s("换肤失败(background)10009:name:" + view.getClass().getName() + "\tattr:" + aVar);
                }
            }
        }

        private AnonymousClass4(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass5 extends SkinReplace {
        public /* synthetic */ AnonymousClass5() {
            this("ANDROID_BACKGROUND", 4, AppStateModule.APP_STATE_BACKGROUND);
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            l.E("szjANDROID_BACKGROUND:", view + "\tattr:" + aVar);
            try {
                throw null;
            } catch (Exception e10) {
                e10.printStackTrace();
                l.s("换肤失败(background)10009:name:" + view.getClass().getName() + "\tattr:" + aVar);
            }
        }

        private AnonymousClass5(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass6 extends SkinReplace {
        public /* synthetic */ AnonymousClass6() {
            this("ANDROID_FONT_FAMILY", 5, ViewProps.FONT_FAMILY);
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            l.E("szjANDROID_FONT_FAMILY:", view + "\tattr:" + aVar);
            try {
                if (view instanceof TextView) {
                    b.a();
                    throw null;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        private AnonymousClass6(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass7 extends SkinReplace {
        public /* synthetic */ AnonymousClass7() {
            this("ANDROID_DRAWABLE_LEFT", 6, "drawableLeft");
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            if (view instanceof TextView) {
                drawableView((TextView) view, aVar);
            }
        }

        private AnonymousClass7(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass8 extends SkinReplace {
        public /* synthetic */ AnonymousClass8() {
            this("ANDROID_DRAWABLE_RIGHT", 7, "drawableRight");
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            if (view instanceof TextView) {
                drawableView((TextView) view, aVar);
            }
        }

        private AnonymousClass8(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.skin.SkinReplace$9, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final enum AnonymousClass9 extends SkinReplace {
        public /* synthetic */ AnonymousClass9() {
            this("ANDROID_DRAWABLE_Top", 8, "drawableTop");
        }

        @Override // com.ugreen.skin.SkinReplace
        public void loadResource(View view, a aVar) {
            if (view instanceof TextView) {
                drawableView((TextView) view, aVar);
            }
        }

        private AnonymousClass9(String str, int i3, String str2) {
            super(i3, 0, str, str2);
        }
    }

    private static /* synthetic */ SkinReplace[] $values() {
        return new SkinReplace[]{ANDROID_SRC, ANDROID_TEXT, ANDROID_TEXT_COLOR, ANDROID_TEXT_SIZE, ANDROID_BACKGROUND, ANDROID_FONT_FAMILY, ANDROID_DRAWABLE_LEFT, ANDROID_DRAWABLE_RIGHT, ANDROID_DRAWABLE_Top, ANDROID_DRAWABLE_Bottom, CUSTOM_SKIN_VIEW_BACKGROUND, CUSTOM_SKIN_VIEW_FONT_COLOR, CUSTOM_SKIN_VIEW_FONT_SIZE, CUSTOM_SKIN_VIEW_FONT_TEXT};
    }

    public /* synthetic */ SkinReplace(int i3, int i10, String str, String str2) {
        this(str, i3, str2);
    }

    public static SkinReplace valueOf(String str) {
        return (SkinReplace) Enum.valueOf(SkinReplace.class, str);
    }

    public static SkinReplace[] values() {
        return (SkinReplace[]) $VALUES.clone();
    }

    public void drawableView(TextView textView, a aVar) {
        throw null;
    }

    public String getName() {
        return this.mName;
    }

    public abstract void loadResource(View view, a aVar);

    public void setCustomAttr(View view, String str, c... cVarArr) {
        try {
            Class<?>[] clsArr = new Class[cVarArr.length];
            Object[] objArr = new Object[cVarArr.length];
            if (cVarArr.length > 0) {
                c cVar = cVarArr[0];
                throw null;
            }
            Method declaredMethod = view.getClass().getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(view, objArr);
        } catch (Exception e10) {
            e10.printStackTrace();
            l.s("反射失败;" + e10.getMessage() + "\t10007");
        }
    }

    private SkinReplace(String str, int i3, String str2) {
        super(str, i3);
        this.mName = str2;
    }
}
