package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xc4 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f40100m;

    /* JADX INFO: renamed from: n */
    public boolean f40101n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ad4 f40102o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f40103p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xc4(ad4 ad4Var, String str, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f40100m = b;
        this.f40102o = ad4Var;
        this.f40103p = str;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f40100m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((xc4) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f40100m;
        String str = this.f40103p;
        ad4 ad4Var = this.f40102o;
        switch (b) {
            case 0:
                return new xc4(ad4Var, str, nn1Var, (byte) 0);
            case 1:
                return new xc4(ad4Var, str, nn1Var, (byte) 1);
            default:
                return new xc4(ad4Var, str, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f40100m;
        String str = this.f40103p;
        ad4 ad4Var = this.f40102o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f40101n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = ad4Var.f564a;
                this.f40101n = true;
                Object objM10533k = tx9Var.m10533k(str, this);
                return objM10533k == ap1Var ? ap1Var : objM10533k;
            case 1:
                boolean z2 = this.f40101n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var2 = ad4Var.f564a;
                e17 e17Var = new e17(str);
                this.f40101n = true;
                Object objM10529i1 = tx9Var2.m10529i1(e17Var, this);
                return objM10529i1 == ap1Var ? ap1Var : objM10529i1;
            default:
                boolean z3 = this.f40101n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var3 = ad4Var.f564a;
                this.f40101n = true;
                Object objM10486S0 = tx9Var3.m10486S0(str, this);
                return objM10486S0 == ap1Var ? ap1Var : objM10486S0;
        }
    }
}
