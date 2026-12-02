package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Parcelable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Node;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ka5 {

    /* JADX INFO: renamed from: a */
    public static pr3 f17532a;

    /* JADX INFO: renamed from: b */
    public static pr3 f17533b;

    /* JADX INFO: renamed from: c */
    public static pr3 f17534c;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: A */
    public static final Object m6112A(zs6 zs6Var, int i, ArrayList arrayList, zz1 zz1Var, fo7 fo7Var, pn1 pn1Var) throws Throwable {
        bt6 bt6Var;
        if (pn1Var instanceof bt6) {
            bt6Var = (bt6) pn1Var;
            int i2 = bt6Var.f3233n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bt6Var.f3233n = i2 - Integer.MIN_VALUE;
            } else {
                bt6Var = new bt6(pn1Var);
            }
        } else {
            bt6Var = new bt6(pn1Var);
        }
        Object objM6152z = bt6Var.f3232m;
        int i3 = bt6Var.f3233n;
        if (i3 == 0) {
            yy4.m12769w(objM6152z);
            bt6Var.f3231l = arrayList;
            bt6Var.f3233n = 1;
            objM6152z = m6152z(zs6Var, i, zz1Var, fo7Var, bt6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM6152z == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i3 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = bt6Var.f3231l;
            yy4.m12769w(objM6152z);
        }
        String str = (String) objM6152z;
        xk7 xk7Var = gl8.f11456a;
        str.getClass();
        arrayList.getClass();
        return gl8.f11456a.m12223e(str, new C0764uk(arrayList, (byte) 5));
    }

    /* JADX INFO: renamed from: B */
    public static final String m6113B(long j, String str) {
        String strValueOf;
        long j2 = j / 100;
        long j3 = j % 100;
        if (j3 == 0) {
            strValueOf = String.valueOf(j2);
        } else {
            strValueOf = j2 + "," + nl8.m7659u0(2, String.valueOf(j3));
        }
        return strValueOf + " " + str;
    }

    /* JADX INFO: renamed from: C */
    public static final ox5[] m6114C(nm2 nm2Var) {
        List listM2229J0 = d48.m2229J0(new zu2(new zu2(new q00(new pq9(nm2Var, null), (byte) 2), true, C0767un.f35907v), true, new gp9((byte) 4)));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listM2229J0) {
            int i2 = i + 1;
            if (i < 0) {
                zl5.m13018R();
                throw null;
            }
            nm2 nm2Var2 = (nm2) obj;
            float f = i;
            int size = listM2229J0.size() - 1;
            if (size < 1) {
                size = 1;
            }
            float f2 = f / size;
            String strM6136f = m6136f(nm2Var2, "offset");
            if (strM6136f != null) {
                f2 = Float.parseFloat(strM6136f);
            }
            String strM6136f2 = m6136f(nm2Var2, "color");
            ox5 ox5Var = strM6136f2 != null ? new ox5(Float.valueOf(f2), new bc1(jo7.m5799f(m6115D(strM6136f2)))) : null;
            if (ox5Var != null) {
                arrayList.add(ox5Var);
            }
            i = i2;
        }
        if (arrayList.isEmpty()) {
            String strM6136f3 = m6136f(nm2Var, "startColor");
            Integer numValueOf = strM6136f3 != null ? Integer.valueOf(m6115D(strM6136f3)) : null;
            String strM6136f4 = m6136f(nm2Var, "centerColor");
            Integer numValueOf2 = strM6136f4 != null ? Integer.valueOf(m6115D(strM6136f4)) : null;
            String strM6136f5 = m6136f(nm2Var, "endColor");
            Integer numValueOf3 = strM6136f5 != null ? Integer.valueOf(m6115D(strM6136f5)) : null;
            if (numValueOf != null) {
                arrayList.add(new ox5(Float.valueOf(0.0f), new bc1(jo7.m5799f(numValueOf.intValue()))));
            }
            if (numValueOf2 != null) {
                arrayList.add(new ox5(Float.valueOf(0.5f), new bc1(jo7.m5799f(numValueOf2.intValue()))));
            }
            if (numValueOf3 != null) {
                arrayList.add(new ox5(Float.valueOf(1.0f), new bc1(jo7.m5799f(numValueOf3.intValue()))));
            }
        }
        return (ox5[]) arrayList.toArray(new ox5[0]);
    }

    /* JADX INFO: renamed from: D */
    public static final int m6115D(String str) {
        int iM6937A;
        int i;
        if (!ul8.m10761Y(str, "#", false)) {
            fr2.m3611j("Invalid color value ".concat(str));
            return 0;
        }
        int length = str.length();
        if (length == 4) {
            iM6937A = lq4.m6937A(str.substring(1));
            i = ((iM6937A >> 8) & 15) * 1114112;
        } else {
            if (length != 5) {
                if (length == 7) {
                    return lq4.m6937A(str.substring(1)) | (-16777216);
                }
                if (length != 9) {
                    return -16777216;
                }
                return lq4.m6937A(str.substring(1));
            }
            iM6937A = lq4.m6937A(str.substring(1));
            i = (((iM6937A >> 12) & 15) * 285212672) | (((iM6937A >> 8) & 15) * 1114112);
        }
        return i | (((iM6937A >> 4) & 15) * 4352) | ((iM6937A & 15) * 17) | (-16777216);
    }

    /* JADX INFO: renamed from: E */
    public static final float m6116E(String str, e42 e42Var) {
        e42Var.getClass();
        if (str == null) {
            return 0.0f;
        }
        if (ul8.m10754R(str, "dp", false)) {
            return Float.parseFloat(nl8.m7662x0(str, "dp"));
        }
        if (ul8.m10754R(str, "px", false)) {
            return e42Var.mo858e0(Float.parseFloat(nl8.m7662x0(str, "px")));
        }
        px7.m8575l("value should ends with dp or px");
        return 0.0f;
    }

    /* JADX INFO: renamed from: F */
    public static final d78 m6117F(nm2 nm2Var) {
        Object next;
        String strM6136f;
        String nodeName;
        yu2 yu2Var = new yu2(new zu2(new q00(new pq9(nm2Var, null), (byte) 2), true, C0767un.f35908w));
        do {
            if (!yu2Var.hasNext()) {
                next = null;
                break;
            }
            next = yu2Var.next();
            nodeName = ((Node) ((nm2) next).f30433j).getNodeName();
            nodeName.getClass();
        } while (!nodeName.equals("gradient"));
        nm2 nm2Var2 = (nm2) next;
        if (nm2Var2 != null && (strM6136f = m6136f(nm2Var2, "type")) != null) {
            int iHashCode = strM6136f.hashCode();
            int i = 0;
            if (iHashCode != -1102672091) {
                if (iHashCode != -938579425) {
                    if (iHashCode == 109850348 && strM6136f.equals("sweep")) {
                        ox5[] ox5VarArrM6114C = m6114C(nm2Var2);
                        ox5[] ox5VarArr = (ox5[]) Arrays.copyOf(ox5VarArrM6114C, ox5VarArrM6114C.length);
                        String strM6136f2 = m6136f(nm2Var2, "centerX");
                        float f = strM6136f2 != null ? Float.parseFloat(strM6136f2) : 0.0f;
                        String strM6136f3 = m6136f(nm2Var2, "centerY");
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(strM6136f3 != null ? Float.parseFloat(strM6136f3) : 0.0f)) & 4294967295L);
                        ArrayList arrayList = new ArrayList(ox5VarArr.length);
                        for (ox5 ox5Var : ox5VarArr) {
                            bc1 bc1Var = (bc1) ox5Var.f26457j;
                            long j = bc1Var.f2457a;
                            arrayList.add(bc1Var);
                        }
                        int length = ox5VarArr.length;
                        ArrayList arrayList2 = new ArrayList(length);
                        while (i < length) {
                            arrayList2.add(Float.valueOf(((Number) ox5VarArr[i].f26456i).floatValue()));
                            i++;
                        }
                        return new hp8(jFloatToRawIntBits, arrayList, arrayList2);
                    }
                } else if (strM6136f.equals("radial")) {
                    ox5[] ox5VarArrM6114C2 = m6114C(nm2Var2);
                    ox5[] ox5VarArr2 = (ox5[]) Arrays.copyOf(ox5VarArrM6114C2, ox5VarArrM6114C2.length);
                    String strM6136f4 = m6136f(nm2Var2, "centerX");
                    float f2 = strM6136f4 != null ? Float.parseFloat(strM6136f4) : 0.0f;
                    String strM6136f5 = m6136f(nm2Var2, "centerY");
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(strM6136f5 != null ? Float.parseFloat(strM6136f5) : 0.0f)) & 4294967295L);
                    String strM6136f6 = m6136f(nm2Var2, "gradientRadius");
                    float f3 = strM6136f6 != null ? Float.parseFloat(strM6136f6) : 0.0f;
                    String strM6136f7 = m6136f(nm2Var2, "tileMode");
                    int iM6118G = strM6136f7 != null ? m6118G(strM6136f7) : 0;
                    ArrayList arrayList3 = new ArrayList(ox5VarArr2.length);
                    for (ox5 ox5Var2 : ox5VarArr2) {
                        bc1 bc1Var2 = (bc1) ox5Var2.f26457j;
                        long j2 = bc1Var2.f2457a;
                        arrayList3.add(bc1Var2);
                    }
                    int length2 = ox5VarArr2.length;
                    ArrayList arrayList4 = new ArrayList(length2);
                    while (i < length2) {
                        arrayList4.add(Float.valueOf(((Number) ox5VarArr2[i].f26456i).floatValue()));
                        i++;
                    }
                    return new yd7(arrayList3, arrayList4, jFloatToRawIntBits2, f3, iM6118G);
                }
            } else if (strM6136f.equals("linear")) {
                ox5[] ox5VarArrM6114C3 = m6114C(nm2Var2);
                ox5[] ox5VarArr3 = (ox5[]) Arrays.copyOf(ox5VarArrM6114C3, ox5VarArrM6114C3.length);
                String strM6136f8 = m6136f(nm2Var2, "startX");
                float f4 = strM6136f8 != null ? Float.parseFloat(strM6136f8) : 0.0f;
                String strM6136f9 = m6136f(nm2Var2, "startY");
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(strM6136f9 != null ? Float.parseFloat(strM6136f9) : 0.0f)) & 4294967295L);
                String strM6136f10 = m6136f(nm2Var2, "endX");
                float f5 = strM6136f10 != null ? Float.parseFloat(strM6136f10) : 0.0f;
                String strM6136f11 = m6136f(nm2Var2, "endY");
                long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(strM6136f11 != null ? Float.parseFloat(strM6136f11) : 0.0f)) & 4294967295L);
                String strM6136f12 = m6136f(nm2Var2, "tileMode");
                int iM6118G2 = strM6136f12 != null ? m6118G(strM6136f12) : 0;
                ArrayList arrayList5 = new ArrayList(ox5VarArr3.length);
                for (ox5 ox5Var3 : ox5VarArr3) {
                    bc1 bc1Var3 = (bc1) ox5Var3.f26457j;
                    long j3 = bc1Var3.f2457a;
                    arrayList5.add(bc1Var3);
                }
                int length3 = ox5VarArr3.length;
                ArrayList arrayList6 = new ArrayList(length3);
                while (i < length3) {
                    arrayList6.add(Float.valueOf(((Number) ox5VarArr3[i].f26456i).floatValue()));
                    i++;
                }
                return new oo4(arrayList5, arrayList6, jFloatToRawIntBits3, jFloatToRawIntBits4, iM6118G2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    public static final int m6118G(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1073910849) {
            if (iHashCode != -436781190) {
                if (iHashCode == 94742715 && str.equals("clamp")) {
                    return 0;
                }
            } else if (str.equals("repeated")) {
                return 1;
            }
        } else if (str.equals("mirror")) {
            return 2;
        }
        px7.m8575l("unknown tileMode: ".concat(str));
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0249  */
    /* JADX WARN: Code duplicated, block: B:137:0x024e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0258  */
    /* JADX WARN: Code duplicated, block: B:141:0x025d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0267  */
    /* JADX WARN: Code duplicated, block: B:147:0x0273  */
    /* JADX INFO: renamed from: H */
    public static final void m6119H(nm2 nm2Var, or3 or3Var, rg2 rg2Var) {
        ArrayList arrayList;
        int i;
        yu2 yu2Var;
        String str;
        int i2;
        o01 o01VarM6117F;
        o01 o01Var;
        o01 o01VarM6117F2;
        int i3;
        int i4;
        int i5;
        String strM6136f;
        float f;
        String strM6136f2;
        float f2;
        float f3;
        m11 m11Var;
        rg2 rg2Var2 = rg2Var;
        ArrayList arrayList2 = (ArrayList) rg2Var2.f30433j;
        int i6 = 1;
        yu2 yu2Var2 = new yu2(new zu2(new q00(new pq9(nm2Var, null), (byte) 2), true, C0767un.f35909x));
        while (yu2Var2.hasNext()) {
            nm2 nm2Var2 = (nm2) yu2Var2.next();
            String nodeName = ((Node) nm2Var2.f30433j).getNodeName();
            nodeName.getClass();
            int iHashCode = nodeName.hashCode();
            m11 m11Var2 = m11.f20662j;
            List list = wn2.f38991i;
            if (iHashCode != -1649314686) {
                if (iHashCode != 3433509) {
                    if (iHashCode == 98629247 && nodeName.equals("group")) {
                        String strM6136f3 = m6136f(nm2Var2, "name");
                        if (strM6136f3 == null) {
                            strM6136f3 = "";
                        }
                        String strM6136f4 = m6136f(nm2Var2, "rotation");
                        float f4 = strM6136f4 != null ? Float.parseFloat(strM6136f4) : 0.0f;
                        String strM6136f5 = m6136f(nm2Var2, "pivotX");
                        float f5 = strM6136f5 != null ? Float.parseFloat(strM6136f5) : 0.0f;
                        String strM6136f6 = m6136f(nm2Var2, "pivotY");
                        float f6 = strM6136f6 != null ? Float.parseFloat(strM6136f6) : 0.0f;
                        String strM6136f7 = m6136f(nm2Var2, "scaleX");
                        float f7 = strM6136f7 != null ? Float.parseFloat(strM6136f7) : 1.0f;
                        String strM6136f8 = m6136f(nm2Var2, "scaleY");
                        f3 = strM6136f8 != null ? Float.parseFloat(strM6136f8) : 1.0f;
                        String strM6136f9 = m6136f(nm2Var2, "translateX");
                        float f8 = strM6136f9 != null ? Float.parseFloat(strM6136f9) : 0.0f;
                        String strM6136f10 = m6136f(nm2Var2, "translateY");
                        float f9 = strM6136f10 != null ? Float.parseFloat(strM6136f10) : 0.0f;
                        int i7 = hi9.f12865a;
                        or3Var.m8123a(strM6136f3, f4, f5, f6, f7, f3, f8, f9, list);
                        arrayList2.add(m11.f20661i);
                        m6119H(nm2Var2, or3Var, rg2Var2);
                        do {
                            m11Var = (m11) xb1.m12025E0(arrayList2);
                            or3Var.m8126f();
                        } while (m11Var == m11Var2);
                    }
                } else if (nodeName.equals("path")) {
                    String strM6136f11 = m6136f(nm2Var2, "pathData");
                    int i8 = hi9.f12865a;
                    if (strM6136f11 != null) {
                        ep3 ep3Var = new ep3((byte) 21);
                        ep3Var.m3105S(strM6136f11);
                        ArrayList arrayList3 = (ArrayList) ep3Var.f8166j;
                        if (arrayList3 != null) {
                            list = arrayList3;
                        }
                    }
                    String strM6136f12 = m6136f(nm2Var2, "fillType");
                    if (strM6136f12 == null || strM6136f12.equals("nonZero")) {
                        i2 = 0;
                    } else {
                        if (!strM6136f12.equals("evenOdd")) {
                            px7.m8575l("unknown fillType: ".concat(strM6136f12));
                            return;
                        }
                        i2 = i6;
                    }
                    String strM6136f13 = m6136f(nm2Var2, "name");
                    str = strM6136f13 != null ? strM6136f13 : "";
                    String strM6136f14 = m6136f(nm2Var2, "fillColor");
                    if (strM6136f14 != null) {
                        o01VarM6117F = new te8(jo7.m5799f(m6115D(strM6136f14)));
                    } else {
                        nm2 nm2VarM6135e = m6135e(nm2Var2, "fillColor");
                        o01VarM6117F = nm2VarM6135e != null ? m6117F(nm2VarM6135e) : null;
                    }
                    String strM6136f15 = m6136f(nm2Var2, "fillAlpha");
                    float f10 = strM6136f15 != null ? Float.parseFloat(strM6136f15) : 1.0f;
                    String strM6136f16 = m6136f(nm2Var2, "strokeColor");
                    if (strM6136f16 != null) {
                        o01Var = o01VarM6117F;
                        o01VarM6117F2 = new te8(jo7.m5799f(m6115D(strM6136f16)));
                    } else {
                        o01Var = o01VarM6117F;
                        nm2 nm2VarM6135e2 = m6135e(nm2Var2, "strokeColor");
                        o01VarM6117F2 = nm2VarM6135e2 != null ? m6117F(nm2VarM6135e2) : null;
                    }
                    String strM6136f17 = m6136f(nm2Var2, "strokeAlpha");
                    float f11 = strM6136f17 != null ? Float.parseFloat(strM6136f17) : 1.0f;
                    String strM6136f18 = m6136f(nm2Var2, "strokeWidth");
                    float f12 = strM6136f18 != null ? Float.parseFloat(strM6136f18) : 1.0f;
                    String strM6136f19 = m6136f(nm2Var2, "strokeLineCap");
                    if (strM6136f19 == null) {
                        i3 = 0;
                    } else {
                        int iHashCode2 = strM6136f19.hashCode();
                        if (iHashCode2 != -894674659) {
                            if (iHashCode2 == 3035667) {
                                if (!strM6136f19.equals("butt")) {
                                }
                                i3 = 0;
                            } else if (iHashCode2 == 108704142 && strM6136f19.equals("round")) {
                                i3 = 1;
                            }
                            px7.m8575l("unknown strokeCap: ".concat(strM6136f19));
                            return;
                        }
                        if (!strM6136f19.equals("square")) {
                            px7.m8575l("unknown strokeCap: ".concat(strM6136f19));
                            return;
                        }
                        i3 = 2;
                    }
                    String strM6136f20 = m6136f(nm2Var2, "strokeLineJoin");
                    if (strM6136f20 != null) {
                        int iHashCode3 = strM6136f20.hashCode();
                        i4 = i3;
                        if (iHashCode3 != 93630586) {
                            if (iHashCode3 != 103906565) {
                                if (iHashCode3 == 108704142 && strM6136f20.equals("round")) {
                                    i5 = 1;
                                    strM6136f = m6136f(nm2Var2, "strokeMiterLimit");
                                    if (strM6136f != null) {
                                        f = Float.parseFloat(strM6136f);
                                    } else {
                                        f = 1.0f;
                                    }
                                    strM6136f2 = m6136f(nm2Var2, "trimPathStart");
                                    if (strM6136f2 != null) {
                                        f2 = Float.parseFloat(strM6136f2);
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    String strM6136f21 = m6136f(nm2Var2, "trimPathEnd");
                                    f3 = strM6136f21 != null ? Float.parseFloat(strM6136f21) : 1.0f;
                                    String strM6136f22 = m6136f(nm2Var2, "trimPathOffset");
                                    arrayList = arrayList2;
                                    i = 1;
                                    yu2Var = yu2Var2;
                                    or3Var.m8124c(f10, f11, f12, f, f2, f3, strM6136f22 != null ? Float.parseFloat(strM6136f22) : 0.0f, i2, i4, i5, o01Var, o01VarM6117F2, str, list);
                                }
                            } else if (!strM6136f20.equals("miter")) {
                            }
                            px7.m8575l("unknown strokeJoin: ".concat(strM6136f20));
                            return;
                        }
                        if (!strM6136f20.equals("bevel")) {
                            px7.m8575l("unknown strokeJoin: ".concat(strM6136f20));
                            return;
                        }
                        i5 = 2;
                        strM6136f = m6136f(nm2Var2, "strokeMiterLimit");
                        if (strM6136f != null) {
                            f = Float.parseFloat(strM6136f);
                        } else {
                            f = 1.0f;
                        }
                        strM6136f2 = m6136f(nm2Var2, "trimPathStart");
                        if (strM6136f2 != null) {
                            f2 = Float.parseFloat(strM6136f2);
                        } else {
                            f2 = 0.0f;
                        }
                        String strM6136f23 = m6136f(nm2Var2, "trimPathEnd");
                        if (strM6136f23 != null) {
                        }
                        String strM6136f24 = m6136f(nm2Var2, "trimPathOffset");
                        arrayList = arrayList2;
                        i = 1;
                        yu2Var = yu2Var2;
                        or3Var.m8124c(f10, f11, f12, f, f2, f3, strM6136f24 != null ? Float.parseFloat(strM6136f24) : 0.0f, i2, i4, i5, o01Var, o01VarM6117F2, str, list);
                    } else {
                        i4 = i3;
                    }
                    i5 = 0;
                    strM6136f = m6136f(nm2Var2, "strokeMiterLimit");
                    if (strM6136f != null) {
                        f = Float.parseFloat(strM6136f);
                    } else {
                        f = 1.0f;
                    }
                    strM6136f2 = m6136f(nm2Var2, "trimPathStart");
                    if (strM6136f2 != null) {
                        f2 = Float.parseFloat(strM6136f2);
                    } else {
                        f2 = 0.0f;
                    }
                    String strM6136f25 = m6136f(nm2Var2, "trimPathEnd");
                    if (strM6136f25 != null) {
                    }
                    String strM6136f26 = m6136f(nm2Var2, "trimPathOffset");
                    arrayList = arrayList2;
                    i = 1;
                    yu2Var = yu2Var2;
                    or3Var.m8124c(f10, f11, f12, f, f2, f3, strM6136f26 != null ? Float.parseFloat(strM6136f26) : 0.0f, i2, i4, i5, o01Var, o01VarM6117F2, str, list);
                }
                arrayList = arrayList2;
                i = i6;
                yu2Var = yu2Var2;
            } else {
                arrayList = arrayList2;
                i = i6;
                yu2Var = yu2Var2;
                if (nodeName.equals("clip-path")) {
                    String strM6136f27 = m6136f(nm2Var2, "name");
                    str = strM6136f27 != null ? strM6136f27 : "";
                    String strM6136f28 = m6136f(nm2Var2, "pathData");
                    int i9 = hi9.f12865a;
                    if (strM6136f28 != null) {
                        ep3 ep3Var2 = new ep3((byte) 21);
                        ep3Var2.m3105S(strM6136f28);
                        ArrayList arrayList4 = (ArrayList) ep3Var2.f8166j;
                        if (arrayList4 != null) {
                            list = arrayList4;
                        }
                    }
                    or3.m8121b(or3Var, str, list);
                    arrayList.add(m11Var2);
                }
            }
            arrayList2 = arrayList;
            yu2Var2 = yu2Var;
            i6 = i;
            rg2Var2 = rg2Var;
        }
    }

    /* JADX INFO: renamed from: I */
    public static final List m6120I(long j, pq3 pq3Var) {
        pe8 pe8Var;
        pq3Var.getClass();
        int iOrdinal = pq3Var.ordinal();
        if (iOrdinal == 0) {
            pe8Var = new pe8(j, 4539628425442398044L, 4.0f, 0.6f, 0.55f);
        } else {
            if (iOrdinal != 1) {
                fr2.m3615n();
                return null;
            }
            pe8Var = new pe8(j, 4539628425439042601L, 4.0f, 0.6f, 0.9f);
        }
        return zl5.m13004D(pe8Var);
    }

    /* JADX INFO: renamed from: J */
    public static final boolean m6121J(zz2 zz2Var, C0643ra c0643ra) {
        Object[] objArr = new zz2[16];
        if (!zz2Var.f23501i.f23514v) {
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
        int i = 0;
        while (true) {
            int i2 = kf5Var.f17778k;
            if (i2 == 0) {
                break;
            }
            nb5 nb5VarM11348K = (nb5) kf5Var.m6257k(i2 - 1);
            if ((nb5VarM11348K.f23504l & 1024) == 0) {
                C0823w5.m11371f(kf5Var, nb5VarM11348K);
            } else {
                while (nb5VarM11348K != null) {
                    if ((nb5VarM11348K.f23503k & 1024) != 0) {
                        kf5 kf5Var2 = null;
                        while (nb5VarM11348K != null) {
                            if (nb5VarM11348K instanceof zz2) {
                                zz2 zz2Var2 = (zz2) nb5VarM11348K;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length << 1)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = zz2Var2;
                                i = i3;
                            } else if ((nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                                int i4 = 0;
                                for (nb5 nb5Var3 = ((k32) nb5VarM11348K).f17225x; nb5Var3 != null; nb5Var3 = nb5Var3.f23506n) {
                                    if ((nb5Var3.f23503k & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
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
                                if (i4 != 1) {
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
        Arrays.sort(objArr, 0, i, c03.f3506j);
        int i5 = i - 1;
        if (i5 < objArr.length) {
            while (i5 >= 0) {
                zz2 zz2Var3 = (zz2) objArr[i5];
                if (l14.m6476x(zz2Var3) && m6137g(zz2Var3, c0643ra)) {
                    return true;
                }
                i5--;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public static final boolean m6122K(zz2 zz2Var, C0643ra c0643ra) {
        Object[] objArr = new zz2[16];
        if (!zz2Var.f23501i.f23514v) {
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
        int i = 0;
        while (true) {
            int i2 = kf5Var.f17778k;
            if (i2 == 0) {
                break;
            }
            nb5 nb5VarM11348K = (nb5) kf5Var.m6257k(i2 - 1);
            if ((nb5VarM11348K.f23504l & 1024) == 0) {
                C0823w5.m11371f(kf5Var, nb5VarM11348K);
            } else {
                while (nb5VarM11348K != null) {
                    if ((nb5VarM11348K.f23503k & 1024) != 0) {
                        kf5 kf5Var2 = null;
                        while (nb5VarM11348K != null) {
                            if (nb5VarM11348K instanceof zz2) {
                                zz2 zz2Var2 = (zz2) nb5VarM11348K;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length << 1)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = zz2Var2;
                                i = i3;
                            } else if ((nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                                int i4 = 0;
                                for (nb5 nb5Var3 = ((k32) nb5VarM11348K).f17225x; nb5Var3 != null; nb5Var3 = nb5Var3.f23506n) {
                                    if ((nb5Var3.f23503k & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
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
                                if (i4 != 1) {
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
        Arrays.sort(objArr, 0, i, c03.f3506j);
        for (int i5 = 0; i5 < i; i5++) {
            zz2 zz2Var3 = (zz2) objArr[i5];
            if (l14.m6476x(zz2Var3) && m6141o(zz2Var3, c0643ra)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L */
    public static final String m6123L(zs6 zs6Var, int i, k93 k93Var) {
        zs6 zs6Var2;
        zs6Var.getClass();
        zz1 zz1VarM3746d0 = fy4.m3746d0(tp7.f34510a, k93Var);
        Integer numValueOf = Integer.valueOf(i);
        Object objM6051Q = k93Var.m6051Q();
        C0769up c0769up = ti1.f33974a;
        if (objM6051Q == c0769up) {
            objM6051Q = new v96((byte) 25);
            k93Var.m6083l0(objM6051Q);
        }
        w73 w73Var = (w73) objM6051Q;
        boolean zM6070f = k93Var.m6070f(zs6Var) | k93Var.m6066d(i) | k93Var.m6074h(zz1VarM3746d0);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6070f || objM6051Q2 == c0769up) {
            zs6Var2 = zs6Var;
            bd1 bd1Var = new bd1(zs6Var2, i, zz1VarM3746d0, (nn1) null, (byte) 6);
            k93Var.m6083l0(bd1Var);
            objM6051Q2 = bd1Var;
        } else {
            zs6Var2 = zs6Var;
        }
        return (String) sd5.m9723I(zs6Var2, numValueOf, w73Var, (m83) objM6051Q2, k93Var).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX INFO: renamed from: M */
    public static final rz6 m6124M(qz6 qz6Var, xe9 xe9Var) {
        Long lValueOf;
        Integer num;
        String strConcat;
        qz6Var.getClass();
        if (xe9Var == null || !qz6Var.m9040a(xe9Var)) {
            return null;
        }
        l37 l37VarM9041b = qz6Var.m9041b(xe9Var);
        ay6 ay6Var = l37VarM9041b.f19050b;
        String str = ay6Var == ay6.f1843k ? "₴" : ay6Var.f1845i;
        long jM5436D = j15.m5436D(l37VarM9041b.f19049a * 100.0d);
        String strM6113B = m6113B(jM5436D, str);
        boolean z = qz6Var == qz6.f29608k;
        if (z && qz6.f29607j.m9040a(xe9Var)) {
            l37 l37Var = xe9Var.f40217b;
            if (l37Var.f19050b == l37VarM9041b.f19050b) {
                long jM5436D2 = j15.m5436D(l37Var.f19049a * 100.0d) * 12;
                lValueOf = Long.valueOf(jM5436D2);
                if (jM5436D2 <= jM5436D) {
                    lValueOf = null;
                }
            } else {
                lValueOf = null;
            }
        } else {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            int i = (int) (((jLongValue - jM5436D) * 100) / jLongValue);
            Integer numValueOf = Integer.valueOf(i);
            if (i <= 0) {
                numValueOf = null;
            }
            num = numValueOf;
        } else {
            num = null;
        }
        if (z) {
            long j = (jM5436D + 6) / 12;
            strConcat = j == 0 ? "<0,01 ".concat(str) : m6113B(j, str);
        } else {
            strConcat = null;
        }
        return new rz6(strM6113B, strConcat, qz6Var == qz6.f29609l ? jd4.m5641b(mc4.f21632c9, new Object[0]) : jd4.m5641b(mc4.f21847q8, new Object[0]), z ? jd4.m5641b(mc4.f21957x9, strM6113B) : null, lValueOf != null ? m6113B(lValueOf.longValue(), str) : null, num);
    }

    /* JADX INFO: renamed from: N */
    public static ja5 m6125N(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i = byteBufferDuplicate.getShort() & 65535;
        if (i > 100) {
            bf2.m1141l("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = byteBufferDuplicate.getInt();
                long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    ja5 ja5Var = new ja5();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    ja5Var.f8666l = byteBufferDuplicate;
                    ja5Var.f8663i = iPosition;
                    int i6 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    ja5Var.f8664j = i6;
                    ja5Var.f8665k = ((ByteBuffer) ja5Var.f8666l).getShort(i6);
                    return ja5Var;
                }
            }
        }
        bf2.m1141l("Cannot read metadata.");
        return null;
    }

    /* JADX INFO: renamed from: O */
    public static final byte[] m6126O(af8 af8Var, int i) {
        long j = i;
        if (j >= 0) {
            return m6127P(af8Var, i);
        }
        fr2.m3611j(ml1.m7222j(j, "byteCount (", ") < 0"));
        return null;
    }

    /* JADX INFO: renamed from: P */
    public static final byte[] m6127P(af8 af8Var, int i) {
        if (i == -1) {
            for (long j = 2147483647L; af8Var.mo285b().f33168k < 2147483647L && af8Var.mo286e(j); j <<= 1) {
            }
            if (af8Var.mo285b().f33168k >= 2147483647L) {
                throw new IllegalStateException(("Can't create an array of size " + af8Var.mo285b().f33168k).toString());
            }
            i = (int) af8Var.mo285b().f33168k;
        } else {
            af8Var.mo284V(i);
        }
        byte[] bArr = new byte[i];
        t01 t01VarMo285b = af8Var.mo285b();
        t01VarMo285b.getClass();
        long j2 = i;
        e65.m2791o(j2, 0L, j2);
        int i2 = 0;
        while (i2 < i) {
            int iM9975g = t01VarMo285b.m9975g(bArr, i2, i);
            if (iM9975g == -1) {
                throw new EOFException(tc5.m10169l("Source exhausted before reading ", i, " bytes. Only ", iM9975g, " bytes were read."));
            }
            i2 += iM9975g;
        }
        return bArr;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0198  */
    /* JADX WARN: Code duplicated, block: B:153:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x011b  */
    /* JADX WARN: Code duplicated, block: B:87:0x012a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0136 A[ADDED_TO_REGION, LOOP:6: B:89:0x0136->B:116:0x0182, LOOP_START, PHI: r13
  0x0136: PHI (r13v13 nb5) = (r13v7 nb5), (r13v14 nb5) binds: [B:88:0x0134, B:116:0x0182] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0138  */
    /* JADX WARN: Code duplicated, block: B:92:0x013e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0142  */
    /* JADX WARN: Code duplicated, block: B:97:0x0148  */
    /* JADX INFO: renamed from: Q */
    public static final boolean m6128Q(zz2 zz2Var, zz2 zz2Var2, int i, C0643ra c0643ra) {
        nb5 nb5Var;
        nb5 nb5Var2;
        te4 te4VarM11355R;
        C0288hp c0288hp;
        nb5 nb5VarM11348K;
        kf5 kf5Var;
        if (zz2Var.m13184s1() != uz2.f36306j) {
            fr2.m3619r("This function should only be used within a parent that has focus.");
            return false;
        }
        Object[] objArr = new zz2[16];
        if (!zz2Var.f23501i.f23514v) {
            sy3.m9965b("visitChildren called on an unattached node");
        }
        kf5 kf5Var2 = new kf5(0, new nb5[16]);
        nb5 nb5Var3 = zz2Var.f23501i;
        nb5 nb5Var4 = nb5Var3.f23506n;
        if (nb5Var4 == null) {
            C0823w5.m11371f(kf5Var2, nb5Var3);
        } else {
            kf5Var2.m6248b(nb5Var4);
        }
        int i2 = 0;
        while (true) {
            int i3 = kf5Var2.f17778k;
            nb5Var = null;
            if (i3 == 0) {
                break;
            }
            nb5 nb5VarM11348K2 = (nb5) kf5Var2.m6257k(i3 - 1);
            if ((nb5VarM11348K2.f23504l & 1024) == 0) {
                C0823w5.m11371f(kf5Var2, nb5VarM11348K2);
            } else {
                while (nb5VarM11348K2 != null) {
                    if ((nb5VarM11348K2.f23503k & 1024) != 0) {
                        kf5 kf5Var3 = null;
                        while (nb5VarM11348K2 != null) {
                            if (nb5VarM11348K2 instanceof zz2) {
                                zz2 zz2Var3 = (zz2) nb5VarM11348K2;
                                int i4 = i2 + 1;
                                if (objArr.length < i4) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i4, length << 1)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i2] = zz2Var3;
                                i2 = i4;
                            } else if ((nb5VarM11348K2.f23503k & 1024) != 0 && (nb5VarM11348K2 instanceof k32)) {
                                int i5 = 0;
                                for (nb5 nb5Var5 = ((k32) nb5VarM11348K2).f17225x; nb5Var5 != null; nb5Var5 = nb5Var5.f23506n) {
                                    if ((nb5Var5.f23503k & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            nb5VarM11348K2 = nb5Var5;
                                        } else {
                                            if (kf5Var3 == null) {
                                                kf5Var3 = new kf5(0, new nb5[16]);
                                            }
                                            if (nb5VarM11348K2 != null) {
                                                kf5Var3.m6248b(nb5VarM11348K2);
                                                nb5VarM11348K2 = null;
                                            }
                                            kf5Var3.m6248b(nb5Var5);
                                        }
                                    }
                                }
                                if (i5 != 1) {
                                }
                            }
                            nb5VarM11348K2 = C0823w5.m11348K(kf5Var3);
                        }
                        break;
                    }
                    nb5VarM11348K2 = nb5VarM11348K2.f23506n;
                }
            }
        }
        Arrays.sort(objArr, 0, i2, c03.f3506j);
        if (i != 1) {
            if (i != 2) {
                fr2.m3619r("This function should only be used for 1-D focus search");
                return false;
            }
            s04 s04VarM7740D = nv4.m7740D(0, i2);
            int i6 = s04VarM7740D.f28185i;
            int i7 = s04VarM7740D.f28186j;
            if (i6 <= i7) {
                boolean z = false;
                while (true) {
                    if (z) {
                        zz2 zz2Var4 = (zz2) objArr[i7];
                        if (l14.m6476x(zz2Var4) && m6137g(zz2Var4, c0643ra)) {
                            return true;
                        }
                    }
                    if (z14.m12812k(objArr[i7], zz2Var2)) {
                        z = true;
                    }
                    if (i7 == i6) {
                        break;
                    }
                    i7--;
                }
            }
            if (i != 1) {
                if (!zz2Var.f23501i.f23514v) {
                    sy3.m9965b("visitAncestors called on an unattached node");
                }
                nb5Var2 = zz2Var.f23501i.f23505m;
                te4VarM11355R = C0823w5.m11355R(zz2Var);
                loop5: while (te4VarM11355R != null) {
                    if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 1024) != 0) {
                        while (nb5Var2 != null) {
                            if ((nb5Var2.f23503k & 1024) != 0) {
                                nb5VarM11348K = nb5Var2;
                                kf5Var = null;
                                while (nb5VarM11348K != null) {
                                    if (nb5VarM11348K instanceof zz2) {
                                        nb5Var = nb5VarM11348K;
                                        break loop5;
                                    }
                                    if ((nb5VarM11348K.f23503k & 1024) == 0) {
                                    }
                                    nb5VarM11348K = C0823w5.m11348K(kf5Var);
                                }
                            }
                            nb5Var2 = nb5Var2.f23505m;
                        }
                    }
                    te4VarM11355R = te4VarM11355R.m10252u();
                    if (te4VarM11355R != null) {
                    }
                }
                if (nb5Var != null) {
                    return ((Boolean) c0643ra.mo37c(zz2Var)).booleanValue();
                }
            }
            return false;
        }
        s04 s04VarM7740D2 = nv4.m7740D(0, i2);
        int i8 = s04VarM7740D2.f28185i;
        int i9 = s04VarM7740D2.f28186j;
        if (i8 <= i9) {
            boolean z2 = false;
            while (true) {
                if (z2) {
                    zz2 zz2Var5 = (zz2) objArr[i8];
                    if (l14.m6476x(zz2Var5) && m6141o(zz2Var5, c0643ra)) {
                        return true;
                    }
                }
                if (z14.m12812k(objArr[i8], zz2Var2)) {
                    z2 = true;
                }
                if (i8 == i9) {
                    break;
                }
                i8++;
            }
        }
        if (i != 1 && zz2Var.m13181p1().f26510a) {
            if (!zz2Var.f23501i.f23514v) {
                sy3.m9965b("visitAncestors called on an unattached node");
            }
            nb5Var2 = zz2Var.f23501i.f23505m;
            te4VarM11355R = C0823w5.m11355R(zz2Var);
            loop5: while (te4VarM11355R != null) {
                if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 1024) != 0) {
                    while (nb5Var2 != null) {
                        if ((nb5Var2.f23503k & 1024) != 0) {
                            nb5VarM11348K = nb5Var2;
                            kf5Var = null;
                            while (nb5VarM11348K != null) {
                                if (nb5VarM11348K instanceof zz2) {
                                    nb5Var = nb5VarM11348K;
                                    break loop5;
                                }
                                if ((nb5VarM11348K.f23503k & 1024) == 0 && (nb5VarM11348K instanceof k32)) {
                                    int i10 = 0;
                                    for (nb5 nb5Var6 = ((k32) nb5VarM11348K).f17225x; nb5Var6 != null; nb5Var6 = nb5Var6.f23506n) {
                                        if ((nb5Var6.f23503k & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                nb5VarM11348K = nb5Var6;
                                            } else {
                                                if (kf5Var == null) {
                                                    kf5Var = new kf5(0, new nb5[16]);
                                                }
                                                if (nb5VarM11348K != null) {
                                                    kf5Var.m6248b(nb5VarM11348K);
                                                    nb5VarM11348K = null;
                                                }
                                                kf5Var.m6248b(nb5Var6);
                                            }
                                        }
                                    }
                                    if (i10 != 1) {
                                    }
                                }
                                nb5VarM11348K = C0823w5.m11348K(kf5Var);
                            }
                        }
                        nb5Var2 = nb5Var2.f23505m;
                    }
                }
                te4VarM11355R = te4VarM11355R.m10252u();
                nb5Var2 = (te4VarM11355R != null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
            }
            if (nb5Var != null) {
                return ((Boolean) c0643ra.mo37c(zz2Var)).booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: R */
    public static final Object m6129R(m83 m83Var, nn1 nn1Var) {
        bo8 bo8Var = new bo8(nn1Var, nn1Var.mo914q());
        return rq4.m9404v(bo8Var, true, bo8Var, m83Var);
    }

    /* JADX INFO: renamed from: S */
    public static final String m6130S(String str, String str2, String str3, String str4) {
        return tc5.m10173p(ml1.m7228p("Route ", str3, " could not find any NavType for argument ", str, " of type "), str2, " - typeMap received was ", str4);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0177  */
    /* JADX WARN: Code duplicated, block: B:105:0x018e  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:110:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:73:0x0113  */
    /* JADX WARN: Code duplicated, block: B:74:0x0115  */
    /* JADX WARN: Code duplicated, block: B:77:0x011d  */
    /* JADX WARN: Code duplicated, block: B:78:0x011f  */
    /* JADX WARN: Code duplicated, block: B:82:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0130  */
    /* JADX WARN: Code duplicated, block: B:84:0x0136  */
    /* JADX WARN: Code duplicated, block: B:88:0x0144  */
    /* JADX WARN: Code duplicated, block: B:89:0x0146  */
    /* JADX WARN: Code duplicated, block: B:94:0x0152  */
    /* JADX WARN: Code duplicated, block: B:97:0x016d  */
    /* JADX INFO: renamed from: a */
    public static final void m6131a(final String str, final ob5 ob5Var, final float f, y73 y73Var, final y73 y73Var2, k93 k93Var, final int i, final int i2) {
        int i3;
        y73 y73Var3;
        boolean z;
        final y73 y73Var4;
        hj7 hj7VarM6095u;
        int i4;
        boolean z2;
        Object objM6051Q;
        ef5 ef5Var;
        float f2;
        y73 y73Var5;
        jg8 jg8VarM8873b;
        boolean z3;
        Context context;
        boolean z4;
        boolean z5;
        boolean zM6072g;
        Object objM6051Q2;
        boolean z6;
        boolean z7;
        Object objM6051Q3;
        boolean z8;
        boolean z9;
        Object objM6051Q4;
        boolean zM6070f;
        Object objM6051Q5;
        ef5 ef5VarM4851u;
        boolean zM6070f2;
        Object objM6051Q6;
        int i5;
        k93Var.m6067d0(1781313581);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6064c(f) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                y73Var3 = y73Var;
                i3 |= k93Var.m6074h(y73Var3) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if (k93Var.m6074h(y73Var2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i3 & 1, z)) {
                if (i6 != 0) {
                    y73Var3 = null;
                }
                i4 = i3 & 14;
                if (i4 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objM6051Q = k93Var.m6051Q();
                Object obj = ti1.f33974a;
                if (z2 || objM6051Q == obj) {
                    objM6051Q = i15.m4847q(Boolean.FALSE);
                    k93Var.m6083l0(objM6051Q);
                }
                ef5Var = (ef5) objM6051Q;
                if (((Boolean) ef5Var.getValue()).booleanValue()) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                y73Var5 = y73Var3;
                jg8VarM8873b = AbstractC0622qr.m8873b(f2, x11.m11780Q(400, 0, null, 6), "photo_header_image", k93Var, 3120, 20);
                if (y73Var2 != null) {
                    k93Var.m6065c0(-1502553671);
                    ef5VarM4851u = i15.m4851u(y73Var2, k93Var);
                    zM6070f2 = k93Var.m6070f(jg8VarM8873b) | k93Var.m6070f(ef5VarM4851u);
                    objM6051Q6 = k93Var.m6051Q();
                    if (zM6070f2 || objM6051Q6 == obj) {
                        objM6051Q6 = new hr0(jg8VarM8873b, ef5VarM4851u, null, (byte) 3);
                        k93Var.m6083l0(objM6051Q6);
                    }
                    ni0.m7558l(str, jg8VarM8873b, (m83) objM6051Q6, k93Var);
                    z3 = false;
                    k93Var.m6090p(false);
                } else {
                    z3 = false;
                    k93Var.m6065c0(-1502373003);
                    k93Var.m6090p(false);
                }
                context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
                if (y73Var5 != null) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                boolean zM6070f3 = k93Var.m6070f(context);
                if (i4 == 4) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                zM6072g = zM6070f3 | z5 | k93Var.m6072g(z4);
                objM6051Q2 = k93Var.m6051Q();
                if (zM6072g || objM6051Q2 == obj) {
                    if (y73Var5 != null) {
                        objM6051Q2 = C0863x8.m11977x(context, str);
                    } else {
                        objM6051Q2 = str;
                    }
                    k93Var.m6083l0(objM6051Q2);
                }
                boolean zM6070f4 = k93Var.m6070f(jg8VarM8873b);
                if ((i3 & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                z7 = zM6070f4 | z6;
                objM6051Q3 = k93Var.m6051Q();
                if (!z7 || objM6051Q3 == obj) {
                    z8 = true;
                    objM6051Q3 = new ib3(jg8VarM8873b, f, (byte) 1);
                    k93Var.m6083l0(objM6051Q3);
                } else {
                    z8 = true;
                }
                ob5 ob5VarM12788B = z14.m12788B(ob5Var, (y73) objM6051Q3);
                boolean zM6070f5 = k93Var.m6070f(ef5Var);
                if ((i3 & 7168) != 2048) {
                    z8 = z3;
                }
                z9 = zM6070f5 | z8;
                objM6051Q4 = k93Var.m6051Q();
                if (z9 || objM6051Q4 == obj) {
                    objM6051Q4 = new C0275hc(y73Var5, ef5Var, (byte) 2);
                    k93Var.m6083l0(objM6051Q4);
                }
                y73 y73Var6 = (y73) objM6051Q4;
                zM6070f = k93Var.m6070f(ef5Var);
                objM6051Q5 = k93Var.m6051Q();
                if (zM6070f || objM6051Q5 == obj) {
                    objM6051Q5 = new a53(ef5Var, (byte) 29);
                    k93Var.m6083l0(objM6051Q5);
                }
                y73Var4 = y73Var5;
                l14.m6457d(objM6051Q2, null, ob5VarM12788B, y73Var6, (y73) objM6051Q5, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12582960, 0, 8008);
            } else {
                k93Var.m6056W();
                y73Var4 = y73Var3;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: u26
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        ka5.m6131a(str, ob5Var, f, y73Var4, y73Var2, (k93) obj2, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 3072;
        y73Var3 = y73Var;
        if ((i & 24576) == 0) {
            if (k93Var.m6074h(y73Var2)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i3 |= i5;
        }
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i3 & 1, z)) {
            if (i6 != 0) {
                y73Var3 = null;
            }
            i4 = i3 & 14;
            if (i4 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objM6051Q = k93Var.m6051Q();
            Object obj2 = ti1.f33974a;
            if (z2) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            ef5Var = (ef5) objM6051Q;
            if (((Boolean) ef5Var.getValue()).booleanValue()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            y73Var5 = y73Var3;
            jg8VarM8873b = AbstractC0622qr.m8873b(f2, x11.m11780Q(400, 0, null, 6), "photo_header_image", k93Var, 3120, 20);
            if (y73Var2 != null) {
                k93Var.m6065c0(-1502553671);
                ef5VarM4851u = i15.m4851u(y73Var2, k93Var);
                zM6070f2 = k93Var.m6070f(jg8VarM8873b) | k93Var.m6070f(ef5VarM4851u);
                objM6051Q6 = k93Var.m6051Q();
                if (zM6070f2) {
                    objM6051Q6 = new hr0(jg8VarM8873b, ef5VarM4851u, null, (byte) 3);
                    k93Var.m6083l0(objM6051Q6);
                } else {
                    objM6051Q6 = new hr0(jg8VarM8873b, ef5VarM4851u, null, (byte) 3);
                    k93Var.m6083l0(objM6051Q6);
                }
                ni0.m7558l(str, jg8VarM8873b, (m83) objM6051Q6, k93Var);
                z3 = false;
                k93Var.m6090p(false);
            } else {
                z3 = false;
                k93Var.m6065c0(-1502373003);
                k93Var.m6090p(false);
            }
            context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
            if (y73Var5 != null) {
                z4 = true;
            } else {
                z4 = z3;
            }
            boolean zM6070f6 = k93Var.m6070f(context);
            if (i4 == 4) {
                z5 = true;
            } else {
                z5 = z3;
            }
            zM6072g = zM6070f6 | z5 | k93Var.m6072g(z4);
            objM6051Q2 = k93Var.m6051Q();
            if (zM6072g) {
                if (y73Var5 != null) {
                    objM6051Q2 = C0863x8.m11977x(context, str);
                } else {
                    objM6051Q2 = str;
                }
                k93Var.m6083l0(objM6051Q2);
            } else {
                if (y73Var5 != null) {
                    objM6051Q2 = C0863x8.m11977x(context, str);
                } else {
                    objM6051Q2 = str;
                }
                k93Var.m6083l0(objM6051Q2);
            }
            boolean zM6070f7 = k93Var.m6070f(jg8VarM8873b);
            if ((i3 & 896) == 256) {
                z6 = true;
            } else {
                z6 = z3;
            }
            z7 = zM6070f7 | z6;
            objM6051Q3 = k93Var.m6051Q();
            if (z7) {
                z8 = true;
                objM6051Q3 = new ib3(jg8VarM8873b, f, (byte) 1);
                k93Var.m6083l0(objM6051Q3);
            } else {
                z8 = true;
                objM6051Q3 = new ib3(jg8VarM8873b, f, (byte) 1);
                k93Var.m6083l0(objM6051Q3);
            }
            ob5 ob5VarM12788B2 = z14.m12788B(ob5Var, (y73) objM6051Q3);
            boolean zM6070f8 = k93Var.m6070f(ef5Var);
            if ((i3 & 7168) != 2048) {
                z8 = z3;
            }
            z9 = zM6070f8 | z8;
            objM6051Q4 = k93Var.m6051Q();
            if (z9) {
                objM6051Q4 = new C0275hc(y73Var5, ef5Var, (byte) 2);
                k93Var.m6083l0(objM6051Q4);
            } else {
                objM6051Q4 = new C0275hc(y73Var5, ef5Var, (byte) 2);
                k93Var.m6083l0(objM6051Q4);
            }
            y73 y73Var7 = (y73) objM6051Q4;
            zM6070f = k93Var.m6070f(ef5Var);
            objM6051Q5 = k93Var.m6051Q();
            if (zM6070f) {
                objM6051Q5 = new a53(ef5Var, (byte) 29);
                k93Var.m6083l0(objM6051Q5);
            } else {
                objM6051Q5 = new a53(ef5Var, (byte) 29);
                k93Var.m6083l0(objM6051Q5);
            }
            y73Var4 = y73Var5;
            l14.m6457d(objM6051Q2, null, ob5VarM12788B2, y73Var7, (y73) objM6051Q5, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12582960, 0, 8008);
        } else {
            k93Var.m6056W();
            y73Var4 = y73Var3;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: u26
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    ka5.m6131a(str, ob5Var, f, y73Var4, y73Var2, (k93) obj3, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0133  */
    /* JADX WARN: Code duplicated, block: B:101:0x0139  */
    /* JADX WARN: Code duplicated, block: B:103:0x013d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0143  */
    /* JADX WARN: Code duplicated, block: B:106:0x0147  */
    /* JADX WARN: Code duplicated, block: B:107:0x014b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0150  */
    /* JADX WARN: Code duplicated, block: B:111:0x0153  */
    /* JADX WARN: Code duplicated, block: B:114:0x0159  */
    /* JADX WARN: Code duplicated, block: B:116:0x015f  */
    /* JADX WARN: Code duplicated, block: B:118:0x016c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0170  */
    /* JADX WARN: Code duplicated, block: B:121:0x0172  */
    /* JADX WARN: Code duplicated, block: B:123:0x0176  */
    /* JADX WARN: Code duplicated, block: B:124:0x0179  */
    /* JADX WARN: Code duplicated, block: B:127:0x0180  */
    /* JADX WARN: Code duplicated, block: B:128:0x0182  */
    /* JADX WARN: Code duplicated, block: B:131:0x0189 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x018b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0197  */
    /* JADX WARN: Code duplicated, block: B:136:0x0199  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:147:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:148:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:159:0x01ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:163:0x0214  */
    /* JADX WARN: Code duplicated, block: B:165:0x0218  */
    /* JADX WARN: Code duplicated, block: B:168:0x0227 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x022e  */
    /* JADX WARN: Code duplicated, block: B:173:0x024a  */
    /* JADX WARN: Code duplicated, block: B:175:0x024f  */
    /* JADX WARN: Code duplicated, block: B:178:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:179:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:182:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:183:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:186:0x0309  */
    /* JADX WARN: Code duplicated, block: B:187:0x030b  */
    /* JADX WARN: Code duplicated, block: B:190:0x033a  */
    /* JADX WARN: Code duplicated, block: B:192:0x033e  */
    /* JADX WARN: Code duplicated, block: B:193:0x0354  */
    /* JADX WARN: Code duplicated, block: B:197:0x0397  */
    /* JADX WARN: Code duplicated, block: B:200:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:203:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:205:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:206:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:210:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:211:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:214:0x03e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:218:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:242:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:245:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:246:0x0506  */
    /* JADX WARN: Code duplicated, block: B:248:0x051a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:250:0x051f  */
    /* JADX WARN: Code duplicated, block: B:253:0x0536  */
    /* JADX WARN: Code duplicated, block: B:255:0x0546  */
    /* JADX WARN: Code duplicated, block: B:256:0x0548  */
    /* JADX WARN: Code duplicated, block: B:259:0x0550 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:260:0x0552  */
    /* JADX WARN: Code duplicated, block: B:263:0x0572 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:264:0x0574  */
    /* JADX WARN: Code duplicated, block: B:266:0x059e  */
    /* JADX WARN: Code duplicated, block: B:269:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:272:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:275:0x060a  */
    /* JADX WARN: Code duplicated, block: B:276:0x060e  */
    /* JADX WARN: Code duplicated, block: B:279:0x0632  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:281:0x065d  */
    /* JADX WARN: Code duplicated, block: B:282:0x0661  */
    /* JADX WARN: Code duplicated, block: B:285:0x0691  */
    /* JADX WARN: Code duplicated, block: B:287:0x06a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:290:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:293:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:295:0x070e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:296:0x0710  */
    /* JADX WARN: Code duplicated, block: B:298:0x0722  */
    /* JADX WARN: Code duplicated, block: B:301:0x075e  */
    /* JADX WARN: Code duplicated, block: B:303:0x076e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:304:0x0770  */
    /* JADX WARN: Code duplicated, block: B:307:0x0785  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:310:0x079a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:311:0x079c  */
    /* JADX WARN: Code duplicated, block: B:313:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:315:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:318:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x007d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:55:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:84:0x0106  */
    /* JADX WARN: Code duplicated, block: B:85:0x0109  */
    /* JADX WARN: Code duplicated, block: B:90:0x011b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0123  */
    /* JADX WARN: Code duplicated, block: B:96:0x012c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0130  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX INFO: renamed from: b */
    public static final void m6132b(final String str, final long j, float f, final float f2, final float f3, ob5 ob5Var, float f4, float f5, pq3 pq3Var, ef5 ef5Var, y73 y73Var, y73 y73Var2, boolean z, k93 k93Var, final int i, final int i2, final int i3) {
        ob5 ob5Var2;
        int i4;
        float f6;
        int i5;
        float f7;
        int i6;
        int i7;
        int iOrdinal;
        int i8;
        int i9;
        ef5 ef5Var2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z2;
        final float f8;
        final y73 y73Var3;
        final y73 y73Var4;
        final boolean z3;
        final float f9;
        final ob5 ob5Var3;
        final float f10;
        final ef5 ef5Var3;
        final pq3 pq3Var2;
        k93 k93Var2;
        hj7 hj7VarM6095u;
        lb5 lb5Var;
        float f11;
        float f12;
        pq3 pq3Var3;
        ef5 ef5Var4;
        Object obj;
        y73 y73Var5;
        y73 y73Var6;
        boolean z4;
        int i23;
        boolean z5;
        Object objM6051Q;
        ef5 ef5Var5;
        boolean z6;
        Object objM6051Q2;
        Object objM6051Q3;
        ef5 ef5Var6;
        boolean z7;
        Object objM6051Q4;
        boolean z8;
        Object objM6051Q5;
        boolean z9;
        boolean zM6072g;
        Object objM6051Q6;
        ef5 ef5Var7;
        bc1 bc1Var;
        long j2;
        jg8 jg8VarM12565a;
        y73 y73Var7;
        pq3 pq3Var4;
        int i24;
        boolean z10;
        boolean z11;
        boolean z12;
        C0585pr c0585pr;
        boolean zM6072g2;
        Object objM6051Q7;
        Object obj2;
        Object x26Var;
        Object obj3;
        ef5 ef5Var8;
        float f13;
        ef5 ef5Var9;
        float f14;
        float f15;
        ef5 ef5Var10;
        float f16;
        jg8 jg8Var;
        k93 k93Var3;
        m07 m07Var;
        boolean z13;
        boolean zM6070f;
        Object objM6051Q8;
        Object obj4;
        boolean z14;
        Object objM6051Q9;
        ef5 ef5Var11;
        ef5 ef5Var12;
        lb5 lb5Var2;
        ob5 ob5VarM6765r;
        C0765ul c0765ul;
        boolean zM6074h;
        Object objM6051Q10;
        ob5 ob5VarM6764q;
        Object objM6051Q11;
        ob5 ob5VarM7311u;
        mx0 mx0Var;
        boolean z15;
        dc4 dc4Var;
        qh1 qh1Var;
        qh1 qh1Var2;
        qh1 qh1Var3;
        qh1 qh1Var4;
        float f17;
        float f18;
        boolean z16;
        Object obj5;
        y73 y73Var8;
        Object obj6;
        y73 y73Var9;
        boolean z17;
        y73 y73Var10;
        ?? r11;
        ef5 ef5Var13;
        boolean zM6070f2;
        Object objM6051Q12;
        boolean zM6070f3;
        Object objM6051Q13;
        boolean zM6070f4;
        Object objM6051Q14;
        boolean zM6070f5;
        Object objM6051Q15;
        boolean z18;
        boolean z19;
        Object objM6051Q16;
        boolean zM6074h2;
        Object objM6051Q17;
        Object objM6051Q18;
        k93 k93Var4 = k93Var;
        str.getClass();
        k93Var4.m6067d0(1637477638);
        int i25 = i | (k93Var4.m6070f(str) ? 4 : 2);
        int i26 = i3 & 32;
        if (i26 != 0) {
            i4 = i25 | 196608;
            ob5Var2 = ob5Var;
        } else {
            ob5Var2 = ob5Var;
            i4 = i25 | (k93Var4.m6070f(ob5Var2) ? 131072 : 65536);
        }
        int i27 = i3 & 64;
        if (i27 == 0) {
            if ((i & 1572864) == 0) {
                f6 = f4;
                i4 |= k93Var4.m6064c(f6) ? 1048576 : 524288;
            }
            i5 = i3 & 128;
            if (i5 != 0) {
                i4 |= 12582912;
                f7 = f5;
            } else {
                f7 = f5;
                if ((i & 12582912) == 0) {
                    if (k93Var4.m6064c(f7)) {
                        i6 = 8388608;
                    } else {
                        i6 = 4194304;
                    }
                    i4 |= i6;
                }
            }
            i7 = i3 & 256;
            if (i7 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (pq3Var == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = pq3Var.ordinal();
                }
                if (k93Var4.m6066d(iOrdinal)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i4 |= i8;
            }
            i9 = i3 & 512;
            if (i9 != 0) {
                i11 = i4 | 805306368;
                ef5Var2 = ef5Var;
            } else {
                ef5Var2 = ef5Var;
                if (k93Var4.m6070f(ef5Var2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i11 = i4 | i10;
            }
            i12 = i11;
            i13 = i3 & 1024;
            if (i13 != 0) {
                i15 = i2 | 6;
            } else {
                if (k93Var4.m6074h(y73Var)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i15 = i2 | i14;
            }
            i16 = i3 & 2048;
            if (i16 != 0) {
                if ((i2 & 48) == 0) {
                    if (k93Var4.m6074h(y73Var2)) {
                        i17 = 32;
                    } else {
                        i17 = 16;
                    }
                    i15 |= i17;
                }
                i18 = i15;
                i19 = i3 & 4096;
                if (i19 != 0) {
                    i21 = i18 | 384;
                } else {
                    i20 = i18;
                    if ((i2 & 384) == 0) {
                        if (k93Var4.m6072g(z)) {
                            i22 = 256;
                        } else {
                            i22 = 128;
                        }
                        i20 |= i22;
                    }
                    i21 = i20;
                }
                if ((i12 & 306783379) == 306783378 || (i21 & 147) != 146) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (k93Var4.m6053T(i12 & 1, z2)) {
                    lb5Var = lb5.f19503i;
                    if (i26 != 0) {
                        ob5Var2 = lb5Var;
                    }
                    if (i27 != 0) {
                        f11 = 0.44f;
                    } else {
                        f11 = f6;
                    }
                    if (i5 != 0) {
                        f12 = 0.77f;
                    } else {
                        f12 = f7;
                    }
                    if (i7 != 0) {
                        pq3Var3 = pq3.f27673i;
                    } else {
                        pq3Var3 = pq3Var;
                    }
                    if (i9 != 0) {
                        ef5Var4 = null;
                    } else {
                        ef5Var4 = ef5Var2;
                    }
                    obj = ti1.f33974a;
                    if (i13 != 0) {
                        objM6051Q18 = k93Var4.m6051Q();
                        if (objM6051Q18 == obj) {
                            objM6051Q18 = new xs5((byte) 19);
                            k93Var4.m6083l0(objM6051Q18);
                        }
                        y73Var5 = (y73) objM6051Q18;
                    } else {
                        y73Var5 = y73Var;
                    }
                    if (i16 != 0) {
                        y73Var6 = null;
                    } else {
                        y73Var6 = y73Var2;
                    }
                    if (i19 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    i23 = i12 & 14;
                    if (i23 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objM6051Q = k93Var4.m6051Q();
                    if (z5 || objM6051Q == obj) {
                        objM6051Q = i15.m4847q(null);
                        k93Var4.m6083l0(objM6051Q);
                    }
                    ef5Var5 = (ef5) objM6051Q;
                    if (i23 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objM6051Q2 = k93Var4.m6051Q();
                    if (z6 || objM6051Q2 == obj) {
                        objM6051Q2 = i15.m4847q(null);
                        k93Var4.m6083l0(objM6051Q2);
                    }
                    ef5 ef5Var14 = (ef5) objM6051Q2;
                    objM6051Q3 = k93Var4.m6051Q();
                    if (objM6051Q3 == obj) {
                        objM6051Q3 = i15.m4847q(new ib8(0L));
                        k93Var4.m6083l0(objM6051Q3);
                    }
                    ef5Var6 = (ef5) objM6051Q3;
                    if (i23 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objM6051Q4 = k93Var4.m6051Q();
                    if (z7 || objM6051Q4 == obj) {
                        objM6051Q4 = i15.m4847q(Boolean.FALSE);
                        k93Var4.m6083l0(objM6051Q4);
                    }
                    ef5 ef5Var15 = (ef5) objM6051Q4;
                    if (i23 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objM6051Q5 = k93Var4.m6051Q();
                    if (z8 || objM6051Q5 == obj) {
                        objM6051Q5 = l14.m6454a(0.0f);
                        k93Var4.m6083l0(objM6051Q5);
                    }
                    C0585pr c0585pr2 = (C0585pr) objM6051Q5;
                    e42 e42Var = (e42) k93Var4.m6078j(oj1.f25525h);
                    ce4 ce4Var = (ce4) k93Var4.m6078j(oj1.f25531n);
                    if (i23 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zM6072g = z9 | k93Var4.m6072g(false);
                    objM6051Q6 = k93Var4.m6051Q();
                    if (zM6072g || objM6051Q6 == obj) {
                        objM6051Q6 = i15.m4847q(new m07(null, null, 3));
                        k93Var4.m6083l0(objM6051Q6);
                    }
                    ef5Var7 = (ef5) objM6051Q6;
                    bc1Var = (bc1) ef5Var14.getValue();
                    if (bc1Var != null) {
                        j2 = bc1Var.f2457a;
                    } else {
                        j2 = j;
                    }
                    jg8VarM12565a = ya8.m12565a(j2, x11.m11780Q(500, 0, null, 6), "photo_header_continuation", k93Var, 432, 8);
                    lx5 lx5Var = (lx5) ef5Var5.getValue();
                    ib8 ib8Var = (ib8) ef5Var6.getValue();
                    long j3 = ib8Var.f14199a;
                    y73Var7 = y73Var6;
                    ob5 ob5Var4 = ob5Var2;
                    y73 y73Var11 = y73Var5;
                    pq3Var4 = pq3Var3;
                    Object[] objArr = {str, lx5Var, ib8Var, e42Var, ce4Var, new gb2(f), new gb2(f2), new gb2(f3), Float.valueOf(f11), Float.valueOf(f12), pq3Var4, new bc1(j), Boolean.FALSE};
                    boolean zM6070f6 = k93Var.m6070f(ef5Var5) | k93Var.m6070f(ef5Var14) | k93Var.m6070f(e42Var) | k93Var.m6066d(ce4Var.ordinal());
                    i24 = i12 & 234881024;
                    if (i24 == 67108864) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z20 = zM6070f6 | z10;
                    if ((i12 & 3670016) == 1048576) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z21 = z20 | z11;
                    if ((i12 & 29360128) == 8388608) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c0585pr = c0585pr2;
                    zM6072g2 = z21 | z12 | k93Var.m6072g(false) | k93Var.m6070f(ef5Var7) | k93Var.m6070f(ef5Var15) | k93Var.m6072g(false) | k93Var.m6074h(c0585pr) | k93Var.m6070f(jg8VarM12565a);
                    objM6051Q7 = k93Var.m6051Q();
                    if (zM6072g2) {
                        obj2 = obj;
                    } else {
                        obj2 = obj;
                        if (objM6051Q7 != obj2) {
                            f16 = f2;
                            obj3 = obj2;
                            ef5Var10 = ef5Var7;
                            jg8Var = jg8VarM12565a;
                            ef5Var8 = ef5Var5;
                            f13 = f11;
                            f15 = f12;
                            f14 = f3;
                            k93Var3 = k93Var;
                            x26Var = objM6051Q7;
                            ef5Var9 = ef5Var6;
                        }
                        ni0.m7562n(objArr, (m83) x26Var, k93Var3);
                        m07Var = (m07) ef5Var10.getValue();
                        if (m07Var.f20645b == null || !m07Var.f20644a.isEmpty()) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z13);
                        zM6070f = k93Var3.m6070f(ef5Var10) | k93Var3.m6074h(c0585pr);
                        objM6051Q8 = k93Var3.m6051Q();
                        if (zM6070f) {
                            obj4 = obj3;
                        } else {
                            obj4 = obj3;
                            if (objM6051Q8 != obj4) {
                            }
                            ni0.m7558l(str, boolValueOf, (m83) objM6051Q8, k93Var3);
                            if (i23 == 4) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            objM6051Q9 = k93Var3.m6051Q();
                            if (z14 || objM6051Q9 == obj4) {
                                objM6051Q9 = i15.m4847q(new ve3(0, 0, 0));
                                k93Var3.m6083l0(objM6051Q9);
                            }
                            ef5Var11 = (ef5) objM6051Q9;
                            if (ef5Var4 != null || ((lx5) ef5Var8.getValue()) == null) {
                                ef5Var12 = ef5Var4;
                                lb5Var2 = lb5Var;
                                k93Var3.m6065c0(1658139726);
                                k93Var3.m6090p(false);
                                ob5VarM6765r = lb5Var2;
                            } else {
                                k93Var3.m6065c0(-144802596);
                                k93Var3.m6061a0(1658101024, str);
                                dd3 dd3VarM4473a = hd3.m4473a(k93Var3);
                                dd3 dd3VarM4473a2 = hd3.m4473a(k93Var3);
                                Object objM6051Q19 = k93Var3.m6051Q();
                                if (objM6051Q19 == obj4) {
                                    objM6051Q19 = fy5.m3814c(-1, 6, null);
                                    k93Var3.m6083l0(objM6051Q19);
                                }
                                u71 u71Var = (u71) objM6051Q19;
                                y73Var11 = y73Var11;
                                ef5 ef5VarM4851u = i15.m4851u(y73Var11, k93Var3);
                                boolean zM6074h3 = k93Var3.m6074h(u71Var) | k93Var3.m6074h(dd3VarM4473a) | k93Var3.m6070f(ef5VarM4851u);
                                Object objM6051Q20 = k93Var3.m6051Q();
                                if (zM6074h3 || objM6051Q20 == obj4) {
                                    objM6051Q20 = new zs0((Object) u71Var, (Object) dd3VarM4473a, (Object) ef5VarM4851u, (nn1) null, (byte) 9, false);
                                    k93Var3.m6083l0(objM6051Q20);
                                }
                                vd4 vd4Var = dd3.f5886C;
                                ni0.m7558l(dd3VarM4473a, 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0467: INVOKE 
                                      (r11v26 'dd3VarM4473a' dd3)
                                      (r63v4 ?? I:??[OBJECT, ARRAY])
                                      (wrap m83:0x0463: CHECK_CAST (m83) (r2v73 'objM6051Q20' java.lang.Object))
                                      (r1v12 'k93Var3' k93)
                                     STATIC call: ni0.l(java.lang.Object, java.lang.Object, m83, k93):void A[MD:(java.lang.Object, java.lang.Object, m83, k93):void (m)] (LINE:1128) in method: ka5.b(java.lang.String, long, float, float, float, ob5, float, float, pq3, ef5, y73, y73, boolean, k93, int, int, int):void, file: classes.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r63v4 ??
                                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                    */
                                /*
                                    Method dump skipped, instruction units count: 2073
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: p000.ka5.m6132b(java.lang.String, long, float, float, float, ob5, float, float, pq3, ef5, y73, y73, boolean, k93, int, int, int):void");
                            }

                            /* JADX INFO: renamed from: c */
                            public static co8 m6133c() {
                                return new co8(null);
                            }

                            /*  JADX ERROR: Type inference failed
                                jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 28621. Try increasing type updates limit count.
                                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
                                */
                            /* JADX INFO: renamed from: d */
                            public static final void m6134d(p000.d39 r126, p000.c29 r127, p000.qz2 r128, p000.w73 r129, p000.y73 r130, p000.w73 r131, p000.ob5 r132, p000.k93 r133, int r134) {
                                /*
                                    Method dump skipped, instruction units count: 2862
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: p000.ka5.m6134d(d39, c29, qz2, w73, y73, w73, ob5, k93, int):void");
                            }

                            /* JADX INFO: renamed from: e */
                            public static final nm2 m6135e(nm2 nm2Var, String str) {
                                String strLookupPrefix = ((Node) nm2Var.f30433j).lookupPrefix("http://schemas.android.com/apk/res/android");
                                strLookupPrefix.getClass();
                                Object obj = null;
                                yu2 yu2Var = new yu2(new zu2(new q00(new pq9(nm2Var, null), (byte) 2), true, C0767un.f35906u));
                                while (yu2Var.hasNext()) {
                                    Object next = yu2Var.next();
                                    nm2 nm2Var2 = (nm2) next;
                                    String namespaceURI = ((Node) nm2Var2.f30433j).getNamespaceURI();
                                    namespaceURI.getClass();
                                    if (namespaceURI.equals("http://schemas.android.com/aapt")) {
                                        String localName = ((Node) nm2Var2.f30433j).getLocalName();
                                        localName.getClass();
                                        if (localName.equals("attr")) {
                                            String attribute = nm2Var2.f24053l.getAttribute("name");
                                            attribute.getClass();
                                            if (attribute.equals(strLookupPrefix + ":" + str)) {
                                                obj = next;
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                                return (nm2) obj;
                            }

                            /* JADX INFO: renamed from: f */
                            public static final String m6136f(nm2 nm2Var, String str) {
                                nm2Var.getClass();
                                String attributeNS = nm2Var.f24053l.getAttributeNS("http://schemas.android.com/apk/res/android", str);
                                attributeNS.getClass();
                                if (nl8.m7654p0(attributeNS)) {
                                    return null;
                                }
                                return attributeNS;
                            }

                            /* JADX WARN: Code duplicated, block: B:37:0x0075 A[RETURN] */
                            /* JADX INFO: renamed from: g */
                            public static final boolean m6137g(zz2 zz2Var, C0643ra c0643ra) {
                                int iOrdinal = zz2Var.m13184s1().ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        zz2 zz2VarM6472t = l14.m6472t(zz2Var);
                                        if (zz2VarM6472t == null) {
                                            fr2.m3619r("ActiveParent must have a focusedChild");
                                            return false;
                                        }
                                        int iOrdinal2 = zz2VarM6472t.m13184s1().ordinal();
                                        if (iOrdinal2 != 0) {
                                            if (iOrdinal2 == 1) {
                                                if (m6137g(zz2VarM6472t, c0643ra) || m6142p(zz2Var, zz2VarM6472t, 2, c0643ra) || (zz2VarM6472t.m13181p1().f26510a && ((Boolean) c0643ra.mo37c(zz2VarM6472t)).booleanValue())) {
                                                    return true;
                                                }
                                                return false;
                                            }
                                            if (iOrdinal2 != 2) {
                                                if (iOrdinal2 != 3) {
                                                    fr2.m3615n();
                                                    return false;
                                                }
                                                fr2.m3619r("ActiveParent must have a focusedChild");
                                                return false;
                                            }
                                        }
                                        return m6142p(zz2Var, zz2VarM6472t, 2, c0643ra);
                                    }
                                    if (iOrdinal != 2) {
                                        if (iOrdinal != 3) {
                                            fr2.m3615n();
                                            return false;
                                        }
                                        if (!m6121J(zz2Var, c0643ra)) {
                                            if (!(zz2Var.m13181p1().f26510a ? ((Boolean) c0643ra.mo37c(zz2Var)).booleanValue() : false)) {
                                                return false;
                                            }
                                        }
                                        return true;
                                    }
                                }
                                return m6121J(zz2Var, c0643ra);
                            }

                            /* JADX INFO: renamed from: h */
                            public static final jj5 m6138h(g48 g48Var, Map map) {
                                Object next;
                                jj5 jj5Var;
                                boolean zEquals;
                                Iterator it = map.keySet().iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    b74 b74Var = (b74) next;
                                    g48Var.getClass();
                                    b74Var.getClass();
                                    if (g48Var.mo3925c() != b74Var.mo926a()) {
                                        zEquals = false;
                                    } else {
                                        a74 a74VarM11167D = vz4.m11167D(l14.f18903A, b74Var);
                                        if (a74VarM11167D == null) {
                                            fr2.m3612k(g48Var.mo3220a(), "]. If applicable, custom KSerializers for custom and third-party KType is currently not supported when declared directly on a class field via @Serializable(with = ...). Please use @Serializable or @Serializable(with = ...) on the class or object declaration.", "Cannot find KSerializer for [");
                                            return null;
                                        }
                                        zEquals = g48Var.equals(a74VarM11167D.mo24e());
                                    }
                                } while (!zEquals);
                                b74 b74Var2 = (b74) next;
                                jj5 j14Var = b74Var2 != null ? (jj5) map.get(b74Var2) : null;
                                if (j14Var == null) {
                                    j14Var = null;
                                }
                                za9 za9Var = za9.f43101r;
                                if (j14Var == null) {
                                    g48Var.getClass();
                                    switch (qp4.m8837F(g48Var).ordinal()) {
                                        case 0:
                                            jj5Var = jj5.f16315b;
                                            j14Var = jj5Var;
                                            break;
                                        case 1:
                                            jj5Var = o99.f25049k;
                                            j14Var = jj5Var;
                                            break;
                                        case 2:
                                            jj5Var = jj5.f16324k;
                                            j14Var = jj5Var;
                                            break;
                                        case 3:
                                            jj5Var = o99.f25050l;
                                            j14Var = jj5Var;
                                            break;
                                        case 4:
                                            jj5Var = o99.f25051m;
                                            j14Var = jj5Var;
                                            break;
                                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                                            jj5Var = o99.f25052n;
                                            j14Var = jj5Var;
                                            break;
                                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                            jj5Var = jj5.f16321h;
                                            j14Var = jj5Var;
                                            break;
                                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                                            jj5Var = o99.f25053o;
                                            j14Var = jj5Var;
                                            break;
                                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                                            jj5Var = jj5.f16318e;
                                            j14Var = jj5Var;
                                            break;
                                        case 9:
                                            jj5Var = o99.f25054p;
                                            j14Var = jj5Var;
                                            break;
                                        case 10:
                                            jj5Var = o99.f25055q;
                                            j14Var = jj5Var;
                                            break;
                                        case 11:
                                            jj5Var = jj5.f16327n;
                                            j14Var = jj5Var;
                                            break;
                                        case 12:
                                            jj5Var = jj5.f16316c;
                                            j14Var = jj5Var;
                                            break;
                                        case 13:
                                            jj5Var = jj5.f16325l;
                                            j14Var = jj5Var;
                                            break;
                                        case 14:
                                            jj5Var = o99.f25058t;
                                            j14Var = jj5Var;
                                            break;
                                        case 15:
                                            jj5Var = jj5.f16322i;
                                            j14Var = jj5Var;
                                            break;
                                        case 16:
                                            jj5Var = jj5.f16319f;
                                            j14Var = jj5Var;
                                            break;
                                        case 17:
                                            int iOrdinal = qp4.m8837F(g48Var.mo537j(0)).ordinal();
                                            if (iOrdinal == 10) {
                                                jj5Var = jj5.f16328o;
                                            } else if (iOrdinal != 11) {
                                                j14Var = za9Var;
                                            } else {
                                                jj5Var = o99.f25056r;
                                            }
                                            j14Var = jj5Var;
                                            break;
                                        case 18:
                                            int iOrdinal2 = qp4.m8837F(g48Var.mo537j(0)).ordinal();
                                            if (iOrdinal2 == 0) {
                                                jj5Var = jj5.f16317d;
                                            } else if (iOrdinal2 == 2) {
                                                jj5Var = jj5.f16326m;
                                            } else if (iOrdinal2 == 4) {
                                                jj5Var = o99.f25059u;
                                            } else if (iOrdinal2 == 6) {
                                                jj5Var = jj5.f16323j;
                                            } else if (iOrdinal2 == 8) {
                                                jj5Var = jj5.f16320g;
                                            } else if (iOrdinal2 == 19) {
                                                j14Var = new j14(lq4.m6952m(g48Var.mo537j(0)));
                                            } else if (iOrdinal2 == 10) {
                                                jj5Var = jj5.f16329p;
                                            } else if (iOrdinal2 != 11) {
                                                j14Var = za9Var;
                                            } else {
                                                jj5Var = o99.f25057s;
                                            }
                                            j14Var = jj5Var;
                                            break;
                                        case 19:
                                            Class clsM6952m = lq4.m6952m(g48Var);
                                            if (Parcelable.class.isAssignableFrom(clsM6952m)) {
                                                j14Var = new hj5(clsM6952m);
                                            } else if (Enum.class.isAssignableFrom(clsM6952m)) {
                                                j14Var = new gj5(clsM6952m);
                                            } else {
                                                j14Var = Serializable.class.isAssignableFrom(clsM6952m) ? new ij5(clsM6952m) : null;
                                            }
                                            if (j14Var == null) {
                                                j14Var = za9Var;
                                            }
                                            break;
                                        case 20:
                                            Class clsM6952m2 = lq4.m6952m(g48Var);
                                            j14Var = !Enum.class.isAssignableFrom(clsM6952m2) ? za9Var : new k14(clsM6952m2);
                                            break;
                                        default:
                                            j14Var = za9Var;
                                            break;
                                    }
                                }
                                if (j14Var.equals(za9Var)) {
                                    return null;
                                }
                                return j14Var;
                            }

                            /* JADX INFO: renamed from: m */
                            public static final ef5 m6139m(xi5 xi5Var, k93 k93Var) {
                                return s05.m9511j(new qe7(xi5Var.f40371b.f14635A), null, k93Var, 48, 2);
                            }

                            /* JADX INFO: renamed from: n */
                            public static final void m6140n(md2 md2Var, int i, long j, float f, float f2) {
                                if (i == 1) {
                                    float f3 = f / 2.0f;
                                    float fIntBitsToFloat = (Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - f3) - f2;
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) / 2.0f;
                                    md2.m7150h0(md2Var, j, f3, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), 0.0f, null, 120);
                                    return;
                                }
                                float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - f) - f2;
                                float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) - f) / 2.0f;
                                md2.m7146Y(md2Var, j, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), 0.0f, null, null, 120);
                            }

                            /* JADX INFO: renamed from: o */
                            public static final boolean m6141o(zz2 zz2Var, C0643ra c0643ra) {
                                int iOrdinal = zz2Var.m13184s1().ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        zz2 zz2VarM6472t = l14.m6472t(zz2Var);
                                        if (zz2VarM6472t != null) {
                                            return m6141o(zz2VarM6472t, c0643ra) || m6142p(zz2Var, zz2VarM6472t, 1, c0643ra);
                                        }
                                        fr2.m3619r("ActiveParent must have a focusedChild");
                                        return false;
                                    }
                                    if (iOrdinal != 2) {
                                        if (iOrdinal == 3) {
                                            return zz2Var.m13181p1().f26510a ? ((Boolean) c0643ra.mo37c(zz2Var)).booleanValue() : m6122K(zz2Var, c0643ra);
                                        }
                                        fr2.m3615n();
                                        return false;
                                    }
                                }
                                return m6122K(zz2Var, c0643ra);
                            }

                            /* JADX INFO: renamed from: p */
                            public static final boolean m6142p(zz2 zz2Var, zz2 zz2Var2, int i, C0643ra c0643ra) {
                                if (m6128Q(zz2Var, zz2Var2, i, c0643ra)) {
                                    return true;
                                }
                                Boolean bool = (Boolean) dz0.m2650e0(zz2Var, i, new jt5(((mz2) C0823w5.m11356S(zz2Var).getFocusOwner()).m7376g(), zz2Var, zz2Var2, i, c0643ra, (byte) 0));
                                if (bool != null) {
                                    return bool.booleanValue();
                                }
                                return false;
                            }

                            /* JADX INFO: renamed from: q */
                            public static final int m6143q(a74 a74Var) {
                                int iHashCode = a74Var.mo24e().mo3220a().hashCode();
                                int iMo3927f = a74Var.mo24e().mo3927f();
                                for (int i = 0; i < iMo3927f; i++) {
                                    iHashCode = (iHashCode * 31) + a74Var.mo24e().mo3928g(i).hashCode();
                                }
                                return iHashCode;
                            }

                            /* JADX INFO: renamed from: r */
                            public static final String m6144r(Object obj, LinkedHashMap linkedHashMap) {
                                obj.getClass();
                                a74 a74VarM11164A = vz4.m11164A(fk7.m3566a(obj.getClass()));
                                ut7 ut7Var = new ut7(a74VarM11164A, linkedHashMap);
                                a74VarM11164A.mo23d(ut7Var, obj);
                                Map mapM9497L = s05.m9497L(ut7Var.f36123I);
                                s58 s58Var = new s58(a74VarM11164A);
                                t87 t87Var = new t87(mapM9497L, s58Var, (byte) 3);
                                int iMo3927f = a74VarM11164A.mo24e().mo3927f();
                                for (int i = 0; i < iMo3927f; i++) {
                                    String strMo3928g = a74VarM11164A.mo24e().mo3928g(i);
                                    jj5 jj5Var = (jj5) linkedHashMap.get(strMo3928g);
                                    if (jj5Var == null) {
                                        b85.m935d(tc5.m10166i(']', "Cannot locate NavType for argument [", strMo3928g));
                                        return null;
                                    }
                                    t87Var.mo25g(Integer.valueOf(i), strMo3928g, jj5Var);
                                }
                                return ((String) s58Var.f31635j) + ((String) s58Var.f31637l) + ((String) s58Var.f31638m);
                            }

                            /* JADX INFO: renamed from: s */
                            public static final pr3 m6145s() {
                                pr3 pr3Var = f17533b;
                                if (pr3Var != null) {
                                    return pr3Var;
                                }
                                or3 or3Var = new or3("Filled.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i = hi9.f12865a;
                                te8 te8Var = new te8(bc1.f2448b);
                                vk1 vk1VarM7216d = ml1.m7216d(17.65f, 6.35f);
                                vk1VarM7216d.m11065x(16.2f, 4.9f, 14.21f, 4.0f, 12.0f, 4.0f);
                                vk1VarM7216d.m11066y(-4.42f, 0.0f, -7.99f, 3.58f, -7.99f, 8.0f);
                                vk1VarM7216d.m11056J(3.57f, 8.0f, 7.99f, 8.0f);
                                vk1VarM7216d.m11066y(3.73f, 0.0f, 6.84f, -2.55f, 7.73f, -6.0f);
                                vk1VarM7216d.m11048B(-2.08f);
                                vk1VarM7216d.m11066y(-0.82f, 2.33f, -3.04f, 4.0f, -5.65f, 4.0f);
                                vk1VarM7216d.m11066y(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
                                vk1VarM7216d.m11056J(2.69f, -6.0f, 6.0f, -6.0f);
                                vk1VarM7216d.m11066y(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
                                vk1VarM7216d.m11049C(13.0f, 11.0f);
                                vk1VarM7216d.m11048B(7.0f);
                                vk1VarM7216d.m11060N(4.0f);
                                vk1VarM7216d.m11050D(-2.35f, 2.35f);
                                vk1VarM7216d.m11064w();
                                or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
                                pr3 pr3VarM8125e = or3Var.m8125e();
                                f17533b = pr3VarM8125e;
                                return pr3VarM8125e;
                            }

                            /* JADX INFO: renamed from: t */
                            public static final pr3 m6146t() {
                                pr3 pr3Var = f17534c;
                                if (pr3Var != null) {
                                    return pr3Var;
                                }
                                or3 or3Var = new or3("Filled.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i = hi9.f12865a;
                                te8 te8Var = new te8(bc1.f2448b);
                                vk1 vk1Var = new vk1((byte) 14);
                                vk1Var.m11052F(15.5f, 14.0f);
                                vk1Var.m11048B(-0.79f);
                                vk1Var.m11050D(-0.28f, -0.27f);
                                vk1Var.m11065x(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
                                vk1Var.m11065x(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
                                vk1Var.m11055I(3.0f, 5.91f, 3.0f, 9.5f);
                                vk1Var.m11055I(5.91f, 16.0f, 9.5f, 16.0f);
                                vk1Var.m11066y(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
                                vk1Var.m11050D(0.27f, 0.28f);
                                vk1Var.m11061O(0.79f);
                                vk1Var.m11050D(5.0f, 4.99f);
                                vk1Var.m11049C(20.49f, 19.0f);
                                vk1Var.m11050D(-4.99f, -5.0f);
                                vk1Var.m11064w();
                                vk1Var.m11052F(9.5f, 14.0f);
                                vk1Var.m11065x(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
                                vk1Var.m11055I(7.01f, 5.0f, 9.5f, 5.0f);
                                vk1Var.m11055I(14.0f, 7.01f, 14.0f, 9.5f);
                                vk1Var.m11055I(11.99f, 14.0f, 9.5f, 14.0f);
                                vk1Var.m11064w();
                                or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                                pr3 pr3VarM8125e = or3Var.m8125e();
                                f17534c = pr3VarM8125e;
                                return pr3VarM8125e;
                            }

                            /* JADX WARN: Code duplicated, block: B:158:0x02c1  */
                            /* JADX WARN: Code duplicated, block: B:184:0x018f A[EDGE_INSN: B:184:0x018f->B:75:0x018f BREAK  A[LOOP:4: B:64:0x0167->B:189:0x0167], SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:185:0x018b A[SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:186:0x018b A[SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:187:0x0189 A[SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:188:0x0189 A[SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:20:0x0076 A[PHI: r10
  0x0076: PHI (r10v20 boolean) = (r10v2 boolean), (r10v25 boolean) binds: [B:14:0x0051, B:18:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Code duplicated, block: B:22:0x007a  */
                            /* JADX WARN: Code duplicated, block: B:24:0x0086  */
                            /* JADX WARN: Code duplicated, block: B:66:0x016e  */
                            /* JADX WARN: Code duplicated, block: B:68:0x017c  */
                            /* JADX WARN: Code duplicated, block: B:71:0x0183  */
                            /* JADX WARN: Code duplicated, block: B:76:0x0191  */
                            /* JADX WARN: Code duplicated, block: B:77:0x0194  */
                            /* JADX WARN: Code duplicated, block: B:82:0x01a2  */
                            /* JADX WARN: Code restructure failed: missing block: B:62:0x0163, code lost:
                            
                                r0 = r14;
                             */
                            /* JADX INFO: renamed from: u */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public static final int m6147u(p000.qw8 r20, android.text.Layout r21, p000.dc1 r22, int r23, android.graphics.RectF r24, p000.z18 r25, p000.C0928z r26, boolean r27) {
                                /*
                                    Method dump skipped, instruction units count: 726
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: p000.ka5.m6147u(qw8, android.text.Layout, dc1, int, android.graphics.RectF, z18, z, boolean):int");
                            }

                            /* JADX INFO: renamed from: v */
                            public static long m6148v(af8 af8Var, byte b, long j, int i) {
                                String str;
                                String str2;
                                long j2;
                                long j3;
                                long j4;
                                w18 w18Var;
                                int iM12286u;
                                long j5 = (i & 4) != 0 ? Long.MAX_VALUE : j;
                                af8Var.getClass();
                                long j6 = 0;
                                if (0 > j5) {
                                    if (j5 < 0) {
                                        str = "startIndex (0) and endIndex (";
                                        str2 = ") should be non negative";
                                    } else {
                                        str = "startIndex (0) is not within the range [0..endIndex(";
                                        str2 = "))";
                                    }
                                    fr2.m3611j(ml1.m7222j(j5, str, str2));
                                    return 0L;
                                }
                                if (0 == j5) {
                                    return -1L;
                                }
                                long j7 = 0;
                                while (j7 < j5 && af8Var.mo286e(1 + j7)) {
                                    t01 t01VarMo285b = af8Var.mo285b();
                                    long jMin = Math.min(j5, af8Var.mo285b().f33168k);
                                    t01VarMo285b.getClass();
                                    long jMin2 = Math.min(jMin, t01VarMo285b.f33168k);
                                    e65.m2791o(t01VarMo285b.f33168k, j7, jMin2);
                                    if (j7 == jMin2 || (w18Var = t01VarMo285b.f33166i) == null) {
                                        j2 = j6;
                                        j3 = -1;
                                        j4 = -1;
                                    } else {
                                        j2 = j6;
                                        long jM11235b = t01VarMo285b.f33168k;
                                        String str3 = "Check failed.";
                                        j4 = -1;
                                        if (jM11235b - j7 < j7) {
                                            w18 w18Var2 = t01VarMo285b.f33167j;
                                            while (w18Var2 != null && jM11235b > j7) {
                                                jM11235b -= (long) (w18Var2.f37966c - w18Var2.f37965b);
                                                if (jM11235b <= j7) {
                                                    break;
                                                }
                                                w18Var2 = w18Var2.f37970g;
                                            }
                                            if (jM11235b != -1) {
                                                while (true) {
                                                    if (jMin2 <= jM11235b) {
                                                        fr2.m3619r(str3);
                                                        return j2;
                                                    }
                                                    w18Var2.getClass();
                                                    String str4 = str3;
                                                    iM12286u = xo4.m12286u(w18Var2, b, Math.max((int) (j7 - jM11235b), 0), Math.min(w18Var2.m11235b(), (int) (jMin2 - jM11235b)));
                                                    if (iM12286u == -1) {
                                                        jM11235b += (long) w18Var2.m11235b();
                                                        w18Var2 = w18Var2.f37969f;
                                                        if (w18Var2 != null && jM11235b < jMin2) {
                                                            str3 = str4;
                                                        }
                                                    } else {
                                                        j3 = jM11235b + ((long) iM12286u);
                                                    }
                                                }
                                            }
                                            j3 = -1;
                                        } else {
                                            jM11235b = j2;
                                            while (w18Var != null) {
                                                long j8 = ((long) (w18Var.f37966c - w18Var.f37965b)) + jM11235b;
                                                if (j8 > j7) {
                                                    break;
                                                }
                                                w18Var = w18Var.f37969f;
                                                jM11235b = j8;
                                            }
                                            if (jM11235b != -1) {
                                                while (true) {
                                                    if (jMin2 <= jM11235b) {
                                                        fr2.m3619r("Check failed.");
                                                        return j2;
                                                    }
                                                    w18Var.getClass();
                                                    iM12286u = xo4.m12286u(w18Var, b, Math.max((int) (j7 - jM11235b), 0), Math.min(w18Var.m11235b(), (int) (jMin2 - jM11235b)));
                                                    if (iM12286u != -1) {
                                                        j3 = jM11235b + ((long) iM12286u);
                                                    } else {
                                                        jM11235b += (long) w18Var.m11235b();
                                                        w18Var = w18Var.f37969f;
                                                        if (w18Var == null || jM11235b >= jMin2) {
                                                        }
                                                    }
                                                }
                                            }
                                            j3 = -1;
                                        }
                                    }
                                    if (j3 != j4) {
                                        return j3;
                                    }
                                    j7 = af8Var.mo285b().f33168k;
                                    j6 = j2;
                                }
                                return -1L;
                            }

                            /* JADX INFO: renamed from: w */
                            public static final boolean m6149w(float f, float f2, C0951zm c0951zm) {
                                float f3 = f - 0.005f;
                                float f4 = f2 - 0.005f;
                                float f5 = f + 0.005f;
                                float f6 = f2 + 0.005f;
                                C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                                if (Float.isNaN(f3) || Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(f6)) {
                                    AbstractC0100cn.m1819b("Invalid rectangle, make sure no value is NaN");
                                }
                                RectF rectF = c0951zmM1818a.f43577b;
                                if (rectF == null) {
                                    rectF = new RectF();
                                    c0951zmM1818a.f43577b = rectF;
                                }
                                rectF.set(f3, f4, f5, f6);
                                Path path = c0951zmM1818a.f43576a;
                                RectF rectF2 = c0951zmM1818a.f43577b;
                                rectF2.getClass();
                                path.addRect(rectF2, Path.Direction.CCW);
                                C0951zm c0951zmM1818a2 = AbstractC0100cn.m1818a();
                                c0951zmM1818a2.m13057i(c0951zm, c0951zmM1818a, 1);
                                boolean zIsEmpty = c0951zmM1818a2.f43576a.isEmpty();
                                c0951zmM1818a2.m13058j();
                                c0951zmM1818a.m13058j();
                                return !zIsEmpty;
                            }

                            /* JADX INFO: renamed from: x */
                            public static final boolean m6150x(g48 g48Var) {
                                g48Var.getClass();
                                return z14.m12812k(g48Var.mo536e(), wl8.f38939d) && g48Var.mo3929h() && g48Var.mo3927f() == 1;
                            }

                            /* JADX INFO: renamed from: y */
                            public static final boolean m6151y(float f, float f2, long j, float f3, float f4) {
                                float f5 = f - f3;
                                float f6 = f2 - f4;
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                                return ((f6 * f6) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f5 * f5) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
                            }

                            /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
                            /* JADX WARN: Code duplicated, block: B:37:0x00df  */
                            /* JADX WARN: Code duplicated, block: B:39:0x00eb A[RETURN] */
                            /* JADX WARN: Code duplicated, block: B:40:0x00ec  */
                            /* JADX WARN: Code duplicated, block: B:42:0x011b A[RETURN] */
                            /* JADX WARN: Code duplicated, block: B:43:0x011c A[LOOP:0: B:32:0x00c7->B:43:0x011c, LOOP_END] */
                            /* JADX WARN: Code duplicated, block: B:47:0x00d3 A[SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            /* JADX WARN: Instruction removed from duplicated block: B:40:0x00ec, please report this as an issue */
                            /* JADX INFO: renamed from: z */
                            public static final Object m6152z(zs6 zs6Var, int i, zz1 zz1Var, fo7 fo7Var, pn1 pn1Var) throws Throwable {
                                at6 at6Var;
                                Object objM7887C;
                                zs6 zs6Var2;
                                int i2;
                                yk8 yk8Var;
                                int i3;
                                qs6 qs6Var;
                                String str;
                                String str2;
                                if (pn1Var instanceof at6) {
                                    at6Var = (at6) pn1Var;
                                    int i4 = at6Var.f1643q;
                                    if ((i4 & Integer.MIN_VALUE) != 0) {
                                        at6Var.f1643q = i4 - Integer.MIN_VALUE;
                                    } else {
                                        at6Var = new at6(pn1Var);
                                    }
                                } else {
                                    at6Var = new at6(pn1Var);
                                }
                                Object objM4148a = at6Var.f1642p;
                                int i5 = at6Var.f1643q;
                                ap1 ap1Var = ap1.f1423i;
                                if (i5 == 0) {
                                    yy4.m12769w(objM4148a);
                                    po7 po7VarM5232b = io7.m5232b(zs6Var, fo7Var);
                                    at6Var.f1638l = zs6Var;
                                    at6Var.f1639m = fo7Var;
                                    at6Var.f1641o = i;
                                    at6Var.f1643q = 1;
                                    objM4148a = gl8.m4148a(po7VarM5232b, zz1Var, at6Var);
                                    if (objM4148a != ap1Var) {
                                    }
                                    return ap1Var;
                                }
                                if (i5 == 1) {
                                    i = at6Var.f1641o;
                                    fo7Var = at6Var.f1639m;
                                    zs6Var = at6Var.f1638l;
                                    yy4.m12769w(objM4148a);
                                } else {
                                    if (i5 != 2) {
                                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    i2 = at6Var.f1641o;
                                    yk8Var = at6Var.f1640n;
                                    zs6Var2 = at6Var.f1638l;
                                    yy4.m12769w(objM4148a);
                                }
                                for (ws6 ws6Var : ((ys6) objM4148a).f42308a) {
                                    if (ws6Var.f39200b.mo9414D(i2)) {
                                        qs6Var = ws6Var.f39199a;
                                        str = (String) yk8Var.f42001a.get(qs6Var);
                                        if (str == null) {
                                            return str;
                                        }
                                        str2 = (String) yk8Var.f42001a.get(qs6.f29297o);
                                        if (str2 != null) {
                                            return str2;
                                        }
                                        throw new IllegalStateException(("Quantity string ID=`" + zs6Var2.f43862c + "` does not have the pluralization " + qs6Var + " for quantity " + i2 + "!").toString());
                                    }
                                }
                                px7.m8571h("Array contains no element matching the predicate.");
                                return null;
                                objM4148a.getClass();
                                yk8 yk8Var2 = (yk8) objM4148a;
                                oa1 oa1Var = ys6.f42306b;
                                rd4 rd4Var = fo7Var.f9727a;
                                zk7 zk7Var = fo7Var.f9729c;
                                at6Var.f1638l = zs6Var;
                                at6Var.f1639m = null;
                                at6Var.f1640n = yk8Var2;
                                at6Var.f1641o = i;
                                at6Var.f1643q = 2;
                                String str3 = rd4Var.f30328i;
                                String str4 = str3 + "_" + zk7Var.f43512i;
                                Map map = r41.f29963a;
                                if (map.containsKey(str4)) {
                                    str3 = str4;
                                } else if (!map.containsKey(str3)) {
                                    str3 = null;
                                }
                                if (str3 == null) {
                                    objM7887C = ys6.f42307c;
                                } else {
                                    Object obj = map.get(str3);
                                    obj.getClass();
                                    int iIntValue = ((Number) obj).intValue();
                                    objM7887C = ys6.f42306b.m7887C(new Integer(iIntValue), new xs6(iIntValue, null), at6Var);
                                }
                                objM4148a = objM7887C;
                                if (objM4148a != ap1Var) {
                                    zs6Var2 = zs6Var;
                                    i2 = i;
                                    yk8Var = yk8Var2;
                                    while (i3 < r11) {
                                        if (ws6Var.f39200b.mo9414D(i2)) {
                                            qs6Var = ws6Var.f39199a;
                                            str = (String) yk8Var.f42001a.get(qs6Var);
                                            if (str == null) {
                                                return str;
                                            }
                                            str2 = (String) yk8Var.f42001a.get(qs6.f29297o);
                                            if (str2 != null) {
                                                return str2;
                                            }
                                            throw new IllegalStateException(("Quantity string ID=`" + zs6Var2.f43862c + "` does not have the pluralization " + qs6Var + " for quantity " + i2 + "!").toString());
                                        }
                                    }
                                    px7.m8571h("Array contains no element matching the predicate.");
                                    return null;
                                }
                                return ap1Var;
                            }

                            /* JADX INFO: renamed from: i */
                            public abstract Typeface mo6153i(Context context, d13 d13Var, Resources resources, int i);

                            /* JADX INFO: renamed from: j */
                            public abstract Typeface mo6154j(Context context, r13[] r13VarArr, int i);

                            /* JADX INFO: renamed from: k */
                            public Typeface mo6155k(Context context, List list, int i) {
                                throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
                            }

                            /* JADX INFO: renamed from: l */
                            public abstract Typeface mo6156l(Context context, Resources resources, int i, String str);
                        }
