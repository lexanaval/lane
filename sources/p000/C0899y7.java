package p000;

/* JADX INFO: renamed from: y7 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0899y7 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f41437m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ long f41438n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0899y7(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f41437m = b;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f41437m;
        dc9 dc9Var = dc9.f5870a;
        int i = 3;
        Number number = (Number) obj2;
        switch (b) {
            case 0:
                long jLongValue = number.longValue();
                C0899y7 c0899y7 = new C0899y7(i, (nn1) obj3, (byte) 0);
                c0899y7.f41438n = jLongValue;
                return c0899y7.mo7w(dc9Var);
            default:
                long jLongValue2 = number.longValue();
                C0899y7 c0899y8 = new C0899y7(i, (nn1) obj3, (byte) 1);
                c0899y8.f41438n = jLongValue2;
                return c0899y8.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        switch (this.f41437m) {
            case 0:
                long j = this.f41438n;
                yy4.m12769w(obj);
                return new Long(j);
            default:
                long j2 = this.f41438n;
                yy4.m12769w(obj);
                return new Long(j2);
        }
    }
}
