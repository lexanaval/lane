package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y36 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f41252m;

    /* JADX INFO: renamed from: n */
    public boolean f41253n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f41254o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ wo6 f41255p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y36(wo6 wo6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f41252m = b;
        this.f41255p = wo6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f41252m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((y36) mo6u((nn1) obj2, (C0668rz) obj)).mo7w(dc9Var);
            case 1:
                return ((y36) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 2:
                return ((y36) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            default:
                return ((y36) mo6u((nn1) obj2, (f96) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f41252m;
        wo6 wo6Var = this.f41255p;
        switch (b) {
            case 0:
                y36 y36Var = new y36(wo6Var, nn1Var, (byte) 0);
                y36Var.f41254o = obj;
                return y36Var;
            case 1:
                y36 y36Var2 = new y36(wo6Var, nn1Var, (byte) 1);
                y36Var2.f41254o = obj;
                return y36Var2;
            case 2:
                y36 y36Var3 = new y36(wo6Var, nn1Var, (byte) 2);
                y36Var3.f41254o = obj;
                return y36Var3;
            default:
                y36 y36Var4 = new y36(wo6Var, nn1Var, (byte) 3);
                y36Var4.f41254o = obj;
                return y36Var4;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f41252m;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                C0668rz c0668rz = (C0668rz) this.f41254o;
                boolean z = this.f41253n;
                if (!z) {
                    yy4.m12769w(obj);
                    String str = c0668rz.f31329b;
                    int i = c0668rz.f31332e;
                    Long l = c0668rz.f31333f;
                    this.f41254o = null;
                    this.f41253n = true;
                    if (this.f41255p.m11656m(str, i, l, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            case 1:
                String str2 = (String) this.f41254o;
                boolean z2 = this.f41253n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f41254o = null;
                this.f41253n = true;
                obj = wo6.m11625u(this.f41255p, str2, 0, 0, true, null, null, this, 118);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) obj;
                if (qq7Var instanceof pq7) {
                    return new pq7(((cl6) ((pq7) qq7Var).f27693a).f4617a);
                }
                if (qq7Var instanceof nq7) {
                    return qq7Var;
                }
                fr2.m3615n();
                return null;
            case 2:
                String str3 = (String) this.f41254o;
                boolean z3 = this.f41253n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f41254o = null;
                this.f41253n = true;
                obj = wo6.m11625u(this.f41255p, str3, 0, 0, true, null, null, this, 118);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var2 = (qq7) obj;
                if (qq7Var2 instanceof pq7) {
                    return new pq7(((cl6) ((pq7) qq7Var2).f27693a).f4617a);
                }
                if (qq7Var2 instanceof nq7) {
                    return qq7Var2;
                }
                fr2.m3615n();
                return null;
            default:
                f96 f96Var = (f96) this.f41254o;
                boolean z4 = this.f41253n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str4 = f96Var.f9014a;
                int i2 = f96Var.f9015b;
                int i3 = f96Var.f9020g;
                String str5 = f96Var.f9019f;
                String str6 = f96Var.f9018e;
                es6 es6Var = f96Var.f9021h;
                this.f41254o = null;
                this.f41253n = true;
                Object objM11667y = this.f41255p.m11667y(str4, i2, i3, str5, str6, es6Var, this);
                return objM11667y == ap1Var ? ap1Var : objM11667y;
        }
    }
}
