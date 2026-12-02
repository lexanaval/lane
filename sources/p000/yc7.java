package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yc7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f41689m;

    /* JADX INFO: renamed from: n */
    public boolean f41690n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ad7 f41691o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yc7(ad7 ad7Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f41689m = b;
        this.f41691o = ad7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f41689m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((yc7) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((yc7) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return ap1Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f41689m;
        ad7 ad7Var = this.f41691o;
        switch (b) {
            case 0:
                return new yc7(ad7Var, nn1Var, (byte) 0);
            default:
                return new yc7(ad7Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f41689m;
        ad7 ad7Var = this.f41691o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f41690n;
                if (z) {
                    if (z) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = ad7Var.f579b;
                xc7 xc7Var = new xc7(ad7Var, (byte) 0);
                this.f41690n = true;
                se7Var.mo418a(xc7Var, this);
                return ap1Var;
            default:
                boolean z2 = this.f41690n;
                if (z2) {
                    if (z2) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var2 = (se7) ad7Var.f581d.f15463k;
                xc7 xc7Var2 = new xc7(ad7Var, (byte) 1);
                this.f41690n = true;
                se7Var2.f32186i.mo418a(xc7Var2, this);
                return ap1Var;
        }
    }
}
