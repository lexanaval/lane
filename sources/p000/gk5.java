package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gk5 extends nb5 implements m89, yj5 {

    /* JADX INFO: renamed from: w */
    public yj5 f11332w;

    /* JADX INFO: renamed from: x */
    public ck5 f11333x;

    /* JADX INFO: renamed from: y */
    public gk5 f11334y;

    /* JADX INFO: renamed from: z */
    public final String f11335z;

    public gk5(yj5 yj5Var, ck5 ck5Var) {
        this.f11332w = yj5Var;
        this.f11333x = ck5Var == null ? new ck5() : ck5Var;
        this.f11335z = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: I */
    public final long mo589I(long j, int i, long j2) {
        long jMo589I = this.f11332w.mo589I(j, i, j2);
        gk5 gk5VarM4129o1 = this.f23514v ? m4129o1() : null;
        return nq5.m7695g(jMo589I, gk5VarM4129o1 != null ? gk5VarM4129o1.mo589I(nq5.m7695g(j, jMo589I), i, nq5.m7694f(j2, jMo589I)) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // p000.yj5
    /* JADX INFO: renamed from: J */
    public final Object mo4127J(long j, long j2, nn1 nn1Var) {
        ek5 ek5Var;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        if (nn1Var instanceof ek5) {
            ek5Var = (ek5) nn1Var;
            int i = ek5Var.f7881p;
            if ((i & Integer.MIN_VALUE) != 0) {
                ek5Var.f7881p = i - Integer.MIN_VALUE;
            } else {
                ek5Var = new ek5(this, (pn1) nn1Var);
            }
        } else {
            ek5Var = new ek5(this, (pn1) nn1Var);
        }
        ek5 ek5Var2 = ek5Var;
        Object objMo4127J = ek5Var2.f7879n;
        int i2 = ek5Var2.f7881p;
        gk5 gk5VarM4129o1 = null;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objMo4127J);
            yj5 yj5Var = this.f11332w;
            ek5Var2.f7877l = j;
            ek5Var2.f7878m = j2;
            ek5Var2.f7881p = 1;
            objMo4127J = yj5Var.mo4127J(j, j2, ek5Var2);
            if (objMo4127J != ap1Var) {
                j3 = j;
                j4 = j2;
            }
            return ap1Var;
        }
        if (i2 == 1) {
            j4 = ek5Var2.f7878m;
            j3 = ek5Var2.f7877l;
            yy4.m12769w(objMo4127J);
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j7 = ek5Var2.f7877l;
            yy4.m12769w(objMo4127J);
        }
        j6 = ((wi9) objMo4127J).f38829a;
        j5 = j7;
        return new wi9(wi9.m11538e(j5, j6));
        j5 = ((wi9) objMo4127J).f38829a;
        boolean z = this.f23514v;
        if (!z) {
            gk5VarM4129o1 = this.f11334y;
        } else if (z) {
            gk5VarM4129o1 = m4129o1();
        }
        if (gk5VarM4129o1 != null) {
            long jM11538e = wi9.m11538e(j3, j5);
            long jM11537d = wi9.m11537d(j4, j5);
            ek5Var2.f7877l = j5;
            ek5Var2.f7881p = 2;
            objMo4127J = gk5VarM4129o1.mo4127J(jM11538e, jM11537d, ek5Var2);
            if (objMo4127J != ap1Var) {
                j7 = j5;
                j6 = ((wi9) objMo4127J).f38829a;
                j5 = j7;
            }
            return ap1Var;
        }
        j6 = 0;
        return new wi9(wi9.m11538e(j5, j6));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r9 != r5) goto L22;
     */
    @Override // p000.yj5
    /* JADX INFO: renamed from: J0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo4003J0(long r7, p000.nn1 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof p000.fk5
            if (r0 == 0) goto L13
            r0 = r9
            fk5 r0 = (p000.fk5) r0
            int r1 = r0.f9538o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9538o = r1
            goto L1a
        L13:
            fk5 r0 = new fk5
            pn1 r9 = (p000.pn1) r9
            r0.<init>(r6, r9)
        L1a:
            java.lang.Object r9 = r0.f9536m
            int r1 = r0.f9538o
            r2 = 0
            r3 = 2
            r4 = 1
            ap1 r5 = p000.ap1.f1423i
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            long r6 = r0.f9535l
            p000.yy4.m12769w(r9)
            goto L6b
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            return r2
        L35:
            long r7 = r0.f9535l
            p000.yy4.m12769w(r9)
            goto L52
        L3b:
            p000.yy4.m12769w(r9)
            boolean r9 = r6.f23514v
            if (r9 == 0) goto L46
            gk5 r2 = r6.m4129o1()
        L46:
            if (r2 == 0) goto L57
            r0.f9535l = r7
            r0.f9538o = r4
            java.lang.Object r9 = r2.mo4003J0(r7, r0)
            if (r9 == r5) goto L69
        L52:
            wi9 r9 = (p000.wi9) r9
            long r1 = r9.f38829a
            goto L59
        L57:
            r1 = 0
        L59:
            yj5 r6 = r6.f11332w
            long r7 = p000.wi9.m11537d(r7, r1)
            r0.f9535l = r1
            r0.f9538o = r3
            java.lang.Object r9 = r6.mo4003J0(r7, r0)
            if (r9 != r5) goto L6a
        L69:
            return r5
        L6a:
            r6 = r1
        L6b:
            wi9 r9 = (p000.wi9) r9
            long r8 = r9.f38829a
            long r6 = p000.wi9.m11538e(r6, r8)
            wi9 r8 = new wi9
            r8.<init>(r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.gk5.mo4003J0(long, nn1):java.lang.Object");
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: W */
    public final long mo4004W(int i, long j) {
        gk5 gk5VarM4129o1 = this.f23514v ? m4129o1() : null;
        long jMo4004W = gk5VarM4129o1 != null ? gk5VarM4129o1.mo4004W(i, j) : 0L;
        return nq5.m7695g(jMo4004W, this.f11332w.mo4004W(i, nq5.m7694f(j, jMo4004W)));
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        ck5 ck5Var = this.f11333x;
        ck5Var.f4574a = this;
        ck5Var.f4575b = null;
        this.f11334y = null;
        ck5Var.f4576c = new zj5(this, (byte) 1);
        ck5Var.f4577d = m7465b1();
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        ck7 ck7Var = new ck7();
        vz4.m11178Q(this, new C0020aj(ck7Var, (byte) 4));
        gk5 gk5Var = (gk5) ((m89) ck7Var.f4584i);
        this.f11334y = gk5Var;
        ck5 ck5Var = this.f11333x;
        ck5Var.f4575b = gk5Var;
        if (ck5Var.f4574a == this) {
            ck5Var.f4574a = null;
            ck5Var.f4577d = null;
            ck5Var.f4576c = fy5.f10225j;
        }
    }

    /* JADX INFO: renamed from: n1 */
    public final zo1 m4128n1() {
        gk5 gk5VarM4129o1 = m4129o1();
        zo1 zo1VarM4128n1 = gk5VarM4129o1 != null ? gk5VarM4129o1.m4128n1() : null;
        if (zo1VarM4128n1 != null && iz1.m5336D(zo1VarM4128n1)) {
            return zo1VarM4128n1;
        }
        zo1 zo1Var = this.f11333x.f4577d;
        if (zo1Var != null) {
            return zo1Var;
        }
        fr2.m3619r("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }

    /* JADX INFO: renamed from: o1 */
    public final gk5 m4129o1() {
        C0288hp c0288hp;
        m89 m89Var = null;
        if (!this.f23514v) {
            return null;
        }
        if (!this.f23501i.f23514v) {
            sy3.m9965b("visitAncestors called on an unattached node");
        }
        nb5 nb5Var = this.f23501i.f23505m;
        te4 te4VarM11355R = C0823w5.m11355R(this);
        loop0: while (te4VarM11355R != null) {
            if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 262144) != 0) {
                while (nb5Var != null) {
                    if ((nb5Var.f23503k & 262144) != 0) {
                        nb5 nb5VarM11348K = nb5Var;
                        kf5 kf5Var = null;
                        while (nb5VarM11348K != null) {
                            if (nb5VarM11348K instanceof m89) {
                                m89 m89Var2 = (m89) nb5VarM11348K;
                                if (z14.m12812k(this.f11335z, m89Var2.mo3226s()) && gk5.class == m89Var2.getClass()) {
                                    m89Var = m89Var2;
                                    break loop0;
                                }
                            }
                            if ((nb5VarM11348K.f23503k & 262144) != 0 && (nb5VarM11348K instanceof k32)) {
                                int i = 0;
                                for (nb5 nb5Var2 = ((k32) nb5VarM11348K).f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
                                    if ((nb5Var2.f23503k & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nb5VarM11348K = nb5Var2;
                                        } else {
                                            if (kf5Var == null) {
                                                kf5Var = new kf5(0, new nb5[16]);
                                            }
                                            if (nb5VarM11348K != null) {
                                                kf5Var.m6248b(nb5VarM11348K);
                                                nb5VarM11348K = null;
                                            }
                                            kf5Var.m6248b(nb5Var2);
                                        }
                                    }
                                }
                                if (i != 1) {
                                }
                            }
                            nb5VarM11348K = C0823w5.m11348K(kf5Var);
                        }
                    }
                    nb5Var = nb5Var.f23505m;
                }
            }
            te4VarM11355R = te4VarM11355R.m10252u();
            nb5Var = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
        }
        return (gk5) m89Var;
    }

    @Override // p000.m89
    /* JADX INFO: renamed from: s */
    public final Object mo3226s() {
        return this.f11335z;
    }
}
