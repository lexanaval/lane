package p000;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o14 extends wb1 {

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ byte f24673q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o14(byte b, boolean z) {
        super(z);
        this.f24673q = b;
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: a */
    public final Object mo4572a(String str, Bundle bundle) {
        byte b = this.f24673q;
        ky0 ky0Var = jj5.f16327n;
        ArrayList arrayList = null;
        switch (b) {
            case 0:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                double[] doubleArray = bundle.getDoubleArray(str);
                if (doubleArray != null) {
                    return doubleArray;
                }
                nv4.m7766y(str);
                throw null;
            case 1:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                double[] doubleArray2 = bundle.getDoubleArray(str);
                if (doubleArray2 != null) {
                    return r00.m9096k0(doubleArray2);
                }
                nv4.m7766y(str);
                throw null;
            case 2:
                if (!ov6.m8197y(str, str, bundle) || bv4.m1358z(str, bundle)) {
                    return null;
                }
                String[] strArrM1353u = bv4.m1353u(str, bundle);
                ArrayList arrayList2 = new ArrayList(strArrM1353u.length);
                for (String str2 : strArrM1353u) {
                    arrayList2.add((String) ky0Var.mo4116d(str2));
                }
                return (String[]) arrayList2.toArray(new String[0]);
            default:
                if (ov6.m8197y(str, str, bundle) && !bv4.m1358z(str, bundle)) {
                    List listM9104o0 = r00.m9104o0(bv4.m1353u(str, bundle));
                    arrayList = new ArrayList(yb1.m12566V(listM9104o0, 10));
                    Iterator it = listM9104o0.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) ky0Var.mo4116d((String) it.next()));
                    }
                }
                return arrayList;
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: b */
    public final String mo4115b() {
        switch (this.f24673q) {
            case 0:
                return "double[]";
            case 1:
                return "List<Double>";
            case 2:
                return "string_nullable[]";
            default:
                return "List<String?>";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.jj5
    /* JADX INFO: renamed from: c */
    public final Object mo5432c(Object obj, String str) {
        byte b = this.f24673q;
        ky0 ky0Var = jj5.f16327n;
        switch (b) {
            case 0:
                double[] dArr = (double[]) obj;
                if (dArr == null) {
                    return new double[]{Double.parseDouble(str)};
                }
                double[] dArr2 = {Double.parseDouble(str)};
                int length = dArr.length;
                double[] dArrCopyOf = Arrays.copyOf(dArr, length + 1);
                System.arraycopy(dArr2, 0, dArrCopyOf, length, 1);
                return dArrCopyOf;
            case 1:
                List list = (List) obj;
                return list != null ? xb1.m12073x0(list, zl5.m13004D(Double.valueOf(Double.parseDouble(str)))) : zl5.m13004D(Double.valueOf(Double.parseDouble(str)));
            case 2:
                String[] strArr = (String[]) obj;
                if (strArr == null) {
                    return new String[]{ky0Var.mo4116d(str)};
                }
                String[] strArr2 = {ky0Var.mo4116d(str)};
                int length2 = strArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(strArr, length2 + 1);
                System.arraycopy(strArr2, 0, objArrCopyOf, length2, 1);
                return (String[]) objArrCopyOf;
            default:
                List list2 = (List) obj;
                List listM13004D = zl5.m13004D(ky0Var.mo4116d(str));
                return list2 != null ? xb1.m12073x0(list2, listM13004D) : listM13004D;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.jj5
    /* JADX INFO: renamed from: d */
    public final Object mo4116d(String str) {
        byte b = this.f24673q;
        ky0 ky0Var = jj5.f16327n;
        switch (b) {
            case 0:
                return new double[]{Double.parseDouble(str)};
            case 1:
                return zl5.m13004D(Double.valueOf(Double.parseDouble(str)));
            case 2:
                return new String[]{ky0Var.mo4116d(str)};
            default:
                return zl5.m13004D(ky0Var.mo4116d(str));
        }
    }

    @Override // p000.jj5
    /* JADX INFO: renamed from: e */
    public final void mo4573e(Bundle bundle, String str, Object obj) {
        switch (this.f24673q) {
            case 0:
                double[] dArr = (double[]) obj;
                str.getClass();
                if (dArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putDoubleArray(str, dArr);
                }
                break;
            case 1:
                List list = (List) obj;
                str.getClass();
                if (list == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putDoubleArray(str, xb1.m12037Q0(list));
                }
                break;
            case 2:
                String[] strArr = (String[]) obj;
                str.getClass();
                if (strArr == null) {
                    bundle.putString(str, null);
                } else {
                    ArrayList arrayList = new ArrayList(strArr.length);
                    for (String str2 : strArr) {
                        if (str2 == null) {
                            str2 = "null";
                        }
                        arrayList.add(str2);
                    }
                    String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
                    strArr2.getClass();
                    bundle.putStringArray(str, strArr2);
                }
                break;
            default:
                List<String> list2 = (List) obj;
                str.getClass();
                if (list2 == null) {
                    bundle.putString(str, null);
                } else {
                    ArrayList arrayList2 = new ArrayList(yb1.m12566V(list2, 10));
                    for (String str3 : list2) {
                        if (str3 == null) {
                            str3 = "null";
                        }
                        arrayList2.add(str3);
                    }
                    String[] strArr3 = (String[]) arrayList2.toArray(new String[0]);
                    strArr3.getClass();
                    bundle.putStringArray(str, strArr3);
                }
                break;
        }
    }

    @Override // p000.wb1
    /* JADX INFO: renamed from: g */
    public final Object mo5896g() {
        byte b = this.f24673q;
        wn2 wn2Var = wn2.f38991i;
        switch (b) {
            case 0:
                return new double[0];
            case 1:
                return wn2Var;
            case 2:
                return new String[0];
            default:
                return wn2Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [wn2] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    @Override // p000.wb1
    /* JADX INFO: renamed from: h */
    public final List mo5897h(Object obj) {
        String strEncode;
        String strEncode2;
        byte b = this.f24673q;
        ?? arrayList = wn2.f38991i;
        switch (b) {
            case 0:
                double[] dArr = (double[]) obj;
                if (dArr != null) {
                    List listM9096k0 = r00.m9096k0(dArr);
                    arrayList = new ArrayList(yb1.m12566V(listM9096k0, 10));
                    Iterator it = listM9096k0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it.next()).doubleValue()));
                    }
                }
                break;
            case 1:
                List list = (List) obj;
                if (list != null) {
                    arrayList = new ArrayList(yb1.m12566V(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it2.next()).doubleValue()));
                    }
                }
                break;
            case 2:
                String[] strArr = (String[]) obj;
                if (strArr != null) {
                    arrayList = new ArrayList(strArr.length);
                    for (String str : strArr) {
                        if (str != null) {
                            strEncode = Uri.encode(str, null);
                            strEncode.getClass();
                        } else {
                            strEncode = "null";
                        }
                        arrayList.add(strEncode);
                    }
                }
                break;
            default:
                List<String> list2 = (List) obj;
                if (list2 != null) {
                    arrayList = new ArrayList(yb1.m12566V(list2, 10));
                    for (String str2 : list2) {
                        if (str2 != null) {
                            strEncode2 = Uri.encode(str2, null);
                            strEncode2.getClass();
                        } else {
                            strEncode2 = "null";
                        }
                        arrayList.add(strEncode2);
                    }
                }
                break;
        }
        return arrayList;
    }
}
