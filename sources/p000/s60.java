package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s60 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f31657m;

    /* JADX INFO: renamed from: n */
    public boolean f31658n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ xh7 f31659o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s60(xh7 xh7Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f31657m = b;
        this.f31659o = xh7Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f31657m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((s60) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f31657m;
        xh7 xh7Var = this.f31659o;
        switch (b) {
            case 0:
                return new s60(xh7Var, nn1Var, (byte) 0);
            case 1:
                return new s60(xh7Var, nn1Var, (byte) 1);
            default:
                return new s60(xh7Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f31657m;
        xh7 xh7Var = this.f31659o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f31658n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f31658n = true;
                    Object objM12157c = xh7.m12157c(xh7Var, this);
                    return objM12157c == ap1Var ? ap1Var : objM12157c;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.f31658n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f31658n = true;
                    Object objM12157c2 = xh7.m12157c(xh7Var, this);
                    return objM12157c2 == ap1Var ? ap1Var : objM12157c2;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.f31658n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f31658n = true;
                obj = xh7Var.m12160a(new th7(xh7Var, null, (byte) 1), new C0768uo(2, (nn1) null, (byte) 8), this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) obj;
                if (qq7Var instanceof pq7) {
                    return new pq7(yy4.m12771y(((ai7) ((pq7) qq7Var).f27693a).f869e));
                }
                if (qq7Var instanceof nq7) {
                    return qq7Var;
                }
                fr2.m3615n();
                return null;
        }
    }
}
