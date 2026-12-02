package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ye4 implements wm8, u15 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ bf4 f41741i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ gf4 f41742j;

    public ye4(gf4 gf4Var) {
        this.f41742j = gf4Var;
        this.f41741i = gf4Var.f11015p;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    @Override // p000.wm8
    /* JADX INFO: renamed from: C */
    public final List mo1150C(m83 m83Var, Object obj) {
        te4 te4Var;
        ze4 ze4Var;
        gf4 gf4Var = this.f41742j;
        te4 te4Var2 = gf4Var.f11008i;
        xe5 xe5Var = gf4Var.f11014o;
        te4 te4Var3 = (te4) xe5Var.m12116g(obj);
        if (te4Var3 != null && ((kf5) ((ne5) te4Var2.m10246o()).f23723j).m6255i(te4Var3) < gf4Var.f11011l) {
            return te4Var3.m10244m();
        }
        xe5 xe5Var2 = gf4Var.f11019t;
        xe5 xe5Var3 = gf4Var.f11017r;
        kf5 kf5Var = gf4Var.f11020u;
        if (kf5Var.f17778k < gf4Var.f11012m) {
            sy3.m9964a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        te4 te4Var4 = (te4) xe5Var.m12116g(obj);
        int i = kf5Var.f17778k;
        int i2 = gf4Var.f11012m;
        if (i == i2) {
            kf5Var.m6248b(obj);
        } else {
            Object[] objArr = kf5Var.f17776i;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        gf4Var.f11012m++;
        if (xe5Var3.m12111b(obj)) {
            te4Var = (te4) xe5Var3.m12116g(obj);
            if (te4Var != null) {
                ze4Var = (ze4) gf4Var.f11013n.m12116g(te4Var);
            } else {
                ze4Var = null;
            }
            if (ze4Var != null && ze4Var.f43228d) {
                gf4Var.m4083m(te4Var, obj, false, m83Var);
            }
            if ((ze4Var != null ? ze4Var.f43230f : null) != null) {
                gf4Var.m4074a(ze4Var, true);
            }
        } else if (te4Var4 == null) {
            gf4Var.m4081k(obj, m83Var, false);
            xe5Var2.m12122m(obj, gf4Var.m4075e(obj));
        } else {
            gf4Var.m4080j(((kf5) ((ne5) te4Var2.m10246o()).f23723j).m6255i(te4Var4), ((kf5) ((ne5) te4Var2.m10246o()).f23723j).f17778k);
            gf4Var.f11022w++;
            xe5Var.m12120k(obj);
            xe5Var3.m12122m(obj, te4Var4);
            xe5Var2.m12122m(obj, gf4Var.m4075e(obj));
            if (te4Var2.m10213K()) {
                gf4Var.m4078h();
            }
            te4Var = (te4) xe5Var3.m12116g(obj);
            if (te4Var != null) {
                ze4Var = (ze4) gf4Var.f11013n.m12116g(te4Var);
            } else {
                ze4Var = null;
            }
            if (ze4Var != null) {
                gf4Var.m4083m(te4Var, obj, false, m83Var);
            }
            if ((ze4Var != null ? ze4Var.f43230f : null) != null) {
                gf4Var.m4074a(ze4Var, true);
            }
        }
        te4 te4Var5 = (te4) xe5Var3.m12116g(obj);
        if (te4Var5 == null) {
            return wn2.f38991i;
        }
        List listM9127m0 = te4Var5.f33829O.f40198p.m9127m0();
        ne5 ne5Var = (ne5) listM9127m0;
        int i3 = ((kf5) ne5Var.f23723j).f17778k;
        for (int i4 = 0; i4 < i3; i4++) {
            ((r15) ne5Var.get(i4)).f29751n.f40184b = true;
        }
        return listM9127m0;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: G */
    public final float mo848G(long j) {
        return this.f41741i.mo848G(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: H0 */
    public final int mo849H0(float f) {
        return this.f41741i.mo849H0(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: P0 */
    public final long mo850P0(long j) {
        return this.f41741i.mo850P0(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: S0 */
    public final float mo851S0(long j) {
        return this.f41741i.mo851S0(j);
    }

    @Override // p000.u15
    /* JADX INFO: renamed from: T */
    public final t15 mo7507T(int i, int i2, Map map, y73 y73Var) {
        return this.f41741i.mo1152s0(i, i2, map, null, y73Var);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: U */
    public final long mo852U(float f) {
        return this.f41741i.mo852U(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f41741i.f2582j;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b0 */
    public final float mo854b0(int i) {
        return this.f41741i.mo854b0(i);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: e0 */
    public final float mo858e0(float f) {
        return f / this.f41741i.mo184b();
    }

    @Override // p000.t14
    public final ce4 getLayoutDirection() {
        return this.f41741i.f2581i;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f41741i.f2583k;
    }

    @Override // p000.t14
    /* JADX INFO: renamed from: o0 */
    public final boolean mo1151o0() {
        return this.f41741i.mo1151o0();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: r0 */
    public final float mo859r0(float f) {
        return this.f41741i.mo184b() * f;
    }

    @Override // p000.u15
    /* JADX INFO: renamed from: s0 */
    public final t15 mo1152s0(int i, int i2, Map map, m41 m41Var, y73 y73Var) {
        return this.f41741i.mo1152s0(i, i2, map, m41Var, y73Var);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: v */
    public final long mo860v(float f) {
        return this.f41741i.mo860v(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: w */
    public final long mo861w(long j) {
        return this.f41741i.mo861w(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: z0 */
    public final int mo862z0(long j) {
        return this.f41741i.mo862z0(j);
    }
}
