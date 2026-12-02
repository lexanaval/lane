package p000;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mi2 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public boolean f22261m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ zi2 f22262n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ List f22263o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ei2 f22264p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ cj2 f22265q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ yy8 f22266r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ t07 f22267s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ long f22268t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ rg2 f22269u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi2(zi2 zi2Var, List list, ei2 ei2Var, cj2 cj2Var, yy8 yy8Var, t07 t07Var, long j, rg2 rg2Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f22262n = zi2Var;
        this.f22263o = list;
        this.f22264p = ei2Var;
        this.f22265q = cj2Var;
        this.f22266r = yy8Var;
        this.f22267s = t07Var;
        this.f22268t = j;
        this.f22269u = rg2Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((mi2) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new mi2(this.f22262n, this.f22263o, this.f22264p, this.f22265q, this.f22266r, this.f22267s, this.f22268t, this.f22269u, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws ji2 {
        boolean z = this.f22261m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        this.f22261m = true;
        Set set = zi2.f43405q;
        Serializable serializableM12979j = this.f22262n.m12979j(this.f22263o, this.f22264p, this.f22265q, this.f22266r, this.f22267s, this.f22268t, this.f22269u, this);
        ap1 ap1Var = ap1.f1423i;
        return serializableM12979j == ap1Var ? ap1Var : serializableM12979j;
    }
}
