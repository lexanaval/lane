package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kn3 {
    static {
        k41 k41Var = k41.f17258l;
        C0769up.m10779s("\"\\");
        C0769up.m10779s("\t ,=");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m6349a(dq7 dq7Var) {
        if (z14.m12812k((String) dq7Var.f6521i.f43662c, "HEAD")) {
            return false;
        }
        int i = dq7Var.f6524l;
        if (((i < 100 || i >= 200) && i != 204 && i != 304) || wx9.m11719e(dq7Var) != -1) {
            return true;
        }
        String strM274a = dq7Var.f6526n.m274a("Transfer-Encoding");
        if (strM274a == null) {
            strM274a = null;
        }
        return "chunked".equalsIgnoreCase(strM274a);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:15:0x006e  */
    /* JADX INFO: renamed from: b */
    public static final void m6350b(hf3 hf3Var, mp3 mp3Var, af3 af3Var) {
        List listUnmodifiableList;
        rn1 rn1Var;
        rn1 rn1Var2;
        String strSubstring;
        hf3Var.getClass();
        mp3Var.getClass();
        af3Var.getClass();
        if (hf3Var == hf3.f12689o) {
            return;
        }
        Pattern pattern = rn1.f30793k;
        List listM275c = af3Var.m275c("Set-Cookie");
        int size = listM275c.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            String str = (String) listM275c.get(i);
            str.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c = ';';
            int iM10822e = ux9.m10822e(str, ';', 0, 0, 6);
            char c2 = '=';
            int iM10822e2 = ux9.m10822e(str, '=', 0, iM10822e, 2);
            if (iM10822e2 != iM10822e) {
                int iM10825h = ux9.m10825h(0, str, iM10822e2);
                String strSubstring2 = str.substring(iM10825h, ux9.m10826i(iM10825h, str, iM10822e2));
                if (strSubstring2.length() != 0 && ux9.m10824g(strSubstring2) == -1) {
                    int iM10825h2 = ux9.m10825h(iM10822e2 + 1, str, iM10822e);
                    String strSubstring3 = str.substring(iM10825h2, ux9.m10826i(iM10825h2, str, iM10822e));
                    if (ux9.m10824g(strSubstring3) == -1) {
                        int i2 = iM10822e + 1;
                        int length = str.length();
                        long j = 253402300799999L;
                        boolean z = false;
                        boolean z2 = false;
                        boolean z3 = false;
                        long jM7534U = 253402300799999L;
                        String str2 = null;
                        String strSubstring4 = null;
                        long j2 = -1;
                        boolean z4 = true;
                        String str3 = null;
                        while (true) {
                            if (i2 >= length) {
                                if (j2 == Long.MIN_VALUE) {
                                    j = Long.MIN_VALUE;
                                } else if (j2 != -1) {
                                    long j3 = jCurrentTimeMillis + (j2 <= 9223372036854775L ? j2 * 1000 : Long.MAX_VALUE);
                                    if (j3 >= jCurrentTimeMillis && j3 <= 253402300799999L) {
                                        j = j3;
                                    }
                                } else {
                                    j = jM7534U;
                                }
                                String str4 = mp3Var.f22590d;
                                if (str2 != null) {
                                    if (!z14.m12812k(str4, str2) && (!ul8.m10754R(str4, str2, false) || str4.charAt((str4.length() - str2.length()) - 1) != '.' || nr9.f24284a.m12222d(str4))) {
                                        rn1Var2 = null;
                                    }
                                    rn1Var = rn1Var2;
                                    break;
                                }
                                str2 = str4;
                                if (str4.length() == str2.length() || qb7.f28579d.m8694a(str2) != null) {
                                    if (strSubstring4 == null || !ul8.m10761Y(strSubstring4, "/", false)) {
                                        String strM7271b = mp3Var.m7271b();
                                        int iM7657s0 = nl8.m7657s0(strM7271b, '/', 0, 6);
                                        strSubstring4 = iM7657s0 != 0 ? strM7271b.substring(0, iM7657s0) : "/";
                                    }
                                    rn1Var2 = new rn1(strSubstring2, strSubstring3, j, str2, strSubstring4, z, z2, z3, z4, str3);
                                } else {
                                    rn1Var2 = null;
                                }
                                rn1Var = rn1Var2;
                                break;
                            }
                            int iM10821d = ux9.m10821d(str, c, i2, length);
                            int iM10821d2 = ux9.m10821d(str, c2, i2, iM10821d);
                            int iM10825h3 = ux9.m10825h(i2, str, iM10821d2);
                            String strSubstring5 = str.substring(iM10825h3, ux9.m10826i(iM10825h3, str, iM10821d2));
                            if (iM10821d2 < iM10821d) {
                                int iM10825h4 = ux9.m10825h(iM10821d2 + 1, str, iM10821d);
                                strSubstring = str.substring(iM10825h4, ux9.m10826i(iM10825h4, str, iM10821d));
                            } else {
                                strSubstring = "";
                            }
                            if (strSubstring5.equalsIgnoreCase("expires")) {
                                try {
                                    jM7534U = ni0.m7534U(strSubstring.length(), strSubstring);
                                    z3 = true;
                                } catch (NumberFormatException | IllegalArgumentException unused) {
                                }
                            } else if (strSubstring5.equalsIgnoreCase("max-age")) {
                                try {
                                    j2 = Long.parseLong(strSubstring);
                                    if (j2 <= 0) {
                                        j2 = Long.MIN_VALUE;
                                    }
                                } catch (NumberFormatException e) {
                                    Pattern patternCompile = Pattern.compile("-?\\d+");
                                    patternCompile.getClass();
                                    if (!patternCompile.matcher(strSubstring).matches()) {
                                        throw e;
                                    }
                                    j2 = ul8.m10761Y(strSubstring, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                }
                                z3 = true;
                            } else if (strSubstring5.equalsIgnoreCase("domain")) {
                                if (ul8.m10754R(strSubstring, ".", false)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                String strM7700b = nr9.m7700b(nl8.m7661w0(strSubstring, "."));
                                if (strM7700b == null) {
                                    throw new IllegalArgumentException();
                                }
                                str2 = strM7700b;
                                z4 = false;
                            } else if (strSubstring5.equalsIgnoreCase("path")) {
                                strSubstring4 = strSubstring;
                            } else if (strSubstring5.equalsIgnoreCase("secure")) {
                                z = true;
                            } else if (strSubstring5.equalsIgnoreCase("httponly")) {
                                z2 = true;
                            } else if (strSubstring5.equalsIgnoreCase("samesite")) {
                                str3 = strSubstring;
                            }
                            i2 = iM10821d + 1;
                            c = ';';
                            c2 = '=';
                        }
                    } else {
                        rn1Var = null;
                    }
                } else {
                    rn1Var = null;
                }
            } else {
                rn1Var = null;
            }
            if (rn1Var != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(rn1Var);
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        } else {
            listUnmodifiableList = null;
        }
        if (listUnmodifiableList == null) {
            listUnmodifiableList = wn2.f38991i;
        }
        listUnmodifiableList.isEmpty();
    }
}
