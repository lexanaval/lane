package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yl3 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f42023m;

    /* JADX INFO: renamed from: n */
    public boolean f42024n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yl3(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f42023m = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f42023m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((yl3) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        switch (this.f42023m) {
            case 0:
                return new yl3(1, nn1Var, (byte) 0);
            default:
                return new yl3(1, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f42023m;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f42024n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f42024n = true;
                    Object objM5458n = j15.m5458n(32, this);
                    return objM5458n == ap1Var ? ap1Var : objM5458n;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.f42024n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f42024n = true;
                    if (C0860x5.m11865s(450L, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
        }
    }
}
