package p000;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m92 implements Executor {

    /* JADX INFO: renamed from: i */
    public final so1 f21061i;

    public m92(so1 so1Var) {
        this.f21061i = so1Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) throws i92 {
        so1 so1Var = this.f21061i;
        tn2 tn2Var = tn2.f34412i;
        if (jo7.m5790M(so1Var, tn2Var)) {
            jo7.m5789L(so1Var, tn2Var, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f21061i.toString();
    }
}
