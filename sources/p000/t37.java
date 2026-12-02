package p000;

import java.io.PrintStream;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t37 extends iv0 {

    /* JADX INFO: renamed from: j */
    public final PrintStream f33309j;

    public t37() {
        yj4 yj4Var = yj4.f41963i;
        this.f15247i = yj4Var;
        this.f33309j = yj4Var.compareTo(yj4.f41965k) >= 0 ? System.err : System.out;
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: Z0 */
    public final void mo4613Z0(yj4 yj4Var, String str) {
        this.f33309j.println("[" + yj4Var + "] [Koin] " + str);
    }
}
