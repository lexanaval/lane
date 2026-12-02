package p000;

/* JADX INFO: renamed from: s */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0669s extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f31366m;

    /* JADX INFO: renamed from: n */
    public boolean f31367n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ee5 f31368o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ d37 f31369p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0669s(d37 d37Var, ee5 ee5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f31366m = (byte) 0;
        this.f31369p = d37Var;
        this.f31368o = ee5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f31366m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((C0669s) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f31366m;
        d37 d37Var = this.f31369p;
        ee5 ee5Var = this.f31368o;
        switch (b) {
            case 0:
                return new C0669s(d37Var, ee5Var, nn1Var);
            case 1:
                return new C0669s(ee5Var, d37Var, nn1Var, (byte) 1);
            default:
                return new C0669s(ee5Var, d37Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f31366m;
        dc9 dc9Var = dc9.f5870a;
        d37 d37Var = this.f31369p;
        ee5 ee5Var = this.f31368o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f31367n;
                if (!z) {
                    yy4.m12769w(obj);
                    e37 e37Var = new e37(d37Var);
                    this.f31367n = true;
                    return ee5Var.m2885a(e37Var, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.f31367n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f31367n = true;
                    return ee5Var.m2885a(d37Var, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.f31367n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f31367n = true;
                    return ee5Var.m2885a(d37Var, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0669s(ee5 ee5Var, d37 d37Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f31366m = b;
        this.f31368o = ee5Var;
        this.f31369p = d37Var;
    }
}
