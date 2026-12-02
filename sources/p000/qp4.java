package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qp4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f29184a;

    /* JADX INFO: renamed from: b */
    public static pr3 f29185b;

    /* JADX INFO: renamed from: c */
    public static pr3 f29186c;

    /* JADX INFO: renamed from: d */
    public static pr3 f29187d;

    /* JADX INFO: renamed from: A */
    public static final ob5 m8832A(ob5 ob5Var, boolean z, boolean z2, tr7 tr7Var, y73 y73Var) {
        ob5Var.getClass();
        y73Var.getClass();
        return C0860x5.m11843L(ob5Var, z, null, new g37(0.95f), z2, tr7Var, y73Var);
    }

    /* JADX INFO: renamed from: B */
    public static final ob5 m8833B(ob5 ob5Var, float f, boolean z, String str, tr7 tr7Var, w73 w73Var) {
        ob5Var.getClass();
        w73Var.getClass();
        return ds7.m2496o(ob5Var, null, new g37(f), z, str, tr7Var, w73Var);
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ ob5 m8834C(ob5 ob5Var, float f, boolean z, String str, tr7 tr7Var, w73 w73Var, int i) {
        if ((i & 1) != 0) {
            f = 0.95f;
        }
        float f2 = f;
        if ((i & 2) != 0) {
            z = true;
        }
        return m8833B(ob5Var, f2, z, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : tr7Var, w73Var);
    }

    /* JADX INFO: renamed from: D */
    public static final y73 m8835D(k93 k93Var) {
        Context context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
        boolean zM6070f = k93Var.m6070f(context);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = new d84(context, (byte) 2);
            k93Var.m6083l0(objM6051Q);
        }
        return (y73) objM6051Q;
    }

    /* JADX INFO: renamed from: E */
    public static final void m8836E(ab9 ab9Var, vd9 vd9Var) {
        ab9Var.f478d = vd9Var.f36927q;
        ab9Var.f475a = vd9Var.f36919i;
        ab9Var.m222e(vd9Var.m11002b());
        gp4.m4229H(ab9Var, vd9Var.m11001a());
        ab9Var.f479e = (String) vd9Var.f36931u.getValue();
        ab9Var.f480f = (String) vd9Var.f36932v.getValue();
        cf3 cf3Var = new cf3((byte) 1);
        cf3Var.m5283T0(qr4.m8921x((String) vd9Var.f36930t.getValue()));
        ab9Var.f483i = cf3Var;
        ab9Var.f484j = new rg2(cf3Var, (byte) 24);
        String str = (String) vd9Var.f36933w.getValue();
        str.getClass();
        ab9Var.f481g = str;
        ab9Var.f476b = vd9Var.f36925o;
    }

    /* JADX INFO: renamed from: F */
    public static final p14 m8837F(g48 g48Var) {
        String strM10759W = ul8.m10759W(g48Var.mo3220a(), "?", "");
        if (z14.m12812k(g48Var.mo536e(), k48.f17304d)) {
            return g48Var.mo3925c() ? p14.f26610C : p14.f26609B;
        }
        if (strM10759W.equals("kotlin.Int")) {
            return g48Var.mo3925c() ? p14.f26614j : p14.f26613i;
        }
        if (strM10759W.equals("kotlin.Boolean")) {
            return g48Var.mo3925c() ? p14.f26616l : p14.f26615k;
        }
        if (strM10759W.equals("kotlin.Double")) {
            return g48Var.mo3925c() ? p14.f26618n : p14.f26617m;
        }
        if (strM10759W.equals("kotlin.Float")) {
            return g48Var.mo3925c() ? p14.f26620p : p14.f26619o;
        }
        if (strM10759W.equals("kotlin.Long")) {
            return g48Var.mo3925c() ? p14.f26622r : p14.f26621q;
        }
        if (strM10759W.equals("kotlin.String")) {
            return g48Var.mo3925c() ? p14.f26624t : p14.f26623s;
        }
        if (strM10759W.equals("kotlin.IntArray")) {
            return p14.f26625u;
        }
        if (strM10759W.equals("kotlin.DoubleArray")) {
            return p14.f26627w;
        }
        if (strM10759W.equals("kotlin.BooleanArray")) {
            return p14.f26626v;
        }
        if (strM10759W.equals("kotlin.FloatArray")) {
            return p14.f26628x;
        }
        if (strM10759W.equals("kotlin.LongArray")) {
            return p14.f26629y;
        }
        if (strM10759W.equals("kotlin.Array")) {
            return p14.f26630z;
        }
        return ul8.m10761Y(strM10759W, "kotlin.collections.ArrayList", false) ? p14.f26608A : p14.f26611D;
    }

    /* JADX INFO: renamed from: G */
    public static String m8838G(int i) {
        if (i == 1) {
            return "Clip";
        }
        if (i == 2) {
            return "Ellipsis";
        }
        if (i == 5) {
            return "MiddleEllipsis";
        }
        if (i == 3) {
            return "Visible";
        }
        return i == 4 ? "StartEllipsis" : "Invalid";
    }

    /* JADX INFO: renamed from: H */
    public static final l28 m8839H(final h12 h12Var, final ob1 ob1Var, l28 l28Var) {
        dt1 dt1Var;
        int i = ob1Var.f25132c;
        int i2 = ob1Var.f25131b;
        boolean z = h12Var.f12037j;
        final int i3 = z ? i2 : i;
        sw8 sw8Var = (sw8) ob1Var.f25134e;
        int i4 = ob1Var.f25133d;
        w50 w50Var = new w50(ob1Var, i3, (byte) 6);
        hj4 hj4Var = hj4.f12911k;
        final kf4 kf4VarM7840K = o99.m7840K(hj4Var, w50Var);
        final int i5 = z ? i : i2;
        kf4 kf4VarM7840K2 = o99.m7840K(hj4Var, new w73() { // from class: n28
            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                ob1 ob1Var2 = ob1Var;
                sw8 sw8Var2 = (sw8) ob1Var2.f25134e;
                int iIntValue = ((Number) kf4VarM7840K.getValue()).intValue();
                h12 h12Var2 = h12Var;
                boolean z2 = h12Var2.f12037j;
                boolean z3 = h12Var2.m4348h() == dt1.f6665i;
                int i6 = i3;
                long jM9959l = sw8Var2.m9959l(i6);
                fd5 fd5Var = sw8Var2.f32983b;
                int i7 = dx8.f6869c;
                int iM9956i = (int) (jM9959l >> 32);
                int i8 = fd5Var.f9236f;
                if (fd5Var.m3456d(iM9956i) != iIntValue) {
                    iM9956i = iIntValue >= i8 ? sw8Var2.m9956i(i8 - 1) : sw8Var2.m9956i(iIntValue);
                }
                int iM3455c = (int) (jM9959l & 4294967295L);
                if (fd5Var.m3456d(iM3455c) != iIntValue) {
                    iM3455c = iIntValue >= i8 ? fd5Var.m3455c(i8 - 1, false) : fd5Var.m3455c(iIntValue, false);
                }
                int i9 = i5;
                if (iM9956i == i9) {
                    return ob1Var2.m7931a(iM3455c);
                }
                if (iM3455c == i9) {
                    return ob1Var2.m7931a(iM9956i);
                }
                if (!(z2 ^ z3) ? i6 >= iM9956i : i6 > iM3455c) {
                    iM9956i = iM3455c;
                }
                return ob1Var2.m7931a(iM9956i);
            }
        });
        l28Var.getClass();
        if (i3 == i4) {
            return l28Var;
        }
        if (((Number) kf4VarM7840K.getValue()).intValue() != sw8Var.f32983b.m3456d(i4)) {
            return (l28) kf4VarM7840K2.getValue();
        }
        int i6 = l28Var.f19024b;
        long jM9959l = sw8Var.m9959l(i6);
        if (i4 != -1) {
            if (i3 != i4) {
                dt1 dt1Var2 = dt1.f6665i;
                if (i2 < i) {
                    dt1Var = dt1.f6666j;
                } else {
                    dt1Var = i2 > i ? dt1Var2 : dt1.f6667k;
                }
                if (!(z ^ (dt1Var == dt1Var2))) {
                }
            }
            return ob1Var.m7931a(i3);
        }
        int i7 = dx8.f6869c;
        return (i6 == ((int) (jM9959l >> 32)) || i6 == ((int) (jM9959l & 4294967295L))) ? (l28) kf4VarM7840K2.getValue() : ob1Var.m7931a(i3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: I */
    public static final Object m8840I(ig9 ig9Var, fi6 fi6Var, nn1 nn1Var) {
        gi6 gi6Var;
        String str;
        if (nn1Var instanceof gi6) {
            gi6Var = (gi6) nn1Var;
            int i = gi6Var.f11182m;
            if ((i & Integer.MIN_VALUE) != 0) {
                gi6Var.f11182m = i - Integer.MIN_VALUE;
            } else {
                gi6Var = new gi6(nn1Var);
            }
        } else {
            gi6Var = new gi6(nn1Var);
        }
        Object objM5076D = gi6Var.f11181l;
        int i2 = gi6Var.f11182m;
        if (i2 == 0) {
            yy4.m12769w(objM5076D);
            if (!m8863v(fi6Var)) {
                return new nq7(new pk5(400, "Invalid playlist image", null, null, 12));
            }
            String lowerCase = fi6Var.f9484b.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (lowerCase.equals("image/gif")) {
                str = "playlist.gif";
            } else {
                str = lowerCase.equals("image/png") ? "playlist.png" : "playlist.jpg";
            }
            ArrayList arrayList = new ArrayList();
            byte[] bArr = fi6Var.f9483a;
            ze3 ze3Var = bf3.f2580a;
            cf3 cf3Var = new cf3((byte) 0);
            cf3Var.m5282S0("Content-Type", lowerCase);
            cf3Var.m5282S0("Content-Disposition", "filename=\"" + str + "\"");
            ff3 ff3VarM1697G1 = cf3Var.m1697G1();
            bArr.getClass();
            arrayList.add(new x13(bArr, ff3VarM1697G1));
            x13[] x13VarArr = (x13[]) arrayList.toArray(new x13[0]);
            ld5 ld5Var = new ld5(yb4.m12589s((x13[]) Arrays.copyOf(x13VarArr, x13VarArr.length)));
            gi6Var.f11182m = 1;
            objM5076D = ig9Var.m5076D(ld5Var, gi6Var);
            Object obj = ap1.f1423i;
            if (objM5076D == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM5076D);
        }
        qq7 qq7Var = (qq7) objM5076D;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        String str2 = ((mr3) ((pq7) qq7Var).f27693a).f22666a;
        String str3 = nl8.m7654p0(str2) ? null : str2;
        return str3 != null ? new pq7(str3) : new nq7(new rk5("Missing playlist image URL"));
    }

    /* JADX INFO: renamed from: J */
    public static final boolean m8841J(String str) {
        if (str.length() > 0 && str.length() <= 4096) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if ('!' <= cCharAt && cCharAt < 127) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static final void m8842a(final w73 w73Var, long j, final gb5 gb5Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        gb5 gb5Var2;
        final ce4 ce4Var;
        boolean z;
        boolean z2;
        long j2 = j;
        k93Var.m6067d0(-85756322);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6068e(j2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            gb5Var2 = gb5Var;
            i2 |= k93Var.m6070f(gb5Var2) ? 256 : 128;
        } else {
            gb5Var2 = gb5Var;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 2048 : 1024;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            View view = (View) k93Var.m6078j(AbstractC0097ck.f4517f);
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            ce4 ce4Var2 = (ce4) k93Var.m6078j(oj1.f25531n);
            i93 i93VarM6246z = kf2.m6246z(k93Var);
            ef5 ef5VarM4851u = i15.m4851u(bh1Var, k93Var);
            Object[] objArr = new Object[0];
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new xr4((byte) 23);
                k93Var.m6083l0(objM6051Q);
            }
            UUID uuid = (UUID) cp4.m2007N(objArr, (w73) objM6051Q, k93Var, 48);
            boolean zM6070f = k93Var.m6070f(view) | k93Var.m6070f(e42Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                ce4Var = ce4Var2;
                z = true;
                z2 = false;
                bb5 bb5Var = new bb5(w73Var, gb5Var2, j2, view, ce4Var, e42Var, uuid);
                j2 = j2;
                bh1 bh1Var2 = new bh1(1379699857, true, new C0347jc(ef5VarM4851u, (byte) 6));
                ab5 ab5Var = bb5Var.f2422q;
                ab5Var.setParentCompositionContext(i93VarM6246z);
                ab5Var.f462s.setValue(bh1Var2);
                ab5Var.f463t = true;
                ab5Var.m726d();
                k93Var.m6083l0(bb5Var);
                objM6051Q2 = bb5Var;
            } else {
                ce4Var = ce4Var2;
                z = true;
                z2 = false;
            }
            final bb5 bb5Var2 = (bb5) objM6051Q2;
            boolean zM6074h = k93Var.m6074h(bb5Var2);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h || objM6051Q3 == obj) {
                objM6051Q3 = new oy4(bb5Var2, (byte) 3);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7542b(bb5Var2, (y73) objM6051Q3, k93Var);
            boolean zM6074h2 = k93Var.m6074h(bb5Var2) | ((i3 & 14) == 4 ? z : z2) | ((i3 & 896) == 256 ? z : z2);
            if ((((i3 & 112) ^ 48) <= 32 || !k93Var.m6068e(j2)) && (i3 & 48) != 32) {
                z = z2;
            }
            boolean zM6066d = zM6074h2 | z | k93Var.m6066d(ce4Var.ordinal());
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6066d || objM6051Q4 == obj) {
                final long j3 = j2;
                Object obj2 = new w73() { // from class: hb5
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        bb5Var2.m998h(w73Var, gb5Var, j3, ce4Var);
                        return dc9.f5870a;
                    }
                };
                k93Var.m6083l0(obj2);
                objM6051Q4 = obj2;
            }
            ni0.m7568q((w73) objM6051Q4, k93Var);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ib5(w73Var, j, gb5Var, bh1Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:70:0x0126  */
    /* JADX WARN: Code duplicated, block: B:73:0x0134  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m8843b(w73 w73Var, ob5 ob5Var, boolean z, String str, mx0 mx0Var, n83 n83Var, k93 k93Var, int i, int i2) {
        int i3;
        ob5 ob5Var2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        String str2;
        int i7;
        int i8;
        boolean z3;
        ob5 ob5Var3;
        boolean z4;
        String str3;
        mx0 mx0Var2;
        hj7 hj7VarM6095u;
        boolean z5;
        String str4;
        int i9;
        w73Var.getClass();
        n83Var.getClass();
        k93Var.m6067d0(-900643796);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                ob5Var2 = ob5Var;
                i3 |= k93Var.m6070f(ob5Var2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (k93Var.m6072g(z2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        str2 = str;
                        if (k93Var.m6070f(str2)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i3 | 24576;
                    if ((196608 & i) == 0) {
                        if (k93Var.m6074h(n83Var)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i8 |= i9;
                    }
                    if ((74899 & i8) != 74898) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i8 & 1, z3)) {
                        if (i10 != 0) {
                            ob5Var3 = lb5.f19503i;
                        } else {
                            ob5Var3 = ob5Var2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str2;
                        }
                        mx0 mx0Var3 = fv7.f10109n;
                        ik3 ik3Var = e14.f7015a;
                        ob5 ob5VarM8834C = m8834C(ob5Var3.mo6714D(va5.f36806i), 0.0f, z5, str4, new tr7(0), w73Var, 1);
                        int i11 = ((i8 >> 9) & 112) | ((i8 >> 6) & 7168);
                        s15 s15VarM9036c = qz0.m9036c(mx0Var3, false);
                        int iHashCode = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l = k93Var.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM8834C);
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
                        n83Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i11 >> 6) & 112) | 6));
                        k93Var.m6090p(true);
                        mx0Var2 = mx0Var3;
                        z4 = z5;
                        str3 = str4;
                    } else {
                        k93Var.m6056W();
                        ob5Var3 = ob5Var2;
                        z4 = z2;
                        str3 = str2;
                        mx0Var2 = mx0Var;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new z50(w73Var, ob5Var3, z4, str3, mx0Var2, n83Var, i, i2);
                    }
                }
                i3 |= 3072;
                str2 = str;
                i8 = i3 | 24576;
                if ((196608 & i) == 0) {
                    if (k93Var.m6074h(n83Var)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i8 |= i9;
                }
                if ((74899 & i8) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i8 & 1, z3)) {
                    if (i10 != 0) {
                        ob5Var3 = lb5.f19503i;
                    } else {
                        ob5Var3 = ob5Var2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    mx0 mx0Var4 = fv7.f10109n;
                    ik3 ik3Var2 = e14.f7015a;
                    ob5 ob5VarM8834C2 = m8834C(ob5Var3.mo6714D(va5.f36806i), 0.0f, z5, str4, new tr7(0), w73Var, 1);
                    int i12 = ((i8 >> 9) & 112) | ((i8 >> 6) & 7168);
                    s15 s15VarM9036c2 = qz0.m9036c(mx0Var4, false);
                    int iHashCode2 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l2 = k93Var.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM8834C2);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c2);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l2);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode2));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P2);
                    n83Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i12 >> 6) & 112) | 6));
                    k93Var.m6090p(true);
                    mx0Var2 = mx0Var4;
                    z4 = z5;
                    str3 = str4;
                } else {
                    k93Var.m6056W();
                    ob5Var3 = ob5Var2;
                    z4 = z2;
                    str3 = str2;
                    mx0Var2 = mx0Var;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new z50(w73Var, ob5Var3, z4, str3, mx0Var2, n83Var, i, i2);
                }
            }
            i3 |= 384;
            z2 = z;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    str2 = str;
                    if (k93Var.m6070f(str2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i3 | 24576;
                if ((196608 & i) == 0) {
                    if (k93Var.m6074h(n83Var)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i8 |= i9;
                }
                if ((74899 & i8) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i8 & 1, z3)) {
                    if (i10 != 0) {
                        ob5Var3 = lb5.f19503i;
                    } else {
                        ob5Var3 = ob5Var2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    mx0 mx0Var5 = fv7.f10109n;
                    ik3 ik3Var3 = e14.f7015a;
                    ob5 ob5VarM8834C3 = m8834C(ob5Var3.mo6714D(va5.f36806i), 0.0f, z5, str4, new tr7(0), w73Var, 1);
                    int i13 = ((i8 >> 9) & 112) | ((i8 >> 6) & 7168);
                    s15 s15VarM9036c3 = qz0.m9036c(mx0Var5, false);
                    int iHashCode3 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l3 = k93Var.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM8834C3);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c3);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l3);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode3));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P3);
                    n83Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i13 >> 6) & 112) | 6));
                    k93Var.m6090p(true);
                    mx0Var2 = mx0Var5;
                    z4 = z5;
                    str3 = str4;
                } else {
                    k93Var.m6056W();
                    ob5Var3 = ob5Var2;
                    z4 = z2;
                    str3 = str2;
                    mx0Var2 = mx0Var;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new z50(w73Var, ob5Var3, z4, str3, mx0Var2, n83Var, i, i2);
                }
            }
            i3 |= 3072;
            str2 = str;
            i8 = i3 | 24576;
            if ((196608 & i) == 0) {
                if (k93Var.m6074h(n83Var)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i8 |= i9;
            }
            if ((74899 & i8) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i8 & 1, z3)) {
                if (i10 != 0) {
                    ob5Var3 = lb5.f19503i;
                } else {
                    ob5Var3 = ob5Var2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                mx0 mx0Var6 = fv7.f10109n;
                ik3 ik3Var4 = e14.f7015a;
                ob5 ob5VarM8834C4 = m8834C(ob5Var3.mo6714D(va5.f36806i), 0.0f, z5, str4, new tr7(0), w73Var, 1);
                int i14 = ((i8 >> 9) & 112) | ((i8 >> 6) & 7168);
                s15 s15VarM9036c4 = qz0.m9036c(mx0Var6, false);
                int iHashCode4 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l4 = k93Var.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM8834C4);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c4);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l4);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode4));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P4);
                n83Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i14 >> 6) & 112) | 6));
                k93Var.m6090p(true);
                mx0Var2 = mx0Var6;
                z4 = z5;
                str3 = str4;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var2;
                z4 = z2;
                str3 = str2;
                mx0Var2 = mx0Var;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new z50(w73Var, ob5Var3, z4, str3, mx0Var2, n83Var, i, i2);
            }
        }
        i3 |= 48;
        ob5Var2 = ob5Var;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (k93Var.m6072g(z2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    str2 = str;
                    if (k93Var.m6070f(str2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i3 | 24576;
                if ((196608 & i) == 0) {
                    if (k93Var.m6074h(n83Var)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i8 |= i9;
                }
                if ((74899 & i8) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i8 & 1, z3)) {
                    if (i10 != 0) {
                        ob5Var3 = lb5.f19503i;
                    } else {
                        ob5Var3 = ob5Var2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    mx0 mx0Var7 = fv7.f10109n;
                    ik3 ik3Var5 = e14.f7015a;
                    ob5 ob5VarM8834C5 = m8834C(ob5Var3.mo6714D(va5.f36806i), 0.0f, z5, str4, new tr7(0), w73Var, 1);
                    int i15 = ((i8 >> 9) & 112) | ((i8 >> 6) & 7168);
                    s15 s15VarM9036c5 = qz0.m9036c(mx0Var7, false);
                    int iHashCode5 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l5 = k93Var.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarM8834C5);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c5);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l5);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode5));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P5);
                    n83Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i15 >> 6) & 112) | 6));
                    k93Var.m6090p(true);
                    mx0Var2 = mx0Var7;
                    z4 = z5;
                    str3 = str4;
                } else {
                    k93Var.m6056W();
                    ob5Var3 = ob5Var2;
                    z4 = z2;
                    str3 = str2;
                    mx0Var2 = mx0Var;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new z50(w73Var, ob5Var3, z4, str3, mx0Var2, n83Var, i, i2);
                }
            }
            i3 |= 3072;
            str2 = str;
            i8 = i3 | 24576;
            if ((196608 & i) == 0) {
                if (k93Var.m6074h(n83Var)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i8 |= i9;
            }
            if ((74899 & i8) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i8 & 1, z3)) {
                if (i10 != 0) {
                    ob5Var3 = lb5.f19503i;
                } else {
                    ob5Var3 = ob5Var2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                mx0 mx0Var8 = fv7.f10109n;
                ik3 ik3Var6 = e14.f7015a;
                ob5 ob5VarM8834C6 = m8834C(ob5Var3.mo6714D(va5.f36806i), 0.0f, z5, str4, new tr7(0), w73Var, 1);
                int i16 = ((i8 >> 9) & 112) | ((i8 >> 6) & 7168);
                s15 s15VarM9036c6 = qz0.m9036c(mx0Var8, false);
                int iHashCode6 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l6 = k93Var.m6082l();
                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var, ob5VarM8834C6);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c6);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l6);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode6));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P6);
                n83Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i16 >> 6) & 112) | 6));
                k93Var.m6090p(true);
                mx0Var2 = mx0Var8;
                z4 = z5;
                str3 = str4;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var2;
                z4 = z2;
                str3 = str2;
                mx0Var2 = mx0Var;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new z50(w73Var, ob5Var3, z4, str3, mx0Var2, n83Var, i, i2);
            }
        }
        i3 |= 384;
        z2 = z;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                str2 = str;
                if (k93Var.m6070f(str2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i3 | 24576;
            if ((196608 & i) == 0) {
                if (k93Var.m6074h(n83Var)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i8 |= i9;
            }
            if ((74899 & i8) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i8 & 1, z3)) {
                if (i10 != 0) {
                    ob5Var3 = lb5.f19503i;
                } else {
                    ob5Var3 = ob5Var2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                mx0 mx0Var9 = fv7.f10109n;
                ik3 ik3Var7 = e14.f7015a;
                ob5 ob5VarM8834C7 = m8834C(ob5Var3.mo6714D(va5.f36806i), 0.0f, z5, str4, new tr7(0), w73Var, 1);
                int i17 = ((i8 >> 9) & 112) | ((i8 >> 6) & 7168);
                s15 s15VarM9036c7 = qz0.m9036c(mx0Var9, false);
                int iHashCode7 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l7 = k93Var.m6082l();
                ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var, ob5VarM8834C7);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c7);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l7);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode7));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P7);
                n83Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i17 >> 6) & 112) | 6));
                k93Var.m6090p(true);
                mx0Var2 = mx0Var9;
                z4 = z5;
                str3 = str4;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var2;
                z4 = z2;
                str3 = str2;
                mx0Var2 = mx0Var;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new z50(w73Var, ob5Var3, z4, str3, mx0Var2, n83Var, i, i2);
            }
        }
        i3 |= 3072;
        str2 = str;
        i8 = i3 | 24576;
        if ((196608 & i) == 0) {
            if (k93Var.m6074h(n83Var)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i8 |= i9;
        }
        if ((74899 & i8) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i8 & 1, z3)) {
            if (i10 != 0) {
                ob5Var3 = lb5.f19503i;
            } else {
                ob5Var3 = ob5Var2;
            }
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (i6 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            mx0 mx0Var10 = fv7.f10109n;
            ik3 ik3Var8 = e14.f7015a;
            ob5 ob5VarM8834C8 = m8834C(ob5Var3.mo6714D(va5.f36806i), 0.0f, z5, str4, new tr7(0), w73Var, 1);
            int i18 = ((i8 >> 9) & 112) | ((i8 >> 6) & 7168);
            s15 s15VarM9036c8 = qz0.m9036c(mx0Var10, false);
            int iHashCode8 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l8 = k93Var.m6082l();
            ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var, ob5VarM8834C8);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c8);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l8);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode8));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P8);
            n83Var.mo25g(uz0.f36301a, k93Var, Integer.valueOf(((i18 >> 6) & 112) | 6));
            k93Var.m6090p(true);
            mx0Var2 = mx0Var10;
            z4 = z5;
            str3 = str4;
        } else {
            k93Var.m6056W();
            ob5Var3 = ob5Var2;
            z4 = z2;
            str3 = str2;
            mx0Var2 = mx0Var;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new z50(w73Var, ob5Var3, z4, str3, mx0Var2, n83Var, i, i2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final vd9 m8844c(String str) {
        str.getClass();
        ab9 ab9Var = new ab9();
        db9.m2295b(ab9Var, str);
        return ab9Var.m219b();
    }

    /* JADX INFO: renamed from: d */
    public static final m28 m8845d(h12 h12Var, fz0 fz0Var) {
        dt1 dt1VarM4348h = h12Var.m4348h();
        ob1 ob1Var = (ob1) h12Var.f12039l;
        boolean z = dt1VarM4348h == dt1.f6665i;
        return new m28(m8846e(ob1Var, z, true, fz0Var), m8846e(ob1Var, z, false, fz0Var), z);
    }

    /* JADX INFO: renamed from: e */
    public static final l28 m8846e(ob1 ob1Var, boolean z, boolean z2, fz0 fz0Var) {
        long jMo3859g = fz0Var.mo3859g(ob1Var, z2 ? ob1Var.f25131b : ob1Var.f25132c);
        boolean z3 = z2 ^ z;
        int i = dx8.f6869c;
        return ob1Var.m7931a((int) (z3 ? jMo3859g >> 32 : jMo3859g & 4294967295L));
    }

    /* JADX INFO: renamed from: f */
    public static final ob5 m8847f(ob5 ob5Var) {
        ob5Var.getClass();
        return bp8.m1243a(ob5Var, dc9.f5870a, vs1.f37508h);
    }

    /* JADX INFO: renamed from: g */
    public static final l28 m8848g(l28 l28Var, ob1 ob1Var, int i) {
        co7 co7VarM9948a = ((sw8) ob1Var.f25134e).m9948a(i);
        l28Var.getClass();
        return new l28(i, co7VarM9948a);
    }

    /* JADX INFO: renamed from: h */
    public static final List m8849h(ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(((pd4) obj).f27138a)) {
                arrayList2.add(obj);
            }
        }
        return xb1.m12032L0(arrayList2, new j70(new vk4((byte) 22), (byte) 23));
    }

    /* JADX INFO: renamed from: i */
    public static final void m8850i(C0333iz c0333iz, String str, String str2) {
        str2.getClass();
        ArrayList arrayList = c0333iz.f15387a;
        arrayList.add(str);
        arrayList.add(nl8.m7639L0(str2).toString());
    }

    /* JADX INFO: renamed from: j */
    public static final af3 m8851j(C0333iz c0333iz) {
        c0333iz.getClass();
        return new af3((String[]) c0333iz.f15387a.toArray(new String[0]));
    }

    /* JADX INFO: renamed from: k */
    public static final String m8852k(af3 af3Var, int i) {
        af3Var.getClass();
        String str = (String) r00.m9065Q(i << 1, af3Var.f692i);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("name[" + i + ']');
    }

    /* JADX INFO: renamed from: l */
    public static final C0333iz m8853l(af3 af3Var) {
        C0333iz c0333iz = new C0333iz((byte) 1);
        String[] strArr = af3Var.f692i;
        strArr.getClass();
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        c0333iz.f15387a.addAll(listAsList);
        return c0333iz;
    }

    /* JADX INFO: renamed from: m */
    public static final String m8854m(af3 af3Var, int i) {
        af3Var.getClass();
        String str = (String) r00.m9065Q((i << 1) + 1, af3Var.f692i);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("value[" + i + ']');
    }

    /* JADX INFO: renamed from: n */
    public static final m28 m8855n(m28 m28Var, h12 h12Var) {
        ob1 ob1Var = (ob1) h12Var.f12039l;
        if (m28Var != null) {
            l28 l28Var = m28Var.f20750a;
            l28Var.getClass();
            l28 l28Var2 = m28Var.f20751b;
            l28Var2.getClass();
            if (l28Var.f19024b != l28Var2.f19024b) {
                return m28Var;
            }
        }
        m28 m28Var2 = (m28) h12Var.f12038k;
        String str = ((sw8) ob1Var.f25134e).f32982a.f31251a.f32825j;
        if (m28Var2 == null || str.length() == 0) {
            return m28Var;
        }
        boolean z = h12Var.f12037j;
        String str2 = ((sw8) ob1Var.f25134e).f32982a.f31251a.f32825j;
        int i = ob1Var.f25131b;
        int length = str2.length();
        if (i == 0) {
            int iM12759m = yy4.m12759m(0, str2);
            return z ? m28.m7077a(m28Var, m8848g(m28Var.f20750a, ob1Var, iM12759m), null, true, 2) : m28.m7077a(m28Var, null, m8848g(m28Var.f20751b, ob1Var, iM12759m), false, 1);
        }
        if (i == length) {
            int iM12760n = yy4.m12760n(length, str2);
            return z ? m28.m7077a(m28Var, m8848g(m28Var.f20750a, ob1Var, iM12760n), null, false, 2) : m28.m7077a(m28Var, null, m8848g(m28Var.f20751b, ob1Var, iM12760n), true, 1);
        }
        boolean z2 = m28Var2.f20752c;
        int iM12760n2 = z ^ z2 ? yy4.m12760n(i, str2) : yy4.m12759m(i, str2);
        return z ? m28.m7077a(m28Var, m8848g(m28Var.f20750a, ob1Var, iM12760n2), null, z2, 2) : m28.m7077a(m28Var, null, m8848g(m28Var.f20751b, ob1Var, iM12760n2), z2, 1);
    }

    /* JADX INFO: renamed from: o */
    public static final int m8856o(qu7 qu7Var, String str) {
        int iM6948g = lq4.m6948g(qu7Var, str);
        if (iM6948g >= 0) {
            return iM6948g;
        }
        int columnCount = qu7Var.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i = 0; i < columnCount; i++) {
            arrayList.add(qu7Var.getColumnName(i));
        }
        b85.m949s("Column '", str, "' does not exist. Available columns: [", xb1.m12066q0(arrayList, null, null, null, null, 63), 93);
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public static final pr3 m8857p() {
        pr3 pr3Var = f29184a;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Filled.PlayArrow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new oz5(8.0f, 5.0f));
        arrayList.add(new a06(14.0f));
        arrayList.add(new vz5(11.0f, -7.0f));
        arrayList.add(kz5.f18863c);
        or3.m8122d(or3Var, arrayList, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f29184a = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: q */
    public static SharedPreferences m8858q(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    /* JADX INFO: renamed from: r */
    public static final pr3 m8859r() {
        pr3 pr3Var = f29185b;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.RemoveCircleOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(7.0f, 11.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11048B(10.0f);
        vk1Var.m11061O(-2.0f);
        vk1Var.m11049C(7.0f, 11.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(12.0f, 2.0f);
        vk1Var.m11065x(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        vk1Var.m11056J(4.48f, 10.0f, 10.0f, 10.0f);
        vk1Var.m11056J(10.0f, -4.48f, 10.0f, -10.0f);
        vk1Var.m11055I(17.52f, 2.0f, 12.0f, 2.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(12.0f, 20.0f);
        vk1Var.m11066y(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        vk1Var.m11056J(3.59f, -8.0f, 8.0f, -8.0f);
        vk1Var.m11056J(8.0f, 3.59f, 8.0f, 8.0f);
        vk1Var.m11056J(-3.59f, 8.0f, -8.0f, 8.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f29185b = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: s */
    public static final pr3 m8860s() {
        pr3 pr3Var = f29187d;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Verified", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        long j = bc1.f2448b;
        te8 te8Var = new te8(j);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(23.0f, 11.99f);
        vk1Var.m11050D(-2.44f, -2.79f);
        vk1Var.m11050D(0.34f, -3.69f);
        vk1Var.m11050D(-3.61f, -0.82f);
        vk1Var.m11049C(15.4f, 1.5f);
        vk1Var.m11049C(12.0f, 2.96f);
        vk1Var.m11049C(8.6f, 1.5f);
        vk1Var.m11049C(6.71f, 4.69f);
        vk1Var.m11049C(3.1f, 5.5f);
        vk1Var.m11049C(3.44f, 9.2f);
        vk1Var.m11049C(1.0f, 11.99f);
        vk1Var.m11050D(2.44f, 2.79f);
        vk1Var.m11050D(-0.34f, 3.7f);
        vk1Var.m11050D(3.61f, 0.82f);
        vk1Var.m11049C(8.6f, 22.5f);
        vk1Var.m11050D(3.4f, -1.47f);
        vk1Var.m11050D(3.4f, 1.46f);
        vk1Var.m11050D(1.89f, -3.19f);
        vk1Var.m11050D(3.61f, -0.82f);
        vk1Var.m11050D(-0.34f, -3.69f);
        vk1Var.m11049C(23.0f, 11.99f);
        vk1Var.m11064w();
        vk1Var.m11052F(19.05f, 13.47f);
        vk1Var.m11050D(-0.56f, 0.65f);
        vk1Var.m11050D(0.08f, 0.85f);
        vk1Var.m11050D(0.18f, 1.95f);
        vk1Var.m11050D(-1.9f, 0.43f);
        vk1Var.m11050D(-0.84f, 0.19f);
        vk1Var.m11050D(-0.44f, 0.74f);
        vk1Var.m11050D(-0.99f, 1.68f);
        vk1Var.m11050D(-1.78f, -0.77f);
        vk1Var.m11049C(12.0f, 18.85f);
        vk1Var.m11050D(-0.79f, 0.34f);
        vk1Var.m11050D(-1.78f, 0.77f);
        vk1Var.m11050D(-0.99f, -1.67f);
        vk1Var.m11050D(-0.44f, -0.74f);
        vk1Var.m11050D(-0.84f, -0.19f);
        vk1Var.m11050D(-1.9f, -0.43f);
        vk1Var.m11050D(0.18f, -1.96f);
        vk1Var.m11050D(0.08f, -0.85f);
        vk1Var.m11050D(-0.56f, -0.65f);
        vk1Var.m11050D(-1.29f, -1.47f);
        vk1Var.m11050D(1.29f, -1.48f);
        vk1Var.m11050D(0.56f, -0.65f);
        vk1Var.m11049C(5.43f, 9.01f);
        vk1Var.m11049C(5.25f, 7.07f);
        vk1Var.m11050D(1.9f, -0.43f);
        vk1Var.m11050D(0.84f, -0.19f);
        vk1Var.m11050D(0.44f, -0.74f);
        vk1Var.m11050D(0.99f, -1.68f);
        vk1Var.m11050D(1.78f, 0.77f);
        vk1Var.m11049C(12.0f, 5.14f);
        vk1Var.m11050D(0.79f, -0.34f);
        vk1Var.m11050D(1.78f, -0.77f);
        vk1Var.m11050D(0.99f, 1.68f);
        vk1Var.m11050D(0.44f, 0.74f);
        vk1Var.m11050D(0.84f, 0.19f);
        vk1Var.m11050D(1.9f, 0.43f);
        vk1Var.m11050D(-0.18f, 1.95f);
        vk1Var.m11050D(-0.08f, 0.85f);
        vk1Var.m11050D(0.56f, 0.65f);
        vk1Var.m11050D(1.29f, 1.47f);
        vk1Var.m11049C(19.05f, 13.47f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        te8 te8Var2 = new te8(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new oz5(10.09f, 13.75f));
        arrayList.add(new vz5(-2.32f, -2.33f));
        arrayList.add(new vz5(-1.48f, 1.49f));
        arrayList.add(new vz5(3.8f, 3.81f));
        arrayList.add(new vz5(7.34f, -7.36f));
        arrayList.add(new vz5(-1.48f, -1.49f));
        arrayList.add(kz5.f18863c);
        or3.m8122d(or3Var, arrayList, te8Var2);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f29187d = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: t */
    public static final void m8861t(String str) {
        str.getClass();
        if (str.length() <= 0) {
            fr2.m3618q("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                vv6.m11125k(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                if (string.length() < 2) {
                    string = "0".concat(string);
                }
                sb.append(string);
                sb.append(" at ");
                sb.append(i);
                sb.append(" in header name: ");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m8862u(String str, String str2) {
        str.getClass();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                vv6.m11125k(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                if (string.length() < 2) {
                    string = "0".concat(string);
                }
                sb.append(string);
                sb.append(" at ");
                sb.append(i);
                sb.append(" in ");
                sb.append(str2);
                sb.append(" value");
                sb.append(ux9.m10828k(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m8863v(fi6 fi6Var) {
        fi6Var.getClass();
        Set setM9108q0 = r00.m9108q0(new String[]{"image/jpeg", "image/png", "image/gif"});
        String lowerCase = fi6Var.f9484b.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (setM9108q0.contains(lowerCase)) {
            byte[] bArr = fi6Var.f9483a;
            if (!(bArr.length == 0) && bArr.length < 5242880) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public static final d65 m8864w(y73 y73Var, m83 m83Var) {
        pt3 pt3Var = new pt3(m83Var, (byte) 7);
        o99.m7877w(1, y73Var);
        return new d65(pt3Var, y73Var, (byte) 25);
    }

    /* JADX INFO: renamed from: x */
    public static final String m8865x(uk5 uk5Var, String str) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21272E8, new Object[0]);
        }
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return jd4.m5641b(mc4.f21915uc, new Object[0]);
        }
        if (uk5Var instanceof pk5) {
            pk5 pk5Var = (pk5) uk5Var;
            if (pk5Var.f27406i == 429) {
                return jd4.m5641b(mc4.f21651dd, new Object[0]);
            }
            String str2 = pk5Var.f27407j;
            return nl8.m7654p0(str2) ? str : str2;
        }
        if ((uk5Var instanceof rk5) || (uk5Var instanceof tk5)) {
            return str;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static final String m8866y(uk5 uk5Var, String str) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21302G8, new Object[0]);
        }
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return jd4.m5641b(mc4.f21930vc, new Object[0]);
        }
        if (uk5Var instanceof pk5) {
            return ((pk5) uk5Var).f27406i == 429 ? jd4.m5641b(mc4.f21666ed, new Object[0]) : str;
        }
        if ((uk5Var instanceof rk5) || (uk5Var instanceof tk5)) {
            return str;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static ob5 m8867z(ob5 ob5Var, w73 w73Var, w73 w73Var2, float f, String str, String str2, tr7 tr7Var, int i) {
        if ((i & 4) != 0) {
            f = 0.95f;
        }
        String str3 = (i & 8) != 0 ? null : str;
        tr7 tr7Var2 = (i & 32) != 0 ? null : tr7Var;
        w73Var.getClass();
        w73Var2.getClass();
        return ds7.m2499r(ob5Var, null, new g37(f), str3, tr7Var2, str2, w73Var, w73Var2, 388);
    }
}
