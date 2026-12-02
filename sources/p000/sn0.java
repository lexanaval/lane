package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sn0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f32576m;

    /* JADX INFO: renamed from: n */
    public boolean f32577n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f32578o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ zt0 f32579p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sn0(zt0 zt0Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f32576m = b;
        this.f32579p = zt0Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f32576m;
        dc9 dc9Var = dc9.f5870a;
        String str = (String) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((sn0) mo6u(nn1Var, str)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f32576m;
        zt0 zt0Var = this.f32579p;
        switch (b) {
            case 0:
                sn0 sn0Var = new sn0(zt0Var, nn1Var, (byte) 0);
                sn0Var.f32578o = obj;
                return sn0Var;
            case 1:
                sn0 sn0Var2 = new sn0(zt0Var, nn1Var, (byte) 1);
                sn0Var2.f32578o = obj;
                return sn0Var2;
            case 2:
                sn0 sn0Var3 = new sn0(zt0Var, nn1Var, (byte) 2);
                sn0Var3.f32578o = obj;
                return sn0Var3;
            case 3:
                sn0 sn0Var4 = new sn0(zt0Var, nn1Var, (byte) 3);
                sn0Var4.f32578o = obj;
                return sn0Var4;
            default:
                sn0 sn0Var5 = new sn0(zt0Var, nn1Var, (byte) 4);
                sn0Var5.f32578o = obj;
                return sn0Var5;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f32576m;
        zt0 zt0Var = this.f32579p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str = (String) this.f32578o;
                boolean z = this.f32577n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f32578o = null;
                this.f32577n = true;
                xk7 xk7Var = zt0.f43874x;
                Object objM13139s = zt0Var.m13139s(new xs0((byte) 1, zt0Var, null, str), this);
                return objM13139s == ap1Var ? ap1Var : objM13139s;
            case 1:
                String str2 = (String) this.f32578o;
                boolean z2 = this.f32577n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f32578o = null;
                this.f32577n = true;
                Object objM13124k = zt0.m13124k(this.f32579p, str2, null, null, this, 6);
                return objM13124k == ap1Var ? ap1Var : objM13124k;
            case 2:
                String str3 = (String) this.f32578o;
                boolean z3 = this.f32577n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f32578o = null;
                this.f32577n = true;
                xk7 xk7Var2 = zt0.f43874x;
                Object objM13139s2 = zt0Var.m13139s(new xs0((byte) 0, zt0Var, null, str3), this);
                return objM13139s2 == ap1Var ? ap1Var : objM13139s2;
            case 3:
                String str4 = (String) this.f32578o;
                boolean z4 = this.f32577n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zt0 zt0Var2 = this.f32579p;
                io5 io5Var = new io5(zt0Var2, null, (byte) 2);
                zh6 zh6Var = new zh6(2, zt0Var2, zt0.class, "drop", "drop(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 13);
                this.f32578o = null;
                this.f32577n = true;
                Object objM13148a = zw6.m13148a(str4, io5Var, zh6Var, this);
                return objM13148a == ap1Var ? ap1Var : objM13148a;
            default:
                String str5 = (String) this.f32578o;
                boolean z5 = this.f32577n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f32578o = null;
                this.f32577n = true;
                Object objM13122f = zt0.m13122f(zt0Var, str5, null, this, 6);
                return objM13122f == ap1Var ? ap1Var : objM13122f;
        }
    }
}
