package p000;

import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s52 {

    /* JADX INFO: renamed from: a */
    public static final long f31600a = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: b */
    public static final long f31601b = jo7.m5801h(4294920521L);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0176  */
    /* JADX WARN: Code duplicated, block: B:31:0x0180  */
    /* JADX INFO: renamed from: a */
    public static final void m9586a(String str, k93 k93Var, int i) {
        k93Var.m6067d0(1612829724);
        int i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            ob5 ob5VarM7970n = ob8.m7970n(lb5.f19503i, 28.0f);
            String lowerCase = nl8.m7639L0(str).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            switch (lowerCase) {
                case "android":
                    k93Var.m6065c0(-553821254);
                    pr3 pr3VarM8125e = j15.f15498E;
                    if (pr3VarM8125e == null) {
                        or3 or3Var = new or3("Filled.Android", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i3 = hi9.f12865a;
                        te8 te8Var = new te8(bc1.f2448b);
                        vk1 vk1Var = new vk1((byte) 14);
                        vk1Var.m11052F(17.6f, 9.48f);
                        vk1Var.m11050D(1.84f, -3.18f);
                        vk1Var.m11066y(0.16f, -0.31f, 0.04f, -0.69f, -0.26f, -0.85f);
                        vk1Var.m11066y(-0.29f, -0.15f, -0.65f, -0.06f, -0.83f, 0.22f);
                        vk1Var.m11050D(-1.88f, 3.24f);
                        vk1Var.m11066y(-2.86f, -1.21f, -6.08f, -1.21f, -8.94f, 0.0f);
                        vk1Var.m11049C(5.65f, 5.67f);
                        vk1Var.m11066y(-0.19f, -0.29f, -0.58f, -0.38f, -0.87f, -0.2f);
                        vk1Var.m11065x(4.5f, 5.65f, 4.41f, 6.01f, 4.56f, 6.3f);
                        vk1Var.m11049C(6.4f, 9.48f);
                        vk1Var.m11065x(3.3f, 11.25f, 1.28f, 14.44f, 1.0f, 18.0f);
                        vk1Var.m11048B(22.0f);
                        vk1Var.m11065x(22.72f, 14.44f, 20.7f, 11.25f, 17.6f, 9.48f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(7.0f, 15.25f);
                        vk1Var.m11066y(-0.69f, 0.0f, -1.25f, -0.56f, -1.25f, -1.25f);
                        vk1Var.m11066y(0.0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f);
                        vk1Var.m11055I(8.25f, 13.31f, 8.25f, 14.0f);
                        vk1Var.m11065x(8.25f, 14.69f, 7.69f, 15.25f, 7.0f, 15.25f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(17.0f, 15.25f);
                        vk1Var.m11066y(-0.69f, 0.0f, -1.25f, -0.56f, -1.25f, -1.25f);
                        vk1Var.m11066y(0.0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f);
                        vk1Var.m11056J(1.25f, 0.56f, 1.25f, 1.25f);
                        vk1Var.m11065x(18.25f, 14.69f, 17.69f, 15.25f, 17.0f, 15.25f);
                        vk1Var.m11064w();
                        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                        pr3VarM8125e = or3Var.m8125e();
                        j15.f15498E = pr3VarM8125e;
                    }
                    lq3.m6935a(pr3VarM8125e, null, ob5VarM7970n, bc1.f2451e, k93Var, 3504, 0);
                    k93Var.m6090p(false);
                    break;
                case "ios":
                    k93Var.m6065c0(-553824500);
                    lq3.m6936b(hr3.m4698b((ae2) ud2.f35471m.getValue(), k93Var, 0), null, ob5VarM7970n, bc1.f2451e, k93Var, 3512, 0);
                    k93Var.m6090p(false);
                    break;
                case "web":
                    k93Var.m6065c0(-553815907);
                    lq3.m6935a(kf2.m6239s(), null, ob5VarM7970n, bc1.f2451e, k93Var, 3504, 0);
                    k93Var.m6090p(false);
                    break;
                case "desktop":
                    k93Var.m6065c0(-553818563);
                    pr3 pr3VarM8125e2 = a25.f78n;
                    if (pr3VarM8125e2 == null) {
                        or3 or3Var2 = new or3("Outlined.Computer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i4 = hi9.f12865a;
                        te8 te8Var2 = new te8(bc1.f2448b);
                        vk1 vk1VarM7216d = ml1.m7216d(20.0f, 18.0f);
                        vk1VarM7216d.m11066y(1.1f, 0.0f, 1.99f, -0.9f, 1.99f, -2.0f);
                        vk1VarM7216d.m11049C(22.0f, 6.0f);
                        vk1VarM7216d.m11066y(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        vk1VarM7216d.m11047A(4.0f);
                        vk1VarM7216d.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        vk1VarM7216d.m11061O(10.0f);
                        vk1VarM7216d.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        vk1VarM7216d.m11047A(0.0f);
                        vk1VarM7216d.m11061O(2.0f);
                        vk1VarM7216d.m11048B(24.0f);
                        vk1VarM7216d.m11061O(-2.0f);
                        vk1VarM7216d.m11048B(-4.0f);
                        vk1VarM7216d.m11064w();
                        vk1VarM7216d.m11052F(4.0f, 6.0f);
                        vk1VarM7216d.m11048B(16.0f);
                        vk1VarM7216d.m11061O(10.0f);
                        vk1VarM7216d.m11047A(4.0f);
                        vk1VarM7216d.m11060N(6.0f);
                        vk1VarM7216d.m11064w();
                        or3.m8122d(or3Var2, (ArrayList) vk1VarM7216d.f37208i, te8Var2);
                        pr3VarM8125e2 = or3Var2.m8125e();
                        a25.f78n = pr3VarM8125e2;
                    }
                    lq3.m6935a(pr3VarM8125e2, null, ob5VarM7970n, bc1.f2451e, k93Var, 3504, 0);
                    k93Var.m6090p(false);
                    break;
                default:
                    k93Var.m6065c0(-553813284);
                    pr3 pr3VarM8125e3 = C0863x8.f39944w;
                    if (pr3VarM8125e3 == null) {
                        or3 or3Var3 = new or3("Outlined.Devices", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i5 = hi9.f12865a;
                        te8 te8Var3 = new te8(bc1.f2448b);
                        vk1 vk1Var2 = new vk1((byte) 14);
                        vk1Var2.m11052F(4.0f, 6.0f);
                        vk1Var2.m11048B(18.0f);
                        vk1Var2.m11049C(22.0f, 4.0f);
                        vk1Var2.m11049C(4.0f, 4.0f);
                        vk1Var2.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        vk1Var2.m11061O(11.0f);
                        vk1Var2.m11049C(0.0f, 17.0f);
                        vk1Var2.m11061O(3.0f);
                        vk1Var2.m11048B(14.0f);
                        vk1Var2.m11061O(-3.0f);
                        vk1Var2.m11049C(4.0f, 17.0f);
                        vk1Var2.m11049C(4.0f, 6.0f);
                        vk1Var2.m11064w();
                        vk1Var2.m11052F(23.0f, 8.0f);
                        vk1Var2.m11048B(-6.0f);
                        vk1Var2.m11066y(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        vk1Var2.m11061O(10.0f);
                        vk1Var2.m11066y(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        vk1Var2.m11048B(6.0f);
                        vk1Var2.m11066y(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        vk1Var2.m11049C(24.0f, 9.0f);
                        vk1Var2.m11066y(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        vk1Var2.m11064w();
                        vk1Var2.m11052F(22.0f, 17.0f);
                        vk1Var2.m11048B(-4.0f);
                        vk1Var2.m11061O(-7.0f);
                        vk1Var2.m11048B(4.0f);
                        vk1Var2.m11061O(7.0f);
                        vk1Var2.m11064w();
                        or3.m8122d(or3Var3, (ArrayList) vk1Var2.f37208i, te8Var3);
                        pr3VarM8125e3 = or3Var3.m8125e();
                        C0863x8.f39944w = pr3VarM8125e3;
                    }
                    lq3.m6935a(pr3VarM8125e3, null, ob5VarM7970n, bc1.f2451e, k93Var, 3504, 0);
                    k93Var.m6090p(false);
                    break;
            }
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0239gd(str, i, (byte) 4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9587b(final n52 n52Var, final y73 y73Var, final long j, final boolean z, boolean z2, boolean z3, w73 w73Var, k93 k93Var, final int i, final int i2) {
        boolean z4;
        int i3;
        boolean z5;
        int i4;
        w73 w73Var2;
        int i5;
        final boolean z6;
        final boolean z7;
        final w73 w73Var3;
        w73 w73Var4;
        String strM5641b;
        boolean z8;
        w73 w73Var5;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1204079466);
        int i6 = i | (k93Var2.m6070f(n52Var) ? 4 : 2) | (k93Var2.m6074h(y73Var) ? 32 : 16) | (k93Var2.m6068e(j) ? 256 : 128);
        int i7 = i2 & 16;
        if (i7 != 0) {
            i3 = i6 | 24576;
            z4 = z2;
        } else {
            z4 = z2;
            i3 = i6 | (k93Var2.m6072g(z4) ? 16384 : 8192);
        }
        int i8 = i2 & 32;
        if (i8 != 0) {
            i4 = i3 | 196608;
            z5 = z3;
        } else {
            z5 = z3;
            i4 = i3 | (k93Var2.m6072g(z5) ? 131072 : 65536);
        }
        int i9 = i2 & 64;
        if (i9 != 0) {
            i5 = i4 | 1572864;
            w73Var2 = w73Var;
        } else {
            w73Var2 = w73Var;
            i5 = i4 | (k93Var2.m6074h(w73Var2) ? 1048576 : 524288);
        }
        if (k93Var2.m6053T(i5 & 1, (599187 & i5) != 599186)) {
            if (i7 != 0) {
                z4 = false;
            }
            if (i8 != 0) {
                z5 = true;
            }
            C0769up c0769up = ti1.f33974a;
            if (i9 != 0) {
                Object objM6051Q = k93Var2.m6051Q();
                if (objM6051Q == c0769up) {
                    objM6051Q = new u42((byte) 2);
                    k93Var2.m6083l0(objM6051Q);
                }
                w73Var4 = (w73) objM6051Q;
            } else {
                w73Var4 = w73Var2;
            }
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), z ? 48.0f : 62.0f, 0.0f, 2);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7966j);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z9 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z9) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            int i10 = i5;
            m9586a(n52Var.f23255d, k93Var2, 0);
            if4 if4VarM10165h = tc5.m10165h(lb5Var, 14.0f, k93Var2, 1.0f, true);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new xp1((byte) 20);
                k93Var2.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM2744b = e38.m2744b(if4VarM10165h, true, (y73) objM6051Q2);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM2744b);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            boolean z10 = z4;
            boolean z11 = z5;
            pw8.m8565b(n52Var.f23254c, null, bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 2, false, 2, 0, null, null, k93Var, 24960, 25008, 239466);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 6.0f));
            String str = (String) y73Var.mo37c(n52Var.f23258g);
            if (n52Var.f23263l) {
                strM5641b = jd4.m5641b(mc4.f21662e9, new Object[0]);
            } else {
                long j2 = n52Var.f23260i;
                long j3 = (1 > j2 || j2 > j) ? -1L : j - j2;
                if (j3 < 0) {
                    strM5641b = jd4.m5641b(mc4.f21587Z8, new Object[0]);
                } else if (j3 < 60000) {
                    strM5641b = jd4.m5641b(mc4.f21822p, new Object[0]);
                } else if (j3 < 3600000) {
                    strM5641b = jd4.m5641b(mc4.f21838q, Long.valueOf(j3 / 60000));
                } else {
                    strM5641b = j3 < 86400000 ? jd4.m5641b(mc4.f21806o, Long.valueOf(j3 / 3600000)) : jd4.m5641b(mc4.f21790n, Long.valueOf(j3 / 86400000));
                }
            }
            if (str == null || nl8.m7654p0(str)) {
                str = null;
            }
            pw8.m8565b(xb1.m12066q0(r00.m9055G(new String[]{str, strM5641b}), " · ", null, null, null, 62), null, f31600a, qu4.m8958n(10.5d), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            if (z) {
                z8 = z11;
                w73Var5 = w73Var4;
                k93Var2.m6065c0(751504732);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(750998285);
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 8.0f));
                w73Var5 = w73Var4;
                z14.m12806d(w73Var5, ob8.m7970n(lb5Var, 48.0f), z11, null, null, e72.m2831y(-45646803, new xm0(z10, n52Var, z11), k93Var2), k93Var2, ((i10 >> 18) & 14) | 1572912 | ((i10 >> 9) & 896), 56);
                z8 = z11;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            z6 = z10;
            w73Var3 = w73Var5;
            z7 = z8;
        } else {
            k93Var2.m6056W();
            z6 = z4;
            z7 = z5;
            w73Var3 = w73Var2;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(y73Var, j, z, z6, z7, w73Var3, i, i2) { // from class: q52

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ y73 f28368j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ long f28369k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ boolean f28370l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ boolean f28371m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ boolean f28372n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ w73 f28373o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ byte f28374p;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.f28374p = i2;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(3073);
                    s52.m9587b(this.f28367i, this.f28368j, this.f28369k, this.f28370l, this.f28371m, this.f28372n, this.f28373o, (k93) obj, iM4828F, this.f28374p);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9588c(v52 v52Var, w73 w73Var, w73 w73Var2, y73 y73Var, w73 w73Var3, w73 w73Var4, w73 w73Var5, y73 y73Var2, float f, ob5 ob5Var, jy7 jy7Var, long j, k93 k93Var, int i) {
        int i2;
        w73 w73Var6;
        y73 y73Var3;
        ob5 ob5Var2;
        jy7 jy7Var2;
        long j2;
        jy7 jy7VarM6740H;
        long jM12c;
        ob5 ob5Var3;
        Object obj;
        k93 k93Var2 = k93Var;
        v52Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        y73Var.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        w73Var5.getClass();
        y73Var2.getClass();
        k93Var2.m6067d0(-1067200611);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(v52Var) : k93Var2.m6074h(v52Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            w73Var6 = w73Var2;
            i2 |= k93Var2.m6074h(w73Var6) ? 256 : 128;
        } else {
            w73Var6 = w73Var2;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6074h(y73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6074h(w73Var3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var2.m6074h(w73Var4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var2.m6074h(w73Var5) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            y73Var3 = y73Var2;
            i2 |= k93Var2.m6074h(y73Var3) ? 8388608 : 4194304;
        } else {
            y73Var3 = y73Var2;
        }
        if ((100663296 & i) == 0) {
            i2 |= k93Var2.m6064c(f) ? 67108864 : 33554432;
        }
        int i3 = i2 | 805306368;
        if (k93Var2.m6053T(i3 & 1, (i3 & 306783379) != 306783378)) {
            k93Var2.m6058Y();
            if ((i & 1) == 0 || k93Var2.m6036B()) {
                jy7VarM6740H = ld0.m6740H(k93Var2);
                jM12c = c04.f3512a.mo6876m().m12c();
                ob5Var3 = lb5.f19503i;
            } else {
                k93Var2.m6056W();
                ob5Var3 = ob5Var;
                jy7VarM6740H = jy7Var;
                jM12c = j;
            }
            k93Var2.m6091q();
            String strM2880a = ec4.m2880a((dl8) tj8.f34119W.getValue(), new Object[0], k93Var2);
            long j3 = jM12c;
            bh1 bh1VarM2831y = e72.m2831y(-1041072080, new uj0(v52Var, w73Var6, y73Var3, jM12c, w73Var3, y73Var), k93Var2);
            int i4 = i3 >> 18;
            ob5 ob5Var4 = ob5Var3;
            u68.m10642a(strM2880a, w73Var, f, ob5Var4, jy7VarM6740H, "devices_settings_compact_title", null, null, bh1VarM2831y, k93Var, (i3 & 112) | 100859904 | (i4 & 896) | (i4 & 7168), 192);
            ob5Var2 = ob5Var4;
            jy7 jy7Var3 = jy7VarM6740H;
            k93Var2 = k93Var;
            k52 k52Var = v52Var.f36612h;
            if (k52Var == null) {
                k93Var2.m6065c0(-1621357625);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-1621357624);
                String str = null;
                j52 j52Var = k52Var instanceof j52 ? (j52) k52Var : null;
                if (j52Var != null) {
                    String str2 = j52Var.f15715a;
                    ArrayList arrayListM10954b = v52Var.m10954b();
                    int size = arrayListM10954b.size();
                    int i5 = 0;
                    do {
                        if (i5 >= size) {
                            obj = null;
                            break;
                        } else {
                            obj = arrayListM10954b.get(i5);
                            i5++;
                        }
                    } while (!z14.m12812k(((n52) obj).f23252a, str2));
                    n52 n52Var = (n52) obj;
                    if (n52Var != null) {
                        str = n52Var.f23254c;
                    }
                }
                ld0.m6748a(w73Var4, e72.m2831y(1613900307, new C0202fd(w73Var5, (byte) 2), k93Var2), null, e72.m2831y(-1991940271, new C0202fd(w73Var4, (byte) 3), k93Var2), e72.m2831y(-1302813553, new C0928z(k52Var, (byte) 18), k93Var2), e72.m2831y(-958250194, new C0090cd(k52Var, str, (byte) 16), k93Var2), null, jo7.m5801h(4279769112L), 0L, 0L, 0L, null, k93Var, ((i3 >> 15) & 14) | 102435888, 0, 16020);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
            jy7Var2 = jy7Var3;
            j2 = j3;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
            jy7Var2 = jy7Var;
            j2 = j;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new r52(v52Var, w73Var, w73Var2, y73Var, w73Var3, w73Var4, w73Var5, y73Var2, f, ob5Var2, jy7Var2, j2, i);
        }
    }
}
