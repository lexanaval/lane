package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ol8 extends s85 {
    /* JADX INFO: renamed from: I */
    public static String m8083I(String str) {
        return d48.m2225F0(new r79(new q00(str, (byte) 4), new s87("    ", (byte) 8)), "\n");
    }

    /* JADX INFO: renamed from: J */
    public static String m8084J(String str) {
        List listM7658t0 = nl8.m7658t0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM7658t0) {
            if (!nl8.m7654p0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!vv6.m11133s(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Integer num = (Integer) xb1.m12070u0(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listM7658t0.size();
        int size2 = listM7658t0.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listM7658t0.iterator();
        while (true) {
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length3);
                xb1.m12065p0(arrayList3, sb, "\n", null, 124);
                return sb.toString();
            }
            Object next = it.next();
            int i3 = i + 1;
            if (i < 0) {
                zl5.m13018R();
                throw null;
            }
            String str3 = (String) next;
            String strM7644f0 = ((i == 0 || i == size2) && nl8.m7654p0(str3)) ? null : nl8.m7644f0(iIntValue, str3);
            if (strM7644f0 != null) {
                arrayList3.add(strM7644f0);
            }
            i = i3;
        }
    }

    /* JADX INFO: renamed from: K */
    public static String m8085K(String str) {
        if (nl8.m7654p0("|")) {
            fr2.m3618q("marginPrefix must be non-blank string.");
            return null;
        }
        List listM7658t0 = nl8.m7658t0(str);
        int length = str.length();
        listM7658t0.size();
        int size = listM7658t0.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listM7658t0) {
            int i2 = i + 1;
            if (i < 0) {
                zl5.m13018R();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && nl8.m7654p0(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!vv6.m11133s(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 == -1 || !ul8.m10760X(i3, str2, "|", false)) ? null : str2.substring("|".length() + i3);
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        xb1.m12065p0(arrayList, sb, "\n", null, 124);
        return sb.toString();
    }
}
