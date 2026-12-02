package p000;

/* JADX INFO: renamed from: lv */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0441lv extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f20408m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ long f20409n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0774uu f20410o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0441lv(C0774uu c0774uu, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f20408m = b;
        this.f20410o = c0774uu;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f20408m;
        dc9 dc9Var = dc9.f5870a;
        long jLongValue = ((Number) obj).longValue();
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((C0441lv) mo6u(nn1Var, Long.valueOf(jLongValue))).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f20408m;
        C0774uu c0774uu = this.f20410o;
        switch (b) {
            case 0:
                C0441lv c0441lv = new C0441lv(c0774uu, nn1Var, (byte) 0);
                c0441lv.f20409n = ((Number) obj).longValue();
                return c0441lv;
            default:
                C0441lv c0441lv2 = new C0441lv(c0774uu, nn1Var, (byte) 1);
                c0441lv2.f20409n = ((Number) obj).longValue();
                return c0441lv2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f20408m;
        C0774uu c0774uu = this.f20410o;
        long j = this.f20409n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                return Boolean.valueOf(j != c0774uu.f36131b);
            default:
                yy4.m12769w(obj);
                return Boolean.valueOf(j != c0774uu.f36131b);
        }
    }
}
