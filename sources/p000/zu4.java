package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zu4 extends xu4 implements o15 {

    /* JADX INFO: renamed from: C */
    public final im5 f43945C;

    /* JADX INFO: renamed from: E */
    public LinkedHashMap f43947E;

    /* JADX INFO: renamed from: G */
    public t15 f43949G;

    /* JADX INFO: renamed from: H */
    public final le5 f43950H;

    /* JADX INFO: renamed from: D */
    public long f43946D = 0;

    /* JADX INFO: renamed from: F */
    public final av4 f43948F = new av4(this);

    public zu4(im5 im5Var) {
        this.f43945C = im5Var;
        le5 le5Var = ap5.f1442a;
        this.f43950H = new le5();
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: A0 */
    public final boolean mo5147A0() {
        return this.f43949G != null;
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: B0 */
    public final te4 mo5149B0() {
        return this.f43945C.f14787C;
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: C0 */
    public final t15 mo5151C0() {
        t15 t15Var = this.f43949G;
        if (t15Var != null) {
            return t15Var;
        }
        throw ov6.m8177e("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: D0 */
    public final xu4 mo5153D0() {
        im5 im5Var = this.f43945C.f14789E;
        if (im5Var != null) {
            return im5Var.mo5173h1();
        }
        return null;
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: E0 */
    public final long mo5155E0() {
        return this.f43946D;
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: R0 */
    public final void mo5163R0() {
        mo3183c0(this.f43946D, 0.0f, null);
    }

    /* JADX INFO: renamed from: U0 */
    public void mo12349U0() {
        mo5151C0().mo279d();
    }

    /* JADX INFO: renamed from: V0 */
    public final void m13143V0(long j) {
        if (!p04.m8246b(this.f43946D, j)) {
            this.f43946D = j;
            im5 im5Var = this.f43945C;
            ev4 ev4Var = im5Var.f14787C.f33829O.f40199q;
            if (ev4Var != null) {
                ev4Var.m3191v0();
            }
            xu4.m12318J0(im5Var);
        }
        if (this.f40908w) {
            return;
        }
        m12324v0(mo5151C0());
    }

    /* JADX INFO: renamed from: W0 */
    public final long m13144W0(zu4 zu4Var, boolean z) {
        long jM8248d = 0;
        while (!this.equals(zu4Var)) {
            if (!this.f40905t || !z) {
                jM8248d = p04.m8248d(jM8248d, this.f43946D);
            }
            im5 im5Var = this.f43945C.f14789E;
            im5Var.getClass();
            this = im5Var.mo5173h1();
            this.getClass();
        }
        return jM8248d;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f43945C.mo184b();
    }

    /* JADX INFO: renamed from: b1 */
    public final void m13145b1(t15 t15Var) {
        LinkedHashMap linkedHashMap;
        if (t15Var != null) {
            m6526i0((((long) t15Var.mo277b()) << 32) | (((long) t15Var.mo276a()) & 4294967295L));
        } else {
            m6526i0(0L);
        }
        if (!z14.m12812k(this.f43949G, t15Var) && t15Var != null && ((((linkedHashMap = this.f43947E) != null && !linkedHashMap.isEmpty()) || !t15Var.mo278c().isEmpty()) && !z14.m12812k(t15Var.mo278c(), this.f43947E))) {
            ev4 ev4Var = this.f43945C.f14787C.f33829O.f40199q;
            ev4Var.getClass();
            ev4Var.f8444A.m10695f();
            LinkedHashMap linkedHashMap2 = this.f43947E;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.f43947E = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(t15Var.mo278c());
        }
        this.f43949G = t15Var;
    }

    @Override // p000.l36
    /* JADX INFO: renamed from: c0 */
    public final void mo3183c0(long j, float f, y73 y73Var) {
        m13143V0(j);
        if (this.f40907v) {
            return;
        }
        mo12349U0();
    }

    @Override // p000.t14
    public final ce4 getLayoutDirection() {
        return this.f43945C.f14787C.f33822H;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f43945C.mo188k0();
    }

    @Override // p000.xu4, p000.t14
    /* JADX INFO: renamed from: o0 */
    public final boolean mo1151o0() {
        return true;
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: w0 */
    public final xu4 mo5188w0() {
        im5 im5Var = this.f43945C.f14788D;
        if (im5Var != null) {
            return im5Var.mo5173h1();
        }
        return null;
    }

    @Override // p000.xu4
    /* JADX INFO: renamed from: x0 */
    public final be4 mo5190x0() {
        return this.f43948F;
    }

    @Override // p000.l36, p000.o15
    /* JADX INFO: renamed from: y */
    public final Object mo31y() {
        return this.f43945C.mo31y();
    }
}
