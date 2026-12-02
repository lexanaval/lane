package p000;

/* JADX INFO: renamed from: k8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0381k8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f17400m;

    /* JADX INFO: renamed from: n */
    public boolean f17401n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0715t8 f17402o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0381k8(C0715t8 c0715t8, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f17400m = b;
        this.f17402o = c0715t8;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17400m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((C0381k8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f17400m;
        C0715t8 c0715t8 = this.f17402o;
        switch (b) {
            case 0:
                return new C0381k8(c0715t8, nn1Var, (byte) 0);
            default:
                return new C0381k8(c0715t8, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f17400m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        C0715t8 c0715t8 = this.f17402o;
        switch (b) {
            case 0:
                boolean z = this.f17401n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                m83 m83Var = c0715t8.f33504e;
                Long l = new Long(2000L);
                this.f17401n = true;
                return m83Var.mo5o(l, this) == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z2 = this.f17401n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ck7 ck7VarM7217e = ml1.m7217e(obj);
                ov1 ov1Var = new ov1(new ex2[]{c0715t8.f33501b, c0715t8.f33517r, c0715t8.f33506g}, new C0678s8(4, null), (byte) 5);
                C0594q c0594q = new C0594q(ck7VarM7217e, c0715t8, null, (byte) 4);
                this.f17401n = true;
                return jo7.m5810q(ov1Var, c0594q, this) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
