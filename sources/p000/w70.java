package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w70 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f38317m;

    /* JADX INFO: renamed from: n */
    public boolean f38318n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ y73 f38319o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w70(byte b, nn1 nn1Var, y73 y73Var) {
        super(2, nn1Var);
        this.f38317m = b;
        this.f38319o = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f38317m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((w70) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f38317m;
        y73 y73Var = this.f38319o;
        switch (b) {
            case 0:
                return new w70((byte) 0, nn1Var, y73Var);
            case 1:
                return new w70((byte) 1, nn1Var, y73Var);
            case 2:
                return new w70((byte) 2, nn1Var, y73Var);
            default:
                return new w70((byte) 3, nn1Var, y73Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f38317m;
        dc9 dc9Var = dc9.f5870a;
        y73 y73Var = this.f38319o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f38318n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f38318n = true;
                    Object objMo37c = y73Var.mo37c(this);
                    return objMo37c == ap1Var ? ap1Var : objMo37c;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.f38318n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f38318n = true;
                    return y73Var.mo37c(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.f38318n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f38318n = true;
                    return y73Var.mo37c(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z4 = this.f38318n;
                if (!z4) {
                    yy4.m12769w(obj);
                    this.f38318n = true;
                    return y73Var.mo37c(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z4) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
