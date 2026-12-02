package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k36 implements e42 {

    /* JADX INFO: renamed from: i */
    public boolean f17233i;

    /* JADX INFO: renamed from: i */
    public static void m5997i(k36 k36Var, l36 l36Var, long j) {
        k36Var.m6006e(l36Var);
        l36Var.mo3183c0(p04.m8248d(j, l36Var.f19047m), 0.0f, null);
    }

    /* JADX INFO: renamed from: j */
    public static void m5998j(k36 k36Var, l36 l36Var, int i, int i2) {
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (k36Var.mo6004c() == ce4.f4130i || k36Var.mo6005d() == 0) {
            k36Var.m6006e(l36Var);
            l36Var.mo3183c0(p04.m8248d(j, l36Var.f19047m), 0.0f, null);
        } else {
            int iMo6005d = (k36Var.mo6005d() - l36Var.f19043i) - ((int) (j >> 32));
            k36Var.m6006e(l36Var);
            l36Var.mo3183c0(p04.m8248d((((long) iMo6005d) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), l36Var.f19047m), 0.0f, null);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m5999k(k36 k36Var, l36 l36Var, int i, int i2, y73 y73Var, int i3) {
        if ((i3 & 8) != 0) {
            y73Var = m36.f20784a;
        }
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (k36Var.mo6004c() == ce4.f4130i || k36Var.mo6005d() == 0) {
            k36Var.m6006e(l36Var);
            l36Var.mo3183c0(p04.m8248d(j, l36Var.f19047m), 0.0f, y73Var);
        } else {
            k36Var.m6006e(l36Var);
            l36Var.mo3183c0(p04.m8248d((((long) ((k36Var.mo6005d() - l36Var.f19043i) - ((int) (j >> 32)))) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), l36Var.f19047m), 0.0f, y73Var);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m6000l(k36 k36Var, l36 l36Var, long j) {
        xs5 xs5Var = m36.f20784a;
        if (k36Var.mo6004c() == ce4.f4130i || k36Var.mo6005d() == 0) {
            k36Var.m6006e(l36Var);
            l36Var.mo3183c0(p04.m8248d(j, l36Var.f19047m), 0.0f, xs5Var);
        } else {
            int iMo6005d = (k36Var.mo6005d() - l36Var.f19043i) - ((int) (j >> 32));
            k36Var.m6006e(l36Var);
            l36Var.mo3183c0(p04.m8248d((((long) iMo6005d) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), l36Var.f19047m), 0.0f, xs5Var);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m6001n(k36 k36Var, l36 l36Var, int i, int i2, y73 y73Var, int i3) {
        if ((i3 & 8) != 0) {
            y73Var = m36.f20784a;
        }
        k36Var.m6006e(l36Var);
        l36Var.mo3183c0(p04.m8248d((((long) i) << 32) | (((long) i2) & 4294967295L), l36Var.f19047m), 0.0f, y73Var);
    }

    /* JADX INFO: renamed from: q */
    public static void m6002q(k36 k36Var, l36 l36Var, long j) {
        xs5 xs5Var = m36.f20784a;
        k36Var.m6006e(l36Var);
        l36Var.mo3183c0(p04.m8248d(j, l36Var.f19047m), 0.0f, xs5Var);
    }

    /* JADX INFO: renamed from: a */
    public float mo6003a(lk3 lk3Var) {
        return Float.NaN;
    }

    /* JADX INFO: renamed from: c */
    public abstract ce4 mo6004c();

    /* JADX INFO: renamed from: d */
    public abstract int mo6005d();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final void m6006e(l36 l36Var) {
        if (l36Var instanceof nc5) {
            ((nc5) l36Var).mo3175D(this.f17233i);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m6007f(l36 l36Var, int i, int i2, float f) {
        m6006e(l36Var);
        l36Var.mo3183c0(p04.m8248d((((long) i) << 32) | (((long) i2) & 4294967295L), l36Var.f19047m), f, null);
    }
}
