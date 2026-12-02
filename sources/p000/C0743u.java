package p000;

/* JADX INFO: renamed from: u */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0743u extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f34916m;

    /* JADX INFO: renamed from: n */
    public boolean f34917n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ AbstractC0817w f34918o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ d37 f34919p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0743u(AbstractC0817w abstractC0817w, d37 d37Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f34916m = b;
        this.f34918o = abstractC0817w;
        this.f34919p = d37Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f34916m;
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
        return ((C0743u) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f34916m;
        d37 d37Var = this.f34919p;
        AbstractC0817w abstractC0817w = this.f34918o;
        switch (b) {
            case 0:
                return new C0743u(abstractC0817w, d37Var, nn1Var, (byte) 0);
            case 1:
                return new C0743u(abstractC0817w, d37Var, nn1Var, (byte) 1);
            case 2:
                return new C0743u(abstractC0817w, d37Var, nn1Var, (byte) 2);
            default:
                return new C0743u(abstractC0817w, d37Var, nn1Var, (byte) 3);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f34916m;
        dc9 dc9Var = dc9.f5870a;
        d37 d37Var = this.f34919p;
        AbstractC0817w abstractC0817w = this.f34918o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f34917n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ee5 ee5Var = abstractC0817w.f37881y;
                if (ee5Var == null) {
                    return dc9Var;
                }
                c37 c37Var = new c37(d37Var);
                this.f34917n = true;
                return ee5Var.m2885a(c37Var, this) == ap1Var ? ap1Var : dc9Var;
            case 1:
                boolean z2 = this.f34917n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ee5 ee5Var2 = abstractC0817w.f37881y;
                if (ee5Var2 == null) {
                    return dc9Var;
                }
                c37 c37Var2 = new c37(d37Var);
                this.f34917n = true;
                return ee5Var2.m2885a(c37Var2, this) == ap1Var ? ap1Var : dc9Var;
            case 2:
                boolean z3 = this.f34917n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ee5 ee5Var3 = abstractC0817w.f37881y;
                if (ee5Var3 == null) {
                    return dc9Var;
                }
                this.f34917n = true;
                return ee5Var3.m2885a(d37Var, this) == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z4 = this.f34917n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ee5 ee5Var4 = abstractC0817w.f37881y;
                if (ee5Var4 == null) {
                    return dc9Var;
                }
                e37 e37Var = new e37(d37Var);
                this.f34917n = true;
                return ee5Var4.m2885a(e37Var, this) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
