package p000;

/* JADX INFO: renamed from: or */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0548or extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f26092m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f26093n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0548or(Object obj, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f26092m = b;
        this.f26093n = obj;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f26092m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                ((C0548or) mo38t(nn1Var)).mo7w(dc9Var);
                break;
            case 1:
                ((C0548or) mo38t(nn1Var)).mo7w(dc9Var);
                break;
            default:
                ((C0548or) mo38t(nn1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f26092m;
        Object obj = this.f26093n;
        switch (b) {
            case 0:
                return new C0548or((C0585pr) obj, nn1Var, (byte) 0);
            case 1:
                return new C0548or((it7) obj, nn1Var, (byte) 1);
            default:
                return new C0548or((at8) obj, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f26092m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f26093n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                ((C0585pr) obj2).m8477d();
                break;
            case 1:
                yy4.m12769w(obj);
                it7 it7Var = (it7) obj2;
                xf8 xf8Var = it7Var.f15206q;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                it7Var.f15193d.m10011j();
                it7Var.f15206q = e65.m2776G(r00.m9066R(it7Var), null, null, new et7(it7Var, null, (byte) 1), 3);
                break;
            default:
                yy4.m12769w(obj);
                ((at8) obj2).f1648C.f27985u.setValue(Boolean.FALSE);
                break;
        }
        return dc9Var;
    }
}
