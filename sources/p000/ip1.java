package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ip1 implements n31 {

    /* JADX INFO: renamed from: b */
    public final n31 f14991b;

    /* JADX INFO: renamed from: c */
    public final t01 f14992c = new t01();

    /* JADX INFO: renamed from: d */
    public long f14993d;

    /* JADX INFO: renamed from: e */
    public long f14994e;

    public ip1(n31 n31Var) {
        this.f14991b = n31Var;
    }

    @Override // p000.n31
    /* JADX INFO: renamed from: a */
    public final void mo1156a(Throwable th) {
        this.f14991b.mo1156a(th);
    }

    @Override // p000.n31
    /* JADX INFO: renamed from: b */
    public final Throwable mo1157b() {
        return this.f14991b.mo1157b();
    }

    /* JADX INFO: renamed from: c */
    public final void m5235c() {
        m5236d();
        this.f14993d += this.f14992c.m9980t(this.f14991b.mo1158f());
    }

    /* JADX INFO: renamed from: d */
    public final void m5236d() {
        long j = this.f14994e;
        long j2 = this.f14993d;
        long j3 = this.f14992c.f33168k;
        this.f14994e = (j2 - j3) + j;
        this.f14993d = j3;
    }

    @Override // p000.n31
    /* JADX INFO: renamed from: f */
    public final t01 mo1158f() {
        m5235c();
        return this.f14992c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.n31
    /* JADX INFO: renamed from: g */
    public final Object mo1159g(int i, nn1 nn1Var) {
        hp1 hp1Var;
        if (nn1Var instanceof hp1) {
            hp1Var = (hp1) nn1Var;
            int i2 = hp1Var.f13152n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hp1Var.f13152n = i2 - Integer.MIN_VALUE;
            } else {
                hp1Var = new hp1(this, nn1Var);
            }
        } else {
            hp1Var = new hp1(this, nn1Var);
        }
        Object objMo1159g = hp1Var.f13150l;
        int i3 = hp1Var.f13152n;
        if (i3 == 0) {
            yy4.m12769w(objMo1159g);
            m5235c();
            if (this.f14992c.f33168k >= i) {
                return Boolean.TRUE;
            }
            hp1Var.f13152n = 1;
            objMo1159g = this.f14991b.mo1159g(i, hp1Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo1159g == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i3 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objMo1159g);
        }
        if (!((Boolean) objMo1159g).booleanValue()) {
            return Boolean.FALSE;
        }
        m5235c();
        return Boolean.TRUE;
    }

    @Override // p000.n31
    /* JADX INFO: renamed from: h */
    public final boolean mo1160h() {
        return this.f14992c.mo287r() && this.f14991b.mo1160h();
    }
}
