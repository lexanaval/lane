package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k34 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f17226m;

    /* JADX INFO: renamed from: n */
    public boolean f17227n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ l34 f17228o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ fv6 f17229p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Long f17230q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k34(l34 l34Var, fv6 fv6Var, Long l, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f17226m = b;
        this.f17228o = l34Var;
        this.f17229p = fv6Var;
        this.f17230q = l;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17226m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((k34) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f17226m) {
            case 0:
                return new k34(this.f17228o, this.f17229p, this.f17230q, nn1Var, (byte) 0);
            default:
                return new k34(this.f17228o, this.f17229p, this.f17230q, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM10259c;
        byte b = this.f17226m;
        Long l = this.f17230q;
        fv6 fv6Var = this.f17229p;
        l34 l34Var = this.f17228o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f17227n;
                if (!z) {
                    yy4.m12769w(obj);
                    ex2 data = l34Var.f19040c.f8468a.getData();
                    this.f17227n = true;
                    obj = ld0.m6769v(data, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                te5 te5Var = (te5) obj;
                return (te5Var == null || (objM10259c = te5Var.m10259c(fv6Var)) == null) ? l : objM10259c;
            default:
                boolean z2 = this.f17227n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ev6 ev6Var = l34Var.f19040c;
                C0872xh c0872xh = new C0872xh(fv6Var, l, (nn1) null, (byte) 17);
                this.f17227n = true;
                Object objM3733T = fy4.m3733T(ev6Var, c0872xh, this);
                return objM3733T == ap1Var ? ap1Var : objM3733T;
        }
    }
}
