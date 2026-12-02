package p000;

import java.util.List;

/* JADX INFO: renamed from: vt */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0810vt {

    /* JADX INFO: renamed from: a */
    public static final ox5 f37534a;

    static {
        wn2 wn2Var = wn2.f38991i;
        f37534a = new ox5(wn2Var, wn2Var);
    }

    /* JADX INFO: renamed from: a */
    public static final void m11104a(C0699st c0699st, List list, k93 k93Var, int i) {
        k93Var.m6067d0(-1794596951);
        int i2 = (i & 6) == 0 ? (k93Var.m6070f(c0699st) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(list) ? 32 : 16;
        }
        byte b = 0;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                C0662rt c0662rt = (C0662rt) list.get(i3);
                n83 n83Var = (n83) c0662rt.f31100a;
                int i4 = c0662rt.f31101b;
                int i5 = c0662rt.f31102c;
                Object objM6051Q = k93Var.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = C0801vk.f37196d;
                    k93Var.m6083l0(objM6051Q);
                }
                s15 s15Var = (s15) objM6051Q;
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, lb5.f19503i);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15Var);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                n83Var.mo25g(c0699st.subSequence(i4, i5).f32825j, k93Var, 0);
                k93Var.m6090p(true);
            }
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(c0699st, list, i, b);
        }
    }
}
