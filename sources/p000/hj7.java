package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hj7 {

    /* JADX INFO: renamed from: a */
    public hj1 f12917a;

    /* JADX INFO: renamed from: b */
    public int f12918b;

    /* JADX INFO: renamed from: c */
    public e93 f12919c;

    /* JADX INFO: renamed from: d */
    public m83 f12920d;

    /* JADX INFO: renamed from: e */
    public int f12921e;

    /* JADX INFO: renamed from: f */
    public le5 f12922f;

    /* JADX INFO: renamed from: g */
    public xe5 f12923g;

    public hj7(hj1 hj1Var) {
        this.f12917a = hj1Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4574a() {
        if (this.f12917a != null) {
            e93 e93Var = this.f12919c;
            if (e93Var != null ? e93Var.m2867a() : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final o24 m4575b(Object obj) {
        o24 o24VarM4559s;
        hj1 hj1Var = this.f12917a;
        return (hj1Var == null || (o24VarM4559s = hj1Var.m4559s(this, obj)) == null) ? o24.f24728i : o24VarM4559s;
    }

    /* JADX INFO: renamed from: c */
    public final void m4576c() {
        hj1 hj1Var = this.f12917a;
        if (hj1Var != null) {
            hj1Var.f12887w = true;
            hj1Var.f12869B.m5735a();
        }
        this.f12917a = null;
        this.f12922f = null;
        this.f12923g = null;
        this.f12920d = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m4577d(boolean z) {
        int i = this.f12918b;
        this.f12918b = z ? i | 32 : i & (-33);
    }

    /* JADX INFO: renamed from: e */
    public final void m4578e(m83 m83Var) {
        this.f12920d = m83Var;
    }
}
