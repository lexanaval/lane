package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hl6 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f12979m = 0;

    /* JADX INFO: renamed from: n */
    public boolean f12980n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f12981o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f12982p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f12983q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f12984r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f12985s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl6(il6 il6Var, String str, String str2, int i, int i2, nn1 nn1Var) {
        super(1, nn1Var);
        this.f12984r = il6Var;
        this.f12981o = str;
        this.f12985s = str2;
        this.f12982p = i;
        this.f12983q = i2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f12979m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((hl6) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f12979m;
        Object obj = this.f12985s;
        Object obj2 = this.f12984r;
        switch (b) {
            case 0:
                int i = this.f12982p;
                int i2 = this.f12983q;
                return new hl6((il6) obj2, this.f12981o, (String) obj, i, i2, nn1Var);
            default:
                return new hl6((wo6) obj2, this.f12981o, this.f12982p, this.f12983q, (es6) obj, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f12979m;
        Object obj2 = this.f12985s;
        Object obj3 = this.f12984r;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f12980n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                il6 il6Var = (il6) obj3;
                this.f12980n = true;
                il6Var.getClass();
                Object objM5141a = il6.m5141a(il6Var, this.f12981o, (String) obj2, this.f12982p, this.f12983q, this);
                return objM5141a == ap1Var ? ap1Var : objM5141a;
            default:
                boolean z2 = this.f12980n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = ((wo6) obj3).f39053a;
                es6 es6Var = (es6) obj2;
                String str = es6Var == es6.f8336k ? null : es6Var.f8343i;
                this.f12980n = true;
                Object objM10575y0 = tx9Var.m10575y0(this.f12982p, this.f12983q, this, this.f12981o, str);
                return objM10575y0 == ap1Var ? ap1Var : objM10575y0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl6(wo6 wo6Var, String str, int i, int i2, es6 es6Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f12984r = wo6Var;
        this.f12981o = str;
        this.f12982p = i;
        this.f12983q = i2;
        this.f12985s = es6Var;
    }
}
