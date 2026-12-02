package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class py2 {

    /* JADX INFO: renamed from: a */
    public final int f28125a;

    /* JADX INFO: renamed from: b */
    public final int f28126b;

    /* JADX INFO: renamed from: c */
    public long f28127c;

    /* JADX INFO: renamed from: d */
    public Object f28128d;

    public py2(int i, int i2) {
        this.f28125a = i;
        this.f28126b = i2;
        this.f28128d = m8579c(this.f28127c);
    }

    /* JADX INFO: renamed from: a */
    public final dz0 m8577a(oy2 oy2Var, boolean z, int i, int i2, int i3, int i4) {
        if (!oy2Var.f26484b) {
            return null;
        }
        ((ty2) this.f28128d).getClass();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final oy2 m8578b(boolean z, int i, long j, j04 j04Var, int i2, int i3, int i4, boolean z2, boolean z3) {
        long j2 = this.f28127c;
        ty2 ty2Var = (ty2) this.f28128d;
        int i5 = i3 + i4;
        if (j04Var == null) {
            return new oy2(true, true);
        }
        long j3 = j04Var.f15460a;
        ty2Var.getClass();
        if (i2 >= Integer.MAX_VALUE || ((int) (j & 4294967295L)) - ((int) (j3 & 4294967295L)) < 0) {
            return new oy2(true, true);
        }
        if (i == 0 || (i < Integer.MAX_VALUE && ((int) (j >> 32)) - ((int) (j3 >> 32)) >= 0)) {
            return new oy2(false, false);
        }
        return z2 ? new oy2(true, true) : new oy2(true, m8578b(z, 0, j04.m5391a(nl1.m7603h(j2), (((int) (j & 4294967295L)) - this.f28126b) - i4), new j04(j04.m5391a(((int) (j3 >> 32)) - this.f28125a, (int) (j3 & 4294967295L))), i2 + 1, i5, 0, true, false).f26484b);
    }

    /* JADX INFO: renamed from: c */
    public final oo9 m8579c(long j) {
        long j2 = j * 104729;
        long j3 = j2 + (((long) this.f28125a) * 73939) + ((long) this.f28126b);
        qq9 qq9Var = new qq9((int) j3, (int) (j3 >> 32));
        return new oo9((qq9Var.mo1128b() * 0.135f) + 0.118f, (qq9Var.mo1128b() * 0.045f) + 0.88f, (qq9Var.mo1128b() * 0.06f) + 0.1f, (qq9Var.mo1128b() * 0.016f) + 0.025f, qq9Var.mo1128b() * 6.2831855f, (qq9Var.mo1128b() * 0.35f) + 1.05f, (qq9Var.mo1128b() * 750.0f) + 4700.0f);
    }

    public py2(ty2 ty2Var, long j, int i, int i2) {
        this.f28128d = ty2Var;
        this.f28127c = j;
        this.f28125a = i;
        this.f28126b = i2;
    }
}
