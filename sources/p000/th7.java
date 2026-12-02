package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class th7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f33961m;

    /* JADX INFO: renamed from: n */
    public boolean f33962n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f33963o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ xh7 f33964p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ th7(xh7 xh7Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f33961m = b;
        this.f33964p = xh7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f33961m;
        dc9 dc9Var = dc9.f5870a;
        String str = (String) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((th7) mo6u(nn1Var, str)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f33961m;
        xh7 xh7Var = this.f33964p;
        switch (b) {
            case 0:
                th7 th7Var = new th7(xh7Var, nn1Var, (byte) 0);
                th7Var.f33963o = obj;
                return th7Var;
            default:
                th7 th7Var2 = new th7(xh7Var, nn1Var, (byte) 1);
                th7Var2.f33963o = obj;
                return th7Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f33961m;
        xh7 xh7Var = this.f33964p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str = (String) this.f33963o;
                boolean z = this.f33962n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = xh7Var.f40312a;
                this.f33963o = null;
                this.f33962n = true;
                Object objM10454H0 = tx9Var.m10454H0(100, this, str);
                return objM10454H0 == ap1Var ? ap1Var : objM10454H0;
            default:
                String str2 = (String) this.f33963o;
                boolean z2 = this.f33962n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var2 = xh7Var.f40312a;
                this.f33963o = null;
                this.f33962n = true;
                Object objM10457I0 = tx9Var2.m10457I0(str2, this);
                return objM10457I0 == ap1Var ? ap1Var : objM10457I0;
        }
    }
}
