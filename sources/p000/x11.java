package p000;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x11 {

    /* JADX INFO: renamed from: u */
    public static pr3 f39572u;

    /* JADX INFO: renamed from: a */
    public static final int[] f39552a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};

    /* JADX INFO: renamed from: b */
    public static final int[] f39553b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};

    /* JADX INFO: renamed from: c */
    public static final int[] f39554c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};

    /* JADX INFO: renamed from: d */
    public static final int[] f39555d = {R.attr.name, R.attr.pathData};

    /* JADX INFO: renamed from: e */
    public static final bh1 f39556e = new bh1(-527273843, false, new hm0((byte) 15));

    /* JADX INFO: renamed from: f */
    public static final bh1 f39557f = new bh1(-965488199, false, new hm0((byte) 16));

    /* JADX INFO: renamed from: g */
    public static final bh1 f39558g = new bh1(-2037367954, false, new kh1((byte) 7));

    /* JADX INFO: renamed from: h */
    public static final bh1 f39559h = new bh1(719644565, false, new mh1((byte) 15));

    /* JADX INFO: renamed from: i */
    public static final bh1 f39560i = new bh1(1819882849, false, new ph1((byte) 11));

    /* JADX INFO: renamed from: j */
    public static final jl9 f39561j = new jl9("REMOVED_TASK", (byte) 23);

    /* JADX INFO: renamed from: k */
    public static final jl9 f39562k = new jl9("CLOSED_EMPTY", (byte) 23);

    /* JADX INFO: renamed from: l */
    public static final C0431ll f39563l = new C0431ll((byte) 20);

    /* JADX INFO: renamed from: m */
    public static final StackTraceElement[] f39564m = new StackTraceElement[0];

    /* JADX INFO: renamed from: n */
    public static final C0365jt f39565n = new C0365jt(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: o */
    public static final l99 f39566o = new l99(new sw7((byte) 15), new sw7((byte) 16));

    /* JADX INFO: renamed from: p */
    public static final tf8 f39567p = new tf8(new nq5(4333543705419175690L));

    /* JADX INFO: renamed from: q */
    public static final jl9 f39568q = new jl9("NO_THREAD_ELEMENTS", (byte) 23);

    /* JADX INFO: renamed from: r */
    public static final me8 f39569r = new me8((byte) 4);

    /* JADX INFO: renamed from: s */
    public static final me8 f39570s = new me8((byte) 5);

    /* JADX INFO: renamed from: t */
    public static final me8 f39571t = new me8((byte) 6);

    /* JADX INFO: renamed from: A */
    public static final long m11766A(af8 af8Var) {
        af8Var.getClass();
        return af8Var.mo285b().f33168k;
    }

    /* JADX INFO: renamed from: B */
    public static ay3 m11767B(se2 se2Var, an7 an7Var, long j, int i) {
        if ((i & 2) != 0) {
            an7Var = an7.f1112i;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        return new ay3(se2Var, an7Var, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    public static final void m11768C(kd2 kd2Var) {
        if (((nb5) kd2Var).f23501i.f23514v) {
            C0823w5.m11352O(kd2Var, 1).m5183r1();
        }
    }

    /* JADX INFO: renamed from: D */
    public static qo1 m11769D(oo1 oo1Var, po1 po1Var) {
        po1Var.getClass();
        return z14.m12812k(oo1Var.getKey(), po1Var) ? tn2.f34412i : oo1Var;
    }

    /* JADX INFO: renamed from: E */
    public static qo1 m11770E(oo1 oo1Var, qo1 qo1Var) {
        qo1Var.getClass();
        return qo1Var == tn2.f34412i ? oo1Var : (qo1) qo1Var.mo90y(new qh1((byte) 10), oo1Var);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F */
    public static final Object m11771F(ge3 ge3Var, C0724th c0724th, y73 y73Var, pn1 pn1Var) throws Throwable {
        C0909yh c0909yh;
        ck7 ck7VarM7217e;
        Throwable th;
        ge3 ge3Var2;
        Throwable th2;
        Object obj;
        qo1 qo1VarM11770E;
        C0946zh c0946zh;
        if (pn1Var instanceof C0909yh) {
            c0909yh = (C0909yh) pn1Var;
            int i = c0909yh.f41873q;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0909yh.f41873q = i - Integer.MIN_VALUE;
            } else {
                c0909yh = new C0909yh(pn1Var);
            }
        } else {
            c0909yh = new C0909yh(pn1Var);
        }
        Object obj2 = c0909yh.f41872p;
        int i2 = c0909yh.f41873q;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            ck7VarM7217e = ml1.m7217e(obj2);
            try {
                C0520o c0520o = new C0520o(c0724th, ck7VarM7217e, null, (byte) 5);
                c0909yh.f41868l = ge3Var;
                c0909yh.f41869m = y73Var;
                c0909yh.f41870n = ck7VarM7217e;
                c0909yh.f41873q = 1;
                Object objM2782O = e65.m2782O(ge3Var, c0520o, c0909yh);
                if (objM2782O != ap1Var) {
                    return objM2782O;
                }
                return ap1Var;
            } catch (Throwable th3) {
                th = th3;
                ge3Var2 = ge3Var;
                th2 = th;
                obj = ck7VarM7217e.f4584i;
                if (obj != null) {
                    throw th2;
                }
                om5 om5Var = om5.f25906j;
                om5Var.getClass();
                qo1VarM11770E = m11770E(om5Var, ge3Var2);
                c0946zh = new C0946zh(y73Var, obj, (nn1) null);
                c0909yh.f41868l = null;
                c0909yh.f41869m = null;
                c0909yh.f41870n = null;
                c0909yh.f41871o = th2;
                c0909yh.f41873q = 3;
                if (e65.m2782O(qo1VarM11770E, c0946zh, c0909yh) != ap1Var) {
                    throw th2;
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    yy4.m12769w(obj2);
                    return null;
                }
                if (i2 != 3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Throwable th4 = c0909yh.f41871o;
                yy4.m12769w(obj2);
                throw th4;
            }
            ck7 ck7Var = c0909yh.f41870n;
            y73Var = c0909yh.f41869m;
            ge3Var2 = c0909yh.f41868l;
            try {
                yy4.m12769w(obj2);
                return obj2;
            } catch (Throwable th5) {
                th = th5;
                ck7VarM7217e = ck7Var;
            }
        }
        th2 = th;
        obj = ck7VarM7217e.f4584i;
        if (obj != null) {
            throw th2;
        }
        om5 om5Var2 = om5.f25906j;
        om5Var2.getClass();
        qo1VarM11770E = m11770E(om5Var2, ge3Var2);
        c0946zh = new C0946zh(y73Var, obj, (nn1) null);
        c0909yh.f41868l = null;
        c0909yh.f41869m = null;
        c0909yh.f41870n = null;
        c0909yh.f41871o = th2;
        c0909yh.f41873q = 3;
        if (e65.m2782O(qo1VarM11770E, c0946zh, c0909yh) != ap1Var) {
            return ap1Var;
        }
        throw th2;
    }

    /* JADX INFO: renamed from: I */
    public static final gk9 m11772I(p91 p91Var, ok9 ok9Var, String str, kr1 kr1Var, qx7 qx7Var, w73 w73Var) {
        ok9Var.getClass();
        kr1Var.getClass();
        s58 s58Var = new s58(ok9Var, new o94(p91Var, qx7Var, w73Var), kr1Var);
        p91Var.m8337c();
        if (str == null) {
            str = null;
        }
        if (str != null) {
            return s58Var.m9604M(p91Var, str);
        }
        String strM8337c = p91Var.m8337c();
        if (strM8337c != null) {
            return s58Var.m9604M(p91Var, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strM8337c));
        }
        fr2.m3618q("Local and anonymous classes can not be ViewModels");
        return null;
    }

    /* JADX INFO: renamed from: J */
    public static final void m11773J(qo1 qo1Var, Object obj) {
        if (obj == f39568q) {
            return;
        }
        if (!(obj instanceof dy8)) {
            Object objMo90y = qo1Var.mo90y(f39570s, null);
            objMo90y.getClass();
            ((yx8) objMo90y).m12744a(obj);
            return;
        }
        dy8 dy8Var = (dy8) obj;
        yx8[] yx8VarArr = dy8Var.f6905c;
        int length = yx8VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            yx8 yx8Var = yx8VarArr[length];
            yx8Var.getClass();
            yx8Var.m12744a(dy8Var.f6904b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public static md8 m11774K() {
        return new md8(0);
    }

    /* JADX INFO: renamed from: L */
    public static tf8 m11775L(float f, float f2, Object obj, int i) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new tf8(f, f2, obj);
    }

    /* JADX INFO: renamed from: M */
    public static final Object m11776M(qo1 qo1Var) {
        Object objMo90y = qo1Var.mo90y(f39569r, 0);
        objMo90y.getClass();
        return objMo90y;
    }

    /* JADX INFO: renamed from: N */
    public static ArrayList m11777N(Collection collection, u83 u83Var) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) u83Var.apply(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: O */
    public static final long m11778O(long j) {
        return (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L);
    }

    /* JADX INFO: renamed from: P */
    public static final k99 m11779P(int i, ot1 ot1Var) {
        return new k99(800, i, ot1Var);
    }

    /* JADX INFO: renamed from: Q */
    public static k99 m11780Q(int i, int i2, ze2 ze2Var, int i3) {
        if ((i3 & 1) != 0) {
            i = 300;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            ze2Var = cf2.f4164a;
        }
        return new k99(i, i2, ze2Var);
    }

    /* JADX INFO: renamed from: R */
    public static final Object m11781R(qo1 qo1Var, Object obj) {
        if (obj == null) {
            obj = m11776M(qo1Var);
        }
        if (obj == 0) {
            return f39568q;
        }
        if (!(obj instanceof Integer)) {
            return ((yx8) obj).m12745b();
        }
        return qo1Var.mo90y(f39571t, new dy8(((Number) obj).intValue(), qo1Var));
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01dc  */
    /* JADX INFO: renamed from: a */
    public static final void m11782a(final m80 m80Var, final String str, final ob5 ob5Var, final y73 y73Var, final mx0 mx0Var, final um1 um1Var, final float f, final fc1 fc1Var, final int i, final boolean z, k93 k93Var, final int i2, final int i3) {
        int i4;
        String str2;
        y73 y73Var2;
        mx0 mx0Var2;
        int i5;
        boolean z2;
        int i6;
        br3 br3Var;
        boolean z3;
        k93Var.m6067d0(1236588022);
        if ((i2 & 6) == 0) {
            i4 = (k93Var.m6070f(m80Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            str2 = str;
            i4 |= k93Var.m6070f(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i2 & 384) == 0) {
            i4 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= k93Var.m6074h(i80.f14040C) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            y73Var2 = y73Var;
            i4 |= k93Var.m6074h(y73Var2) ? 16384 : 8192;
        } else {
            y73Var2 = y73Var;
        }
        if ((196608 & i2) == 0) {
            mx0Var2 = mx0Var;
            i4 |= k93Var.m6070f(mx0Var2) ? 131072 : 65536;
        } else {
            mx0Var2 = mx0Var;
        }
        if ((1572864 & i2) == 0) {
            i4 |= k93Var.m6070f(um1Var) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= k93Var.m6064c(f) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= k93Var.m6070f(fc1Var) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i5 = i;
            i4 |= k93Var.m6066d(i5) ? 536870912 : 268435456;
        } else {
            i5 = i;
        }
        if ((i3 & 6) == 0) {
            z2 = z;
            i6 = i3 | (k93Var.m6072g(z2) ? 4 : 2);
        } else {
            z2 = z;
            i6 = i3;
        }
        if (k93Var.m6053T(i4 & 1, ((306783379 & i4) == 306783378 && (i6 & 3) == 2) ? false : true)) {
            Object obj = m80Var.f21001a;
            int i7 = nh9.f23840b;
            k93Var.m6065c0(-329318062);
            boolean z4 = obj instanceof br3;
            Object obj2 = ti1.f33974a;
            if (z4) {
                k93Var.m6065c0(-1008942344);
                br3Var = (br3) obj;
                if (br3Var.f3174r.f1529g != null) {
                    k93Var.m6065c0(-1008902292);
                    z3 = false;
                    k93Var.m6090p(false);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-1008854118);
                    qb8 qb8VarM7510b = nh9.m7510b(um1Var, k93Var);
                    boolean zM6070f = k93Var.m6070f(obj) | k93Var.m6070f(qb8VarM7510b);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == obj2) {
                        yq3 yq3VarM1310a = br3.m1310a(br3Var);
                        yq3VarM1310a.f42237o = qb8VarM7510b;
                        objM6051Q = yq3VarM1310a.m12708a();
                        k93Var.m6083l0(objM6051Q);
                    }
                    br3Var = (br3) objM6051Q;
                    ov6.m8196x(k93Var, false, false, false);
                }
                nh9.m7514f(br3Var);
                ob5 ob5VarMo6714D = ob5Var.mo6714D(new rm1(br3Var, m80Var.f21003c, m80Var.f21002b, y73Var2, i5, mx0Var2, um1Var, f, fc1Var, z2, nh9.m7509a(k93Var), str2));
                C0801vk c0801vk = C0801vk.f37203k;
                int iHashCode = Long.hashCode(k93Var.f17470T);
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D);
                n16 n16VarM6082l = k93Var.m6082l();
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, c0801vk);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                k93Var.m6090p(true);
            } else {
                k93Var.m6065c0(-1008595950);
                Context context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
                qb8 qb8VarM7510b2 = nh9.m7510b(um1Var, k93Var);
                boolean zM6070f2 = k93Var.m6070f(context) | k93Var.m6070f(obj) | k93Var.m6070f(qb8VarM7510b2);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q2 == obj2) {
                    yq3 yq3Var = new yq3(context);
                    yq3Var.f42225c = obj;
                    yq3Var.f42237o = qb8VarM7510b2;
                    objM6051Q2 = yq3Var.m12708a();
                    k93Var.m6083l0(objM6051Q2);
                }
                br3Var = (br3) objM6051Q2;
                z3 = false;
                k93Var.m6090p(false);
            }
            k93Var.m6090p(z3);
            nh9.m7514f(br3Var);
            ob5 ob5VarMo6714D2 = ob5Var.mo6714D(new rm1(br3Var, m80Var.f21003c, m80Var.f21002b, y73Var2, i5, mx0Var2, um1Var, f, fc1Var, z2, nh9.m7509a(k93Var), str2));
            C0801vk c0801vk2 = C0801vk.f37203k;
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarMo6714D2);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, c0801vk2);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l2);
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P2);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode2));
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: a80
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    x11.m11782a(m80Var, str, ob5Var, y73Var, mx0Var, um1Var, f, fc1Var, i, z, (k93) obj3, i15.m4828F(i2 | 1), i15.m4828F(i3));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m11783b(Object obj, String str, ff7 ff7Var, ob5 ob5Var, y73 y73Var, mx0 mx0Var, um1 um1Var, float f, fc1 fc1Var, int i, boolean z, k93 k93Var, int i2, int i3) {
        int i4 = i2 >> 3;
        m11782a(new m80(obj, (b80) k93Var.m6078j(wr4.f39167a), ff7Var), str, ob5Var, y73Var, mx0Var, um1Var, f, fc1Var, i, z, k93Var, (i2 & 112) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (3670016 & i4) | (29360128 & i4) | (i4 & 234881024) | ((i3 << 27) & 1879048192), (i3 >> 3) & 14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static ux0 m11784c(C0765ul c0765ul, int i) {
        ux0 ux0Var = new ux0((((long) c0765ul.f35826a.getWidth()) << 32) | (((long) c0765ul.f35826a.getHeight()) & 4294967295L), c0765ul);
        ux0Var.f36244p = i;
        return ux0Var;
    }

    /* JADX INFO: renamed from: d */
    public static final void m11785d(final jj2 jj2Var, final List list, final List list2, final List list3, final dp2 dp2Var, final jg8 jg8Var, final jg8 jg8Var2, final boolean z, final boolean z2, final qf2 qf2Var, final lf1 lf1Var, final Map map, final w73 w73Var, k93 k93Var, final int i) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        dp2Var.getClass();
        jg8Var.getClass();
        jg8Var2.getClass();
        map.getClass();
        w73Var.getClass();
        k93Var.m6067d0(759037342);
        int i2 = i | (k93Var.m6070f(jj2Var) ? 4 : 2) | (k93Var.m6070f(list) ? 32 : 16) | (k93Var.m6070f(list2) ? 256 : 128) | (k93Var.m6070f(list3) ? 2048 : 1024) | (k93Var.m6074h(dp2Var) ? 16384 : 8192) | (k93Var.m6070f(jg8Var2) ? 1048576 : 524288) | (k93Var.m6072g(z) ? 8388608 : 4194304) | (k93Var.m6072g(z2) ? 67108864 : 33554432);
        if (k93Var.m6053T(i2 & 1, ((306783379 & i2) == 306783378 && ((((3072 | (k93Var.m6070f(qf2Var) ? (char) 4 : (char) 2)) | (k93Var.m6070f(lf1Var) ? ' ' : (char) 16)) | (k93Var.m6070f(map) ? (char) 256 : (char) 128)) & 1171) == 1170) ? false : true)) {
            List listAsList = Arrays.asList(r00.m9085f((b13) i03.f13577e.getValue(), new p13(750), k93Var));
            listAsList.getClass();
            final q03 q03Var = new q03(listAsList);
            List listAsList2 = Arrays.asList(r00.m9085f((b13) i03.f13574b.getValue(), p13.f26605q, k93Var));
            listAsList2.getClass();
            final q03 q03Var2 = new q03(listAsList2);
            List listAsList3 = Arrays.asList(r00.m9085f((b13) i03.f13573a.getValue(), p13.f26606r, k93Var));
            listAsList3.getClass();
            final q03 q03Var3 = new q03(listAsList3);
            final zw8 zw8VarM4226E = gp4.m4226E(64, 6, 0, k93Var);
            final e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            C0863x8.m11953b(ob8.m7960d(lb5.f19503i, 1.0f), null, e72.m2831y(207044104, new n83() { // from class: yo2
                /* JADX WARN: Code duplicated, block: B:147:0x0715  */
                /* JADX WARN: Code duplicated, block: B:149:0x0719  */
                /* JADX WARN: Code duplicated, block: B:186:0x08e0  */
                /* JADX WARN: Code duplicated, block: B:56:0x0254  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj, Object obj2, Object obj3) {
                    q03 q03Var4;
                    String str;
                    Long l;
                    String strM5641b;
                    String str2;
                    float f;
                    int i3;
                    gf1 gf1Var;
                    String strM5641b2;
                    String str3;
                    mc4 mc4Var;
                    String strM5641b3;
                    jj2 jj2Var2 = jj2Var;
                    LinkedHashSet linkedHashSet = jj2Var2.f16306o;
                    wz0 wz0Var = (wz0) obj;
                    k93 k93Var2 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    wz0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= k93Var2.m6070f(wz0Var) ? 4 : 2;
                    }
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fM11729d = wz0Var.m11729d();
                        e42 e42Var2 = e42Var;
                        float fMo859r0 = e42Var2.mo859r0(fM11729d) / 400.0f;
                        String language = ((EnumC0629qy) k93Var2.m6078j(ec4.f7506a)).f29552i;
                        if (language == null) {
                            language = i46.f13744a.m7926y().m1318a().f1636a.getLanguage();
                        }
                        boolean zM6070f = k93Var2.m6070f(language) | k93Var2.m6070f(jj2Var2);
                        List list4 = list;
                        boolean zM6070f2 = zM6070f | k93Var2.m6070f(list4) | k93Var2.m6064c(fMo859r0);
                        zw8 zw8Var = zw8VarM4226E;
                        boolean zM6070f3 = zM6070f2 | k93Var2.m6070f(zw8Var);
                        q03 q03Var5 = q03Var;
                        boolean zM6070f4 = zM6070f3 | k93Var2.m6070f(q03Var5);
                        q03 q03Var6 = q03Var2;
                        boolean zM6070f5 = zM6070f4 | k93Var2.m6070f(q03Var6);
                        q03 q03Var7 = q03Var3;
                        boolean zM6070f6 = zM6070f5 | k93Var2.m6070f(q03Var7);
                        Object objM6051Q = k93Var2.m6051Q();
                        C0769up c0769up = ti1.f33974a;
                        if (zM6070f6 || objM6051Q == c0769up) {
                            Long l2 = jj2Var2.f16295d;
                            List list5 = jj2Var2.f16299h;
                            int i4 = jj2Var2.f16294c;
                            long jLongValue = (l2 != null ? l2.longValue() : 0L) / 60;
                            sw8 sw8VarM11787f = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, String.valueOf(i4), 82.0f, 380.0f, 1, -0.08f, q03Var6, p13.f26605q, 2048);
                            sw8 sw8VarM11787f2 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, jd4.m5641b(mc4.f21209A5, new Object[0]), 46.0f, 350.0f, 2, -0.08f, null, null, 3584);
                            sw8 sw8VarM11787f3 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, jd4.m5641b(mc4.f21224B5, new Object[0]), 55.0f, 360.0f, 1, -0.08f, null, null, 3584);
                            sw8 sw8VarM11787f4 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, jd4.m5641b(mc4.f21239C5, new Object[0]), 55.0f, 360.0f, 1, -0.08f, null, null, 3584);
                            sw8 sw8VarM11786e = x11.m11786e(e42Var2, fMo859r0, zw8Var, jd4.m5641b(mc4.f21254D5, new Object[0]), 55.0f, 360.0f, 1, -0.08f, q03Var7, p13.f26606r, jo7.m5801h(4279184383L));
                            zw8Var = zw8Var;
                            q03Var4 = q03Var7;
                            fMo859r0 = fMo859r0;
                            e42Var2 = e42Var2;
                            List listM13005E = zl5.m13005E(sw8VarM11787f3, sw8VarM11787f4, sw8VarM11786e);
                            q03Var5 = q03Var5;
                            sw8 sw8VarM11787f5 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, jd4.m5642c(jLongValue, mc4.f21269E5, mc4.f21284F5, mc4.f21299G5, new Object[0]), 32.0f, 360.0f, 1, -0.08f, null, null, 3584);
                            sw8 sw8VarM11787f6 = jj2Var2.f16296e ? x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, jd4.m5641b(mc4.f21314H5, new Object[0]), 16.0f, 0.0f, 0, 0.0f, null, null, 4032) : null;
                            s04 s04Var = new s04(0, 9, 1);
                            ArrayList arrayList = new ArrayList(yb1.m12566V(s04Var, 10));
                            Iterator it = s04Var.iterator();
                            while (((r04) it).f29677k) {
                                arrayList.add(x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, String.valueOf(((l04) it).nextInt()), 62.0f, 120.0f, 1, 0.0f, q03Var6, p13.f26605q, 2048));
                            }
                            String strM3686o = fv7.m3686o(jLongValue);
                            sw8 sw8VarM11787f7 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, jd4.m5641b(mc4.f21329I5, new Object[0]), 18.0f, 0.0f, 0, 0.0f, null, null, 4032);
                            ff2 ff2Var = (ff2) xb1.m12060k0(list5);
                            sw8 sw8VarM11787f8 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, (ff2Var == null || (str2 = ff2Var.f9301b) == null) ? "" : str2, 32.0f, 356.0f, 2, 0.0f, null, null, 3840);
                            ff2 ff2Var2 = (ff2) xb1.m12060k0(list5);
                            if (ff2Var2 == null) {
                                str = "";
                            } else {
                                Long l3 = ff2Var2.f9305f;
                                if (l3 == null) {
                                    l = (Long) jj2Var2.f16293b.get(ff2Var2.f9300a);
                                    if (l == null || l.longValue() < 0) {
                                        l = null;
                                    }
                                } else {
                                    l = l3;
                                }
                                if (l == null) {
                                    Long l4 = ff2Var2.f9304e;
                                    strM5641b = l4 != null ? fw8.m3707b(l4.longValue()) : null;
                                    if (strM5641b == null) {
                                        str = "";
                                    }
                                } else {
                                    long jLongValue2 = l.longValue();
                                    strM5641b = jd4.m5641b(mc4.f21831p8, (1 > jLongValue2 || jLongValue2 >= 60) ? fv7.m3686o(l.longValue() / 60) : "<1");
                                    if (l3 == null) {
                                        strM5641b = wv8.m11686e("≈ ", strM5641b);
                                    }
                                }
                                str = strM5641b;
                            }
                            sw8 sw8VarM11787f9 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, str, 18.0f, 0.0f, 0, 0.0f, null, null, 4032);
                            ArrayList arrayList2 = new ArrayList(yb1.m12566V(list4, 10));
                            for (Iterator it2 = list4.iterator(); it2.hasNext(); it2 = it2) {
                                int i5 = ((wj2) it2.next()).f38839d;
                                arrayList2.add(x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, i5 == 1 ? jd4.m5641b(mc4.f21344J5, new Object[0]) : jd4.m5641b(mc4.f21359K5, Integer.valueOf(i5)), 18.0f, 0.0f, 0, 0.0f, null, null, 4032));
                            }
                            ArrayList arrayList3 = new ArrayList(yb1.m12566V(list4, 10));
                            Iterator it3 = list4.iterator();
                            while (it3.hasNext()) {
                                String str4 = ((wj2) it3.next()).f38837b;
                                float f2 = 32.0f;
                                sw8 sw8VarM11787f10 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, str4, 32.0f, 356.0f, 2, -0.035f, null, null, 3584);
                                while (sw8VarM11787f10.m9952e() && f2 > 24.0f) {
                                    f2 -= 1.0f;
                                    sw8VarM11787f10 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, str4, f2, 356.0f, 2, -0.035f, null, null, 3584);
                                }
                                arrayList3.add(sw8VarM11787f10);
                            }
                            ArrayList arrayList4 = new ArrayList(yb1.m12566V(list4, 10));
                            Iterator it4 = list4.iterator();
                            while (it4.hasNext()) {
                                arrayList4.add(x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, ((wj2) it4.next()).f38838c, 18.0f, 0.0f, 0, 0.0f, null, null, 4032));
                            }
                            ArrayList arrayList5 = new ArrayList(yb1.m12566V(list4, 10));
                            Iterator it5 = list4.iterator();
                            while (it5.hasNext()) {
                                Long l5 = ((wj2) it5.next()).f38840e;
                                String strM3707b = l5 != null ? fw8.m3707b(l5.longValue()) : null;
                                arrayList5.add(x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, strM3707b == null ? "" : strM3707b, 18.0f, 0.0f, 0, 0.0f, null, null, 4032));
                            }
                            sw8 sw8VarM11787f11 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, ml1.m7224l("Lane Echo ", nl8.m7638K0(String.valueOf(i4)), "’"), 17.0f, 0.0f, 0, 0.0f, null, null, 4032);
                            sw8 sw8VarM11787f12 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, jd4.m5641b(mc4.f21374L5, new Object[0]), 18.0f, 180.0f, 0, 0.0f, null, null, 3968);
                            sw8 sw8VarM11787f13 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, jd4.m5641b(mc4.f21389M5, new Object[0]), 34.0f, 356.0f, 0, 0.0f, null, null, 3968);
                            ArrayList arrayList6 = new ArrayList(yb1.m12566V(list4, 10));
                            Iterator it6 = list4.iterator();
                            while (it6.hasNext()) {
                                String str5 = ((wj2) it6.next()).f38837b;
                                float f3 = 22.0f;
                                sw8 sw8VarM11787f14 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, str5, 22.0f, 232.0f, 2, 0.0f, null, null, 3840);
                                while (sw8VarM11787f14.m9952e() && f3 > 18.0f) {
                                    f3 -= 1.0f;
                                    sw8VarM11787f14 = x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, str5, f3, 232.0f, 2, 0.0f, null, null, 3840);
                                }
                                arrayList6.add(sw8VarM11787f14);
                            }
                            ArrayList arrayList7 = new ArrayList(yb1.m12566V(list4, 10));
                            Iterator it7 = list4.iterator();
                            while (it7.hasNext()) {
                                arrayList7.add(x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, ((wj2) it7.next()).f38838c, 14.0f, 232.0f, 0, 0.0f, null, null, 3968));
                            }
                            ArrayList arrayList8 = new ArrayList(yb1.m12566V(list4, 10));
                            Iterator it8 = list4.iterator();
                            while (it8.hasNext()) {
                                arrayList8.add(x11.m11787f(q03Var5, e42Var2, fMo859r0, zw8Var, nl8.m7659u0(2, String.valueOf(((wj2) it8.next()).f38839d)), 13.0f, 40.0f, 1, -0.08f, q03Var6, p13.f26605q, 2048));
                            }
                            objM6051Q = new bp2(sw8VarM11787f, sw8VarM11787f2, listM13005E, sw8VarM11787f5, sw8VarM11787f6, arrayList, strM3686o, sw8VarM11787f7, sw8VarM11787f8, sw8VarM11787f9, arrayList2, arrayList3, arrayList4, arrayList5, sw8VarM11787f11, sw8VarM11787f12, sw8VarM11787f13, arrayList6, arrayList7, arrayList8);
                            k93Var2.m6083l0(objM6051Q);
                        } else {
                            q03Var4 = q03Var7;
                        }
                        bp2 bp2Var = (bp2) objM6051Q;
                        boolean zM6070f7 = k93Var2.m6070f(language) | k93Var2.m6064c(fMo859r0) | k93Var2.m6070f(zw8Var) | k93Var2.m6070f(q03Var5) | k93Var2.m6070f(q03Var4);
                        Object objM6051Q2 = k93Var2.m6051Q();
                        if (zM6070f7 || objM6051Q2 == c0769up) {
                            e42 e42Var3 = e42Var2;
                            q03 q03Var8 = q03Var4;
                            objM6051Q2 = new pi8(zl5.m13005E(zl5.m13005E(x11.m11788g(e42Var3, q03Var8, fMo859r0, zw8Var, jd4.m5641b(mc4.f21404N5, new Object[0]), 72.0f), x11.m11788g(e42Var3, q03Var8, fMo859r0, zw8Var, jd4.m5641b(mc4.f21419O5, new Object[0]), 96.0f)), zl5.m13005E(x11.m11788g(e42Var3, q03Var8, fMo859r0, zw8Var, jd4.m5641b(mc4.f21434P5, new Object[0]), 57.0f), x11.m11788g(e42Var3, q03Var8, fMo859r0, zw8Var, jd4.m5641b(mc4.f21449Q5, new Object[0]), 96.0f))));
                            k93Var2.m6083l0(objM6051Q2);
                        }
                        pi8 pi8Var = (pi8) objM6051Q2;
                        int i6 = qf2.f28699d;
                        int i7 = lf1.f19662f;
                        Map map2 = map;
                        map2.getClass();
                        k93Var2.m6065c0(1007699175);
                        qf2 qf2Var2 = qf2Var;
                        lf1 lf1Var2 = lf1Var;
                        if (qf2Var2 != null) {
                            final jj2 jj2Var3 = qf2Var2.f28700a;
                            final e42 e42Var4 = (e42) k93Var2.m6078j(oj1.f25525h);
                            final zw8 zw8VarM4226E2 = gp4.m4226E(100, 6, 0, k93Var2);
                            List listAsList4 = Arrays.asList(r00.m9085f((b13) i03.f13577e.getValue(), new p13(750), k93Var2));
                            listAsList4.getClass();
                            q03 q03Var9 = new q03(listAsList4);
                            List listAsList5 = Arrays.asList(r00.m9085f((b13) i03.f13573a.getValue(), p13.f26606r, k93Var2));
                            listAsList5.getClass();
                            q03 q03Var10 = new q03(listAsList5);
                            List listAsList6 = Arrays.asList(r00.m9085f((b13) i03.f13574b.getValue(), p13.f26605q, k93Var2));
                            listAsList6.getClass();
                            final q03 q03Var11 = new q03(listAsList6);
                            String language2 = ((EnumC0629qy) k93Var2.m6078j(ec4.f7506a)).f29552i;
                            if (language2 == null) {
                                language2 = i46.f13744a.m7926y().m1318a().f1636a.getLanguage();
                            }
                            boolean zM6070f8 = k93Var2.m6070f(language2) | k93Var2.m6070f(jj2Var3) | k93Var2.m6066d(0) | k93Var2.m6066d(1) | k93Var2.m6070f(qf2Var2.f28702c) | k93Var2.m6064c(fMo859r0) | k93Var2.m6070f(q03Var9) | k93Var2.m6070f(q03Var10) | k93Var2.m6070f(q03Var11);
                            Object objM6051Q3 = k93Var2.m6051Q();
                            if (zM6070f8 || objM6051Q3 == c0769up) {
                                ArrayList arrayList9 = new ArrayList();
                                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                                ArrayList arrayList10 = jj2Var3.f16298g;
                                LinkedHashMap linkedHashMap2 = jj2Var3.f16297f;
                                int i8 = jj2Var3.f16294c;
                                List list6 = jj2Var3.f16300i;
                                if2 if2Var = (if2) xb1.m12060k0(arrayList10);
                                float f4 = fMo859r0;
                                l14.m6446A(q03Var9, arrayList9, linkedHashMap, e42Var4, f4, zw8VarM4226E2, "who", jd4.m5641b(mc4.f21780m5, new Object[0]), 54.0f, 0.0f, 0, q03Var10, 1536);
                                l14.m6446A(q03Var9, arrayList9, linkedHashMap, e42Var4, f4, zw8VarM4226E2, "artist-category", jd4.m5641b(mc4.f21796n5, new Object[0]), 17.0f, 0.0f, 0, null, 3584);
                                String str6 = if2Var != null ? if2Var.f14472b : null;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                l14.m6446A(q03Var9, arrayList9, linkedHashMap, e42Var4, f4, zw8VarM4226E2, "artist-name", str6, 34.0f, 0.0f, 0, null, 3584);
                                if (if2Var == null) {
                                    strM5641b2 = null;
                                    if (strM5641b2 == null) {
                                        strM5641b2 = "";
                                    }
                                } else {
                                    Long l6 = if2Var.f14474d;
                                    if (l6 != null) {
                                        strM5641b2 = fw8.m3707b(l6.longValue());
                                    } else {
                                        Long l7 = if2Var.f14475e;
                                        if (l7 != null) {
                                            strM5641b2 = jd4.m5641b(mc4.f21831p8, fv7.m3686o(l7.longValue() / 60));
                                        } else {
                                            strM5641b2 = null;
                                        }
                                        if (strM5641b2 == null) {
                                            strM5641b2 = "";
                                        }
                                    }
                                }
                                l14.m6446A(q03Var9, arrayList9, linkedHashMap, e42Var4, f4, zw8VarM4226E2, "artist-fact", strM5641b2, 18.0f, 0.0f, 0, null, 3584);
                                q03 q03Var12 = q03Var9;
                                float f5 = f4;
                                if (!list6.isEmpty()) {
                                    if (list6.size() == 12) {
                                        mc4 mc4Var2 = mc4.f21812o5;
                                        strM5641b3 = fw8.m3706a(1) + " — " + fw8.m3706a(12) + " · " + i8;
                                        mc4Var = mc4Var2;
                                    } else {
                                        mc4Var = mc4.f21828p5;
                                        strM5641b3 = jd4.m5641b(mc4.f21844q5, Integer.valueOf(list6.size()));
                                    }
                                    l14.m6446A(q03Var12, arrayList9, linkedHashMap, e42Var4, f5, zw8VarM4226E2, "months-heading", jd4.m5641b(mc4Var, new Object[0]), 30.0f, 0.0f, 0, null, 3584);
                                    l14.m6446A(q03Var12, arrayList9, linkedHashMap, e42Var4, f5, zw8VarM4226E2, "months-coverage", strM5641b3, 16.0f, 356.0f, 1, null, 2048);
                                    q03Var12 = q03Var12;
                                    f5 = f5;
                                    int i9 = 0;
                                    for (Iterator it9 = list6.iterator(); it9.hasNext(); it9 = it9) {
                                        Object next = it9.next();
                                        int i10 = i9 + 1;
                                        if (i9 < 0) {
                                            zl5.m13018R();
                                            throw null;
                                        }
                                        ah2 ah2Var = (ah2) next;
                                        float f6 = f5;
                                        q03 q03Var13 = q03Var12;
                                        l14.m6446A(q03Var13, arrayList9, linkedHashMap, e42Var4, f6, zw8VarM4226E2, ov6.m8185m(i9, "month-"), fw8.m3706a(ah2Var.f774a), 16.0f, 200.0f, 1, null, 2048);
                                        l14.m6446A(q03Var13, arrayList9, linkedHashMap, e42Var4, f6, zw8VarM4226E2, ov6.m8185m(i9, "month-full-"), ((if2) s05.m9516o(ah2Var.f775b, linkedHashMap2)).f14472b, 26.0f, 356.0f, 2, null, 2048);
                                        i9 = i10;
                                        q03Var12 = q03Var13;
                                        f5 = f6;
                                    }
                                }
                                final float f7 = f5;
                                q03 q03Var14 = q03Var12;
                                l14.m6446A(q03Var14, arrayList9, linkedHashMap, e42Var4, f7, zw8VarM4226E2, "new-heading", jd4.m5641b(mc4.f21860r5, new Object[0]), 38.0f, 0.0f, 0, q03Var10, 1536);
                                xf2 xf2Var = (xf2) xb1.m12060k0(jj2Var3.f16303l);
                                if2 if2Var2 = (if2) linkedHashMap2.get(xf2Var != null ? xf2Var.f40225a : null);
                                String str7 = if2Var2 != null ? if2Var2.f14472b : null;
                                if (str7 == null) {
                                    str7 = "";
                                }
                                l14.m6446A(q03Var14, arrayList9, linkedHashMap, e42Var4, f7, zw8VarM4226E2, "discovery-name", str7, 32.0f, 0.0f, 0, null, 3584);
                                l14.m6446A(q03Var14, arrayList9, linkedHashMap, e42Var4, f7, zw8VarM4226E2, "discovery-subtitle", jd4.m5641b(mc4.f21876s5, Integer.valueOf(i8)), 16.0f, 0.0f, 0, null, 3584);
                                wj2 wj2Var = jj2Var3.f16305n;
                                l14.m6446A(q03Var14, arrayList9, linkedHashMap, e42Var4, f7, zw8VarM4226E2, "memory-heading", jd4.m5641b(mc4.f21908u5, new Object[0]), 36.0f, 0.0f, 0, q03Var10, 1536);
                                String str8 = wj2Var != null ? wj2Var.f38837b : null;
                                l14.m6446A(q03Var14, arrayList9, linkedHashMap, e42Var4, f7, zw8VarM4226E2, "memory-title", str8 != null ? str8 : "", 34.0f, 0.0f, 0, null, 3584);
                                if (wj2Var != null) {
                                    str3 = wj2Var.f38838c;
                                    if (nl8.m7654p0(str3)) {
                                        str3 = null;
                                    }
                                } else {
                                    str3 = null;
                                }
                                ug2 ug2Var = jj2Var3.f16292a.f32287q;
                                l14.m6446A(q03Var14, arrayList9, linkedHashMap, e42Var4, f7, zw8VarM4226E2, "memory-fact", xb1.m12066q0(r00.m9055G(new String[]{str3, ug2Var != null ? jd4.m5641b(mc4.f21923v5, fv7.m3686o(ug2Var.f35637b)) : null}), " · ", null, null, null, 62), 22.0f, 0.0f, 0, null, 3584);
                                arrayList9.add(new if1(36.0f, linkedHashMap, "winter-title-0", jd4.m5641b(mc4.f21938w5, new Object[0]), e42Var4, q03Var10, 356.0f, f7, zw8VarM4226E2, 1));
                                arrayList9.add(new if1(36.0f, linkedHashMap, "winter-title-1", jd4.m5641b(mc4.f21953x5, new Object[0]), e42Var4, q03Var10, 356.0f, f7, zw8VarM4226E2, 1));
                                l14.m6446A(q03Var14, arrayList9, linkedHashMap, e42Var4, f7, zw8VarM4226E2, "winter-signature", jd4.m5641b(mc4.f21968y5, new Object[0]), 15.0f, 356.0f, 1, null, 2048);
                                l14.m6446A(q03Var14, arrayList9, linkedHashMap, e42Var4, f7, zw8VarM4226E2, "final-brand", "Lane Echo", 22.0f, 356.0f, 1, null, 2048);
                                arrayList9.add(new w73() { // from class: hf1
                                    @Override // p000.w73
                                    /* JADX INFO: renamed from: b */
                                    public final Object mo240b() {
                                        C0699st c0699st = new C0699st(String.valueOf(jj2Var3.f16294c));
                                        long j = bc1.f2451e;
                                        float f8 = f7;
                                        linkedHashMap.put("final-year", zw8.m13150b(zw8VarM4226E2, c0699st, new lx8(j, e42Var4.mo852U(82.0f * f8), null, new k13(0), q03Var11, qu4.m8963s(-0.08f, 8589934592L), null, null, 0, 0, 0L, null, 16777036), 0, false, 1, ol1.m8072b(0, (int) (380.0f * f8), 0, 0, 13), null, null, null, 1964));
                                        return dc9.f5870a;
                                    }
                                });
                                fMo859r0 = f7;
                                arrayList9.add(new if1(32.0f, linkedHashMap, "final-phrase", jd4.m5641b(mc4.f21983z5, new Object[0]), e42Var4, q03Var10, 356.0f, f7, zw8VarM4226E2, 1));
                                objM6051Q3 = new ox5(linkedHashMap, arrayList9);
                                k93Var2.m6083l0(objM6051Q3);
                            }
                            ox5 ox5Var = (ox5) objM6051Q3;
                            boolean zM6070f9 = k93Var2.m6070f(ox5Var);
                            Object objM6051Q4 = k93Var2.m6051Q();
                            if (zM6070f9 || objM6051Q4 == c0769up) {
                                objM6051Q4 = i15.m4847q(null);
                                k93Var2.m6083l0(objM6051Q4);
                            }
                            ef5 ef5Var = (ef5) objM6051Q4;
                            boolean zM6074h = k93Var2.m6074h(ox5Var) | k93Var2.m6070f(ef5Var);
                            Object objM6051Q5 = k93Var2.m6051Q();
                            if (zM6074h || objM6051Q5 == c0769up) {
                                objM6051Q5 = new C0594q(ox5Var, ef5Var, null, (byte) 23);
                                k93Var2.m6083l0(objM6051Q5);
                            }
                            ni0.m7556k((m83) objM6051Q5, k93Var2, ox5Var);
                            Map map3 = (Map) ef5Var.getValue();
                            if (map3 == null) {
                                k93Var2.m6090p(false);
                                i3 = 0;
                                f = fMo859r0;
                                gf1Var = null;
                            } else {
                                w73 w73Var2 = w73Var;
                                boolean zM6070f10 = k93Var2.m6070f(w73Var2);
                                Object objM6051Q6 = k93Var2.m6051Q();
                                if (zM6070f10 || objM6051Q6 == c0769up) {
                                    objM6051Q6 = new C0346jb(w73Var2, (byte) 4);
                                    k93Var2.m6083l0(objM6051Q6);
                                }
                                ni0.m7568q((w73) objM6051Q6, k93Var2);
                                boolean zM6070f11 = k93Var2.m6070f(qf2Var2) | k93Var2.m6070f(lf1Var2) | k93Var2.m6070f(map2) | k93Var2.m6064c(fMo859r0) | k93Var2.m6070f(map3);
                                Object objM6051Q7 = k93Var2.m6051Q();
                                if (zM6070f11 || objM6051Q7 == c0769up) {
                                    g05 g05Var = new g05();
                                    Set setKeySet = map2.keySet();
                                    g05 g05Var2 = jj2Var3.f16308q;
                                    setKeySet.getClass();
                                    List list7 = jj2Var3.f16299h;
                                    ArrayList arrayList11 = new ArrayList(yb1.m12566V(list7, 10));
                                    for (Iterator it10 = list7.iterator(); it10.hasNext(); it10 = it10) {
                                        arrayList11.add("album:" + ((ff2) it10.next()).f9300a);
                                    }
                                    List list8 = jj2Var3.f16307p;
                                    ArrayList arrayList12 = new ArrayList(yb1.m12566V(list8, 10));
                                    Iterator it11 = list8.iterator();
                                    while (it11.hasNext()) {
                                        arrayList12.add(((wj2) it11.next()).f38841f);
                                    }
                                    ArrayList arrayListM12073x0 = xb1.m12073x0(xb1.m12073x0(zl5.m13005E(xb1.m12060k0(arrayList11), xb1.m12061l0(1, arrayList12), xb1.m12061l0(2, arrayList12)), arrayList12), arrayList11);
                                    wj2 wj2Var2 = jj2Var3.f16305n;
                                    ArrayList arrayListM12056g0 = xb1.m12056g0(xb1.m12074y0(arrayListM12073x0, wj2Var2 != null ? wj2Var2.f38841f : null));
                                    ArrayList arrayList13 = new ArrayList();
                                    int size = arrayListM12056g0.size();
                                    int i11 = 0;
                                    while (i11 < size) {
                                        Object obj4 = arrayListM12056g0.get(i11);
                                        i11++;
                                        ArrayList arrayList14 = arrayListM12056g0;
                                        String str9 = (String) obj4;
                                        if (setKeySet.contains(str9) && g05Var2.containsKey(str9)) {
                                            arrayList13.add(obj4);
                                        }
                                        arrayListM12056g0 = arrayList14;
                                    }
                                    HashSet hashSet = new HashSet();
                                    ArrayList arrayList15 = new ArrayList();
                                    int size2 = arrayList13.size();
                                    int i12 = 0;
                                    while (i12 < size2) {
                                        Object obj5 = arrayList13.get(i12);
                                        i12++;
                                        ArrayList arrayList16 = arrayList13;
                                        if (hashSet.add(((ng2) s05.m9516o((String) obj5, g05Var2)).f23780a)) {
                                            arrayList15.add(obj5);
                                        }
                                        arrayList13 = arrayList16;
                                    }
                                    int i13 = 0;
                                    for (Object obj6 : xb1.m12033M0(arrayList15, 3)) {
                                        int i14 = i13 + 1;
                                        if (i13 < 0) {
                                            zl5.m13018R();
                                            throw null;
                                        }
                                        g05Var.put(ov6.m8185m(i13, "final-art-"), s05.m9516o((String) obj6, map2));
                                        i13 = i14;
                                    }
                                    float f8 = fMo859r0;
                                    gf1 gf1Var2 = new gf1(qf2Var2, lf1Var2, map3, s05.m9527z(s05.m9527z(map2, qf2Var2.f28701b), g05Var.m3887c()), f8);
                                    lf1Var2 = lf1Var2;
                                    f = f8;
                                    k93Var2.m6083l0(gf1Var2);
                                    objM6051Q7 = gf1Var2;
                                } else {
                                    f = fMo859r0;
                                }
                                i3 = 0;
                                k93Var2.m6090p(false);
                                gf1Var = (gf1) objM6051Q7;
                            }
                        } else {
                            linkedHashSet = linkedHashSet;
                            f = fMo859r0;
                            i3 = 0;
                            k93Var2.m6090p(false);
                            gf1Var = null;
                        }
                        boolean zM6070f12 = k93Var2.m6070f(bp2Var);
                        List list9 = list2;
                        boolean zM6070f13 = zM6070f12 | k93Var2.m6070f(list9);
                        List list10 = list3;
                        LinkedHashSet linkedHashSet2 = linkedHashSet;
                        boolean zM6070f14 = zM6070f13 | k93Var2.m6070f(list10) | k93Var2.m6070f(pi8Var) | k93Var2.m6066d(i3) | k93Var2.m6070f(gf1Var) | k93Var2.m6070f(lf1Var2) | k93Var2.m6070f(linkedHashSet2);
                        Object objM6051Q8 = k93Var2.m6051Q();
                        if (zM6070f14 || objM6051Q8 == c0769up) {
                            xo2 xo2Var = new xo2(bp2Var, list9, list10, pi8Var, gf1Var, lf1Var2, linkedHashSet2);
                            k93Var2.m6083l0(xo2Var);
                            objM6051Q8 = xo2Var;
                        }
                        final xo2 xo2Var2 = (xo2) objM6051Q8;
                        ob5 ob5VarM7960d = ob8.m7960d(lb5.f19503i, 1.0f);
                        final jg8 jg8Var3 = jg8Var;
                        boolean zM6070f15 = k93Var2.m6070f(jg8Var3) | k93Var2.m6074h(xo2Var2);
                        final dp2 dp2Var2 = dp2Var;
                        boolean zM6074h2 = zM6070f15 | k93Var2.m6074h(dp2Var2) | k93Var2.m6064c(f);
                        final boolean z3 = z;
                        boolean zM6072g = zM6074h2 | k93Var2.m6072g(z3);
                        final boolean z4 = z2;
                        boolean zM6072g2 = zM6072g | k93Var2.m6072g(z4);
                        final jg8 jg8Var4 = jg8Var2;
                        boolean zM6070f16 = zM6072g2 | k93Var2.m6070f(jg8Var4);
                        Object objM6051Q9 = k93Var2.m6051Q();
                        if (zM6070f16 || objM6051Q9 == c0769up) {
                            final float f9 = f;
                            y73 y73Var = new y73() { // from class: ap2
                                /* JADX WARN: Code duplicated, block: B:43:0x0143  */
                                /* JADX WARN: Code duplicated, block: B:45:0x0147  */
                                /* JADX WARN: Code duplicated, block: B:51:0x0175  */
                                /* JADX WARN: Code duplicated, block: B:53:0x0181  */
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj7) throws Throwable {
                                    float f10;
                                    int iM12258h;
                                    float fM1992a;
                                    float f11;
                                    long j;
                                    md2 md2Var = (md2) obj7;
                                    md2Var.getClass();
                                    jg8Var3.getValue();
                                    float fFloatValue = ((Number) jg8Var4.getValue()).floatValue();
                                    xo2 xo2Var3 = xo2Var2;
                                    C0617qm c0617qm = xo2Var3.f40697i;
                                    lf1 lf1Var3 = xo2Var3.f40694f;
                                    float f12 = lf1Var3.f19664b;
                                    dp2 dp2Var3 = dp2Var2;
                                    dp2Var3.getClass();
                                    xo2Var3.f40703o = 1.0f;
                                    boolean z5 = dp2Var3.f6482h;
                                    float f13 = f9;
                                    boolean z6 = z4;
                                    if (z5) {
                                        oa1 oa1Var = cp2.f4899a;
                                        float fM1992a2 = cp2.m1992a(dp2Var3.f6481g, 0.0f, dp2Var3.m2435a());
                                        if (z6) {
                                            xo2Var3.f40703o = 1.0f - fM1992a2;
                                            float f14 = dp2Var3.f6479e;
                                            xo2Var3.m12259i(md2Var, f14 >= f12 ? lf1Var3.m6796e(f14) : xo2Var3.m12257g(xo2Var3.m12258h(f14)), f13);
                                            xo2Var3.f40703o = fM1992a2;
                                            xo2Var3.m12259i(md2Var, dp2Var3.f6480f, f13);
                                            f11 = 1.0f;
                                        } else {
                                            oa1 oa1VarMo194y0 = md2Var.mo194y0();
                                            long jM7889E = oa1VarMo194y0.m7889E();
                                            oa1VarMo194y0.m7923v().mo9341i();
                                            try {
                                                ct7 ct7Var = (ct7) oa1VarMo194y0.f25076j;
                                                ct7Var.m2131x((-430.0f) * fM1992a2 * (dp2Var3.f6480f >= dp2Var3.f6479e ? 1.0f : -1.0f) * f13, 0.0f);
                                                float f15 = 0.04f * fM1992a2;
                                                float f16 = 1.0f - f15;
                                                float f17 = 200.0f * f13;
                                                float f18 = 400.0f * f13;
                                                try {
                                                    ct7Var.m2128u((((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f18)) & 4294967295L), f16, f16);
                                                    xo2Var3.m12259i(md2Var, dp2Var3.m2437c(), f13);
                                                    oa1VarMo194y0.m7923v().mo9349q();
                                                    oa1VarMo194y0.m7907Y(jM7889E);
                                                    oa1 oa1VarMo194y1 = md2Var.mo194y0();
                                                    long jM7889E2 = oa1VarMo194y1.m7889E();
                                                    oa1VarMo194y1.m7923v().mo9341i();
                                                    try {
                                                        ct7 ct7Var2 = (ct7) oa1VarMo194y1.f25076j;
                                                        ct7Var2.m2131x((1.0f - fM1992a2) * 430.0f * (dp2Var3.f6480f >= dp2Var3.f6479e ? 1.0f : -1.0f) * f13, 0.0f);
                                                        float f19 = f15 + 0.96f;
                                                        ct7Var2.m2128u((((long) Float.floatToRawIntBits(f18)) & 4294967295L) | (((long) Float.floatToRawIntBits(f17)) << 32), f19, f19);
                                                        xo2Var3.m12259i(md2Var, dp2Var3.f6480f, f13);
                                                        ov6.m8194v(oa1VarMo194y1, jM7889E2);
                                                        f11 = 1.0f;
                                                    } catch (Throwable th) {
                                                        ov6.m8194v(oa1VarMo194y1, jM7889E2);
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    j = jM7889E;
                                                    ov6.m8194v(oa1VarMo194y0, j);
                                                    throw th;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                j = jM7889E;
                                            }
                                        }
                                    } else if (z6) {
                                        float f20 = dp2Var3.f6478d;
                                        if (f20 >= f12) {
                                            gf1 gf1Var3 = xo2Var3.f40693e;
                                            if (gf1Var3 != null) {
                                                gf1Var3.m4063d(f20, 1.0f, md2Var, true);
                                                f11 = 1.0f;
                                            }
                                        } else {
                                            f10 = dp2Var3.f6478d;
                                            if (z6) {
                                                iM12258h = xo2Var3.m12258h(f10);
                                                oa1 oa1Var2 = cp2.f4899a;
                                                fM1992a = cp2.m1992a(dp2Var3.f6478d, xo2Var3.m12251a(iM12258h), xo2Var3.m12251a(iM12258h) + 280.0f);
                                                if (iM12258h > 0 && fM1992a < 1.0f) {
                                                    xo2Var3.f40703o = 1.0f - fM1992a;
                                                    xo2Var3.m12259i(md2Var, xo2Var3.m12257g(iM12258h - 1), f13);
                                                }
                                                if (iM12258h == 0) {
                                                    fM1992a = 1.0f;
                                                }
                                                xo2Var3.f40703o = fM1992a;
                                                xo2Var3.m12259i(md2Var, xo2Var3.m12257g(iM12258h), f13);
                                            } else {
                                                xo2Var3.m12259i(md2Var, f10, f13);
                                            }
                                        }
                                        f11 = 1.0f;
                                    } else {
                                        f10 = dp2Var3.f6478d;
                                        if (z6) {
                                            iM12258h = xo2Var3.m12258h(f10);
                                            oa1 oa1Var3 = cp2.f4899a;
                                            fM1992a = cp2.m1992a(dp2Var3.f6478d, xo2Var3.m12251a(iM12258h), xo2Var3.m12251a(iM12258h) + 280.0f);
                                            if (iM12258h > 0) {
                                                xo2Var3.f40703o = 1.0f - fM1992a;
                                                xo2Var3.m12259i(md2Var, xo2Var3.m12257g(iM12258h - 1), f13);
                                            }
                                            if (iM12258h == 0) {
                                                fM1992a = 1.0f;
                                            }
                                            xo2Var3.f40703o = fM1992a;
                                            xo2Var3.m12259i(md2Var, xo2Var3.m12257g(iM12258h), f13);
                                        } else {
                                            xo2Var3.m12259i(md2Var, f10, f13);
                                        }
                                        f11 = 1.0f;
                                    }
                                    xo2Var3.f40703o = f11;
                                    boolean z7 = z3;
                                    if (fFloatValue >= f11) {
                                        xo2Var3.m12253c(dp2Var3.f6478d, f13, md2Var, z7);
                                    } else if (fFloatValue > 0.0f) {
                                        c0617qm.m8757h(fFloatValue);
                                        md2Var.mo194y0().m7923v().mo9350s(s85.m9657d(0L, md2Var.mo7155h()), c0617qm);
                                        xo2Var3.m12253c(dp2Var3.f6478d, f13, md2Var, z7);
                                        md2Var.mo194y0().m7923v().mo9349q();
                                    }
                                    return dc9.f5870a;
                                }
                            };
                            k93Var2.m6083l0(y73Var);
                            objM6051Q9 = y73Var;
                        }
                        z14.m12803a(ob5VarM7960d, (y73) objM6051Q9, k93Var2, 6);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 3078, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(list, list2, list3, dp2Var, jg8Var, jg8Var2, z, z2, qf2Var, lf1Var, map, w73Var, i) { // from class: zo2

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ List f43668j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ List f43669k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ List f43670l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ dp2 f43671m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ jg8 f43672n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ jg8 f43673o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ boolean f43674p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ boolean f43675q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ qf2 f43676r;

                /* JADX INFO: renamed from: s */
                public final /* synthetic */ lf1 f43677s;

                /* JADX INFO: renamed from: t */
                public final /* synthetic */ Map f43678t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ w73 f43679u;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(805535745);
                    x11.m11785d(this.f43667i, this.f43668j, this.f43669k, this.f43670l, this.f43671m, this.f43672n, this.f43673o, this.f43674p, this.f43675q, this.f43676r, this.f43677s, this.f43678t, this.f43679u, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final sw8 m11786e(e42 e42Var, float f, zw8 zw8Var, String str, float f2, float f3, int i, float f4, k03 k03Var, p13 p13Var, long j) {
        return zw8.m13150b(zw8Var, new C0699st(str), new lx8(j, e42Var.mo852U(f2 * f), p13Var, new k13(0), k03Var, qu4.m8963s(f4, 8589934592L), null, null, 0, 0, e42Var.mo852U(1.05f * f2 * f), null, 16645960), 2, i > 1, i, ol1.m8072b(0, (int) (f3 * f), 0, 0, 13), null, null, null, 1952);
    }

    /* JADX INFO: renamed from: f */
    public static sw8 m11787f(k03 k03Var, e42 e42Var, float f, zw8 zw8Var, String str, float f2, float f3, int i, float f4, q03 q03Var, p13 p13Var, int i2) {
        return m11786e(e42Var, f, zw8Var, str, f2, (i2 & 64) != 0 ? 360.0f : f3, (i2 & 128) != 0 ? 1 : i, (i2 & 256) != 0 ? -0.035f : f4, (i2 & 512) != 0 ? k03Var : q03Var, (i2 & 1024) != 0 ? new p13(750) : p13Var, bc1.f2451e);
    }

    /* JADX INFO: renamed from: g */
    public static final sw8 m11788g(e42 e42Var, q03 q03Var, float f, zw8 zw8Var, String str, float f2) {
        zj7 zj7Var = new zj7();
        zj7Var.f43474i = f2;
        sw8 sw8VarM11789h = m11789h(str, e42Var, q03Var, f, zw8Var, zj7Var);
        while (sw8VarM11789h.m9952e()) {
            float f3 = zj7Var.f43474i;
            if (f3 <= 28.0f) {
                break;
            }
            zj7Var.f43474i = f3 - 1.0f;
            sw8VarM11789h = m11789h(str, e42Var, q03Var, f, zw8Var, zj7Var);
        }
        return sw8VarM11789h;
    }

    /* JADX INFO: renamed from: h */
    public static final sw8 m11789h(String str, e42 e42Var, q03 q03Var, float f, zw8 zw8Var, zj7 zj7Var) {
        C0699st c0699st = new C0699st(str);
        p13 p13Var = p13.f26606r;
        return zw8.m13150b(zw8Var, c0699st, new lx8(bc1.f2451e, e42Var.mo852U(zj7Var.f43474i * f), p13Var, new k13(0), q03Var, qu4.m8963s(-0.06f, 8589934592L), null, null, 0, 0, e42Var.mo852U(zj7Var.f43474i * 1.06f * f), null, 16645960), 1, false, 1, ol1.m8072b(0, (int) (348.0f * f), 0, 0, 13), null, null, null, 1952);
    }

    /* JADX INFO: renamed from: i */
    public static final void m11790i(jv3 jv3Var, ob5 ob5Var, y73 y73Var, y73 y73Var2, y73 y73Var3, k93 k93Var, int i) {
        int i2;
        final C0802vl c0802vl;
        jv3Var.getClass();
        ob5Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        y73Var3.getClass();
        k93Var.m6067d0(-1207331422);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6066d(jv3Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(y73Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(y73Var3) ? 16384 : 8192;
        }
        final byte b = 0;
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            ef5 ef5VarM4851u = i15.m4851u(y73Var, k93Var);
            ef5 ef5VarM4851u2 = i15.m4851u(y73Var2, k93Var);
            ef5 ef5VarM4851u3 = i15.m4851u(y73Var3, k93Var);
            Object objMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
            k93Var.m6061a0(-604308041, jv3Var);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new C0802vl();
                k93Var.m6083l0(objM6051Q);
            }
            final C0802vl c0802vl2 = (C0802vl) objM6051Q;
            boolean zM6074h = k93Var.m6074h(c0802vl2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                objM6051Q2 = new y73() { // from class: us3
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) {
                        byte b2 = b;
                        C0802vl c0802vl3 = c0802vl2;
                        switch (b2) {
                            case 0:
                                ((x92) obj2).getClass();
                                return new C0198f9(c0802vl3, (byte) 12);
                            default:
                                FrameLayout frameLayout = (FrameLayout) obj2;
                                frameLayout.getClass();
                                C0913yl c0913yl = c0802vl3.f37232a;
                                if (c0913yl != null) {
                                    c0913yl.m12664a();
                                }
                                c0802vl3.f37232a = null;
                                frameLayout.removeAllViews();
                                return dc9.f5870a;
                        }
                    }
                };
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7542b(c0802vl2, (y73) objM6051Q2, k93Var);
            boolean zM6074h2 = k93Var.m6074h(c0802vl2) | k93Var.m6074h(objMo1185g);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q3 == obj) {
                objM6051Q3 = new sa3(objMo1185g, c0802vl2, (byte) 8);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7547f(objMo1185g, c0802vl2, (y73) objM6051Q3, k93Var);
            boolean zM6070f = ((i2 & 14) == 4) | k93Var.m6070f(ef5VarM4851u) | k93Var.m6070f(ef5VarM4851u2) | k93Var.m6070f(ef5VarM4851u3) | k93Var.m6074h(c0802vl2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f || objM6051Q4 == obj) {
                Object c0125d9 = new C0125d9((Object) jv3Var, (Object) c0802vl2, ef5VarM4851u, ef5VarM4851u2, ef5VarM4851u3, (byte) 5);
                c0802vl = c0802vl2;
                k93Var.m6083l0(c0125d9);
                objM6051Q4 = c0125d9;
            } else {
                c0802vl = c0802vl2;
            }
            y73 y73Var4 = (y73) objM6051Q4;
            boolean zM6074h3 = k93Var.m6074h(c0802vl);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q5 == obj) {
                final byte b2 = 1;
                objM6051Q5 = new y73() { // from class: us3
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj2) {
                        byte b3 = b2;
                        C0802vl c0802vl3 = c0802vl;
                        switch (b3) {
                            case 0:
                                ((x92) obj2).getClass();
                                return new C0198f9(c0802vl3, (byte) 12);
                            default:
                                FrameLayout frameLayout = (FrameLayout) obj2;
                                frameLayout.getClass();
                                C0913yl c0913yl = c0802vl3.f37232a;
                                if (c0913yl != null) {
                                    c0913yl.m12664a();
                                }
                                c0802vl3.f37232a = null;
                                frameLayout.removeAllViews();
                                return dc9.f5870a;
                        }
                    }
                };
                k93Var.m6083l0(objM6051Q5);
            }
            C0823w5.m11364a(y73Var4, ob5Var, (y73) objM6051Q5, null, k93Var, i2 & 112, 20);
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0830wc(jv3Var, ob5Var, y73Var, y73Var2, y73Var3, i, (byte) 7);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r10v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v12 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r12v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v4 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r13v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v11 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r13v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v13 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r13v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v15 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r16v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v10 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r16v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v11 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r16v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v12 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r16v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v14 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r16v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v15 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r20v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r20v1 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r2v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r55v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r55v0 ??, new type: k93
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
    /* JADX WARN: Failed to calculate best type for var: r56v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r56v0 ??, new type: int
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
    /* JADX WARN: Failed to calculate best type for var: r57v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r57v0 ??, new type: int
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
    /* JADX WARN: Failed to set immutable type for var: r55v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r55v0 ??, new type: k93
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
    /* JADX WARN: Failed to set immutable type for var: r56v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r56v0 ??, new type: int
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
    /* JADX WARN: Failed to set immutable type for var: r57v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r57v0 ??, new type: int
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
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v1 ??, new type: int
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
    /* JADX INFO: renamed from: j */
    public static final void m11791j(p000.ob5 r43, p000.l12 r44, p000.iw5 r45, p000.id8 r46, boolean r47, p000.C0098cl r48, p000.fv7 r49, p000.j12 r50, p000.y73 r51, p000.lx0 r52, p000.ko3 r53, p000.bh1 r54, p000.k93 r55, int r56, int r57) {
        /*
            Method dump skipped, instruction units count: 1255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.x11.m11791j(ob5, l12, iw5, id8, boolean, cl, fv7, j12, y73, lx0, ko3, bh1, k93, int, int):void");
    }

    /* JADX INFO: renamed from: n */
    public static final void m11792n(long j, bv5 bv5Var) {
        if (bv5Var == bv5.f3294i) {
            if (nl1.m7602g(j) == Integer.MAX_VALUE) {
                vy3.m11159c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
            }
        } else {
            if (nl1.m7603h(j) != Integer.MAX_VALUE) {
                return;
            }
            vy3.m11159c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    /* JADX INFO: renamed from: o */
    public static final ArrayList m11793o(List list, Map map) {
        String str;
        list.getClass();
        map.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            c43 c43Var = (c43) obj;
            v27 v27Var = (v27) map.get(c43Var.f3686a);
            if (v27Var != null) {
                ue9 ue9Var = v27Var.f36460a;
                if (z14.m12812k(ue9Var.f35569a, c43Var.f3686a) && ue9Var.f35571c && ue9Var.f35572d && ue9Var.f35570b && (str = ue9Var.f35574f) != null && !nl8.m7654p0(str)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    public static final List m11794p(List list, List list2, List list3) {
        return d48.m2229J0(d48.m2228I0(d48.m2223D0(new zu2(d48.m2227H0(d48.m2227H0(new q00(list, (byte) 1), new q00(list3, (byte) 1)), new q00(list2, (byte) 1)), true, new md1((byte) 10))), 100));
    }

    /* JADX INFO: renamed from: q */
    public static w03 m11795q(Context context) {
        ProviderInfo providerInfo;
        u03 u03Var;
        ApplicationInfo applicationInfo;
        C0769up j02Var = Build.VERSION.SDK_INT >= 28 ? new j02((byte) 11) : new C0769up((byte) 11);
        PackageManager packageManager = context.getPackageManager();
        bv4.m1343k(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            u03Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrMo5390v = j02Var.mo5390v(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrMo5390v) {
                    arrayList.add(signature.toByteArray());
                }
                u03Var = new u03(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
                u03Var = null;
            }
        }
        if (u03Var != null) {
            return new w03(new v03(context, u03Var));
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static final ArrayList m11796r(oe9 oe9Var) {
        List<jh3> list = oe9Var.f25270i;
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        for (jh3 jh3Var : list) {
            String str = oe9Var.f25266e;
            if (str == null) {
                str = "";
            }
            arrayList.add(new yi3(jh3Var, str));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s */
    public static final long m11797s(af8 af8Var, long j) {
        af8Var.getClass();
        af8Var.mo286e(j);
        long jMin = Math.min(j, af8Var.mo285b().f33168k);
        af8Var.mo285b().m9979p(jMin);
        return jMin;
    }

    /* JADX INFO: renamed from: t */
    public static final String m11798t(uk5 uk5Var, boolean z) {
        qk5 qk5Var = qk5.f28926i;
        if (z14.m12812k(uk5Var, qk5Var) && z) {
            return jd4.m5641b(mc4.f21325I1, new Object[0]);
        }
        if (z14.m12812k(uk5Var, qk5Var)) {
            return jd4.m5641b(mc4.f21272E8, new Object[0]);
        }
        return ((uk5Var instanceof pk5) && ((pk5) uk5Var).f27406i == 429) ? jd4.m5641b(mc4.f21636cd, new Object[0]) : jd4.m5641b(mc4.f21341J2, new Object[0]);
    }

    /* JADX INFO: renamed from: u */
    public static final b70 m11799u(boolean z) {
        int[] iArr;
        float[] fArr;
        float f = 0.45f;
        if (z) {
            iArr = new int[]{329493, 994303, 3394713, 8759295, 329493, 726072};
            fArr = new float[]{0.45f, 0.48f, 0.7f, 0.2f, 0.12f, 0.05f, 0.86f, 0.96f, 0.5f, 0.63f, 0.1f, 0.9f};
        } else {
            iArr = new int[]{2558741, 15020337, 16741458, 16753034, 4395040, 5969958};
            fArr = new float[]{0.3f, 0.35f, 0.8f, 0.28f, 0.15f, 0.88f, 0.88f, 0.91f, 0.55f, 0.64f, 0.05f, 0.06f};
        }
        float[] fArr2 = new float[24];
        float[] fArr3 = new float[24];
        int i = 0;
        for (int i2 = 6; i < i2; i2 = 6) {
            int i3 = iArr[i];
            float f2 = f;
            float[] fArr4 = fArr;
            double[] dArr = new double[3];
            i70.m4893b(i70.m4895d(((double) ((i3 >> 16) & 255)) / 255.0d), i70.m4895d(((double) ((i3 >> 8) & 255)) / 255.0d), i70.m4895d(((double) (i3 & 255)) / 255.0d), dArr, 0);
            for (int i4 = 0; i4 < 3; i4++) {
                fArr2[(i << 2) + i4] = (float) dArr[i4];
            }
            int i5 = i << 2;
            int i6 = i5 + 3;
            fArr2[i6] = i == 0 ? 0.3f : 0.14f;
            int i7 = i << 1;
            fArr3[i5] = fArr4[i7];
            fArr3[i5 + 1] = fArr4[i7 + 1];
            fArr3[i5 + 2] = f2;
            fArr3[i6] = 0.32f;
            i++;
            fArr = fArr4;
            f = f2;
        }
        return new b70(fArr2, fArr3, new float[]{0.13f, 0.0f, 0.0f, 0.2f}, wn2.f38991i, 0.3d, 0.3d, new double[0]);
    }

    /* JADX INFO: renamed from: v */
    public static fl7 m11800v(u83 u83Var, List list) {
        js3 js3Var = ms3.f22705j;
        j15.m5454j(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            Bundle bundle = (Bundle) list.get(i);
            bundle.getClass();
            Object objApply = u83Var.apply(bundle);
            objApply.getClass();
            int i3 = i2 + 1;
            int iM5258e = is3.m5258e(objArrCopyOf.length, i3);
            if (iM5258e > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
            }
            objArrCopyOf[i2] = objApply;
            i++;
            i2 = i3;
        }
        return ms3.m7320j(i2, objArrCopyOf);
    }

    /* JADX INFO: renamed from: y */
    public static oo1 m11801y(oo1 oo1Var, po1 po1Var) {
        po1Var.getClass();
        if (z14.m12812k(oo1Var.getKey(), po1Var)) {
            return oo1Var;
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static final View m11802z(nb5 nb5Var) {
        ak9 ak9Var = C0823w5.m11355R(nb5Var.f23501i).f33854w;
        View interopView = ak9Var != null ? ak9Var.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        fr2.m3619r("Could not fetch interop view");
        return null;
    }

    /* JADX INFO: renamed from: G */
    public void mo7381G(C0744u0 c0744u0, C0744u0 c0744u1) {
        c0744u0.f34922b = c0744u1;
    }

    /* JADX INFO: renamed from: H */
    public void mo7382H(C0744u0 c0744u0, Thread thread) {
        c0744u0.f34921a = thread;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo7383k(AbstractC0781v0 abstractC0781v0, C0447m0 c0447m0, C0447m0 c0447m1) {
        synchronized (abstractC0781v0) {
            if (abstractC0781v0.f36340j != c0447m0) {
                return false;
            }
            abstractC0781v0.f36340j = c0447m1;
            return true;
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean mo7384l(AbstractC0781v0 abstractC0781v0, Object obj, Object obj2) {
        synchronized (abstractC0781v0) {
            if (abstractC0781v0.f36339i != obj) {
                return false;
            }
            abstractC0781v0.f36339i = obj2;
            return true;
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean mo7385m(AbstractC0781v0 abstractC0781v0, C0744u0 c0744u0, C0744u0 c0744u1) {
        synchronized (abstractC0781v0) {
            if (abstractC0781v0.f36341k != c0744u0) {
                return false;
            }
            abstractC0781v0.f36341k = c0744u1;
            return true;
        }
    }

    /* JADX INFO: renamed from: w */
    public C0447m0 mo7386w(AbstractC0781v0 abstractC0781v0) {
        C0447m0 c0447m0;
        C0447m0 c0447m1 = C0447m0.f20620d;
        synchronized (abstractC0781v0) {
            c0447m0 = abstractC0781v0.f36340j;
            if (c0447m0 != c0447m1) {
                abstractC0781v0.f36340j = c0447m1;
            }
        }
        return c0447m0;
    }

    /* JADX INFO: renamed from: x */
    public C0744u0 mo7387x(AbstractC0781v0 abstractC0781v0) {
        C0744u0 c0744u0;
        C0744u0 c0744u1 = C0744u0.f34920c;
        synchronized (abstractC0781v0) {
            c0744u0 = abstractC0781v0.f36341k;
            if (c0744u0 != c0744u1) {
                abstractC0781v0.f36341k = c0744u1;
            }
        }
        return c0744u0;
    }
}
