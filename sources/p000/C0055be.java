package p000;

/* JADX INFO: renamed from: be */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0055be extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f2540m;

    /* JADX INFO: renamed from: n */
    public boolean f2541n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0866xb f2542o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ za4 f2543p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0055be(C0866xb c0866xb, za4 za4Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f2540m = b;
        this.f2542o = c0866xb;
        this.f2543p = za4Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f2540m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((C0055be) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        switch (this.f2540m) {
            case 0:
                return new C0055be(this.f2542o, this.f2543p, nn1Var, (byte) 0);
            default:
                return new C0055be(this.f2542o, this.f2543p, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f2540m;
        za4 za4Var = this.f2543p;
        C0866xb c0866xb = this.f2542o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f2541n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str = za4Var.f43073b;
                this.f2541n = true;
                Object objM12014d = c0866xb.m12014d(str, this);
                return objM12014d == ap1Var ? ap1Var : objM12014d;
            default:
                boolean z2 = this.f2541n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str2 = za4Var.f43073b;
                this.f2541n = true;
                Object objM12014d2 = c0866xb.m12014d(str2, this);
                return objM12014d2 == ap1Var ? ap1Var : objM12014d2;
        }
    }
}
