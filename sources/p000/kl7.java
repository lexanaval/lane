package p000;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kl7 extends os3 {

    /* JADX INFO: renamed from: o */
    public static final kl7 f18250o = new kl7(0, null, new Object[0]);

    /* JADX INFO: renamed from: l */
    public final transient Object f18251l;

    /* JADX INFO: renamed from: m */
    public final transient Object[] f18252m;

    /* JADX INFO: renamed from: n */
    public final transient int f18253n;

    public kl7(int i, Object obj, Object[] objArr) {
        this.f18251l = obj;
        this.f18252m = objArr;
        this.f18253n = i;
    }

    /* JADX INFO: renamed from: g */
    public static Object m6327g(Object[] objArr, int i, int i2, int i3) {
        ns3 ns3Var = null;
        if (i == 1) {
            Objects.requireNonNull(objArr[i3]);
            Objects.requireNonNull(objArr[i3 ^ 1]);
            return null;
        }
        int i4 = i2 - 1;
        int i5 = 0;
        if (i2 <= 128) {
            byte[] bArr = new byte[i2];
            Arrays.fill(bArr, (byte) -1);
            int i6 = 0;
            while (i5 < i) {
                int i7 = (i5 << 1) + i3;
                int i8 = (i6 << 1) + i3;
                Object obj = objArr[i7];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i7 ^ 1];
                Objects.requireNonNull(obj2);
                int iM11112C = vv6.m11112C(obj.hashCode());
                while (true) {
                    int i9 = iM11112C & i4;
                    int i10 = bArr[i9] & 255;
                    if (i10 == 255) {
                        bArr[i9] = (byte) i8;
                        if (i6 < i5) {
                            objArr[i8] = obj;
                            objArr[i8 ^ 1] = obj2;
                        }
                        i6++;
                        break;
                    }
                    if (obj.equals(objArr[i10])) {
                        int i11 = i10 ^ 1;
                        Object obj3 = objArr[i11];
                        Objects.requireNonNull(obj3);
                        ns3Var = new ns3(obj, obj2, obj3);
                        objArr[i11] = obj2;
                        break;
                    }
                    iM11112C = i9 + 1;
                }
                i5++;
            }
            return i6 == i ? bArr : new Object[]{bArr, Integer.valueOf(i6), ns3Var};
        }
        if (i2 <= 32768) {
            short[] sArr = new short[i2];
            Arrays.fill(sArr, (short) -1);
            int i12 = 0;
            while (i5 < i) {
                int i13 = (i5 << 1) + i3;
                int i14 = (i12 << 1) + i3;
                Object obj4 = objArr[i13];
                Objects.requireNonNull(obj4);
                Object obj5 = objArr[i13 ^ 1];
                Objects.requireNonNull(obj5);
                int iM11112C2 = vv6.m11112C(obj4.hashCode());
                while (true) {
                    int i15 = iM11112C2 & i4;
                    int i16 = sArr[i15] & 65535;
                    if (i16 == 65535) {
                        sArr[i15] = (short) i14;
                        if (i12 < i5) {
                            objArr[i14] = obj4;
                            objArr[i14 ^ 1] = obj5;
                        }
                        i12++;
                        break;
                    }
                    if (obj4.equals(objArr[i16])) {
                        int i17 = i16 ^ 1;
                        Object obj6 = objArr[i17];
                        Objects.requireNonNull(obj6);
                        ns3Var = new ns3(obj4, obj5, obj6);
                        objArr[i17] = obj5;
                        break;
                    }
                    iM11112C2 = i15 + 1;
                }
                i5++;
            }
            return i12 == i ? sArr : new Object[]{sArr, Integer.valueOf(i12), ns3Var};
        }
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        int i18 = 0;
        while (i5 < i) {
            int i19 = (i5 << 1) + i3;
            int i20 = (i18 << 1) + i3;
            Object obj7 = objArr[i19];
            Objects.requireNonNull(obj7);
            Object obj8 = objArr[i19 ^ 1];
            Objects.requireNonNull(obj8);
            int iM11112C3 = vv6.m11112C(obj7.hashCode());
            while (true) {
                int i21 = iM11112C3 & i4;
                int i22 = iArr[i21];
                if (i22 == -1) {
                    iArr[i21] = i20;
                    if (i18 < i5) {
                        objArr[i20] = obj7;
                        objArr[i20 ^ 1] = obj8;
                    }
                    i18++;
                    break;
                }
                if (obj7.equals(objArr[i22])) {
                    int i23 = i22 ^ 1;
                    Object obj9 = objArr[i23];
                    Objects.requireNonNull(obj9);
                    ns3Var = new ns3(obj7, obj8, obj9);
                    objArr[i23] = obj8;
                    break;
                }
                iM11112C3 = i21 + 1;
            }
            i5++;
        }
        return i18 == i ? iArr : new Object[]{iArr, Integer.valueOf(i18), ns3Var};
    }

    /* JADX INFO: renamed from: h */
    public static Object m6328h(Object obj, Object[] objArr, int i, int i2, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i == 1) {
            Object obj3 = objArr[i2];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i2 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iM11112C = vv6.m11112C(obj2.hashCode());
            while (true) {
                int i3 = iM11112C & length;
                int i4 = bArr[i3] & 255;
                if (i4 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i4])) {
                    return objArr[i4 ^ 1];
                }
                iM11112C = i3 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iM11112C2 = vv6.m11112C(obj2.hashCode());
            while (true) {
                int i5 = iM11112C2 & length2;
                int i6 = sArr[i5] & 65535;
                if (i6 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i6])) {
                    return objArr[i6 ^ 1];
                }
                iM11112C2 = i5 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iM11112C3 = vv6.m11112C(obj2.hashCode());
            while (true) {
                int i7 = iM11112C3 & length3;
                int i8 = iArr[i7];
                if (i8 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i8])) {
                    return objArr[i8 ^ 1];
                }
                iM11112C3 = i7 + 1;
            }
        }
    }

    @Override // p000.os3
    /* JADX INFO: renamed from: c */
    public final hl7 mo3001c() {
        return new hl7(this, this.f18252m, 0, this.f18253n);
    }

    @Override // p000.os3
    /* JADX INFO: renamed from: d */
    public final il7 mo3002d() {
        return new il7(this, new jl7(this.f18252m, 0, this.f18253n));
    }

    @Override // p000.os3
    /* JADX INFO: renamed from: e */
    public final gs3 mo6329e() {
        return new jl7(this.f18252m, 1, this.f18253n);
    }

    @Override // p000.os3, java.util.Map
    public final Object get(Object obj) {
        Object objM6328h = m6328h(this.f18251l, this.f18252m, this.f18253n, 0, obj);
        if (objM6328h == null) {
            return null;
        }
        return objM6328h;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f18253n;
    }
}
