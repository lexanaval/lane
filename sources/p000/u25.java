package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u25 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35011i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ r35 f35012j;

    public /* synthetic */ u25(r35 r35Var, byte b) {
        this.f35011i = b;
        this.f35012j = r35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f35011i;
        r35 r35Var = this.f35012j;
        switch (b) {
            case 0:
                de6 de6Var = r35Var.f29890G;
                if (de6Var != null) {
                    r35Var.m9182x(de6Var, be6.f2556c);
                }
                break;
            default:
                r35Var.f29894c.f146d.clear();
                break;
        }
    }
}
