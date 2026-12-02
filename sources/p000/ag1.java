package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ag1 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f725i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ kg1 f726j;

    public /* synthetic */ ag1(kg1 kg1Var, byte b) {
        this.f725i = b;
        this.f726j = kg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f725i;
        kg1 kg1Var = this.f726j;
        switch (b) {
            case 0:
                kg1.m6260i(kg1Var);
                break;
            default:
                kg1Var.invalidateOptionsMenu();
                break;
        }
    }
}
