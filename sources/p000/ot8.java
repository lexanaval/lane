package p000;

import android.view.KeyEvent;
import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ot8 extends k32 implements kd2, e56, f38, sb3, qt6, n74, jj1, qb5, ip5, zd4, pz2 {

    /* JADX INFO: renamed from: A */
    public pv8 f26219A;

    /* JADX INFO: renamed from: B */
    public xu2 f26220B;

    /* JADX INFO: renamed from: C */
    public boolean f26221C;

    /* JADX INFO: renamed from: D */
    public boolean f26222D;

    /* JADX INFO: renamed from: E */
    public u74 f26223E;

    /* JADX INFO: renamed from: F */
    public p74 f26224F;

    /* JADX INFO: renamed from: G */
    public boolean f26225G;

    /* JADX INFO: renamed from: H */
    public ee5 f26226H;

    /* JADX INFO: renamed from: I */
    public bf5 f26227I;

    /* JADX INFO: renamed from: J */
    public final f03 f26228J;

    /* JADX INFO: renamed from: K */
    public final fp8 f26229K;

    /* JADX INFO: renamed from: L */
    public mb2 f26230L;

    /* JADX INFO: renamed from: M */
    public final rb2 f26231M;

    /* JADX INFO: renamed from: N */
    public dm9 f26232N;

    /* JADX INFO: renamed from: O */
    public xf8 f26233O;

    /* JADX INFO: renamed from: P */
    public final oa1 f26234P;

    /* JADX INFO: renamed from: Q */
    public final lt8 f26235Q;

    /* JADX INFO: renamed from: R */
    public final ht8 f26236R;

    /* JADX INFO: renamed from: S */
    public xf8 f26237S;

    /* JADX INFO: renamed from: T */
    public final ft8 f26238T;

    /* JADX INFO: renamed from: U */
    public final ky5 f26239U;

    /* JADX INFO: renamed from: y */
    public p79 f26240y;

    /* JADX INFO: renamed from: z */
    public uw8 f26241z;

    public ot8(p79 p79Var, uw8 uw8Var, pv8 pv8Var, xu2 xu2Var, boolean z, boolean z2, u74 u74Var, p74 p74Var, boolean z3, ee5 ee5Var, bf5 bf5Var) {
        this.f26240y = p79Var;
        this.f26241z = uw8Var;
        this.f26219A = pv8Var;
        this.f26220B = xu2Var;
        this.f26221C = z;
        this.f26222D = z2;
        this.f26223E = u74Var;
        this.f26224F = p74Var;
        this.f26225G = z3;
        this.f26226H = ee5Var;
        this.f26227I = bf5Var;
        byte b = 3;
        pv8Var.f27977m = new ft8(this, b);
        byte b2 = 0;
        byte b3 = 2;
        this.f26228J = new f03(ee5Var, new gt8(this, b2), 2);
        C0062bl c0062bl = new C0062bl(this, (byte) 6);
        ft6 ft6Var = bp8.f3110a;
        fp8 fp8Var = new fp8(null, null, null, c0062bl);
        m5993n1(fp8Var);
        this.f26229K = fp8Var;
        byte b4 = 5;
        ft8 ft8Var = new ft8(this, b4);
        ht8 ht8Var = new ht8(this, b2);
        byte b5 = 1;
        byte b6 = 4;
        rb2 rb2Var = new rb2(new C0483n(new es8(ft8Var, b3), new qt8(new gt8(this, b5), ht8Var, new gt8(this, b3), new gt8(this, b), new gt8(this, b6), new gt8(this, b4)), (byte) 24), 1);
        m5993n1(rb2Var);
        this.f26231M = rb2Var;
        this.f26234P = new oa1((byte) 7);
        this.f26235Q = new lt8(this);
        this.f26236R = new ht8(this, b5);
        this.f26238T = new ft8(this, b6);
        this.f26239U = i15.m4847q(Boolean.FALSE);
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: B0 */
    public final void mo3222B0() {
        bz4.m1402p(this, new ft8(this, (byte) 1));
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        ve4Var.m11009a();
        if (((Boolean) this.f26239U.getValue()).booleanValue()) {
            o01 te8Var = (o01) z14.m12822v(this, ig0.f14509a);
            long j = ((bc1) z14.m12822v(this, ig0.f14510b)).f2457a;
            long jM5799f = jo7.m5799f(1308617531);
            int i = bc1.f2456j;
            if (!ua9.m10669a(j, jM5799f)) {
                te8Var = new te8(j);
            }
            md2.m7144Q0(ve4Var, te8Var, 0L, 0L, 0.0f, null, null, 0, 126);
        }
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: F */
    public final void mo3598F(ft6 ft6Var, gt6 gt6Var, long j) {
        this.f26229K.mo3598F(ft6Var, gt6Var, j);
    }

    @Override // p000.pz2
    /* JADX INFO: renamed from: M */
    public final void mo736M(nz2 nz2Var) {
        be4 be4VarM10813b;
        pv8 pv8Var = this.f26219A;
        uw8 uw8Var = pv8Var.f27966b;
        sw8 sw8VarM10814c = uw8Var.m10814c();
        uj7 uj7VarM13054f = uj7.f35798e;
        if (sw8VarM10814c != null) {
            if (pv8Var.f27972h) {
                vs8 vs8VarM8327d = pv8Var.f27965a.m8327d();
                if (dx8.m2611d(vs8VarM8327d.f37528l)) {
                    uj7VarM13054f = pv8Var.m8538a(sw8VarM10814c, vs8VarM8327d);
                } else {
                    long j = vs8VarM8327d.f37528l;
                    if (!dx8.m2611d(j)) {
                        int i = (int) (j >> 32);
                        fd5 fd5Var = sw8VarM10814c.f32983b;
                        int iM3456d = fd5Var.m3456d(i);
                        int i2 = (int) (4294967295L & j);
                        int iM3456d2 = fd5Var.m3456d(i2);
                        if (iM3456d == iM3456d2) {
                            float fM9953f = sw8VarM10814c.m9953f(i, true);
                            float fM9953f2 = sw8VarM10814c.m9953f(i2, true);
                            uj7VarM13054f = new uj7(Math.min(fM9953f, fM9953f2), fd5Var.m3458f(iM3456d), Math.max(fM9953f, fM9953f2), fd5Var.m3454b(iM3456d2));
                        } else {
                            uj7VarM13054f = sw8VarM10814c.m9958k(dx8.m2614g(j), dx8.m2613f(j)).m13054f();
                        }
                    }
                }
                be4 be4VarM10816e = uw8Var.m10816e();
                if (be4VarM10816e != null) {
                    if (!be4VarM10816e.mo639g()) {
                        be4VarM10816e = null;
                    }
                    if (be4VarM10816e != null && (be4VarM10813b = uw8Var.m10813b()) != null) {
                        be4 be4Var = be4VarM10813b.mo639g() ? be4VarM10813b : null;
                        if (be4Var != null) {
                            uj7VarM13054f = uj7VarM13054f.m10739m(be4Var.mo635N(be4VarM10816e, false).m10734h());
                        }
                    }
                }
            } else {
                uj7VarM13054f = hf3.f12696v;
            }
        }
        nz2Var.mo7778d(uj7VarM13054f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:220:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:227:0x04da  */
    /* JADX WARN: Code duplicated, block: B:230:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:233:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:235:0x0506  */
    /* JADX WARN: Code duplicated, block: B:236:0x050f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fe  */
    @Override // p000.n74
    /* JADX INFO: renamed from: N */
    public final boolean mo3542N(KeyEvent keyEvent) {
        boolean z;
        float fIntBitsToFloat;
        j74 j74Var;
        boolean zM8142u1;
        j74 j74Var2;
        vs8 vs8Var;
        xl9 xl9Var;
        boolean z2;
        uj7 uj7VarMo635N;
        Integer numM3212a;
        p79 p79Var = this.f26240y;
        uw8 uw8Var = this.f26241z;
        pv8 pv8Var = this.f26219A;
        qe8 qe8VarM8143v1 = m8143v1();
        boolean z3 = this.f26221C && !this.f26222D;
        boolean z4 = this.f26225G;
        oa1 oa1Var = this.f26234P;
        oa1Var.getClass();
        lm7 lm7Var = (lm7) oa1Var.f25076j;
        if (ds7.m2468J(keyEvent) == 2 && keyEvent.isFromSource(257) && (!s05.m9518q(keyEvent) || !i15.m4842l(keyEvent))) {
            pv8Var.m8557v(false);
        }
        long jM7295c = mr9.m7295c(keyEvent.getKeyCode());
        if (ds7.m2468J(keyEvent) == 1) {
            ie5 ie5Var = (ie5) oa1Var.f25078l;
            if (ie5Var != null && ie5Var.m5044a(jM7295c)) {
                ie5 ie5Var2 = (ie5) oa1Var.f25078l;
                if (ie5Var2 != null) {
                    ie5Var2.m5048e(jM7295c);
                }
                return true;
            }
        } else if (ds7.m2468J(keyEvent) != 0 || i15.m4842l(keyEvent)) {
            if (!i15.m4842l(keyEvent) || (numM3212a = ((ez1) oa1Var.f25077k).m3212a(keyEvent)) == null) {
                j74 j74VarM6878u = x11.f39563l.m6878u(keyEvent);
                if (j74VarM6878u == null || (j74VarM6878u.f15857i && !z3)) {
                    z = false;
                } else {
                    sw8 sw8VarM10814c = uw8Var.m10814c();
                    be4 be4VarM10816e = uw8Var.m10816e();
                    if (be4VarM10816e == null) {
                        fIntBitsToFloat = Float.NaN;
                    } else {
                        if (!be4VarM10816e.mo639g()) {
                            be4VarM10816e = null;
                        }
                        if (be4VarM10816e == null) {
                            fIntBitsToFloat = Float.NaN;
                        } else {
                            be4 be4VarM10813b = uw8Var.m10813b();
                            if (be4VarM10813b == null) {
                                uj7VarMo635N = null;
                            } else {
                                if (!be4VarM10813b.mo639g()) {
                                    be4VarM10813b = null;
                                }
                                if (be4VarM10813b != null) {
                                    uj7VarMo635N = be4VarM10813b.mo635N(be4VarM10816e, true);
                                } else {
                                    uj7VarMo635N = null;
                                }
                            }
                            if (uj7VarMo635N != null) {
                                fIntBitsToFloat = Float.intBitsToFloat((int) (uj7VarMo635N.m10733g() & 4294967295L));
                            } else {
                                fIntBitsToFloat = Float.NaN;
                            }
                        }
                    }
                    y28 y28Var = new y28(p79Var, sw8VarM10814c, s05.m9518q(keyEvent), s05.m9517p(keyEvent), fIntBitsToFloat, lm7Var);
                    ky5 ky5Var = p79Var.f26930e;
                    vv8 vv8Var = p79Var.f26926a;
                    int iOrdinal = j74VarM6878u.ordinal();
                    String str = y28Var.f41233k;
                    switch (iOrdinal) {
                        case 0:
                            j74Var = j74VarM6878u;
                            lm7Var.f20064a = Float.NaN;
                            if (str.length() > 0) {
                                if (!dx8.m2611d(y28Var.f41231i)) {
                                    boolean zM12410b = y28Var.m12410b();
                                    long j = y28Var.f41231i;
                                    if (zM12410b) {
                                        int iM2614g = dx8.m2614g(j);
                                        y28Var.f41231i = qr4.m8900c(iM2614g, iM2614g);
                                    } else {
                                        int iM2613f = dx8.m2613f(j);
                                        y28Var.f41231i = qr4.m8900c(iM2613f, iM2613f);
                                    }
                                } else if (y28Var.m12410b()) {
                                    y28Var.m12418j();
                                } else {
                                    y28Var.m12415g();
                                }
                            }
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2 || j74Var == j74.f15851u || j74Var == j74.f15840j || j74Var == j74.f15841k) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = zM8142u1;
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 1:
                            j74Var = j74VarM6878u;
                            lm7Var.f20064a = Float.NaN;
                            if (str.length() > 0) {
                                if (!dx8.m2611d(y28Var.f41231i)) {
                                    boolean zM12410b2 = y28Var.m12410b();
                                    long j2 = y28Var.f41231i;
                                    if (zM12410b2) {
                                        int iM2613f2 = dx8.m2613f(j2);
                                        y28Var.f41231i = qr4.m8900c(iM2613f2, iM2613f2);
                                    } else {
                                        int iM2614g2 = dx8.m2614g(j2);
                                        y28Var.f41231i = qr4.m8900c(iM2614g2, iM2614g2);
                                    }
                                } else if (y28Var.m12410b()) {
                                    y28Var.m12415g();
                                } else {
                                    y28Var.m12418j();
                                }
                            }
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 2:
                            j74Var = j74VarM6878u;
                            if (y28Var.m12410b()) {
                                y28Var.m12417i();
                            } else {
                                y28Var.m12420l();
                            }
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 3:
                            j74Var = j74VarM6878u;
                            if (y28Var.m12410b()) {
                                y28Var.m12420l();
                            } else {
                                y28Var.m12417i();
                            }
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 4:
                            j74Var = j74VarM6878u;
                            y28Var.m12416h();
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            j74Var = j74VarM6878u;
                            y28Var.m12419k();
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            j74Var = j74VarM6878u;
                            y28Var.m12424p();
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            j74Var = j74VarM6878u;
                            y28Var.m12423o();
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            j74Var = j74VarM6878u;
                            if (y28Var.m12410b()) {
                                y28Var.m12424p();
                            } else {
                                y28Var.m12423o();
                            }
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 9:
                            j74Var = j74VarM6878u;
                            if (y28Var.m12410b()) {
                                y28Var.m12423o();
                            } else {
                                y28Var.m12424p();
                            }
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 10:
                            j74Var = j74VarM6878u;
                            y28Var.m12425q();
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 11:
                            j74Var = j74VarM6878u;
                            y28Var.m12413e();
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 12:
                            j74Var = j74VarM6878u;
                            ((u32) qe8VarM8143v1).m10601b();
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 13:
                            j74Var = j74VarM6878u;
                            y28Var.m12426r();
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 14:
                            j74Var = j74VarM6878u;
                            y28Var.m12414f();
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 15:
                            j74Var = j74VarM6878u;
                            y28Var.m12422n();
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 16:
                            j74Var = j74VarM6878u;
                            y28Var.m12421m();
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 17:
                        case 18:
                        case 19:
                            j74Var = j74VarM6878u;
                            this.f26236R.mo5o(j74Var, Boolean.valueOf(s05.m9517p(keyEvent)));
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 20:
                            lm7Var.f20064a = Float.NaN;
                            if (str.length() > 0) {
                                long j3 = y28Var.f41231i;
                                int i = dx8.f6869c;
                                int i2 = (int) (j3 & 4294967295L);
                                int iOffsetByCodePoints = -1;
                                if (i2 > 0) {
                                    vm2 vm2VarM12761o = yy4.m12761o();
                                    if (vm2VarM12761o != null) {
                                        int iM11070b = vm2VarM12761o.m11070b(str, i2 - 1);
                                        if (iM11070b >= 0) {
                                            iOffsetByCodePoints = iM11070b;
                                        } else if (i2 > 0) {
                                            iOffsetByCodePoints = Character.offsetByCodePoints(str, i2, -1);
                                        }
                                    } else if (i2 > 0) {
                                        iOffsetByCodePoints = Character.offsetByCodePoints(str, i2, -1);
                                    }
                                }
                                long jM2069e = cr4.m2069e(iOffsetByCodePoints, i2, p79Var);
                                int i3 = (int) (jM2069e >> 32);
                                xl9 xl9VarM3798H = fy5.m3798H(jM2069e);
                                if (i3 != i2 || !dx8.m2611d(y28Var.f41231i)) {
                                    y28Var.f41231i = qr4.m8900c(i3, i3);
                                }
                                if (xl9VarM3798H != null) {
                                    y28Var.f41232j = xl9VarM3798H;
                                }
                            }
                            y28Var.m12409a();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 21:
                            y28Var.m12415g();
                            y28Var.m12409a();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 22:
                            y28Var.m12420l();
                            y28Var.m12409a();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 23:
                            y28Var.m12417i();
                            y28Var.m12409a();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 24:
                            y28Var.m12424p();
                            y28Var.m12409a();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 25:
                            y28Var.m12423o();
                            y28Var.m12409a();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 26:
                            lm7Var.f20064a = Float.NaN;
                            if (str.length() > 0) {
                                y28Var.f41231i = qr4.m8900c(0, str.length());
                            }
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 27:
                            if (y28Var.m12410b()) {
                                y28Var.m12418j();
                            } else {
                                y28Var.m12415g();
                            }
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 28:
                            if (y28Var.m12410b()) {
                                y28Var.m12415g();
                            } else {
                                y28Var.m12418j();
                            }
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 29:
                            y28Var.m12425q();
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 30:
                            y28Var.m12413e();
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 31:
                            y28Var.m12426r();
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 32:
                            y28Var.m12414f();
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 33:
                            y28Var.m12422n();
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 34:
                            y28Var.m12421m();
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 35:
                            if (y28Var.m12410b()) {
                                y28Var.m12420l();
                            } else {
                                y28Var.m12417i();
                            }
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 36:
                            if (y28Var.m12410b()) {
                                y28Var.m12417i();
                            } else {
                                y28Var.m12420l();
                            }
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 37:
                            y28Var.m12416h();
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 38:
                            y28Var.m12419k();
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 39:
                            y28Var.m12424p();
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 40:
                            y28Var.m12423o();
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 41:
                            if (y28Var.m12410b()) {
                                y28Var.m12424p();
                            } else {
                                y28Var.m12423o();
                            }
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 42:
                            if (y28Var.m12410b()) {
                                y28Var.m12423o();
                            } else {
                                y28Var.m12424p();
                            }
                            y28Var.m12427s();
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 43:
                            lm7Var.f20064a = Float.NaN;
                            if (str.length() > 0) {
                                long j4 = y28Var.f41231i;
                                int i4 = dx8.f6869c;
                                int i5 = (int) (j4 & 4294967295L);
                                y28Var.f41231i = qr4.m8900c(i5, i5);
                            }
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 44:
                            if (z4) {
                                zM8142u1 = m8142u1(this.f26223E.m10648a());
                            } else {
                                p79.m8322h(p79Var, "\n", !s05.m9518q(keyEvent), s05.m9517p(keyEvent), 4);
                                zM8142u1 = true;
                            }
                            j74Var = j74VarM6878u;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 45:
                            if (z4) {
                                z2 = false;
                            } else {
                                p79.m8322h(p79Var, "\t", !s05.m9518q(keyEvent), s05.m9517p(keyEvent), 4);
                                z2 = true;
                            }
                            zM8142u1 = z2;
                            j74Var = j74VarM6878u;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 46:
                            vv8 vv8Var2 = (vv8) vv8Var.f37690f.f37208i;
                            dz3 dz3Var = vv8Var2.f37685a;
                            xb9 xb9Var = (xb9) dz3Var.f6937j;
                            de8 de8Var = xb9Var.f40078b;
                            if (!de8Var.isEmpty() || ((qx8) ((ky5) dz3Var.f6938k).getValue()) != null) {
                                dz3Var.m2699k();
                                if (de8Var.isEmpty()) {
                                    vy3.m11159c("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
                                }
                                Object objM12024D0 = xb1.m12024D0(de8Var);
                                xb9Var.f40079c.add(objM12024D0);
                                qx8 qx8Var = (qx8) objM12024D0;
                                vv8Var2.f37686b.m10795a().m3129v();
                                us8 us8Var = vv8Var2.f37686b;
                                int i6 = qx8Var.f29538a;
                                us8Var.m10797c(i6, qx8Var.f29539b, qx8Var.f29540c.length() + i6);
                                long j5 = qx8Var.f29541d;
                                sd5.m9726L(us8Var, (int) (j5 >> 32), (int) (j5 & 4294967295L));
                                vv8Var2.m11146f(vv8Var2.m11142b(), us8.m10794h(vv8Var2.f37686b, 0L, null, 15), true);
                            }
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 47:
                            vv8 vv8Var3 = (vv8) vv8Var.f37690f.f37208i;
                            dz3 dz3Var2 = vv8Var3.f37685a;
                            xb9 xb9Var2 = (xb9) dz3Var2.f6937j;
                            de8 de8Var2 = xb9Var2.f40079c;
                            if (!de8Var2.isEmpty() && ((qx8) ((ky5) dz3Var2.f6938k).getValue()) == null) {
                                if (de8Var2.isEmpty()) {
                                    vy3.m11159c("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
                                }
                                Object objM12024D1 = xb1.m12024D0(de8Var2);
                                xb9Var2.f40078b.add(objM12024D1);
                                qx8 qx8Var2 = (qx8) objM12024D1;
                                vv8Var3.f37686b.m10795a().m3129v();
                                us8 us8Var2 = vv8Var3.f37686b;
                                int i7 = qx8Var2.f29538a;
                                us8Var2.m10797c(i7, qx8Var2.f29540c, qx8Var2.f29539b.length() + i7);
                                long j6 = qx8Var2.f29542e;
                                sd5.m9726L(us8Var2, (int) (j6 >> 32), (int) (j6 & 4294967295L));
                                vv8Var3.m11146f(vv8Var3.m11142b(), us8.m10794h(vv8Var3.f37686b, 0L, null, 15), true);
                            }
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        case 48:
                            j74Var = j74VarM6878u;
                            zM8142u1 = true;
                            j74Var2 = j74.f15850t;
                            vs8Var = y28Var.f41229g;
                            if (j74Var != j74Var2) {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            } else {
                                z = !dx8.m2610c(vs8Var.f37528l, y28Var.f41231i);
                            }
                            if (!dx8.m2610c(y28Var.f41231i, vs8Var.f37528l)) {
                                p79Var.m8331j(y28Var.f41231i);
                            }
                            xl9Var = y28Var.f41232j;
                            if (xl9Var != null) {
                                if (!dx8.m2611d(vv8Var.m11142b().f37528l)) {
                                    ky5Var.setValue(new a38(y28Var.f41230h.f120a, xl9Var));
                                } else {
                                    ky5Var.setValue(new a38(xl9Var, xl9Var));
                                }
                            }
                            break;
                        default:
                            fr2.m3615n();
                            return false;
                    }
                }
            } else {
                String string = new StringBuilder(2).appendCodePoint(numM3212a.intValue()).toString();
                if (z3) {
                    p79.m8322h(p79Var, string, !s05.m9518q(keyEvent), s05.m9517p(keyEvent), 4);
                    lm7Var.f20064a = Float.NaN;
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                ie5 ie5Var3 = (ie5) oa1Var.f25078l;
                if (ie5Var3 == null) {
                    ie5Var3 = new ie5(3);
                    oa1Var.f25078l = ie5Var3;
                }
                ie5Var3.m5047d(jM7295c);
            }
            return z;
        }
        return false;
    }

    @Override // p000.qt6
    /* JADX INFO: renamed from: R */
    public final void mo3599R() {
        this.f26229K.mo3599R();
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        vs8 vs8VarM11142b = this.f26240y.f26926a.m11142b();
        long j = vs8VarM11142b.f37528l;
        C0699st c0699st = new C0699st(this.f26240y.f26926a.m11142b().f37527k.toString());
        z64[] z64VarArr = m38.f20786a;
        n38 n38Var = l38.f19057F;
        z64[] z64VarArr2 = m38.f20786a;
        z64 z64Var = z64VarArr2[18];
        n38Var.getClass();
        o38Var.mo1515a(n38Var, c0699st);
        C0699st c0699st2 = new C0699st(vs8VarM11142b.f37527k.toString());
        n38 n38Var2 = l38.f19058G;
        z64 z64Var2 = z64VarArr2[19];
        n38Var2.getClass();
        o38Var.mo1515a(n38Var2, c0699st2);
        n38 n38Var3 = l38.f19059H;
        z64 z64Var3 = z64VarArr2[20];
        dx8 dx8Var = new dx8(j);
        n38Var3.getClass();
        o38Var.mo1515a(n38Var3, dx8Var);
        dx8 dx8Var2 = this.f26240y.f26926a.m11142b().f37529m;
        n38 n38Var4 = l38.f19060I;
        z64 z64Var4 = z64VarArr2[21];
        n38Var4.getClass();
        o38Var.mo1515a(n38Var4, dx8Var2);
        lz3 lz3Var = new lz3(((Boolean) this.f26240y.f26926a.f37688d.getValue()).booleanValue(), ((Boolean) this.f26240y.f26926a.f37689e.getValue()).booleanValue());
        n38 n38Var5 = l38.f19064M;
        z64 z64Var5 = z64VarArr2[27];
        n38Var5.getClass();
        o38Var.mo1515a(n38Var5, lz3Var);
        if (!this.f26221C) {
            o38Var.mo1515a(l38.f19080j, dc9.f5870a);
        }
        final byte b = 0;
        final byte b2 = 1;
        final boolean z = this.f26221C && !this.f26222D;
        n38 n38Var6 = l38.f19068Q;
        z64 z64Var6 = z64VarArr2[28];
        Boolean boolValueOf = Boolean.valueOf(z);
        n38Var6.getClass();
        o38Var.mo1515a(n38Var6, boolValueOf);
        m38.m7088f(o38Var, ko3.f18358n);
        m38.m7092j(o38Var, new C0210fl(AutofillValue.forText(kg3.m6279P(vs8VarM11142b))));
        m38.m7085c(o38Var, new y73() { // from class: et8
            /* JADX WARN: Code duplicated, block: B:12:0x0025  */
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                byte b3 = b;
                boolean z2 = true;
                ot8 ot8Var = this;
                boolean z3 = z;
                switch (b3) {
                    case 0:
                        C0210fl c0210fl = (C0210fl) obj;
                        if (!z3) {
                            z2 = false;
                        } else {
                            AutofillValue autofillValue = c0210fl.f9544a;
                            nn1 nn1Var = null;
                            CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                            if (textValue != null) {
                                ot8Var.f26240y.m8330g(textValue);
                            }
                            ot8Var.f26239U.setValue(Boolean.TRUE);
                            e65.m2776G(ot8Var.m7465b1(), null, null, new jt8(ot8Var, nn1Var, (byte) 3), 3);
                        }
                        break;
                    case 1:
                        C0699st c0699st3 = (C0699st) obj;
                        if (!z3) {
                            z2 = false;
                        } else {
                            ot8Var.f26240y.m8330g(c0699st3);
                        }
                        break;
                    default:
                        C0699st c0699st4 = (C0699st) obj;
                        if (!z3) {
                            z2 = false;
                        } else {
                            p79.m8322h(ot8Var.f26240y, c0699st4, false, false, 28);
                        }
                        break;
                }
                return Boolean.valueOf(z2);
            }
        });
        int i = this.f26223E.f35244c;
        byte b3 = 8;
        byte b4 = 6;
        if (i == 6) {
            bn1.f2960a.getClass();
            m38.m7090h(o38Var, xm1.f40591c);
        } else if (i == 7 || i == 8) {
            bn1.f2960a.getClass();
            m38.m7090h(o38Var, xm1.f40590b);
        } else if (i == 4) {
            bn1.f2960a.getClass();
            m38.m7090h(o38Var, xm1.f40592d);
        }
        m38.m7083a(o38Var, new gt8(this, b4));
        final byte b5 = 2;
        if (z) {
            o38Var.mo1515a(b38.f2025k, new C0191f2(null, new y73() { // from class: et8
                /* JADX WARN: Code duplicated, block: B:12:0x0025  */
                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj) {
                    byte b6 = b2;
                    boolean z2 = true;
                    ot8 ot8Var = this;
                    boolean z3 = z;
                    switch (b6) {
                        case 0:
                            C0210fl c0210fl = (C0210fl) obj;
                            if (!z3) {
                                z2 = false;
                            } else {
                                AutofillValue autofillValue = c0210fl.f9544a;
                                nn1 nn1Var = null;
                                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                                if (textValue != null) {
                                    ot8Var.f26240y.m8330g(textValue);
                                }
                                ot8Var.f26239U.setValue(Boolean.TRUE);
                                e65.m2776G(ot8Var.m7465b1(), null, null, new jt8(ot8Var, nn1Var, (byte) 3), 3);
                            }
                            break;
                        case 1:
                            C0699st c0699st3 = (C0699st) obj;
                            if (!z3) {
                                z2 = false;
                            } else {
                                ot8Var.f26240y.m8330g(c0699st3);
                            }
                            break;
                        default:
                            C0699st c0699st4 = (C0699st) obj;
                            if (!z3) {
                                z2 = false;
                            } else {
                                p79.m8322h(ot8Var.f26240y, c0699st4, false, false, 28);
                            }
                            break;
                    }
                    return Boolean.valueOf(z2);
                }
            }));
            o38Var.mo1515a(b38.f2029o, new C0191f2(null, new y73() { // from class: et8
                /* JADX WARN: Code duplicated, block: B:12:0x0025  */
                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj) {
                    byte b6 = b5;
                    boolean z2 = true;
                    ot8 ot8Var = this;
                    boolean z3 = z;
                    switch (b6) {
                        case 0:
                            C0210fl c0210fl = (C0210fl) obj;
                            if (!z3) {
                                z2 = false;
                            } else {
                                AutofillValue autofillValue = c0210fl.f9544a;
                                nn1 nn1Var = null;
                                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                                if (textValue != null) {
                                    ot8Var.f26240y.m8330g(textValue);
                                }
                                ot8Var.f26239U.setValue(Boolean.TRUE);
                                e65.m2776G(ot8Var.m7465b1(), null, null, new jt8(ot8Var, nn1Var, (byte) 3), 3);
                            }
                            break;
                        case 1:
                            C0699st c0699st3 = (C0699st) obj;
                            if (!z3) {
                                z2 = false;
                            } else {
                                ot8Var.f26240y.m8330g(c0699st3);
                            }
                            break;
                        default:
                            C0699st c0699st4 = (C0699st) obj;
                            if (!z3) {
                                z2 = false;
                            } else {
                                p79.m8322h(ot8Var.f26240y, c0699st4, false, false, 28);
                            }
                            break;
                    }
                    return Boolean.valueOf(z2);
                }
            }));
        }
        o38Var.mo1515a(b38.f2024j, new C0191f2(null, new on8(this, b5)));
        int iM10648a = this.f26223E.m10648a();
        m38.m7086d(o38Var, iM10648a, new it8(this, iM10648a, (byte) 1));
        o38Var.mo1515a(b38.f2016b, new C0191f2(null, new ft8(this, b3)));
        m38.m7087e(o38Var, null, new ft8(this, (byte) 9));
        if (!dx8.m2611d(j)) {
            o38Var.mo1515a(b38.f2031q, new C0191f2(null, new ft8(this, (byte) 10)));
            if (this.f26221C && !this.f26222D) {
                o38Var.mo1515a(b38.f2032r, new C0191f2(null, new ft8(this, b)));
            }
        }
        if (z) {
            o38Var.mo1515a(b38.f2033s, new C0191f2(null, new ft8(this, b4)));
        }
        xu2 xu2Var = this.f26220B;
        if (xu2Var != null) {
            short s = xu2Var.f40896i.f23113i;
            z64[] z64VarArr3 = m38.f20786a;
            n38 n38Var7 = l38.f19069R;
            z64 z64Var7 = m38.f20786a[29];
            Integer numValueOf = Integer.valueOf(s);
            n38Var7.getClass();
            o38Var.mo1515a(n38Var7, numValueOf);
        }
        if (this.f26221C) {
            this.f26228J.mo519T0(o38Var);
        }
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: U0 */
    public final boolean mo3301U0() {
        return true;
    }

    @Override // p000.zd4, p000.x15
    /* JADX INFO: renamed from: a */
    public final void mo3649a(long j) {
        this.f26231M.f30266z = j;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        bz4.m1402p(this, new ft8(this, (byte) 1));
        this.f26219A.f27978n = this.f26238T;
        if (this.f26221C) {
            m5993n1(this.f26228J);
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        m8139r1();
        this.f26219A.f27978n = null;
    }

    @Override // p000.n74
    /* JADX INFO: renamed from: n */
    public final boolean mo3543n(KeyEvent keyEvent) {
        p79 p79Var = this.f26240y;
        pv8 pv8Var = this.f26219A;
        m8143v1();
        this.f26234P.getClass();
        if (dx8.m2611d(p79Var.m8327d().f37528l) || keyEvent.getKeyCode() != 4 || ds7.m2468J(keyEvent) != 1) {
            return false;
        }
        p79 p79Var2 = pv8Var.f27965a;
        if (!dx8.m2611d(p79Var2.m8327d().f37528l)) {
            vv8 vv8Var = p79Var2.f26926a;
            xu2 xu2Var = p79Var2.f26927b;
            vv8Var.f37686b.m10795a().m3129v();
            us8 us8Var = vv8Var.f37686b;
            int i = (int) (us8Var.f36095o & 4294967295L);
            sd5.m9726L(us8Var, i, i);
            vv8Var.m11141a(xu2Var, true, rt8.f31130i);
            vv8Var.m11145e(true);
            vv8Var.m11144d(vv8Var.f37686b.f36093m);
        }
        pv8Var.m8558w(false);
        pv8Var.m8559x(px8.f28111i);
        return true;
    }

    @Override // p000.sb3
    /* JADX INFO: renamed from: p0 */
    public final void mo581p0(im5 im5Var) {
        this.f26241z.f36233e.setValue(im5Var);
        if (this.f26221C) {
            this.f26228J.mo581p0(im5Var);
        }
    }

    /* JADX INFO: renamed from: q1 */
    public final boolean m8138q1(int i) {
        if (i == 6) {
            ((mz2) ((kz2) z14.m12822v(this, oj1.f25526i))).m7377h(1, true);
            return true;
        }
        if (i == 5) {
            ((mz2) ((kz2) z14.m12822v(this, oj1.f25526i))).m7377h(2, true);
            return true;
        }
        if (i != 7) {
            return false;
        }
        ((u32) m8143v1()).m10600a();
        return true;
    }

    @Override // p000.zd4
    /* JADX INFO: renamed from: r */
    public final void mo2458r(be4 be4Var) {
        this.f26231M.getClass();
    }

    /* JADX INFO: renamed from: r1 */
    public final void m8139r1() {
        xf8 xf8Var = this.f26237S;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f26237S = null;
        bf5 bf5Var = this.f26227I;
        if (bf5Var != null) {
            bf5Var.mo1153h();
        }
    }

    /* JADX INFO: renamed from: s1 */
    public final void m8140s1() {
        mb2 mb2Var = this.f26230L;
        if (mb2Var != null) {
            this.f26226H.m2886b(new nb2(mb2Var));
            this.f26230L = null;
        }
    }

    /* JADX INFO: renamed from: t1 */
    public final boolean m8141t1() {
        dm9 dm9Var;
        return this.f26228J.f8658D.m13184s1().m10836b() && (dm9Var = this.f26232N) != null && ((jj4) dm9Var).m5719b();
    }

    /* JADX INFO: renamed from: u1 */
    public final boolean m8142u1(int i) {
        p74 p74Var;
        if (i == 0 || i == 1 || (p74Var = this.f26224F) == null) {
            return m8138q1(i);
        }
        p74Var.mo5831a(new it8(this, i, (byte) 0));
        return true;
    }

    /* JADX INFO: renamed from: v1 */
    public final qe8 m8143v1() {
        qe8 qe8Var = (qe8) z14.m12822v(this, oj1.f25534q);
        if (qe8Var != null) {
            return qe8Var;
        }
        fr2.m3619r("No software keyboard controller");
        return null;
    }

    /* JADX INFO: renamed from: w1 */
    public final void m8144w1(boolean z) {
        if (!z) {
            this.f26223E.getClass();
        }
        a25.m62p(this);
        this.f26237S = e65.m2776G(m7465b1(), null, cp1.f4897l, new jt8(this, null, (byte) 5), 1);
    }
}
