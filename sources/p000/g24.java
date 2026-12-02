package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g24 implements u15, t14 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ t14 f10382i;

    /* JADX INFO: renamed from: j */
    public final ce4 f10383j;

    public g24(t14 t14Var, ce4 ce4Var) {
        this.f10382i = t14Var;
        this.f10383j = ce4Var;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: G */
    public final float mo848G(long j) {
        return this.f10382i.mo848G(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: H0 */
    public final int mo849H0(float f) {
        return this.f10382i.mo849H0(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: P0 */
    public final long mo850P0(long j) {
        return this.f10382i.mo850P0(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: S0 */
    public final float mo851S0(long j) {
        return this.f10382i.mo851S0(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: U */
    public final long mo852U(float f) {
        return this.f10382i.mo852U(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f10382i.mo184b();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b0 */
    public final float mo854b0(int i) {
        return this.f10382i.mo854b0(i);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: e0 */
    public final float mo858e0(float f) {
        return this.f10382i.mo858e0(f);
    }

    @Override // p000.t14
    public final ce4 getLayoutDirection() {
        return this.f10383j;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f10382i.mo188k0();
    }

    @Override // p000.t14
    /* JADX INFO: renamed from: o0 */
    public final boolean mo1151o0() {
        return this.f10382i.mo1151o0();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: r0 */
    public final float mo859r0(float f) {
        return this.f10382i.mo859r0(f);
    }

    @Override // p000.u15
    /* JADX INFO: renamed from: s0 */
    public final t15 mo1152s0(int i, int i2, Map map, m41 m41Var, y73 y73Var) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            sy3.m9965b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new f24(i, i2, map, m41Var);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: v */
    public final long mo860v(float f) {
        return this.f10382i.mo860v(f);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: w */
    public final long mo861w(long j) {
        return this.f10382i.mo861w(j);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: z0 */
    public final int mo862z0(long j) {
        return this.f10382i.mo862z0(j);
    }
}
