package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zg3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f43342m;

    /* JADX INFO: renamed from: n */
    public boolean f43343n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f43344o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ fh3 f43345p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f43346q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zg3(fh3 fh3Var, String str, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f43342m = b;
        this.f43345p = fh3Var;
        this.f43346q = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f43342m;
        dc9 dc9Var = dc9.f5870a;
        String str = (String) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((zg3) mo6u(nn1Var, str)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f43342m;
        String str = this.f43346q;
        fh3 fh3Var = this.f43345p;
        switch (b) {
            case 0:
                zg3 zg3Var = new zg3(fh3Var, str, nn1Var, (byte) 0);
                zg3Var.f43344o = obj;
                return zg3Var;
            default:
                zg3 zg3Var2 = new zg3(fh3Var, str, nn1Var, (byte) 1);
                zg3Var2.f43344o = obj;
                return zg3Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f43342m;
        fh3 fh3Var = this.f43345p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str = (String) this.f43344o;
                boolean z = this.f43343n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = fh3Var.f9424a;
                this.f43344o = null;
                this.f43343n = true;
                Object objM10431k0 = tx9.m10431k0(tx9Var, null, str, this.f43346q, this, 2);
                return objM10431k0 == ap1Var ? ap1Var : objM10431k0;
            default:
                String str2 = (String) this.f43344o;
                boolean z2 = this.f43343n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var2 = fh3Var.f9424a;
                this.f43344o = null;
                this.f43343n = true;
                Object objM10431k1 = tx9.m10431k0(tx9Var2, this.f43346q, str2, null, this, 8);
                return objM10431k1 == ap1Var ? ap1Var : objM10431k1;
        }
    }
}
