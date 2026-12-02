package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iz4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f15410m;

    /* JADX INFO: renamed from: n */
    public boolean f15411n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ t17 f15412o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ rn5 f15413p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iz4(t17 t17Var, rn5 rn5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f15410m = b;
        this.f15412o = t17Var;
        this.f15413p = rn5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f15410m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((iz4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1.f1423i;
            default:
                return ((iz4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f15410m;
        rn5 rn5Var = this.f15413p;
        t17 t17Var = this.f15412o;
        switch (b) {
            case 0:
                return new iz4(t17Var, rn5Var, nn1Var, (byte) 0);
            default:
                return new iz4(t17Var, rn5Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f15410m;
        rn5 rn5Var = this.f15413p;
        t17 t17Var = this.f15412o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f15411n;
                if (z) {
                    if (z) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                qe7 qe7Var = t17Var.f33239l;
                hz4 hz4Var = new hz4(rn5Var, (byte) 0);
                this.f15411n = true;
                qe7Var.f28695i.mo418a(hz4Var, this);
                return ap1Var;
            default:
                boolean z2 = this.f15411n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9.f5870a;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = t17Var.f33243p;
                hz4 hz4Var2 = new hz4(rn5Var, (byte) 1);
                this.f15411n = true;
                se7Var.mo418a(new s10(new ak7(), hz4Var2, (byte) 3), this);
                return ap1Var;
        }
    }
}
