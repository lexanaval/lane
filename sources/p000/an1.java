package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class an1 extends AbstractC0375k2 {

    /* JADX INFO: renamed from: n */
    public static final an1 f1089n = new an1("*", "*", wn2.f38991i);

    /* JADX INFO: renamed from: l */
    public final String f1090l;

    /* JADX INFO: renamed from: m */
    public final String f1091m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an1(String str, String str2, List list) {
        super(str + '/' + str2, list);
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f1090l = str;
        this.f1091m = str2;
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m420a1(an1 an1Var) {
        boolean zM10755S;
        an1Var.getClass();
        String str = an1Var.f1091m;
        String str2 = an1Var.f1090l;
        if (!z14.m12812k(str2, "*") && !ul8.m10755S(str2, this.f1090l, true)) {
            return false;
        }
        if (!z14.m12812k(str, "*") && !ul8.m10755S(str, this.f1091m, true)) {
            return false;
        }
        for (xe3 xe3Var : (List) an1Var.f17150k) {
            String str3 = xe3Var.f40181a;
            String str4 = xe3Var.f40182b;
            if (!z14.m12812k(str3, "*")) {
                String strM5971Y0 = m5971Y0(str3);
                zM10755S = z14.m12812k(str4, "*") ? strM5971Y0 != null : ul8.m10755S(strM5971Y0, str4, true);
            } else if (!z14.m12812k(str4, "*")) {
                List list = (List) this.f17150k;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (ul8.m10755S(((xe3) it.next()).f40182b, str4, true)) {
                            }
                        }
                    }
                }
            }
            if (!zM10755S) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (p000.ul8.m10755S(r1.f40182b, r7, true) != false) goto L20;
     */
    /* JADX INFO: renamed from: b1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p000.an1 m421b1(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f17150k
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            if (r1 == 0) goto L4c
            r2 = 1
            if (r1 == r2) goto L34
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L4c
            java.util.Iterator r1 = r0.iterator()
        L17:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L4c
            java.lang.Object r3 = r1.next()
            xe3 r3 = (p000.xe3) r3
            java.lang.String r4 = r3.f40181a
            boolean r4 = p000.ul8.m10755S(r4, r6, r2)
            if (r4 == 0) goto L17
            java.lang.String r3 = r3.f40182b
            boolean r3 = p000.ul8.m10755S(r3, r7, r2)
            if (r3 == 0) goto L17
            goto L4b
        L34:
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            xe3 r1 = (p000.xe3) r1
            java.lang.String r3 = r1.f40181a
            boolean r3 = p000.ul8.m10755S(r3, r6, r2)
            if (r3 == 0) goto L4c
            java.lang.String r1 = r1.f40182b
            boolean r1 = p000.ul8.m10755S(r1, r7, r2)
            if (r1 == 0) goto L4c
        L4b:
            return r5
        L4c:
            an1 r1 = new an1
            java.lang.Object r2 = r5.f17149j
            java.lang.String r2 = (java.lang.String) r2
            xe3 r3 = new xe3
            r3.<init>(r6, r7)
            java.util.ArrayList r6 = p000.xb1.m12074y0(r0, r3)
            java.lang.String r7 = r5.f1090l
            java.lang.String r5 = r5.f1091m
            r1.<init>(r7, r5, r2, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.an1.m421b1(java.lang.String, java.lang.String):an1");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof an1)) {
            return false;
        }
        an1 an1Var = (an1) obj;
        return ul8.m10755S(this.f1090l, an1Var.f1090l, true) && ul8.m10755S(this.f1091m, an1Var.f1091m, true) && z14.m12812k((List) this.f17150k, (List) an1Var.f17150k);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.f1090l.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.f1091m.toLowerCase(locale);
        lowerCase2.getClass();
        int iHashCode2 = lowerCase2.hashCode();
        return (((List) this.f17150k).hashCode() * 31) + iHashCode2 + (iHashCode * 31) + iHashCode;
    }

    public an1(String str, String str2, String str3, ArrayList arrayList) {
        super(str3, arrayList);
        this.f1090l = str;
        this.f1091m = str2;
    }
}
