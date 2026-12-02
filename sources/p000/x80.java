package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x80 {

    /* JADX INFO: renamed from: a */
    public static final float[] f39948a;

    static {
        float[] fArr = new float[256];
        for (int i = 0; i < 256; i++) {
            float f = i / 255.0f;
            fArr[i] = f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
        }
        f39948a = fArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final z47 m11981a(int[] iArr) {
        float f;
        float f2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            f = 0.0f;
            if (i2 >= length) {
                break;
            }
            int i3 = iArr[i2];
            float f3 = (i3 >>> 24) / 255.0f;
            if (f3 > 0.0f) {
                z = true;
            }
            int iM11982b = m11982b(f3, i3, 16);
            int iM11982b2 = m11982b(f3, i3, 8);
            int iM11982b3 = m11982b(f3, i3, 0);
            Integer numValueOf = Integer.valueOf(((iM11982b >> 3) << 10) | ((iM11982b2 >> 3) << 5) | (iM11982b3 >> 3));
            Object r01Var = linkedHashMap.get(numValueOf);
            if (r01Var == null) {
                r01Var = new r01();
                linkedHashMap.put(numValueOf, r01Var);
            }
            r01 r01Var2 = (r01) r01Var;
            float f4 = r01Var2.f29666a;
            float[] fArr = f39948a;
            r01Var2.f29666a = f4 + fArr[iM11982b];
            r01Var2.f29667b += fArr[iM11982b2];
            r01Var2.f29668c += fArr[iM11982b3];
            r01Var2.f29669d++;
            i2++;
        }
        if (!z) {
            return null;
        }
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        Collection<r01> collection = collectionValues;
        ArrayList arrayList = new ArrayList(yb1.m12566V(collection, 10));
        for (r01 r01Var3 : collection) {
            float f5 = r01Var3.f29666a;
            float f6 = r01Var3.f29669d;
            float f7 = f5 / f6;
            float f8 = r01Var3.f29667b / f6;
            float f9 = r01Var3.f29668c / f6;
            float fCbrt = (float) Math.cbrt((0.05144599f * f9) + (0.53633255f * f8) + (0.41222146f * f7));
            float fCbrt2 = (float) Math.cbrt((0.10739696f * f9) + (0.6806995f * f8) + (0.2119035f * f7));
            float fCbrt3 = (float) Math.cbrt((f9 * 0.6299787f) + (f8 * 0.28171885f) + (f7 * 0.08830246f));
            arrayList.add(new gp8(new na4(((0.7936178f * fCbrt2) + (0.21045426f * fCbrt)) - (0.00407205f * fCbrt3), (0.4505937f * fCbrt3) + ((1.9779985f * fCbrt) - (2.4285922f * fCbrt2)), ((fCbrt2 * 0.78277177f) + (fCbrt * 0.02590404f)) - (fCbrt3 * 0.80867577f)), r01Var3.f29669d / iArr.length));
        }
        List listM12032L0 = xb1.m12032L0(arrayList, new c03((byte) 11));
        int size = arrayList.size();
        int i4 = 0;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float fM7453a = 0.0f;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            gp8 gp8Var = (gp8) obj;
            na4 na4Var = gp8Var.f11608a;
            float f13 = na4Var.f23479a;
            float f14 = gp8Var.f11609b;
            f10 += f13 * f14;
            fM7453a = (na4Var.m7453a() * f14) + fM7453a;
            if (f13 < 0.18f) {
                f11 += f14;
            }
            if (f13 > 0.93f && na4Var.m7453a() < 0.04f) {
                f12 += f14;
            }
        }
        gp8[] gp8VarArr = new gp8[1];
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            bf2.m1136e();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            float f15 = ((gp8) next).f11609b;
            do {
                Object next2 = it.next();
                float f16 = ((gp8) next2).f11609b;
                if (Float.compare(f15, f16) < 0) {
                    next = next2;
                    f15 = f16;
                }
            } while (it.hasNext());
        }
        gp8VarArr[0] = next;
        ArrayList arrayListM13010J = zl5.m13010J(gp8VarArr);
        int size2 = arrayList.size();
        float[] fArr2 = new float[size2];
        for (int i5 = 0; i5 < size2; i5++) {
            fArr2[i5] = Float.POSITIVE_INFINITY;
        }
        while (true) {
            if (arrayListM13010J.size() >= 12) {
                f2 = 1.0E-6f;
                break;
            }
            na4 na4Var2 = ((gp8) xb1.m12067r0(arrayListM13010J)).f11608a;
            int size3 = arrayList.size();
            int i6 = i;
            float f17 = f;
            for (int i7 = i6; i7 < size3; i7++) {
                gp8 gp8Var2 = (gp8) arrayList.get(i7);
                float fMin = Math.min(fArr2[i7], m11984d(gp8Var2.f11608a, na4Var2));
                fArr2[i7] = fMin;
                float fSqrt = fMin * ((float) Math.sqrt(gp8Var2.f11609b));
                if (fSqrt > f17) {
                    f17 = fSqrt;
                    i6 = i7;
                }
            }
            f2 = 1.0E-6f;
            if (f17 < 1.0E-6f) {
                break;
            }
            arrayListM13010J.add(arrayList.get(i6));
            i = 0;
            f = 0.0f;
        }
        int size4 = arrayListM13010J.size() << 2;
        float[] fArr3 = new float[size4];
        int i8 = 0;
        while (i8 < 8) {
            int i9 = 0;
            Arrays.fill(fArr3, 0, size4, 0.0f);
            int size5 = arrayList.size();
            int i10 = 0;
            while (i10 < size5) {
                Object obj2 = arrayList.get(i10);
                i10++;
                gp8 gp8Var3 = (gp8) obj2;
                na4 na4Var3 = gp8Var3.f11608a;
                float f18 = gp8Var3.f11609b;
                float fM11984d = m11984d(na4Var3, ((gp8) arrayListM13010J.get(i9)).f11608a);
                int size6 = arrayListM13010J.size();
                int i11 = 1;
                int i12 = 0;
                while (i11 < size6) {
                    int i13 = size4;
                    float fM11984d2 = m11984d(na4Var3, ((gp8) arrayListM13010J.get(i11)).f11608a);
                    if (fM11984d2 < fM11984d) {
                        fM11984d = fM11984d2;
                        i12 = i11;
                    }
                    i11++;
                    size4 = i13;
                }
                int i14 = size4;
                int i15 = i12 << 2;
                fArr3[i15] = (na4Var3.f23479a * f18) + fArr3[i15];
                int i16 = i15 + 1;
                fArr3[i16] = (na4Var3.f23480b * f18) + fArr3[i16];
                int i17 = i15 + 2;
                fArr3[i17] = (na4Var3.f23481c * f18) + fArr3[i17];
                int i18 = i15 + 3;
                fArr3[i18] = fArr3[i18] + f18;
                size4 = i14;
                i9 = 0;
            }
            int i19 = size4;
            float fMax = 0.0f;
            int i20 = 0;
            for (int size7 = arrayListM13010J.size(); i20 < size7; size7 = size7) {
                int i21 = i20 << 2;
                float f19 = fArr3[i21 + 3];
                na4 na4Var4 = ((gp8) arrayListM13010J.get(i20)).f11608a;
                na4 na4Var5 = f19 == 0.0f ? na4Var4 : new na4(fArr3[i21] / f19, fArr3[i21 + 1] / f19, fArr3[i21 + 2] / f19);
                fMax = Math.max(fMax, m11984d(na4Var4, na4Var5));
                arrayListM13010J.set(i20, new gp8(na4Var5, f19));
                i20++;
            }
            if (fMax < f2) {
                break;
            }
            i8++;
            size4 = i19;
        }
        ArrayList arrayList2 = new ArrayList();
        int size8 = arrayListM13010J.size();
        int i22 = 0;
        while (i22 < size8) {
            Object obj3 = arrayListM13010J.get(i22);
            i22++;
            if (((gp8) obj3).f11609b > 0.0f) {
                arrayList2.add(obj3);
            }
        }
        return new z47(xb1.m12032L0(arrayList2, new c03((byte) 12)), f10, m11983c(listM12032L0, 0.1f), m11983c(listM12032L0, 0.85f), f11, f12, fM7453a);
    }

    /* JADX INFO: renamed from: b */
    public static final int m11982b(float f, int i, int i2) {
        return j15.m5435C(((((i >>> i2) & 255) - 13.0f) * f) + 13.0f);
    }

    /* JADX INFO: renamed from: c */
    public static final float m11983c(List list, float f) {
        Iterator it = list.iterator();
        float f2 = 0.0f;
        while (it.hasNext()) {
            gp8 gp8Var = (gp8) it.next();
            f2 += gp8Var.f11609b;
            if (f2 >= f) {
                return gp8Var.f11608a.f23479a;
            }
        }
        return ((gp8) xb1.m12067r0(list)).f11608a.f23479a;
    }

    /* JADX INFO: renamed from: d */
    public static final float m11984d(na4 na4Var, na4 na4Var2) {
        float f = na4Var.f23479a - na4Var2.f23479a;
        float f2 = na4Var.f23480b - na4Var2.f23480b;
        float f3 = na4Var.f23481c - na4Var2.f23481c;
        return (((f3 * f3) + (f2 * f2)) * 12.0f) + (f * f);
    }
}
