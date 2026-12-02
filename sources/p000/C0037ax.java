package p000;

/* JADX INFO: renamed from: ax */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0037ax extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public boolean f1786m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String f1787n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f1788o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f1789p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f1790q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C0185ex f1791r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f1792s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0037ax(String str, String str2, String str3, String str4, C0185ex c0185ex, String str5, nn1 nn1Var) {
        super(1, nn1Var);
        this.f1787n = str;
        this.f1788o = str2;
        this.f1789p = str3;
        this.f1790q = str4;
        this.f1791r = c0185ex;
        this.f1792s = str5;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((C0037ax) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new C0037ax(this.f1787n, this.f1788o, this.f1789p, this.f1790q, this.f1791r, this.f1792s, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f1786m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        u54 u54VarM1591g = c54.m1591g(e44.f7100d.m2763c(ty6.Companion.serializer(), new ty6(this.f1787n, this.f1788o, this.f1789p, this.f1790q)));
        tx9 tx9Var = this.f1791r.f8515a;
        this.f1786m = true;
        Object objM10547p = tx9Var.m10547p(u54VarM1591g, this.f1792s, this);
        ap1 ap1Var = ap1.f1423i;
        return objM10547p == ap1Var ? ap1Var : objM10547p;
    }
}
