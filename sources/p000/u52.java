package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u52 {

    /* JADX INFO: renamed from: a */
    public final db1 f35111a;

    /* JADX INFO: renamed from: b */
    public final w52 f35112b;

    /* JADX INFO: renamed from: c */
    public final C0308i8 f35113c;

    /* JADX INFO: renamed from: d */
    public final w52 f35114d;

    /* JADX INFO: renamed from: e */
    public final C0850ww f35115e;

    /* JADX INFO: renamed from: f */
    public final C0850ww f35116f;

    /* JADX INFO: renamed from: g */
    public t52 f35117g = m10611e();

    /* JADX INFO: renamed from: h */
    public boolean f35118h;

    /* JADX INFO: renamed from: i */
    public boolean f35119i;

    /* JADX INFO: renamed from: j */
    public long f35120j;

    /* JADX INFO: renamed from: k */
    public xf8 f35121k;

    /* JADX INFO: renamed from: l */
    public final mg8 f35122l;

    /* JADX INFO: renamed from: m */
    public final se7 f35123m;

    public u52(db1 db1Var, w52 w52Var, C0308i8 c0308i8, w52 w52Var2, C0850ww c0850ww, C0850ww c0850ww2) {
        this.f35111a = db1Var;
        this.f35112b = w52Var;
        this.f35113c = c0308i8;
        this.f35114d = w52Var2;
        this.f35115e = c0850ww;
        this.f35116f = c0850ww2;
        mg8 mg8VarM51e = a25.m51e(new v52(this.f35117g.f33390b, 255));
        this.f35122l = mg8VarM51e;
        this.f35123m = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10607a(t52 t52Var, long j) {
        if (!this.f35119i && this.f35118h && this.f35120j == j) {
            if (z14.m12812k(t52Var, m10611e())) {
                return true;
            }
            m10613g();
            if (this.f35118h) {
                m10614h();
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10608b() {
        if (!this.f35119i && this.f35118h) {
            if (!z14.m12812k(this.f35117g, m10611e())) {
                m10613g();
                if (this.f35118h) {
                    m10614h();
                    return false;
                }
            } else if (this.f35117g.f33389a != null) {
                mg8 mg8Var = this.f35122l;
                if (((v52) mg8Var.getValue()).f36605a != null && !((v52) mg8Var.getValue()).m10955c()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m10609c() {
        this.f35120j++;
        xf8 xf8Var = this.f35121k;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f35121k = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m10610d() {
        v52 v52Var = new v52(((Number) this.f35116f.mo240b()).longValue(), 245);
        mg8 mg8Var = this.f35122l;
        mg8Var.getClass();
        mg8Var.m7181m(null, v52Var);
    }

    /* JADX INFO: renamed from: e */
    public final t52 m10611e() {
        return new t52(((Number) this.f35116f.mo240b()).longValue(), this.f35115e.f39354j.m5004m());
    }

    /* JADX INFO: renamed from: f */
    public final void m10612f(qq7 qq7Var) {
        boolean z = qq7Var instanceof pq7;
        mg8 mg8Var = this.f35122l;
        if (!z) {
            if (!(qq7Var instanceof nq7)) {
                fr2.m3615n();
                return;
            }
            InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
            if (z14.m12812k(interfaceC0518ny, sk5.f32500i)) {
                m10610d();
                return;
            } else {
                mg8Var.m7181m(null, v52.m10953a((v52) mg8Var.getValue(), null, false, false, (uk5) interfaceC0518ny, null, null, false, null, 497));
                return;
            }
        }
        v52 v52Var = (v52) mg8Var.getValue();
        od0 od0Var = (od0) ((pq7) qq7Var).f27693a;
        List list = od0Var.f25231c;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(((n52) obj).f23252a)) {
                arrayList.add(obj);
            }
        }
        mg8Var.m7181m(null, v52.m10953a(v52Var, od0.m7984a(od0Var, arrayList), false, false, null, null, null, false, null, 496));
    }

    /* JADX INFO: renamed from: g */
    public final void m10613g() {
        t52 t52VarM10611e = m10611e();
        if (z14.m12812k(this.f35117g, t52VarM10611e)) {
            return;
        }
        m10609c();
        this.f35117g = t52VarM10611e;
        v52 v52Var = new v52(t52VarM10611e.f33390b, 253);
        mg8 mg8Var = this.f35122l;
        mg8Var.getClass();
        mg8Var.m7181m(null, v52Var);
    }

    /* JADX INFO: renamed from: h */
    public final void m10614h() {
        if (this.f35119i || !this.f35118h) {
            return;
        }
        m10613g();
        String str = this.f35117g.f33389a;
        mg8 mg8Var = this.f35122l;
        if (str == null) {
            v52 v52Var = new v52(this.f35117g.f33390b, 245);
            mg8Var.getClass();
            mg8Var.m7181m(null, v52Var);
            return;
        }
        xf8 xf8Var = this.f35121k;
        if (xf8Var == null || !xf8Var.mo892g()) {
            t52 t52Var = this.f35117g;
            long j = this.f35120j + 1;
            this.f35120j = j;
            mg8Var.m7181m(null, v52.m10953a((v52) mg8Var.getValue(), null, ((v52) mg8Var.getValue()).f36605a == null, ((v52) mg8Var.getValue()).f36605a != null, null, null, null, false, null, 353));
            xf8 xf8VarM2776G = e65.m2776G(this.f35111a, null, cp1.f4895j, new C0082c5(this, t52Var, j, (nn1) null, (byte) 5), 1);
            this.f35121k = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }
}
