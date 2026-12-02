package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class di7 {

    /* JADX INFO: renamed from: a */
    public static final xk7 f6222a = new xk7("[a-z]{2,3}(-[a-z0-9]{2,8})*");

    /* JADX INFO: renamed from: a */
    public static final List m2407a(String str) {
        int i = 0;
        List listM7664z0 = nl8.m7664z0(str, new char[]{','});
        ArrayList arrayList = new ArrayList(yb1.m12566V(listM7664z0, 10));
        Iterator it = listM7664z0.iterator();
        while (it.hasNext()) {
            String lowerCase = nl8.m7639L0((String) it.next()).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(lowerCase);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return xb1.m12040T0(xb1.m12044X0(arrayList2));
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m2408b(int i, String str) {
        if (!nl8.m7654p0(str) && str.equals(nl8.m7639L0(str).toString()) && str.length() <= i) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (cCharAt >= ' ' && cCharAt != 127) {
                }
            }
            return true;
        }
        return false;
    }
}
