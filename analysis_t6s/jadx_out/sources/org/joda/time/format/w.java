package org.joda.time.format;

import androidx.appcompat.widget.k1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.apache.commons.codec.language.Soundex;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static x f36891a;

    public static void a(kotlin.reflect.jvm.internal.impl.load.java.z zVar) {
        zVar.I(Soundex.SILENT_MARKER);
    }

    public static boolean b(kotlin.reflect.jvm.internal.impl.load.java.z zVar, HashSet hashSet, boolean z10) {
        if (hashSet.remove(DateTimeFieldType.year())) {
            zVar.z(v.f36863a);
            if (hashSet.remove(DateTimeFieldType.monthOfYear())) {
                if (!hashSet.remove(DateTimeFieldType.dayOfMonth())) {
                    zVar.I(Soundex.SILENT_MARKER);
                    zVar.F(DateTimeFieldType.monthOfYear(), 2, 2);
                    return true;
                }
                a(zVar);
                zVar.F(DateTimeFieldType.monthOfYear(), 2, 2);
                a(zVar);
                zVar.D(2);
                return false;
            }
            if (hashSet.remove(DateTimeFieldType.dayOfMonth())) {
                if (z10) {
                    throw new IllegalArgumentException("No valid ISO8601 format for fields: " + hashSet);
                }
                zVar.I(Soundex.SILENT_MARKER);
                zVar.I(Soundex.SILENT_MARKER);
                zVar.D(2);
                return false;
            }
        } else {
            if (!hashSet.remove(DateTimeFieldType.monthOfYear())) {
                if (hashSet.remove(DateTimeFieldType.dayOfMonth())) {
                    zVar.I(Soundex.SILENT_MARKER);
                    zVar.I(Soundex.SILENT_MARKER);
                    zVar.I(Soundex.SILENT_MARKER);
                    zVar.D(2);
                }
                return false;
            }
            zVar.I(Soundex.SILENT_MARKER);
            zVar.I(Soundex.SILENT_MARKER);
            zVar.F(DateTimeFieldType.monthOfYear(), 2, 2);
            if (hashSet.remove(DateTimeFieldType.dayOfMonth())) {
                a(zVar);
                zVar.D(2);
                return false;
            }
        }
        return true;
    }

    public static boolean c(kotlin.reflect.jvm.internal.impl.load.java.z zVar, HashSet hashSet, boolean z10) {
        if (hashSet.remove(DateTimeFieldType.weekyear())) {
            zVar.z(v.f36868d);
            if (hashSet.remove(DateTimeFieldType.weekOfWeekyear())) {
                a(zVar);
                zVar.I('W');
                zVar.F(DateTimeFieldType.weekOfWeekyear(), 2, 2);
                if (hashSet.remove(DateTimeFieldType.dayOfWeek())) {
                    a(zVar);
                    zVar.E(1);
                    return false;
                }
            } else if (hashSet.remove(DateTimeFieldType.dayOfWeek())) {
                if (z10) {
                    throw new IllegalArgumentException("No valid ISO8601 format for fields: " + hashSet);
                }
                a(zVar);
                zVar.I('W');
                zVar.I(Soundex.SILENT_MARKER);
                zVar.E(1);
                return false;
            }
        } else {
            if (!hashSet.remove(DateTimeFieldType.weekOfWeekyear())) {
                if (hashSet.remove(DateTimeFieldType.dayOfWeek())) {
                    zVar.I(Soundex.SILENT_MARKER);
                    zVar.I('W');
                    zVar.I(Soundex.SILENT_MARKER);
                    zVar.E(1);
                }
                return false;
            }
            zVar.I(Soundex.SILENT_MARKER);
            zVar.I('W');
            zVar.F(DateTimeFieldType.weekOfWeekyear(), 2, 2);
            if (hashSet.remove(DateTimeFieldType.dayOfWeek())) {
                a(zVar);
                zVar.E(1);
                return false;
            }
        }
        return true;
    }

    public static C2163b d(ArrayList arrayList, boolean z10) {
        boolean zC;
        if (arrayList.size() == 0) {
            throw new IllegalArgumentException("The fields must not be null or empty");
        }
        HashSet hashSet = new HashSet(arrayList);
        int size = hashSet.size();
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        if (hashSet.contains(DateTimeFieldType.monthOfYear())) {
            zC = b(zVar, hashSet, z10);
        } else if (hashSet.contains(DateTimeFieldType.dayOfYear())) {
            if (hashSet.remove(DateTimeFieldType.year())) {
                zVar.z(v.f36863a);
                if (hashSet.remove(DateTimeFieldType.dayOfYear())) {
                    a(zVar);
                    zVar.F(DateTimeFieldType.dayOfYear(), 3, 3);
                } else {
                    zC = true;
                }
            } else if (hashSet.remove(DateTimeFieldType.dayOfYear())) {
                zVar.I(Soundex.SILENT_MARKER);
                zVar.F(DateTimeFieldType.dayOfYear(), 3, 3);
            }
            zC = false;
        } else if (hashSet.contains(DateTimeFieldType.weekOfWeekyear())) {
            zC = c(zVar, hashSet, z10);
        } else if (hashSet.contains(DateTimeFieldType.dayOfMonth())) {
            zC = b(zVar, hashSet, z10);
        } else if (hashSet.contains(DateTimeFieldType.dayOfWeek())) {
            zC = c(zVar, hashSet, z10);
        } else {
            if (hashSet.remove(DateTimeFieldType.year())) {
                zVar.z(v.f36863a);
            } else if (hashSet.remove(DateTimeFieldType.weekyear())) {
                zVar.z(v.f36868d);
            } else {
                zC = false;
            }
            zC = true;
        }
        boolean z11 = hashSet.size() < size;
        boolean zRemove = hashSet.remove(DateTimeFieldType.hourOfDay());
        boolean zRemove2 = hashSet.remove(DateTimeFieldType.minuteOfHour());
        boolean zRemove3 = hashSet.remove(DateTimeFieldType.secondOfMinute());
        boolean zRemove4 = hashSet.remove(DateTimeFieldType.millisOfSecond());
        if (zRemove || zRemove2 || zRemove3 || zRemove4) {
            if (zRemove || zRemove2 || zRemove3 || zRemove4) {
                if (z10 && zC) {
                    throw new IllegalArgumentException("No valid ISO8601 format for fields because Date was reduced precision: " + hashSet);
                }
                if (z11) {
                    zVar.I('T');
                }
            }
            if ((!zRemove || !zRemove2 || !zRemove3) && (!zRemove || zRemove3 || zRemove4)) {
                if (z10 && z11) {
                    throw new IllegalArgumentException("No valid ISO8601 format for fields because Time was truncated: " + hashSet);
                }
                if ((zRemove || ((!zRemove2 || !zRemove3) && ((!zRemove2 || zRemove4) && !zRemove3))) && z10) {
                    throw new IllegalArgumentException("No valid ISO8601 format for fields: " + hashSet);
                }
            }
            if (zRemove) {
                zVar.F(DateTimeFieldType.hourOfDay(), 2, 2);
            } else if (zRemove2 || zRemove3 || zRemove4) {
                zVar.I(Soundex.SILENT_MARKER);
            }
            if (zRemove && zRemove2) {
                zVar.I(':');
            }
            if (zRemove2) {
                zVar.F(DateTimeFieldType.minuteOfHour(), 2, 2);
            } else if (zRemove3 || zRemove4) {
                zVar.I(Soundex.SILENT_MARKER);
            }
            if (zRemove2 && zRemove3) {
                zVar.I(':');
            }
            if (zRemove3) {
                zVar.F(DateTimeFieldType.secondOfMinute(), 2, 2);
            } else if (zRemove4) {
                zVar.I(Soundex.SILENT_MARKER);
            }
            if (zRemove4) {
                zVar.I('.');
                zVar.F(DateTimeFieldType.millisOfSecond(), 3, 3);
            }
        }
        Object objB0 = zVar.b0();
        if (((objB0 instanceof t) && (!(objB0 instanceof C2165d) || ((C2165d) objB0).f36801a != null)) || kotlin.reflect.jvm.internal.impl.load.java.z.e0(objB0)) {
            try {
                arrayList.retainAll(hashSet);
            } catch (UnsupportedOperationException unused) {
            }
            return zVar.p0();
        }
        throw new IllegalArgumentException("No valid format for fields: " + arrayList);
    }

    public static x e() {
        C c;
        List listSubList;
        if (f36891a == null) {
            k1 k1Var = new k1();
            ArrayList arrayList = (ArrayList) k1Var.c;
            if (arrayList == null) {
                k1Var.c = new ArrayList();
            } else {
                arrayList.clear();
            }
            k1Var.f7885a = false;
            k1Var.f7886b = false;
            k1Var.f7887d = new z[10];
            A a2 = new A("P");
            k1Var.a(a2, a2);
            k1Var.b(0);
            k1Var.c("Y");
            k1Var.b(1);
            k1Var.c("M");
            k1Var.b(2);
            k1Var.c("W");
            k1Var.b(3);
            k1Var.c("D");
            ArrayList arrayList2 = (ArrayList) k1Var.c;
            if (arrayList2.size() == 0) {
                A a10 = A.f36786b;
                C c10 = new C(a10, a10);
                k1Var.a(c10, c10);
            } else {
                int size = arrayList2.size();
                while (true) {
                    int i3 = size - 1;
                    if (i3 < 0) {
                        c = null;
                        listSubList = arrayList2;
                        break;
                    }
                    if (arrayList2.get(i3) instanceof C) {
                        c = (C) arrayList2.get(i3);
                        listSubList = arrayList2.subList(size, arrayList2.size());
                        break;
                    }
                    size -= 2;
                }
                if (c != null && listSubList.size() == 0) {
                    throw new IllegalStateException("Cannot have two adjacent separators");
                }
                Object[] objArrD = k1.d(listSubList);
                listSubList.clear();
                C c11 = new C((F) objArrD[0], (E) objArrD[1]);
                listSubList.add(c11);
                listSubList.add(c11);
            }
            k1Var.b(4);
            k1Var.c("H");
            k1Var.b(5);
            k1Var.c("M");
            k1Var.b(9);
            k1Var.c("S");
            x xVarF = k1.f((ArrayList) k1Var.c, k1Var.f7885a, k1Var.f7886b);
            k1Var.f7887d = (z[]) ((z[]) k1Var.f7887d).clone();
            f36891a = xVarF;
        }
        return f36891a;
    }
}
