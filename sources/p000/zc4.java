package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zc4 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f43146m;

    /* JADX INFO: renamed from: n */
    public boolean f43147n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f43148o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f43149p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zc4(Object obj, int i, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f43146m = b;
        this.f43149p = obj;
        this.f43148o = i;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f43146m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((zc4) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f43146m;
        int i = this.f43148o;
        Object obj = this.f43149p;
        switch (b) {
            case 0:
                return new zc4((ad4) obj, i, nn1Var, (byte) 0);
            default:
                return new zc4((t17) obj, i, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f43146m;
        int i = this.f43148o;
        Object obj2 = this.f43149p;
        ap1 ap1Var = ap1.f1423i;
        nn1 nn1Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.f43147n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = ((ad4) obj2).f564a;
                this.f43147n = true;
                Object objM10528i0 = tx9Var.m10528i0(i, 50, this);
                return objM10528i0 == ap1Var ? ap1Var : objM10528i0;
            default:
                boolean z2 = this.f43147n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                i17 i17Var = ((t17) obj2).f33228a;
                this.f43147n = true;
                ad4 ad4Var = (ad4) i17Var;
                Object objM246b = ad4Var.m246b(new zc4(ad4Var, i, nn1Var, (byte) 0), new zb4(ad4Var, i, b2), this);
                return objM246b == ap1Var ? ap1Var : objM246b;
        }
    }
}
