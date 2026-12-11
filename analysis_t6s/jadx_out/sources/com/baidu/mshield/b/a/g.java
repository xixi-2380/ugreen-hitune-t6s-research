package com.baidu.mshield.b.a;

import android.os.Build;
import android.text.TextUtils;
import com.baidu.sec.privacy.d.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class g {
    public static String a() {
        return Build.MANUFACTURER;
    }

    public static String b() {
        return Build.MODEL;
    }

    public static String c() {
        try {
            String strA = a();
            if (TextUtils.isEmpty(strA)) {
                return "";
            }
            if (strA.equalsIgnoreCase("HUAWEI")) {
                return "EmotionUI";
            }
            if (strA.equalsIgnoreCase("HONOR")) {
                return "MagicUI";
            }
            if (strA.equalsIgnoreCase("XIAOMI")) {
                return i.a("ro.miui.ui.version.name", "MIUI");
            }
            if (strA.equalsIgnoreCase("OPPO")) {
                return "ColorOS";
            }
            if (strA.equalsIgnoreCase("VIVO")) {
                return i.a("ro.vivo.os.name", "Funtouch");
            }
            if (strA.equalsIgnoreCase("BBK")) {
                return "BBK";
            }
            if (strA.equalsIgnoreCase("MEIZU")) {
                return i.a("ro.build.user", "Flyme");
            }
            if (strA.equalsIgnoreCase("samsung")) {
                return "SAMSUNG";
            }
            if (strA.equalsIgnoreCase("GiONEE")) {
                return i.a("ro.build.display.id", "Amigo");
            }
            if (strA.equalsIgnoreCase("ZTE")) {
                String strB = b();
                return (TextUtils.isEmpty(strB) || !strB.equalsIgnoreCase("X9180")) ? i.a("ro.build.nubia.rom.name", "ZTE") : "Bliss";
            }
            if (strA.equalsIgnoreCase("LeMobile") || strA.equalsIgnoreCase("Letv")) {
                return "EUI";
            }
            if (strA.equalsIgnoreCase("LENOVO")) {
                return "LENOVO";
            }
            if (strA.equalsIgnoreCase("YuLong")) {
                return "COOLUI";
            }
            if (strA.equalsIgnoreCase("OnePlus")) {
                return "H2OS";
            }
            if (strA.equalsIgnoreCase("QiKU")) {
                return "QIKU";
            }
            if (strA.equalsIgnoreCase("nubia")) {
                return i.a("ro.build.nubia.rom.name", "NUBIAUI");
            }
            if (strA.equalsIgnoreCase("motorola")) {
                return "MOTOROLA";
            }
            if (strA.equalsIgnoreCase("HTC")) {
                return "HTC Sense";
            }
            if (strA.equalsIgnoreCase("ZUK")) {
                return "ZUI";
            }
            if (strA.equalsIgnoreCase("coolpad")) {
                return "COOLPAD";
            }
            if (strA.equalsIgnoreCase("360")) {
                return i.a("ro.build.uiversion", "360");
            }
            if (strA.equalsIgnoreCase("K-Touch")) {
                return "KTOUCH";
            }
            if (strA.equalsIgnoreCase("MeiTu")) {
                return i.a("ro.build.user", "MEITU");
            }
            if (strA.equalsIgnoreCase("DOOV")) {
                return i.a("ro.fota.oem", "DOOV");
            }
            if (strA.equalsIgnoreCase("TCL")) {
                return "TCL";
            }
            if (strA.equalsIgnoreCase("Yota Devices Limited")) {
                return "Yota";
            }
            if (strA.equalsIgnoreCase("lge")) {
                return i.a("ro.build.product", "LGE");
            }
            if (strA.equalsIgnoreCase("hisense")) {
                return "VISION";
            }
            if (strA.equalsIgnoreCase("Changhong")) {
                return "CHANGHONG";
            }
            if (strA.equalsIgnoreCase("Sony")) {
                return "Sony";
            }
            if (strA.equalsIgnoreCase("smartisan")) {
                return "smartisan";
            }
            if (strA.equalsIgnoreCase("NM")) {
                return "newman";
            }
            return strA.equalsIgnoreCase("REALME") ? "realmeUI" : "";
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
        }
    }

    public static String d() {
        try {
            String strA = a();
            String strA2 = i.a("ro.build.display.id", "");
            if (!TextUtils.isEmpty(strA)) {
                if (strA.equalsIgnoreCase("HUAWEI")) {
                    return i.a("ro.build.version.emui", strA2);
                }
                if (strA.equalsIgnoreCase("XIAOMI")) {
                    return i.a("ro.build.version.incremental", strA2);
                }
                if (strA.equalsIgnoreCase("OPPO")) {
                    return i.a("ro.build.version.opporom", strA2);
                }
                if (strA.equalsIgnoreCase("VIVO")) {
                    return i.a("ro.vivo.rom.version", strA2);
                }
                if (strA.equalsIgnoreCase("BBK")) {
                    return i.a("ro.build.version.bbk", strA2);
                }
                if (strA.equalsIgnoreCase("MEIZU")) {
                    return i.a("ro.build.version.incremental", strA2);
                }
                if (!strA.equalsIgnoreCase("SAMSUNG") && !strA.equalsIgnoreCase("GiONEE")) {
                    if (strA.equalsIgnoreCase("ZTE")) {
                        String strA3 = i.a("ro.build.rom.id", strA2);
                        if (strA2.equals(strA3)) {
                            strA3 = i.a("apps.setting.product.release", strA2);
                            if (strA2.equals(strA3)) {
                                return i.a("ro.bliss.display.version", strA2);
                            }
                        }
                        return strA3;
                    }
                    if (!strA.equalsIgnoreCase("LeMobile") && !strA.equalsIgnoreCase("Letv")) {
                        if (strA.equalsIgnoreCase("LENOVO")) {
                            String strB = b();
                            if (!TextUtils.isEmpty(strB)) {
                                if (strB.equalsIgnoreCase("Lenovo A5800-D")) {
                                    return i.a("ro.build.cmccdisplay.id", strA2);
                                }
                                if (strB.equalsIgnoreCase("Lenovo K900")) {
                                    return i.a("ro.build.version.incremental", strA2);
                                }
                            }
                        } else if (!strA.equalsIgnoreCase("YuLong")) {
                            if (strA.equalsIgnoreCase("OnePlus")) {
                                return i.a("ro.rom.version", strA2);
                            }
                            if (strA.equalsIgnoreCase("QiKU")) {
                                return i.a("ro.build.uiversion", strA2);
                            }
                            if (strA.equalsIgnoreCase("nubia")) {
                                return i.a("ro.build.rom.id", strA2);
                            }
                            if (!strA.equalsIgnoreCase("motorola")) {
                                if (strA.equalsIgnoreCase("HTC")) {
                                    return i.a("ro.build.sense.version", strA2);
                                }
                                if (strA.equalsIgnoreCase("ZUK")) {
                                    return i.a("ro.build.version.incremental", strA2);
                                }
                                if (strA.equalsIgnoreCase("K-Touch")) {
                                    return i.a("ro.yunos.version", strA2);
                                }
                                if (strA.equalsIgnoreCase("MeiTu")) {
                                    return i.a("ro.build.version.meios", strA2);
                                }
                                if (strA.equalsIgnoreCase("DOOV")) {
                                    return i.a("ro.fota.version", strA2);
                                }
                                if (strA.equalsIgnoreCase("hisense")) {
                                    String strB2 = b();
                                    if (!TextUtils.isEmpty(strB2)) {
                                        if (strB2.equalsIgnoreCase("hisense e76")) {
                                            return i.a("ro.hs.ui.style", strA2);
                                        }
                                        if (strB2.equalsIgnoreCase("hisense e51-m")) {
                                            return i.a("hw.cabl.version", strA2);
                                        }
                                    }
                                } else {
                                    if (strA.equalsIgnoreCase("Changhong")) {
                                        return i.a("ro.fota.version", strA2);
                                    }
                                    if (strA.equalsIgnoreCase("smartisan")) {
                                        return i.a("ro.smartisan.version", strA2);
                                    }
                                    if (strA.equalsIgnoreCase("NM")) {
                                        return i.a("ro.xh.display.version", strA2);
                                    }
                                    if (strA.equalsIgnoreCase("HONOR")) {
                                        return i.a("ro.build.version.emui", strA2);
                                    }
                                    if (strA.equalsIgnoreCase("REALME")) {
                                        return i.a("ro.build.version.opporom", strA2);
                                    }
                                }
                            }
                        }
                    }
                    return i.a("ro.letv.release.version", strA2);
                }
            }
            return strA2;
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return "";
        }
    }
}
