package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ij3 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14686i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ nj3 f14687j;

    public /* synthetic */ ij3(nj3 nj3Var, byte b) {
        this.f14686i = b;
        this.f14687j = nj3Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        Object value;
        hj3 hj3Var;
        ArrayList arrayList;
        byte b = this.f14686i;
        nj3 nj3Var = this.f14687j;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ej3 ej3Var = nj3Var.f23907g;
                mg8 mg8Var = ej3Var.f7829t;
                String str = ((hj3) mg8Var.getValue()).f12896c;
                vi3 vi3Var = ej3Var.f7812c;
                ej3Var.m2957q((String) vi3Var.mo240b());
                ng3 ng3Var = (ng3) ej3Var.f7821l.mo240b();
                if (!z14.m12812k(str, ((hj3) mg8Var.getValue()).f12896c) || (!((hj3) mg8Var.getValue()).f12900g && !((hj3) mg8Var.getValue()).f12901h && !((hj3) mg8Var.getValue()).f12904k)) {
                    ej3Var.m2943a();
                } else if (ng3Var != null && ng3Var.f23787f) {
                    do {
                        value = mg8Var.getValue();
                        hj3Var = (hj3) value;
                        List list = ng3Var.f23783b;
                        arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            xb1.m12045Y(arrayList, x11.m11796r(((og3) it.next()).f25343a));
                        }
                    } while (!mg8Var.m7179k(value, hj3.m4570a(hj3Var, null, null, arrayList, null, false, false, false, false, false, null, null, null, null, 32751)));
                }
                if (ej3Var.f7795C && vi3Var.mo240b() != null) {
                    if (ng3Var != null && ng3Var.f23787f && ng3Var.f23789h != ej3Var.f7805M) {
                        ej3Var.f7793A++;
                        xf8 xf8Var = ej3Var.f7830u;
                        if (xf8Var != null) {
                            xf8Var.mo895i(null);
                        }
                        xf8 xf8Var2 = ej3Var.f7831v;
                        if (xf8Var2 != null) {
                            xf8Var2.mo895i(null);
                        }
                        ej3Var.f7830u = null;
                        ej3Var.f7831v = null;
                        ej3.m2941d(ej3Var, true, false, false, 6);
                    } else if (ng3Var == null && ((hj3) mg8Var.getValue()).f12894a == null) {
                        ej3.m2941d(ej3Var, false, false, false, 6);
                        ej3Var.m2951j(false);
                    }
                    if (ng3Var != null && ng3Var.f23788g && ng3Var.f23790i != ej3Var.f7806N) {
                        ej3Var.f7794B++;
                        xf8 xf8Var3 = ej3Var.f7832w;
                        if (xf8Var3 != null) {
                            xf8Var3.mo895i(null);
                        }
                        ej3Var.f7832w = null;
                        ej3Var.m2951j(true);
                    }
                    ej3Var.m2954m();
                }
                break;
            default:
                Boolean bool = ((C0702sw) obj).f32949a;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    boolean z = !nj3Var.f23906f && zBooleanValue;
                    nj3Var.f23906f = zBooleanValue;
                    if (z) {
                        ej3 ej3Var2 = nj3Var.f23907g;
                        String str2 = (String) ej3Var2.f7812c.mo240b();
                        if (ej3Var2.f7795C && str2 != null && ej3Var2.m2945c(str2)) {
                            if (ej3Var2.f7808P) {
                                ej3.m2941d(ej3Var2, false, false, false, 6);
                            }
                            if (ej3Var2.f7809Q) {
                                ej3Var2.m2951j(false);
                            }
                        }
                    }
                }
                break;
        }
        return dc9Var;
    }
}
