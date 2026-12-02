package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z68 {

    /* JADX INFO: renamed from: a */
    public static final long f42967a = jo7.m5801h(4279308561L);

    /* JADX INFO: renamed from: b */
    public static final long f42968b = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: a */
    public static final void m12892a(bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(-2085742913);
        if (k93Var.m6053T(i & 1, (i & 3) != 2)) {
            mt7 mt7VarM8136b = ot7.m8136b(24.0f);
            ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7962f(lb5.f19503i, 1.0f), mt7VarM8136b), f42967a, e65.f7205r), 0.5f, bc1.m1005c(0.065f, bc1.f2451e), mt7VarM8136b);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM6292o);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            ml1.m7230r(6, bh1Var, k93Var, true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0388kf(bh1Var, i, (byte) 10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12893b(int i, int i2, w73 w73Var, k93 k93Var, pr3 pr3Var, String str, String str2) {
        int i3;
        k93 k93Var2;
        pr3 pr3Var2;
        qh1 qh1Var;
        qh1 qh1Var2;
        qh1 qh1Var3;
        qh1 qh1Var4;
        k93 k93Var3;
        pr3 pr3Var3;
        k93Var.m6067d0(-727629063);
        int i4 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(str2) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
        } else {
            i3 = i4 | (k93Var.m6070f(pr3Var) ? 256 : 128);
        }
        int i6 = i3 | (k93Var.m6074h(w73Var) ? 2048 : 1024);
        if (k93Var.m6053T(i6 & 1, (i6 & 1171) != 1170)) {
            pr3 pr3Var4 = i5 != 0 ? null : pr3Var;
            ob5 ob5VarM2498q = lb5.f19503i;
            ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(ob5VarM2498q, 1.0f), 66.0f, 0.0f, 2);
            if (w73Var != null) {
                ob5VarM2498q = ds7.m2498q(ob5VarM2498q, false, null, new tr7(0), w73Var, 11);
            }
            ob5 ob5VarMo6714D = ob5VarM7966j.mo6714D(ob5VarM2498q);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new sw7((byte) 29);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7530Q = ni0.m7530Q(e38.m2744b(ob5VarMo6714D, true, (y73) objM6051Q), 12.0f, 13.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var5 = fv7.f10075F;
            tt4.m10372G(qh1Var5, k93Var, cu7VarM628a);
            qh1 qh1Var6 = fv7.f10074E;
            tt4.m10372G(qh1Var6, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var7 = fv7.f10076G;
            tt4.m10372G(qh1Var7, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var8 = fv7.f10073D;
            tt4.m10372G(qh1Var8, k93Var, ob5VarM11941P);
            if (pr3Var4 != null) {
                k93Var.m6065c0(-999352118);
                pr3 pr3Var5 = pr3Var4;
                qh1Var4 = qh1Var5;
                k93Var3 = k93Var;
                qh1Var3 = qh1Var7;
                qh1Var2 = qh1Var8;
                qh1Var = qh1Var6;
                lq3.m6935a(pr3Var5, null, ob8.m7970n(ob5VarM2498q, 20.0f), bc1.f2451e, k93Var3, ((i6 >> 6) & 14) | 3504, 0);
                pr3Var3 = pr3Var5;
                xo4.m12268c(k93Var3, ob8.m7974r(ob5VarM2498q, 8.0f));
                k93Var3.m6090p(false);
            } else {
                qh1Var = qh1Var6;
                qh1Var2 = qh1Var8;
                qh1Var3 = qh1Var7;
                qh1Var4 = qh1Var5;
                k93Var3 = k93Var;
                pr3Var3 = pr3Var4;
                k93Var3.m6065c0(-999203163);
                k93Var3.m6090p(false);
            }
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, if4Var);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var3, xc1VarM11457a);
            tt4.m10372G(qh1Var, k93Var3, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var2, k93Var3, ob5VarM11941P2);
            long j = bc1.f2451e;
            pw8.m8565b(str, null, j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i6 & 14) | 24960, 48, 259946);
            xo4.m12268c(k93Var, ob8.m7964h(ob5VarM2498q, 4.0f));
            pw8.m8565b(str2, null, f42968b, qu4.m8958n(10.5d), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var, ((i6 >> 3) & 14) | 24960, 48, 259946);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            xo4.m12268c(k93Var2, ob8.m7974r(ob5VarM2498q, 8.0f));
            lq3.m6935a(dz0.m2642W(), null, ob8.m7970n(ob5VarM2498q, 22.0f), j, k93Var2, 3504, 0);
            k93Var2.m6090p(true);
            pr3Var2 = pr3Var3;
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
            pr3Var2 = pr3Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0114cz(str, str2, pr3Var2, w73Var, i, i2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m12894c(final w73 w73Var, final float f, ob5 ob5Var, jy7 jy7Var, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final w73 w73Var5, final w73 w73Var6, final w73 w73Var7, final w73 w73Var8, final w73 w73Var9, final boolean z, k93 k93Var, final int i) {
        final ob5 ob5Var2;
        final jy7 jy7Var2;
        int i2;
        ob5 ob5Var3;
        jy7 jy7Var3;
        w73Var.getClass();
        k93Var.m6067d0(-103438022);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | 1408 | (k93Var.m6074h(w73Var2) ? 16384 : 8192) | (k93Var.m6074h(w73Var3) ? 131072 : 65536) | (k93Var.m6074h(w73Var4) ? 1048576 : 524288) | (k93Var.m6074h(w73Var5) ? 8388608 : 4194304) | (k93Var.m6074h(w73Var6) ? 67108864 : 33554432) | (k93Var.m6074h(w73Var7) ? 536870912 : 268435456);
        if (k93Var.m6053T(i3 & 1, ((306783379 & i3) == 306783378 && ((((k93Var.m6074h(w73Var8) ? (char) 4 : (char) 2) | (k93Var.m6074h(w73Var9) ? ' ' : (char) 16)) | (k93Var.m6072g(z) ? 256 : 128)) & 147) == 146) ? false : true)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                jy7 jy7VarM6740H = ld0.m6740H(k93Var);
                i2 = i3 & (-7169);
                ob5Var3 = lb5.f19503i;
                jy7Var3 = jy7VarM6740H;
            } else {
                k93Var.m6056W();
                i2 = i3 & (-7169);
                ob5Var3 = ob5Var;
                jy7Var3 = jy7Var;
            }
            k93Var.m6091q();
            int i4 = i2 << 3;
            ob5 ob5Var4 = ob5Var3;
            u68.m10642a(ec4.m2880a((dl8) ok8.f25727D0.getValue(), new Object[0], k93Var), w73Var, f, ob5Var4, jy7Var3, "settings_compact_title", null, null, e72.m2831y(701662989, new n83() { // from class: x68
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj, Object obj2, Object obj3) {
                    k93 k93Var2 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((yc1) obj).getClass();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        lb5 lb5Var = lb5.f19503i;
                        if (z) {
                            k93Var2.m6065c0(-363683721);
                            v68.m10963d(0, w73Var8, k93Var2, null);
                            qz0.m9034a(C0863x8.m11969p(ob8.m7964h(ov6.m8180h(lb5Var, 22.0f, k93Var2, lb5Var, 1.0f), 0.5f), bc1.m1005c(0.2f, bc1.f2451e), e65.f7205r), k93Var2, 6);
                            wv8.m11689h(lb5Var, 22.0f, k93Var2, false);
                        } else {
                            k93Var2.m6065c0(-363439627);
                            k93Var2.m6090p(false);
                        }
                        z68.m12892a(e72.m2831y(1129159996, new a57(w73Var7, w73Var2), k93Var2), k93Var2, 6);
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 20.0f));
                        z68.m12892a(e72.m2831y(-1336939803, new ek2((Object) w73Var9, (Object) w73Var3, (Object) w73Var6, (Object) w73Var5, (Object) w73Var4, (byte) 13), k93Var2), k93Var2, 6);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, (i4 & 112) | 100859904 | (i4 & 896) | 3072, 192);
            jy7Var2 = jy7Var3;
            ob5Var2 = ob5Var4;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            jy7Var2 = jy7Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(f, ob5Var2, jy7Var2, w73Var2, w73Var3, w73Var4, w73Var5, w73Var6, w73Var7, w73Var8, w73Var9, z, i) { // from class: y68

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ float f41422j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ob5 f41423k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ jy7 f41424l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ w73 f41425m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ w73 f41426n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ w73 f41427o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ w73 f41428p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ w73 f41429q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ w73 f41430r;

                /* JADX INFO: renamed from: s */
                public final /* synthetic */ w73 f41431s;

                /* JADX INFO: renamed from: t */
                public final /* synthetic */ w73 f41432t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ boolean f41433u;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    z68.m12894c(this.f41421i, this.f41422j, this.f41423k, this.f41424l, this.f41425m, this.f41426n, this.f41427o, this.f41428p, this.f41429q, this.f41430r, this.f41431s, this.f41432t, this.f41433u, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }
}
