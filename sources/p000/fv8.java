package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fv8 implements rc5 {

    /* JADX INFO: renamed from: i */
    public final my6 f10123i;

    /* JADX INFO: renamed from: j */
    public int f10124j = -1;

    /* JADX INFO: renamed from: k */
    public long f10125k = 9205357640488583168L;

    /* JADX INFO: renamed from: l */
    public boolean f10126l = true;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ pv8 f10127m;

    public fv8(pv8 pv8Var, my6 my6Var) {
        this.f10127m = pv8Var;
        this.f10123i = my6Var;
    }

    @Override // p000.rc5
    /* JADX INFO: renamed from: a */
    public final boolean mo3698a(long j) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final long m3699b(long j, px7 px7Var, sw8 sw8Var, boolean z) {
        int length = sw8Var.f32982a.f31251a.f32825j.length();
        int iM10815d = this.f10124j;
        pv8 pv8Var = this.f10127m;
        if (iM10815d < 0 || iM10815d > length) {
            iM10815d = pv8Var.f27966b.m10815d(this.f10125k, false);
        }
        int i = iM10815d;
        long jM8537B = pv8Var.m8537B(pv8Var.f27965a.m8327d(), i, pv8Var.f27966b.m10815d(j, false), false, px7Var, false, z, null);
        if (this.f10124j == -1 && !dx8.m2611d(jM8537B)) {
            this.f10124j = (int) (jM8537B >> 32);
        }
        if (dx8.m2615h(jM8537B)) {
            jM8537B = qr4.m8900c((int) (4294967295L & jM8537B), (int) (jM8537B >> 32));
        }
        pv8Var.f27965a.m8331j(jM8537B);
        pv8Var.m8559x(px8.f28113k);
        return jM8537B;
    }

    @Override // p000.rc5
    /* JADX INFO: renamed from: c */
    public final boolean mo3700c(long j, px7 px7Var, int i) {
        pv8 pv8Var = this.f10127m;
        sw8 sw8VarM10814c = pv8Var.f27966b.m10814c();
        if (!pv8Var.f27973i || sw8VarM10814c == null || pv8Var.f27965a.m8327d().f37527k.length() == 0) {
            return false;
        }
        this.f10126l = i >= 2;
        pv8Var.f27982r.setValue(ev8.f8474k);
        this.f10123i.mo240b();
        pv8Var.f27987w = -1;
        this.f10124j = -1;
        this.f10125k = j;
        this.f10124j = (int) (m3699b(j, px7Var, sw8VarM10814c, true) >> 32);
        return true;
    }

    @Override // p000.rc5
    /* JADX INFO: renamed from: d */
    public final boolean mo3701d(long j, px7 px7Var) {
        pv8 pv8Var = this.f10127m;
        uw8 uw8Var = pv8Var.f27966b;
        p79 p79Var = pv8Var.f27965a;
        sw8 sw8VarM10814c = uw8Var.m10814c();
        if (!pv8Var.f27973i || sw8VarM10814c == null || p79Var.m8327d().f37527k.length() == 0) {
            return false;
        }
        if (dx8.m2610c(p79Var.m8327d().f37528l, m3699b(j, px7Var, sw8VarM10814c, false))) {
            return true;
        }
        this.f10126l = false;
        return true;
    }

    @Override // p000.rc5
    /* JADX INFO: renamed from: e */
    public final void mo3702e() {
        ev8 ev8Var = ev8.f8472i;
        pv8 pv8Var = this.f10127m;
        pv8Var.f27982r.setValue(ev8Var);
        if (this.f10126l) {
            pv8Var.m8553r();
        }
    }

    @Override // p000.rc5
    /* JADX INFO: renamed from: f */
    public final boolean mo3703f(long j) {
        pv8 pv8Var = this.f10127m;
        sw8 sw8VarM10814c = pv8Var.f27966b.m10814c();
        if (!pv8Var.f27973i || sw8VarM10814c == null || pv8Var.f27965a.m8327d().f37527k.length() == 0) {
            return false;
        }
        this.f10126l = false;
        this.f10123i.mo240b();
        m3699b(j, fv7.f10094Y, sw8VarM10814c, false);
        return true;
    }
}
