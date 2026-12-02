package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class az1 {

    /* JADX INFO: renamed from: a */
    public static final List f1868a = zl5.m13005E("***, dd MMM YYYY hh:mm:ss zzz", "****, dd-MMM-YYYY hh:mm:ss zzz", "*** MMM d hh:mm:ss YYYY", "***, dd-MMM-YYYY hh:mm:ss zzz", "***, dd-MMM-YYYY hh-mm-ss zzz", "***, dd MMM YYYY hh:mm:ss zzz", "*** dd-MMM-YYYY hh:mm:ss zzz", "*** dd MMM YYYY hh:mm:ss zzz", "*** dd-MMM-YYYY hh-mm-ss zzz", "***,dd-MMM-YYYY hh:mm:ss zzz", "*** MMM d YYYY hh:mm:ss zzz");

    /* JADX INFO: renamed from: a */
    public static final d93 m708a(String str) {
        String string = nl8.m7639L0(str).toString();
        for (String str2 : f1868a) {
            try {
                str2.getClass();
                b0a b0aVar = new b0a();
                b0aVar.f1944i = str2;
                if (str2.length() > 0) {
                    return b0aVar.m814w(str);
                }
                fr2.m3619r("Date parser pattern shouldn't be empty.");
                throw null;
            } catch (i24 unused) {
            }
        }
        fr2.m3613l(string, "Failed to parse date: ");
        return null;
    }
}
