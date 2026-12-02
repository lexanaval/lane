package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dd2 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f5885m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dd2(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f5885m = b;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f5885m;
        dc9 dc9Var = dc9.f5870a;
        int i = 3;
        switch (b) {
            case 0:
                long j = ((nq5) obj2).f24231a;
                new dd2(i, (nn1) obj3, (byte) 0).mo7w(dc9Var);
                break;
            case 1:
                ((Number) obj2).floatValue();
                new dd2(i, (nn1) obj3, (byte) 1).mo7w(dc9Var);
                break;
            default:
                long j2 = ((nq5) obj2).f24231a;
                new dd2(i, (nn1) obj3, (byte) 2).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f5885m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                break;
            case 1:
                yy4.m12769w(obj);
                break;
            default:
                yy4.m12769w(obj);
                break;
        }
        return dc9Var;
    }
}
