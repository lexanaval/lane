package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class su3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32882i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f32883j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f32884k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f32885l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f32886m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f32887n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ i83 f32888o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f32889p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f32890q;

    public /* synthetic */ su3(pv3 pv3Var, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, w73 w73Var5, y73 y73Var, ob5 ob5Var, int i) {
        this.f32883j = pv3Var;
        this.f32884k = w73Var;
        this.f32885l = w73Var2;
        this.f32886m = w73Var3;
        this.f32887n = w73Var4;
        this.f32888o = w73Var5;
        this.f32889p = y73Var;
        this.f32890q = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f32882i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f32890q;
        Object obj4 = this.f32889p;
        i83 i83Var = this.f32888o;
        Object obj5 = this.f32887n;
        Object obj6 = this.f32886m;
        Object obj7 = this.f32885l;
        Object obj8 = this.f32884k;
        Object obj9 = this.f32883j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                kg3.m6288k((pv3) obj9, (w73) obj8, (w73) obj7, (w73) obj6, (w73) obj5, (w73) i83Var, (y73) obj4, (ob5) obj3, (k93) obj, i15.m4828F(1));
                break;
            default:
                ge9 ge9Var = (ge9) obj9;
                Map map = (Map) obj8;
                ca7 ca7Var = (ca7) obj7;
                ef5 ef5Var = (ef5) obj6;
                ef5 ef5Var2 = (ef5) obj5;
                bh1 bh1Var = (bh1) i83Var;
                ef5 ef5Var3 = (ef5) obj4;
                ef5 ef5Var4 = (ef5) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    List list = ((v67) ef5Var3.getValue()).f36663a;
                    boolean z = ((v67) ef5Var3.getValue()).f36665c;
                    boolean z2 = ((v67) ef5Var3.getValue()).f36666d;
                    boolean z3 = ((v67) ef5Var3.getValue()).f36667e;
                    String str = ((v67) ef5Var3.getValue()).f36668f;
                    boolean zM6074h = k93Var.m6074h(ca7Var) | k93Var.m6070f(ef5Var);
                    Object objM6051Q = k93Var.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (zM6074h || objM6051Q == c0769up) {
                        objM6051Q = new i97(ca7Var, ef5Var, (byte) 0);
                        k93Var.m6083l0(objM6051Q);
                    }
                    w73 w73Var = (w73) objM6051Q;
                    boolean zM6074h2 = k93Var.m6074h(ca7Var);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6074h2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new tz6(1, ca7Var, ca7.class, "openBadge", "openBadge(Lcom/skiy/lane/data/model/BadgeInstanceDetails;)V", 0, (byte) 8);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    y73 y73Var = (y73) ((x83) objM6051Q2);
                    boolean zM6074h3 = k93Var.m6074h(ca7Var);
                    Object objM6051Q3 = k93Var.m6051Q();
                    if (zM6074h3 || objM6051Q3 == c0769up) {
                        v57 v57Var = new v57(0, ca7Var, ca7.class, "loadMoreBadges", "loadMoreBadges()V", 0, (byte) 13);
                        k93Var.m6083l0(v57Var);
                        objM6051Q3 = v57Var;
                    }
                    w73 w73Var2 = (w73) ((x83) objM6051Q3);
                    boolean zM6074h4 = k93Var.m6074h(ca7Var);
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (zM6074h4 || objM6051Q4 == c0769up) {
                        v57 v57Var2 = new v57(0, ca7Var, ca7.class, "retryBadges", "retryBadges()V", 0, (byte) 14);
                        k93Var.m6083l0(v57Var2);
                        objM6051Q4 = v57Var2;
                    }
                    w73 w73Var3 = (w73) ((x83) objM6051Q4);
                    boolean zM6070f = k93Var.m6070f(ef5Var2);
                    Object objM6051Q5 = k93Var.m6051Q();
                    if (zM6070f || objM6051Q5 == c0769up) {
                        objM6051Q5 = new v26(ef5Var2, (byte) 17);
                        k93Var.m6083l0(objM6051Q5);
                    }
                    le9.m6790e(ge9Var, list, map, z, z2, z3, str, w73Var, y73Var, w73Var2, w73Var3, null, (y73) objM6051Q5, ((Boolean) ef5Var4.getValue()).booleanValue(), k93Var, 0);
                    bh1Var.mo5o(k93Var, 6);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ su3(ge9 ge9Var, Map map, ca7 ca7Var, ef5 ef5Var, ef5 ef5Var2, bh1 bh1Var, ef5 ef5Var3, ef5 ef5Var4) {
        this.f32883j = ge9Var;
        this.f32884k = map;
        this.f32885l = ca7Var;
        this.f32886m = ef5Var;
        this.f32887n = ef5Var2;
        this.f32888o = bh1Var;
        this.f32889p = ef5Var3;
        this.f32890q = ef5Var4;
    }
}
