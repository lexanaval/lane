package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nv4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f24434a;

    /* JADX INFO: renamed from: b */
    public static pr3 f24435b;

    /* JADX INFO: renamed from: c */
    public static pr3 f24436c;

    /* JADX INFO: renamed from: A */
    public static void m7737A(float f, int i, int i2, int i3, float[] fArr) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6 = i == 0 ? 16800.0f : 30000.0f;
        oa1 oa1Var = cp2.f4899a;
        float f7 = i3;
        float f8 = f7 * 90.0f;
        float f9 = f6 + f8;
        float fM7913i = cp2.f4900b.m7913i(f, f9, 760.0f + f6 + f8);
        if (i == 0) {
            f2 = 91.0f * f7;
            f3 = 310.0f;
        } else {
            f2 = 89.0f * f7;
            f3 = 300.0f;
        }
        float f10 = f2 + f3;
        fArr[0] = 200.0f;
        fArr[1] = f10;
        fArr[2] = 1.0f;
        fArr[3] = 1.0f;
        fArr[4] = 1.0f;
        float f11 = 19900.0f;
        if (i2 == 1) {
            float fM7913i2 = cp2.f4899a.m7913i(f, f9, 950.0f + f6 + f8);
            float f12 = i == 0 ? 18650.0f : 31700.0f;
            if (i == 0) {
                f4 = i2 == 3 ? 21420.0f : 19900.0f;
            } else {
                f4 = 33150.0f;
            }
            float fM1992a = cp2.m1992a(f, f12, f4);
            float f13 = 1.0f - fM7913i2;
            fArr[0] = ((48.0f * f13) + 200.0f) - (650.0f * fM1992a);
            fArr[1] = ((f13 * 90.0f) + f10) - (120.0f * fM1992a);
            fArr[2] = (fM1992a * 0.35f) + (fM7913i2 * 0.28f) + 0.72f;
            fArr[4] = cp2.m1992a(fM7913i2, 0.0f, 0.28f);
        } else if (i2 != 2) {
            float fM7913i3 = i == 0 ? cp2.f4899a.m7913i(f, 19120.0f, 21420.0f) : cp2.f4899a.m7913i(f, 31700.0f, 33150.0f);
            fArr[0] = 200.0f - (512.0f * fM7913i3);
            fArr[1] = f10 - (35.0f * fM7913i3);
            fArr[2] = 1.0f - (fM7913i3 * 0.12f);
            fArr[3] = fM7913i;
        } else {
            float f14 = i == 0 ? (f7 * 85.0f) + 18700.0f : (f7 * 85.0f) + 31700.0f;
            if (i == 0) {
                f5 = i2 == 3 ? 21420.0f : 19900.0f;
            } else {
                f5 = 33150.0f;
            }
            fArr[0] = 200.0f - ((i3 == 0 ? 620.0f : 780.0f) * cp2.m1992a(f, f14, f5));
            fArr[1] = f10;
            fArr[3] = fM7913i;
        }
        if (f >= f6) {
            if (i != 0) {
                f11 = 33150.0f;
            } else if (i2 == 3) {
                f11 = 21420.0f;
            }
            if (f < f11) {
                return;
            }
        }
        fArr[4] = 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0108  */
    /* JADX INFO: renamed from: B */
    public static final Object m7738B(lx5 lx5Var, long j, t04 t04Var, e42 e42Var, ce4 ce4Var, zo8 zo8Var) {
        int i;
        long j2;
        long jM4957f;
        int i2 = (int) (j >> 32);
        if (i2 <= 0 || (i = (int) (j & 4294967295L)) <= 0 || t04Var.m9992d() <= 0 || t04Var.m9990b() <= 0) {
            fr2.m3618q("Failed requirement.");
            return null;
        }
        float f = i2;
        float f2 = i;
        float fMin = Math.min(1.0f, Math.min(112.0f / f, 256.0f / f2));
        int iM5435C = j15.m5435C(f * fMin);
        int i3 = iM5435C < 1 ? 1 : iM5435C;
        int iM5435C2 = j15.m5435C(fMin * f2);
        int i4 = iM5435C2 < 1 ? 1 : iM5435C2;
        float f3 = i3 / f;
        float f4 = i4 / f2;
        uj7 uj7Var = new uj7(t04Var.f33180a * f3, t04Var.f33181b * f4, t04Var.f33182c * f3, t04Var.f33183d * f4);
        float fMin2 = Math.min(1.0f, 112.0f / Math.max(t04Var.m9992d(), t04Var.m9990b()));
        int iM5435C3 = j15.m5435C(t04Var.m9992d() * fMin2);
        if (iM5435C3 < 1) {
            iM5435C3 = 1;
        }
        int iM5435C4 = j15.m5435C(t04Var.m9990b() * fMin2);
        C0765ul c0765ulM13025d = zl5.m13025d(iM5435C3, iM5435C4 >= 1 ? iM5435C4 : 1, 0, 28);
        Bitmap bitmap = c0765ulM13025d.f35826a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bitmap.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap.getHeight())) & 4294967295L);
        long jMo713i = lx5Var.mo713i();
        int i5 = (int) (jMo713i >> 32);
        if (Math.abs(Float.intBitsToFloat(i5)) <= Float.MAX_VALUE) {
            int i6 = (int) (jMo713i & 4294967295L);
            if (Math.abs(Float.intBitsToFloat(i6)) > Float.MAX_VALUE || Float.intBitsToFloat(i5) <= 0.0f || Float.intBitsToFloat(i6) <= 0.0f) {
                j2 = 4294967295L;
                jM4957f = jFloatToRawIntBits;
            } else {
                j2 = 4294967295L;
                jM4957f = ib8.m4957f(Math.max(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) / Float.intBitsToFloat(i5), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) / Float.intBitsToFloat(i6)), jMo713i);
            }
        } else {
            j2 = 4294967295L;
            jM4957f = jFloatToRawIntBits;
        }
        a71 a71Var = new a71();
        C0725ti c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
        z61 z61Var = a71Var.f300i;
        e42 e42Var2 = z61Var.f42957a;
        ce4 ce4Var2 = z61Var.f42958b;
        x61 x61Var = z61Var.f42959c;
        long j3 = z61Var.f42960d;
        z61Var.f42957a = e42Var;
        long j4 = j2;
        z61Var.f42958b = ce4Var;
        z61Var.f42959c = c0725tiM10713a;
        z61Var.f42960d = jFloatToRawIntBits;
        c0725tiM10713a.mo9341i();
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) - Float.intBitsToFloat((int) (jM4957f >> 32))) / 2.0f;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (jFloatToRawIntBits & j4)) - Float.intBitsToFloat((int) (jM4957f & j4))) / 2.0f;
        oa1 oa1Var = a71Var.f301j;
        ((ct7) oa1Var.f25076j).m2131x(fIntBitsToFloat, fIntBitsToFloat2);
        try {
            lx5.m7000h(lx5Var, a71Var, jM4957f, null, 6);
            ((ct7) oa1Var.f25076j).m2131x(-fIntBitsToFloat, -fIntBitsToFloat2);
            c0725tiM10713a.mo9349q();
            z61Var.f42957a = e42Var2;
            z61Var.f42958b = ce4Var2;
            z61Var.f42959c = x61Var;
            z61Var.f42960d = j3;
            return e65.m2782O(p92.f26968a, new ad6(c0765ulM13025d, i3, i4, e42Var, ce4Var, uj7Var, null), zo8Var);
        } catch (Throwable th) {
            ((ct7) oa1Var.f25076j).m2131x(-fIntBitsToFloat, -fIntBitsToFloat2);
            throw th;
        }
    }

    /* JADX INFO: renamed from: C */
    public static q04 m7739C(int i, s04 s04Var) {
        s04Var.getClass();
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            b85.m947q(numValueOf, "Step must be positive, was: ");
            return null;
        }
        int i2 = s04Var.f28185i;
        int i3 = s04Var.f28186j;
        if (s04Var.f28187k <= 0) {
            i = -i;
        }
        return new q04(i2, i3, i);
    }

    /* JADX INFO: renamed from: D */
    public static s04 m7740D(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new s04(i, i2 - 1, 1);
        }
        s04 s04Var = s04.f31383l;
        return s04.f31383l;
    }

    /* JADX INFO: renamed from: E */
    public static int m7741E(int i, int i2) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i3 = i / i2;
        int i4 = i - (i2 * i3);
        if (i4 == 0) {
            return i3;
        }
        int i5 = ((i ^ i2) >> 31) | 1;
        switch (l2a.f19030a[roundingMode.ordinal()]) {
            case 1:
                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
            case 2:
                return i3;
            case 3:
                if (i5 >= 0) {
                    return i3;
                }
                break;
            case 4:
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                if (i5 <= 0) {
                    return i3;
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                int iAbs = Math.abs(i4);
                int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i3;
                }
                if (iAbs2 <= 0) {
                    return i3;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i3 + i5;
    }

    /* JADX INFO: renamed from: a */
    public static final void m7742a(int i, m83 m83Var, k93 k93Var, boolean z) {
        int i2;
        k93Var.m6067d0(-642000585);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6072g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(m83Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Object objM8492a = ps4.m8492a(k93Var);
            if (objM8492a == null) {
                k93Var.m6065c0(1512740606);
                objM8492a = qs4.m8926a(k93Var);
            } else {
                k93Var.m6065c0(1512737723);
            }
            k93Var.m6090p(false);
            if (objM8492a == null) {
                fr2.m3619r("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zM6070f = k93Var.m6070f(objM8492a);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                lj5 lj5Var = objM8492a instanceof lj5 ? (lj5) objM8492a : null;
                s58 s58VarMo6261a = lj5Var != null ? lj5Var.mo6261a() : null;
                vr5 vr5Var = objM8492a instanceof vr5 ? (vr5) objM8492a : null;
                objM6051Q = new xh0(s58VarMo6261a, vr5Var != null ? vr5Var.mo6262b() : null);
                k93Var.m6083l0(objM6051Q);
            }
            Object obj2 = (xh0) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q2);
            }
            zo1 zo1Var = (zo1) objM6051Q2;
            long j = k93Var.f17470T;
            boolean zM6070f2 = k93Var.m6070f(obj2) | k93Var.m6068e(j);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == obj) {
                objM6051Q3 = new ei1(zo1Var, new cv6(j, objM8492a));
                k93Var.m6083l0(objM6051Q3);
            }
            ei1 ei1Var = (ei1) objM6051Q3;
            k93Var.m6065c0(-348514256);
            boolean zM6074h = k93Var.m6074h(ei1Var) | k93Var.m6074h(m83Var);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == obj) {
                objM6051Q4 = new qh5(ei1Var, m83Var, (byte) 27);
                k93Var.m6083l0(objM6051Q4);
            }
            ni0.m7568q((w73) objM6051Q4, k93Var);
            int i3 = i2;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i4 = i3 & 14;
            boolean zM6074h2 = k93Var.m6074h(ei1Var) | (i4 == 4);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q5 == obj) {
                objM6051Q5 = new zh0(ei1Var, z, (byte) 5);
                k93Var.m6083l0(objM6051Q5);
            }
            fy5.m3822k(boolValueOf, ei1Var, null, (y73) objM6051Q5, k93Var, i4);
            boolean zM6074h3 = k93Var.m6074h(obj2) | k93Var.m6074h(ei1Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q6 == obj) {
                objM6051Q6 = new eg6(obj2, ei1Var, (byte) 14);
                k93Var.m6083l0(objM6051Q6);
            }
            ni0.m7547f(obj2, ei1Var, (y73) objM6051Q6, k93Var);
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m20(z, m83Var, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m7743b(w73 w73Var, w73 w73Var2, d67 d67Var, k93 k93Var, int i) {
        d67 d67Var2;
        int i2;
        d67 d67Var3;
        y57 y57Var;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(-1732473664);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6074h(w73Var2) ? 32 : 16) | 128;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    d67 d67Var4 = (d67) x11.m11772I(fk7.m3566a(d67.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                    i2 = i3 & (-897);
                    d67Var3 = d67Var4;
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-897);
                d67Var3 = d67Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(d67Var3.f5588c, k93Var, 0);
            y57 y57Var2 = d67Var3.f5587b;
            ef5 ef5VarM4851u = i15.m4851u(w73Var, k93Var);
            boolean zM6074h = k93Var.m6074h(y57Var2);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6074h || objM6051Q == obj) {
                objM6051Q = new j17(y57Var2, (byte) 1);
                k93Var.m6083l0(objM6051Q);
            }
            fy5.m3817f(d67Var3, null, (y73) objM6051Q, k93Var, 8);
            Boolean boolValueOf = Boolean.valueOf(((z57) ef5VarM3832u.getValue()).f42948r);
            boolean zM6070f = k93Var.m6070f(ef5VarM3832u) | k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                objM6051Q2 = new C0592py(ef5VarM3832u, ef5VarM4851u, null, (byte) 4);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7556k((m83) objM6051Q2, k93Var, boolValueOf);
            Boolean boolValueOf2 = Boolean.valueOf(((z57) ef5VarM3832u.getValue()).f42949s);
            boolean zM6070f2 = k93Var.m6070f(ef5VarM3832u) | k93Var.m6074h(y57Var2) | ((i2 & 112) == 32);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == obj) {
                y57Var = y57Var2;
                objM6051Q3 = new yp6(y57Var, w73Var2, ef5VarM3832u, null, (byte) 2);
                k93Var.m6083l0(objM6051Q3);
            } else {
                y57Var = y57Var2;
            }
            ni0.m7556k((m83) objM6051Q3, k93Var, boolValueOf2);
            boolean zM6074h2 = k93Var.m6074h(y57Var) | k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q4 == obj) {
                objM6051Q4 = new my6(y57Var, ef5VarM4851u, (byte) 4);
                k93Var.m6083l0(objM6051Q4);
            }
            vz4.m11192f(0, (w73) objM6051Q4, k93Var);
            boolean zM6070f3 = k93Var.m6070f(y57Var);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q5 == obj) {
                objM6051Q5 = new n57(y57Var, ef5VarM4851u);
                k93Var.m6083l0(objM6051Q5);
            }
            x57.m11891m((z57) ef5VarM3832u.getValue(), (n57) objM6051Q5, null, k93Var, z57.f42930u);
            d67Var2 = d67Var3;
        } else {
            k93Var.m6056W();
            d67Var2 = d67Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new rw6(w73Var, w73Var2, d67Var2, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m7744c(int i, k93 k93Var) {
        C0552ov c0552ov;
        k93Var.m6067d0(-1120773977);
        if (k93Var.m6053T(i & 1, i != 0)) {
            qx7 qx7VarM1626a = c84.m1626a(k93Var);
            boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = ov6.m8183k(id0.class, qx7VarM1626a, null, null, k93Var);
            }
            id0 id0Var = (id0) objM6051Q;
            pk9 pk9VarM13103a = zs4.m13103a(k93Var);
            if (pk9VarM13103a == null) {
                fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            it7 it7Var = (it7) x11.m11772I(fk7.m3566a(it7.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
            qx7 qx7VarM1626a2 = c84.m1626a(k93Var);
            boolean zM6070f2 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj) {
                objM6051Q2 = ov6.m8183k(C0133dh.class, qx7VarM1626a2, null, null, k93Var);
            }
            C0133dh c0133dh = (C0133dh) objM6051Q2;
            qx7 qx7VarM1626a3 = c84.m1626a(k93Var);
            boolean zM6070f3 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a3);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q3 == obj) {
                objM6051Q3 = ov6.m8183k(C0331ix.class, qx7VarM1626a3, null, null, k93Var);
            }
            C0331ix c0331ix = (C0331ix) objM6051Q3;
            qx7 qx7VarM1626a4 = c84.m1626a(k93Var);
            boolean zM6070f4 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a4);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q4 == obj) {
                objM6051Q4 = ov6.m8183k(r42.class, qx7VarM1626a4, null, null, k93Var);
            }
            r42 r42Var = (r42) objM6051Q4;
            qx7 qx7VarM1626a5 = c84.m1626a(k93Var);
            boolean zM6070f5 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a5);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q5 == obj) {
                objM6051Q5 = ov6.m8183k(C0249gn.class, qx7VarM1626a5, null, null, k93Var);
            }
            C0249gn c0249gn = (C0249gn) objM6051Q5;
            if (c0331ix.f15326b) {
                k93Var.m6065c0(973011175);
                qx7 qx7VarM1626a6 = c84.m1626a(k93Var);
                boolean zM6070f6 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a6);
                Object objM6051Q6 = k93Var.m6051Q();
                if (zM6070f6 || objM6051Q6 == obj) {
                    objM6051Q6 = ov6.m8183k(C0552ov.class, qx7VarM1626a6, null, null, k93Var);
                }
                k93Var.m6090p(false);
                c0552ov = (C0552ov) objM6051Q6;
            } else {
                k93Var.m6065c0(98612182);
                k93Var.m6090p(false);
                c0552ov = null;
            }
            qx7 qx7VarM1626a7 = c84.m1626a(k93Var);
            boolean zM6070f7 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a7);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f7 || objM6051Q7 == obj) {
                objM6051Q7 = ov6.m8183k(op7.class, qx7VarM1626a7, null, null, k93Var);
            }
            op7 op7Var = (op7) objM6051Q7;
            cl8 cl8Var = m94.f21067e;
            qx7 qx7VarM1626a8 = c84.m1626a(k93Var);
            boolean zM6070f8 = k93Var.m6070f(cl8Var) | k93Var.m6070f(qx7VarM1626a8);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6070f8 || objM6051Q8 == obj) {
                objM6051Q8 = ov6.m8183k(so1.class, qx7VarM1626a8, cl8Var, null, k93Var);
            }
            so1 so1Var = (so1) objM6051Q8;
            Context context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
            boolean zM6070f9 = k93Var.m6070f(context);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6070f9 || objM6051Q9 == obj) {
                objM6051Q9 = ab8.m217a(context);
                k93Var.m6083l0(objM6051Q9);
            }
            ff7 ff7Var = (ff7) objM6051Q9;
            Object objM6051Q10 = k93Var.m6051Q();
            if (objM6051Q10 == obj) {
                objM6051Q10 = new mp7();
                k93Var.m6083l0(objM6051Q10);
            }
            mp7 mp7Var = (mp7) objM6051Q10;
            qn4 qn4VarMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
            boolean zM6072g = k93Var.m6072g((((Configuration) k93Var.m6078j(AbstractC0097ck.f4512a)).uiMode & 48) == 32) | k93Var.m6070f(c0249gn);
            Object objM6051Q11 = k93Var.m6051Q();
            if (zM6072g || objM6051Q11 == obj) {
                objM6051Q11 = c0249gn.m4164d();
                k93Var.m6083l0(objM6051Q11);
            }
            Object[] objArr = {mp7Var, context, ff7Var, op7Var, so1Var, qn4VarMo1185g, id0Var, it7Var, c0133dh, c0552ov, c0249gn, r42Var, (String) objM6051Q11};
            C0552ov c0552ov2 = c0552ov;
            boolean zM6074h = k93Var.m6074h(qn4VarMo1185g) | k93Var.m6074h(c0552ov2) | k93Var.m6074h(r42Var) | k93Var.m6074h(c0249gn) | k93Var.m6074h(it7Var) | k93Var.m6074h(id0Var) | k93Var.m6074h(c0133dh) | k93Var.m6074h(mp7Var) | k93Var.m6074h(so1Var) | k93Var.m6074h(ff7Var) | k93Var.m6074h(op7Var) | k93Var.m6074h(context);
            Object objM6051Q12 = k93Var.m6051Q();
            if (zM6074h || objM6051Q12 == obj) {
                Object cg2Var = new cg2(qn4VarMo1185g, c0552ov2, r42Var, c0249gn, it7Var, id0Var, c0133dh, mp7Var, so1Var, ff7Var, op7Var, context, null);
                k93Var.m6083l0(cg2Var);
                objM6051Q12 = cg2Var;
            }
            ni0.m7562n(objArr, (m83) objM6051Q12, k93Var);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ff6(i, (byte) 22);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m7745d(y73 y73Var, y73 y73Var2, bh1 bh1Var, k93 k93Var, int i) {
        bh1 bh1Var2;
        y73Var2.getClass();
        k93Var.m6067d0(-645811548);
        int i2 = i | (k93Var.m6070f(y73Var) ? 4 : 2) | (k93Var.m6074h(y73Var2) ? 32 : 16);
        final byte b = 0;
        final byte b2 = 1;
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            qx7 qx7VarM1626a = c84.m1626a(k93Var);
            boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = ov6.m8183k(b69.class, qx7VarM1626a, null, null, k93Var);
            }
            Object obj2 = (b69) objM6051Q;
            qx7 qx7VarM1626a2 = c84.m1626a(k93Var);
            boolean zM6070f2 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj) {
                objM6051Q2 = ov6.m8183k(id0.class, qx7VarM1626a2, null, null, k93Var);
            }
            ef5 ef5VarM3832u = fy5.m3832u(((id0) objM6051Q2).f14322p, k93Var, 0);
            Object obj3 = (t07) ef5VarM3832u.getValue();
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                objM6051Q3 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q3);
            }
            zo1 zo1Var = (zo1) objM6051Q3;
            boolean zM6070f3 = k93Var.m6070f(zo1Var) | k93Var.m6070f(obj3);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q4 == obj) {
                objM6051Q4 = new c69(zo1Var);
                k93Var.m6083l0(objM6051Q4);
            }
            final c69 c69Var = (c69) objM6051Q4;
            boolean zM6074h = k93Var.m6074h(c69Var);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h || objM6051Q5 == obj) {
                objM6051Q5 = new y73() { // from class: am7
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj4) {
                        byte b3 = b;
                        c69 c69Var2 = c69Var;
                        switch (b3) {
                            case 0:
                                sn4 sn4Var = (sn4) obj4;
                                sn4Var.getClass();
                                if (!c69Var2.f3781e && !c69Var2.f3780d) {
                                    c69Var2.f3780d = true;
                                }
                                return new C0710t3(sn4Var, c69Var2, (byte) 6);
                            default:
                                ((x92) obj4).getClass();
                                return new C0198f9(c69Var2, (byte) 28);
                        }
                    }
                };
                k93Var.m6083l0(objM6051Q5);
            }
            fy5.m3817f(c69Var, null, (y73) objM6051Q5, k93Var, 8);
            boolean zM6074h2 = k93Var.m6074h(c69Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q6 == obj) {
                objM6051Q6 = new y73() { // from class: am7
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj4) {
                        byte b3 = b2;
                        c69 c69Var2 = c69Var;
                        switch (b3) {
                            case 0:
                                sn4 sn4Var = (sn4) obj4;
                                sn4Var.getClass();
                                if (!c69Var2.f3781e && !c69Var2.f3780d) {
                                    c69Var2.f3780d = true;
                                }
                                return new C0710t3(sn4Var, c69Var2, (byte) 6);
                            default:
                                ((x92) obj4).getClass();
                                return new C0198f9(c69Var2, (byte) 28);
                        }
                    }
                };
                k93Var.m6083l0(objM6051Q6);
            }
            ni0.m7542b(c69Var, (y73) objM6051Q6, k93Var);
            ef5 ef5VarM3832u2 = fy5.m3832u(c69Var.f3779c, k93Var, 0);
            boolean zM6070f4 = k93Var.m6070f((t07) ef5VarM3832u.getValue());
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q7 == obj) {
                objM6051Q7 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q7);
            }
            ef5 ef5Var = (ef5) objM6051Q7;
            Object objM4851u = i15.m4851u(y73Var, k93Var);
            Object objM4851u2 = i15.m4851u(y73Var2, k93Var);
            boolean zM6074h3 = k93Var.m6074h(c69Var) | k93Var.m6070f(ef5Var) | k93Var.m6074h(obj2) | k93Var.m6070f(objM4851u) | k93Var.m6070f(objM4851u2);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q8 == obj) {
                Object ek2Var = new ek2(c69Var, ef5Var, obj2, objM4851u, objM4851u2, (byte) 15);
                k93Var.m6083l0(ek2Var);
                objM6051Q8 = ek2Var;
            }
            bh1Var2 = bh1Var;
            bh1Var2.mo25g((m83) objM6051Q8, k93Var, 48);
            j39 j39Var = (j39) ef5Var.getValue();
            if (j39Var == null) {
                k93Var.m6065c0(2082807078);
            } else {
                k93Var.m6065c0(2082807079);
                d69 d69Var = (d69) ef5VarM3832u2.getValue();
                boolean zM6074h4 = k93Var.m6074h(c69Var);
                Object objM6051Q9 = k93Var.m6051Q();
                if (zM6074h4 || objM6051Q9 == obj) {
                    Object bs7Var = new bs7(0, c69Var, c69.class, "clearError", "clearError()V", 0, (byte) 22);
                    k93Var.m6083l0(bs7Var);
                    objM6051Q9 = bs7Var;
                }
                bv4.m1340h(j39Var, d69Var, (w73) ((x83) objM6051Q9), k93Var, j39.f15649n);
            }
            k93Var.m6090p(false);
        } else {
            bh1Var2 = bh1Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new rw6((byte) 10, i, y73Var, y73Var2, bh1Var2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final int m7746e(float f) {
        return Math.round((float) Math.ceil(f));
    }

    /* JADX INFO: renamed from: f */
    public static final void m7747f(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            fr2.m3611j(i != i2 ? tc5.m10169l("Both size ", i, " and step ", i2, " must be greater than zero.") : tc5.m10168k(i, "size ", " must be greater than zero."));
        }
    }

    /* JADX INFO: renamed from: g */
    public static long m7748g(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    /* JADX INFO: renamed from: h */
    public static Comparable m7749h(gb2 gb2Var, gb2 gb2Var2) {
        return gb2Var.compareTo(gb2Var2) > 0 ? gb2Var2 : gb2Var;
    }

    /* JADX INFO: renamed from: i */
    public static double m7750i(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    /* JADX INFO: renamed from: j */
    public static float m7751j(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    /* JADX INFO: renamed from: k */
    public static int m7752k(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    /* JADX INFO: renamed from: l */
    public static int m7753l(int i, s04 s04Var) {
        int i2 = s04Var.f28186j;
        int i3 = s04Var.f28185i;
        if (s04Var.isEmpty()) {
            b85.m947q(s04Var, "Cannot coerce value to an empty range: ");
            return 0;
        }
        if (i < Integer.valueOf(i3).intValue()) {
            return Integer.valueOf(i3).intValue();
        }
        return i > Integer.valueOf(i2).intValue() ? Integer.valueOf(i2).intValue() : i;
    }

    /* JADX INFO: renamed from: m */
    public static long m7754m(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        StringBuilder sbM10176s = tc5.m10176s(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbM10176s.append(j2);
        sbM10176s.append('.');
        throw new IllegalArgumentException(sbM10176s.toString());
    }

    /* JADX INFO: renamed from: n */
    public static long m7755n(long j, pu4 pu4Var) {
        long j2 = pu4Var.f27889j;
        long j3 = pu4Var.f27888i;
        if (pu4Var.isEmpty()) {
            b85.m947q(pu4Var, "Cannot coerce value to an empty range: ");
            return 0L;
        }
        if (j < Long.valueOf(j3).longValue()) {
            return Long.valueOf(j3).longValue();
        }
        return j > Long.valueOf(j2).longValue() ? Long.valueOf(j2).longValue() : j;
    }

    /* JADX INFO: renamed from: o */
    public static Comparable m7756o(gb2 gb2Var, gb2 gb2Var2, gb2 gb2Var3) {
        if (gb2Var2.compareTo(gb2Var3) > 0) {
            b85.m949s("Cannot coerce value to an empty range: maximum ", gb2Var3, " is less than minimum ", gb2Var2, 46);
            return null;
        }
        if (gb2Var.compareTo(gb2Var2) < 0) {
            return gb2Var2;
        }
        return gb2Var.compareTo(gb2Var3) > 0 ? gb2Var3 : gb2Var;
    }

    /* JADX INFO: renamed from: p */
    public static Comparable m7757p(Comparable comparable, fb1 fb1Var) {
        fb1Var.getClass();
        float f = fb1Var.f9142b;
        float f2 = fb1Var.f9141a;
        if (fb1Var.m3382a()) {
            b85.m947q(fb1Var, "Cannot coerce value to an empty range: ");
            return null;
        }
        if (!fb1.m3381b(comparable, Float.valueOf(f2)) || fb1.m3381b(Float.valueOf(f2), comparable)) {
            return (!fb1.m3381b(Float.valueOf(f), comparable) || fb1.m3381b(comparable, Float.valueOf(f))) ? comparable : Float.valueOf(f);
        }
        return Float.valueOf(f2);
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m7758q(zl4 zl4Var, jk4 jk4Var) {
        zl4Var.getClass();
        jk4Var.getClass();
        List list = zl4Var.f43537a;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (m7767z((ul4) it.next(), jk4Var)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static final long m7759r() {
        return Thread.currentThread().getId();
    }

    /* JADX INFO: renamed from: s */
    public static final float m7760s(l12 l12Var) {
        return l12Var.m2601m().f34777e == bv5.f3295j ? Float.intBitsToFloat((int) (l12Var.m2605q() >> 32)) : Float.intBitsToFloat((int) (l12Var.m2605q() & 4294967295L));
    }

    /* JADX INFO: renamed from: t */
    public static final pr3 m7761t() {
        pr3 pr3Var = f24436c;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("AutoMirrored.Filled.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(3.0f, 9.0f);
        vk1Var.m11061O(6.0f);
        vk1Var.m11048B(4.0f);
        vk1Var.m11050D(5.0f, 5.0f);
        vk1Var.m11049C(12.0f, 4.0f);
        vk1Var.m11049C(7.0f, 9.0f);
        vk1Var.m11049C(3.0f, 9.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(16.5f, 12.0f);
        vk1Var.m11066y(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        vk1Var.m11061O(8.05f);
        vk1Var.m11066y(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        vk1Var.m11064w();
        vk1Var.m11052F(14.0f, 3.23f);
        vk1Var.m11061O(2.06f);
        vk1Var.m11066y(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
        vk1Var.m11056J(-2.11f, 5.85f, -5.0f, 6.71f);
        vk1Var.m11061O(2.06f);
        vk1Var.m11066y(4.01f, -0.91f, 7.0f, -4.49f, 7.0f, -8.77f);
        vk1Var.m11056J(-2.99f, -7.86f, -7.0f, -8.77f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f24436c = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m7762u(uk5 uk5Var) {
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return true;
        }
        pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
        return pk5Var != null && pk5Var.f27406i == 401;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m7763v(byte b) {
        return b > -65;
    }

    /* JADX INFO: renamed from: w */
    public static final boolean m7764w(uk5 uk5Var) {
        if (!(uk5Var instanceof pk5)) {
            return false;
        }
        Set setM9108q0 = r00.m9108q0(new Integer[]{404, 409});
        pk5 pk5Var = (pk5) uk5Var;
        String str = pk5Var.f27407j;
        int i = pk5Var.f27406i;
        if (!setM9108q0.contains(Integer.valueOf(i))) {
            if (i != 400) {
                return false;
            }
            if (!nl8.m7641c0(str, "already responded", true) && !nl8.m7641c0(str, "invitation not found", true)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m7765x(l12 l12Var, float f) {
        l12Var.m2601m().getClass();
        return (l12Var.m2606r() ? -f : m7760s(l12Var)) <= 0.0f;
    }

    /* JADX INFO: renamed from: y */
    public static final void m7766y(String str) {
        str.getClass();
        throw new IllegalArgumentException(ml1.m7224l("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m7767z(ul4 ul4Var, jk4 jk4Var) {
        ul4Var.getClass();
        jk4Var.getClass();
        return ul4Var.f35841a == fm4.f9596l && z14.m12812k(ul4Var.f35842b, jk4Var.f16351a) && ul8.m10755S(ul4Var.f35845e, jk4Var.f16358h, true);
    }
}
