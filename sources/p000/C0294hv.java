package p000;

/* JADX INFO: renamed from: hv */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0294hv extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f13363m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f13364n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f13365o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0552ov f13366p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0294hv(long j, C0552ov c0552ov, nn1 nn1Var) {
        super(2, nn1Var);
        this.f13365o = j;
        this.f13366p = c0552ov;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f13363m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((C0294hv) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f13363m;
        C0552ov c0552ov = this.f13366p;
        long j = this.f13365o;
        switch (b) {
            case 0:
                return new C0294hv(c0552ov, j, nn1Var);
            default:
                return new C0294hv(j, c0552ov, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f13363m;
        C0552ov c0552ov = this.f13366p;
        long j = this.f13365o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f13364n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                mg8 mg8Var = c0552ov.f26320r;
                C0418l8 c0418l8 = new C0418l8(j, null, (byte) 1);
                this.f13364n = true;
                Object objM6768u = ld0.m6768u(mg8Var, c0418l8, this);
                return objM6768u == ap1Var ? ap1Var : objM6768u;
            default:
                boolean z2 = this.f13364n;
                if (!z2) {
                    yy4.m12769w(obj);
                    long jLongValue = j - ((Number) c0552ov.f26305c.mo240b()).longValue();
                    if (jLongValue < 0) {
                        jLongValue = 0;
                    }
                    this.f13364n = true;
                    if (C0860x5.m11865s(jLongValue, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0294hv(C0552ov c0552ov, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f13366p = c0552ov;
        this.f13365o = j;
    }
}
