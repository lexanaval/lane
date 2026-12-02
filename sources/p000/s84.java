package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s84 extends zo8 implements o83 {

    /* JADX INFO: renamed from: m */
    public id0 f31782m;

    /* JADX INFO: renamed from: n */
    public r69 f31783n;

    /* JADX INFO: renamed from: o */
    public Iterator f31784o;

    /* JADX INFO: renamed from: p */
    public boolean f31785p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ List f31786q;

    /* JADX INFO: renamed from: r */
    public /* synthetic */ String f31787r;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ long f31788s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ qx7 f31789t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s84(qx7 qx7Var, nn1 nn1Var) {
        super(4, nn1Var);
        this.f31789t = qx7Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj3).longValue();
        s84 s84Var = new s84(this.f31789t, (nn1) obj4);
        s84Var.f31786q = (List) obj;
        s84Var.f31787r = (String) obj2;
        s84Var.f31788s = jLongValue;
        return s84Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        r69 r69Var;
        Iterator it;
        id0 id0Var;
        List list = this.f31786q;
        String str = this.f31787r;
        long j = this.f31788s;
        boolean z = this.f31785p;
        if (!z) {
            yy4.m12769w(obj);
            p91 p91VarM3566a = fk7.m3566a(id0.class);
            qx7 qx7Var = this.f31789t;
            id0 id0Var2 = (id0) qx7Var.m9028e(p91VarM3566a, null, null);
            r69Var = (r69) qx7Var.m9028e(fk7.m3566a(r69.class), null, null);
            it = list.iterator();
            id0Var = id0Var2;
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.f31784o;
            r69Var = this.f31783n;
            id0Var = this.f31782m;
            yy4.m12769w(obj);
        }
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (z14.m12812k(id0Var.m5004m(), str) && id0Var.m5005n() == j) {
                this.f31786q = null;
                this.f31787r = str;
                this.f31782m = id0Var;
                this.f31783n = r69Var;
                this.f31784o = it;
                this.f31788s = j;
                this.f31785p = true;
                Object objM8663c = r69Var.f30067a.m8663c(str2, this);
                ap1 ap1Var = ap1.f1423i;
                if (objM8663c == ap1Var) {
                    return ap1Var;
                }
            }
        }
        return dc9.f5870a;
    }
}
