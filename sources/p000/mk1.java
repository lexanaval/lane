package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mk1 implements jk1 {

    /* JADX INFO: renamed from: i */
    public final bu6 f22359i;

    /* JADX INFO: renamed from: j */
    public final bu6 f22360j;

    /* JADX INFO: renamed from: k */
    public final C0431ll f22361k = new C0431ll(8);

    /* JADX INFO: renamed from: l */
    public final ThreadLocal f22362l = new ThreadLocal();

    /* JADX INFO: renamed from: m */
    public volatile boolean f22363m;

    /* JADX INFO: renamed from: n */
    public final long f22364n;

    public mk1(final dz3 dz3Var, final String str, int i) {
        C0769up c0769up = re2.f30351j;
        this.f22364n = C0823w5.m11359V(30, ve2.SECONDS);
        if (i <= 0) {
            fr2.m3618q("Maximum number of readers must be greater than 0");
            throw null;
        }
        final byte b = 0;
        this.f22359i = new bu6(i, new w73() { // from class: kk1
            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b2 = b;
                String str2 = str;
                dz3 dz3Var2 = dz3Var;
                switch (b2) {
                    case 0:
                        ku7 ku7VarMo2698j = dz3Var2.mo2698j(str2);
                        cr4.m2073i(ku7VarMo2698j, "PRAGMA query_only = 1");
                        return ku7VarMo2698j;
                    default:
                        return dz3Var2.mo2698j(str2);
                }
            }
        });
        final byte b2 = 1;
        this.f22360j = new bu6(1, new w73() { // from class: kk1
            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b3 = b2;
                String str2 = str;
                dz3 dz3Var2 = dz3Var;
                switch (b3) {
                    case 0:
                        ku7 ku7VarMo2698j = dz3Var2.mo2698j(str2);
                        cr4.m2073i(ku7VarMo2698j, "PRAGMA query_only = 1");
                        return ku7VarMo2698j;
                    default:
                        return dz3Var2.mo2698j(str2);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:62:0x012f  */
    /* JADX WARN: Code duplicated, block: B:65:0x013b A[Catch: all -> 0x019e, TRY_LEAVE, TryCatch #5 {all -> 0x019e, blocks: (B:58:0x0114, B:63:0x0130, B:65:0x013b, B:78:0x0193, B:79:0x019a), top: B:112:0x0114 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0174  */
    /* JADX WARN: Code duplicated, block: B:73:0x0178  */
    /* JADX WARN: Code duplicated, block: B:75:0x0184  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193 A[Catch: all -> 0x019e, TRY_ENTER, TryCatch #5 {all -> 0x019e, blocks: (B:58:0x0114, B:63:0x0130, B:65:0x013b, B:78:0x0193, B:79:0x019a), top: B:112:0x0114 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // p000.jk1
    /* JADX INFO: renamed from: F */
    public final Object mo4332F(boolean z, m83 m83Var, nn1 nn1Var) {
        lk1 lk1Var;
        ck7 ck7Var;
        Throwable th;
        bu6 bu6Var;
        m83 m83Var2;
        qo1 qo1Var;
        C0431ll c0431ll;
        bu6 bu6Var2;
        ck7 ck7Var2;
        boolean z2;
        Object obj;
        ck7 ck7Var3;
        ju6 ju6Var;
        boolean z3 = z;
        if (nn1Var instanceof lk1) {
            lk1Var = (lk1) nn1Var;
            int i = lk1Var.f19981u;
            if ((i & Integer.MIN_VALUE) != 0) {
                lk1Var.f19981u = i - Integer.MIN_VALUE;
            } else {
                lk1Var = new lk1(this, nn1Var);
            }
        } else {
            lk1Var = new lk1(this, nn1Var);
        }
        Object objM2782O = lk1Var.f19979s;
        ap1 ap1Var = ap1.f1423i;
        int i2 = lk1Var.f19981u;
        byte b = 1;
        nn1 nn1Var2 = null;
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2) {
                yy4.m12769w(objM2782O);
                return objM2782O;
            }
            if (i2 == 3) {
                z3 = lk1Var.f19972l;
                c0431ll = lk1Var.f19978r;
                ck7 ck7Var4 = lk1Var.f19977q;
                qo1Var = lk1Var.f19976p;
                ck7 ck7Var5 = lk1Var.f19975o;
                bu6Var2 = (bu6) lk1Var.f19974n;
                m83Var2 = (m83) lk1Var.f19973m;
                try {
                    yy4.m12769w(objM2782O);
                    ck7Var2 = ck7Var4;
                    ck7Var = ck7Var5;
                    try {
                        yk1 yk1Var = (yk1) objM2782O;
                        yk1Var.getClass();
                        qo1Var.getClass();
                        yk1Var.f41981k = qo1Var;
                        yk1Var.f41982l = new Throwable();
                        if (this.f22359i == this.f22360j && z3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ck7Var2.f4584i = new ju6(c0431ll, yk1Var, z2);
                        obj = ck7Var.f4584i;
                        if (obj != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        ju6 ju6Var2 = (ju6) obj;
                        qo1 qo1VarM11770E = x11.m11770E(new ik1(this.f22361k, ju6Var2), new yx8(ju6Var2, this.f22362l));
                        C0520o c0520o = new C0520o(m83Var2, ck7Var, nn1Var2, (byte) 29);
                        lk1Var.f19973m = bu6Var2;
                        lk1Var.f19974n = ck7Var;
                        lk1Var.f19975o = null;
                        lk1Var.f19976p = null;
                        lk1Var.f19977q = null;
                        lk1Var.f19978r = null;
                        lk1Var.f19981u = 4;
                        objM2782O = e65.m2782O(qo1VarM11770E, c0520o, lk1Var);
                        if (objM2782O != ap1Var) {
                            ck7Var3 = ck7Var;
                            bu6Var = bu6Var2;
                        }
                        return ap1Var;
                    } catch (Throwable th2) {
                        th = th2;
                        bu6Var = bu6Var2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    ck7Var = ck7Var5;
                    bu6Var = bu6Var2;
                    throw th;
                }
            }
            if (i2 != 4) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ck7Var3 = (ck7) lk1Var.f19974n;
            bu6Var = (bu6) lk1Var.f19973m;
            try {
                yy4.m12769w(objM2782O);
            } catch (Throwable th4) {
                ck7Var = ck7Var3;
                th = th4;
            }
            ju6Var = (ju6) ck7Var3.f4584i;
            if (ju6Var != null) {
                if (!ju6Var.f16797e) {
                    ju6Var.f16797e = true;
                    if (ju6Var.f16794b.f41979i.mo2193M()) {
                        cr4.m2073i(ju6Var.f16794b, "ROLLBACK TRANSACTION");
                    }
                }
                yk1 yk1Var2 = ju6Var.f16794b;
                yk1Var2.f41981k = null;
                yk1Var2.f41982l = null;
                bu6Var.m1325e(yk1Var2);
            }
            return objM2782O;
        }
        yy4.m12769w(objM2782O);
        if (this.f22363m) {
            rq4.m9407y(21, "Connection pool is closed");
            throw null;
        }
        ju6 ju6Var3 = (ju6) this.f22362l.get();
        if (ju6Var3 == null) {
            qo1 qo1Var2 = lk1Var.f27540j;
            qo1Var2.getClass();
            ik1 ik1Var = (ik1) qo1Var2.mo89O(this.f22361k);
            ju6Var3 = ik1Var != null ? ik1Var.f14700j : null;
        }
        if (ju6Var3 == null) {
            bu6 bu6Var3 = z3 ? this.f22359i : this.f22360j;
            ck7Var = new ck7();
            try {
                qo1 qo1Var3 = lk1Var.f27540j;
                qo1Var3.getClass();
                C0431ll c0431ll2 = this.f22361k;
                long j = this.f22364n;
                aw0 aw0Var = new aw0(this, z3, b);
                lk1Var.f19973m = m83Var;
                lk1Var.f19974n = bu6Var3;
                lk1Var.f19975o = ck7Var;
                lk1Var.f19976p = qo1Var3;
                lk1Var.f19977q = ck7Var;
                lk1Var.f19978r = c0431ll2;
                lk1Var.f19972l = z3;
                lk1Var.f19981u = 3;
                Object objM1322b = bu6Var3.m1322b(j, aw0Var, lk1Var);
                if (objM1322b != ap1Var) {
                    m83Var2 = m83Var;
                    qo1Var = qo1Var3;
                    c0431ll = c0431ll2;
                    bu6Var2 = bu6Var3;
                    objM2782O = objM1322b;
                    ck7Var2 = ck7Var;
                    yk1 yk1Var3 = (yk1) objM2782O;
                    yk1Var3.getClass();
                    qo1Var.getClass();
                    yk1Var3.f41981k = qo1Var;
                    yk1Var3.f41982l = new Throwable();
                    if (this.f22359i == this.f22360j) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    ck7Var2.f4584i = new ju6(c0431ll, yk1Var3, z2);
                    obj = ck7Var.f4584i;
                    if (obj != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    ju6 ju6Var4 = (ju6) obj;
                    qo1 qo1VarM11770E2 = x11.m11770E(new ik1(this.f22361k, ju6Var4), new yx8(ju6Var4, this.f22362l));
                    C0520o c0520o2 = new C0520o(m83Var2, ck7Var, nn1Var2, (byte) 29);
                    lk1Var.f19973m = bu6Var2;
                    lk1Var.f19974n = ck7Var;
                    lk1Var.f19975o = null;
                    lk1Var.f19976p = null;
                    lk1Var.f19977q = null;
                    lk1Var.f19978r = null;
                    lk1Var.f19981u = 4;
                    objM2782O = e65.m2782O(qo1VarM11770E2, c0520o2, lk1Var);
                    if (objM2782O != ap1Var) {
                        ck7Var3 = ck7Var;
                        bu6Var = bu6Var2;
                        ju6Var = (ju6) ck7Var3.f4584i;
                        if (ju6Var != null) {
                            if (!ju6Var.f16797e) {
                                ju6Var.f16797e = true;
                                if (ju6Var.f16794b.f41979i.mo2193M()) {
                                    cr4.m2073i(ju6Var.f16794b, "ROLLBACK TRANSACTION");
                                }
                            }
                            yk1 yk1Var4 = ju6Var.f16794b;
                            yk1Var4.f41981k = null;
                            yk1Var4.f41982l = null;
                            bu6Var.m1325e(yk1Var4);
                        }
                        return objM2782O;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                bu6Var = bu6Var3;
            }
        } else {
            if (!z3 && ju6Var3.f16795c) {
                rq4.m9407y(1, "Cannot upgrade connection from reader to writer");
                throw null;
            }
            qo1 qo1Var4 = lk1Var.f27540j;
            qo1Var4.getClass();
            if (qo1Var4.mo89O(this.f22361k) == null) {
                qo1 qo1VarM11770E3 = x11.m11770E(new ik1(this.f22361k, ju6Var3), new yx8(ju6Var3, this.f22362l));
                C0520o c0520o3 = new C0520o(m83Var, ju6Var3, nn1Var2, (byte) 28);
                lk1Var.f19981u = 1;
                Object objM2782O2 = e65.m2782O(qo1VarM11770E3, c0520o3, lk1Var);
                if (objM2782O2 != ap1Var) {
                    return objM2782O2;
                }
            } else {
                lk1Var.f19981u = 2;
                Object objMo5o = m83Var.mo5o(ju6Var3, lk1Var);
                if (objMo5o != ap1Var) {
                    return objMo5o;
                }
            }
        }
        return ap1Var;
        try {
            throw th;
        } catch (Throwable th6) {
            try {
                ju6 ju6Var5 = (ju6) ck7Var.f4584i;
                if (ju6Var5 == null) {
                    throw th6;
                }
                if (!ju6Var5.f16797e) {
                    ju6Var5.f16797e = true;
                    if (ju6Var5.f16794b.f41979i.mo2193M()) {
                        cr4.m2073i(ju6Var5.f16794b, "ROLLBACK TRANSACTION");
                    }
                }
                yk1 yk1Var5 = ju6Var5.f16794b;
                yk1Var5.f41981k = null;
                yk1Var5.f41982l = null;
                bu6Var.m1325e(yk1Var5);
                throw th6;
            } catch (Throwable th7) {
                kf2.m6228h(th, th7);
                throw th6;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f22363m) {
            return;
        }
        this.f22363m = true;
        this.f22359i.m1323c();
        this.f22360j.m1323c();
    }
}
