package com.gyf.immersionbar;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22257b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f22259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f22260f;

    public a(Activity activity) {
        int iA;
        this.f22259e = activity.getResources().getConfiguration().orientation == 1;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        float f10 = displayMetrics.widthPixels;
        float f11 = displayMetrics.density;
        this.f22260f = Math.min(f10 / f11, displayMetrics.heightPixels / f11);
        this.f22256a = a(activity, "status_bar_height");
        View viewFindViewById = activity.getWindow().findViewById(R.id.action_bar_container);
        if ((viewFindViewById != null ? viewFindViewById.getMeasuredHeight() : 0) == 0) {
            TypedValue typedValue = new TypedValue();
            activity.getTheme().resolveAttribute(android.R.attr.actionBarSize, typedValue, true);
            TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics());
        }
        if (b(activity)) {
            iA = a(activity, activity.getResources().getConfiguration().orientation == 1 ? "navigation_bar_height" : "navigation_bar_height_landscape");
        } else {
            iA = 0;
        }
        this.c = iA;
        this.f22258d = b(activity) ? a(activity, "navigation_bar_width") : 0;
        this.f22257b = iA > 0;
    }

    public static int a(Context context, String str) {
        try {
            int identifier = Resources.getSystem().getIdentifier(str, "dimen", "android");
            if (identifier <= 0) {
                return 0;
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
            int dimensionPixelSize2 = Resources.getSystem().getDimensionPixelSize(identifier);
            if (dimensionPixelSize2 >= dimensionPixelSize && (Build.VERSION.SDK_INT < 29 || str.equals("status_bar_height"))) {
                return dimensionPixelSize2;
            }
            float f10 = (dimensionPixelSize * Resources.getSystem().getDisplayMetrics().density) / context.getResources().getDisplayMetrics().density;
            return (int) (f10 >= CropImageView.DEFAULT_ASPECT_RATIO ? f10 + 0.5f : f10 - 0.5f);
        } catch (Resources.NotFoundException unused) {
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0076 A[PHI: r3
  0x0076: PHI (r3v17 int) = (r3v16 int), (r3v30 int) binds: [B:69:0x00cf, B:39:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x0089 A[PHI: r3
  0x0089: PHI (r3v8 int) = (r3v6 int), (r3v16 int), (r3v21 int), (r3v21 int), (r3v25 int), (r3v32 int), (r3v30 int) binds: [B:78:0x00eb, B:69:0x00cf, B:63:0x00b7, B:61:0x00b2, B:56:0x00a2, B:46:0x0087, B:39:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x010b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0131  */
    public static boolean b(Activity activity) {
        boolean z10;
        boolean z11;
        int i3;
        DisplayMetrics displayMetrics;
        int i10;
        if (activity != null && activity.getContentResolver() != null) {
            ContentResolver contentResolver = activity.getContentResolver();
            NavigationBarType navigationBarType = NavigationBarType.CLASSIC;
            if (OSUtils.isHuaWei() || OSUtils.isEMUI()) {
                i10 = !OSUtils.isEMUI3_x() ? Settings.Global.getInt(contentResolver, "navigationbar_is_min", -1) : Settings.System.getInt(contentResolver, "navigationbar_is_min", -1);
                if (i10 == 0) {
                    NavigationBarType navigationBarType2 = NavigationBarType.CLASSIC;
                } else if (i10 == 1) {
                    NavigationBarType navigationBarType3 = NavigationBarType.CLASSIC;
                    z10 = false;
                    z11 = true;
                }
                z10 = false;
                z11 = false;
            } else if (OSUtils.isXiaoMi() || OSUtils.isMIUI()) {
                i10 = Settings.Global.getInt(contentResolver, "force_fsg_nav_bar", -1);
                if (i10 == 0) {
                    NavigationBarType navigationBarType4 = NavigationBarType.CLASSIC;
                } else if (i10 == 1) {
                    NavigationBarType navigationBarType5 = NavigationBarType.CLASSIC;
                    if (Settings.Global.getInt(contentResolver, "hide_gesture_line", -1) != 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = true;
                }
                z10 = false;
                z11 = false;
            } else if (OSUtils.isVivo() || OSUtils.isFuntouchOrOriginOs()) {
                i10 = Settings.Secure.getInt(contentResolver, "navigation_gesture_on", -1);
                if (i10 == 0) {
                    NavigationBarType navigationBarType6 = NavigationBarType.CLASSIC;
                } else if (i10 == 1 || i10 == 2) {
                    NavigationBarType navigationBarType7 = NavigationBarType.CLASSIC;
                    z10 = false;
                    z11 = true;
                }
                z10 = false;
                z11 = false;
            } else if (OSUtils.isOppo() || OSUtils.isColorOs()) {
                i10 = Settings.Secure.getInt(contentResolver, "hide_navigationbar_enable", -1);
                if (i10 == 0) {
                    NavigationBarType navigationBarType8 = NavigationBarType.CLASSIC;
                } else if (i10 == 1 || i10 == 2 || i10 == 3) {
                    NavigationBarType navigationBarType9 = NavigationBarType.CLASSIC;
                    z10 = false;
                    z11 = true;
                }
                z10 = false;
                z11 = false;
            } else {
                if (OSUtils.isSamsung()) {
                    i10 = Settings.Global.getInt(contentResolver, "navigation_bar_gesture_while_hidden", -1);
                    if (i10 != -1) {
                        if (i10 == 0) {
                            NavigationBarType navigationBarType10 = NavigationBarType.CLASSIC;
                        } else if (i10 == 1) {
                            if (Settings.Global.getInt(contentResolver, "navigation_bar_gesture_detail_type", 1) == 1) {
                                NavigationBarType navigationBarType11 = NavigationBarType.CLASSIC;
                            } else {
                                NavigationBarType navigationBarType12 = NavigationBarType.CLASSIC;
                            }
                            if (Settings.Global.getInt(contentResolver, "navigation_bar_gesture_hint", 1) == 1) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = true;
                        }
                        z10 = false;
                        z11 = false;
                    } else {
                        i10 = Settings.Global.getInt(contentResolver, "navigationbar_hide_bar_enabled", -1);
                        if (i10 == 0) {
                            NavigationBarType navigationBarType13 = NavigationBarType.CLASSIC;
                        } else if (i10 == 1) {
                            NavigationBarType navigationBarType14 = NavigationBarType.CLASSIC;
                            z10 = false;
                            z11 = true;
                        }
                        z10 = false;
                        z11 = false;
                    }
                    if (z10 || !z11) {
                        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                        DisplayMetrics displayMetrics2 = new DisplayMetrics();
                        defaultDisplay.getRealMetrics(displayMetrics2);
                        int i11 = displayMetrics2.heightPixels;
                        i3 = displayMetrics2.widthPixels;
                        displayMetrics = new DisplayMetrics();
                        defaultDisplay.getMetrics(displayMetrics);
                        int i12 = displayMetrics.heightPixels;
                        if (i3 - displayMetrics.widthPixels <= 0 || i11 - i12 > 0) {
                            return true;
                        }
                    }
                    return false;
                }
                z10 = false;
                z11 = false;
                i10 = -1;
            }
            if (i10 == -1) {
                int i13 = Settings.Secure.getInt(contentResolver, "navigation_mode", -1);
                if (i13 == 0 || i13 == 1) {
                    NavigationBarType navigationBarType15 = NavigationBarType.CLASSIC;
                    z11 = false;
                } else if (i13 == 2) {
                    NavigationBarType navigationBarType16 = NavigationBarType.CLASSIC;
                    z10 = true;
                }
            }
            if (z10) {
                Display defaultDisplay2 = activity.getWindowManager().getDefaultDisplay();
                DisplayMetrics displayMetrics3 = new DisplayMetrics();
                defaultDisplay2.getRealMetrics(displayMetrics3);
                int i14 = displayMetrics3.heightPixels;
                i3 = displayMetrics3.widthPixels;
                displayMetrics = new DisplayMetrics();
                defaultDisplay2.getMetrics(displayMetrics);
                int i15 = displayMetrics.heightPixels;
                if (i3 - displayMetrics.widthPixels <= 0) {
                }
                return true;
            }
            Display defaultDisplay3 = activity.getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics4 = new DisplayMetrics();
            defaultDisplay3.getRealMetrics(displayMetrics4);
            int i16 = displayMetrics4.heightPixels;
            i3 = displayMetrics4.widthPixels;
            displayMetrics = new DisplayMetrics();
            defaultDisplay3.getMetrics(displayMetrics);
            int i17 = displayMetrics.heightPixels;
            if (i3 - displayMetrics.widthPixels <= 0) {
            }
            return true;
            return false;
        }
        z10 = false;
        z11 = z10;
        if (z10) {
            Display defaultDisplay4 = activity.getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics5 = new DisplayMetrics();
            defaultDisplay4.getRealMetrics(displayMetrics5);
            int i18 = displayMetrics5.heightPixels;
            i3 = displayMetrics5.widthPixels;
            displayMetrics = new DisplayMetrics();
            defaultDisplay4.getMetrics(displayMetrics);
            int i19 = displayMetrics.heightPixels;
            if (i3 - displayMetrics.widthPixels <= 0) {
            }
            return true;
        }
        Display defaultDisplay5 = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics6 = new DisplayMetrics();
        defaultDisplay5.getRealMetrics(displayMetrics6);
        int i110 = displayMetrics6.heightPixels;
        i3 = displayMetrics6.widthPixels;
        displayMetrics = new DisplayMetrics();
        defaultDisplay5.getMetrics(displayMetrics);
        int i111 = displayMetrics.heightPixels;
        if (i3 - displayMetrics.widthPixels <= 0) {
        }
        return true;
        return false;
    }

    public final boolean c() {
        return this.f22260f >= 600.0f || this.f22259e;
    }
}
