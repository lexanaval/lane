package p000;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class br5 implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    public static final br5 f3177a = new br5();

    /* JADX INFO: renamed from: a */
    public static List m1312a(X509Certificate x509Certificate, int i) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                ArrayList arrayList = new ArrayList();
                for (List<?> list : subjectAlternativeNames) {
                    if (list != null && list.size() >= 2 && z14.m12812k(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                        arrayList.add((String) obj);
                    }
                }
                return arrayList;
            }
        } catch (CertificateParsingException unused) {
        }
        return wn2.f38991i;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1313b(String str) {
        long j;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            fr2.m3611j(tc5.m10168k(length2, "endIndex < beginIndex: ", " < 0"));
            return false;
        }
        if (length2 > str.length()) {
            fr2.m3610i(str.length(), tc5.m10175r(length2, "endIndex > string.length: ", " > "));
            return false;
        }
        long j2 = 0;
        int i = 0;
        while (i < length2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                j2++;
            } else {
                if (cCharAt < 2048) {
                    j = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    j = 3;
                } else {
                    int i2 = i + 1;
                    char cCharAt2 = i2 < length2 ? str.charAt(i2) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j2++;
                        i = i2;
                    } else {
                        j2 += 4;
                        i += 2;
                    }
                }
                j2 += j;
            }
            i++;
        }
        return length == ((int) j2);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX INFO: renamed from: c */
    public static boolean m1314c(String str, X509Certificate x509Certificate) {
        boolean zEquals;
        int length;
        str.getClass();
        if (nr9.f24284a.m12222d(str)) {
            String strM7700b = nr9.m7700b(str);
            List listM1312a = m1312a(x509Certificate, 7);
            if (!listM1312a.isEmpty()) {
                Iterator it = listM1312a.iterator();
                while (it.hasNext()) {
                    if (z14.m12812k(strM7700b, nr9.m7700b((String) it.next()))) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (m1313b(str)) {
            Locale locale = Locale.US;
            locale.getClass();
            str = str.toLowerCase(locale);
            str.getClass();
        }
        List<String> listM1312a2 = m1312a(x509Certificate, 2);
        if (!listM1312a2.isEmpty()) {
            for (String lowerCase : listM1312a2) {
                if (str.length() == 0 || ul8.m10761Y(str, ".", false) || ul8.m10754R(str, "..", false) || lowerCase == null || lowerCase.length() == 0 || ul8.m10761Y(lowerCase, ".", false) || ul8.m10754R(lowerCase, "..", false)) {
                    zEquals = false;
                } else {
                    String strConcat = !ul8.m10754R(str, ".", false) ? str.concat(".") : str;
                    if (!ul8.m10754R(lowerCase, ".", false)) {
                        lowerCase = lowerCase.concat(".");
                    }
                    if (m1313b(lowerCase)) {
                        Locale locale2 = Locale.US;
                        locale2.getClass();
                        lowerCase = lowerCase.toLowerCase(locale2);
                        lowerCase.getClass();
                    }
                    if (!nl8.m7641c0(lowerCase, "*", false)) {
                        zEquals = strConcat.equals(lowerCase);
                    } else if (!ul8.m10761Y(lowerCase, "*.", false) || nl8.m7651m0(lowerCase, '*', 1, 4) != -1 || strConcat.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                        zEquals = false;
                    } else {
                        String strSubstring = lowerCase.substring(1);
                        if (!ul8.m10754R(strConcat, strSubstring, false) || ((length = strConcat.length() - strSubstring.length()) > 0 && nl8.m7657s0(strConcat, '.', length - 1, 4) != -1)) {
                            zEquals = false;
                        } else {
                            zEquals = true;
                        }
                    }
                }
                if (zEquals) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        str.getClass();
        sSLSession.getClass();
        if (m1313b(str)) {
            try {
                Certificate certificate = sSLSession.getPeerCertificates()[0];
                certificate.getClass();
                return m1314c(str, (X509Certificate) certificate);
            } catch (SSLException unused) {
            }
        }
        return false;
    }
}
