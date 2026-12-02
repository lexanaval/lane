package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pw3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f28008m;

    /* JADX INFO: renamed from: n */
    public boolean f28009n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ qw3 f28010o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ gl5 f28011p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ nw3 f28012q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f28013r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f28014s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pw3(qw3 qw3Var, gl5 gl5Var, nw3 nw3Var, long j, long j2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f28008m = b;
        this.f28010o = qw3Var;
        this.f28011p = gl5Var;
        this.f28012q = nw3Var;
        this.f28013r = j;
        this.f28014s = j2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28008m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((pw3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f28008m) {
            case 0:
                return new pw3(this.f28010o, this.f28011p, this.f28012q, this.f28013r, this.f28014s, nn1Var, (byte) 0);
            default:
                return new pw3(this.f28010o, this.f28011p, this.f28012q, this.f28013r, this.f28014s, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objMo5o;
        Object objMo5o2;
        byte b = this.f28008m;
        ap1 ap1Var = ap1.f1423i;
        gl5 gl5Var = this.f28011p;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean z = this.f28009n;
                qw3 qw3Var = this.f28010o;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        objMo5o = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                C0868xd c0868xd = (C0868xd) qw3Var.f29453n;
                String str = gl5Var.f11451e.f19409a;
                this.f28009n = true;
                objMo5o = c0868xd.mo5o(str, this);
                if (objMo5o == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objMo5o;
                if (qw3Var.m8973b(gl5Var.f11448b, this.f28012q, this.f28013r, this.f28014s)) {
                    qw3Var.f29449j = null;
                    if (qq7Var instanceof pq7) {
                        sa3 sa3Var = new sa3((df9) ((pq7) qq7Var).f27693a, gl5Var, (byte) 14);
                        mg8 mg8Var = qw3Var.f29441b;
                        mw3 mw3Var = ((rw3) mg8Var.getValue()).f31240a;
                        if (mw3Var != null) {
                            mg8Var.m7181m(null, new rw3((mw3) sa3Var.mo37c(mw3Var)));
                        }
                    } else {
                        if (!(qq7Var instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        if (a25.m71y((uk5) ((nq7) qq7Var).f24238a)) {
                            qw3Var.m8977f();
                        } else {
                            mg8 mg8Var2 = qw3Var.f29441b;
                            mw3 mw3Var2 = ((rw3) mg8Var2.getValue()).f31240a;
                            if (mw3Var2 != null) {
                                mg8Var2.m7181m(null, new rw3(mw3.m7342a(mw3Var2, lw3.f20481m, jd4.m5641b(mc4.f21919v1, new Object[0]), 15)));
                            }
                        }
                    }
                }
                return dc9Var;
            default:
                boolean z2 = this.f28009n;
                qw3 qw3Var2 = this.f28010o;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        objMo5o2 = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                uw3 uw3Var = (uw3) qw3Var2.f29454o;
                String str2 = gl5Var.f11451e.f19409a;
                this.f28009n = true;
                objMo5o2 = uw3Var.mo5o(str2, this);
                if (objMo5o2 == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var2 = (qq7) objMo5o2;
                if (this.f28010o.m8973b(gl5Var.f11448b, this.f28012q, this.f28013r, this.f28014s)) {
                    qw3Var2.f29451l = null;
                    mg8 mg8Var3 = qw3Var2.f29441b;
                    if (qq7Var2 instanceof pq7) {
                        mw3 mw3Var3 = ((rw3) mg8Var3.getValue()).f31240a;
                        if (mw3Var3 != null) {
                            mg8Var3.m7181m(null, new rw3(mw3.m7342a(mw3Var3, lw3.f20480l, null, 15)));
                        }
                        qw3Var2.m8984m(gl5Var.f11448b, this.f28012q, this.f28013r);
                    } else {
                        if (!(qq7Var2 instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var2).f24238a;
                        if (a25.m71y((uk5) interfaceC0518ny)) {
                            qw3Var2.m8977f();
                        } else {
                            mw3 mw3Var4 = ((rw3) mg8Var3.getValue()).f31240a;
                            if (mw3Var4 != null) {
                                mg8Var3.m7181m(null, new rw3(mw3.m7342a(mw3Var4, lw3.f20478j, z14.m12812k(interfaceC0518ny, qk5.f28926i) ? jd4.m5641b(mc4.f21272E8, new Object[0]) : jd4.m5641b(mc4.f21610b2, new Object[0]), 15)));
                            }
                        }
                    }
                    qw3Var2.f29450k = Math.max(qw3Var2.f29450k, 2500L);
                    qw3Var2.m8988q();
                }
                return dc9Var;
        }
    }
}
