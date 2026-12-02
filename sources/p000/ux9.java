package p000;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ux9 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f36267a = new byte[0];

    static {
        k41 k41Var = k41.f17258l;
        k41[] k41VarArr = {C0769up.m10778r("efbbbf"), C0769up.m10778r("feff"), C0769up.m10778r("fffe0000"), C0769up.m10778r("fffe"), C0769up.m10778r("0000feff")};
        ArrayList arrayList = new ArrayList(new d00(k41VarArr, false));
        ac1.m223W(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(-1);
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < 5) {
            arrayList2.set(zl5.m13033l(arrayList, k41VarArr[i2]), Integer.valueOf(i3));
            i2++;
            i3++;
        }
        if (((k41) arrayList.get(0)).mo1486d() <= 0) {
            fr2.m3618q("the empty byte string is not a supported option");
            return;
        }
        int i4 = 0;
        while (i4 < arrayList.size()) {
            k41 k41Var2 = (k41) arrayList.get(i4);
            int i5 = i4 + 1;
            int i6 = i5;
            while (i6 < arrayList.size()) {
                k41 k41Var3 = (k41) arrayList.get(i6);
                k41Var3.getClass();
                k41Var2.getClass();
                if (!k41Var3.mo1492l(0, k41Var2, k41Var2.mo1486d())) {
                    break;
                }
                if (k41Var3.mo1486d() == k41Var2.mo1486d()) {
                    px7.m8573j(k41Var3, "duplicate option: ");
                    return;
                } else if (((Number) arrayList2.get(i6)).intValue() > ((Number) arrayList2.get(i4)).intValue()) {
                    arrayList.remove(i6);
                    ((Number) arrayList2.remove(i6)).intValue();
                } else {
                    i6++;
                }
            }
            i4 = i5;
        }
        s01 s01Var = new s01();
        lq4.m6947f(0L, s01Var, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i7 = (int) (s01Var.f31374j / 4);
        int[] iArr = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr[i8] = s01Var.m9483y();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m10818a(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbM10176s = tc5.m10176s(j, "length=", ", offset=");
            sbM10176s.append(j2);
            sbM10176s.append(", count=");
            sbM10176s.append(j2);
            throw new ArrayIndexOutOfBoundsException(sbM10176s.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m10819b(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m10820c(int i, int i2, String str, String str2) {
        while (i < i2) {
            if (nl8.m7642d0(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: d */
    public static final int m10821d(String str, char c, int i, int i2) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m10822e(String str, char c, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return m10821d(str, c, i, i2);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m10823f(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final int m10824g(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (z14.m12820t(cCharAt, 31) <= 0 || z14.m12820t(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public static final int m10825h(int i, String str, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: i */
    public static final int m10826i(int i, String str, int i2) {
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: j */
    public static final String[] m10827j(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m10828k(String str) {
        str.getClass();
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    /* JADX INFO: renamed from: l */
    public static final int m10829l(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' > c || c >= 'G') {
            return -1;
        }
        return c - '7';
    }

    /* JADX INFO: renamed from: m */
    public static final int m10830m(ue7 ue7Var) {
        return ((ue7Var.readByte() & 255) << 16) | ((ue7Var.readByte() & 255) << 8) | (ue7Var.readByte() & 255);
    }

    /* JADX INFO: renamed from: n */
    public static final int m10831n(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
