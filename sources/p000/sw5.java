package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sw5 implements jh4 {

    /* JADX INFO: renamed from: a */
    public final l12 f32975a;

    /* JADX INFO: renamed from: b */
    public final rw5 f32976b;

    /* JADX INFO: renamed from: c */
    public final C0950zl f32977c;

    public sw5(l12 l12Var, rw5 rw5Var, C0950zl c0950zl) {
        this.f32975a = l12Var;
        this.f32976b = rw5Var;
        this.f32977c = c0950zl;
    }

    @Override // p000.jh4
    /* JADX INFO: renamed from: a */
    public final int mo5698a() {
        return this.f32976b.f31245T.f43516j;
    }

    @Override // p000.jh4
    /* JADX INFO: renamed from: b */
    public final Object mo5699b(int i) {
        Object objM12996g = this.f32977c.m12996g(i);
        return objM12996g == null ? this.f32976b.m6773D(i) : objM12996g;
    }

    @Override // p000.jh4
    /* JADX INFO: renamed from: d */
    public final void mo5701d(int i, Object obj, k93 k93Var, int i2) {
        k93Var.m6067d0(-1201380429);
        int i3 = (k93Var.m6066d(i) ? 4 : 2) | i2 | (k93Var.m6074h(obj) ? 32 : 16) | (k93Var.m6070f(this) ? 256 : 128);
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            C0860x5.m11853f(obj, i, this.f32975a.f6862z, e72.m2831y(1142237095, new nk2((Object) this, i, (byte) 5), k93Var), k93Var, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(this, i, obj, i2, (byte) 16);
        }
    }

    @Override // p000.jh4
    /* JADX INFO: renamed from: e */
    public final int mo5702e(Object obj) {
        return this.f32977c.m12995f(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sw5)) {
            return false;
        }
        return z14.m12812k(this.f32976b, ((sw5) obj).f32976b);
    }

    public final int hashCode() {
        return this.f32976b.hashCode();
    }
}
