package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xf9 extends zo8 implements o83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f40254m;

    /* JADX INFO: renamed from: n */
    public boolean f40255n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ dg7 f40256o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ String f40257p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ String f40258q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ig9 f40259r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xf9(ig9 ig9Var, nn1 nn1Var, byte b) {
        super(4, nn1Var);
        this.f40254m = b;
        this.f40259r = ig9Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f40254m;
        dc9 dc9Var = dc9.f5870a;
        ig9 ig9Var = this.f40259r;
        dg7 dg7Var = (dg7) obj;
        String str = (String) obj2;
        String str2 = (String) obj3;
        nn1 nn1Var = (nn1) obj4;
        switch (b) {
            case 0:
                xf9 xf9Var = new xf9(ig9Var, nn1Var, (byte) 0);
                xf9Var.f40256o = dg7Var;
                xf9Var.f40257p = str;
                xf9Var.f40258q = str2;
                return xf9Var.mo7w(dc9Var);
            default:
                xf9 xf9Var2 = new xf9(ig9Var, nn1Var, (byte) 1);
                xf9Var2.f40256o = dg7Var;
                xf9Var2.f40257p = str;
                xf9Var2.f40258q = str2;
                return xf9Var2.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str;
        byte b = this.f40254m;
        int i = 2;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                dg7 dg7Var = this.f40256o;
                String str2 = this.f40257p;
                String str3 = this.f40258q;
                boolean z = this.f40255n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ig9 ig9Var = this.f40259r;
                nn1 nn1Var = null;
                zs0 zs0Var = new zs0((Object) dg7Var, (Object) ig9Var, str2, nn1Var, (byte) 19);
                C0768uo c0768uo = new C0768uo(i, nn1Var, (byte) 16);
                this.f40256o = null;
                this.f40257p = null;
                this.f40258q = null;
                this.f40255n = true;
                Object objM5079c = ig9Var.m5079c(str3, zs0Var, null, c0768uo, this);
                return objM5079c == ap1Var ? ap1Var : objM5079c;
            default:
                dg7 dg7Var2 = this.f40256o;
                String str4 = this.f40257p;
                String str5 = this.f40258q;
                boolean z2 = this.f40255n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                int iOrdinal = dg7Var2.ordinal();
                if (iOrdinal == 0) {
                    str = "track";
                } else {
                    if (iOrdinal != 1) {
                        fr2.m3615n();
                        return null;
                    }
                    str = "artist";
                }
                String str6 = str;
                ig9 ig9Var2 = this.f40259r;
                yf9 yf9Var = new yf9(ig9Var2, str6, str4, null, (byte) 0);
                y19 y19Var = new y19(2, null, (byte) 3);
                this.f40256o = null;
                this.f40257p = null;
                this.f40258q = null;
                this.f40255n = true;
                Object objM5079c2 = ig9Var2.m5079c(str5, yf9Var, null, y19Var, this);
                return objM5079c2 == ap1Var ? ap1Var : objM5079c2;
        }
    }
}
