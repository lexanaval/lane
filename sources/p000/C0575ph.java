package p000;

/* JADX INFO: renamed from: ph */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0575ph extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f27267m;

    /* JADX INFO: renamed from: n */
    public boolean f27268n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0798vh f27269o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ lj0 f27270p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ls0 f27271q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0575ph(C0798vh c0798vh, lj0 lj0Var, ls0 ls0Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f27267m = b;
        this.f27269o = c0798vh;
        this.f27270p = lj0Var;
        this.f27271q = ls0Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f27267m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((C0575ph) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        switch (this.f27267m) {
            case 0:
                return new C0575ph(this.f27269o, this.f27270p, this.f27271q, nn1Var, (byte) 0);
            default:
                return new C0575ph(this.f27269o, this.f27270p, this.f27271q, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f27267m;
        ls0 ls0Var = this.f27271q;
        lj0 lj0Var = this.f27270p;
        C0798vh c0798vh = this.f27269o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f27268n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f27268n = true;
                    Object objM11028d = c0798vh.m11028d(lj0Var, ls0Var, this);
                    return objM11028d == ap1Var ? ap1Var : objM11028d;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.f27268n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f27268n = true;
                    Object objM11028d2 = c0798vh.m11028d(lj0Var, ls0Var, this);
                    return objM11028d2 == ap1Var ? ap1Var : objM11028d2;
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
