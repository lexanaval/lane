package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e72 {

    /* JADX INFO: renamed from: q */
    public static pr3 f7264q;

    /* JADX INFO: renamed from: a */
    public static final bh1 f7248a = new bh1(-1554511146, false, new hm0((byte) 17));

    /* JADX INFO: renamed from: b */
    public static final bh1 f7249b = new bh1(-876389689, false, new hm0((byte) 18));

    /* JADX INFO: renamed from: c */
    public static final bh1 f7250c = new bh1(-129138201, false, new kh1((byte) 13));

    /* JADX INFO: renamed from: d */
    public static final bh1 f7251d = new bh1(-1110848314, false, new mh1((byte) 18));

    /* JADX INFO: renamed from: e */
    public static final bh1 f7252e = new bh1(372118185, false, new ph1((byte) 18));

    /* JADX INFO: renamed from: f */
    public static final bh1 f7253f = new bh1(48179072, false, new ph1((byte) 19));

    /* JADX INFO: renamed from: g */
    public static final bh1 f7254g = new bh1(1945922429, false, new ph1((byte) 20));

    /* JADX INFO: renamed from: h */
    public static final bh1 f7255h = new bh1(1457279161, false, new ph1((byte) 21));

    /* JADX INFO: renamed from: i */
    public static final bh1 f7256i = new bh1(-1643391467, false, new ph1((byte) 22));

    /* JADX INFO: renamed from: j */
    public static final ch4[] f7257j = new ch4[0];

    /* JADX INFO: renamed from: k */
    public static final a74[] f7258k = new a74[0];

    /* JADX INFO: renamed from: l */
    public static final oc1 f7259l = oc1.f25184o;

    /* JADX INFO: renamed from: m */
    public static final float f7260m = 4.0f;

    /* JADX INFO: renamed from: n */
    public static final float f7261n = 32.0f;

    /* JADX INFO: renamed from: o */
    public static final float f7262o = 1.0f;

    /* JADX INFO: renamed from: p */
    public static final byte[] f7263p = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: A */
    public static final int m2806A(ri4 ri4Var) {
        List list = ri4Var.f30566l;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((si4) list.get(i2)).f32359p;
        }
        return (i / list.size()) + ri4Var.f30572r;
    }

    /* JADX INFO: renamed from: a */
    public static final CancellationException m2807a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:110:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:111:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:117:0x0300  */
    /* JADX WARN: Code duplicated, block: B:120:0x032d  */
    /* JADX WARN: Code duplicated, block: B:121:0x032f  */
    /* JADX WARN: Code duplicated, block: B:126:0x033d  */
    /* JADX WARN: Code duplicated, block: B:130:0x035e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0376  */
    /* JADX WARN: Code duplicated, block: B:134:0x0379  */
    /* JADX WARN: Code duplicated, block: B:137:0x0397  */
    /* JADX WARN: Code duplicated, block: B:138:0x0399  */
    /* JADX WARN: Code duplicated, block: B:141:0x039e  */
    /* JADX WARN: Code duplicated, block: B:142:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:147:0x03bd  */
    /* JADX INFO: renamed from: b */
    public static final void m2808b(final w73 w73Var, final y73 y73Var, eq1 eq1Var, gs1 gs1Var, boolean z, id0 id0Var, final w73 w73Var2, k93 k93Var, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        final eq1 eq1Var2;
        final gs1 gs1Var2;
        final id0 id0Var2;
        final boolean z3;
        int i5;
        gs1 gs1Var3;
        id0 id0Var3;
        eq1 eq1Var3;
        Object c0240ge;
        ox5 ox5Var;
        t07 t07Var;
        ef5 ef5Var;
        eq1 eq1Var4;
        eq1 eq1Var5;
        id0 id0Var4;
        boolean z4;
        C0769up c0769up;
        eq1 eq1Var6;
        C0769up c0769up2;
        boolean zM6074h;
        Object objM6051Q;
        b45 b45Var;
        byte[] bArr;
        b45 b45Var2;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objM6051Q2;
        boolean zM6074h2;
        Object objM6051Q3;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objM6051Q4;
        k93 k93Var2;
        k93 k93Var3 = k93Var;
        w73Var.getClass();
        y73Var.getClass();
        k93Var3.m6067d0(-2041442189);
        if ((i & 6) == 0) {
            i3 = i | (k93Var3.m6074h(w73Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i6 = i3 | (k93Var3.m6074h(y73Var) ? 32 : 16);
        int i7 = i6 | 1152;
        int i8 = i2 & 16;
        if (i8 != 0) {
            i4 = i6 | 25728;
            z2 = z;
        } else {
            z2 = z;
            i4 = i7 | (k93Var3.m6072g(z2) ? 16384 : 8192);
        }
        int i9 = i4 | 65536 | (k93Var3.m6074h(w73Var2) ? 1048576 : 524288);
        if (k93Var3.m6053T(i9 & 1, (599187 & i9) != 599186)) {
            k93Var3.m6058Y();
            int i10 = i & 1;
            C0769up c0769up3 = ti1.f33974a;
            if (i10 == 0 || k93Var3.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var3);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                eq1 eq1Var7 = (eq1) x11.m11772I(fk7.m3566a(eq1.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var3), null);
                qx7 qx7VarM1626a = c84.m1626a(k93Var3);
                boolean zM6070f = k93Var3.m6070f(null) | k93Var3.m6070f(qx7VarM1626a);
                Object objM6051Q5 = k93Var3.m6051Q();
                if (zM6070f || objM6051Q5 == c0769up3) {
                    objM6051Q5 = ov6.m8183k(gs1.class, qx7VarM1626a, null, null, k93Var3);
                }
                gs1 gs1Var4 = (gs1) objM6051Q5;
                if (i8 != 0) {
                    z2 = false;
                }
                qx7 qx7VarM1626a2 = c84.m1626a(k93Var3);
                boolean zM6070f2 = k93Var3.m6070f(null) | k93Var3.m6070f(qx7VarM1626a2);
                Object objM6051Q6 = k93Var3.m6051Q();
                if (zM6070f2 || objM6051Q6 == c0769up3) {
                    objM6051Q6 = ov6.m8183k(id0.class, qx7VarM1626a2, null, null, k93Var3);
                }
                id0 id0Var5 = (id0) objM6051Q6;
                i5 = i9 & (-466817);
                gs1Var3 = gs1Var4;
                id0Var3 = id0Var5;
                eq1Var3 = eq1Var7;
            } else {
                k93Var3.m6056W();
                i5 = i9 & (-466817);
                eq1Var3 = eq1Var;
                gs1Var3 = gs1Var;
                id0Var3 = id0Var;
            }
            boolean z12 = z2;
            int i11 = i5;
            k93Var3.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(eq1Var3.f8194c, k93Var3, 0);
            se7 se7Var = gs1Var3.f11704b;
            ef5 ef5VarM9511j = s05.m9511j(se7Var, se7Var.getValue(), k93Var3, 0, 0);
            boolean zM6070f3 = k93Var3.m6070f(eq1Var3);
            Object objM6051Q7 = k93Var3.m6051Q();
            if (zM6070f3 || objM6051Q7 == c0769up3) {
                objM6051Q7 = i15.m4847q(null);
                k93Var3.m6083l0(objM6051Q7);
            }
            ef5 ef5Var2 = (ef5) objM6051Q7;
            boolean zM6070f4 = k93Var3.m6070f(eq1Var3);
            Object objM6051Q8 = k93Var3.m6051Q();
            if (zM6070f4 || objM6051Q8 == c0769up3) {
                ox5 ox5Var2 = new ox5(id0Var3.m5004m(), Long.valueOf(id0Var3.m5005n()));
                k93Var3.m6083l0(ox5Var2);
                objM6051Q8 = ox5Var2;
            }
            ox5 ox5Var3 = (ox5) objM6051Q8;
            boolean zM6070f5 = k93Var3.m6070f(eq1Var3);
            Object objM6051Q9 = k93Var3.m6051Q();
            if (zM6070f5 || objM6051Q9 == c0769up3) {
                objM6051Q9 = i15.m4847q(Boolean.TRUE);
                k93Var3.m6083l0(objM6051Q9);
            }
            ef5 ef5Var3 = (ef5) objM6051Q9;
            ef5 ef5VarM3832u2 = fy5.m3832u(id0Var3.f14322p, k93Var3, 0);
            t07 t07Var2 = (t07) ef5VarM3832u2.getValue();
            int i12 = i11 & 14;
            boolean zM6070f6 = k93Var3.m6070f(ox5Var3) | k93Var3.m6074h(id0Var3) | k93Var3.m6074h(eq1Var3) | (i12 == 4);
            Object objM6051Q10 = k93Var3.m6051Q();
            if (zM6070f6 || objM6051Q10 == c0769up3) {
                ox5Var = ox5Var3;
                eq1 eq1Var8 = eq1Var3;
                id0 id0Var6 = id0Var3;
                t07Var = t07Var2;
                c0240ge = new C0240ge(ox5Var, id0Var6, eq1Var8, w73Var, (nn1) null);
                id0Var3 = id0Var6;
                eq1Var3 = eq1Var8;
                k93Var3.m6083l0(c0240ge);
            } else {
                t07Var = t07Var2;
                ox5Var = ox5Var3;
                c0240ge = objM6051Q10;
            }
            ni0.m7556k((m83) c0240ge, k93Var3, t07Var);
            boolean zM6074h3 = k93Var3.m6074h(eq1Var3);
            Object objM6051Q11 = k93Var3.m6051Q();
            if (zM6074h3 || objM6051Q11 == c0769up3) {
                objM6051Q11 = new C0935z6(eq1Var3, null, (byte) 7);
                k93Var3.m6083l0(objM6051Q11);
            }
            int i13 = i11 >> 6;
            ni0.m7556k((m83) objM6051Q11, k93Var3, eq1Var3);
            boolean zM6070f7 = k93Var3.m6070f(ef5Var3) | k93Var3.m6074h(eq1Var3);
            Object objM6051Q12 = k93Var3.m6051Q();
            if (zM6070f7 || objM6051Q12 == c0769up3) {
                objM6051Q12 = new C0483n(ef5Var3, eq1Var3, (byte) 21);
                k93Var3.m6083l0(objM6051Q12);
            }
            ni0.m7542b(eq1Var3, (y73) objM6051Q12, k93Var3);
            boolean zM6070f8 = k93Var3.m6070f(ef5Var3) | k93Var3.m6070f(ox5Var) | k93Var3.m6074h(id0Var3) | k93Var3.m6074h(eq1Var3);
            Object objM6051Q13 = k93Var3.m6051Q();
            if (zM6070f8 || objM6051Q13 == c0769up3) {
                eq1 eq1Var9 = eq1Var3;
                objM6051Q13 = new C0437lr(ef5Var3, ox5Var, id0Var3, eq1Var9, (byte) 4);
                ef5Var = ef5Var3;
                eq1Var4 = eq1Var9;
                k93Var3.m6083l0(objM6051Q13);
            } else {
                ef5Var = ef5Var3;
                eq1Var4 = eq1Var3;
            }
            y73 y73Var2 = (y73) objM6051Q13;
            boolean zM6070f9 = k93Var3.m6070f(ef5Var) | k93Var3.m6074h(eq1Var4);
            Object objM6051Q14 = k93Var3.m6051Q();
            if (zM6070f9 || objM6051Q14 == c0769up3) {
                objM6051Q14 = new up1(ef5Var, eq1Var4);
                k93Var3.m6083l0(objM6051Q14);
            }
            w73 w73Var3 = (w73) objM6051Q14;
            t07 t07Var3 = (t07) ef5VarM3832u2.getValue();
            ox5 ox5Var4 = ox5Var;
            Long lValueOf = t07Var3 != null ? Long.valueOf(t07Var3.f33185b) : null;
            gs1 gs1Var5 = gs1Var3;
            id0 id0Var7 = id0Var3;
            w73 w73VarM6960u = lq4.m6960u(gs1Var5, y73Var2, w73Var3, lValueOf, k93Var3, 8);
            gs1 gs1Var6 = gs1Var5;
            if (((b45) ef5VarM9511j.getValue()) == null) {
                k93Var3.m6065c0(134261563);
                String str = ((dq1) ef5VarM3832u.getValue()).f6501a;
                boolean zM6074h4 = k93Var3.m6074h(eq1Var4);
                Object objM6051Q15 = k93Var3.m6051Q();
                if (zM6074h4) {
                    c0769up2 = c0769up3;
                } else {
                    c0769up2 = c0769up3;
                    if (objM6051Q15 == c0769up2) {
                    }
                    y73 y73Var3 = (y73) ((x83) objM6051Q15);
                    String str2 = ((dq1) ef5VarM3832u.getValue()).f6502b;
                    zM6074h = k93Var3.m6074h(eq1Var4);
                    objM6051Q = k93Var3.m6051Q();
                    if (zM6074h || objM6051Q == c0769up2) {
                        objM6051Q = new C0557p(1, eq1Var4, eq1.class, "setDescription", "setDescription(Ljava/lang/String;)V", 0, (byte) 24);
                        k93Var3.m6083l0(objM6051Q);
                    }
                    y73 y73Var4 = (y73) ((x83) objM6051Q);
                    b45Var = ((dq1) ef5VarM3832u.getValue()).f6503c;
                    if (b45Var != null) {
                        bArr = b45Var.f2059a;
                    } else {
                        bArr = null;
                    }
                    b45Var2 = ((dq1) ef5VarM3832u.getValue()).f6503c;
                    if (b45Var2 == null && b45Var2.f2061c) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean zM2445b = ((dq1) ef5VarM3832u.getValue()).m2445b();
                    boolean z13 = ((dq1) ef5VarM3832u.getValue()).f6504d;
                    String str3 = ((dq1) ef5VarM3832u.getValue()).f6505e;
                    boolean zM6074h5 = k93Var3.m6074h(gs1Var6) | k93Var3.m6074h(eq1Var4);
                    if (i12 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zM6074h5 | z6;
                    objM6051Q2 = k93Var3.m6051Q();
                    if (z7 || objM6051Q2 == c0769up2) {
                        objM6051Q2 = new C0053bc(gs1Var6, eq1Var4, w73Var, (byte) 20);
                        k93Var3.m6083l0(objM6051Q2);
                    }
                    w73 w73Var4 = (w73) objM6051Q2;
                    zM6074h2 = k93Var3.m6074h(eq1Var4) | k93Var3.m6070f(ef5Var2);
                    objM6051Q3 = k93Var3.m6051Q();
                    if (zM6074h2 || objM6051Q3 == c0769up2) {
                        objM6051Q3 = new up1(eq1Var4, ef5Var2);
                        k93Var3.m6083l0(objM6051Q3);
                    }
                    w73 w73Var5 = (w73) objM6051Q3;
                    if (((String) ef5Var2.getValue()) != null) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean zM6070f10 = k93Var3.m6070f(ef5Var2) | k93Var3.m6074h(eq1Var4) | k93Var3.m6070f(ox5Var4) | k93Var3.m6074h(id0Var7);
                    if ((i11 & 112) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z14 = zM6070f10 | z9;
                    if (i12 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z14 | z10;
                    objM6051Q4 = k93Var.m6051Q();
                    if (!z11 || objM6051Q4 == c0769up2) {
                        eq1Var5 = eq1Var4;
                        id0Var4 = id0Var7;
                        k93Var2 = k93Var;
                        objM6051Q4 = new vp1(ef5Var2, eq1Var5, ox5Var4, id0Var4, y73Var, w73Var, (byte) 0);
                        k93Var2.m6083l0(objM6051Q4);
                    } else {
                        eq1Var5 = eq1Var4;
                        id0Var4 = id0Var7;
                        k93Var2 = k93Var;
                    }
                    k93 k93Var4 = k93Var2;
                    c0769up = c0769up2;
                    bq1.m1246a(str, y73Var3, str2, y73Var4, bArr, z5, w73VarM6960u, zM2445b, z13, str3, w73Var4, w73Var5, z12, z8, (w73) objM6051Q4, k93Var4, 0, i13 & 896);
                    z4 = z12;
                    k93Var3 = k93Var4;
                    k93Var3.m6090p(false);
                }
                objM6051Q15 = new C0557p(1, eq1Var4, eq1.class, "setName", "setName(Ljava/lang/String;)V", 0, (byte) 23);
                k93Var3.m6083l0(objM6051Q15);
                y73 y73Var5 = (y73) ((x83) objM6051Q15);
                String str4 = ((dq1) ef5VarM3832u.getValue()).f6502b;
                zM6074h = k93Var3.m6074h(eq1Var4);
                objM6051Q = k93Var3.m6051Q();
                if (zM6074h) {
                    objM6051Q = new C0557p(1, eq1Var4, eq1.class, "setDescription", "setDescription(Ljava/lang/String;)V", 0, (byte) 24);
                    k93Var3.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new C0557p(1, eq1Var4, eq1.class, "setDescription", "setDescription(Ljava/lang/String;)V", 0, (byte) 24);
                    k93Var3.m6083l0(objM6051Q);
                }
                y73 y73Var6 = (y73) ((x83) objM6051Q);
                b45Var = ((dq1) ef5VarM3832u.getValue()).f6503c;
                if (b45Var != null) {
                    bArr = b45Var.f2059a;
                } else {
                    bArr = null;
                }
                b45Var2 = ((dq1) ef5VarM3832u.getValue()).f6503c;
                if (b45Var2 == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                boolean zM2445b2 = ((dq1) ef5VarM3832u.getValue()).m2445b();
                boolean z15 = ((dq1) ef5VarM3832u.getValue()).f6504d;
                String str5 = ((dq1) ef5VarM3832u.getValue()).f6505e;
                boolean zM6074h6 = k93Var3.m6074h(gs1Var6) | k93Var3.m6074h(eq1Var4);
                if (i12 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zM6074h6 | z6;
                objM6051Q2 = k93Var3.m6051Q();
                if (z7) {
                    objM6051Q2 = new C0053bc(gs1Var6, eq1Var4, w73Var, (byte) 20);
                    k93Var3.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new C0053bc(gs1Var6, eq1Var4, w73Var, (byte) 20);
                    k93Var3.m6083l0(objM6051Q2);
                }
                w73 w73Var6 = (w73) objM6051Q2;
                zM6074h2 = k93Var3.m6074h(eq1Var4) | k93Var3.m6070f(ef5Var2);
                objM6051Q3 = k93Var3.m6051Q();
                if (zM6074h2) {
                    objM6051Q3 = new up1(eq1Var4, ef5Var2);
                    k93Var3.m6083l0(objM6051Q3);
                } else {
                    objM6051Q3 = new up1(eq1Var4, ef5Var2);
                    k93Var3.m6083l0(objM6051Q3);
                }
                w73 w73Var7 = (w73) objM6051Q3;
                if (((String) ef5Var2.getValue()) != null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean zM6070f11 = k93Var3.m6070f(ef5Var2) | k93Var3.m6074h(eq1Var4) | k93Var3.m6070f(ox5Var4) | k93Var3.m6074h(id0Var7);
                if ((i11 & 112) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z16 = zM6070f11 | z9;
                if (i12 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z16 | z10;
                objM6051Q4 = k93Var.m6051Q();
                if (z11) {
                    eq1Var5 = eq1Var4;
                    id0Var4 = id0Var7;
                    k93Var2 = k93Var;
                    objM6051Q4 = new vp1(ef5Var2, eq1Var5, ox5Var4, id0Var4, y73Var, w73Var, (byte) 0);
                    k93Var2.m6083l0(objM6051Q4);
                } else {
                    eq1Var5 = eq1Var4;
                    id0Var4 = id0Var7;
                    k93Var2 = k93Var;
                    objM6051Q4 = new vp1(ef5Var2, eq1Var5, ox5Var4, id0Var4, y73Var, w73Var, (byte) 0);
                    k93Var2.m6083l0(objM6051Q4);
                }
                k93 k93Var5 = k93Var2;
                c0769up = c0769up2;
                bq1.m1246a(str, y73Var5, str4, y73Var6, bArr, z5, w73VarM6960u, zM2445b2, z15, str5, w73Var6, w73Var7, z12, z8, (w73) objM6051Q4, k93Var5, 0, i13 & 896);
                z4 = z12;
                k93Var3 = k93Var5;
                k93Var3.m6090p(false);
            } else {
                k93Var3 = k93Var3;
                gs1Var6 = gs1Var6;
                eq1Var5 = eq1Var4;
                id0Var4 = id0Var7;
                z4 = z12;
                c0769up = c0769up3;
                k93Var3.m6065c0(135387855);
                k93Var3.m6090p(false);
            }
            ua3 ua3Var = ((dq1) ef5VarM3832u.getValue()).f6507g;
            boolean zM6074h7 = k93Var3.m6074h(eq1Var5);
            Object objM6051Q16 = k93Var3.m6051Q();
            if (zM6074h7 || objM6051Q16 == c0769up) {
                eq1 eq1Var10 = eq1Var5;
                objM6051Q16 = new e60(0, eq1Var10, eq1.class, "dismissGifPaywall", "dismissGifPaywall()V", 0, (byte) 10);
                eq1Var6 = eq1Var10;
                k93Var3.m6083l0(objM6051Q16);
            } else {
                eq1Var6 = eq1Var5;
            }
            C0860x5.m11851d(ua3Var, (w73) ((x83) objM6051Q16), w73Var2, k93Var3, 8 | ((i11 >> 12) & 896));
            z3 = z4;
            id0Var2 = id0Var4;
            eq1Var2 = eq1Var6;
            gs1Var2 = gs1Var6;
        } else {
            k93Var3.m6056W();
            eq1Var2 = eq1Var;
            gs1Var2 = gs1Var;
            id0Var2 = id0Var;
            z3 = z2;
        }
        hj7 hj7VarM6095u = k93Var3.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: wp1
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    e72.m2808b(w73Var, y73Var, eq1Var2, gs1Var2, z3, id0Var2, w73Var2, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0190  */
    /* JADX WARN: Code duplicated, block: B:101:0x0192  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:105:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:115:0x01db  */
    /* JADX WARN: Code duplicated, block: B:117:0x01df  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:125:0x0202  */
    /* JADX WARN: Code duplicated, block: B:126:0x0204  */
    /* JADX WARN: Code duplicated, block: B:129:0x020b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x0210  */
    /* JADX WARN: Code duplicated, block: B:134:0x024e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0254  */
    /* JADX WARN: Code duplicated, block: B:137:0x028b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0296  */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:81:0x010a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x011a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0130  */
    /* JADX WARN: Code duplicated, block: B:89:0x016d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0178  */
    /* JADX WARN: Code duplicated, block: B:97:0x0184  */
    /* JADX INFO: renamed from: c */
    public static final void m2809c(final nb3 nb3Var, mt7 mt7Var, final ob5 ob5Var, w73 w73Var, long j, final n83 n83Var, k93 k93Var, final int i, final int i2) {
        int i3;
        w73 w73Var2;
        int i4;
        long jM1005c;
        int i5;
        boolean z;
        final w73 w73Var3;
        final long j2;
        hj7 hj7VarM6095u;
        Object obj;
        int i6;
        w73 w73Var4;
        Object objM6051Q;
        e42 e42Var;
        ce4 ce4Var;
        int i7;
        boolean z2;
        boolean zM6074h;
        Object objM6051Q2;
        Object objM6051Q3;
        boolean z3;
        int i8;
        boolean z4;
        int i9;
        boolean z5;
        boolean z6;
        Object objM6051Q4;
        int i10;
        w73 w73Var5;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objM6051Q5;
        boolean z10;
        Object objM6051Q6;
        long j3;
        Object objM6051Q7;
        int i11;
        final mt7 mt7Var2 = mt7Var;
        mt7Var2.getClass();
        n83Var.getClass();
        k93Var.m6067d0(-39272888);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var.m6070f(nb3Var) : k93Var.m6074h(nb3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(mt7Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        int i12 = i2 & 8;
        if (i12 == 0) {
            if ((i & 3072) == 0) {
                w73Var2 = w73Var;
                i3 |= k93Var.m6074h(w73Var2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    jM1005c = j;
                    if (k93Var.m6068e(jM1005c)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i & 196608) == 0) {
                    if (k93Var.m6074h(n83Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (k93Var.m6053T(i3 & 1, z)) {
                    obj = ti1.f33974a;
                    if (i12 != 0) {
                        objM6051Q7 = k93Var.m6051Q();
                        if (objM6051Q7 == obj) {
                            objM6051Q7 = new xj2((byte) 24);
                            k93Var.m6083l0(objM6051Q7);
                        }
                        w73Var4 = (w73) objM6051Q7;
                        i6 = i4;
                    } else {
                        i6 = i4;
                        w73Var4 = w73Var2;
                    }
                    if (i6 != 0) {
                        jM1005c = bc1.m1005c(0.38f, bc1.f2448b);
                    }
                    objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == obj) {
                        objM6051Q = new Object();
                        k93Var.m6083l0(objM6051Q);
                    }
                    e42Var = (e42) k93Var.m6078j(oj1.f25525h);
                    ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
                    i7 = i3 & 14;
                    if (i7 != 4 || ((i3 & 8) != 0 && k93Var.m6074h(nb3Var))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zM6074h = z2 | k93Var.m6074h(objM6051Q);
                    objM6051Q2 = k93Var.m6051Q();
                    if (zM6074h || objM6051Q2 == obj) {
                        objM6051Q2 = new sa3(nb3Var, objM6051Q, (byte) 1);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    byte b = nb3.f23497d;
                    ni0.m7547f(nb3Var, objM6051Q, (y73) objM6051Q2, k93Var);
                    objM6051Q3 = k93Var.m6051Q();
                    if (objM6051Q3 == obj) {
                        long j4 = bc1.f2451e;
                        objM6051Q3 = new oo4(zl5.m13005E(new bc1(bc1.m1005c(0.075f, j4)), new bc1(bc1.m1005c(0.035f, j4))), null, 0L, 9187343241974906880L, 0);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    o01 o01Var = (o01) objM6051Q3;
                    if (i7 != 4 || ((i3 & 8) != 0 && k93Var.m6074h(nb3Var))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean zM6074h2 = z3 | k93Var.m6074h(objM6051Q);
                    i8 = i3 & 112;
                    if (i8 == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean zM6066d = zM6074h2 | z4 | k93Var.m6066d(ce4Var.ordinal()) | k93Var.m6070f(e42Var);
                    i9 = i3 & 7168;
                    if (i9 == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = zM6066d | z5;
                    objM6051Q4 = k93Var.m6051Q();
                    if (!z6 || objM6051Q4 == obj) {
                        i10 = i3;
                        w73Var5 = w73Var4;
                        Object sr0Var = new sr0(nb3Var, objM6051Q, mt7Var, ce4Var, e42Var, w73Var5);
                        mt7Var2 = mt7Var;
                        k93Var.m6083l0(sr0Var);
                        objM6051Q4 = sr0Var;
                    } else {
                        mt7Var2 = mt7Var;
                        w73Var5 = w73Var4;
                        i10 = i3;
                    }
                    ob5 ob5VarM2470L = ds7.m2470L(ob5Var, (y73) objM6051Q4);
                    if (i9 == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (i8 == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z7 | z8;
                    objM6051Q5 = k93Var.m6051Q();
                    if (z9 || objM6051Q5 == obj) {
                        objM6051Q5 = new sa3(w73Var5, mt7Var2, (byte) 2);
                        k93Var.m6083l0(objM6051Q5);
                    }
                    ob5 ob5VarM12788B = z14.m12788B(ob5VarM2470L, (y73) objM6051Q5);
                    if ((57344 & i10) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objM6051Q6 = k93Var.m6051Q();
                    if (!z10 || objM6051Q6 == obj) {
                        j3 = jM1005c;
                        objM6051Q6 = new C0541ok((byte) 3, j3);
                        k93Var.m6083l0(objM6051Q6);
                    } else {
                        j3 = jM1005c;
                    }
                    ob5 ob5VarM6293p = kg3.m6293p(ld0.m6765r(ob5VarM12788B, (y73) objM6051Q6), 1.0f, o01Var, mt7Var2);
                    int i13 = ((i10 >> 6) & 7168) | 48;
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM6293p);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    n83Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i13 >> 6) & 112) | 6));
                    k93Var.m6090p(true);
                    long j5 = j3;
                    w73Var3 = w73Var5;
                    j2 = j5;
                } else {
                    k93Var.m6056W();
                    w73Var3 = w73Var2;
                    j2 = jM1005c;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: pb3
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            e72.m2809c(nb3Var, mt7Var2, ob5Var, w73Var3, j2, n83Var, (k93) obj2, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 24576;
            jM1005c = j;
            if ((i & 196608) == 0) {
                if (k93Var.m6074h(n83Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i3 |= i11;
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i3 & 1, z)) {
                obj = ti1.f33974a;
                if (i12 != 0) {
                    objM6051Q7 = k93Var.m6051Q();
                    if (objM6051Q7 == obj) {
                        objM6051Q7 = new xj2((byte) 24);
                        k93Var.m6083l0(objM6051Q7);
                    }
                    w73Var4 = (w73) objM6051Q7;
                    i6 = i4;
                } else {
                    i6 = i4;
                    w73Var4 = w73Var2;
                }
                if (i6 != 0) {
                    jM1005c = bc1.m1005c(0.38f, bc1.f2448b);
                }
                objM6051Q = k93Var.m6051Q();
                if (objM6051Q == obj) {
                    objM6051Q = new Object();
                    k93Var.m6083l0(objM6051Q);
                }
                e42Var = (e42) k93Var.m6078j(oj1.f25525h);
                ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
                i7 = i3 & 14;
                if (i7 != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                zM6074h = z2 | k93Var.m6074h(objM6051Q);
                objM6051Q2 = k93Var.m6051Q();
                if (zM6074h) {
                    objM6051Q2 = new sa3(nb3Var, objM6051Q, (byte) 1);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new sa3(nb3Var, objM6051Q, (byte) 1);
                    k93Var.m6083l0(objM6051Q2);
                }
                byte b2 = nb3.f23497d;
                ni0.m7547f(nb3Var, objM6051Q, (y73) objM6051Q2, k93Var);
                objM6051Q3 = k93Var.m6051Q();
                if (objM6051Q3 == obj) {
                    long j6 = bc1.f2451e;
                    objM6051Q3 = new oo4(zl5.m13005E(new bc1(bc1.m1005c(0.075f, j6)), new bc1(bc1.m1005c(0.035f, j6))), null, 0L, 9187343241974906880L, 0);
                    k93Var.m6083l0(objM6051Q3);
                }
                o01 o01Var2 = (o01) objM6051Q3;
                if (i7 != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                boolean zM6074h3 = z3 | k93Var.m6074h(objM6051Q);
                i8 = i3 & 112;
                if (i8 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zM6066d2 = zM6074h3 | z4 | k93Var.m6066d(ce4Var.ordinal()) | k93Var.m6070f(e42Var);
                i9 = i3 & 7168;
                if (i9 == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zM6066d2 | z5;
                objM6051Q4 = k93Var.m6051Q();
                if (z6) {
                    i10 = i3;
                    w73Var5 = w73Var4;
                    Object sr0Var2 = new sr0(nb3Var, objM6051Q, mt7Var, ce4Var, e42Var, w73Var5);
                    mt7Var2 = mt7Var;
                    k93Var.m6083l0(sr0Var2);
                    objM6051Q4 = sr0Var2;
                } else {
                    i10 = i3;
                    w73Var5 = w73Var4;
                    Object sr0Var3 = new sr0(nb3Var, objM6051Q, mt7Var, ce4Var, e42Var, w73Var5);
                    mt7Var2 = mt7Var;
                    k93Var.m6083l0(sr0Var3);
                    objM6051Q4 = sr0Var3;
                }
                ob5 ob5VarM2470L2 = ds7.m2470L(ob5Var, (y73) objM6051Q4);
                if (i9 == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (i8 == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z7 | z8;
                objM6051Q5 = k93Var.m6051Q();
                if (z9) {
                    objM6051Q5 = new sa3(w73Var5, mt7Var2, (byte) 2);
                    k93Var.m6083l0(objM6051Q5);
                } else {
                    objM6051Q5 = new sa3(w73Var5, mt7Var2, (byte) 2);
                    k93Var.m6083l0(objM6051Q5);
                }
                ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM2470L2, (y73) objM6051Q5);
                if ((57344 & i10) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objM6051Q6 = k93Var.m6051Q();
                if (z10) {
                    j3 = jM1005c;
                    objM6051Q6 = new C0541ok((byte) 3, j3);
                    k93Var.m6083l0(objM6051Q6);
                } else {
                    j3 = jM1005c;
                    objM6051Q6 = new C0541ok((byte) 3, j3);
                    k93Var.m6083l0(objM6051Q6);
                }
                ob5 ob5VarM6293p2 = kg3.m6293p(ld0.m6765r(ob5VarM12788B2, (y73) objM6051Q6), 1.0f, o01Var2, mt7Var2);
                int i14 = ((i10 >> 6) & 7168) | 48;
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM6293p2);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c2);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l2);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode2));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P2);
                n83Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i14 >> 6) & 112) | 6));
                k93Var.m6090p(true);
                long j7 = j3;
                w73Var3 = w73Var5;
                j2 = j7;
            } else {
                k93Var.m6056W();
                w73Var3 = w73Var2;
                j2 = jM1005c;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: pb3
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        e72.m2809c(nb3Var, mt7Var2, ob5Var, w73Var3, j2, n83Var, (k93) obj2, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 3072;
        w73Var2 = w73Var;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                jM1005c = j;
                if (k93Var.m6068e(jM1005c)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i & 196608) == 0) {
                if (k93Var.m6074h(n83Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i3 |= i11;
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i3 & 1, z)) {
                obj = ti1.f33974a;
                if (i12 != 0) {
                    objM6051Q7 = k93Var.m6051Q();
                    if (objM6051Q7 == obj) {
                        objM6051Q7 = new xj2((byte) 24);
                        k93Var.m6083l0(objM6051Q7);
                    }
                    w73Var4 = (w73) objM6051Q7;
                    i6 = i4;
                } else {
                    i6 = i4;
                    w73Var4 = w73Var2;
                }
                if (i6 != 0) {
                    jM1005c = bc1.m1005c(0.38f, bc1.f2448b);
                }
                objM6051Q = k93Var.m6051Q();
                if (objM6051Q == obj) {
                    objM6051Q = new Object();
                    k93Var.m6083l0(objM6051Q);
                }
                e42Var = (e42) k93Var.m6078j(oj1.f25525h);
                ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
                i7 = i3 & 14;
                if (i7 != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                zM6074h = z2 | k93Var.m6074h(objM6051Q);
                objM6051Q2 = k93Var.m6051Q();
                if (zM6074h) {
                    objM6051Q2 = new sa3(nb3Var, objM6051Q, (byte) 1);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new sa3(nb3Var, objM6051Q, (byte) 1);
                    k93Var.m6083l0(objM6051Q2);
                }
                byte b3 = nb3.f23497d;
                ni0.m7547f(nb3Var, objM6051Q, (y73) objM6051Q2, k93Var);
                objM6051Q3 = k93Var.m6051Q();
                if (objM6051Q3 == obj) {
                    long j8 = bc1.f2451e;
                    objM6051Q3 = new oo4(zl5.m13005E(new bc1(bc1.m1005c(0.075f, j8)), new bc1(bc1.m1005c(0.035f, j8))), null, 0L, 9187343241974906880L, 0);
                    k93Var.m6083l0(objM6051Q3);
                }
                o01 o01Var3 = (o01) objM6051Q3;
                if (i7 != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                boolean zM6074h4 = z3 | k93Var.m6074h(objM6051Q);
                i8 = i3 & 112;
                if (i8 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean zM6066d3 = zM6074h4 | z4 | k93Var.m6066d(ce4Var.ordinal()) | k93Var.m6070f(e42Var);
                i9 = i3 & 7168;
                if (i9 == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zM6066d3 | z5;
                objM6051Q4 = k93Var.m6051Q();
                if (z6) {
                    i10 = i3;
                    w73Var5 = w73Var4;
                    Object sr0Var4 = new sr0(nb3Var, objM6051Q, mt7Var, ce4Var, e42Var, w73Var5);
                    mt7Var2 = mt7Var;
                    k93Var.m6083l0(sr0Var4);
                    objM6051Q4 = sr0Var4;
                } else {
                    i10 = i3;
                    w73Var5 = w73Var4;
                    Object sr0Var5 = new sr0(nb3Var, objM6051Q, mt7Var, ce4Var, e42Var, w73Var5);
                    mt7Var2 = mt7Var;
                    k93Var.m6083l0(sr0Var5);
                    objM6051Q4 = sr0Var5;
                }
                ob5 ob5VarM2470L3 = ds7.m2470L(ob5Var, (y73) objM6051Q4);
                if (i9 == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (i8 == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z7 | z8;
                objM6051Q5 = k93Var.m6051Q();
                if (z9) {
                    objM6051Q5 = new sa3(w73Var5, mt7Var2, (byte) 2);
                    k93Var.m6083l0(objM6051Q5);
                } else {
                    objM6051Q5 = new sa3(w73Var5, mt7Var2, (byte) 2);
                    k93Var.m6083l0(objM6051Q5);
                }
                ob5 ob5VarM12788B3 = z14.m12788B(ob5VarM2470L3, (y73) objM6051Q5);
                if ((57344 & i10) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objM6051Q6 = k93Var.m6051Q();
                if (z10) {
                    j3 = jM1005c;
                    objM6051Q6 = new C0541ok((byte) 3, j3);
                    k93Var.m6083l0(objM6051Q6);
                } else {
                    j3 = jM1005c;
                    objM6051Q6 = new C0541ok((byte) 3, j3);
                    k93Var.m6083l0(objM6051Q6);
                }
                ob5 ob5VarM6293p3 = kg3.m6293p(ld0.m6765r(ob5VarM12788B3, (y73) objM6051Q6), 1.0f, o01Var3, mt7Var2);
                int i15 = ((i10 >> 6) & 7168) | 48;
                s15 s15VarM9036c3 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM6293p3);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c3);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l3);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode3));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P3);
                n83Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i15 >> 6) & 112) | 6));
                k93Var.m6090p(true);
                long j9 = j3;
                w73Var3 = w73Var5;
                j2 = j9;
            } else {
                k93Var.m6056W();
                w73Var3 = w73Var2;
                j2 = jM1005c;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: pb3
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        e72.m2809c(nb3Var, mt7Var2, ob5Var, w73Var3, j2, n83Var, (k93) obj2, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 24576;
        jM1005c = j;
        if ((i & 196608) == 0) {
            if (k93Var.m6074h(n83Var)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i3 |= i11;
        }
        if ((i3 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i3 & 1, z)) {
            obj = ti1.f33974a;
            if (i12 != 0) {
                objM6051Q7 = k93Var.m6051Q();
                if (objM6051Q7 == obj) {
                    objM6051Q7 = new xj2((byte) 24);
                    k93Var.m6083l0(objM6051Q7);
                }
                w73Var4 = (w73) objM6051Q7;
                i6 = i4;
            } else {
                i6 = i4;
                w73Var4 = w73Var2;
            }
            if (i6 != 0) {
                jM1005c = bc1.m1005c(0.38f, bc1.f2448b);
            }
            objM6051Q = k93Var.m6051Q();
            if (objM6051Q == obj) {
                objM6051Q = new Object();
                k93Var.m6083l0(objM6051Q);
            }
            e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
            i7 = i3 & 14;
            if (i7 != 4) {
                z2 = true;
            } else {
                z2 = true;
            }
            zM6074h = z2 | k93Var.m6074h(objM6051Q);
            objM6051Q2 = k93Var.m6051Q();
            if (zM6074h) {
                objM6051Q2 = new sa3(nb3Var, objM6051Q, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = new sa3(nb3Var, objM6051Q, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            }
            byte b4 = nb3.f23497d;
            ni0.m7547f(nb3Var, objM6051Q, (y73) objM6051Q2, k93Var);
            objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                long j10 = bc1.f2451e;
                objM6051Q3 = new oo4(zl5.m13005E(new bc1(bc1.m1005c(0.075f, j10)), new bc1(bc1.m1005c(0.035f, j10))), null, 0L, 9187343241974906880L, 0);
                k93Var.m6083l0(objM6051Q3);
            }
            o01 o01Var4 = (o01) objM6051Q3;
            if (i7 != 4) {
                z3 = true;
            } else {
                z3 = true;
            }
            boolean zM6074h5 = z3 | k93Var.m6074h(objM6051Q);
            i8 = i3 & 112;
            if (i8 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zM6066d4 = zM6074h5 | z4 | k93Var.m6066d(ce4Var.ordinal()) | k93Var.m6070f(e42Var);
            i9 = i3 & 7168;
            if (i9 == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = zM6066d4 | z5;
            objM6051Q4 = k93Var.m6051Q();
            if (z6) {
                i10 = i3;
                w73Var5 = w73Var4;
                Object sr0Var6 = new sr0(nb3Var, objM6051Q, mt7Var, ce4Var, e42Var, w73Var5);
                mt7Var2 = mt7Var;
                k93Var.m6083l0(sr0Var6);
                objM6051Q4 = sr0Var6;
            } else {
                i10 = i3;
                w73Var5 = w73Var4;
                Object sr0Var7 = new sr0(nb3Var, objM6051Q, mt7Var, ce4Var, e42Var, w73Var5);
                mt7Var2 = mt7Var;
                k93Var.m6083l0(sr0Var7);
                objM6051Q4 = sr0Var7;
            }
            ob5 ob5VarM2470L4 = ds7.m2470L(ob5Var, (y73) objM6051Q4);
            if (i9 == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (i8 == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z7 | z8;
            objM6051Q5 = k93Var.m6051Q();
            if (z9) {
                objM6051Q5 = new sa3(w73Var5, mt7Var2, (byte) 2);
                k93Var.m6083l0(objM6051Q5);
            } else {
                objM6051Q5 = new sa3(w73Var5, mt7Var2, (byte) 2);
                k93Var.m6083l0(objM6051Q5);
            }
            ob5 ob5VarM12788B4 = z14.m12788B(ob5VarM2470L4, (y73) objM6051Q5);
            if ((57344 & i10) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            objM6051Q6 = k93Var.m6051Q();
            if (z10) {
                j3 = jM1005c;
                objM6051Q6 = new C0541ok((byte) 3, j3);
                k93Var.m6083l0(objM6051Q6);
            } else {
                j3 = jM1005c;
                objM6051Q6 = new C0541ok((byte) 3, j3);
                k93Var.m6083l0(objM6051Q6);
            }
            ob5 ob5VarM6293p4 = kg3.m6293p(ld0.m6765r(ob5VarM12788B4, (y73) objM6051Q6), 1.0f, o01Var4, mt7Var2);
            int i16 = ((i10 >> 6) & 7168) | 48;
            s15 s15VarM9036c4 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode4 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l4 = k93Var.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM6293p4);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c4);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l4);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode4));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P4);
            n83Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i16 >> 6) & 112) | 6));
            k93Var.m6090p(true);
            long j11 = j3;
            w73Var3 = w73Var5;
            j2 = j11;
        } else {
            k93Var.m6056W();
            w73Var3 = w73Var2;
            j2 = jM1005c;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: pb3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    e72.m2809c(nb3Var, mt7Var2, ob5Var, w73Var3, j2, n83Var, (k93) obj2, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m2810d(final jv3 jv3Var, final long j, final ob5 ob5Var, k93 k93Var, final int i) {
        int i2;
        ae2 ae2Var;
        jv3Var.getClass();
        k93Var.m6067d0(1650394377);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6066d(jv3Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6068e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            int iOrdinal = jv3Var.ordinal();
            if (iOrdinal == 0) {
                ae2Var = (ae2) ud2.f35473o.getValue();
            } else if (iOrdinal == 1) {
                ae2Var = (ae2) ud2.f35476r.getValue();
            } else if (iOrdinal == 2) {
                ae2Var = (ae2) ud2.f35474p.getValue();
            } else {
                if (iOrdinal != 3) {
                    fr2.m3615n();
                    return;
                }
                ae2Var = (ae2) ud2.f35478t.getValue();
            }
            lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), null, ob5Var, j, k93Var, 56 | (i2 & 896) | ((i2 << 6) & 7168), 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: iu3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    e72.m2810d(jv3Var, j, ob5Var, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static ob5 m2811e(ob5 ob5Var, k99 k99Var) {
        return m2815i(ob5Var).mo6714D(new jb8(k99Var));
    }

    /* JADX INFO: renamed from: f */
    public static final int m2812f(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    /* JADX INFO: renamed from: g */
    public static final ob5 m2813g(ob5 ob5Var, final float f, final float f2, final nk3 nk3Var) {
        final boolean z;
        final int i;
        if (nk3Var != null) {
            i = 0;
            z = true;
        } else {
            z = false;
            i = 3;
        }
        return ((gb2.m3990b(f, 0.0f) <= 0 || gb2.m3990b(f2, 0.0f) <= 0) && !z) ? ob5Var : z14.m12788B(ob5Var, new y73() { // from class: hy0
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                ar7 ar7Var = (ar7) obj;
                float fMo184b = ar7Var.f1547B.mo184b() * f;
                float fMo184b2 = ar7Var.f1547B.mo184b() * f2;
                ar7Var.m568j((fMo184b <= 0.0f || fMo184b2 <= 0.0f) ? null : new gy0(fMo184b, fMo184b2, i));
                nk3 nk3Var2 = nk3Var;
                if (nk3Var2 == null) {
                    nk3Var2 = e65.f7205r;
                }
                ar7Var.m575u(nk3Var2);
                ar7Var.m565f(z);
                return dc9.f5870a;
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static final ob5 m2814h(ob5 ob5Var, k78 k78Var) {
        return z14.m12789C(ob5Var, 0.0f, 0.0f, 0.0f, 0.0f, k78Var, 1042431);
    }

    /* JADX INFO: renamed from: i */
    public static final ob5 m2815i(ob5 ob5Var) {
        return z14.m12789C(ob5Var, 0.0f, 0.0f, 0.0f, 0.0f, null, 1044479);
    }

    /* JADX INFO: renamed from: j */
    public static final String m2816j(int i, String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt) || nl8.m7642d0(" ._()+,-", cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String strM7637J0 = nl8.m7637J0(i, nl8.m7639L0(sb.toString()).toString());
        return nl8.m7654p0(strM7637J0) ? "unknown" : strM7637J0;
    }

    /* JADX INFO: renamed from: k */
    public static final u62 m2817k(id0 id0Var) {
        t07 t07Var;
        id0Var.getClass();
        mg8 mg8Var = id0Var.f14320n.f32186i;
        mg8 mg8Var2 = id0Var.f14322p.f32186i;
        if (id0Var.f14301A || (t07Var = (t07) mg8Var2.getValue()) == null) {
            return null;
        }
        long jM5005n = id0Var.m5005n();
        if (t07Var.f33185b != jM5005n || mg8Var.getValue() == null) {
            return null;
        }
        String strM7106a = AbstractC0454m7.m7106a(t07Var.f33184a);
        if (id0Var.f14301A || id0Var.m5005n() != jM5005n || !z14.m12812k(mg8Var2.getValue(), t07Var) || mg8Var.getValue() == null) {
            return null;
        }
        return new u62(jM5005n, "session:".concat(strM7106a), strM7106a);
    }

    /* JADX INFO: renamed from: l */
    public static View m2818l(View view, int i) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19824X0;
            if (declaredMethod == null) {
                declaredMethod = Class.forName("android.view.View").getDeclaredMethod("getAccessibilityViewId", null);
                ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19824X0 = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            if (z14.m12812k(declaredMethod.invoke(view, null), Integer.valueOf(i))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View viewM2818l = m2818l(viewGroup.getChildAt(i2), i);
                    if (viewM2818l != null) {
                        return viewM2818l;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX INFO: renamed from: m */
    public static final ox5 m2819m(ArrayList arrayList, aa9 aa9Var, oa1 oa1Var, C0356jl c0356jl, y73 y73Var) {
        Object objMo37c;
        Object objMo37c2;
        if (arrayList.size() <= 0) {
            return new ox5(null, y73Var.mo37c(aa9Var));
        }
        C0206fh c0206fh = (C0206fh) arrayList.get(0);
        c0206fh.getClass();
        synchronized (((gm7) oa1Var.f25078l)) {
            r80 r80Var = new r80(c0206fh);
            q80 q80Var = (q80) ((fv4) oa1Var.f25076j).m3681c(r80Var);
            if (q80Var == null) {
                q80Var = (q80) ((xe5) oa1Var.f25077k).m12116g(r80Var);
            }
            if (q80Var != null) {
                objMo37c2 = q80Var.f28493a;
            } else {
                try {
                    if (c0206fh instanceof C0206fh) {
                        Context context = c0356jl.f16381a;
                        C0206fh c0206fh2 = c0206fh instanceof C0206fh ? c0206fh : null;
                        if (c0206fh2 != null) {
                            if (!c0206fh2.f9412c && c0206fh2.f9413d == null) {
                                c0206fh2.f9413d = c0206fh2.m3504a(context);
                            }
                            c0206fh2.f9412c = true;
                            objMo37c = c0206fh2.f9413d;
                        } else {
                            objMo37c = null;
                        }
                    } else {
                        objMo37c = null;
                    }
                } catch (Exception unused) {
                    objMo37c = y73Var.mo37c(aa9Var);
                }
                r80 r80Var2 = new r80(c0206fh);
                synchronized (((gm7) oa1Var.f25078l)) {
                    try {
                        if (objMo37c == null) {
                            ((xe5) oa1Var.f25077k).m12122m(r80Var2, new q80(null));
                        } else {
                            ((fv4) oa1Var.f25076j).m3682d(r80Var2, new q80(objMo37c));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                objMo37c2 = objMo37c;
            }
        }
        if (objMo37c2 == null) {
            objMo37c2 = y73Var.mo37c(aa9Var);
        }
        return new ox5(null, C0863x8.m11948X(aa9Var.f443d, objMo37c2, c0206fh, aa9Var.f441b, aa9Var.f442c));
    }

    /* JADX INFO: renamed from: n */
    public static final pr3 m2820n() {
        pr3 pr3Var = f7264q;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.DeleteOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1VarM7216d = ml1.m7216d(6.0f, 19.0f);
        vk1VarM7216d.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        vk1VarM7216d.m11048B(8.0f);
        vk1VarM7216d.m11066y(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        vk1VarM7216d.m11049C(18.0f, 7.0f);
        vk1VarM7216d.m11049C(6.0f, 7.0f);
        vk1VarM7216d.m11061O(12.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(8.0f, 9.0f);
        vk1VarM7216d.m11048B(8.0f);
        vk1VarM7216d.m11061O(10.0f);
        vk1VarM7216d.m11049C(8.0f, 19.0f);
        vk1VarM7216d.m11049C(8.0f, 9.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(15.5f, 4.0f);
        vk1VarM7216d.m11050D(-1.0f, -1.0f);
        vk1VarM7216d.m11048B(-5.0f);
        vk1VarM7216d.m11050D(-1.0f, 1.0f);
        vk1VarM7216d.m11049C(5.0f, 4.0f);
        vk1VarM7216d.m11061O(2.0f);
        vk1VarM7216d.m11048B(14.0f);
        vk1VarM7216d.m11049C(19.0f, 4.0f);
        vk1VarM7216d.m11048B(-3.5f);
        vk1VarM7216d.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f7264q = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: o */
    public static Drawable m2821o(Context context, int i) {
        return qo7.m8814b().m8818c(context, i);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m2822p() {
        try {
            if (ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19818R0 == null) {
                ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19818R0 = Class.forName("android.os.SystemProperties");
            }
            Method declaredMethod = ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19819S0;
            if (declaredMethod == null) {
                Class cls = ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19818R0;
                declaredMethod = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19819S0 = declaredMethod;
            }
            Object objInvoke = declaredMethod != null ? declaredMethod.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return z14.m12812k(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    public static final nq7 m2823q(String str, String str2) {
        return new nq7(new pk5(400, str2, null, str, 4));
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m2824r(uk5 uk5Var) {
        uk5Var.getClass();
        if (!(uk5Var instanceof pk5)) {
            return false;
        }
        pk5 pk5Var = (pk5) uk5Var;
        int i = pk5Var.f27406i;
        fp3 fp3Var = fp3.f9749k;
        return i == fp3.f9760v.f9762i && z14.m12812k(pk5Var.f27409l, "CONNECTIONS_HIDDEN");
    }

    /* JADX INFO: renamed from: s */
    public static boolean m2825s(int i) {
        a04 a04VarMo6876m = c04.f3512a.mo6876m();
        dz8.Companion.getClass();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        dz8 dz8VarM2183b = cz8.m2183b(zoneIdSystemDefault);
        a04VarMo6876m.getClass();
        Instant instant = new bs4(i + 1, 1, 1).f3198i.atStartOfDay(dz8VarM2183b.f6956a).toInstant();
        instant.getClass();
        a04 a04Var = a04.f11k;
        return a04VarMo6876m.compareTo(C0958zt.m13113s(instant.getEpochSecond(), (long) instant.getNano())) < 0;
    }

    /* JADX INFO: renamed from: t */
    public static final String m2826t(Context context, int i) {
        context.getClass();
        Locale locale = Locale.getDefault();
        if (z14.m12812k(context.getResources().getConfiguration().getLocales().get(0), locale)) {
            String string = context.getString(i);
            string.getClass();
            return string;
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        String string2 = context.createConfigurationContext(configuration).getString(i);
        string2.getClass();
        return string2;
    }

    /* JADX INFO: renamed from: u */
    public static final ob5 m2827u(ob5 ob5Var, y73 y73Var) {
        return ob5Var.mo6714D(new yy2(y73Var));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public static final Object m2828v(eb0 eb0Var, y73 y73Var, nn1 nn1Var) {
        mb0 mb0Var;
        if (nn1Var instanceof mb0) {
            mb0Var = (mb0) nn1Var;
            int i = mb0Var.f21138n;
            if ((i & Integer.MIN_VALUE) != 0) {
                mb0Var.f21138n = i - Integer.MIN_VALUE;
            } else {
                mb0Var = new mb0(nn1Var);
            }
        } else {
            mb0Var = new mb0(nn1Var);
        }
        Object objMo37c = mb0Var.f21137m;
        int i2 = mb0Var.f21138n;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo37c);
                mb0Var.f21136l = eb0Var;
                mb0Var.f21138n = 1;
                objMo37c = y73Var.mo37c(mb0Var);
                Object obj = ap1.f1423i;
                if (objMo37c == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                eb0Var = mb0Var.f21136l;
                yy4.m12769w(objMo37c);
            }
            return new pq7(objMo37c);
        } catch (IOException unused) {
            return new nq7(eb0Var);
        } catch (m90 unused2) {
            return new nq7(eb0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0062 A[EDGE_INSN: B:104:0x0062->B:20:0x0062 BREAK  A[LOOP:2: B:15:0x0047->B:18:0x0057], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[LOOP:2: B:15:0x0047->B:18:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0114  */
    /* JADX WARN: Code duplicated, block: B:58:0x011b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0124  */
    /* JADX WARN: Code duplicated, block: B:61:0x0129  */
    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135  */
    /* JADX WARN: Code duplicated, block: B:66:0x013d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0141  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149  */
    /* JADX WARN: Code duplicated, block: B:70:0x014d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0155  */
    /* JADX WARN: Code duplicated, block: B:73:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0165  */
    /* JADX WARN: Code duplicated, block: B:76:0x016b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0173  */
    /* JADX WARN: Code duplicated, block: B:79:0x0177  */
    /* JADX WARN: Code duplicated, block: B:81:0x017f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0184  */
    /* JADX WARN: Code duplicated, block: B:84:0x018d  */
    /* JADX INFO: renamed from: w */
    public static s41 m2829w(af3 af3Var) {
        int i;
        int length;
        int length2;
        int i2;
        String string;
        int i3;
        String string2;
        af3 af3Var2 = af3Var;
        int size = af3Var2.size();
        int i4 = 0;
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iM10831n = -1;
        int iM10831n2 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iM10831n3 = -1;
        int iM10831n4 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i4 < size) {
            String strM8852k = qp4.m8852k(af3Var2, i4);
            String strM8854m = qp4.m8854m(af3Var2, i4);
            if (strM8852k.equalsIgnoreCase("Cache-Control")) {
                if (str == null) {
                    str = strM8854m;
                }
                i = 0;
                while (i < strM8854m.length()) {
                    length = strM8854m.length();
                    length2 = i;
                    while (true) {
                        if (length2 < length) {
                            i2 = size;
                            length2 = strM8854m.length();
                            break;
                        }
                        i2 = size;
                        if (!nl8.m7642d0("=,;", strM8854m.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = i2;
                    }
                    string = nl8.m7639L0(strM8854m.substring(i, length2)).toString();
                    if (length2 != strM8854m.length() || strM8854m.charAt(length2) == ',' || strM8854m.charAt(length2) == ';') {
                        i3 = length2 + 1;
                        string2 = null;
                    } else {
                        int length3 = length2 + 1;
                        byte[] bArr = ux9.f36267a;
                        int length4 = strM8854m.length();
                        while (true) {
                            if (length3 < length4) {
                                char cCharAt = strM8854m.charAt(length3);
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length3++;
                            } else {
                                length3 = strM8854m.length();
                                break;
                            }
                        }
                        if (length3 >= strM8854m.length() || strM8854m.charAt(length3) != '\"') {
                            int length5 = strM8854m.length();
                            int length6 = length3;
                            while (true) {
                                if (length6 >= length5) {
                                    length6 = strM8854m.length();
                                    break;
                                }
                                int i5 = length5;
                                if (nl8.m7642d0(",;", strM8854m.charAt(length6))) {
                                    break;
                                }
                                length6++;
                                length5 = i5;
                            }
                            int i6 = length6;
                            string2 = nl8.m7639L0(strM8854m.substring(length3, length6)).toString();
                            i3 = i6;
                        } else {
                            int i7 = length3 + 1;
                            int iM7651m0 = nl8.m7651m0(strM8854m, '\"', i7, 4);
                            string2 = strM8854m.substring(i7, iM7651m0);
                            i3 = iM7651m0 + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        i = i3;
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        i = i3;
                        z3 = true;
                    } else {
                        if ("max-age".equalsIgnoreCase(string)) {
                            iM10831n = ux9.m10831n(-1, string2);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iM10831n2 = ux9.m10831n(-1, string2);
                        } else if ("private".equalsIgnoreCase(string)) {
                            i = i3;
                            z4 = true;
                        } else if ("public".equalsIgnoreCase(string)) {
                            i = i3;
                            z5 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            i = i3;
                            z6 = true;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iM10831n3 = ux9.m10831n(Integer.MAX_VALUE, string2);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iM10831n4 = ux9.m10831n(-1, string2);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            i = i3;
                            z7 = true;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            i = i3;
                            z8 = true;
                        } else {
                            i = i3;
                            if ("immutable".equalsIgnoreCase(string)) {
                                z9 = true;
                            }
                        }
                        i = i3;
                    }
                    size = i2;
                }
                i4++;
                af3Var2 = af3Var;
                size = size;
            } else {
                if (strM8852k.equalsIgnoreCase("Pragma")) {
                }
                i4++;
                af3Var2 = af3Var;
                size = size;
            }
            z = false;
            i = 0;
            while (i < strM8854m.length()) {
                length = strM8854m.length();
                length2 = i;
                while (true) {
                    if (length2 < length) {
                        i2 = size;
                        length2 = strM8854m.length();
                        break;
                    }
                    i2 = size;
                    if (!nl8.m7642d0("=,;", strM8854m.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    size = i2;
                }
                string = nl8.m7639L0(strM8854m.substring(i, length2)).toString();
                if (length2 != strM8854m.length()) {
                    i3 = length2 + 1;
                    string2 = null;
                } else {
                    i3 = length2 + 1;
                    string2 = null;
                }
                if ("no-cache".equalsIgnoreCase(string)) {
                    i = i3;
                    z2 = true;
                } else if ("no-store".equalsIgnoreCase(string)) {
                    i = i3;
                    z3 = true;
                } else {
                    if ("max-age".equalsIgnoreCase(string)) {
                        iM10831n = ux9.m10831n(-1, string2);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iM10831n2 = ux9.m10831n(-1, string2);
                    } else if ("private".equalsIgnoreCase(string)) {
                        i = i3;
                        z4 = true;
                    } else if ("public".equalsIgnoreCase(string)) {
                        i = i3;
                        z5 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        i = i3;
                        z6 = true;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iM10831n3 = ux9.m10831n(Integer.MAX_VALUE, string2);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iM10831n4 = ux9.m10831n(-1, string2);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        i = i3;
                        z7 = true;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        i = i3;
                        z8 = true;
                    } else {
                        i = i3;
                        if ("immutable".equalsIgnoreCase(string)) {
                            z9 = true;
                        }
                    }
                    i = i3;
                }
                size = i2;
            }
            i4++;
            af3Var2 = af3Var;
            size = size;
        }
        return new s41(z2, z3, iM10831n, iM10831n2, z4, z5, z6, iM10831n3, iM10831n4, z7, z8, z9, !z ? null : str);
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m2830x(String str) {
        str.getClass();
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    public static final bh1 m2831y(int i, i83 i83Var, k93 k93Var) {
        Object objM6051Q = k93Var.m6051Q();
        if (objM6051Q == ti1.f33974a) {
            objM6051Q = new bh1(i, true, i83Var);
            k93Var.m6083l0(objM6051Q);
        }
        bh1 bh1Var = (bh1) objM6051Q;
        if (!bh1Var.f2638k.equals(i83Var)) {
            bh1Var.f2638k = i83Var;
            if (bh1Var.f2637j) {
                hj7 hj7Var = bh1Var.f2639l;
                if (hj7Var != null) {
                    hj1 hj1Var = hj7Var.f12917a;
                    if (hj1Var != null) {
                        hj1Var.m4559s(hj7Var, null);
                    }
                    bh1Var.f2639l = null;
                }
                ArrayList arrayList = bh1Var.f2640m;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        hj7 hj7Var2 = (hj7) arrayList.get(i2);
                        hj1 hj1Var2 = hj7Var2.f12917a;
                        if (hj1Var2 != null) {
                            hj1Var2.m4559s(hj7Var2, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return bh1Var;
    }

    /* JADX INFO: renamed from: z */
    public static int[] m2832z(Collection collection) {
        if (collection instanceof h24) {
            h24 h24Var = (h24) collection;
            return Arrays.copyOfRange(h24Var.f12068i, h24Var.f12069j, h24Var.f12070k);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            obj.getClass();
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }
}
