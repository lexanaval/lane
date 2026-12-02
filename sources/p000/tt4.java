package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.android.gms.common.api.Status;
import com.skiy.lane.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tt4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f34648a;

    /* JADX INFO: renamed from: b */
    public static pr3 f34649b;

    /* JADX INFO: renamed from: c */
    public static pr3 f34650c;

    /* JADX INFO: renamed from: A */
    public static final void m10366A(k93 k93Var, Integer num) {
        qh1 qh1Var = fv7.f10076G;
        if (k93Var.f17469S) {
            k93Var.m6062b(qh1Var, num);
        }
    }

    /* JADX INFO: renamed from: B */
    public static final void m10367B(f38 f38Var) {
        C0823w5.m11355R(f38Var).m10211I();
    }

    /* JADX INFO: renamed from: C */
    public static final ox5 m10368C(int i, List list, boolean z) {
        Integer numValueOf;
        list.getClass();
        ix3 ix3Var = null;
        if (i < 0 || i >= list.size()) {
            return new ox5(null, null);
        }
        int i2 = i - 1;
        j39 j39Var = (j39) xb1.m12061l0(i2, list);
        ix3 ix3Var2 = j39Var != null ? new ix3(i2, j39Var) : null;
        if (i < list.size() - 1) {
            numValueOf = Integer.valueOf(i + 1);
        } else {
            numValueOf = z ? 0 : null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == i) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                ix3Var = new ix3(iIntValue, list.get(iIntValue));
            }
        }
        return new ox5(ix3Var2, ix3Var);
    }

    /* JADX INFO: renamed from: D */
    public static final void m10369D(k93 k93Var) {
        k93Var.m6062b(new me8((byte) 13), dc9.f5870a);
    }

    /* JADX INFO: renamed from: E */
    public static final jc6 m10370E(ix3 ix3Var, LinkedHashMap linkedHashMap) {
        Object obj = ix3Var.f15338b;
        j39 j39Var = (j39) obj;
        ox5 ox5Var = new ox5(j39Var.f15652b, j39Var.f15651a);
        Object obj2 = linkedHashMap.get(m10398x(j39Var));
        if (obj2 == null) {
            fr2.m3618q("Required value was null.");
            return null;
        }
        lx5 lx5Var = ((ag6) obj2).f742a;
        int i = ix3Var.f15337a;
        Object obj3 = linkedHashMap.get(m10398x((j39) obj));
        if (obj3 != null) {
            return new jc6(ox5Var, lx5Var, i, ((ag6) obj3).f743b);
        }
        fr2.m3618q("Required value was null.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:80:0x0103  */
    /* JADX WARN: Code duplicated, block: B:83:0x010d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0113  */
    /* JADX WARN: Code duplicated, block: B:89:0x0118  */
    /* JADX INFO: renamed from: F */
    public static final lx8 m10371F(lx8 lx8Var, ce4 ce4Var) {
        long j;
        hw8 hw8Var;
        int i;
        int i2;
        bx8 bx8Var;
        ff8 ff8Var = lx8Var.f20533a;
        dw8 dw8Var = gf8.f11032d;
        dw8 dw8Var2 = ff8Var.f9316a;
        if (dw8Var2.equals(cw8.f5219a)) {
            dw8Var2 = gf8.f11032d;
        }
        dw8 dw8Var3 = dw8Var2;
        long j2 = ff8Var.f9317b;
        sx8[] sx8VarArr = rx8.f31289b;
        if ((j2 & 1095216660480L) == 0) {
            j2 = gf8.f11029a;
        }
        long j3 = j2;
        p13 p13Var = ff8Var.f9318c;
        if (p13Var == null) {
            p13Var = p13.f26601m;
        }
        p13 p13Var2 = p13Var;
        j13 j13Var = ff8Var.f9319d;
        j13 j13Var2 = new j13(j13Var != null ? j13Var.f15492a : 0);
        k13 k13Var = ff8Var.f9320e;
        k13 k13Var2 = new k13(k13Var != null ? k13Var.f17131a : 65535);
        k03 k03Var = ff8Var.f9321f;
        if (k03Var == null) {
            k03Var = k03.f17100i;
        }
        k03 k03Var2 = k03Var;
        String str = ff8Var.f9322g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j4 = ff8Var.f9323h;
        if ((j4 & 1095216660480L) == 0) {
            j4 = gf8.f11030b;
        }
        long j5 = j4;
        kv0 kv0Var = ff8Var.f9324i;
        float f = kv0Var != null ? kv0Var.f18612a : 0.0f;
        kv0 kv0Var2 = new kv0(Float.isNaN(f) ? 0.0f : f);
        ew8 ew8Var = ff8Var.f9325j;
        if (ew8Var == null) {
            ew8Var = ew8.f8505c;
        }
        ew8 ew8Var2 = ew8Var;
        bt4 bt4VarM7926y = ff8Var.f9326k;
        if (bt4VarM7926y == null) {
            bt4 bt4Var = bt4.f3227k;
            bt4VarM7926y = i46.f13744a.m7926y();
        }
        bt4 bt4Var2 = bt4VarM7926y;
        long j6 = ff8Var.f9327l;
        if (j6 == 16) {
            j6 = gf8.f11031c;
        }
        long j7 = j6;
        ms8 ms8Var = ff8Var.f9328m;
        if (ms8Var == null) {
            ms8Var = ms8.f22727b;
        }
        ms8 ms8Var2 = ms8Var;
        g78 g78Var = ff8Var.f9329n;
        if (g78Var == null) {
            g78Var = g78.f10681d;
        }
        g78 g78Var2 = g78Var;
        c56 c56Var = ff8Var.f9330o;
        nd2 nd2Var = ff8Var.f9331p;
        if (nd2Var == null) {
            nd2Var = uu2.f36135a;
        }
        ff8 ff8Var2 = new ff8(dw8Var3, j3, p13Var2, j13Var2, k13Var2, k03Var2, str2, j5, kv0Var2, ew8Var2, bt4Var2, j7, ms8Var2, g78Var2, c56Var, nd2Var);
        xx5 xx5Var = lx8Var.f20534b;
        int i3 = yx5.f42496b;
        int i4 = xx5Var.f41016a;
        int i5 = 5;
        if (i4 == 0) {
            i4 = 5;
        }
        int i6 = xx5Var.f41017b;
        if (i6 != 3) {
            if (i6 == 0) {
                int iOrdinal = ce4Var.ordinal();
                if (iOrdinal == 0) {
                    i6 = 1;
                } else {
                    if (iOrdinal != 1) {
                        fr2.m3615n();
                        return null;
                    }
                    i5 = 2;
                }
            }
            j = xx5Var.f41018c;
            if ((j & 1095216660480L) == 0) {
                j = yx5.f42495a;
            }
            hw8Var = xx5Var.f41019d;
            if (hw8Var == null) {
                hw8Var = hw8.f13418c;
            }
            t46 t46Var = xx5Var.f41020e;
            lo4 lo4Var = xx5Var.f41021f;
            i = xx5Var.f41022g;
            if (i == 0) {
                i = fo4.f9707b;
            }
            i2 = xx5Var.f41023h;
            if (i2 == 0) {
                i2 = 1;
            }
            bx8Var = xx5Var.f41024i;
            if (bx8Var == null) {
                bx8Var = bx8.f3419c;
            }
            return new lx8(ff8Var2, new xx5(i4, i6, j, hw8Var, t46Var, lo4Var, i, i2, bx8Var), lx8Var.f20535c);
        }
        int iOrdinal2 = ce4Var.ordinal();
        if (iOrdinal2 == 0) {
            i5 = 4;
        } else if (iOrdinal2 != 1) {
            fr2.m3615n();
            return null;
        }
        i6 = i5;
        j = xx5Var.f41018c;
        if ((j & 1095216660480L) == 0) {
            j = yx5.f42495a;
        }
        hw8Var = xx5Var.f41019d;
        if (hw8Var == null) {
            hw8Var = hw8.f13418c;
        }
        t46 t46Var2 = xx5Var.f41020e;
        lo4 lo4Var2 = xx5Var.f41021f;
        i = xx5Var.f41022g;
        if (i == 0) {
            i = fo4.f9707b;
        }
        i2 = xx5Var.f41023h;
        if (i2 == 0) {
            i2 = 1;
        }
        bx8Var = xx5Var.f41024i;
        if (bx8Var == null) {
            bx8Var = bx8.f3419c;
        }
        return new lx8(ff8Var2, new xx5(i4, i6, j, hw8Var, t46Var2, lo4Var2, i, i2, bx8Var), lx8Var.f20535c);
    }

    /* JADX INFO: renamed from: G */
    public static final void m10372G(m83 m83Var, k93 k93Var, Object obj) {
        if (k93Var.f17469S || !z14.m12812k(k93Var.m6051Q(), obj)) {
            k93Var.m6083l0(obj);
            k93Var.m6062b(m83Var, obj);
        }
    }

    /* JADX INFO: renamed from: H */
    public static void m10373H(Status status, Object obj, vq8 vq8Var) {
        if (status.f4791i <= 0) {
            vq8Var.m11094b(obj);
        } else {
            vq8Var.m11093a(status.f4793k != null ? new yn7(status) : new C0442lw(status));
        }
    }

    /* JADX INFO: renamed from: I */
    public static String m10374I(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strM10170m;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                strM10170m = "null";
            } else {
                try {
                    strM10170m = obj.toString();
                } catch (Exception e) {
                    String strM7224l = ml1.m7224l(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strM7224l), (Throwable) e);
                    strM10170m = tc5.m10170m("<", strM7224l, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i2] = strM10170m;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length << 4));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i++;
            i3 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static final void m10375a(final l12 l12Var, final ob5 ob5Var, iw5 iw5Var, fv7 fv7Var, lx0 lx0Var, id8 id8Var, boolean z, y73 y73Var, j12 j12Var, ko3 ko3Var, C0098cl c0098cl, final bh1 bh1Var, k93 k93Var, final int i, final int i2, final int i3) {
        boolean z2;
        int i4;
        y73 y73Var2;
        int i5;
        final iw5 iw5Var2;
        final fv7 fv7Var2;
        final lx0 lx0Var2;
        final id8 id8Var2;
        final boolean z3;
        final j12 j12Var2;
        final C0098cl c0098cl2;
        final y73 y73Var3;
        final ko3 ko3Var2;
        boolean z4;
        id8 id8Var3;
        int i6;
        iw5 iw5Var3;
        int i7;
        lx0 lx0Var3;
        j12 j12Var3;
        C0098cl c0098clM11680b;
        fv7 fv7Var3;
        k93Var.m6067d0(1860873769);
        int i8 = (k93Var.m6070f(l12Var) ? 4 : 2) | i;
        int i9 = i8 | 3456;
        if ((i3 & 16) != 0) {
            i9 = i8 | 28032;
        } else if ((i & 24576) == 0) {
            i9 |= k93Var.m6066d(0) ? 16384 : 8192;
        }
        int i10 = 5963776 | i9;
        int i11 = i3 & 256;
        if (i11 != 0) {
            i4 = i9 | 106627072;
            z2 = z;
        } else {
            z2 = z;
            i4 = i10 | (k93Var.m6072g(z2) ? 67108864 : 33554432);
        }
        int i12 = i4 | 805306368;
        int i13 = i3 & 1024;
        if (i13 != 0) {
            i5 = 24582;
            y73Var2 = y73Var;
        } else if ((i2 & 6) == 0) {
            y73Var2 = y73Var;
            i5 = i2 | (k93Var.m6074h(y73Var2) ? 4 : 2);
        } else {
            y73Var2 = y73Var;
            i5 = i2;
        }
        int i14 = i5 | 1424;
        if (k93Var.m6053T(i12 & 1, ((306783379 & i12) == 306783378 && (i14 & 9363) == 9362) ? false : true)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                iw5 iw5Var4 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                fv7 fv7Var4 = fv7.f10091V;
                lx0 lx0Var4 = fv7.f10115t;
                int i15 = (i12 & 14) | 196608;
                ww5 ww5Var = new ww5();
                kz1 kz1VarM7494a = nf8.m7494a(k93Var);
                Map map = uk9.f35825a;
                tf8 tf8VarM11775L = x11.m11775L(0.0f, 400.0f, Float.valueOf(1.0f), 1);
                Object obj = (e42) k93Var.m6078j(oj1.f25525h);
                cb7 cb7Var = oj1.f25531n;
                ce4 ce4Var = (ce4) k93Var.m6078j(cb7Var);
                boolean zM6070f = ((((i15 & 14) ^ 6) > 4 && k93Var.m6070f(l12Var)) || (i15 & 6) == 4) | k93Var.m6070f(kz1VarM7494a) | k93Var.m6070f(tf8VarM11775L) | k93Var.m6070f(ww5Var) | k93Var.m6070f(obj) | k93Var.m6066d(ce4Var.ordinal());
                Object objM6051Q = k93Var.m6051Q();
                Object obj2 = ti1.f33974a;
                if (zM6070f || objM6051Q == obj2) {
                    Object id8Var4 = new id8(new d65(l12Var, new C0821w3(l12Var, ce4Var, (byte) 21), ww5Var), kz1VarM7494a, tf8VarM11775L);
                    k93Var.m6083l0(id8Var4);
                    objM6051Q = id8Var4;
                }
                id8 id8Var5 = (id8) objM6051Q;
                int i16 = i12 & (-29360129);
                z4 = i11 != 0 ? true : z;
                y73 y73Var4 = i13 != 0 ? null : y73Var2;
                int i17 = (i12 & 14) | 432;
                ce4 ce4Var2 = (ce4) k93Var.m6078j(cb7Var);
                boolean zM6066d = ((((i17 & 14) ^ 6) > 4 && k93Var.m6070f(l12Var)) || (i17 & 6) == 4) | k93Var.m6066d(ce4Var2.ordinal());
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6066d || objM6051Q2 == obj2) {
                    objM6051Q2 = new j12(l12Var, ce4Var2);
                    k93Var.m6083l0(objM6051Q2);
                }
                int i18 = i14 & (-7281);
                id8Var3 = id8Var5;
                i6 = i16;
                iw5Var3 = iw5Var4;
                i7 = i18;
                ko3Var2 = ko3.f18348H;
                lx0Var3 = lx0Var4;
                j12Var3 = (j12) objM6051Q2;
                c0098clM11680b = wv5.m11680b(k93Var);
                y73Var3 = y73Var4;
                fv7Var3 = fv7Var4;
            } else {
                k93Var.m6056W();
                fv7Var3 = fv7Var;
                lx0Var3 = lx0Var;
                j12Var3 = j12Var;
                i6 = i12 & (-29360129);
                i7 = i14 & (-7281);
                z4 = z2;
                y73Var3 = y73Var2;
                iw5Var3 = iw5Var;
                id8Var3 = id8Var;
                ko3Var2 = ko3Var;
                c0098clM11680b = c0098cl;
            }
            k93Var.m6091q();
            x11.m11791j(ob5Var, l12Var, iw5Var3, id8Var3, z4, c0098clM11680b, fv7Var3, j12Var3, y73Var3, lx0Var3, ko3Var2, bh1Var, k93Var, ((i6 << 3) & 112) | 28038 | ((i6 >> 6) & 3670016) | ((i6 << 12) & 234881024) | 805306368, ((i7 << 6) & 896) | 1797126);
            c0098cl2 = c0098clM11680b;
            lx0Var2 = lx0Var3;
            j12Var2 = j12Var3;
            z3 = z4;
            fv7Var2 = fv7Var3;
            id8Var2 = id8Var3;
            iw5Var2 = iw5Var3;
        } else {
            k93Var.m6056W();
            iw5Var2 = iw5Var;
            fv7Var2 = fv7Var;
            lx0Var2 = lx0Var;
            id8Var2 = id8Var;
            z3 = z;
            j12Var2 = j12Var;
            c0098cl2 = c0098cl;
            y73Var3 = y73Var2;
            ko3Var2 = ko3Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ow5
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    int iM4828F2 = i15.m4828F(i2);
                    tt4.m10375a(l12Var, ob5Var, iw5Var2, fv7Var2, lx0Var2, id8Var2, z3, y73Var3, j12Var2, ko3Var2, c0098cl2, bh1Var, (k93) obj3, iM4828F, iM4828F2, i3);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r37v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r37v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r38v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r38v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r37v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r37v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to set immutable type for var: r38v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r38v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v4 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    /* JADX INFO: renamed from: b */
    public static final void m10376b(p000.yi4 r29, p000.jq6 r30, int r31, boolean r32, boolean r33, boolean r34, java.lang.Object r35, p000.ob5 r36, p000.k93 r37, int r38) {
        /*
            Method dump skipped, instruction units count: 918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.tt4.m10376b(yi4, jq6, int, boolean, boolean, boolean, java.lang.Object, ob5, k93, int):void");
    }

    /* JADX INFO: renamed from: c */
    public static final void m10377c(long j, w73 w73Var, w73 w73Var2, k93 k93Var, int i) {
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(-1133258329);
        int i2 = i | (k93Var.m6068e(j) ? 4 : 2) | (k93Var.m6074h(w73Var2) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            boolean zM6070f = k93Var.m6070f(bz0VarM5341K);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new em0(bz0VarM5341K, w73Var, (byte) 3);
                k93Var.m6083l0(objM6051Q);
            }
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), jo7.m5801h(4279308561L), 0L, bc1.m1005c(0.72f, bc1.f2448b), null, new me8((byte) 1), null, e72.m2831y(-801088493, new mk2(j, bz0VarM5341K, (y73) objM6051Q, w73Var2), k93Var), k93Var, 100663302, 197040, 18040);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0052bb(j, w73Var, w73Var2, i, (byte) 5);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m10378d(String str, long j, boolean z, w73 w73Var, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-362268080);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6072g(z) ? 256 : 128) | (k93Var2.m6074h(w73Var) ? 2048 : 1024);
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            ob5 ob5VarM7530Q = ni0.m7530Q(ds7.m2498q(C0863x8.m11969p(e72.m2814h(ob8.m7966j(ob8.m7962f(lb5.f19503i, 1.0f), 54.0f, 0.0f, 2), ot7.m8136b(28.0f)), j, e65.f7205r), z, null, new tr7(0), w73Var, 10), 20.0f, 16.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
            m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            m10369D(k93Var2);
            m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            pw8.m8565b(str, null, bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var2, (i2 & 14) | 24960, 48, 259946);
            k93Var2 = k93Var2;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0546op(str, j, z, w73Var, i);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m10379e(C0255gt c0255gt, boolean z, k93 k93Var, int i) {
        k93Var.m6067d0(-1247274143);
        byte b = 4;
        int i2 = (k93Var.m6070f(c0255gt) ? 4 : 2) | i | (k93Var.m6072g(z) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = l14.m6454a(0.0f);
                k93Var.m6083l0(objM6051Q);
            }
            C0585pr c0585pr = (C0585pr) objM6051Q;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zM6074h = ((i2 & 112) == 32) | k93Var.m6074h(c0585pr);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                objM6051Q2 = new ht7(z, c0585pr, null);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7556k((m83) objM6051Q2, k93Var, boolValueOf);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(3.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var, 6);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, lb5Var);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            m10372G(fv7.f10075F, k93Var, cu7VarM628a);
            m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            m10369D(k93Var);
            m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            k93Var.m6065c0(-1090233453);
            int i3 = 0;
            while (i3 < b) {
                ob5 ob5VarM7964h = ob8.m7964h(ob8.m7974r(lb5Var, 3.0f), 18.0f);
                boolean zM6074h2 = k93Var.m6074h(c0585pr) | k93Var.m6066d(i3) | ((i2 & 14) == b);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6074h2 || objM6051Q3 == obj) {
                    objM6051Q3 = new cx6(c0585pr, i3, c0255gt, b);
                    k93Var.m6083l0(objM6051Q3);
                }
                qz0.m9034a(C0863x8.m11969p(z14.m12788B(ob5VarM7964h, (y73) objM6051Q3), bc1.f2451e, ot7.m8136b(2.0f)), k93Var, 0);
                i3++;
                c0585pr = c0585pr;
                b = 4;
            }
            k93Var.m6090p(false);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0571pd(c0255gt, z, i, (byte) 5);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m10380f(int i, k93 k93Var, ob5 ob5Var, boolean z) {
        int i2;
        hj7 hj7VarM6095u;
        fq0 fq0Var;
        Object m59Var;
        int i3;
        Boolean bool;
        k93Var.m6067d0(1987533810);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6072g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = i15.m4847q(Boolean.valueOf(z));
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            if (z || ((Boolean) ef5Var.getValue()).booleanValue()) {
                boolean z2 = ((en4) vv6.m11127m(((mn4) k93Var.m6078j(os4.f26174a)).mo1185g(), k93Var).getValue()).compareTo(en4.f8026l) >= 0;
                Object objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == obj) {
                    objM6051Q2 = i15.m4847q(Boolean.FALSE);
                    k93Var.m6083l0(objM6051Q2);
                }
                ef5 ef5Var2 = (ef5) objM6051Q2;
                Object objM6051Q3 = k93Var.m6051Q();
                if (objM6051Q3 == obj) {
                    objM6051Q3 = l14.m6454a(z ? 1.0f : 0.0f);
                    k93Var.m6083l0(objM6051Q3);
                }
                C0585pr c0585pr = (C0585pr) objM6051Q3;
                Boolean boolValueOf = Boolean.valueOf(z);
                Boolean boolValueOf2 = Boolean.valueOf(z2);
                Boolean bool2 = (Boolean) ef5Var2.getValue();
                bool2.booleanValue();
                int i4 = i2 & 14;
                boolean zM6074h = (i4 == 4) | k93Var.m6074h(c0585pr) | k93Var.m6072g(z2);
                Object objM6051Q4 = k93Var.m6051Q();
                if (zM6074h || objM6051Q4 == obj) {
                    i3 = i4;
                    bool = bool2;
                    m59Var = new m59(z, c0585pr, z2, ef5Var, ef5Var2, null);
                    k93Var.m6083l0(m59Var);
                } else {
                    i3 = i4;
                    m59Var = objM6051Q4;
                    bool = bool2;
                }
                ni0.m7560m(boolValueOf, boolValueOf2, bool, (m83) m59Var, k93Var);
                Object objM6051Q5 = k93Var.m6051Q();
                if (objM6051Q5 == obj) {
                    objM6051Q5 = new h19(ef5Var2, (byte) 7);
                    k93Var.m6083l0(objM6051Q5);
                }
                ob5 ob5VarM2470L = ds7.m2470L(ob5Var, (y73) objM6051Q5);
                boolean zM6074h2 = k93Var.m6074h(c0585pr);
                Object objM6051Q6 = k93Var.m6051Q();
                if (zM6074h2 || objM6051Q6 == obj) {
                    objM6051Q6 = new z63(c0585pr, (byte) 5);
                    k93Var.m6083l0(objM6051Q6);
                }
                ob5 ob5VarM11969p = C0863x8.m11969p(z14.m12788B(ob5VarM2470L, (y73) objM6051Q6), bc1.m1005c(0.48f, bc1.f2448b), e65.f7205r);
                boolean z3 = i3 == 4;
                Object objM6051Q7 = k93Var.m6051Q();
                if (z3 || objM6051Q7 == obj) {
                    objM6051Q7 = new uz6((byte) 7, z);
                    k93Var.m6083l0(objM6051Q7);
                }
                ob5 ob5VarM2744b = e38.m2744b(ob5VarM11969p, false, (y73) objM6051Q7);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2744b);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                m10369D(k93Var);
                m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                m10379e(c0585pr.f27702c, z2 && ((Boolean) ef5Var2.getValue()).booleanValue(), k93Var, 0);
                k93Var.m6090p(true);
            } else {
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                } else {
                    fq0Var = new fq0(z, ob5Var, i, (byte) 2);
                }
            }
            hj7VarM6095u.f12920d = fq0Var;
        }
        k93Var.m6056W();
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            fq0Var = new fq0(z, ob5Var, i, (byte) 3);
            hj7VarM6095u.f12920d = fq0Var;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m10381g(sr8 sr8Var, final Context context, final boolean z, final CharSequence charSequence, final long j) {
        if (dx8.m2611d(j) || charSequence.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        List list = (List) kg3.f17848y.mo37c(context);
        if (list.isEmpty()) {
            return;
        }
        sr8Var.m9919a();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            final ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
            sr8Var.f32770a.m8393a(new cs8(new u47(i), resolveInfo.loadLabel(packageManager).toString(), 0, new y73() { // from class: v47
                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj) {
                    kg3.f17849z.mo359p(context, resolveInfo, Boolean.valueOf(z), charSequence, new dx8(j));
                    ((is8) obj).close();
                    return dc9.f5870a;
                }
            }));
        }
        sr8Var.m9919a();
    }

    /* JADX INFO: renamed from: h */
    public static void m10382h(String str, boolean z) {
        if (z) {
            return;
        }
        fr2.m3618q(str);
    }

    /* JADX INFO: renamed from: i */
    public static void m10383i(boolean z) {
        if (z) {
            return;
        }
        px7.m8572i();
    }

    /* JADX INFO: renamed from: j */
    public static void m10384j(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            ml1.m7235w(sb, "Must be called on ", name2, " thread, but got ", name);
            sb.append(".");
            throw new IllegalStateException(sb.toString());
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m10385k(String str) {
        if (TextUtils.isEmpty(str)) {
            fr2.m3618q("Given String is empty or null");
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m10386l(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            fr2.m3618q(str2);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m10387m(Object obj) {
        if (obj != null) {
            return;
        }
        fr2.m3614m("null reference");
    }

    /* JADX INFO: renamed from: n */
    public static void m10388n(Object obj, String str) {
        if (obj != null) {
            return;
        }
        fr2.m3614m(str);
    }

    /* JADX INFO: renamed from: o */
    public static void m10389o(String str, boolean z) {
        if (z) {
            return;
        }
        fr2.m3619r(str);
    }

    /* JADX INFO: renamed from: p */
    public static final br3 m10390p(Context context, String str) {
        context.getClass();
        str.getClass();
        yq3 yq3VarM1310a = br3.m1310a(C0863x8.m11977x(context, str));
        yq3VarM1310a.f42237o = new mf7(du4.m2546f(1024, 1024));
        C0826w8 c0826w8 = dr3.f6558a;
        er3.m3149a(yq3VarM1310a, 0);
        return yq3VarM1310a.m12708a();
    }

    /* JADX INFO: renamed from: q */
    public static void m10391q(String str, String str2, Object obj) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 3)) {
            Log.d(strConcat, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: r */
    public static dv7 m10392r(byte[] bArr, Parcelable.Creator creator) {
        m10387m(creator);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        dv7 dv7Var = (dv7) creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return dv7Var;
    }

    /* JADX INFO: renamed from: s */
    public static void m10393s(String str, String str2, Exception exc) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 6)) {
            Log.e(strConcat, str2, exc);
        }
    }

    /* JADX INFO: renamed from: t */
    public static final uj7 m10394t(nb5 nb5Var, boolean z, boolean z2) {
        if (!nb5Var.f23501i.f23514v) {
            return uj7.f35798e;
        }
        if (z) {
            return C0823w5.m11352O(nb5Var, 8).m5157G1();
        }
        im5 im5VarM11352O = C0823w5.m11352O(nb5Var, 8);
        return C0863x8.m11930E(im5VarM11352O).mo635N(im5VarM11352O, z2);
    }

    /* JADX INFO: renamed from: u */
    public static final mn4 m10395u(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            mn4 mn4Var = tag instanceof mn4 ? (mn4) tag : null;
            if (mn4Var != null) {
                return mn4Var;
            }
            Object objM5864l = jt4.m5864l(view);
            view = objM5864l instanceof View ? (View) objM5864l : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static final long m10396v(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f;
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: w */
    public static String m10397w(Class cls) {
        LinkedHashMap linkedHashMap = uj5.f35777b;
        String strValue = (String) linkedHashMap.get(cls);
        if (strValue == null) {
            sj5 sj5Var = (sj5) cls.getAnnotation(sj5.class);
            strValue = sj5Var != null ? sj5Var.value() : null;
            if (strValue == null || strValue.length() <= 0) {
                fr2.m3611j("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()));
                return null;
            }
            linkedHashMap.put(cls, strValue);
        }
        strValue.getClass();
        return strValue;
    }

    /* JADX INFO: renamed from: x */
    public static final String m10398x(j39 j39Var) {
        j39Var.getClass();
        String str = j39Var.f15663m;
        if (str != null) {
            if (nl8.m7654p0(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return j39Var.f15655e;
    }

    /* JADX INFO: renamed from: y */
    public static final pr3 m10399y() {
        pr3 pr3Var = f34649b;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("AutoMirrored.Filled.QueueMusic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(15.0f, 6.0f);
        vk1Var.m11047A(3.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11048B(12.0f);
        vk1Var.m11060N(6.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(15.0f, 10.0f);
        vk1Var.m11047A(3.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11048B(12.0f);
        vk1Var.m11060N(10.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(3.0f, 16.0f);
        vk1Var.m11048B(8.0f);
        vk1Var.m11061O(-2.0f);
        vk1Var.m11047A(3.0f);
        vk1Var.m11060N(16.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(17.0f, 6.0f);
        vk1Var.m11061O(8.18f);
        vk1Var.m11065x(16.69f, 14.07f, 16.35f, 14.0f, 16.0f, 14.0f);
        vk1Var.m11066y(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        vk1Var.m11056J(1.34f, 3.0f, 3.0f, 3.0f);
        vk1Var.m11056J(3.0f, -1.34f, 3.0f, -3.0f);
        vk1Var.m11060N(8.0f);
        vk1Var.m11048B(3.0f);
        vk1Var.m11060N(6.0f);
        vk1Var.m11047A(17.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f34649b = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: z */
    public static final pr3 m10400z() {
        pr3 pr3Var = f34650c;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Filled.RepeatOne", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(7.0f, 7.0f);
        vk1Var.m11048B(10.0f);
        vk1Var.m11061O(3.0f);
        vk1Var.m11050D(4.0f, -4.0f);
        vk1Var.m11050D(-4.0f, -4.0f);
        vk1Var.m11061O(3.0f);
        vk1Var.m11049C(5.0f, 5.0f);
        vk1Var.m11061O(6.0f);
        vk1Var.m11048B(2.0f);
        vk1Var.m11049C(7.0f, 7.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(17.0f, 17.0f);
        vk1Var.m11049C(7.0f, 17.0f);
        vk1Var.m11061O(-3.0f);
        vk1Var.m11050D(-4.0f, 4.0f);
        vk1Var.m11050D(4.0f, 4.0f);
        vk1Var.m11061O(-3.0f);
        vk1Var.m11048B(12.0f);
        vk1Var.m11061O(-6.0f);
        vk1Var.m11048B(-2.0f);
        vk1Var.m11061O(4.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(13.0f, 15.0f);
        vk1Var.m11049C(13.0f, 9.0f);
        vk1Var.m11048B(-1.0f);
        vk1Var.m11050D(-2.0f, 1.0f);
        vk1Var.m11061O(1.0f);
        vk1Var.m11048B(1.5f);
        vk1Var.m11061O(4.0f);
        vk1Var.m11049C(13.0f, 15.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f34650c = pr3VarM8125e;
        return pr3VarM8125e;
    }
}
