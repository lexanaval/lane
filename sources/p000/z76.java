package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z76 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f42987m;

    /* JADX INFO: renamed from: n */
    public boolean f42988n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f42989o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f42990p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ob6 f42991q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ti7 f42992r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z76(String str, ob6 ob6Var, ti7 ti7Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f42987m = b;
        this.f42990p = str;
        this.f42991q = ob6Var;
        this.f42992r = ti7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f42987m;
        dc9 dc9Var = dc9.f5870a;
        os7 os7Var = (os7) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((z76) mo6u(nn1Var, os7Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f42987m) {
            case 0:
                z76 z76Var = new z76(this.f42990p, this.f42991q, this.f42992r, nn1Var, (byte) 0);
                z76Var.f42989o = obj;
                return z76Var;
            default:
                z76 z76Var2 = new z76(this.f42990p, this.f42991q, this.f42992r, nn1Var, (byte) 1);
                z76Var2.f42989o = obj;
                return z76Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f42987m;
        ob6 ob6Var = this.f42991q;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                os7 os7Var = (os7) this.f42989o;
                boolean z = this.f42988n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str = ob6Var.f25142a;
                String str2 = ob6Var.f25143b;
                this.f42989o = null;
                this.f42988n = true;
                Object objM8131a = os7Var.m8131a(this.f42990p, str, str2, this.f42992r, this);
                return objM8131a == ap1Var ? ap1Var : objM8131a;
            default:
                os7 os7Var2 = (os7) this.f42989o;
                boolean z2 = this.f42988n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str3 = ob6Var.f25142a;
                String str4 = ob6Var.f25143b;
                this.f42989o = null;
                this.f42988n = true;
                Object objM8131a2 = os7Var2.m8131a(this.f42990p, str3, str4, this.f42992r, this);
                return objM8131a2 == ap1Var ? ap1Var : objM8131a2;
        }
    }
}
