package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nt0 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public boolean f24331m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ zt0 f24332n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f24333o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f24334p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f24335q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int f24336r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ t07 f24337s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt0(zt0 zt0Var, String str, String str2, String str3, int i, t07 t07Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f24332n = zt0Var;
        this.f24333o = str;
        this.f24334p = str2;
        this.f24335q = str3;
        this.f24336r = i;
        this.f24337s = t07Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((nt0) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new nt0(this.f24332n, this.f24333o, this.f24334p, this.f24335q, this.f24336r, this.f24337s, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f24331m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        zt0 zt0Var = this.f24332n;
        tx9 tx9Var = zt0Var.f43875a;
        String strM13127a = zt0Var.m13127a(this.f24337s);
        this.f24331m = true;
        Object objM10499Y = tx9Var.m10499Y(this.f24336r, this, this.f24333o, this.f24334p, this.f24335q, strM13127a);
        ap1 ap1Var = ap1.f1423i;
        return objM10499Y == ap1Var ? ap1Var : objM10499Y;
    }
}
