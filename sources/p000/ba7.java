package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ba7 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f2388m;

    /* JADX INFO: renamed from: n */
    public boolean f2389n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ String f2390o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ String f2391p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ zt0 f2392q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ba7(zt0 zt0Var, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f2388m = b;
        this.f2392q = zt0Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f2388m;
        dc9 dc9Var = dc9.f5870a;
        zt0 zt0Var = this.f2392q;
        String str = (String) obj;
        String str2 = (String) obj2;
        nn1 nn1Var = (nn1) obj3;
        switch (b) {
            case 0:
                ba7 ba7Var = new ba7(zt0Var, nn1Var, (byte) 0);
                ba7Var.f2390o = str;
                ba7Var.f2391p = str2;
                return ba7Var.mo7w(dc9Var);
            default:
                ba7 ba7Var2 = new ba7(zt0Var, nn1Var, (byte) 1);
                ba7Var2.f2390o = str;
                ba7Var2.f2391p = str2;
                return ba7Var2.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f2388m;
        zt0 zt0Var = this.f2392q;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str = this.f2390o;
                String str2 = this.f2391p;
                boolean z = this.f2389n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f2390o = null;
                this.f2391p = null;
                this.f2389n = true;
                Object objM13122f = zt0.m13122f(zt0Var, str2, str, this, 2);
                return objM13122f == ap1Var ? ap1Var : objM13122f;
            default:
                String str3 = this.f2390o;
                String str4 = this.f2391p;
                boolean z2 = this.f2389n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f2390o = null;
                this.f2391p = null;
                this.f2389n = true;
                Object objM13139s = zt0Var.m13139s(new it0(zt0Var, str3, str4, null), this);
                return objM13139s == ap1Var ? ap1Var : objM13139s;
        }
    }
}
