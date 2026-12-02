package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g18 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f10354m;

    /* JADX INFO: renamed from: n */
    public boolean f10355n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ j18 f10356o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g18(j18 j18Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f10354m = b;
        this.f10356o = j18Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f10354m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((g18) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                ((g18) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1.f1423i;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f10354m;
        j18 j18Var = this.f10356o;
        switch (b) {
            case 0:
                return new g18(j18Var, nn1Var, (byte) 0);
            default:
                return new g18(j18Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f10354m;
        j18 j18Var = this.f10356o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f10355n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f10355n = true;
                    if (j18Var.m5471t(this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            default:
                boolean z2 = this.f10355n;
                if (z2) {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                yy4.m12769w(obj);
                mg8 mg8Var = j18Var.f15538d;
                C0177ep c0177ep = new C0177ep(j18Var, null, (byte) 21);
                mg8Var.getClass();
                this.f10355n = true;
                if (jo7.m5810q(mg8Var, c0177ep, this) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3619r("SharedFlow never completes, this call should never return.");
                return null;
        }
    }
}
