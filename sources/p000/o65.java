package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o65 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24877i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ h75 f24878j;

    public /* synthetic */ o65(h75 h75Var, byte b) {
        this.f24877i = b;
        this.f24878j = h75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f24877i;
        h75 h75Var = this.f24878j;
        switch (b) {
            case 0:
                h75Var.m4406M(new o65(h75Var, (byte) 1));
                break;
            default:
                h75Var.m4409P();
                break;
        }
    }
}
