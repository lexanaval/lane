package p000;

import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a25 {

    /* JADX INFO: renamed from: g */
    public static j05 f71g;

    /* JADX INFO: renamed from: l */
    public static pr3 f76l;

    /* JADX INFO: renamed from: m */
    public static pr3 f77m;

    /* JADX INFO: renamed from: n */
    public static pr3 f78n;

    /* JADX INFO: renamed from: o */
    public static pr3 f79o;

    /* JADX INFO: renamed from: a */
    public static final bh1 f65a = new bh1(-956717206, false, new dh1((byte) 14));

    /* JADX INFO: renamed from: b */
    public static final bh1 f66b = new bh1(55856682, false, new kh1((byte) 25));

    /* JADX INFO: renamed from: c */
    public static final bh1 f67c = new bh1(2033715425, false, new kh1((byte) 26));

    /* JADX INFO: renamed from: d */
    public static final bh1 f68d = new bh1(-1834827861, false, new nh1((byte) 10));

    /* JADX INFO: renamed from: e */
    public static final C0431ll f69e = new C0431ll((byte) 11);

    /* JADX INFO: renamed from: f */
    public static final j05 f70f = new j05((Object) null, (Object) null, (Object) null, (byte) 4);

    /* JADX INFO: renamed from: h */
    public static final db7 f72h = new db7(new gf7((byte) 2));

    /* JADX INFO: renamed from: i */
    public static final jl9 f73i = new jl9("NONE", (byte) 23);

    /* JADX INFO: renamed from: j */
    public static final jl9 f74j = new jl9("PENDING", (byte) 23);

    /* JADX INFO: renamed from: k */
    public static final char[] f75k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: A */
    public static final void m45A(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        fArr[0] = f;
        fArr[1] = f4;
        fArr[2] = 0.0f;
        fArr[3] = f7;
        fArr[4] = f2;
        fArr[5] = f5;
        fArr[6] = 0.0f;
        fArr[7] = f8;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f3;
        fArr[13] = f6;
        fArr[14] = 0.0f;
        fArr[15] = f9;
    }

    /* JADX INFO: renamed from: B */
    public static final int m46B(int i, int i2) {
        if (i == Integer.MAX_VALUE) {
            return i;
        }
        int i3 = i - i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static final void m47a(String str, final w73 w73Var, final y73 y73Var, final w73 w73Var2, final y73 y73Var2, un0 un0Var, k93 k93Var, int i, int i2) {
        String str2;
        int i3;
        un0 un0Var2;
        final String str3;
        un0 un0Var3;
        int i4;
        ef5 ef5Var;
        ef5 ef5Var2;
        Iterator it;
        Object obj;
        ef5 ef5Var3;
        un0 un0Var4;
        w73Var.getClass();
        y73Var.getClass();
        w73Var2.getClass();
        y73Var2.getClass();
        k93Var.m6067d0(91755049);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            str2 = str;
        } else {
            str2 = str;
            i3 = i | (k93Var.m6070f(str2) ? 4 : 2);
        }
        int i6 = i3 | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128) | (k93Var.m6074h(w73Var2) ? 2048 : 1024) | (k93Var.m6074h(y73Var2) ? 16384 : 8192) | 65536;
        if (k93Var.m6053T(i6 & 1, (74899 & i6) != 74898)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                if (i5 != 0) {
                    str2 = null;
                }
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    un0Var3 = (un0) x11.m11772I(fk7.m3566a(un0.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                    i4 = i6 & (-458753);
                }
            } else {
                k93Var.m6056W();
                i4 = i6 & (-458753);
                un0Var3 = un0Var;
            }
            str3 = str2;
            k93Var.m6091q();
            final ef5 ef5VarM3832u = fy5.m3832u(un0Var3.f35914e, k93Var, 0);
            boolean zM6074h = k93Var.m6074h(un0Var3) | ((i4 & 14) == 4);
            Object objM6051Q = k93Var.m6051Q();
            Object obj2 = ti1.f33974a;
            if (zM6074h || objM6051Q == obj2) {
                objM6051Q = new C0905yd(un0Var3, str3, null, (byte) 5);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7558l(un0Var3, str3, (m83) objM6051Q, k93Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj2) {
                objM6051Q2 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q2);
            }
            ef5 ef5Var4 = (ef5) objM6051Q2;
            boolean zM6068e = k93Var.m6068e(((rn0) ef5VarM3832u.getValue()).f30778b);
            Object objM6051Q3 = k93Var.m6051Q();
            Collection collectionM12033M0 = wn2.f38991i;
            if (zM6068e || objM6051Q3 == obj2) {
                objM6051Q3 = i15.m4847q(collectionM12033M0);
                k93Var.m6083l0(objM6051Q3);
            }
            final ef5 ef5Var5 = (ef5) objM6051Q3;
            boolean zM6074h2 = k93Var.m6074h(un0Var3);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q4 == obj2) {
                objM6051Q4 = new lm0(un0Var3, ef5Var4, (byte) 0);
                k93Var.m6083l0(objM6051Q4);
            }
            fy5.m3817f(un0Var3, null, (y73) objM6051Q4, k93Var, 8);
            if (((rn0) ef5VarM3832u.getValue()).f30792p != null) {
                ef5Var = ef5Var4;
            } else {
                List list = (List) ef5Var5.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    lo0 lo0Var = (lo0) next;
                    List list2 = ((rn0) ef5VarM3832u.getValue()).f30781e;
                    if (list2 != null && list2.isEmpty()) {
                        ef5Var2 = ef5Var4;
                        it = it2;
                        break;
                        break;
                    }
                    Iterator it3 = list2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            ef5Var2 = ef5Var4;
                            it = it2;
                            break;
                        }
                        lo0 lo0Var2 = (lo0) it3.next();
                        ef5Var2 = ef5Var4;
                        it = it2;
                        if (z14.m12812k(lo0Var2.f20106a, lo0Var.f20106a) && z14.m12812k(lo0Var2.f20109d.f30860n, lo0Var.f20109d.f30860n)) {
                            arrayList.add(next);
                            break;
                        } else {
                            ef5Var4 = ef5Var2;
                            it2 = it;
                        }
                    }
                    ef5Var4 = ef5Var2;
                    it2 = it;
                }
                ef5Var = ef5Var4;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj3 = arrayList.get(i7);
                    i7++;
                    if (((lo0) obj3).f20109d.f30860n != null) {
                        arrayList2.add(obj3);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj4 = arrayList2.get(i8);
                    i8++;
                    if (hashSet.add(((lo0) obj4).f20109d.f30860n)) {
                        arrayList3.add(obj4);
                    }
                }
                collectionM12033M0 = xb1.m12033M0(arrayList3, 2);
            }
            if (!((Boolean) ef5Var.getValue()).booleanValue() || (collectionM12033M0.isEmpty() && ((rn0) ef5VarM3832u.getValue()).f30792p == null)) {
                k93Var.m6065c0(1876671892);
                k93Var.m6090p(false);
                obj = null;
            } else {
                k93Var.m6065c0(1876587015);
                C0059bi c0059biM4788v0 = hz0.m4788v0(k93Var);
                c0059biM4788v0.getClass();
                if (!c0059biM4788v0.equals(un0Var3.f35912c)) {
                    sq0 sq0Var = un0Var3.f35911b;
                    if (sq0Var != null) {
                        ((C0798vh) sq0Var).m11027c();
                    }
                    un0Var3.f35911b = null;
                    un0Var3.f35912c = null;
                }
                sq0 sq0Var2 = un0Var3.f35911b;
                if (sq0Var2 == null) {
                    sq0Var2 = (sq0) c0059biM4788v0.mo37c(r00.m9066R(un0Var3));
                    un0Var3.f35911b = sq0Var2;
                    un0Var3.f35912c = c0059biM4788v0;
                }
                obj = sq0Var2;
                k93Var.m6090p(false);
            }
            Boolean bool = (Boolean) ef5Var.getValue();
            bool.getClass();
            boolean zM6074h3 = k93Var.m6074h(obj) | k93Var.m6074h(collectionM12033M0) | k93Var.m6074h(un0Var3);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q5 == obj2) {
                ef5Var3 = ef5Var;
                un0Var4 = un0Var3;
                Object c0314ie = new C0314ie((byte) 6, (nn1) null, ef5Var3, obj, collectionM12033M0, un0Var4);
                k93Var.m6083l0(c0314ie);
                objM6051Q5 = c0314ie;
            } else {
                un0Var4 = un0Var3;
                ef5Var3 = ef5Var;
            }
            ni0.m7560m(obj, collectionM12033M0, bool, (m83) objM6051Q5, k93Var);
            fb7 fb7VarMo1659a = tq0.f34520a.mo1659a(obj);
            final ef5 ef5Var6 = ef5Var3;
            final un0 un0Var5 = un0Var4;
            yb4.m12572b(fb7VarMo1659a, e72.m2831y(-1087768855, new m83() { // from class: mm0
                /* JADX WARN: Code duplicated, block: B:65:0x0204  */
                /* JADX WARN: Code duplicated, block: B:69:0x022d  */
                /* JADX WARN: Code duplicated, block: B:74:0x025c  */
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj5, Object obj6) {
                    C0769up c0769up;
                    boolean zM6074h4;
                    Object objM6051Q6;
                    boolean zM6074h5;
                    Object objM6051Q7;
                    y73 y73Var3;
                    boolean zM6070f;
                    Object c0533oc;
                    cm0 cm0Var;
                    boolean z;
                    k93 k93Var2 = (k93) obj5;
                    int iIntValue = ((Integer) obj6).intValue();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                        ef5 ef5Var7 = ef5VarM3832u;
                        String str4 = ((rn0) ef5Var7.getValue()).f30777a;
                        String str5 = str3;
                        rn0 rn0Var = z14.m12812k(str4, str5) ? (rn0) ef5Var7.getValue() : new rn0(0L, 65534, str5);
                        un0 un0Var6 = un0Var5;
                        boolean zM6074h6 = k93Var2.m6074h(un0Var6);
                        Object objM6051Q8 = k93Var2.m6051Q();
                        C0769up c0769up2 = ti1.f33974a;
                        if (zM6074h6 || objM6051Q8 == c0769up2) {
                            C0557p c0557p = new C0557p(1, un0Var6, un0.class, "openDrop", "openDrop(Lcom/skiy/lane/data/model/BadgeDrop;)V", 0, (byte) 15);
                            k93Var2.m6083l0(c0557p);
                            objM6051Q8 = c0557p;
                        }
                        y73 y73Var4 = (y73) ((x83) objM6051Q8);
                        boolean zM6074h7 = k93Var2.m6074h(un0Var6);
                        Object objM6051Q9 = k93Var2.m6051Q();
                        if (zM6074h7 || objM6051Q9 == c0769up2) {
                            objM6051Q9 = new C0557p(1, un0Var6, un0.class, "updateQuery", "updateQuery(Ljava/lang/String;)V", 0, (byte) 16);
                            k93Var2.m6083l0(objM6051Q9);
                        }
                        y73 y73Var5 = (y73) ((x83) objM6051Q9);
                        boolean zM6074h8 = k93Var2.m6074h(un0Var6);
                        Object objM6051Q10 = k93Var2.m6051Q();
                        if (zM6074h8 || objM6051Q10 == c0769up2) {
                            C0557p c0557p2 = new C0557p(1, un0Var6, un0.class, "setSignal", "setSignal(Lcom/skiy/lane/data/model/BadgeSignal;)V", 0, (byte) 17);
                            k93Var2.m6083l0(c0557p2);
                            objM6051Q10 = c0557p2;
                        }
                        y73 y73Var6 = (y73) ((x83) objM6051Q10);
                        boolean zM6074h9 = k93Var2.m6074h(un0Var6);
                        Object objM6051Q11 = k93Var2.m6051Q();
                        if (zM6074h9 || objM6051Q11 == c0769up2) {
                            C0557p c0557p3 = new C0557p(1, un0Var6, un0.class, "setSort", "setSort(Lcom/skiy/lane/ui/screens/badgecatalog/BadgeCatalogSort;)V", 0, (byte) 18);
                            k93Var2.m6083l0(c0557p3);
                            objM6051Q11 = c0557p3;
                        }
                        y73 y73Var7 = (y73) ((x83) objM6051Q11);
                        boolean zM6074h10 = k93Var2.m6074h(un0Var6);
                        Object objM6051Q12 = k93Var2.m6051Q();
                        if (zM6074h10 || objM6051Q12 == c0769up2) {
                            e60 e60Var = new e60(0, un0Var6, un0.class, "loadMore", "loadMore()V", 0, (byte) 2);
                            k93Var2.m6083l0(e60Var);
                            objM6051Q12 = e60Var;
                        }
                        w73 w73Var3 = (w73) ((x83) objM6051Q12);
                        boolean zM6074h11 = k93Var2.m6074h(un0Var6);
                        Object objM6051Q13 = k93Var2.m6051Q();
                        if (zM6074h11 || objM6051Q13 == c0769up2) {
                            e60 e60Var2 = new e60(0, un0Var6, un0.class, "retry", "retry()V", 0, (byte) 3);
                            k93Var2.m6083l0(e60Var2);
                            objM6051Q13 = e60Var2;
                        }
                        w73 w73Var4 = (w73) ((x83) objM6051Q13);
                        ef5 ef5Var8 = ef5Var5;
                        boolean zM6070f2 = k93Var2.m6070f(ef5Var8) | k93Var2.m6074h(un0Var6);
                        Object objM6051Q14 = k93Var2.m6051Q();
                        if (zM6070f2 || objM6051Q14 == c0769up2) {
                            objM6051Q14 = new lm0(un0Var6, ef5Var8, (byte) 1);
                            k93Var2.m6083l0(objM6051Q14);
                        }
                        y73 y73Var8 = (y73) objM6051Q14;
                        boolean zM6074h12 = k93Var2.m6074h(un0Var6);
                        Object objM6051Q15 = k93Var2.m6051Q();
                        if (zM6074h12 || objM6051Q15 == c0769up2) {
                            C0557p c0557p4 = new C0557p(1, un0Var6, un0.class, "setVisibleCollections", "setVisibleCollections(Ljava/util/List;)V", 0, (byte) 19);
                            k93Var2.m6083l0(c0557p4);
                            objM6051Q15 = c0557p4;
                        }
                        y73 y73Var9 = (y73) ((x83) objM6051Q15);
                        ef5 ef5Var9 = ef5Var6;
                        gn0.m4165a(rn0Var, w73Var, y73Var, y73Var4, y73Var5, y73Var6, y73Var7, w73Var3, w73Var4, y73Var8, null, w73Var2, y73Var9, ((Boolean) ef5Var9.getValue()).booleanValue() && rn0Var.f30792p == null, k93Var2, rn0.f30776q);
                        if (((Boolean) ef5Var9.getValue()).booleanValue()) {
                            k93Var2.m6065c0(-1668786340);
                            cm0 cm0Var2 = rn0Var.f30792p;
                            if (cm0Var2 == null) {
                                k93Var2.m6065c0(-192768987);
                                k93Var2.m6090p(false);
                                z = false;
                            } else {
                                k93Var2.m6065c0(-192768986);
                                String str6 = (String) rn0Var.f30790n.get(cm0Var2.f4636a.f20109d.f30860n);
                                boolean zM6074h13 = k93Var2.m6074h(un0Var6);
                                Object objM6051Q16 = k93Var2.m6051Q();
                                if (zM6074h13) {
                                    c0769up = c0769up2;
                                } else {
                                    c0769up = c0769up2;
                                    if (objM6051Q16 == c0769up) {
                                    }
                                    w83 w83Var = (x83) objM6051Q16;
                                    zM6074h4 = k93Var2.m6074h(un0Var6);
                                    objM6051Q6 = k93Var2.m6051Q();
                                    if (zM6074h4 || objM6051Q6 == c0769up) {
                                        objM6051Q6 = new e60(0, un0Var6, un0.class, "retryDrop", "retryDrop()V", 0, (byte) 5);
                                        k93Var2.m6083l0(objM6051Q6);
                                    }
                                    w73 w73Var5 = (w73) w83Var;
                                    w73 w73Var6 = (w73) ((x83) objM6051Q6);
                                    zM6074h5 = k93Var2.m6074h(un0Var6) | k93Var2.m6074h(cm0Var2);
                                    objM6051Q7 = k93Var2.m6051Q();
                                    if (zM6074h5 || objM6051Q7 == c0769up) {
                                        objM6051Q7 = new C0058bh(un0Var6, cm0Var2, (byte) 18);
                                        k93Var2.m6083l0(objM6051Q7);
                                    }
                                    w73 w73Var7 = (w73) objM6051Q7;
                                    boolean zM6074h14 = k93Var2.m6074h(cm0Var2) | k93Var2.m6074h(un0Var6);
                                    y73Var3 = y73Var2;
                                    zM6070f = zM6074h14 | k93Var2.m6070f(y73Var3) | k93Var2.m6070f(str6);
                                    Object objM6051Q17 = k93Var2.m6051Q();
                                    if (!zM6070f || objM6051Q17 == c0769up) {
                                        cm0Var = cm0Var2;
                                        c0533oc = new C0533oc(cm0Var, un0Var6, y73Var3, str6, (byte) 10);
                                        k93Var2.m6083l0(c0533oc);
                                    } else {
                                        c0533oc = objM6051Q17;
                                        cm0Var = cm0Var2;
                                    }
                                    z = false;
                                    bm0.m1217c(cm0Var, str6, w73Var5, w73Var6, w73Var7, (w73) c0533oc, k93Var2, cm0.f4635i);
                                    k93Var2.m6090p(false);
                                }
                                e60 e60Var3 = new e60(0, un0Var6, un0.class, "closeDrop", "closeDrop()V", 0, (byte) 4);
                                k93Var2.m6083l0(e60Var3);
                                objM6051Q16 = e60Var3;
                                w83 w83Var2 = (x83) objM6051Q16;
                                zM6074h4 = k93Var2.m6074h(un0Var6);
                                objM6051Q6 = k93Var2.m6051Q();
                                if (zM6074h4) {
                                    objM6051Q6 = new e60(0, un0Var6, un0.class, "retryDrop", "retryDrop()V", 0, (byte) 5);
                                    k93Var2.m6083l0(objM6051Q6);
                                } else {
                                    objM6051Q6 = new e60(0, un0Var6, un0.class, "retryDrop", "retryDrop()V", 0, (byte) 5);
                                    k93Var2.m6083l0(objM6051Q6);
                                }
                                w73 w73Var8 = (w73) w83Var2;
                                w73 w73Var9 = (w73) ((x83) objM6051Q6);
                                zM6074h5 = k93Var2.m6074h(un0Var6) | k93Var2.m6074h(cm0Var2);
                                objM6051Q7 = k93Var2.m6051Q();
                                if (zM6074h5) {
                                    objM6051Q7 = new C0058bh(un0Var6, cm0Var2, (byte) 18);
                                    k93Var2.m6083l0(objM6051Q7);
                                } else {
                                    objM6051Q7 = new C0058bh(un0Var6, cm0Var2, (byte) 18);
                                    k93Var2.m6083l0(objM6051Q7);
                                }
                                w73 w73Var10 = (w73) objM6051Q7;
                                boolean zM6074h15 = k93Var2.m6074h(cm0Var2) | k93Var2.m6074h(un0Var6);
                                y73Var3 = y73Var2;
                                zM6070f = zM6074h15 | k93Var2.m6070f(y73Var3) | k93Var2.m6070f(str6);
                                Object objM6051Q18 = k93Var2.m6051Q();
                                if (zM6070f) {
                                    cm0Var = cm0Var2;
                                    c0533oc = new C0533oc(cm0Var, un0Var6, y73Var3, str6, (byte) 10);
                                    k93Var2.m6083l0(c0533oc);
                                } else {
                                    cm0Var = cm0Var2;
                                    c0533oc = new C0533oc(cm0Var, un0Var6, y73Var3, str6, (byte) 10);
                                    k93Var2.m6083l0(c0533oc);
                                }
                                z = false;
                                bm0.m1217c(cm0Var, str6, w73Var8, w73Var9, w73Var10, (w73) c0533oc, k93Var2, cm0.f4635i);
                                k93Var2.m6090p(false);
                            }
                            k93Var2.m6090p(z);
                        } else {
                            k93Var2.m6065c0(-192043431);
                            k93Var2.m6090p(false);
                        }
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 48);
            un0Var2 = un0Var4;
        } else {
            k93Var.m6056W();
            un0Var2 = un0Var;
            str3 = str2;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new zl0(str3, w73Var, y73Var, w73Var2, y73Var2, un0Var2, i, i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m48b(rr0 rr0Var, w73 w73Var, y73 y73Var, bs0 bs0Var, k93 k93Var, int i) {
        bs0 bs0Var2;
        int i2;
        bs0 bs0Var3;
        rr0Var.getClass();
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(44127551);
        int i3 = i | (k93Var.m6070f(rr0Var) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128) | 1024;
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            k93Var.m6058Y();
            int i4 = i & 1;
            Object obj = ti1.f33974a;
            if (i4 == 0 || k93Var.m6036B()) {
                boolean z = (i3 & 14) == 4;
                Object objM6051Q = k93Var.m6051Q();
                if (z || objM6051Q == obj) {
                    objM6051Q = new C0083c6(rr0Var, (byte) 13);
                    k93Var.m6083l0(objM6051Q);
                }
                w73 w73Var2 = (w73) objM6051Q;
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-7169);
                    bs0Var3 = (bs0) x11.m11772I(fk7.m3566a(bs0.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), w73Var2);
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-7169);
                bs0Var3 = bs0Var;
            }
            k93Var.m6091q();
            zr0 zr0Var = bs0Var3.f3191b;
            as0 as0Var = (as0) fy5.m3832u(zr0Var.f43796e, k93Var, 0).getValue();
            boolean zM6074h = k93Var.m6074h(zr0Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                Object c0557p = new C0557p(1, zr0Var, zr0.class, "setQuery", "setQuery(Ljava/lang/String;)V", 0, (byte) 20);
                k93Var.m6083l0(c0557p);
                objM6051Q2 = c0557p;
            }
            w83 w83Var = (x83) objM6051Q2;
            boolean zM6074h2 = k93Var.m6074h(zr0Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q3 == obj) {
                Object e60Var = new e60(0, zr0Var, zr0.class, "retry", "retry()V", 0, (byte) 6);
                k93Var.m6083l0(e60Var);
                objM6051Q3 = e60Var;
            }
            w83 w83Var2 = (x83) objM6051Q3;
            boolean zM6074h3 = k93Var.m6074h(zr0Var);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q4 == obj) {
                objM6051Q4 = new e60(0, zr0Var, zr0.class, "loadMore", "loadMore()V", 0, (byte) 7);
                k93Var.m6083l0(objM6051Q4);
            }
            xr0.m12307c(rr0Var, as0Var, w73Var, (y73) w83Var, (w73) ((x83) objM6051Q4), (w73) w83Var2, y73Var, null, k93Var, (i2 & 14) | 64 | ((i2 << 3) & 896) | ((i2 << 12) & 3670016));
            bs0Var2 = bs0Var3;
        } else {
            k93Var.m6056W();
            bs0Var2 = bs0Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20((Object) rr0Var, w73Var, (Object) y73Var, (Object) bs0Var2, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final nt1 m49c(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return new nt1(new float[]{f, f2, f3, f4, f5, f6, f7, f8});
    }

    /* JADX INFO: renamed from: d */
    public static final void m50d(String str, y73 y73Var, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        ob5 ob5Var2;
        k93 k93Var2 = k93Var;
        str.getClass();
        y73Var.getClass();
        w73Var.getClass();
        k93Var2.m6067d0(319576226);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6074h(y73Var) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128) | 3072;
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new qz2();
                k93Var2.m6083l0(objM6051Q);
            }
            qz2 qz2Var = (qz2) objM6051Q;
            kz2 kz2Var = (kz2) k93Var2.m6078j(oj1.f25526i);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new C0461me(qz2Var, null, (byte) 3);
                k93Var2.m6083l0(objM6051Q2);
            }
            ni0.m7556k((m83) objM6051Q2, k93Var2, dc9.f5870a);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 48.0f), jo7.m5801h(4279505940L), ot7.m8136b(24.0f));
            long j = bc1.f2451e;
            ob5 ob5VarM7533T = ni0.m7533T(kg3.m6292o(ob5VarM11969p, 1.0f, bc1.m1005c(0.075f, j), ot7.m8136b(24.0f)), 14.0f, 0.0f, 0.0f, 0.0f, 14);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            lq3.m6935a(y95.m12505A(), null, ob8.m7970n(lb5Var, 20.0f), jo7.m5801h(4287203721L), k93Var2, 3504, 0);
            ob5 ob5VarM6236p = kf2.m6236p(ni0.m7533T(new if4(1.0f, true), 10.0f, 0.0f, 0.0f, 0.0f, 14), qz2Var);
            lx8 lx8Var = new lx8(j, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0, 0, 0L, null, 16777180);
            te8 te8Var = new te8(j);
            u74 u74Var = new u74(0, 0, 3, 119);
            boolean zM6074h = k93Var2.m6074h(kz2Var);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (zM6074h || objM6051Q3 == c0769up) {
                objM6051Q3 = new u20(kz2Var, (byte) 5);
                k93Var2.m6083l0(objM6051Q3);
            }
            gw0.m4313b(str, y73Var, ob5VarM6236p, false, lx8Var, u74Var, new s74(null, null, (y73) objM6051Q3, 47), true, 0, 0, null, null, null, te8Var, e72.m2831y(-158638333, new C0793vc(str, (byte) 12), k93Var2), k93Var, (i2 & 14) | 102236160 | (i2 & 112), 221184, 15896);
            k93Var2 = k93Var;
            z14.m12806d(w73Var, ob8.m7970n(lb5Var, 44.0f), false, null, null, fy5.f10218c, k93Var2, ((i2 >> 6) & 14) | 1572912, 60);
            k93Var2.m6090p(true);
            ob5Var2 = lb5Var;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0348jd(str, y73Var, w73Var, ob5Var2, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final mg8 m51e(Object obj) {
        if (obj == null) {
            obj = vv6.f37618A;
        }
        return new mg8(obj);
    }

    /* JADX INFO: renamed from: f */
    public static final void m52f(bp4 bp4Var, a23 a23Var) {
        if (a23Var instanceof nv0) {
            bp4Var.add(((nv0) a23Var).f24429a);
            return;
        }
        int i = 0;
        if (a23Var instanceof rj1) {
            ArrayList arrayList = ((rj1) a23Var).f30629a;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                m52f(bp4Var, (pm5) obj);
            }
            return;
        }
        if (a23Var instanceof jl1) {
            return;
        }
        if (a23Var instanceof da8) {
            m52f(bp4Var, ((da8) a23Var).f5784a);
            return;
        }
        if (!(a23Var instanceof C0944zf)) {
            if (a23Var instanceof wu5) {
                m52f(bp4Var, ((wu5) a23Var).f39313b);
                return;
            } else {
                fr2.m3615n();
                return;
            }
        }
        C0944zf c0944zf = (C0944zf) a23Var;
        m52f(bp4Var, c0944zf.f43266a);
        ArrayList arrayList2 = c0944zf.f43267b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            m52f(bp4Var, (a23) obj2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final ob5 m53g(ob5 ob5Var, d01 d01Var) {
        return ob5Var.mo6714D(new b01(d01Var));
    }

    /* JADX INFO: renamed from: h */
    public static String m54h(String str, int i, int i2, String str2, int i3) throws EOFException {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || nl8.m7642d0(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z || (z2 && !m65s(iCharCount, str, length)))) || (iCodePointAt == 43 && z3)))) {
                s01 s01Var = new s01();
                s01Var.m9470d0(i4, str, iCharCount);
                s01 s01Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == i5 && str2 == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") {
                            s01Var.m9471e0("+");
                        } else if (iCodePointAt2 == 43 && z3) {
                            s01Var.m9471e0(z ? "+" : "%2B");
                        } else if (iCodePointAt2 < i5 || iCodePointAt2 == 127 || ((iCodePointAt2 >= 128 && !z4) || nl8.m7642d0(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z || (z2 && !m65s(iCharCount, str, length)))))) {
                            if (s01Var2 == null) {
                                s01Var2 = new s01();
                            }
                            s01Var2.m9473f0(iCodePointAt2);
                            while (!s01Var2.m9479r()) {
                                byte b = s01Var2.readByte();
                                s01Var.m9466Z(37);
                                char[] cArr = f75k;
                                s01Var.m9466Z(cArr[((b & 255) >> 4) & 15]);
                                s01Var.m9466Z(cArr[b & 15]);
                            }
                        } else {
                            s01Var.m9473f0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 32;
                }
                return s01Var.m9460J();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    /* JADX INFO: renamed from: i */
    public static int m55i(String str) {
        int length = str.length();
        int lowerCase = 0;
        for (int i = 0; i < length; i++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i));
        }
        return lowerCase;
    }

    /* JADX INFO: renamed from: j */
    public static Handler m56j(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return gn1.m4179c(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e) {
            e = e;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e2) {
            e = e2;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e3) {
            e = e3;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final pr3 m57k() {
        pr3 pr3Var = f76l;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Filled.Add", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(19.0f, 13.0f);
        vk1Var.m11048B(-6.0f);
        vk1Var.m11061O(6.0f);
        vk1Var.m11048B(-2.0f);
        vk1Var.m11061O(-6.0f);
        vk1Var.m11047A(5.0f);
        vk1Var.m11061O(-2.0f);
        vk1Var.m11048B(6.0f);
        vk1Var.m11060N(5.0f);
        vk1Var.m11048B(2.0f);
        vk1Var.m11061O(6.0f);
        vk1Var.m11048B(6.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f76l = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: l */
    public static final pr3 m58l() {
        pr3 pr3Var = f79o;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(14.06f, 9.02f);
        vk1Var.m11050D(0.92f, 0.92f);
        vk1Var.m11049C(5.92f, 19.0f);
        vk1Var.m11049C(5.0f, 19.0f);
        vk1Var.m11061O(-0.92f);
        vk1Var.m11050D(9.06f, -9.06f);
        vk1Var.m11052F(17.66f, 3.0f);
        vk1Var.m11066y(-0.25f, 0.0f, -0.51f, 0.1f, -0.7f, 0.29f);
        vk1Var.m11050D(-1.83f, 1.83f);
        vk1Var.m11050D(3.75f, 3.75f);
        vk1Var.m11050D(1.83f, -1.83f);
        vk1Var.m11066y(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        vk1Var.m11050D(-2.34f, -2.34f);
        vk1Var.m11066y(-0.2f, -0.2f, -0.45f, -0.29f, -0.71f, -0.29f);
        vk1Var.m11064w();
        vk1Var.m11052F(14.06f, 6.19f);
        vk1Var.m11049C(3.0f, 17.25f);
        vk1Var.m11049C(3.0f, 21.0f);
        vk1Var.m11048B(3.75f);
        vk1Var.m11049C(17.81f, 9.94f);
        vk1Var.m11050D(-3.75f, -3.75f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f79o = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: m */
    public static final Class m59m(p91 p91Var) {
        p91Var.getClass();
        Class clsMo2152b = p91Var.mo2152b();
        clsMo2152b.getClass();
        return clsMo2152b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: n */
    public static final Class m60n(p91 p91Var) {
        p91Var.getClass();
        Class clsMo2152b = p91Var.mo2152b();
        if (clsMo2152b.isPrimitive()) {
            String name = clsMo2152b.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsMo2152b;
    }

    /* JADX INFO: renamed from: o */
    public static final Object m61o(o15 o15Var) {
        Object objMo31y = o15Var.mo31y();
        ge4 ge4Var = objMo31y instanceof ge4 ? (ge4) objMo31y : null;
        if (ge4Var != null) {
            return ge4Var.f10965w;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static final void m62p(qb5 qb5Var) {
        if (!((nb5) qb5Var).f23501i.f23514v || qb5Var.mo8691i() == null) {
            return;
        }
        px7.m8567c();
    }

    /* JADX INFO: renamed from: q */
    public static ob5 m63q(ob5 ob5Var, ee5 ee5Var) {
        return ob5Var.mo6714D(new uk3(ee5Var));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048 A[LOOP:1: B:19:0x0046->B:20:0x0048, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:2: B:24:0x0062->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[LOOP:3: B:43:0x00a2->B:61:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: r */
    public static final boolean m64r(List list, long j, boolean z, eb2 eb2Var, boolean z2) {
        ArrayList arrayList;
        HashSet hashSet;
        int size;
        int i;
        List list2;
        Iterator it;
        Iterator it2;
        list.getClass();
        if (eb2Var != null && j > 0 && !list.isEmpty()) {
            if (list.isEmpty()) {
                arrayList = eb2Var.f7413c;
                hashSet = new HashSet();
                size = arrayList.size();
                i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    hashSet.add(lq4.m6950j((j39) obj));
                }
                if (!list.isEmpty()) {
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (!hashSet.contains(lq4.m6950j((j39) it2.next()))) {
                        }
                    }
                    if (z) {
                        if (z2) {
                            list2 = eb2Var.f7412b;
                            if (list2 == null) {
                            }
                            it = list2.iterator();
                            while (it.hasNext()) {
                                if (!hashSet.contains(lq4.m6950j((j39) it.next()))) {
                                }
                            }
                            return true;
                        }
                    } else if (list.size() == j) {
                        return true;
                    }
                } else if (z) {
                    if (list.size() == j) {
                        return true;
                    }
                } else if (z2) {
                    list2 = eb2Var.f7412b;
                    if (list2 == null) {
                    }
                    it = list2.iterator();
                    while (it.hasNext()) {
                        if (!hashSet.contains(lq4.m6950j((j39) it.next()))) {
                        }
                    }
                    return true;
                }
            } else {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    j39 j39Var = (j39) it3.next();
                    if (nl8.m7654p0(j39Var.f15651a) || nl8.m7654p0(j39Var.f15652b)) {
                    }
                }
                arrayList = eb2Var.f7413c;
                hashSet = new HashSet();
                size = arrayList.size();
                i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    hashSet.add(lq4.m6950j((j39) obj2));
                }
                if (!list.isEmpty()) {
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (!hashSet.contains(lq4.m6950j((j39) it2.next()))) {
                        }
                    }
                    if (z) {
                        if (list.size() == j) {
                            return true;
                        }
                    } else if (z2 && eb2Var.f7411a.f16359i == j && eb2Var.f7415e) {
                        list2 = eb2Var.f7412b;
                        if (list2 == null && list2.isEmpty()) {
                            return true;
                        }
                        it = list2.iterator();
                        while (it.hasNext()) {
                            if (!hashSet.contains(lq4.m6950j((j39) it.next()))) {
                            }
                        }
                        return true;
                    }
                } else if (z) {
                    if (list.size() == j) {
                        return true;
                    }
                } else if (z2) {
                    list2 = eb2Var.f7412b;
                    if (list2 == null) {
                    }
                    it = list2.iterator();
                    while (it.hasNext()) {
                        if (!hashSet.contains(lq4.m6950j((j39) it.next()))) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m65s(int i, String str, int i2) {
        str.getClass();
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && ux9.m10829l(str.charAt(i + 1)) != -1 && ux9.m10829l(str.charAt(i3)) != -1;
    }

    /* JADX INFO: renamed from: t */
    public static String m66t(String str, int i, int i2, int i3) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                s01 s01Var = new s01();
                s01Var.m9470d0(i, str, iCharCount);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iM10829l = ux9.m10829l(str.charAt(iCharCount + 1));
                        int iM10829l2 = ux9.m10829l(str.charAt(i4));
                        if (iM10829l == -1 || iM10829l2 == -1) {
                            s01Var.m9473f0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            s01Var.m9466Z((iM10829l << 4) + iM10829l2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        s01Var.m9466Z(32);
                        iCharCount++;
                    } else {
                        s01Var.m9473f0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return s01Var.m9460J();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    /* JADX INFO: renamed from: u */
    public static final int m67u(int i, String str) {
        return (str.charAt(i) << 7) + str.charAt(i + 1);
    }

    /* JADX INFO: renamed from: v */
    public static final void m68v(t61 t61Var, nn1 nn1Var, boolean z) {
        Object objM10087u = t61Var.m10087u();
        Throwable thMo6671f = t61Var.mo6671f(objM10087u);
        Object oq7Var = thMo6671f != null ? new oq7(thMo6671f) : t61Var.mo6672g(objM10087u);
        if (!z) {
            nn1Var.mo913k(oq7Var);
            return;
        }
        nn1Var.getClass();
        j92 j92Var = (j92) nn1Var;
        pn1 pn1Var = j92Var.f15915m;
        Object obj = j92Var.f15917o;
        qo1 qo1VarMo914q = pn1Var.mo914q();
        Object objM11781R = x11.m11781R(qo1VarMo914q, obj);
        wb9 wb9VarM11846O = objM11781R != x11.f39568q ? C0860x5.m11846O(pn1Var, qo1VarMo914q, objM11781R) : null;
        try {
            pn1Var.mo913k(oq7Var);
            if (wb9VarM11846O == null || wb9VarM11846O.m11454u0()) {
            }
        } finally {
            if (wb9VarM11846O == null || wb9VarM11846O.m11454u0()) {
                x11.m11773J(qo1VarMo914q, objM11781R);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static Object m69w(m83 m83Var) {
        return zl5.m13016P(tn2.f34412i, m83Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x */
    public static final Object m70x(File file, y73 y73Var, pn1 pn1Var) throws IOException {
        ju2 ju2Var;
        if (pn1Var instanceof ju2) {
            ju2Var = (ju2) pn1Var;
            int i = ju2Var.f16789n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ju2Var.f16789n = i - Integer.MIN_VALUE;
            } else {
                ju2Var = new ju2(pn1Var);
            }
        } else {
            ju2Var = new ju2(pn1Var);
        }
        Object obj = ju2Var.f16788m;
        int i2 = ju2Var.f16789n;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                File file2 = ju2Var.f16787l;
                yy4.m12769w(obj);
                return obj;
            }
            yy4.m12769w(obj);
            ju2Var.f16787l = file;
            ju2Var.f16789n = 1;
            Object objMo37c = y73Var.mo37c(ju2Var);
            Object obj2 = ap1.f1423i;
            return objMo37c == obj2 ? obj2 : objMo37c;
        } catch (IOException e) {
            if (e instanceof fp1) {
                throw e;
            }
            file.getClass();
            if (!file.exists()) {
                throw j15.m5450f(file, e);
            }
            if (file.isFile()) {
                if (file.canRead()) {
                    if (file.canWrite()) {
                        throw j15.m5450f(file, e);
                    }
                    throw j15.m5450f(file, e);
                }
                if (file.canWrite()) {
                    throw j15.m5450f(file, e);
                }
                throw j15.m5450f(file, e);
            }
            if (file.canRead()) {
                if (file.canWrite()) {
                    throw j15.m5450f(file, e);
                }
                throw j15.m5450f(file, e);
            }
            if (file.canWrite()) {
                throw j15.m5450f(file, e);
            }
            throw j15.m5450f(file, e);
        }
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m71y(uk5 uk5Var) {
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return true;
        }
        pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
        return pk5Var != null && pk5Var.f27406i == 401;
    }

    /* JADX INFO: renamed from: z */
    public static final void m72z(Matrix matrix, float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[12];
        float f11 = fArr[13];
        float f12 = fArr[15];
        fArr[0] = f;
        fArr[1] = f5;
        fArr[2] = f10;
        fArr[3] = f2;
        fArr[4] = f6;
        fArr[5] = f11;
        fArr[6] = f4;
        fArr[7] = f8;
        fArr[8] = f12;
        matrix.setValues(fArr);
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        fArr[4] = f5;
        fArr[5] = f6;
        fArr[6] = f7;
        fArr[7] = f8;
        fArr[8] = f9;
    }
}
