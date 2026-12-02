package p000;

/* JADX INFO: renamed from: rs */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0661rs extends qa4 implements w73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f31065j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f31066k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0661rs(Object obj, byte b) {
        super(0);
        this.f31065j = b;
        this.f31066k = obj;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f31065j;
        Object obj = this.f31066k;
        switch (b) {
            case 0:
                ((ef5) obj).setValue(Boolean.FALSE);
                return dc9.f5870a;
            default:
                b89 b89Var = (b89) obj;
                Object objMo5295h1 = b89Var.f2274a.mo5295h1();
                ep2 ep2Var = ep2.f8161k;
                return Boolean.valueOf(objMo5295h1 == ep2Var && b89Var.f2277d.getValue() == ep2Var);
        }
    }
}
