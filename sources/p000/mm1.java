package p000;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mm1 extends zo8 implements p83 {

    /* JADX INFO: renamed from: m */
    public boolean f22433m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ ho3 f22434n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f22435o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ArrayList f22436p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Set f22437q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ na1 f22438r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm1(na1 na1Var, nn1 nn1Var, ArrayList arrayList, Set set) {
        super(5, nn1Var);
        this.f22436p = arrayList;
        this.f22437q = set;
        this.f22438r = na1Var;
    }

    @Override // p000.p83
    /* JADX INFO: renamed from: p */
    public final Object mo359p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Set set = this.f22437q;
        mm1 mm1Var = new mm1(this.f22438r, (nn1) obj5, this.f22436p, set);
        mm1Var.f22434n = (ho3) obj2;
        mm1Var.f22435o = obj3;
        return mm1Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws ri0 {
        ho3 ho3Var = this.f22434n;
        Object obj2 = this.f22435o;
        boolean z = this.f22433m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        this.f22434n = null;
        this.f22435o = null;
        this.f22433m = true;
        Object objM8768a = qm1.m8768a(this.f22436p, this.f22437q, this.f22438r, ho3Var, obj2, this);
        ap1 ap1Var = ap1.f1423i;
        return objM8768a == ap1Var ? ap1Var : objM8768a;
    }
}
