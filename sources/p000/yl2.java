package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yl2 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42020i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ kz2 f42021j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ qe8 f42022k;

    public /* synthetic */ yl2(kz2 kz2Var, qe8 qe8Var, byte b) {
        this.f42020i = b;
        this.f42021j = kz2Var;
        this.f42022k = qe8Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f42020i;
        dc9 dc9Var = dc9.f5870a;
        qe8 qe8Var = this.f42022k;
        kz2 kz2Var = this.f42021j;
        switch (b) {
            case 0:
                kz2.m6429a(kz2Var);
                if (qe8Var != null) {
                    ((u32) qe8Var).m10600a();
                }
                break;
            case 1:
                ((mz2) kz2Var).m7372c(8, true, true);
                if (qe8Var != null) {
                    ((u32) qe8Var).m10600a();
                }
                break;
            case 2:
                kz2.m6429a(kz2Var);
                if (qe8Var != null) {
                    ((u32) qe8Var).m10600a();
                }
                break;
            default:
                ((mz2) kz2Var).m7372c(8, true, true);
                if (qe8Var != null) {
                    ((u32) qe8Var).m10600a();
                }
                break;
        }
        return dc9Var;
    }
}
