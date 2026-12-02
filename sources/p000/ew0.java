package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ew0 implements yq5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f8483a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pv8 f8484b;

    public /* synthetic */ ew0(pv8 pv8Var, byte b) {
        this.f8483a = b;
        this.f8484b = pv8Var;
    }

    @Override // p000.yq5
    /* JADX INFO: renamed from: a */
    public final long mo3197a() {
        byte b = this.f8483a;
        pv8 pv8Var = this.f8484b;
        switch (b) {
            case 0:
                return pv8Var.m8545j(true).f32860b;
            case 1:
                return pv8Var.m8551p(true, true).f32860b;
            default:
                return pv8Var.m8551p(false, true).f32860b;
        }
    }
}
