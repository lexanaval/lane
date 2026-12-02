package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sf4 extends ld0 {

    /* JADX INFO: renamed from: W */
    public static final m84 f32200W = new m84((byte) 21);

    /* JADX INFO: renamed from: T */
    public final ig4 f32201T = new ig4(this);

    /* JADX INFO: renamed from: U */
    public final C0950zl f32202U = new C0950zl();

    /* JADX INFO: renamed from: V */
    public boolean f32203V;

    public sf4(y73 y73Var) {
        y73Var.mo37c(this);
    }

    /* JADX INFO: renamed from: R */
    public static void m9780R(sf4 sf4Var, String str, y73 y73Var, bh1 bh1Var, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        sf4Var.f32202U.m12991a(1, new pf4(str != null ? new qf4(str, (byte) 0) : null, new rf4(y73Var), new q24((byte) 24), new bh1(-291643851, true, new C0803vm(bh1Var, (byte) 4))));
        sf4Var.f32203V = true;
    }

    @Override // p000.ld0
    /* JADX INFO: renamed from: A */
    public final C0950zl mo6772A() {
        return this.f32202U;
    }

    /* JADX INFO: renamed from: S */
    public final void m9781S(int i, y73 y73Var, y73 y73Var2, bh1 bh1Var) {
        this.f32202U.m12991a(i, new pf4(y73Var, f32200W, y73Var2, bh1Var));
    }
}
