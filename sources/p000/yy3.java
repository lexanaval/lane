package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yy3 extends im5 {

    /* JADX INFO: renamed from: m0 */
    public static final C0617qm f42524m0;

    /* JADX INFO: renamed from: k0 */
    public final dq8 f42525k0;

    /* JADX INFO: renamed from: l0 */
    public xy3 f42526l0;

    static {
        C0617qm c0617qmM13028g = zl5.m13028g();
        int i = bc1.f2456j;
        c0617qmM13028g.m8759j(bc1.f2452f);
        c0617qmM13028g.m8766q(1.0f);
        c0617qmM13028g.m8767r(1);
        f42524m0 = c0617qmM13028g;
    }

    public yy3(te4 te4Var) {
        super(te4Var);
        dq8 dq8Var = new dq8();
        dq8Var.f23504l = 0;
        this.f42525k0 = dq8Var;
        dq8Var.f23508p = this;
        this.f42526l0 = te4Var.f33847p != null ? new xy3(this) : null;
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: S */
    public final int mo26S(int i) {
        dz3 dz3VarM10251t = this.f14787C.m10251t();
        s15 s15VarM2704q = dz3VarM10251t.m2704q();
        te4 te4Var = (te4) dz3VarM10251t.f6937j;
        return s15VarM2704q.mo1678i((im5) te4Var.f33828N.f13142e, te4Var.m10244m(), i);
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: a */
    public final int mo27a(int i) {
        dz3 dz3VarM10251t = this.f14787C.m10251t();
        s15 s15VarM2704q = dz3VarM10251t.m2704q();
        te4 te4Var = (te4) dz3VarM10251t.f6937j;
        return s15VarM2704q.mo1677g((im5) te4Var.f33828N.f13142e, te4Var.m10244m(), i);
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: c0 */
    public final void mo3183c0(long j, float f, y73 y73Var) {
        m5148A1(j, f, y73Var, null);
        if (this.f40907v) {
            return;
        }
        this.f14787C.f33829O.f40198p.m9131w0();
    }

    @Override // p000.im5
    /* JADX INFO: renamed from: e1 */
    public final void mo5170e1() {
        if (this.f42526l0 == null) {
            this.f42526l0 = new xy3(this);
        }
    }

    @Override // p000.im5
    /* JADX INFO: renamed from: h1 */
    public final zu4 mo5173h1() {
        return this.f42526l0;
    }

    @Override // p000.im5
    /* JADX INFO: renamed from: j1 */
    public final nb5 mo5175j1() {
        return this.f42525k0;
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: l */
    public final int mo28l(int i) {
        dz3 dz3VarM10251t = this.f14787C.m10251t();
        s15 s15VarM2704q = dz3VarM10251t.m2704q();
        te4 te4Var = (te4) dz3VarM10251t.f6937j;
        return s15VarM2704q.mo1676f((im5) te4Var.f33828N.f13142e, te4Var.m10244m(), i);
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: p0 */
    public final int mo6775p0(AbstractC0685sf abstractC0685sf) throws Throwable {
        xy3 xy3Var = this.f42526l0;
        if (xy3Var != null) {
            return xy3Var.mo6775p0(abstractC0685sf);
        }
        r15 r15Var = this.f14787C.f33829O.f40198p;
        ue4 ue4Var = r15Var.f29736G;
        if (!r15Var.f29758u) {
            if (r15Var.f29751n.f40186d == pe4.f27187i) {
                ue4Var.f35557f = true;
                if (ue4Var.f35553b) {
                    r15Var.f29734E = true;
                    r15Var.f29735F = true;
                }
            } else {
                ue4Var.f35558g = true;
            }
        }
        yy3 yy3VarMo3185e = r15Var.mo3185e();
        boolean z = yy3VarMo3185e.f40908w;
        yy3VarMo3185e.f40908w = true;
        r15Var.mo3177I();
        yy3VarMo3185e.f40908w = z;
        Integer num = (Integer) ue4Var.f35560i.get(abstractC0685sf);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: q */
    public final int mo29q(int i) {
        dz3 dz3VarM10251t = this.f14787C.m10251t();
        s15 s15VarM2704q = dz3VarM10251t.m2704q();
        te4 te4Var = (te4) dz3VarM10251t.f6937j;
        return s15VarM2704q.mo1675a((im5) te4Var.f33828N.f13142e, te4Var.m10244m(), i);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // p000.im5
    /* JADX INFO: renamed from: q1 */
    public final void mo5182q1(hm5 hm5Var, long j, cg3 cg3Var, int i, boolean z) {
        int i2;
        boolean z2;
        Object[] objArr;
        int i3;
        te4 te4Var;
        long jM1723a;
        te4 te4Var2 = this.f14787C;
        boolean z3 = false;
        if (hm5Var.mo4154l(te4Var2)) {
            i2 = i;
            if (!m5162L1(j)) {
                if (i2 == 1 && (Float.floatToRawIntBits(m5167b1(j, m5174i1())) & Integer.MAX_VALUE) < 2139095040) {
                    z2 = false;
                }
                if (z3) {
                    int i4 = cg3Var.f4233k;
                    kf5 kf5VarM10256y = te4Var2.m10256y();
                    objArr = kf5VarM10256y.f17776i;
                    i3 = kf5VarM10256y.f17778k - 1;
                    while (i3 >= 0) {
                        te4Var = (te4) objArr[i3];
                        if (te4Var.m10214L()) {
                            hm5Var.mo4152j(te4Var, j, cg3Var, i2, z2);
                            jM1723a = cg3Var.m1723a();
                            if (zl5.m13042u(jM1723a) >= 0.0f && zl5.m13003C(jM1723a) && !zl5.m13002B(jM1723a) && !hm5Var.mo4153k(cg3Var, te4Var)) {
                                break;
                            }
                        }
                        i3--;
                        i2 = i;
                    }
                    cg3Var.f4233k = i4;
                }
            }
            z2 = z;
            z3 = true;
            if (z3) {
                int i5 = cg3Var.f4233k;
                kf5 kf5VarM10256y2 = te4Var2.m10256y();
                objArr = kf5VarM10256y2.f17776i;
                i3 = kf5VarM10256y2.f17778k - 1;
                while (i3 >= 0) {
                    te4Var = (te4) objArr[i3];
                    if (te4Var.m10214L()) {
                        hm5Var.mo4152j(te4Var, j, cg3Var, i2, z2);
                        jM1723a = cg3Var.m1723a();
                        if (zl5.m13042u(jM1723a) >= 0.0f) {
                            continue;
                        }
                    }
                    i3--;
                    i2 = i;
                }
                cg3Var.f4233k = i5;
            }
        }
        i2 = i;
        z2 = z;
        if (z3) {
            int i6 = cg3Var.f4233k;
            kf5 kf5VarM10256y3 = te4Var2.m10256y();
            objArr = kf5VarM10256y3.f17776i;
            i3 = kf5VarM10256y3.f17778k - 1;
            while (i3 >= 0) {
                te4Var = (te4) objArr[i3];
                if (te4Var.m10214L()) {
                    hm5Var.mo4152j(te4Var, j, cg3Var, i2, z2);
                    jM1723a = cg3Var.m1723a();
                    if (zl5.m13042u(jM1723a) >= 0.0f) {
                        continue;
                    }
                }
                i3--;
                i2 = i;
            }
            cg3Var.f4233k = i6;
        }
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: s */
    public final l36 mo30s(long j) {
        m6527j0(j);
        te4 te4Var = this.f14787C;
        kf5 kf5VarM10203A = te4Var.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            ((te4) objArr[i2]).f33829O.f40198p.f29757t = re4.f30361k;
        }
        m5154D1(te4Var.f33819E.mo590e(this, te4Var.m10244m(), j));
        m5186u1();
        return this;
    }
}
