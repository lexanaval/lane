package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oz3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26522i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ pz3 f26523j;

    public /* synthetic */ oz3(pz3 pz3Var, byte b) {
        this.f26522i = b;
        this.f26523j = pz3Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f26522i;
        pz3 pz3Var = this.f26523j;
        m89 m89Var = (m89) obj;
        switch (b) {
            case 0:
                m89Var.getClass();
                pz3 pz3Var2 = (pz3) m89Var;
                fm9 fm9Var = pz3Var.f28147x;
                if (!z14.m12812k(pz3Var2.f28146w, fm9Var)) {
                    pz3Var2.f28146w = fm9Var;
                    pz3Var2.mo8582o1();
                }
                return l89.f19406j;
            default:
                m89Var.getClass();
                pz3Var.f28146w = ((pz3) m89Var).f28147x;
                return Boolean.FALSE;
        }
    }
}
