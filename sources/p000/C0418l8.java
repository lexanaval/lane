package p000;

/* JADX INFO: renamed from: l8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0418l8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f19282m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ long f19283n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f19284o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0418l8(long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f19282m = b;
        this.f19284o = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f19282m;
        dc9 dc9Var = dc9.f5870a;
        long jLongValue = ((Number) obj).longValue();
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((C0418l8) mo6u(nn1Var, Long.valueOf(jLongValue))).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f19282m;
        long j = this.f19284o;
        switch (b) {
            case 0:
                C0418l8 c0418l8 = new C0418l8(j, nn1Var, (byte) 0);
                c0418l8.f19283n = ((Number) obj).longValue();
                return c0418l8;
            case 1:
                C0418l8 c0418l9 = new C0418l8(j, nn1Var, (byte) 1);
                c0418l9.f19283n = ((Number) obj).longValue();
                return c0418l9;
            default:
                C0418l8 c0418l10 = new C0418l8(j, nn1Var, (byte) 2);
                c0418l10.f19283n = ((Number) obj).longValue();
                return c0418l10;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f19282m;
        long j = this.f19284o;
        long j2 = this.f19283n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                return Boolean.valueOf(j2 != j);
            case 1:
                yy4.m12769w(obj);
                return Boolean.valueOf(j2 != j);
            default:
                yy4.m12769w(obj);
                return Boolean.valueOf(j2 == j);
        }
    }
}
