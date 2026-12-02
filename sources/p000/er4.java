package p000;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class er4 {

    /* JADX INFO: renamed from: a */
    public final db1 f8265a;

    /* JADX INFO: renamed from: b */
    public final C0056bf f8266b;

    /* JADX INFO: renamed from: c */
    public final gr4 f8267c;

    /* JADX INFO: renamed from: d */
    public final gr4 f8268d;

    /* JADX INFO: renamed from: e */
    public final mg8 f8269e;

    /* JADX INFO: renamed from: f */
    public final se7 f8270f;

    /* JADX INFO: renamed from: g */
    public dr4 f8271g;

    /* JADX INFO: renamed from: h */
    public boolean f8272h;

    /* JADX INFO: renamed from: i */
    public boolean f8273i;

    /* JADX INFO: renamed from: j */
    public xf8 f8274j;

    /* JADX INFO: renamed from: k */
    public long f8275k;

    /* JADX INFO: renamed from: l */
    public boolean f8276l;

    /* JADX INFO: renamed from: m */
    public final LinkedHashSet f8277m;

    /* JADX INFO: renamed from: n */
    public int f8278n;

    public er4(db1 db1Var, C0056bf c0056bf, gr4 gr4Var, gr4 gr4Var2) {
        this.f8265a = db1Var;
        this.f8266b = c0056bf;
        this.f8267c = gr4Var;
        this.f8268d = gr4Var2;
        mg8 mg8VarM51e = a25.m51e(new fr4(null, false, null, null, ((Number) gr4Var2.mo240b()).longValue(), 255));
        this.f8269e = mg8VarM51e;
        this.f8270f = ni0.m7572t(mg8VarM51e);
        this.f8277m = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3152a(dr4 dr4Var, long j) {
        if (!this.f8273i && this.f8272h && this.f8275k == j && z14.m12812k(this.f8271g, dr4Var)) {
            if (z14.m12812k(m3154c(), dr4Var) && z14.m12812k(this.f8271g, dr4Var)) {
                return true;
            }
            m3157f();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m3153b() {
        this.f8275k++;
        this.f8276l = false;
        xf8 xf8Var = this.f8274j;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f8274j = null;
    }

    /* JADX INFO: renamed from: c */
    public final dr4 m3154c() {
        String str = (String) this.f8267c.mo240b();
        if (str != null) {
            return new dr4(((Number) this.f8268d.mo240b()).longValue(), str);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m3155d(uk5 uk5Var) {
        m3153b();
        this.f8271g = null;
        this.f8277m.clear();
        this.f8278n = 0;
        this.f8269e.m7181m(null, new fr4(null, false, null, uk5Var, ((Number) this.f8268d.mo240b()).longValue(), 191));
    }

    /* JADX INFO: renamed from: e */
    public final void m3156e() {
        dr4 dr4Var;
        if (this.f8273i || !this.f8272h || (dr4Var = this.f8271g) == null) {
            return;
        }
        if (!z14.m12812k(m3154c(), dr4Var) || !z14.m12812k(this.f8271g, dr4Var)) {
            m3157f();
            return;
        }
        mg8 mg8Var = this.f8269e;
        fr4 fr4Var = (fr4) mg8Var.getValue();
        String str = fr4Var.f9851f;
        if (str == null || !fr4Var.f9850e || fr4Var.f9847b || fr4Var.f9848c || fr4Var.f9849d || fr4Var.f9852g != null || fr4Var.f9853h != null || this.f8277m.contains(str)) {
            return;
        }
        long j = this.f8275k + 1;
        this.f8275k = j;
        while (true) {
            Object value = mg8Var.getValue();
            if (mg8Var.m7179k(value, fr4.m3620a((fr4) value, null, false, false, true, false, null, null, null, 0L, 375))) {
                xf8 xf8VarM2776G = e65.m2776G(this.f8265a, null, cp1.f4895j, new C0572pe((Object) this, (Object) str, (Object) dr4Var, j, (nn1) null, (byte) 7), 1);
                this.f8274j = xf8VarM2776G;
                xf8VarM2776G.start();
                return;
            }
            j = j;
            str = str;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3157f() {
        if (this.f8273i) {
            return;
        }
        if (z14.m12812k(m3154c(), this.f8271g) && ((fr4) this.f8269e.getValue()).f9854i == ((Number) this.f8268d.mo240b()).longValue()) {
            return;
        }
        m3155d(this.f8267c.mo240b() == null ? sk5.f32500i : null);
        if (!this.f8272h || m3154c() == null) {
            return;
        }
        m3158g(false);
    }

    /* JADX INFO: renamed from: g */
    public final void m3158g(boolean z) {
        mg8 mg8Var;
        Object value;
        fr4 fr4Var;
        if (this.f8273i || !this.f8272h) {
            return;
        }
        dr4 dr4VarM3154c = m3154c();
        if (dr4VarM3154c == null) {
            m3155d(sk5.f32500i);
            return;
        }
        if (!z14.m12812k(this.f8271g, dr4VarM3154c)) {
            m3155d(null);
        }
        m3153b();
        this.f8271g = dr4VarM3154c;
        long j = this.f8275k;
        do {
            mg8Var = this.f8269e;
            value = mg8Var.getValue();
            fr4Var = (fr4) value;
        } while (!mg8Var.m7179k(value, fr4.m3620a(fr4Var, null, fr4Var.f9846a.isEmpty(), !fr4Var.f9846a.isEmpty(), false, false, null, null, z ? fr4Var.f9853h : null, dr4VarM3154c.f6563b, 49)));
        xf8 xf8VarM2776G = e65.m2776G(this.f8265a, null, cp1.f4895j, new t60(this, z, dr4VarM3154c, j, (nn1) null), 1);
        this.f8274j = xf8VarM2776G;
        xf8VarM2776G.start();
    }
}
