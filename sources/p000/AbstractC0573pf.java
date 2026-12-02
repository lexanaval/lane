package p000;

/* JADX INFO: renamed from: pf */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0573pf {

    /* JADX INFO: renamed from: a */
    public static final iw5 f27206a;

    /* JADX INFO: renamed from: b */
    public static final iw5 f27207b;

    /* JADX INFO: renamed from: c */
    public static final iw5 f27208c;

    /* JADX INFO: renamed from: d */
    public static final we2 f27209d;

    static {
        ky5 ky5Var = uu6.f36150a;
        float f = ((Boolean) ky5Var.getValue()).booleanValue() ? 20.0f : 24.0f;
        float f2 = ((Boolean) ky5Var.getValue()).booleanValue() ? 16.0f : 24.0f;
        f27206a = new iw5(f, f, f, f);
        ni0.m7566p(0.0f, 0.0f, 0.0f, 16.0f, 7);
        f27207b = ni0.m7566p(0.0f, 0.0f, 0.0f, 16.0f, 7);
        f27208c = ni0.m7566p(0.0f, 0.0f, 0.0f, f2, 7);
        f27209d = new we2(new C0450m3((byte) 25), (byte) 0);
    }

    /* JADX INFO: renamed from: a */
    public static final void m8411a(final bh1 bh1Var, ob5 ob5Var, final bh1 bh1Var2, final bh1 bh1Var3, final k78 k78Var, final long j, final long j2, final long j3, final long j4, final long j5, k93 k93Var, final int i) {
        final ob5 ob5Var2;
        k93Var.m6067d0(1378716401);
        int i2 = i | 48 | (k93Var.m6074h(null) ? 256 : 128) | (k93Var.m6074h(bh1Var2) ? 2048 : 1024) | (k93Var.m6074h(bh1Var3) ? 16384 : 8192) | (k93Var.m6070f(k78Var) ? 131072 : 65536) | (k93Var.m6068e(j) ? 1048576 : 524288) | (k93Var.m6064c(0.0f) ? 8388608 : 4194304) | (k93Var.m6068e(j2) ? 67108864 : 33554432) | (k93Var.m6068e(j3) ? 536870912 : 268435456);
        if (k93Var.m6053T(i2 & 1, ((306783379 & i2) == 306783378 && (((k93Var.m6068e(j4) ? (char) 4 : (char) 2) | (k93Var.m6068e(j5) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            bh1 bh1VarM2831y = e72.m2831y(-652798794, new m83(bh1Var3, j3, j4, j5, j2, bh1Var) { // from class: ff

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ bh1 f9293j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ long f9294k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ long f9295l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ long f9296m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ bh1 f9297n;

                {
                    this.f9294k = j4;
                    this.f9295l = j5;
                    this.f9296m = j2;
                    this.f9297n = bh1Var;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    lx8 lx8VarM4469a;
                    k93 k93Var2 = (k93) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                        ob5 ob5VarM7528O = ni0.m7528O(lb5.f19503i, AbstractC0573pf.f27206a);
                        xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7528O);
                        ni1.f23866d.getClass();
                        k93Var2.m6071f0();
                        boolean z = k93Var2.f17469S;
                        dc4 dc4Var = te4.f33812a0;
                        if (z) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        qh1 qh1Var = fv7.f10075F;
                        tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                        qh1 qh1Var2 = fv7.f10074E;
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        qh1 qh1Var3 = fv7.f10076G;
                        tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                        tt4.m10369D(k93Var2);
                        qh1 qh1Var4 = fv7.f10073D;
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                        k93Var2.m6065c0(346092326);
                        k93Var2.m6090p(false);
                        bh1 bh1Var4 = this.f9292i;
                        if (bh1Var4 == null) {
                            k93Var2.m6065c0(346408309);
                            k93Var2.m6090p(false);
                        } else {
                            k93Var2.m6065c0(346408310);
                            if (((Boolean) uu6.f36150a.getValue()).booleanValue()) {
                                k93Var2.m6065c0(1812109189);
                                lx8VarM4469a = lx8.m7011a(((e15) k93Var2.m6078j(h15.f12043a)).f7019b.f9100f, 0L, qu4.m8959o(20), null, null, 0L, qu4.m8959o(26), null, 16646141);
                                k93Var2.m6090p(false);
                            } else {
                                k93Var2.m6065c0(1812321322);
                                lx8VarM4469a = ha9.m4469a(vv6.f37671s, k93Var2);
                                k93Var2.m6090p(false);
                            }
                            cp4.m2024g(this.f9294k, lx8VarM4469a, e72.m2831y(71284337, new C0388kf(bh1Var4, (byte) 0), k93Var2), k93Var2, 384);
                            k93Var2.m6090p(false);
                        }
                        bh1 bh1Var5 = this.f9293j;
                        if (bh1Var5 == null) {
                            k93Var2.m6065c0(347550969);
                            k93Var2.m6090p(false);
                        } else {
                            k93Var2.m6065c0(347550970);
                            cp4.m2024g(this.f9295l, ha9.m4469a(vv6.f37673u, k93Var2), e72.m2831y(705583346, new C0388kf(bh1Var5, (byte) 1), k93Var2), k93Var2, 384);
                            k93Var2.m6090p(false);
                        }
                        gk3 gk3Var = new gk3(fv7.f10119x);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l2 = k93Var2.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, gk3Var);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                        cp4.m2024g(this.f9296m, ha9.m4469a(vv6.f37668p, k93Var2), this.f9297n, k93Var2, 0);
                        k93Var2.m6090p(true);
                        k93Var2.m6090p(true);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var);
            int i3 = i2 >> 12;
            int i4 = 12582918 | (i3 & 112) | (i3 & 896) | ((i2 >> 9) & 57344);
            lb5 lb5Var = lb5.f19503i;
            to8.m10351a(lb5Var, k78Var, j, 0L, 0.0f, 0.0f, null, bh1VarM2831y, k93Var, i4, 104);
            ob5Var2 = lb5Var;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(ob5Var2, bh1Var2, bh1Var3, k78Var, j, j2, j3, j4, j5, i) { // from class: jf

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ob5 f16130j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ bh1 f16131k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ bh1 f16132l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ k78 f16133m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ long f16134n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ long f16135o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ long f16136p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ long f16137q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ long f16138r;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(7);
                    AbstractC0573pf.m8411a(this.f16129i, this.f16130j, this.f16131k, this.f16132l, this.f16133m, this.f16134n, this.f16135o, this.f16136p, this.f16137q, this.f16138r, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8412b(float f, bh1 bh1Var, k93 k93Var, int i) {
        ce4 ce4Var;
        k93Var.m6067d0(-917637668);
        int i2 = (k93Var.m6064c(f) ? 32 : 16) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            we2 we2Var = oj1.f25531n;
            ce4 ce4Var2 = (ce4) k93Var.m6078j(we2Var);
            int iOrdinal = ce4Var2.ordinal();
            if (iOrdinal == 0) {
                ce4Var = ce4.f4131j;
            } else {
                if (iOrdinal != 1) {
                    fr2.m3615n();
                    return;
                }
                ce4Var = ce4.f4130i;
            }
            yb4.m12572b(we2Var.mo1659a(ce4Var), e72.m2831y(-1986402020, new C0425lf(f, ce4Var2, bh1Var), k93Var), k93Var, 56);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0462mf(f, bh1Var, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8413c(final w73 w73Var, final bh1 bh1Var, final ob5 ob5Var, final bh1 bh1Var2, final bh1 bh1Var3, final bh1 bh1Var4, final k78 k78Var, final long j, final long j2, final long j3, final long j4, final o82 o82Var, k93 k93Var, final int i, final int i2) {
        int i3;
        bh1 bh1Var5;
        bh1 bh1Var6;
        int i4;
        k93Var.m6067d0(-867616355);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            bh1Var5 = bh1Var;
            i3 |= k93Var.m6074h(bh1Var5) ? 32 : 16;
        } else {
            bh1Var5 = bh1Var;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            bh1Var6 = bh1Var2;
            i3 |= k93Var.m6074h(bh1Var6) ? 2048 : 1024;
        } else {
            bh1Var6 = bh1Var2;
        }
        if ((i & 24576) == 0) {
            i3 |= k93Var.m6074h(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= k93Var.m6074h(bh1Var3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= k93Var.m6074h(bh1Var4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= k93Var.m6070f(k78Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= k93Var.m6068e(j) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= k93Var.m6068e(j2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (k93Var.m6068e(j3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= k93Var.m6068e(j4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= k93Var.m6064c(0.0f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= k93Var.m6070f(o82Var) ? 2048 : 1024;
        }
        int i5 = i4;
        if (k93Var.m6053T(i3 & 1, ((i3 & 306783379) == 306783378 && (i5 & 1171) == 1170) ? false : true)) {
            final bh1 bh1Var7 = bh1Var5;
            final bh1 bh1Var8 = bh1Var6;
            m8414d(w73Var, ob5Var, o82Var, e72.m2831y(527420759, new m83() { // from class: nf
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    k93 k93Var2 = (k93) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                        AbstractC0573pf.m8411a(e72.m2831y(1367541877, new C0241gf(bh1Var7, bh1Var8, (byte) 0), k93Var2), null, bh1Var3, bh1Var4, k78Var, j, pc1.m8382c(vv6.f37667o, k93Var2), j2, j3, j4, k93Var2, 6);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, (i3 & 14) | 3072 | ((i3 >> 3) & 112) | ((i5 >> 3) & 896));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: of
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    int iM4828F2 = i15.m4828F(i2);
                    AbstractC0573pf.m8413c(w73Var, bh1Var, ob5Var, bh1Var2, bh1Var3, bh1Var4, k78Var, j, j2, j3, j4, o82Var, (k93) obj, iM4828F, iM4828F2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m8414d(w73 w73Var, ob5 ob5Var, o82 o82Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(24925658);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(o82Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            ((d02) k93Var.m6078j(f27209d)).m2188a(new s58(w73Var, ob5Var, o82Var, bh1Var, (byte) 5), k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0278hf(w73Var, ob5Var, o82Var, bh1Var, i, (byte) 0);
        }
    }
}
