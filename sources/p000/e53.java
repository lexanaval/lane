package p000;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e53 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final t17 f7132b;

    /* JADX INFO: renamed from: c */
    public final ul5 f7133c;

    /* JADX INFO: renamed from: d */
    public final kg8 f7134d;

    /* JADX INFO: renamed from: e */
    public final se7 f7135e;

    /* JADX INFO: renamed from: f */
    public final se7 f7136f;

    /* JADX INFO: renamed from: g */
    public final se7 f7137g;

    /* JADX INFO: renamed from: h */
    public final se7 f7138h;

    /* JADX INFO: renamed from: j */
    public boolean f7140j;

    /* JADX INFO: renamed from: m */
    public xf8 f7143m;

    /* JADX INFO: renamed from: n */
    public xf8 f7144n;

    /* JADX INFO: renamed from: i */
    public final String f7139i = "friends:" + f95.m3330B();

    /* JADX INFO: renamed from: k */
    public List f7141k = wn2.f38991i;

    /* JADX INFO: renamed from: l */
    public Set f7142l = i15.m4855y(1);

    public e53(t17 t17Var, ul5 ul5Var, kg8 kg8Var) {
        this.f7132b = t17Var;
        this.f7133c = ul5Var;
        this.f7134d = kg8Var;
        this.f7135e = t17Var.f33235h;
        this.f7136f = t17Var.f33233f;
        this.f7137g = ul5Var.f35857h;
        this.f7138h = ul5Var.f35859j;
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        t17 t17Var = this.f7132b;
        String str = this.f7139i;
        t17Var.m10015n(str, null);
        t17Var.f33245r.remove(str);
        t17Var.m10012k();
    }

    /* JADX INFO: renamed from: t */
    public final void m2768t(boolean z) {
        if (this.f7140j == z) {
            return;
        }
        this.f7140j = z;
        String str = this.f7139i;
        t17 t17Var = this.f7132b;
        nn1 nn1Var = null;
        if (z) {
            t17Var.m10014m(str, this.f7141k, this.f7142l);
            xf8 xf8Var = this.f7143m;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            this.f7143m = e65.m2776G(r00.m9066R(this), null, null, new C0092cf(nn1Var, this, nn1Var, (byte) 9), 3);
            this.f7144n = e65.m2776G(r00.m9066R(this), null, null, new C0045b4(this, nn1Var, (byte) 19), 3);
            return;
        }
        xf8 xf8Var2 = this.f7144n;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        this.f7144n = null;
        xf8 xf8Var3 = this.f7143m;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        this.f7143m = null;
        t17Var.m10015n(str, null);
        t17Var.f33245r.remove(str);
        t17Var.m10012k();
    }
}
