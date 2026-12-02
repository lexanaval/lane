package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ts0 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f34590m;

    /* JADX INFO: renamed from: n */
    public boolean f34591n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ zt0 f34592o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f34593p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ t07 f34594q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ts0(zt0 zt0Var, String str, t07 t07Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f34590m = b;
        this.f34592o = zt0Var;
        this.f34593p = str;
        this.f34594q = t07Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f34590m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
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
        return ((ts0) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        switch (this.f34590m) {
            case 0:
                return new ts0(this.f34592o, this.f34593p, this.f34594q, nn1Var, (byte) 0);
            case 1:
                return new ts0(this.f34592o, this.f34593p, this.f34594q, nn1Var, (byte) 1);
            case 2:
                return new ts0(this.f34592o, this.f34593p, this.f34594q, nn1Var, (byte) 2);
            case 3:
                return new ts0(this.f34592o, this.f34593p, this.f34594q, nn1Var, (byte) 3);
            default:
                return new ts0(this.f34592o, this.f34593p, this.f34594q, nn1Var, (byte) 4);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f34590m;
        t07 t07Var = this.f34594q;
        String str = this.f34593p;
        zt0 zt0Var = this.f34592o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f34591n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = zt0Var.f43875a;
                String strM13127a = zt0Var.m13127a(t07Var);
                this.f34591n = true;
                Object objM10503a = tx9Var.m10503a(str, strM13127a, this);
                return objM10503a == ap1Var ? ap1Var : objM10503a;
            case 1:
                boolean z2 = this.f34591n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var2 = zt0Var.f43875a;
                String strM13127a2 = zt0Var.m13127a(t07Var);
                this.f34591n = true;
                Object objM10476P = tx9Var2.m10476P(20, str, strM13127a2, this);
                return objM10476P == ap1Var ? ap1Var : objM10476P;
            case 2:
                boolean z3 = this.f34591n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var3 = zt0Var.f43875a;
                String strM13127a3 = zt0Var.m13127a(t07Var);
                this.f34591n = true;
                Object objM10479Q = tx9Var3.m10479Q(str, strM13127a3, this);
                return objM10479Q == ap1Var ? ap1Var : objM10479Q;
            case 3:
                boolean z4 = this.f34591n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var4 = zt0Var.f43875a;
                String strM13127a4 = zt0Var.m13127a(t07Var);
                this.f34591n = true;
                Object objM10485S = tx9Var4.m10485S(20, str, strM13127a4, this);
                return objM10485S == ap1Var ? ap1Var : objM10485S;
            default:
                boolean z5 = this.f34591n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var5 = zt0Var.f43875a;
                String strM13127a5 = zt0Var.m13127a(t07Var);
                this.f34591n = true;
                Object objM10493V = tx9Var5.m10493V(str, strM13127a5, this);
                return objM10493V == ap1Var ? ap1Var : objM10493V;
        }
    }
}
