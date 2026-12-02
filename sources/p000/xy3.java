package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xy3 extends zu4 {
    @Override // p000.o15
    /* JADX INFO: renamed from: S */
    public final int mo26S(int i) {
        dz3 dz3VarM10251t = this.f43945C.f14787C.m10251t();
        s15 s15VarM2704q = dz3VarM10251t.m2704q();
        te4 te4Var = (te4) dz3VarM10251t.f6937j;
        return s15VarM2704q.mo1678i((im5) te4Var.f33828N.f13142e, te4Var.m10243l(), i);
    }

    @Override // p000.zu4
    /* JADX INFO: renamed from: U0 */
    public final void mo12349U0() {
        ev4 ev4Var = this.f43945C.f14787C.f33829O.f40199q;
        ev4Var.getClass();
        ev4Var.m3193x0();
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: a */
    public final int mo27a(int i) {
        dz3 dz3VarM10251t = this.f43945C.f14787C.m10251t();
        s15 s15VarM2704q = dz3VarM10251t.m2704q();
        te4 te4Var = (te4) dz3VarM10251t.f6937j;
        return s15VarM2704q.mo1677g((im5) te4Var.f33828N.f13142e, te4Var.m10243l(), i);
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: l */
    public final int mo28l(int i) {
        dz3 dz3VarM10251t = this.f43945C.f14787C.m10251t();
        s15 s15VarM2704q = dz3VarM10251t.m2704q();
        te4 te4Var = (te4) dz3VarM10251t.f6937j;
        return s15VarM2704q.mo1676f((im5) te4Var.f33828N.f13142e, te4Var.m10243l(), i);
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: p0 */
    public final int mo6775p0(AbstractC0685sf abstractC0685sf) {
        ev4 ev4Var = this.f43945C.f14787C.f33829O.f40199q;
        ev4Var.getClass();
        ue4 ue4Var = ev4Var.f8444A;
        if (!ev4Var.f8460s) {
            xe4 xe4Var = ev4Var.f8455n;
            if (xe4Var.f40186d == pe4.f27188j) {
                ue4Var.f35557f = true;
                if (ue4Var.f35553b) {
                    xe4Var.f40188f = true;
                    xe4Var.f40189g = true;
                }
            } else {
                ue4Var.f35558g = true;
            }
        }
        xy3 xy3Var = ev4Var.mo3185e().f42526l0;
        Boolean boolValueOf = xy3Var != null ? Boolean.valueOf(xy3Var.f40908w) : null;
        xy3 xy3Var2 = ev4Var.mo3185e().f42526l0;
        if (xy3Var2 != null) {
            xy3Var2.f40908w = true;
        }
        ev4Var.mo3177I();
        xy3 xy3Var3 = ev4Var.mo3185e().f42526l0;
        if (xy3Var3 != null) {
            xy3Var3.f40908w = boolValueOf != null ? boolValueOf.booleanValue() : false;
        }
        Integer num = (Integer) ue4Var.f35560i.get(abstractC0685sf);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f43950H.m6783h(iIntValue, abstractC0685sf);
        return iIntValue;
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: q */
    public final int mo29q(int i) {
        dz3 dz3VarM10251t = this.f43945C.f14787C.m10251t();
        s15 s15VarM2704q = dz3VarM10251t.m2704q();
        te4 te4Var = (te4) dz3VarM10251t.f6937j;
        return s15VarM2704q.mo1675a((im5) te4Var.f33828N.f13142e, te4Var.m10243l(), i);
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: s */
    public final l36 mo30s(long j) {
        m6527j0(j);
        im5 im5Var = this.f43945C;
        kf5 kf5VarM10203A = im5Var.f14787C.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            ev4 ev4Var = ((te4) objArr[i2]).f33829O.f40199q;
            ev4Var.getClass();
            ev4Var.f8459r = re4.f30361k;
        }
        te4 te4Var = im5Var.f14787C;
        m13145b1(te4Var.f33819E.mo590e(this, te4Var.m10243l(), j));
        return this;
    }
}
