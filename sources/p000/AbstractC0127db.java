package p000;

import java.util.List;

/* JADX INFO: renamed from: db */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0127db {

    /* JADX INFO: renamed from: a */
    public static final xk7 f5786a = new xk7("[0-9]{4}(?:-[0-9]{2}){0,2}");

    /* JADX INFO: renamed from: a */
    public static final C0421lb m2286a(String str) {
        int i;
        str.getClass();
        String string = nl8.m7639L0(str).toString();
        if (!f5786a.m12222d(string)) {
            return null;
        }
        List listM7664z0 = nl8.m7664z0(string, new char[]{'-'});
        Integer numM10762Z = ul8.m10762Z((String) listM7664z0.get(0));
        if (numM10762Z == null) {
            return null;
        }
        int iIntValue = numM10762Z.intValue();
        if (1 > iIntValue || iIntValue >= 10000) {
            numM10762Z = null;
        }
        if (numM10762Z == null) {
            return null;
        }
        int iIntValue2 = numM10762Z.intValue();
        if (listM7664z0.size() == 1) {
            return new C0421lb(6, (String) listM7664z0.get(0), (String) null);
        }
        Integer numM10762Z2 = ul8.m10762Z((String) listM7664z0.get(1));
        if (numM10762Z2 == null) {
            return null;
        }
        int iIntValue3 = numM10762Z2.intValue();
        if (1 > iIntValue3 || iIntValue3 >= 13) {
            numM10762Z2 = null;
        }
        if (numM10762Z2 == null) {
            return null;
        }
        int iIntValue4 = numM10762Z2.intValue();
        String str2 = (String) zl5.m13005E(jd4.m5641b(mc4.f21510U6, new Object[0]), jd4.m5641b(mc4.f21464R5, new Object[0]), jd4.m5641b(mc4.f21556X7, new Object[0]), jd4.m5641b(mc4.f21473S, new Object[0]), jd4.m5641b(mc4.f21631c8, new Object[0]), jd4.m5641b(mc4.f21600a7, new Object[0]), jd4.m5641b(mc4.f21540W6, new Object[0]), jd4.m5641b(mc4.f21608b0, new Object[0]), jd4.m5641b(mc4.f21634cb, new Object[0]), jd4.m5641b(mc4.f21527V8, new Object[0]), jd4.m5641b(mc4.f21467R8, new Object[0]), jd4.m5641b(mc4.f21283F4, new Object[0])).get(iIntValue4 - 1);
        if (listM7664z0.size() == 2) {
            return new C0421lb(2, (String) listM7664z0.get(0), str2);
        }
        boolean z = iIntValue2 % 4 == 0 && (iIntValue2 % 100 != 0 || iIntValue2 % 400 == 0);
        if (iIntValue4 != 2) {
            i = (iIntValue4 == 4 || iIntValue4 == 6 || iIntValue4 == 9 || iIntValue4 == 11) ? 30 : 31;
        } else {
            i = z ? 29 : 28;
        }
        Integer numM10762Z3 = ul8.m10762Z((String) listM7664z0.get(2));
        if (numM10762Z3 == null) {
            return null;
        }
        int iIntValue5 = numM10762Z3.intValue();
        if (1 > iIntValue5 || iIntValue5 > i) {
            numM10762Z3 = null;
        }
        if (numM10762Z3 != null) {
            return new C0421lb((String) listM7664z0.get(0), String.valueOf(numM10762Z3.intValue()), str2);
        }
        return null;
    }
}
