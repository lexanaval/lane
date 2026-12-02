package p000;

import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Trace;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.AbstractC0102a;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l14 {

    /* JADX INFO: renamed from: C */
    public static pr3 f18905C;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f18931a;

    /* JADX INFO: renamed from: b */
    public static final C0292ht f18906b = new C0292ht(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: c */
    public static final C0365jt f18907c = new C0365jt(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d */
    public static final C0402kt f18908d = new C0402kt(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: e */
    public static final C0439lt f18909e = new C0439lt(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: f */
    public static final C0292ht f18910f = new C0292ht(Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: g */
    public static final C0365jt f18911g = new C0365jt(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: h */
    public static final C0402kt f18912h = new C0402kt(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: i */
    public static final C0439lt f18913i = new C0439lt(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: j */
    public static final bh1 f18914j = new bh1(-961237777, false, new C0044b3((byte) 17));

    /* JADX INFO: renamed from: k */
    public static final bh1 f18915k = new bh1(-17226674, false, new C0044b3((byte) 18));

    /* JADX INFO: renamed from: l */
    public static final bh1 f18916l = new bh1(492486623, false, new hm0((byte) 29));

    /* JADX INFO: renamed from: m */
    public static final bh1 f18917m = new bh1(-1412008877, false, new kh1((byte) 10));

    /* JADX INFO: renamed from: n */
    public static final bh1 f18918n = new bh1(-446195472, false, new kh1((byte) 11));

    /* JADX INFO: renamed from: o */
    public static final bh1 f18919o = new bh1(-273504754, false, new mh1((byte) 17));

    /* JADX INFO: renamed from: p */
    public static final bh1 f18920p = new bh1(-805313382, false, new qh1((byte) 4));

    /* JADX INFO: renamed from: q */
    public static final bh1 f18921q = new bh1(553976446, false, new ph1((byte) 13));

    /* JADX INFO: renamed from: r */
    public static final bh1 f18922r = new bh1(464409295, false, new ph1((byte) 14));

    /* JADX INFO: renamed from: s */
    public static final oc1 f18923s = oc1.f25187r;

    /* JADX INFO: renamed from: t */
    public static final oc1 f18924t = oc1.f25183n;

    /* JADX INFO: renamed from: u */
    public static final float f18925u = 0.1f;

    /* JADX INFO: renamed from: v */
    public static final oc1 f18926v = oc1.f25184o;

    /* JADX INFO: renamed from: w */
    public static final float f18927w = 0.38f;

    /* JADX INFO: renamed from: x */
    public static final float f18928x = 1.0f;

    /* JADX INFO: renamed from: y */
    public static final oc1 f18929y = oc1.f25181l;

    /* JADX INFO: renamed from: z */
    public static final StackTraceElement[] f18930z = new StackTraceElement[0];

    /* JADX INFO: renamed from: A */
    public static final de7 f18903A = new de7((byte) 3);

    /* JADX INFO: renamed from: B */
    public static final z59 f18904B = new z59((byte) 2);

    public /* synthetic */ l14(byte b) {
        this.f18931a = b;
    }

    /* JADX INFO: renamed from: A */
    public static void m6446A(q03 q03Var, ArrayList arrayList, LinkedHashMap linkedHashMap, e42 e42Var, float f, zw8 zw8Var, String str, String str2, float f2, float f3, int i, q03 q03Var2, int i2) {
        arrayList.add(new if1(f2, linkedHashMap, str, str2, e42Var, (i2 & 2048) != 0 ? q03Var : q03Var2, (i2 & 512) != 0 ? 356.0f : f3, f, zw8Var, (i2 & 1024) != 0 ? 2 : i));
    }

    /* JADX INFO: renamed from: B */
    public static final i80 m6447B(br3 br3Var, k93 k93Var, int i) {
        C0769up c0769up = (i & 2) != 0 ? tm1.f34372b : tm1.f34371a;
        ff7 ff7VarM217a = ab8.m217a((Context) k93Var.m6078j(AbstractC0097ck.f4513b));
        b80 b80Var = (b80) k93Var.m6078j(wr4.f39167a);
        k93Var.m6065c0(-1242991349);
        Trace.beginSection("rememberAsyncImagePainter");
        try {
            br3 br3VarM7511c = nh9.m7511c(br3Var, k93Var);
            nh9.m7514f(br3VarM7511c);
            c80 c80Var = new c80(ff7VarM217a, br3VarM7511c, b80Var);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (objM6051Q == c0769up2) {
                objM6051Q = new i80(c80Var);
                k93Var.m6083l0(objM6051Q);
            }
            i80 i80Var = (i80) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up2) {
                objM6051Q2 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q2);
            }
            i80Var.f14049t = (zo1) objM6051Q2;
            i80Var.f14050u = null;
            i80Var.f14051v = c0769up;
            i80Var.f14052w = (byte) 1;
            i80Var.f14053x = nh9.m7509a(k93Var);
            i80Var.m4912m(c80Var);
            k93Var.m6090p(false);
            return i80Var;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: C */
    public static final b89 m6448C(iv0 iv0Var, String str, k93 k93Var, int i) {
        int i2 = (i & 14) ^ 6;
        boolean z = (i2 > 4 && k93Var.m6070f(iv0Var)) || (i & 6) == 4;
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (z || objM6051Q == obj) {
            nd8 nd8VarM4155c = gm7.m4155c();
            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
            try {
                Object b89Var = new b89(iv0Var, null, str);
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                k93Var.m6083l0(b89Var);
                objM6051Q = b89Var;
            } catch (Throwable th) {
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                throw th;
            }
        }
        b89 b89Var2 = (b89) objM6051Q;
        if (iv0Var instanceof v18) {
            k93Var.m6065c0(-1357398105);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q2);
            }
            Object obj2 = (zo1) objM6051Q2;
            boolean zM6074h = k93Var.m6074h(obj2) | ((i2 > 4 && k93Var.m6070f(iv0Var)) || (i & 6) == 4);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h || objM6051Q3 == obj) {
                objM6051Q3 = new xw7(iv0Var, obj2, (byte) 21);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7542b(obj2, (y73) objM6051Q3, k93Var);
            v18 v18Var = (v18) iv0Var;
            Object value = v18Var.f36411k.getValue();
            Object value2 = v18Var.f36410j.getValue();
            boolean z2 = (i2 > 4 && k93Var.m6070f(iv0Var)) || (i & 6) == 4;
            Object objM6051Q4 = k93Var.m6051Q();
            if (z2 || objM6051Q4 == obj) {
                objM6051Q4 = new j27(iv0Var, null);
                k93Var.m6083l0(objM6051Q4);
            }
            ni0.m7558l(value, value2, (m83) objM6051Q4, k93Var);
            k93Var.m6090p(false);
        } else {
            k93Var.m6065c0(-1356407283);
            b89Var2.m956a(iv0Var.mo5300l1(), k93Var, 0);
            k93Var.m6090p(false);
        }
        boolean zM6070f = k93Var.m6070f(b89Var2);
        Object objM6051Q5 = k93Var.m6051Q();
        if (zM6070f || objM6051Q5 == obj) {
            objM6051Q5 = new c89(b89Var2, (byte) 1);
            k93Var.m6083l0(objM6051Q5);
        }
        ni0.m7542b(b89Var2, (y73) objM6051Q5, k93Var);
        return b89Var2;
    }

    /* JADX INFO: renamed from: D */
    public static final View m6449D(j32 j32Var) {
        if (!((nb5) j32Var).f23501i.f23514v) {
            sy3.m9965b("Cannot get View because the Modifier node is not currently attached.");
        }
        return we4.m11489a(C0823w5.m11355R(j32Var));
    }

    /* JADX INFO: renamed from: E */
    public static final void m6450E(p91 p91Var, String str) {
        String string;
        p91Var.getClass();
        String str2 = "in the polymorphic scope of '" + p91Var.m8338d() + '\'';
        if (str == null) {
            string = tc5.m10166i('.', "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbM7228p = ml1.m7228p("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            ml1.m7235w(sbM7228p, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbM7228p.append(p91Var.m8338d());
            sbM7228p.append("' has to be sealed and '@Serializable'.");
            string = sbM7228p.toString();
        }
        throw new m48(string);
    }

    /* JADX INFO: renamed from: F */
    public static final cb6 m6451F(r90 r90Var) {
        int i = r90Var == null ? -1 : ga0.f10753a[r90Var.ordinal()];
        if (i == -1) {
            return cb6.f4037k;
        }
        if (i == 1) {
            return cb6.f4038l;
        }
        if (i == 2) {
            return cb6.f4039m;
        }
        if (i == 3) {
            return cb6.f4040n;
        }
        if (i == 4) {
            return cb6.f4041o;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX INFO: renamed from: G */
    public static String m6452G(int i) {
        if (i == 0) {
            return "Clear";
        }
        if (i == 1) {
            return "Src";
        }
        if (i == 2) {
            return "Dst";
        }
        if (i == 3) {
            return "SrcOver";
        }
        if (i == 4) {
            return "DstOver";
        }
        if (i == 5) {
            return "SrcIn";
        }
        if (i == 6) {
            return "DstIn";
        }
        if (i == 7) {
            return "SrcOut";
        }
        if (i == 8) {
            return "DstOut";
        }
        if (i == 9) {
            return "SrcAtop";
        }
        if (i == 10) {
            return "DstAtop";
        }
        if (i == 11) {
            return "Xor";
        }
        if (i == 12) {
            return "Plus";
        }
        if (i == 13) {
            return "Modulate";
        }
        if (i == 14) {
            return "Screen";
        }
        if (i == 15) {
            return "Overlay";
        }
        if (i == 16) {
            return "Darken";
        }
        if (i == 17) {
            return "Lighten";
        }
        if (i == 18) {
            return "ColorDodge";
        }
        if (i == 19) {
            return "ColorBurn";
        }
        if (i == 20) {
            return "HardLight";
        }
        if (i == 21) {
            return "Softlight";
        }
        if (i == 22) {
            return "Difference";
        }
        if (i == 23) {
            return "Exclusion";
        }
        if (i == 24) {
            return "Multiply";
        }
        if (i == 25) {
            return "Hue";
        }
        if (i == 26) {
            return "Saturation";
        }
        if (i == 27) {
            return "Color";
        }
        return i == 28 ? "Luminosity" : "Unknown";
    }

    /* JADX INFO: renamed from: H */
    public static final b89 m6453H(Object obj, String str, k93 k93Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        Object objM6051Q = k93Var.m6051Q();
        C0769up c0769up = ti1.f33974a;
        if (objM6051Q == c0769up) {
            objM6051Q = new b89(new jf5(obj), null, str);
            k93Var.m6083l0(objM6051Q);
        }
        b89 b89Var = (b89) objM6051Q;
        b89Var.m956a(obj, k93Var, (i & 8) | 48 | (i & 14));
        Object objM6051Q2 = k93Var.m6051Q();
        if (objM6051Q2 == c0769up) {
            objM6051Q2 = new c89(b89Var, (byte) 0);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7542b(b89Var, (y73) objM6051Q2, k93Var);
        return b89Var;
    }

    /* JADX INFO: renamed from: a */
    public static C0585pr m6454a(float f) {
        return new C0585pr(Float.valueOf(f), kg3.f17821B, Float.valueOf(0.01f), 8);
    }

    /* JADX INFO: renamed from: b */
    public static final void m6455b(byte[] bArr, ob5 ob5Var, k93 k93Var, int i) {
        byte[] bArr2;
        ob5 ob5Var2;
        k93 k93Var2;
        bArr.getClass();
        k93Var.m6067d0(932528564);
        int i2 = (k93Var.m6074h(bArr) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            bArr2 = bArr;
            ob5Var2 = ob5Var;
            k93Var2 = k93Var;
            qr4.m8898a(bArr2, ec4.m2880a((dl8) bk8.f2855c.getValue(), new Object[0], k93Var), ob5Var2, k93Var2, (i2 & 14) | ((i2 << 3) & 896), 2040);
        } else {
            bArr2 = bArr;
            ob5Var2 = ob5Var;
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ce1(bArr2, ob5Var2, i, (byte) 5);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6456c(final pv3 pv3Var, final w73 w73Var, final w73 w73Var2, k93 k93Var, int i) {
        pv3Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(-230714028);
        int i2 = i | (k93Var.m6070f(pv3Var) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(w73Var2) ? 256 : 128);
        final byte b = 0;
        final byte b2 = 1;
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            long jM5801h = jo7.m5801h(4279900698L);
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objM6051Q = k93Var.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                objM6051Q = new nt3(pv3Var, w73Var, (byte) 0);
                k93Var.m6083l0(objM6051Q);
            }
            ld0.m6748a((w73) objM6051Q, e72.m2831y(-1182603764, new m83() { // from class: ot3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = b;
                    dc9 dc9Var = dc9.f5870a;
                    final pv3 pv3Var2 = pv3Var;
                    boolean z2 = false;
                    z2 = false;
                    final byte b4 = 1;
                    switch (b3) {
                        case 0:
                            k93 k93Var2 = (k93) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (!k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                                k93Var2.m6056W();
                            } else {
                                if (!pv3Var2.f27924f && !pv3Var2.f27923e) {
                                    z2 = true;
                                }
                                o99.m7873s(w73Var2, null, z2, null, null, null, e72.m2831y(-1819779089, new n83() { // from class: mt3
                                    @Override // p000.n83
                                    /* JADX INFO: renamed from: g */
                                    public final Object mo25g(Object obj3, Object obj4, Object obj5) {
                                        byte b5 = b4;
                                        dc9 dc9Var2 = dc9.f5870a;
                                        pv3 pv3Var3 = pv3Var2;
                                        switch (b5) {
                                            case 0:
                                                k93 k93Var3 = (k93) obj4;
                                                int iIntValue2 = ((Integer) obj5).intValue();
                                                ((du7) obj3).getClass();
                                                if (!k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                    k93Var3.m6056W();
                                                } else {
                                                    pw8.m8565b(ec4.m2880a((dl8) oj8.f25689y0.getValue(), new Object[0], k93Var3), null, pv3Var3.f27924f ? nv3.f24433a : bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 0, 0, 262010);
                                                }
                                                break;
                                            default:
                                                k93 k93Var4 = (k93) obj4;
                                                int iIntValue3 = ((Integer) obj5).intValue();
                                                ((du7) obj3).getClass();
                                                if (!k93Var4.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                    k93Var4.m6056W();
                                                } else if (!pv3Var3.f27924f) {
                                                    k93Var4.m6065c0(-756010097);
                                                    pw8.m8565b(ec4.m2880a((dl8) tk8.f34277f.getValue(), new Object[0], k93Var4), null, bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var4), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 384, 0, 262010);
                                                    k93Var4.m6090p(false);
                                                } else {
                                                    k93Var4.m6065c0(-756013625);
                                                    la7.m6675a(ob8.m7970n(lb5.f19503i, 18.0f), nv3.f24433a, 2.0f, 0L, 0, 0.0f, k93Var4, 390, 56);
                                                    k93Var4.m6090p(false);
                                                }
                                                break;
                                        }
                                        return dc9Var2;
                                    }
                                }, k93Var2), k93Var2, 805306368, 506);
                            }
                            break;
                        default:
                            k93 k93Var3 = (k93) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            if (!k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                k93Var3.m6056W();
                            } else {
                                boolean z3 = !pv3Var2.f27924f;
                                final byte b5 = z2 ? (byte) 1 : (byte) 0;
                                o99.m7873s(w73Var2, null, z3, null, null, null, e72.m2831y(1785356717, new n83() { // from class: mt3
                                    @Override // p000.n83
                                    /* JADX INFO: renamed from: g */
                                    public final Object mo25g(Object obj3, Object obj4, Object obj5) {
                                        byte b6 = b5;
                                        dc9 dc9Var2 = dc9.f5870a;
                                        pv3 pv3Var3 = pv3Var2;
                                        switch (b6) {
                                            case 0:
                                                k93 k93Var4 = (k93) obj4;
                                                int iIntValue3 = ((Integer) obj5).intValue();
                                                ((du7) obj3).getClass();
                                                if (!k93Var4.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                    k93Var4.m6056W();
                                                } else {
                                                    pw8.m8565b(ec4.m2880a((dl8) oj8.f25689y0.getValue(), new Object[0], k93Var4), null, pv3Var3.f27924f ? nv3.f24433a : bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var4), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 0, 0, 262010);
                                                }
                                                break;
                                            default:
                                                k93 k93Var5 = (k93) obj4;
                                                int iIntValue4 = ((Integer) obj5).intValue();
                                                ((du7) obj3).getClass();
                                                if (!k93Var5.m6053T(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                    k93Var5.m6056W();
                                                } else if (!pv3Var3.f27924f) {
                                                    k93Var5.m6065c0(-756010097);
                                                    pw8.m8565b(ec4.m2880a((dl8) tk8.f34277f.getValue(), new Object[0], k93Var5), null, bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var5, 384, 0, 262010);
                                                    k93Var5.m6090p(false);
                                                } else {
                                                    k93Var5.m6065c0(-756013625);
                                                    la7.m6675a(ob8.m7970n(lb5.f19503i, 18.0f), nv3.f24433a, 2.0f, 0L, 0, 0.0f, k93Var5, 390, 56);
                                                    k93Var5.m6090p(false);
                                                }
                                                break;
                                        }
                                        return dc9Var2;
                                    }
                                }, k93Var3), k93Var3, 805306368, 506);
                            }
                            break;
                    }
                    return dc9Var;
                }
            }, k93Var), null, e72.m2831y(-1872435254, new m83() { // from class: ot3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = b2;
                    dc9 dc9Var = dc9.f5870a;
                    final pv3 pv3Var2 = pv3Var;
                    boolean z2 = false;
                    z2 = false;
                    final byte b4 = 1;
                    switch (b3) {
                        case 0:
                            k93 k93Var2 = (k93) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (!k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                                k93Var2.m6056W();
                            } else {
                                if (!pv3Var2.f27924f && !pv3Var2.f27923e) {
                                    z2 = true;
                                }
                                o99.m7873s(w73Var, null, z2, null, null, null, e72.m2831y(-1819779089, new n83() { // from class: mt3
                                    @Override // p000.n83
                                    /* JADX INFO: renamed from: g */
                                    public final Object mo25g(Object obj3, Object obj4, Object obj5) {
                                        byte b6 = b4;
                                        dc9 dc9Var2 = dc9.f5870a;
                                        pv3 pv3Var3 = pv3Var2;
                                        switch (b6) {
                                            case 0:
                                                k93 k93Var4 = (k93) obj4;
                                                int iIntValue3 = ((Integer) obj5).intValue();
                                                ((du7) obj3).getClass();
                                                if (!k93Var4.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                    k93Var4.m6056W();
                                                } else {
                                                    pw8.m8565b(ec4.m2880a((dl8) oj8.f25689y0.getValue(), new Object[0], k93Var4), null, pv3Var3.f27924f ? nv3.f24433a : bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var4), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 0, 0, 262010);
                                                }
                                                break;
                                            default:
                                                k93 k93Var5 = (k93) obj4;
                                                int iIntValue4 = ((Integer) obj5).intValue();
                                                ((du7) obj3).getClass();
                                                if (!k93Var5.m6053T(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                    k93Var5.m6056W();
                                                } else if (!pv3Var3.f27924f) {
                                                    k93Var5.m6065c0(-756010097);
                                                    pw8.m8565b(ec4.m2880a((dl8) tk8.f34277f.getValue(), new Object[0], k93Var5), null, bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var5, 384, 0, 262010);
                                                    k93Var5.m6090p(false);
                                                } else {
                                                    k93Var5.m6065c0(-756013625);
                                                    la7.m6675a(ob8.m7970n(lb5.f19503i, 18.0f), nv3.f24433a, 2.0f, 0L, 0, 0.0f, k93Var5, 390, 56);
                                                    k93Var5.m6090p(false);
                                                }
                                                break;
                                        }
                                        return dc9Var2;
                                    }
                                }, k93Var2), k93Var2, 805306368, 506);
                            }
                            break;
                        default:
                            k93 k93Var3 = (k93) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            if (!k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                k93Var3.m6056W();
                            } else {
                                boolean z3 = !pv3Var2.f27924f;
                                final byte b5 = z2 ? (byte) 1 : (byte) 0;
                                o99.m7873s(w73Var, null, z3, null, null, null, e72.m2831y(1785356717, new n83() { // from class: mt3
                                    @Override // p000.n83
                                    /* JADX INFO: renamed from: g */
                                    public final Object mo25g(Object obj3, Object obj4, Object obj5) {
                                        byte b6 = b5;
                                        dc9 dc9Var2 = dc9.f5870a;
                                        pv3 pv3Var3 = pv3Var2;
                                        switch (b6) {
                                            case 0:
                                                k93 k93Var4 = (k93) obj4;
                                                int iIntValue3 = ((Integer) obj5).intValue();
                                                ((du7) obj3).getClass();
                                                if (!k93Var4.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                    k93Var4.m6056W();
                                                } else {
                                                    pw8.m8565b(ec4.m2880a((dl8) oj8.f25689y0.getValue(), new Object[0], k93Var4), null, pv3Var3.f27924f ? nv3.f24433a : bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var4), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 0, 0, 262010);
                                                }
                                                break;
                                            default:
                                                k93 k93Var5 = (k93) obj4;
                                                int iIntValue4 = ((Integer) obj5).intValue();
                                                ((du7) obj3).getClass();
                                                if (!k93Var5.m6053T(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                    k93Var5.m6056W();
                                                } else if (!pv3Var3.f27924f) {
                                                    k93Var5.m6065c0(-756010097);
                                                    pw8.m8565b(ec4.m2880a((dl8) tk8.f34277f.getValue(), new Object[0], k93Var5), null, bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var5, 384, 0, 262010);
                                                    k93Var5.m6090p(false);
                                                } else {
                                                    k93Var5.m6065c0(-756013625);
                                                    la7.m6675a(ob8.m7970n(lb5.f19503i, 18.0f), nv3.f24433a, 2.0f, 0L, 0, 0.0f, k93Var5, 390, 56);
                                                    k93Var5.m6090p(false);
                                                }
                                                break;
                                        }
                                        return dc9Var2;
                                    }
                                }, k93Var3), k93Var3, 805306368, 506);
                            }
                            break;
                    }
                    return dc9Var;
                }
            }, k93Var), kg3.f17835l, e72.m2831y(1387784807, new pt3(pv3Var, (byte) 0), k93Var), null, jM5801h, 0L, 0L, 0L, null, k93Var, 102435888, 0, 16020);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0618qn((byte) 16, i, pv3Var, w73Var, w73Var2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x012d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0134  */
    /* JADX WARN: Code duplicated, block: B:110:0x0157  */
    /* JADX WARN: Code duplicated, block: B:112:0x015a  */
    /* JADX WARN: Code duplicated, block: B:113:0x015c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0160  */
    /* JADX WARN: Code duplicated, block: B:116:0x0162  */
    /* JADX WARN: Code duplicated, block: B:119:0x0168  */
    /* JADX WARN: Code duplicated, block: B:120:0x016b  */
    /* JADX WARN: Code duplicated, block: B:122:0x016e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0171  */
    /* JADX WARN: Code duplicated, block: B:125:0x0175  */
    /* JADX WARN: Code duplicated, block: B:128:0x017a  */
    /* JADX WARN: Code duplicated, block: B:129:0x017f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0184  */
    /* JADX WARN: Code duplicated, block: B:132:0x0186  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:151:0x0216  */
    /* JADX WARN: Code duplicated, block: B:154:0x022f  */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0107  */
    /* JADX WARN: Code duplicated, block: B:92:0x010a  */
    /* JADX WARN: Code duplicated, block: B:96:0x011b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0124  */
    /* JADX WARN: Instruction removed from duplicated block: B:110:0x0157, please report this as an issue */
    /* JADX INFO: renamed from: d */
    public static final void m6457d(final Object obj, final String str, final ob5 ob5Var, y73 y73Var, y73 y73Var2, mx0 mx0Var, um1 um1Var, float f, fc1 fc1Var, int i, boolean z, ff7 ff7Var, k93 k93Var, final int i2, final int i3, final int i4) {
        int i5;
        um1 um1Var2;
        int i6;
        int i7;
        int i8;
        fc1 fc1Var2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z2;
        final y73 y73Var3;
        final y73 y73Var4;
        final mx0 mx0Var2;
        final int i16;
        final boolean z3;
        final ff7 ff7Var2;
        final um1 um1Var3;
        final fc1 fc1Var3;
        final float f2;
        hj7 hj7VarM6095u;
        y73 y73Var5;
        y73 y73Var6;
        um1 um1Var4;
        float f3;
        int i17;
        int i18;
        boolean z4;
        ff7 ff7VarM217a;
        int i19;
        y73 y73Var7;
        int i20;
        y73 y73Var8;
        boolean z5;
        float f4;
        um1 um1Var5;
        mx0 mx0Var3;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objM6051Q;
        k93Var.m6067d0(1447230170);
        if ((i2 & 6) == 0) {
            i5 = (k93Var.m6074h(obj) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= k93Var.m6070f(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        int i21 = i5 | 3072;
        int i22 = i4 & 16;
        if (i22 != 0) {
            i21 = i5 | 27648;
        } else if ((i2 & 24576) == 0) {
            i21 |= k93Var.m6074h(y73Var) ? 16384 : 8192;
        }
        int i23 = i4 & 32;
        if (i23 != 0) {
            i21 |= 196608;
        } else if ((i2 & 196608) == 0) {
            i21 |= k93Var.m6074h(y73Var2) ? 131072 : 65536;
        }
        int i24 = i21 | 1572864;
        int i25 = i4 & 128;
        if (i25 == 0) {
            if ((12582912 & i2) == 0) {
                um1Var2 = um1Var;
                i24 |= k93Var.m6070f(um1Var2) ? 8388608 : 4194304;
            }
            i6 = i4 & 256;
            if (i6 != 0) {
                i24 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (k93Var.m6064c(f)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i24 |= i7;
            }
            i8 = i4 & 512;
            if (i8 != 0) {
                i24 |= 805306368;
                fc1Var2 = fc1Var;
            } else {
                fc1Var2 = fc1Var;
                if ((i2 & 805306368) == 0) {
                    if (k93Var.m6070f(fc1Var2)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i24 |= i9;
                }
            }
            i10 = i24;
            if ((i4 & 1024) == 0 || !k93Var.m6066d(i)) {
                i11 = 2;
            } else {
                i11 = 4;
            }
            i12 = i3 | i11;
            i13 = i4 & 2048;
            if (i13 != 0) {
                if ((i3 & 48) == 0) {
                    if (k93Var.m6072g(z)) {
                        i14 = 32;
                    } else {
                        i14 = 16;
                    }
                    i12 |= i14;
                }
                i15 = i12 | 128;
                if ((306783379 & i10) == 306783378 || (i15 & 147) != 146) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (k93Var.m6053T(i10 & 1, z2)) {
                    k93Var.m6058Y();
                    if ((i2 & 1) != 0 || k93Var.m6036B()) {
                        if (i22 != 0) {
                            y73Var5 = null;
                        } else {
                            y73Var5 = y73Var;
                        }
                        if (i23 != 0) {
                            y73Var6 = null;
                        } else {
                            y73Var6 = y73Var2;
                        }
                        mx0 mx0Var4 = fv7.f10109n;
                        if (i25 != 0) {
                            um1Var4 = tm1.f34372b;
                        } else {
                            um1Var4 = um1Var2;
                        }
                        if (i6 != 0) {
                            f3 = 1.0f;
                        } else {
                            f3 = f;
                        }
                        fc1 fc1Var4 = i8 == 0 ? fc1Var2 : null;
                        if ((i4 & 1024) != 0) {
                            i17 = i15 & (-15);
                            i18 = 1;
                        } else {
                            i17 = i15;
                            i18 = i;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        ff7VarM217a = ab8.m217a((Context) k93Var.m6078j(AbstractC0097ck.f4513b));
                        boolean z9 = z4;
                        i19 = i18;
                        y73Var7 = y73Var5;
                        i20 = i17 & (-897);
                        fc1Var2 = fc1Var4;
                        y73Var8 = y73Var6;
                        z5 = z9;
                        f4 = f3;
                        um1Var5 = um1Var4;
                        mx0Var3 = mx0Var4;
                    } else {
                        k93Var.m6056W();
                        if ((i4 & 1024) != 0) {
                            i15 &= -15;
                        }
                        y73Var8 = y73Var2;
                        mx0Var3 = mx0Var;
                        f4 = f;
                        z5 = z;
                        ff7VarM217a = ff7Var;
                        i20 = i15 & (-897);
                        um1Var5 = um1Var2;
                        y73Var7 = y73Var;
                        i19 = i;
                    }
                    k93Var.m6091q();
                    if ((i10 & 7168) == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if ((57344 & i10) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z6 | z7 | ((i10 & 458752) == 131072);
                    objM6051Q = k93Var.m6051Q();
                    if (z8 || objM6051Q == ti1.f33974a) {
                        objM6051Q = new om3(y73Var7, y73Var8, (byte) 1);
                        k93Var.m6083l0(objM6051Q);
                    }
                    y73 y73Var9 = y73Var8;
                    ff7 ff7Var3 = ff7VarM217a;
                    x11.m11783b(obj, str, ff7Var3, ob5Var, (y73) objM6051Q, mx0Var3, um1Var5, f4, fc1Var2, i19, z5, k93Var, (i10 & 126) | ((i10 << 3) & 7168) | (i10 & 3670016) | (i10 & 29360128) | (i10 & 234881024) | (i10 & 1879048192), i20 & 126);
                    ff7Var2 = ff7Var3;
                    z3 = z5;
                    y73Var3 = y73Var7;
                    i16 = i19;
                    fc1Var3 = fc1Var2;
                    f2 = f4;
                    um1Var3 = um1Var5;
                    mx0Var2 = mx0Var3;
                    y73Var4 = y73Var9;
                } else {
                    k93Var.m6056W();
                    y73Var3 = y73Var;
                    y73Var4 = y73Var2;
                    mx0Var2 = mx0Var;
                    i16 = i;
                    z3 = z;
                    ff7Var2 = ff7Var;
                    um1Var3 = um1Var2;
                    fc1Var3 = fc1Var2;
                    f2 = f;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: xb4
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iM4828F = i15.m4828F(i2 | 1);
                            int iM4828F2 = i15.m4828F(i3);
                            l14.m6457d(obj, str, ob5Var, y73Var3, y73Var4, mx0Var2, um1Var3, f2, fc1Var3, i16, z3, ff7Var2, (k93) obj2, iM4828F, iM4828F2, i4);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i12 |= 48;
            i15 = i12 | 128;
            if ((306783379 & i10) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (k93Var.m6053T(i10 & 1, z2)) {
                k93Var.m6058Y();
                if ((i2 & 1) != 0) {
                    if (i22 != 0) {
                        y73Var5 = null;
                    } else {
                        y73Var5 = y73Var;
                    }
                    if (i23 != 0) {
                        y73Var6 = null;
                    } else {
                        y73Var6 = y73Var2;
                    }
                    mx0 mx0Var5 = fv7.f10109n;
                    if (i25 != 0) {
                        um1Var4 = tm1.f34372b;
                    } else {
                        um1Var4 = um1Var2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 1024) != 0) {
                        i17 = i15 & (-15);
                        i18 = 1;
                    } else {
                        i17 = i15;
                        i18 = i;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    ff7VarM217a = ab8.m217a((Context) k93Var.m6078j(AbstractC0097ck.f4513b));
                    boolean z10 = z4;
                    i19 = i18;
                    y73Var7 = y73Var5;
                    i20 = i17 & (-897);
                    fc1Var2 = fc1Var4;
                    y73Var8 = y73Var6;
                    z5 = z10;
                    f4 = f3;
                    um1Var5 = um1Var4;
                    mx0Var3 = mx0Var5;
                } else {
                    if (i22 != 0) {
                        y73Var5 = null;
                    } else {
                        y73Var5 = y73Var;
                    }
                    if (i23 != 0) {
                        y73Var6 = null;
                    } else {
                        y73Var6 = y73Var2;
                    }
                    mx0 mx0Var6 = fv7.f10109n;
                    if (i25 != 0) {
                        um1Var4 = tm1.f34372b;
                    } else {
                        um1Var4 = um1Var2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 1024) != 0) {
                        i17 = i15 & (-15);
                        i18 = 1;
                    } else {
                        i17 = i15;
                        i18 = i;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    ff7VarM217a = ab8.m217a((Context) k93Var.m6078j(AbstractC0097ck.f4513b));
                    boolean z11 = z4;
                    i19 = i18;
                    y73Var7 = y73Var5;
                    i20 = i17 & (-897);
                    fc1Var2 = fc1Var4;
                    y73Var8 = y73Var6;
                    z5 = z11;
                    f4 = f3;
                    um1Var5 = um1Var4;
                    mx0Var3 = mx0Var6;
                }
                k93Var.m6091q();
                if ((i10 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((57344 & i10) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z6 | z7 | ((i10 & 458752) == 131072);
                objM6051Q = k93Var.m6051Q();
                if (z8) {
                    objM6051Q = new om3(y73Var7, y73Var8, (byte) 1);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new om3(y73Var7, y73Var8, (byte) 1);
                    k93Var.m6083l0(objM6051Q);
                }
                y73 y73Var10 = y73Var8;
                ff7 ff7Var4 = ff7VarM217a;
                x11.m11783b(obj, str, ff7Var4, ob5Var, (y73) objM6051Q, mx0Var3, um1Var5, f4, fc1Var2, i19, z5, k93Var, (i10 & 126) | ((i10 << 3) & 7168) | (i10 & 3670016) | (i10 & 29360128) | (i10 & 234881024) | (i10 & 1879048192), i20 & 126);
                ff7Var2 = ff7Var4;
                z3 = z5;
                y73Var3 = y73Var7;
                i16 = i19;
                fc1Var3 = fc1Var2;
                f2 = f4;
                um1Var3 = um1Var5;
                mx0Var2 = mx0Var3;
                y73Var4 = y73Var10;
            } else {
                k93Var.m6056W();
                y73Var3 = y73Var;
                y73Var4 = y73Var2;
                mx0Var2 = mx0Var;
                i16 = i;
                z3 = z;
                ff7Var2 = ff7Var;
                um1Var3 = um1Var2;
                fc1Var3 = fc1Var2;
                f2 = f;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: xb4
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iM4828F = i15.m4828F(i2 | 1);
                        int iM4828F2 = i15.m4828F(i3);
                        l14.m6457d(obj, str, ob5Var, y73Var3, y73Var4, mx0Var2, um1Var3, f2, fc1Var3, i16, z3, ff7Var2, (k93) obj2, iM4828F, iM4828F2, i4);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i24 = i21 | 14155776;
        um1Var2 = um1Var;
        i6 = i4 & 256;
        if (i6 != 0) {
            i24 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (k93Var.m6064c(f)) {
                i7 = 67108864;
            } else {
                i7 = 33554432;
            }
            i24 |= i7;
        }
        i8 = i4 & 512;
        if (i8 != 0) {
            i24 |= 805306368;
            fc1Var2 = fc1Var;
        } else {
            fc1Var2 = fc1Var;
            if ((i2 & 805306368) == 0) {
                if (k93Var.m6070f(fc1Var2)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i24 |= i9;
            }
        }
        i10 = i24;
        if ((i4 & 1024) == 0) {
            i11 = 2;
        } else {
            i11 = 2;
        }
        i12 = i3 | i11;
        i13 = i4 & 2048;
        if (i13 != 0) {
            if ((i3 & 48) == 0) {
                if (k93Var.m6072g(z)) {
                    i14 = 32;
                } else {
                    i14 = 16;
                }
                i12 |= i14;
            }
            i15 = i12 | 128;
            if ((306783379 & i10) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (k93Var.m6053T(i10 & 1, z2)) {
                k93Var.m6058Y();
                if ((i2 & 1) != 0) {
                    if (i22 != 0) {
                        y73Var5 = null;
                    } else {
                        y73Var5 = y73Var;
                    }
                    if (i23 != 0) {
                        y73Var6 = null;
                    } else {
                        y73Var6 = y73Var2;
                    }
                    mx0 mx0Var7 = fv7.f10109n;
                    if (i25 != 0) {
                        um1Var4 = tm1.f34372b;
                    } else {
                        um1Var4 = um1Var2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 1024) != 0) {
                        i17 = i15 & (-15);
                        i18 = 1;
                    } else {
                        i17 = i15;
                        i18 = i;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    ff7VarM217a = ab8.m217a((Context) k93Var.m6078j(AbstractC0097ck.f4513b));
                    boolean z12 = z4;
                    i19 = i18;
                    y73Var7 = y73Var5;
                    i20 = i17 & (-897);
                    fc1Var2 = fc1Var4;
                    y73Var8 = y73Var6;
                    z5 = z12;
                    f4 = f3;
                    um1Var5 = um1Var4;
                    mx0Var3 = mx0Var7;
                } else {
                    if (i22 != 0) {
                        y73Var5 = null;
                    } else {
                        y73Var5 = y73Var;
                    }
                    if (i23 != 0) {
                        y73Var6 = null;
                    } else {
                        y73Var6 = y73Var2;
                    }
                    mx0 mx0Var8 = fv7.f10109n;
                    if (i25 != 0) {
                        um1Var4 = tm1.f34372b;
                    } else {
                        um1Var4 = um1Var2;
                    }
                    if (i6 != 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = f;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 1024) != 0) {
                        i17 = i15 & (-15);
                        i18 = 1;
                    } else {
                        i17 = i15;
                        i18 = i;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    ff7VarM217a = ab8.m217a((Context) k93Var.m6078j(AbstractC0097ck.f4513b));
                    boolean z13 = z4;
                    i19 = i18;
                    y73Var7 = y73Var5;
                    i20 = i17 & (-897);
                    fc1Var2 = fc1Var4;
                    y73Var8 = y73Var6;
                    z5 = z13;
                    f4 = f3;
                    um1Var5 = um1Var4;
                    mx0Var3 = mx0Var8;
                }
                k93Var.m6091q();
                if ((i10 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((57344 & i10) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z6 | z7 | ((i10 & 458752) == 131072);
                objM6051Q = k93Var.m6051Q();
                if (z8) {
                    objM6051Q = new om3(y73Var7, y73Var8, (byte) 1);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new om3(y73Var7, y73Var8, (byte) 1);
                    k93Var.m6083l0(objM6051Q);
                }
                y73 y73Var11 = y73Var8;
                ff7 ff7Var5 = ff7VarM217a;
                x11.m11783b(obj, str, ff7Var5, ob5Var, (y73) objM6051Q, mx0Var3, um1Var5, f4, fc1Var2, i19, z5, k93Var, (i10 & 126) | ((i10 << 3) & 7168) | (i10 & 3670016) | (i10 & 29360128) | (i10 & 234881024) | (i10 & 1879048192), i20 & 126);
                ff7Var2 = ff7Var5;
                z3 = z5;
                y73Var3 = y73Var7;
                i16 = i19;
                fc1Var3 = fc1Var2;
                f2 = f4;
                um1Var3 = um1Var5;
                mx0Var2 = mx0Var3;
                y73Var4 = y73Var11;
            } else {
                k93Var.m6056W();
                y73Var3 = y73Var;
                y73Var4 = y73Var2;
                mx0Var2 = mx0Var;
                i16 = i;
                z3 = z;
                ff7Var2 = ff7Var;
                um1Var3 = um1Var2;
                fc1Var3 = fc1Var2;
                f2 = f;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: xb4
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iM4828F = i15.m4828F(i2 | 1);
                        int iM4828F2 = i15.m4828F(i3);
                        l14.m6457d(obj, str, ob5Var, y73Var3, y73Var4, mx0Var2, um1Var3, f2, fc1Var3, i16, z3, ff7Var2, (k93) obj2, iM4828F, iM4828F2, i4);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i12 |= 48;
        i15 = i12 | 128;
        if ((306783379 & i10) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (k93Var.m6053T(i10 & 1, z2)) {
            k93Var.m6058Y();
            if ((i2 & 1) != 0) {
                if (i22 != 0) {
                    y73Var5 = null;
                } else {
                    y73Var5 = y73Var;
                }
                if (i23 != 0) {
                    y73Var6 = null;
                } else {
                    y73Var6 = y73Var2;
                }
                mx0 mx0Var9 = fv7.f10109n;
                if (i25 != 0) {
                    um1Var4 = tm1.f34372b;
                } else {
                    um1Var4 = um1Var2;
                }
                if (i6 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f;
                }
                if (i8 == 0) {
                }
                if ((i4 & 1024) != 0) {
                    i17 = i15 & (-15);
                    i18 = 1;
                } else {
                    i17 = i15;
                    i18 = i;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                ff7VarM217a = ab8.m217a((Context) k93Var.m6078j(AbstractC0097ck.f4513b));
                boolean z14 = z4;
                i19 = i18;
                y73Var7 = y73Var5;
                i20 = i17 & (-897);
                fc1Var2 = fc1Var4;
                y73Var8 = y73Var6;
                z5 = z14;
                f4 = f3;
                um1Var5 = um1Var4;
                mx0Var3 = mx0Var9;
            } else {
                if (i22 != 0) {
                    y73Var5 = null;
                } else {
                    y73Var5 = y73Var;
                }
                if (i23 != 0) {
                    y73Var6 = null;
                } else {
                    y73Var6 = y73Var2;
                }
                mx0 mx0Var10 = fv7.f10109n;
                if (i25 != 0) {
                    um1Var4 = tm1.f34372b;
                } else {
                    um1Var4 = um1Var2;
                }
                if (i6 != 0) {
                    f3 = 1.0f;
                } else {
                    f3 = f;
                }
                if (i8 == 0) {
                }
                if ((i4 & 1024) != 0) {
                    i17 = i15 & (-15);
                    i18 = 1;
                } else {
                    i17 = i15;
                    i18 = i;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                ff7VarM217a = ab8.m217a((Context) k93Var.m6078j(AbstractC0097ck.f4513b));
                boolean z15 = z4;
                i19 = i18;
                y73Var7 = y73Var5;
                i20 = i17 & (-897);
                fc1Var2 = fc1Var4;
                y73Var8 = y73Var6;
                z5 = z15;
                f4 = f3;
                um1Var5 = um1Var4;
                mx0Var3 = mx0Var10;
            }
            k93Var.m6091q();
            if ((i10 & 7168) == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            if ((57344 & i10) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z6 | z7 | ((i10 & 458752) == 131072);
            objM6051Q = k93Var.m6051Q();
            if (z8) {
                objM6051Q = new om3(y73Var7, y73Var8, (byte) 1);
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = new om3(y73Var7, y73Var8, (byte) 1);
                k93Var.m6083l0(objM6051Q);
            }
            y73 y73Var12 = y73Var8;
            ff7 ff7Var6 = ff7VarM217a;
            x11.m11783b(obj, str, ff7Var6, ob5Var, (y73) objM6051Q, mx0Var3, um1Var5, f4, fc1Var2, i19, z5, k93Var, (i10 & 126) | ((i10 << 3) & 7168) | (i10 & 3670016) | (i10 & 29360128) | (i10 & 234881024) | (i10 & 1879048192), i20 & 126);
            ff7Var2 = ff7Var6;
            z3 = z5;
            y73Var3 = y73Var7;
            i16 = i19;
            fc1Var3 = fc1Var2;
            f2 = f4;
            um1Var3 = um1Var5;
            mx0Var2 = mx0Var3;
            y73Var4 = y73Var12;
        } else {
            k93Var.m6056W();
            y73Var3 = y73Var;
            y73Var4 = y73Var2;
            mx0Var2 = mx0Var;
            i16 = i;
            z3 = z;
            ff7Var2 = ff7Var;
            um1Var3 = um1Var2;
            fc1Var3 = fc1Var2;
            f2 = f;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: xb4
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM4828F = i15.m4828F(i2 | 1);
                    int iM4828F2 = i15.m4828F(i3);
                    l14.m6457d(obj, str, ob5Var, y73Var3, y73Var4, mx0Var2, um1Var3, f2, fc1Var3, i16, z3, ff7Var2, (k93) obj2, iM4828F, iM4828F2, i4);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m6458e(b89 b89Var, y79 y79Var, Object obj, Object obj2, ev2 ev2Var, k93 k93Var, int i) {
        k93Var.m6067d0(867041821);
        int i2 = (k93Var.m6070f(b89Var) ? 4 : 2) | i | (k93Var.m6070f(y79Var) ? 32 : 16) | (k93Var.m6070f(obj) ? 256 : 128) | (k93Var.m6070f(obj2) ? 2048 : 1024) | (k93Var.m6070f(ev2Var) ? 16384 : 8192);
        if (!k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            k93Var.m6056W();
        } else if (b89Var.m963h()) {
            y79Var.m12500g(obj, obj2, ev2Var);
        } else {
            y79Var.m12501h(obj2, ev2Var, null, null);
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ek2(b89Var, y79Var, obj, obj2, ev2Var, i, (byte) 16);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final List m6459f(de7 de7Var, int i, int i2, ArrayList arrayList, be5 be5Var, int i3, int i4, int i5, boolean z, y73 y73Var) {
        int i6;
        be5 be5Var2;
        int i7;
        Object obj;
        int i8;
        if (de7Var == null || arrayList.isEmpty() || (i6 = be5Var.f2555b) == 0) {
            return wn2.f38991i;
        }
        int i9 = -1;
        int i10 = 0;
        if (i2 - i < 0 || i6 == 0) {
            be5Var2 = m04.f20637a;
        } else {
            s04 s04VarM7740D = nv4.m7740D(0, i6);
            int i11 = s04VarM7740D.f28185i;
            int i12 = s04VarM7740D.f28186j;
            int iM1124c = -1;
            if (i11 <= i12) {
                while (be5Var.m1124c(i11) <= i) {
                    iM1124c = be5Var.m1124c(i11);
                    if (i11 == i12) {
                        break;
                    }
                    i11++;
                }
            }
            if (iM1124c == -1) {
                be5Var2 = m04.f20637a;
            } else {
                be5 be5Var3 = m04.f20637a;
                be5Var2 = new be5(1);
                be5Var2.m1122a(iM1124c);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj2 = arrayList.get(i13);
            int index = ((oh4) obj2).getIndex();
            int[] iArr = be5Var.f2554a;
            int i14 = be5Var.f2555b;
            for (int i15 = i10; i15 < i14; i15++) {
                if (iArr[i15] == index) {
                    arrayList3.add(obj2);
                    break;
                }
            }
            i13++;
            i10 = 0;
        }
        int[] iArr2 = be5Var2.f2554a;
        int i16 = be5Var2.f2555b;
        int i17 = 0;
        while (i17 < i16) {
            int i18 = iArr2[i17];
            int size2 = arrayList.size();
            int i19 = 0;
            int i20 = 0;
            while (true) {
                if (i20 >= size2) {
                    i19 = i9;
                    break;
                }
                Object obj3 = arrayList.get(i20);
                i20++;
                if (((oh4) obj3).getIndex() == i18) {
                    break;
                }
                i19++;
            }
            oh4 oh4Var = i19 == i9 ? (oh4) y73Var.mo37c(Integer.valueOf(i18)) : (oh4) arrayList.remove(i19);
            int iM6272G = kg3.m6272G(oh4Var, z);
            if (i19 == i9) {
                i7 = Integer.MIN_VALUE;
            } else {
                long jMo2395g = oh4Var.mo2395g(0);
                i7 = (int) (z ? jMo2395g & 4294967295L : jMo2395g >> 32);
            }
            int size3 = arrayList3.size();
            int i21 = 0;
            while (true) {
                if (i21 >= size3) {
                    obj = null;
                    break;
                }
                obj = arrayList3.get(i21);
                if (((oh4) obj).getIndex() != i18) {
                    break;
                }
                i21++;
            }
            oh4 oh4Var2 = (oh4) obj;
            if (oh4Var2 != null) {
                long jMo2395g2 = oh4Var2.mo2395g(0);
                i8 = (int) (z ? jMo2395g2 & 4294967295L : jMo2395g2 >> 32);
            } else {
                i8 = Integer.MIN_VALUE;
            }
            int iMax = i7 == Integer.MIN_VALUE ? -i3 : Math.max(-i3, i7);
            if (i8 != Integer.MIN_VALUE) {
                iMax = Math.min(iMax, i8 - iM6272G);
            }
            oh4Var.mo2398j();
            oh4Var.mo2399k(iMax, 0, i4, i5);
            arrayList2.add(oh4Var);
            i17++;
            i9 = -1;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: g */
    public static final int m6460g(int i, kf5 kf5Var) {
        int i2 = kf5Var.f17778k - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            Object[] objArr = kf5Var.f17776i;
            int i5 = ((s14) objArr[i4]).f31423a;
            if (i5 != i) {
                if (i5 < i) {
                    i3 = i4 + 1;
                    if (i < ((s14) objArr[i3]).f31423a) {
                    }
                } else {
                    i2 = i4 - 1;
                }
            }
            return i4;
        }
        return i3;
    }

    /* JADX INFO: renamed from: i */
    public static final Long m6461i(qn3 qn3Var) {
        String strMo5733e = qn3Var.mo671a().mo5733e("Content-Length");
        if (strMo5733e != null) {
            return ul8.m10763a0(10, strMo5733e);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final an1 m6462j(qn3 qn3Var) {
        qn3Var.getClass();
        String strMo5733e = qn3Var.mo671a().mo5733e("Content-Type");
        if (strMo5733e == null) {
            return null;
        }
        an1 an1Var = an1.f1089n;
        return jo7.m5786I(strMo5733e);
    }

    /* JADX INFO: renamed from: k */
    public static final an1 m6463k(ho3 ho3Var) {
        ho3Var.getClass();
        String strM5291c1 = ho3Var.f13110c.m5291c1("Content-Type");
        if (strM5291c1 == null) {
            return null;
        }
        an1 an1Var = an1.f1089n;
        return jo7.m5786I(strM5291c1);
    }

    /* JADX INFO: renamed from: l */
    public static final void m6464l(ho3 ho3Var, an1 an1Var) {
        an1Var.getClass();
        ho3Var.f13110c.m5313y1("Content-Type", an1Var.toString());
    }

    /* JADX INFO: renamed from: m */
    public static final long m6465m(long j, ve2 ve2Var) {
        long j2;
        int iOrdinal = ve2Var.ordinal();
        if (iOrdinal == 2) {
            j2 = 1;
        } else if (iOrdinal == 3) {
            j2 = 1000;
        } else if (iOrdinal == 4) {
            j2 = 60000;
        } else if (iOrdinal == 5) {
            j2 = 3600000;
        } else {
            if (iOrdinal != 6) {
                fr2.m3613l(ve2Var, "Wrong unit for millisMultiplier: ");
                return 0L;
            }
            j2 = 86400000;
        }
        if (j == 0) {
            return 0L;
        }
        if (j == 1) {
            if (j2 <= 4611686018427387903L) {
                return j2;
            }
        } else if (j2 != 1) {
            int iNumberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(j)) - Long.numberOfLeadingZeros(j2);
            if (iNumberOfLeadingZeros < 63) {
                return j * j2;
            }
            if (iNumberOfLeadingZeros <= 63) {
                long j3 = j * j2;
                if (j3 <= 4611686018427387903L) {
                    return j3;
                }
            }
        } else if (j <= 4611686018427387903L) {
            return j;
        }
        return 4611686018427387903L;
    }

    /* JADX INFO: renamed from: n */
    public static final dq2 m6466n(String str, Enum[] enumArr, String[] strArr, Annotation[][] annotationArr) {
        enumArr.getClass();
        aq2 aq2Var = new aq2(enumArr.length, str);
        int length = enumArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            Enum r5 = enumArr[i];
            int i3 = i2 + 1;
            String strName = (String) r00.m9065Q(i2, strArr);
            if (strName == null) {
                strName = r5.name();
            }
            aq2Var.m8493l(strName, false);
            Annotation[] annotationArr2 = (Annotation[]) r00.m9065Q(i2, annotationArr);
            if (annotationArr2 != null) {
                for (Annotation annotation : annotationArr2) {
                    annotation.getClass();
                    int i4 = aq2Var.f27779d;
                    List[] listArr = aq2Var.f27781f;
                    List arrayList = listArr[i4];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                        listArr[aq2Var.f27779d] = arrayList;
                    }
                    arrayList.add(annotation);
                }
            }
            i++;
            i2 = i3;
        }
        dq2 dq2Var = new dq2(str, enumArr);
        dq2Var.f6510c = aq2Var;
        return dq2Var;
    }

    /* JADX INFO: renamed from: o */
    public static final u79 m6467o(b89 b89Var, l99 l99Var, String str, k93 k93Var, int i, int i2) {
        t79 t79Var;
        if ((i2 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean zM6070f = k93Var.m6070f(b89Var);
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (zM6070f || objM6051Q == obj) {
            objM6051Q = new u79(b89Var, l99Var, str);
            k93Var.m6083l0(objM6051Q);
        }
        u79 u79Var = (u79) objM6051Q;
        boolean zM6070f2 = k93Var.m6070f(b89Var) | k93Var.m6074h(u79Var);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6070f2 || objM6051Q2 == obj) {
            objM6051Q2 = new xw7(b89Var, u79Var, (byte) 20);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7542b(u79Var, (y73) objM6051Q2, k93Var);
        if (b89Var.m963h() && (t79Var = (t79) u79Var.f35262b.getValue()) != null) {
            b89 b89Var2 = u79Var.f35263c;
            t79Var.f33496i.m12500g(t79Var.f33498k.mo37c(b89Var2.m961f().mo6382b()), t79Var.f33498k.mo37c(b89Var2.m961f().mo6383d()), (ev2) t79Var.f33497j.mo37c(b89Var2.m961f()));
        }
        return u79Var;
    }

    /* JADX INFO: renamed from: p */
    public static final y79 m6468p(b89 b89Var, Object obj, Object obj2, ev2 ev2Var, l99 l99Var, k93 k93Var, int i) {
        boolean zM6070f = k93Var.m6070f(b89Var);
        Object objM6051Q = k93Var.m6051Q();
        Object obj3 = ti1.f33974a;
        if (zM6070f || objM6051Q == obj3) {
            nd8 nd8VarM4155c = gm7.m4155c();
            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
            try {
                AbstractC0476mt abstractC0476mt = (AbstractC0476mt) l99Var.f19430a.mo37c(obj2);
                abstractC0476mt.mo4704d();
                objM6051Q = new y79(b89Var, obj, abstractC0476mt, l99Var);
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                k93Var.m6083l0(objM6051Q);
            } catch (Throwable th) {
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                throw th;
            }
        }
        y79 y79Var = (y79) objM6051Q;
        m6458e(b89Var, y79Var, obj, obj2, ev2Var, k93Var, 0);
        boolean zM6070f2 = k93Var.m6070f(b89Var) | k93Var.m6070f(y79Var);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6070f2 || objM6051Q2 == obj3) {
            objM6051Q2 = new xw7(b89Var, y79Var, (byte) 22);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7542b(y79Var, (y73) objM6051Q2, k93Var);
        return y79Var;
    }

    /* JADX INFO: renamed from: q */
    public static final zz2 m6469q(zz2 zz2Var) {
        zz2 zz2VarM7376g = ((mz2) C0823w5.m11356S(zz2Var).getFocusOwner()).m7376g();
        if (zz2VarM7376g == null || !zz2VarM7376g.f23514v) {
            return null;
        }
        return zz2VarM7376g;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX INFO: renamed from: r */
    public static final Object m6470r(l41 l41Var, pn1 pn1Var) {
        Object objMo3912c;
        l41Var.getClass();
        Throwable thM6529b = l41Var.m6529b();
        if (thM6529b != null) {
            throw thM6529b;
        }
        if (l41Var.mo3915i()) {
            objMo3912c = l41Var.mo3912c(pn1Var);
            if (objMo3912c == ap1.f1423i) {
                return objMo3912c;
            }
        } else {
            t01 t01VarMo3913d = l41Var.mo3913d();
            t01VarMo3913d.getClass();
            t01VarMo3913d.mo285b();
            if (((int) t01VarMo3913d.f33168k) >= 1048576) {
                objMo3912c = l41Var.mo3912c(pn1Var);
                if (objMo3912c == ap1.f1423i) {
                    return objMo3912c;
                }
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: s */
    public static final uj7 m6471s(zz2 zz2Var) {
        im5 im5Var;
        if (zz2Var.f23514v && (im5Var = zz2Var.f23508p) != null) {
            be4 be4VarM11930E = C0863x8.m11930E(im5Var);
            if (!be4VarM11930E.mo639g()) {
                be4VarM11930E = null;
            }
            if (be4VarM11930E != null) {
                return zz2Var.m13182q1(be4VarM11930E);
            }
        }
        return uj7.f35798e;
    }

    /* JADX INFO: renamed from: t */
    public static final zz2 m6472t(zz2 zz2Var) {
        boolean z = zz2Var.f23501i.f23514v;
        if (z) {
            if (!z) {
                sy3.m9965b("visitChildren called on an unattached node");
            }
            kf5 kf5Var = new kf5(0, new nb5[16]);
            nb5 nb5Var = zz2Var.f23501i;
            nb5 nb5Var2 = nb5Var.f23506n;
            if (nb5Var2 == null) {
                C0823w5.m11371f(kf5Var, nb5Var);
            } else {
                kf5Var.m6248b(nb5Var2);
            }
            while (true) {
                int i = kf5Var.f17778k;
                if (i == 0) {
                    break;
                }
                nb5 nb5VarM11348K = (nb5) kf5Var.m6257k(i - 1);
                if ((nb5VarM11348K.f23504l & 1024) == 0) {
                    C0823w5.m11371f(kf5Var, nb5VarM11348K);
                } else {
                    while (nb5VarM11348K != null) {
                        if ((nb5VarM11348K.f23503k & 1024) != 0) {
                            kf5 kf5Var2 = null;
                            while (nb5VarM11348K != null) {
                                if (nb5VarM11348K instanceof zz2) {
                                    zz2 zz2Var2 = (zz2) nb5VarM11348K;
                                    if (zz2Var2.f23501i.f23514v) {
                                        int iOrdinal = zz2Var2.m13184s1().ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return zz2Var2;
                                        }
                                        if (iOrdinal != 3) {
                                            fr2.m3615n();
                                            return null;
                                        }
                                    }
                                } else if ((nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                                    int i2 = 0;
                                    for (nb5 nb5Var3 = ((k32) nb5VarM11348K).f17225x; nb5Var3 != null; nb5Var3 = nb5Var3.f23506n) {
                                        if ((nb5Var3.f23503k & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nb5VarM11348K = nb5Var3;
                                            } else {
                                                if (kf5Var2 == null) {
                                                    kf5Var2 = new kf5(0, new nb5[16]);
                                                }
                                                if (nb5VarM11348K != null) {
                                                    kf5Var2.m6248b(nb5VarM11348K);
                                                    nb5VarM11348K = null;
                                                }
                                                kf5Var2.m6248b(nb5Var3);
                                            }
                                        }
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                nb5VarM11348K = C0823w5.m11348K(kf5Var2);
                            }
                            break;
                        }
                        nb5VarM11348K = nb5VarM11348K.f23506n;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static final pr3 m6473u() {
        pr3 pr3Var = f18905C;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Filled.ChevronRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new oz5(10.0f, 6.0f));
        arrayList.add(new nz5(8.59f, 7.41f));
        arrayList.add(new nz5(13.17f, 12.0f));
        arrayList.add(new vz5(-4.58f, 4.59f));
        arrayList.add(new nz5(10.0f, 18.0f));
        arrayList.add(new vz5(6.0f, -6.0f));
        arrayList.add(kz5.f18863c);
        or3.m8122d(or3Var, arrayList, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f18905C = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: v */
    public static final ClipboardManager m6474v(va1 va1Var) {
        if (va1Var instanceof C0873xi) {
            return ((C0873xi) va1Var).f40340a.m2256k();
        }
        fr2.m3611j(wv8.m11686e("Extracting native reference is only supported from androidx.compose.ui.platform.AndroidClipboard instances but received ", fk7.m3566a(va1Var.getClass()).m8337c()));
        return null;
    }

    /* JADX INFO: renamed from: w */
    public static final void m6475w(qo1 qo1Var, Throwable th) {
        if (th instanceof i92) {
            th = ((i92) th).f14090i;
        }
        try {
            to1 to1Var = (to1) qo1Var.mo89O(ko3.f18360p);
            if (to1Var != null) {
                to1Var.mo2426u(qo1Var, th);
            } else {
                C0823w5.m11385v(qo1Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                kf2.m6228h(runtimeException, th);
                th = runtimeException;
            }
            C0823w5.m11385v(qo1Var, th);
        }
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m6476x(zz2 zz2Var) {
        te4 te4Var;
        im5 im5Var;
        te4 te4Var2;
        im5 im5Var2 = zz2Var.f23508p;
        return (im5Var2 == null || (te4Var = im5Var2.f14787C) == null || !te4Var.m10214L() || (im5Var = zz2Var.f23508p) == null || (te4Var2 = im5Var.f14787C) == null || !te4Var2.m10213K()) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    public static final ob5 m6477y(ob5 ob5Var, n83 n83Var) {
        return ob5Var.mo6714D(new de4(n83Var));
    }

    /* JADX INFO: renamed from: z */
    public static final sw8 m6478z(String str, e42 e42Var, k03 k03Var, float f, float f2, zw8 zw8Var, int i, zj7 zj7Var) {
        return zw8.m13150b(zw8Var, new C0699st(str), new lx8(bc1.f2451e, e42Var.mo852U(zj7Var.f43474i * f2), null, new k13(0), k03Var, qu4.m8963s(-0.035f, 8589934592L), null, null, 0, 0, e42Var.mo852U(zj7Var.f43474i * 1.08f * f2), null, 16645964), 2, false, i, ol1.m8072b(0, (int) (f * f2), 0, 0, 13), null, null, null, 1960);
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC0102a m6479h(Context context, Looper looper, dc1 dc1Var, Object obj, gc3 gc3Var, hc3 hc3Var) {
        byte b = this.f18931a;
        switch (b) {
            case 1:
                dc1Var.getClass();
                Integer num = (Integer) dc1Var.f5827m;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new w98(context, looper, dc1Var, bundle, gc3Var, hc3Var);
            case 2:
                throw ov6.m8181i(obj);
            case 3:
            case 4:
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
            default:
                fy9 fy9Var = (fy9) gc3Var;
                fy9 fy9Var2 = (fy9) hc3Var;
                switch (b) {
                    case 0:
                        context.getClass();
                        looper.getClass();
                        ((C0884xt) obj).getClass();
                        return new mq3(context, looper, 352, dc1Var, fy9Var, fy9Var2);
                    case 1:
                    case 2:
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                    case 3:
                        return new by9(context, looper, 449, dc1Var, fy9Var, fy9Var2);
                    case 4:
                        return new iz9(context, looper, dc1Var, (fr8) obj, fy9Var, fy9Var2);
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new pz9(context, looper, dc1Var, fy9Var, fy9Var2);
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        return new y1a(context, looper, 457, dc1Var, fy9Var, fy9Var2);
                }
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new vz9(context, looper, dc1Var, (uz9) obj, (fy9) gc3Var, (fy9) hc3Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new wz9(context, looper, dc1Var, (GoogleSignInOptions) obj, (fy9) gc3Var, (fy9) hc3Var);
        }
    }
}
