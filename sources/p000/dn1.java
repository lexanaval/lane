package p000;

import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dn1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f6394a = 0;

    static {
        r00.m9108q0(new String[]{"json", "ld+json", "xml", "xhtml+xml", "rss+xml", "atom+xml", "x-www-form-urlencoded", "svg+xml"});
    }

    /* JADX INFO: renamed from: a */
    public static final Charset m2428a(AbstractC0375k2 abstractC0375k2) {
        abstractC0375k2.getClass();
        String strM5971Y0 = abstractC0375k2.m5971Y0("charset");
        if (strM5971Y0 == null) {
            return null;
        }
        try {
            Charset charset = z81.f43002a;
            Charset charsetForName = Charset.forName(strM5971Y0);
            charsetForName.getClass();
            return charsetForName;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final an1 m2429b(an1 an1Var, Charset charset) {
        an1Var.getClass();
        charset.getClass();
        String lowerCase = an1Var.f1090l.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (!lowerCase.equals("text")) {
            return an1Var;
        }
        String strName = charset.name();
        strName.getClass();
        return an1Var.m421b1("charset", strName);
    }
}
