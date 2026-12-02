package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sb1 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32050i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f32051j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f32052k;

    public /* synthetic */ sb1(w73 w73Var, String str) {
        this.f32050i = (byte) 4;
        this.f32052k = w73Var;
        this.f32051j = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f32050i;
        w73 w73Var = this.f32052k;
        String str = this.f32051j;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                tb1.m10135c(str, w73Var, (k93) obj, i15.m4828F(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                i47.m4871c(str, w73Var, (k93) obj, i15.m4828F(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                x57.m11879a(str, w73Var, (k93) obj, i15.m4828F(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                c18.m1429k(str, w73Var, (k93) obj, i15.m4828F(1));
                break;
            case 4:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7960d(lb5Var, 1.0f), bc1.f2448b, e65.f7205r);
                    w73 w73Var2 = this.f32052k;
                    boolean zM6070f = k93Var.m6070f(w73Var2);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new nf6(w73Var2, (byte) 3);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM1243a = bp8.m1243a(ob5VarM11969p, w73Var2, (PointerInputEventHandler) objM6051Q);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM1243a);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    l14.m6457d(this.f32051j, ec4.m2880a((dl8) oj8.f25675r0.getValue(), new Object[0], k93Var), ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34372b, 0.0f, null, 0, false, null, k93Var, 12583296, 0, 8056);
                    qp4.m8843b(w73Var2, ob8.m7970n(ni0.m7533T(uz0.f36301a.m10834b(lb5Var, fv7.f10107l), 0.0f, 24.0f, 16.0f, 0.0f, 9), 48.0f), false, null, null, e72.f7256i, k93Var, 196608, 28);
                    k93Var.m6090p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                s29.m9557a(str, w73Var, (k93) obj, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ sb1(String str, w73 w73Var, int i, byte b) {
        this.f32050i = b;
        this.f32051j = str;
        this.f32052k = w73Var;
    }
}
