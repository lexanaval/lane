package p000;

/* JADX INFO: renamed from: me */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0461me extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f22094m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ qz2 f22095n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0461me(qz2 qz2Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f22094m = b;
        this.f22095n = qz2Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f22094m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((C0461me) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 1:
                ((C0461me) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 2:
                ((C0461me) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 3:
                ((C0461me) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 4:
                ((C0461me) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((C0461me) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f22094m) {
            case 0:
                return new C0461me(this.f22095n, nn1Var, (byte) 0);
            case 1:
                return new C0461me(this.f22095n, nn1Var, (byte) 1);
            case 2:
                return new C0461me(this.f22095n, nn1Var, (byte) 2);
            case 3:
                return new C0461me(this.f22095n, nn1Var, (byte) 3);
            case 4:
                return new C0461me(this.f22095n, nn1Var, (byte) 4);
            default:
                return new C0461me(this.f22095n, nn1Var, (byte) 5);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f22094m;
        dc9 dc9Var = dc9.f5870a;
        qz2 qz2Var = this.f22095n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                qz2.m9038a(qz2Var);
                break;
            case 1:
                yy4.m12769w(obj);
                qz2.m9038a(qz2Var);
                break;
            case 2:
                yy4.m12769w(obj);
                qz2.m9038a(qz2Var);
                break;
            case 3:
                yy4.m12769w(obj);
                qz2.m9038a(qz2Var);
                break;
            case 4:
                yy4.m12769w(obj);
                qz2.m9038a(qz2Var);
                break;
            default:
                yy4.m12769w(obj);
                qz2.m9038a(qz2Var);
                break;
        }
        return dc9Var;
    }
}
