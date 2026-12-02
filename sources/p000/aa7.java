package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aa7 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f436i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ca7 f437j;

    public /* synthetic */ aa7(ca7 ca7Var, byte b) {
        this.f436i = b;
        this.f437j = ca7Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        Object value;
        v67 v67Var;
        p67 p67Var;
        byte b = this.f436i;
        dc9 dc9Var = dc9.f5870a;
        ca7 ca7Var = this.f437j;
        switch (b) {
            case 0:
                v97 v97Var = (v97) obj;
                boolean z = v97Var instanceof r97;
                u67 u67Var = ca7Var.f3988h;
                if (!z) {
                    u67Var.m10631b();
                } else {
                    m77 m77Var = ((r97) v97Var).f30182a;
                    String str = m77Var.f20972a;
                    boolean z2 = m77Var.f20981j;
                    String str2 = m77Var.f20974c;
                    mg8 mg8Var = u67Var.f35198g;
                    str.getClass();
                    str2.getClass();
                    if (!u67Var.f35201j) {
                        q67 q67Var = new q67(str, str2, z2);
                        if (!z14.m12812k(u67Var.f35202k, q67Var)) {
                            q67 q67Var2 = u67Var.f35202k;
                            if (q67Var2 != null && z14.m12812k(q67Var2.f28434a, str) && q67Var2.f28435b == z2) {
                                u67Var.f35202k = q67Var;
                                do {
                                    value = mg8Var.getValue();
                                    v67Var = (v67) value;
                                    p67Var = v67Var.f36669g;
                                } while (!mg8Var.m7179k(value, v67.m10959a(v67Var, null, false, false, false, null, p67Var != null ? p67.m8316a(p67Var, null, str2, null, null, 253) : null, null, 191)));
                            } else {
                                u67Var.m10631b();
                                u67Var.f35202k = q67Var;
                                v67 v67Var2 = new v67(253, z2);
                                mg8Var.getClass();
                                mg8Var.m7181m(null, v67Var2);
                                if (u67Var.f35203l) {
                                    u67Var.m10641l();
                                }
                            }
                        }
                    }
                }
                break;
            default:
                List list = (List) obj;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((r48) it.next()) instanceof qk0) {
                            u67 u67Var2 = ca7Var.f3988h;
                            q67 q67Var3 = u67Var2.f35202k;
                            if (q67Var3 != null && q67Var3.f28435b) {
                                u67Var2.f35204m = true;
                                if (u67Var2.f35203l) {
                                    u67Var2.m10641l();
                                }
                            }
                            break;
                        }
                    }
                }
                break;
        }
        return dc9Var;
    }
}
