package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bc8 {

    /* JADX INFO: renamed from: a */
    public static final float f2473a = r00.f29635F;

    /* JADX INFO: renamed from: b */
    public static final float f2474b;

    /* JADX INFO: renamed from: c */
    public static final kj9 f2475c;

    static {
        float f = r00.f29633D;
        f2474b = f;
        AbstractC0021ak.m336e(f, r00.f29632C);
        f2475c = new kj9(yb8.f41651p);
    }

    /* JADX INFO: renamed from: a */
    public static final void m1106a(final float f, final y73 y73Var, final ob5 ob5Var, final boolean z, final w73 w73Var, tb8 tb8Var, ee5 ee5Var, int i, final bh1 bh1Var, final bh1 bh1Var2, final fb1 fb1Var, k93 k93Var, final int i2) {
        final int i3;
        final tb8 tb8Var2;
        final ee5 ee5Var2;
        tb8 tb8VarM10984a;
        int i4;
        ee5 ee5Var3;
        k93Var.m6067d0(985901935);
        int i5 = i2 | (k93Var.m6064c(f) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6070f(ob5Var) ? 256 : 128) | (k93Var.m6072g(z) ? 2048 : 1024) | (k93Var.m6074h(w73Var) ? 16384 : 8192) | 1638400;
        char c = k93Var.m6070f(fb1Var) ? (char) 4 : (char) 2;
        if (k93Var.m6053T(i5 & 1, ((306783379 & i5) == 306783378 && (c & 3) == 2) ? false : true)) {
            k93Var.m6058Y();
            int i6 = i2 & 1;
            C0769up c0769up = ti1.f33974a;
            if (i6 == 0 || k93Var.m6036B()) {
                int i7 = vb8.f36834a;
                tb8VarM10984a = vb8.m10984a(k93Var);
                i4 = i5 & (-458753);
                Object objM6051Q = k93Var.m6051Q();
                if (objM6051Q == c0769up) {
                    objM6051Q = new ee5();
                    k93Var.m6083l0(objM6051Q);
                }
                ee5Var3 = (ee5) objM6051Q;
            } else {
                k93Var.m6056W();
                i4 = i5 & (-458753);
                tb8VarM10984a = tb8Var;
                ee5Var3 = ee5Var;
            }
            k93Var.m6091q();
            boolean z2 = (((c & 14) ^ 6) > 4 && k93Var.m6070f(fb1Var)) || (c & 6) == 4;
            Object objM6051Q2 = k93Var.m6051Q();
            if (z2 || objM6051Q2 == c0769up) {
                i3 = i;
                objM6051Q2 = new dc8(f, i3, w73Var, fb1Var);
                k93Var.m6083l0(objM6051Q2);
            } else {
                i3 = i;
            }
            dc8 dc8Var = (dc8) objM6051Q2;
            dc8Var.f5852b = w73Var;
            dc8Var.f5855e = y73Var;
            dc8Var.m2333b(f);
            m1107b(dc8Var, ob5Var, z, null, ee5Var3, bh1Var, bh1Var2, k93Var, ((i4 >> 3) & 1008) | 1794048);
            tb8Var2 = tb8VarM10984a;
            ee5Var2 = ee5Var3;
        } else {
            i3 = i;
            k93Var.m6056W();
            tb8Var2 = tb8Var;
            ee5Var2 = ee5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(f, y73Var, ob5Var, z, w73Var, tb8Var2, ee5Var2, i3, bh1Var, bh1Var2, fb1Var, i2) { // from class: wb8

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ float f38479i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ y73 f38480j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ob5 f38481k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ boolean f38482l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ w73 f38483m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ tb8 f38484n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ ee5 f38485o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ byte f38486p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ bh1 f38487q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ bh1 f38488r;

                /* JADX INFO: renamed from: s */
                public final /* synthetic */ fb1 f38489s;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(918552577);
                    bc8.m1106a(this.f38479i, this.f38480j, this.f38481k, this.f38482l, this.f38483m, this.f38484n, this.f38485o, this.f38486p, this.f38487q, this.f38488r, this.f38489s, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m1107b(dc8 dc8Var, ob5 ob5Var, boolean z, tb8 tb8Var, ee5 ee5Var, bh1 bh1Var, bh1 bh1Var2, k93 k93Var, int i) {
        int i2;
        tb8 tb8Var2;
        int i3;
        tb8 tb8VarM10984a;
        k93Var.m6067d0(409861960);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(dc8Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6070f(ee5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var.m6074h(bh1Var2) ? 1048576 : 524288;
        }
        if (k93Var.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                int i4 = vb8.f36834a;
                i3 = i2 & (-7169);
                tb8VarM10984a = vb8.m10984a(k93Var);
            } else {
                k93Var.m6056W();
                i3 = i2 & (-7169);
                tb8VarM10984a = tb8Var;
            }
            k93Var.m6091q();
            if (dc8Var.f5851a < 0) {
                fr2.m3618q("steps should be >= 0");
                return;
            } else {
                int i5 = i3 >> 3;
                m1108c(ob5Var, dc8Var, z, ee5Var, bh1Var, bh1Var2, k93Var, (i5 & 14) | ((i3 << 3) & 112) | (i3 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752));
                tb8Var2 = tb8VarM10984a;
            }
        } else {
            k93Var.m6056W();
            tb8Var2 = tb8Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new c91(dc8Var, ob5Var, z, tb8Var2, ee5Var, bh1Var, bh1Var2, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m1108c(ob5 ob5Var, dc8 dc8Var, boolean z, ee5 ee5Var, bh1 bh1Var, bh1 bh1Var2, k93 k93Var, int i) {
        int i2;
        bh1 bh1Var3;
        dc8 dc8Var2;
        ob5 ob5VarM7980x;
        float f;
        float f2;
        bh1 bh1Var4 = bh1Var2;
        fb1 fb1Var = dc8Var.f5853c;
        k93Var.m6067d0(898172835);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(dc8Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6070f(ee5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6074h(bh1Var4) ? 131072 : 65536;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            boolean z2 = k93Var.m6078j(oj1.f25531n) == ce4.f4131j;
            dc8Var.f5860j = z2;
            gy5 gy5Var = dc8Var.f5854d;
            bv5 bv5Var = dc8Var.f5863m;
            boolean z3 = bv5Var == bv5.f3295j && z2;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM1244b = z ? bp8.m1244b(lb5Var, dc8Var, ee5Var, new xq0(ee5Var, dc8Var, (byte) 3)) : lb5Var;
            bv5 bv5Var2 = dc8Var.f5863m;
            boolean zBooleanValue = ((Boolean) dc8Var.f5864n.getValue()).booleanValue();
            boolean zM6074h = k93Var.m6074h(dc8Var);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6074h || objM6051Q == c0769up) {
                objM6051Q = new C0085c8(dc8Var, (nn1) null, (byte) 4);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5Var2 = ob5VarM1244b;
            bd2 bd2Var = new bd2(dc8Var, bv5Var2, z, ee5Var, zBooleanValue, ed2.f7532a, (n83) objM6051Q, z3);
            bv5 bv5Var3 = bv5.f3294i;
            ub8 ub8Var = ub8.f35399i;
            if (bv5Var == bv5Var3) {
                ob5VarM7980x = ob8.m7977u(C0860x5.m11837F(lb5Var, ub8Var));
            } else {
                ob5 ob5VarM11837F = C0860x5.m11837F(lb5Var, ub8Var);
                vu2 vu2Var = ob8.f25152a;
                ob5VarM7980x = ob8.m7980x(ob5VarM11837F, fv7.f10118w, false);
            }
            ik3 ik3Var = e14.f7015a;
            ob5 ob5VarMo6714D = ob5Var.mo6714D(va5.f36806i);
            float f3 = f2474b;
            float f4 = f2473a;
            if (bv5Var == bv5Var3) {
                f2 = f3;
                f = f4;
            } else {
                f = f3;
                f2 = f4;
            }
            ob5 ob5VarMo6714D2 = e38.m2744b(ob8.m7969m(ob5VarMo6714D, f, f2, 0.0f, 0.0f, 12), false, new zh0(z, dc8Var, (byte) 9)).mo6714D(bv5Var == bv5Var3 ? AbstractC0119d3.f5412b : AbstractC0119d3.f5411a);
            final float fM4324h = gy5Var.m4324h();
            ob5 ob5Var3 = ob5VarM7980x;
            final fb1 fb1Var2 = new fb1(fb1Var.f9141a, fb1Var.f9142b);
            final byte b = dc8Var.f5851a;
            ob5 ob5VarM6299v = kg3.m6299v(e38.m2744b(ob5VarMo6714D2, true, new y73() { // from class: na7
                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj) {
                    Float fValueOf = Float.valueOf(fM4324h);
                    fb1 fb1Var3 = fb1Var2;
                    m38.m7096n((o38) obj, new da7(((Number) nv4.m7757p(fValueOf, fb1Var3)).floatValue(), fb1Var3, b));
                    return dc9.f5870a;
                }
            }), z, ee5Var);
            byte b2 = dc8Var.f5851a;
            float fM4324h2 = gy5Var.m4324h();
            boolean zM6074h2 = k93Var.m6074h(dc8Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new xb8(dc8Var, (byte) 0);
                k93Var.m6083l0(objM6051Q2);
            }
            y73 y73Var = (y73) objM6051Q2;
            boolean z4 = z3;
            w73 w73Var = dc8Var.f5852b;
            boolean z5 = bv5Var == bv5Var3;
            if (b2 < 0) {
                fr2.m3618q("steps should be >= 0");
                return;
            }
            dc8Var2 = dc8Var;
            ob5 ob5VarMo6714D3 = dz0.m2645Z(ob5VarM6299v, new ac8(z, fb1Var, b2, z4, y73Var, z5, fM4324h2, w73Var)).mo6714D(ob5Var2).mo6714D(bd2Var);
            boolean zM6074h3 = k93Var.m6074h(dc8Var2);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q3 == c0769up) {
                objM6051Q3 = new zo4(dc8Var2, (byte) 1);
                k93Var.m6083l0(objM6051Q3);
            }
            s15 s15Var = (s15) objM6051Q3;
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D3);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z6 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z6) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, s15Var);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            boolean zM6074h4 = k93Var.m6074h(dc8Var2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h4 || objM6051Q4 == c0769up) {
                objM6051Q4 = new xb8(dc8Var2, (byte) 1);
                k93Var.m6083l0(objM6051Q4);
            }
            ob5 ob5VarM7311u = mr9.m7311u(ob5Var3, (y73) objM6051Q4);
            mx0 mx0Var = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7311u);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            int i4 = (i3 >> 3) & 14;
            bh1Var3 = bh1Var;
            bh1Var3.mo25g(dc8Var2, k93Var, Integer.valueOf(((i3 >> 9) & 112) | i4));
            k93Var.m6090p(true);
            ob5 ob5VarM11837F2 = C0860x5.m11837F(lb5Var, ub8.f35400j);
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM11837F2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            bh1Var4 = bh1Var2;
            bh1Var4.mo25g(dc8Var2, k93Var, Integer.valueOf(i4 | ((i3 >> 12) & 112)));
            k93Var.m6090p(true);
            k93Var.m6090p(true);
        } else {
            bh1Var3 = bh1Var;
            dc8Var2 = dc8Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qw0(ob5Var, dc8Var2, z, ee5Var, bh1Var3, bh1Var4, i);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final float m1109d(float f, float[] fArr, float f2, float f3) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f4 = fArr[0];
            int i = 1;
            int length = fArr.length - 1;
            if (length == 0) {
                fValueOf = Float.valueOf(f4);
            } else {
                float fAbs = Math.abs(i15.m4843m(f2, f3, f4) - f);
                if (1 <= length) {
                    while (true) {
                        float f5 = fArr[i];
                        float fAbs2 = Math.abs(i15.m4843m(f2, f3, f5) - f);
                        if (Float.compare(fAbs, fAbs2) > 0) {
                            f4 = f5;
                            fAbs = fAbs2;
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
                fValueOf = Float.valueOf(f4);
            }
        }
        return fValueOf != null ? i15.m4843m(f2, f3, fValueOf.floatValue()) : f;
    }
}
