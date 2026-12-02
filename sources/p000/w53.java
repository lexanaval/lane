package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w53 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f38230m;

    /* JADX INFO: renamed from: n */
    public boolean f38231n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ u73 f38232o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w53(u73 u73Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f38230m = b;
        this.f38232o = u73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f38230m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((w53) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f38230m;
        u73 u73Var = this.f38232o;
        switch (b) {
            case 0:
                return new w53(u73Var, nn1Var, (byte) 0);
            default:
                return new w53(u73Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f38230m;
        u73 u73Var = this.f38232o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f38231n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f38231n = true;
                    Object objM11909i = u73Var.f35235g.m11909i(true, this);
                    return objM11909i == ap1Var ? ap1Var : objM11909i;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.f38231n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f38231n = true;
                    Object objM11909i2 = u73Var.f35235g.m11909i(false, this);
                    return objM11909i2 == ap1Var ? ap1Var : objM11909i2;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
