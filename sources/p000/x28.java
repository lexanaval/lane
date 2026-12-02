package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x28 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39645i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0255gt f39646j;

    public /* synthetic */ x28(C0255gt c0255gt, byte b) {
        this.f39645i = b;
        this.f39646j = c0255gt;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f39645i;
        dc9 dc9Var = dc9.f5870a;
        C0255gt c0255gt = this.f39646j;
        switch (b) {
            case 0:
                nq5 nq5Var = (nq5) c0255gt.f11763j.getValue();
                long j = nq5Var.f24231a;
                return nq5Var;
            case 1:
                c0255gt.f11767n = false;
                return dc9Var;
            default:
                c0255gt.f11767n = false;
                return dc9Var;
        }
    }
}
