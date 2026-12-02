package p000;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jy0 extends wb1 {

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ byte f16995q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jy0(byte b, boolean z) {
        super(z);
        this.f16995q = b;
    }

    /* JADX INFO: renamed from: i */
    public static int[] m5893i(String str) {
        return new int[]{((Number) jj5.f16315b.mo4116d(str)).intValue()};
    }

    /* JADX INFO: renamed from: j */
    public static long[] m5894j(String str) {
        return new long[]{((Number) jj5.f16318e.mo4116d(str)).longValue()};
    }

    /* JADX INFO: renamed from: k */
    public static boolean[] m5895k(String str) {
        return new boolean[]{((Boolean) jj5.f16324k.mo4116d(str)).booleanValue()};
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: a */
    public final Object mo4572a(String str, Bundle bundle) {
        switch (this.f16995q) {
            case 0:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                boolean[] booleanArray = bundle.getBooleanArray(str);
                if (booleanArray != null) {
                    return booleanArray;
                }
                nv4.m7766y(str);
                throw null;
            case 1:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                boolean[] booleanArray2 = bundle.getBooleanArray(str);
                if (booleanArray2 != null) {
                    return r00.m9106p0(booleanArray2);
                }
                nv4.m7766y(str);
                throw null;
            case 2:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                float[] floatArray = bundle.getFloatArray(str);
                if (floatArray != null) {
                    return floatArray;
                }
                nv4.m7766y(str);
                throw null;
            case 3:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                float[] floatArray2 = bundle.getFloatArray(str);
                if (floatArray2 != null) {
                    return r00.m9098l0(floatArray2);
                }
                nv4.m7766y(str);
                throw null;
            case 4:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                int[] intArray = bundle.getIntArray(str);
                if (intArray != null) {
                    return intArray;
                }
                nv4.m7766y(str);
                throw null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                int[] intArray2 = bundle.getIntArray(str);
                if (intArray2 != null) {
                    return r00.m9100m0(intArray2);
                }
                nv4.m7766y(str);
                throw null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                long[] longArray = bundle.getLongArray(str);
                if (longArray != null) {
                    return longArray;
                }
                nv4.m7766y(str);
                throw null;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                long[] longArray2 = bundle.getLongArray(str);
                if (longArray2 != null) {
                    return r00.m9102n0(longArray2);
                }
                nv4.m7766y(str);
                throw null;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                return bv4.m1353u(str, bundle);
            default:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                return r00.m9104o0(bv4.m1353u(str, bundle));
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: b */
    public final String mo4115b() {
        switch (this.f16995q) {
            case 0:
                return "boolean[]";
            case 1:
                return "List<Boolean>";
            case 2:
                return "float[]";
            case 3:
                return "List<Float>";
            case 4:
                return "integer[]";
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return "List<Int>";
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return "long[]";
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return "List<Long>";
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return "string[]";
            default:
                return "List<String>";
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: c */
    public final Object mo5432c(Object obj, String str) {
        switch (this.f16995q) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null) {
                    return m5895k(str);
                }
                boolean[] zArrM5895k = m5895k(str);
                int length = zArr.length;
                boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
                System.arraycopy(zArrM5895k, 0, zArrCopyOf, length, 1);
                return zArrCopyOf;
            case 1:
                List list = (List) obj;
                List listM13004D = zl5.m13004D(jj5.f16324k.mo4116d(str));
                return list != null ? xb1.m12073x0(list, listM13004D) : listM13004D;
            case 2:
                float[] fArr = (float[]) obj;
                float f = Float.parseFloat(str);
                if (fArr == null) {
                    return new float[]{f};
                }
                float[] fArr2 = {f};
                int length2 = fArr.length;
                float[] fArrCopyOf = Arrays.copyOf(fArr, length2 + 1);
                System.arraycopy(fArr2, 0, fArrCopyOf, length2, 1);
                return fArrCopyOf;
            case 3:
                List list2 = (List) obj;
                List listM13004D2 = zl5.m13004D(Float.valueOf(Float.parseFloat(str)));
                return list2 != null ? xb1.m12073x0(list2, listM13004D2) : listM13004D2;
            case 4:
                int[] iArr = (int[]) obj;
                if (iArr == null) {
                    return m5893i(str);
                }
                int[] iArrM5893i = m5893i(str);
                int length3 = iArr.length;
                int[] iArrCopyOf = Arrays.copyOf(iArr, length3 + 1);
                System.arraycopy(iArrM5893i, 0, iArrCopyOf, length3, 1);
                return iArrCopyOf;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                List list3 = (List) obj;
                List listM13004D3 = zl5.m13004D(jj5.f16315b.mo4116d(str));
                return list3 != null ? xb1.m12073x0(list3, listM13004D3) : listM13004D3;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                long[] jArr = (long[]) obj;
                if (jArr == null) {
                    return m5894j(str);
                }
                long[] jArrM5894j = m5894j(str);
                int length4 = jArr.length;
                long[] jArrCopyOf = Arrays.copyOf(jArr, length4 + 1);
                System.arraycopy(jArrM5894j, 0, jArrCopyOf, length4, 1);
                return jArrCopyOf;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                List list4 = (List) obj;
                List listM13004D4 = zl5.m13004D(jj5.f16318e.mo4116d(str));
                return list4 != null ? xb1.m12073x0(list4, listM13004D4) : listM13004D4;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                String[] strArr = (String[]) obj;
                if (strArr == null) {
                    return new String[]{str};
                }
                String[] strArr2 = {str};
                int length5 = strArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(strArr, length5 + 1);
                System.arraycopy(strArr2, 0, objArrCopyOf, length5, 1);
                return (String[]) objArrCopyOf;
            default:
                List list5 = (List) obj;
                List listM13004D5 = zl5.m13004D(str);
                return list5 != null ? xb1.m12073x0(list5, listM13004D5) : listM13004D5;
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: d */
    public final Object mo4116d(String str) {
        switch (this.f16995q) {
            case 0:
                return m5895k(str);
            case 1:
                return zl5.m13004D(jj5.f16324k.mo4116d(str));
            case 2:
                return new float[]{Float.parseFloat(str)};
            case 3:
                return zl5.m13004D(Float.valueOf(Float.parseFloat(str)));
            case 4:
                return m5893i(str);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return zl5.m13004D(jj5.f16315b.mo4116d(str));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return m5894j(str);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return zl5.m13004D(jj5.f16318e.mo4116d(str));
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new String[]{str};
            default:
                return zl5.m13004D(str);
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: e */
    public final void mo4573e(Bundle bundle, String str, Object obj) {
        switch (this.f16995q) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                str.getClass();
                if (zArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putBooleanArray(str, zArr);
                }
                break;
            case 1:
                List list = (List) obj;
                str.getClass();
                if (list == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putBooleanArray(str, xb1.m12035O0(list));
                }
                break;
            case 2:
                float[] fArr = (float[]) obj;
                str.getClass();
                if (fArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putFloatArray(str, fArr);
                }
                break;
            case 3:
                List list2 = (List) obj;
                str.getClass();
                if (list2 == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putFloatArray(str, xb1.m12038R0(list2));
                }
                break;
            case 4:
                int[] iArr = (int[]) obj;
                str.getClass();
                if (iArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putIntArray(str, iArr);
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                List list3 = (List) obj;
                str.getClass();
                if (list3 != null) {
                    bundle.putIntArray(str, xb1.m12039S0(list3));
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                long[] jArr = (long[]) obj;
                str.getClass();
                if (jArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putLongArray(str, jArr);
                }
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                List list4 = (List) obj;
                str.getClass();
                if (list4 == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putLongArray(str, xb1.m12041U0(list4));
                }
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                String[] strArr = (String[]) obj;
                str.getClass();
                if (strArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putStringArray(str, strArr);
                }
                break;
            default:
                List list5 = (List) obj;
                str.getClass();
                if (list5 == null) {
                    bundle.putString(str, null);
                } else {
                    String[] strArr2 = (String[]) list5.toArray(new String[0]);
                    strArr2.getClass();
                    bundle.putStringArray(str, strArr2);
                }
                break;
        }
    }

    @Override // p000.wb1
    /* JADX INFO: renamed from: g */
    public final Object mo5896g() {
        byte b = this.f16995q;
        wn2 wn2Var = wn2.f38991i;
        switch (b) {
            case 0:
                return new boolean[0];
            case 1:
                return wn2Var;
            case 2:
                return new float[0];
            case 3:
                return wn2Var;
            case 4:
                return new int[0];
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return wn2Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new long[0];
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return wn2Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new String[0];
            default:
                return wn2Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [wn2] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.List] */
    @Override // p000.wb1
    /* JADX INFO: renamed from: h */
    public final List mo5897h(Object obj) {
        byte b = this.f16995q;
        ?? arrayList = wn2.f38991i;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr != null) {
                    List listM9106p0 = r00.m9106p0(zArr);
                    arrayList = new ArrayList(yb1.m12566V(listM9106p0, 10));
                    Iterator it = listM9106p0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Boolean) it.next()).booleanValue()));
                    }
                }
                break;
            case 1:
                List list = (List) obj;
                if (list != null) {
                    arrayList = new ArrayList(yb1.m12566V(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(String.valueOf(((Boolean) it2.next()).booleanValue()));
                    }
                }
                break;
            case 2:
                float[] fArr = (float[]) obj;
                if (fArr != null) {
                    List listM9098l0 = r00.m9098l0(fArr);
                    arrayList = new ArrayList(yb1.m12566V(listM9098l0, 10));
                    Iterator it3 = listM9098l0.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it3.next()).floatValue()));
                    }
                }
                break;
            case 3:
                List list2 = (List) obj;
                if (list2 != null) {
                    arrayList = new ArrayList(yb1.m12566V(list2, 10));
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it4.next()).floatValue()));
                    }
                }
                break;
            case 4:
                int[] iArr = (int[]) obj;
                if (iArr != null) {
                    List listM9100m0 = r00.m9100m0(iArr);
                    arrayList = new ArrayList(yb1.m12566V(listM9100m0, 10));
                    Iterator it5 = listM9100m0.iterator();
                    while (it5.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it5.next()).intValue()));
                    }
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                List list3 = (List) obj;
                if (list3 != null) {
                    arrayList = new ArrayList(yb1.m12566V(list3, 10));
                    Iterator it6 = list3.iterator();
                    while (it6.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it6.next()).intValue()));
                    }
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                long[] jArr = (long[]) obj;
                if (jArr != null) {
                    List listM9102n0 = r00.m9102n0(jArr);
                    arrayList = new ArrayList(yb1.m12566V(listM9102n0, 10));
                    Iterator it7 = listM9102n0.iterator();
                    while (it7.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it7.next()).longValue()));
                    }
                }
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                List list4 = (List) obj;
                if (list4 != null) {
                    arrayList = new ArrayList(yb1.m12566V(list4, 10));
                    Iterator it8 = list4.iterator();
                    while (it8.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it8.next()).longValue()));
                    }
                }
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                String[] strArr = (String[]) obj;
                if (strArr != null) {
                    arrayList = new ArrayList(strArr.length);
                    for (String str : strArr) {
                        str.getClass();
                        String strEncode = Uri.encode(str, null);
                        strEncode.getClass();
                        arrayList.add(strEncode);
                    }
                }
                break;
            default:
                List<String> list5 = (List) obj;
                if (list5 != null) {
                    arrayList = new ArrayList(yb1.m12566V(list5, 10));
                    for (String str2 : list5) {
                        str2.getClass();
                        String strEncode2 = Uri.encode(str2, null);
                        strEncode2.getClass();
                        arrayList.add(strEncode2);
                    }
                }
                break;
        }
        return arrayList;
    }
}
