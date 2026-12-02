package p000;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g39 extends gk9 implements q19 {

    /* JADX INFO: renamed from: b */
    public final c39 f10452b;

    /* JADX INFO: renamed from: c */
    public final mg8 f10453c;

    public g39(t29 t29Var, id0 id0Var, ig9 ig9Var, r69 r69Var, l57 l57Var) {
        c39 c39Var = new c39(r00.m9066R(this), t29Var, new C0887xw(ig9Var, null, (byte) 11), new k77(id0Var, (byte) 10), new k77(id0Var, (byte) 11), new f39(r69Var, null), new es8(l57Var, (byte) 7), new gz4(l57Var, null, (byte) 1));
        this.f10452b = c39Var;
        this.f10453c = c39Var.f3658j;
        e65.m2776G(r00.m9066R(this), null, null, new m98(id0Var, this, null, (byte) 10), 3);
        e65.m2776G(r00.m9066R(this), null, null, new m98(l57Var, this, null, (byte) 11), 3);
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: a */
    public final void mo1500a() {
        this.f10452b.mo1500a();
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: b */
    public final void mo1501b(String str) {
        this.f10452b.mo1501b(str);
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: c */
    public final void mo1502c() {
        this.f10452b.mo1502c();
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: d */
    public final void mo1503d(yd1 yd1Var) {
        this.f10452b.mo1503d(yd1Var);
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: e */
    public final void mo1504e() {
        this.f10452b.mo1504e();
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: f */
    public final void mo1505f() {
        this.f10452b.mo1505f();
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: g */
    public final void mo1506g() {
        this.f10452b.mo1506g();
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: h */
    public final void mo1507h() {
        this.f10452b.mo1507h();
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: i */
    public final void mo1508i() {
        this.f10452b.mo1508i();
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: j */
    public final void mo1509j() {
        this.f10452b.mo1509j();
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: k */
    public final void mo1510k() {
        this.f10452b.mo1510k();
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: l */
    public final void mo1511l() {
        this.f10452b.mo1511l();
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: m */
    public final void mo1512m() {
        this.f10452b.mo1512m();
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: n */
    public final boolean mo1513n(String str, String str2, long j, long j2) {
        str.getClass();
        return this.f10452b.mo1513n(str, str2, j, j2);
    }

    @Override // p000.q19
    /* JADX INFO: renamed from: o */
    public final void mo1514o() {
        this.f10452b.mo1514o();
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        c39 c39Var = this.f10452b;
        c39Var.m1540r();
        c39Var.f3665q = false;
        c39Var.f3666r = null;
        c39Var.f3667s = false;
        c39Var.f3668t = false;
        mg8 mg8Var = c39Var.f3658j;
        d39 d39VarM1542t = c39Var.m1542t(null);
        mg8Var.getClass();
        mg8Var.m7181m(null, d39VarM1542t);
    }

    /* JADX INFO: renamed from: t */
    public final void m3920t(b45 b45Var) {
        String lowerCase;
        c39 c39Var = this.f10452b;
        c39Var.getClass();
        byte[] bArr = b45Var.f2059a;
        if (c39Var.m1538p()) {
            if (C0823w5.m11384u(b45Var)) {
                lowerCase = "image/gif";
            } else {
                lowerCase = nl8.m7639L0(nl8.m7634G0(b45Var.f2060b, ';')).toString().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            if (bArr.length == 0 || bArr.length > 5242880 || !r00.m9108q0(new String[]{"image/jpeg", "image/png", "image/gif"}).contains(lowerCase)) {
                c39Var.m1531M(jd4.m5641b(mc4.f21384M0, new Object[0]));
            } else {
                c39Var.m1536R(new b45(Arrays.copyOf(bArr, bArr.length), lowerCase));
            }
        }
    }
}
