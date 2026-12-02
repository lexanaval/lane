package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nf1 implements nn1 {

    /* JADX INFO: renamed from: j */
    public static final nf1 f23742j = new nf1((byte) 0);

    /* JADX INFO: renamed from: k */
    public static final nf1 f23743k = new nf1((byte) 1);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23744i;

    public /* synthetic */ nf1(byte b) {
        this.f23744i = b;
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: k */
    public final void mo913k(Object obj) {
        switch (this.f23744i) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            case 1:
            default:
                return;
        }
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: q */
    public final qo1 mo914q() {
        byte b = this.f23744i;
        tn2 tn2Var = tn2.f34412i;
        switch (b) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            case 1:
            default:
                return tn2Var;
        }
    }

    public final String toString() {
        switch (this.f23744i) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m7492b(Object obj) {
    }

    /* JADX INFO: renamed from: c */
    private final void m7493c(Object obj) {
    }
}
