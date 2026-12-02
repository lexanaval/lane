package p000;

/* JADX INFO: renamed from: zh */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0946zh extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f43376m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f43377n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ y73 f43378o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0946zh(y73 y73Var, Object obj, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43376m = (byte) 0;
        this.f43378o = y73Var;
        this.f43377n = obj;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f43376m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((C0946zh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 1:
                ((C0946zh) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 2:
                return ((C0946zh) mo6u((nn1) obj2, (az5) obj)).mo7w(dc9Var);
            case 3:
                ((C0946zh) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 4:
                ((C0946zh) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
                return dc9Var;
            default:
                ((C0946zh) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f43376m;
        y73 y73Var = this.f43378o;
        switch (b) {
            case 0:
                return new C0946zh(y73Var, this.f43377n, nn1Var);
            case 1:
                C0946zh c0946zh = new C0946zh((byte) 1, nn1Var, y73Var);
                c0946zh.f43377n = obj;
                return c0946zh;
            case 2:
                C0946zh c0946zh2 = new C0946zh(nn1Var, y73Var);
                c0946zh2.f43377n = obj;
                return c0946zh2;
            case 3:
                C0946zh c0946zh3 = new C0946zh((byte) 3, nn1Var, y73Var);
                c0946zh3.f43377n = obj;
                return c0946zh3;
            case 4:
                C0946zh c0946zh4 = new C0946zh((byte) 4, nn1Var, y73Var);
                c0946zh4.f43377n = obj;
                return c0946zh4;
            default:
                C0946zh c0946zh5 = new C0946zh((byte) 5, nn1Var, y73Var);
                c0946zh5.f43377n = obj;
                return c0946zh5;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f43376m;
        dc9 dc9Var = dc9.f5870a;
        y73 y73Var = this.f43378o;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                y73Var.mo37c(this.f43377n);
                return dc9Var;
            case 1:
                te5 te5Var = (te5) this.f43377n;
                yy4.m12769w(obj);
                y73Var.mo37c(te5Var);
                return dc9Var;
            case 2:
                yy4.m12769w(obj);
                az5 az5Var = (az5) this.f43377n;
                az5Var.getClass();
                return y73Var.mo37c(az5Var.mo717d());
            case 3:
                yy4.m12769w(obj);
                y73Var.mo37c((te5) this.f43377n);
                return dc9Var;
            case 4:
                String str = (String) this.f43377n;
                yy4.m12769w(obj);
                y73Var.mo37c(str);
                return dc9Var;
            default:
                String str2 = (String) this.f43377n;
                yy4.m12769w(obj);
                y73Var.mo37c(str2);
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0946zh(nn1 nn1Var, y73 y73Var) {
        super(2, nn1Var);
        this.f43376m = (byte) 2;
        this.f43378o = y73Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0946zh(byte b, nn1 nn1Var, y73 y73Var) {
        super(2, nn1Var);
        this.f43376m = b;
        this.f43378o = y73Var;
    }
}
