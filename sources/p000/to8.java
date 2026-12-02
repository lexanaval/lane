package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class to8 {

    /* JADX INFO: renamed from: a */
    public static final we2 f34462a = new we2(new sk8((byte) 12), (byte) 0);

    /* JADX INFO: renamed from: a */
    public static final void m10351a(final ob5 ob5Var, k78 k78Var, final long j, long j2, float f, float f2, wy0 wy0Var, final bh1 bh1Var, k93 k93Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            k78Var = e65.f7205r;
        }
        final k78 k78Var2 = k78Var;
        long jM8380a = (i2 & 8) != 0 ? pc1.m8380a(j, k93Var) : j2;
        float f3 = (i2 & 16) != 0 ? 0.0f : f;
        final float f4 = (i2 & 32) != 0 ? 0.0f : f2;
        final wy0 wy0Var2 = (i2 & 64) != 0 ? null : wy0Var;
        we2 we2Var = f34462a;
        final float f5 = ((gb2) k93Var.m6078j(we2Var)).f10801i + f3;
        yb4.m12573c(new fb7[]{xl1.f40532a.mo1659a(new bc1(jM8380a)), we2Var.mo1659a(new gb2(f5))}, e72.m2831y(421772006, new m83() { // from class: ro8
            @Override // p000.m83
            /* JADX INFO: renamed from: o */
            public final Object mo5o(Object obj, Object obj2) {
                k93 k93Var2 = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                boolean zM6053T = k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2);
                dc9 dc9Var = dc9.f5870a;
                if (!zM6053T) {
                    k93Var2.m6056W();
                    return dc9Var;
                }
                ob5 ob5VarM10352b = to8.m10352b(ob5Var, k78Var2, to8.m10353c(j, f5, k93Var2), wy0Var2, ((e42) k93Var2.m6078j(oj1.f25525h)).mo859r0(f4));
                Object objM6051Q = k93Var2.m6051Q();
                C0769up c0769up = ti1.f33974a;
                if (objM6051Q == c0769up) {
                    objM6051Q = new a78((byte) 12);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM2744b = e38.m2744b(ob5VarM10352b, false, (y73) objM6051Q);
                Object objM6051Q2 = k93Var2.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = vs1.f37509i;
                    k93Var2.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM1243a = bp8.m1243a(ob5VarM2744b, dc9Var, (PointerInputEventHandler) objM6051Q2);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, true);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM1243a);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                ml1.m7230r(0, bh1Var, k93Var2, true);
                return dc9Var;
            }
        }, k93Var), k93Var, 56);
    }

    /* JADX INFO: renamed from: b */
    public static final ob5 m10352b(ob5 ob5Var, k78 k78Var, long j, wy0 wy0Var, float f) {
        ob5 ob5VarM6293p = lb5.f19503i;
        ob5 ob5VarMo6714D = ob5Var.mo6714D(f > 0.0f ? z14.m12790D(f, k78Var) : ob5VarM6293p);
        if (wy0Var != null) {
            ob5VarM6293p = kg3.m6293p(ob5VarM6293p, wy0Var.f39441a, wy0Var.f39442b, k78Var);
        }
        return e72.m2814h(C0863x8.m11969p(ob5VarMo6714D.mo6714D(ob5VarM6293p), j, k78Var), k78Var);
    }

    /* JADX INFO: renamed from: c */
    public static final long m10353c(long j, float f, k93 k93Var) {
        nc1 nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
        boolean zBooleanValue = ((Boolean) k93Var.m6078j(pc1.f27099a)).booleanValue();
        long j2 = nc1Var.f23605p;
        int i = bc1.f2456j;
        if (ua9.m10669a(j, j2) && zBooleanValue) {
            return gb2.m3991c(f, 0.0f) ? j2 : jo7.m5811r(bc1.m1005c(((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f, nc1Var.f23609t), j2);
        }
        return j;
    }
}
