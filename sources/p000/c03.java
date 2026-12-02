package p000;

import java.io.File;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c03 implements Comparator {

    /* JADX INFO: renamed from: j */
    public static final c03 f3506j = new c03((byte) 0);

    /* JADX INFO: renamed from: k */
    public static final c03 f3507k = new c03((byte) 1);

    /* JADX INFO: renamed from: l */
    public static final c03 f3508l = new c03((byte) 2);

    /* JADX INFO: renamed from: m */
    public static final c03 f3509m = new c03((byte) 3);

    /* JADX INFO: renamed from: n */
    public static final c03 f3510n = new c03((byte) 4);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3511i;

    public /* synthetic */ c03(byte b) {
        this.f3511i = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3511i) {
            case 0:
                zz2 zz2Var = (zz2) obj;
                zz2 zz2Var2 = (zz2) obj2;
                if (l14.m6476x(zz2Var) && l14.m6476x(zz2Var2)) {
                    te4 te4VarM11355R = C0823w5.m11355R(zz2Var);
                    te4 te4VarM11355R2 = C0823w5.m11355R(zz2Var2);
                    if (!z14.m12812k(te4VarM11355R, te4VarM11355R2)) {
                        Object[] objArr = new te4[16];
                        int i = 0;
                        while (te4VarM11355R != null) {
                            int i2 = i + 1;
                            if (objArr.length < i2) {
                                int length = objArr.length;
                                Object[] objArr2 = new Object[Math.max(i2, length << 1)];
                                System.arraycopy(objArr, 0, objArr2, 0, length);
                                objArr = objArr2;
                            }
                            if (i != 0) {
                                System.arraycopy(objArr, 0, objArr, 0 + 1, i + 0);
                            }
                            objArr[0] = te4VarM11355R;
                            i++;
                            te4VarM11355R = te4VarM11355R.m10252u();
                        }
                        Object[] objArr3 = new te4[16];
                        int i3 = 0;
                        while (te4VarM11355R2 != null) {
                            int i4 = i3 + 1;
                            if (objArr3.length < i4) {
                                int length2 = objArr3.length;
                                Object[] objArr4 = new Object[Math.max(i4, length2 << 1)];
                                System.arraycopy(objArr3, 0, objArr4, 0, length2);
                                objArr3 = objArr4;
                            }
                            if (i3 != 0) {
                                System.arraycopy(objArr3, 0, objArr3, 0 + 1, i3 + 0);
                            }
                            objArr3[0] = te4VarM11355R2;
                            i3++;
                            te4VarM11355R2 = te4VarM11355R2.m10252u();
                        }
                        int iMin = Math.min(i - 1, i3 - 1);
                        if (iMin >= 0) {
                            int i5 = 0;
                            while (z14.m12812k(objArr[i5], objArr3[i5])) {
                                if (i5 != iMin) {
                                    i5++;
                                }
                            }
                            return z14.m12820t(((te4) objArr[i5]).m10253v(), ((te4) objArr3[i5]).m10253v());
                        }
                        fr2.m3619r("Could not find a common ancestor between the two FocusModifiers.");
                    }
                } else {
                    if (l14.m6476x(zz2Var)) {
                        return -1;
                    }
                    if (l14.m6476x(zz2Var2)) {
                        return 1;
                    }
                }
                return 0;
            case 1:
                uj7 uj7VarM4370h = ((h38) obj).m4370h();
                uj7 uj7VarM4370h2 = ((h38) obj2).m4370h();
                int iCompare = Float.compare(uj7VarM4370h.f35799a, uj7VarM4370h2.f35799a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(uj7VarM4370h.f35800b, uj7VarM4370h2.f35800b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(uj7VarM4370h.f35802d, uj7VarM4370h2.f35802d);
                return iCompare3 == 0 ? Float.compare(uj7VarM4370h.f35801c, uj7VarM4370h2.f35801c) : iCompare3;
            case 2:
                te4 te4Var = (te4) obj;
                te4 te4Var2 = (te4) obj2;
                int iM12820t = z14.m12820t(te4Var2.f33855x, te4Var.f33855x);
                return iM12820t == 0 ? z14.m12820t(te4Var.hashCode(), te4Var2.hashCode()) : iM12820t;
            case 3:
                uj7 uj7VarM4370h3 = ((h38) obj).m4370h();
                uj7 uj7VarM4370h4 = ((h38) obj2).m4370h();
                int iCompare4 = Float.compare(uj7VarM4370h4.f35801c, uj7VarM4370h3.f35801c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(uj7VarM4370h3.f35800b, uj7VarM4370h4.f35800b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(uj7VarM4370h3.f35802d, uj7VarM4370h4.f35802d);
                return iCompare6 == 0 ? Float.compare(uj7VarM4370h4.f35799a, uj7VarM4370h3.f35799a) : iCompare6;
            case 4:
                ox5 ox5Var = (ox5) obj;
                ox5 ox5Var2 = (ox5) obj2;
                int iCompare7 = Float.compare(((uj7) ox5Var.f26456i).f35800b, ((uj7) ox5Var2.f26456i).f35800b);
                return iCompare7 == 0 ? Float.compare(((uj7) ox5Var.f26456i).f35802d, ((uj7) ox5Var2.f26456i).f35802d) : iCompare7;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return Long.valueOf(((File) obj2).lastModified()).compareTo(Long.valueOf(((File) obj).lastModified()));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return C0860x5.m11861o((String) obj, (String) obj2);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return Integer.valueOf(((C0662rt) obj).f31101b).compareTo(Integer.valueOf(((C0662rt) obj2).f31101b));
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return Integer.valueOf(((C0662rt) obj).f31101b).compareTo(Integer.valueOf(((C0662rt) obj2).f31101b));
            case 9:
                wl7 wl7VarM7313w = mr9.m7313w(((wa4) obj2).f38442f);
                Integer numValueOf = Integer.valueOf(wl7VarM7313w != null ? wl7VarM7313w.m11586a() : -1);
                wl7 wl7VarM7313w2 = mr9.m7313w(((wa4) obj).f38442f);
                return numValueOf.compareTo(Integer.valueOf(wl7VarM7313w2 != null ? wl7VarM7313w2.m11586a() : -1));
            case 10:
                return Double.valueOf(((e70) obj2).f7238d).compareTo(Double.valueOf(((e70) obj).f7238d));
            case 11:
                return Float.valueOf(((gp8) obj).f11608a.f23479a).compareTo(Float.valueOf(((gp8) obj2).f11608a.f23479a));
            case 12:
                return Float.valueOf(((gp8) obj2).f11609b).compareTo(Float.valueOf(((gp8) obj).f11609b));
            case 13:
                return C0860x5.m11861o((String) ((Map.Entry) obj).getKey(), (String) ((Map.Entry) obj2).getKey());
            case 14:
                lo0 lo0Var = (lo0) obj;
                Long l = lo0Var.f20113h;
                Long lValueOf = Long.valueOf(l != null ? l.longValue() : lo0Var.f20111f);
                lo0 lo0Var2 = (lo0) obj2;
                Long l2 = lo0Var2.f20113h;
                return lValueOf.compareTo(Long.valueOf(l2 != null ? l2.longValue() : lo0Var2.f20111f));
            case 15:
                return C0860x5.m11861o(((lo0) obj).f20109d.f30863q, ((lo0) obj2).f20109d.f30863q);
            case 16:
                return C0860x5.m11861o((String) ((ox5) obj).f26457j, (String) ((ox5) obj2).f26457j);
            case 17:
                lo0 lo0Var3 = (lo0) obj2;
                Long l3 = lo0Var3.f20113h;
                Long lValueOf2 = Long.valueOf(l3 != null ? l3.longValue() : lo0Var3.f20111f);
                lo0 lo0Var4 = (lo0) obj;
                Long l4 = lo0Var4.f20113h;
                return lValueOf2.compareTo(Long.valueOf(l4 != null ? l4.longValue() : lo0Var4.f20111f));
            case 18:
                return C0860x5.m11861o(((lo0) obj2).f20109d.f30863q, ((lo0) obj).f20109d.f30863q);
            case 19:
                return Long.valueOf(((cs0) ((Map.Entry) obj2).getValue()).f5022d).compareTo(Long.valueOf(((cs0) ((Map.Entry) obj).getValue()).f5022d));
            case 20:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                int iMin2 = Math.min(str.length(), str2.length());
                for (int i6 = 4; i6 < iMin2; i6++) {
                    char cCharAt = str.charAt(i6);
                    char cCharAt2 = str2.charAt(i6);
                    if (cCharAt != cCharAt2) {
                        if (z14.m12820t(cCharAt, cCharAt2) < 0) {
                            return -1;
                        }
                        return 1;
                    }
                }
                int length3 = str.length();
                int length4 = str2.length();
                if (length3 == length4) {
                    return 0;
                }
                if (length3 < length4) {
                    return -1;
                }
                return 1;
            case 21:
                te4 te4Var3 = (te4) obj;
                te4 te4Var4 = (te4) obj2;
                int iM12820t2 = z14.m12820t(te4Var3.f33855x, te4Var4.f33855x);
                return iM12820t2 == 0 ? z14.m12820t(te4Var3.hashCode(), te4Var4.hashCode()) : iM12820t2;
            case 22:
                return Integer.valueOf(((ah2) obj).f774a).compareTo(Integer.valueOf(((ah2) obj2).f774a));
            case 23:
                return C0860x5.m11861o((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 24:
                Charset charset = (Charset) obj;
                charset.getClass();
                String strName = charset.name();
                strName.getClass();
                Charset charset2 = (Charset) obj2;
                charset2.getClass();
                String strName2 = charset2.name();
                strName2.getClass();
                return strName.compareTo(strName2);
            case 25:
                return C0860x5.m11861o((Float) ((ox5) obj2).f26457j, (Float) ((ox5) obj).f26457j);
            case 26:
                return ((rm4) obj).f30744b.compareTo(((rm4) obj2).f30744b);
            case 27:
                return Boolean.valueOf(((rm4) obj).f30745c == null).compareTo(Boolean.valueOf(((rm4) obj2).f30745c == null));
            case 28:
                return Boolean.valueOf(((rm4) obj).f30743a.f35880f == null).compareTo(Boolean.valueOf(((rm4) obj2).f30743a.f35880f == null));
            default:
                return C0860x5.m11861o(((rm4) obj2).f30743a.f35883i, ((rm4) obj).f30743a.f35883i);
        }
    }
}
