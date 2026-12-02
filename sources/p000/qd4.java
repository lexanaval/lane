package p000;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qd4 implements sd9 {

    /* JADX INFO: renamed from: a */
    public final oa1 f28649a;

    /* JADX INFO: renamed from: b */
    public final sd9 f28650b;

    public qd4(oa1 oa1Var, sd9 sd9Var) {
        oa1Var.getClass();
        sd9Var.getClass();
        this.f28649a = oa1Var;
        this.f28650b = sd9Var;
    }

    @Override // p000.sd9
    /* JADX INFO: renamed from: a */
    public final void mo8697a(String str) {
        str.getClass();
        hc4 hc4VarM6725a = lc4.m6725a(str);
        if (hc4VarM6725a != null) {
            this.f28649a.m7896M(hc4VarM6725a, false);
            return;
        }
        wo4 wo4VarM12290y = xo4.m12290y(str);
        if (wo4VarM12290y != null) {
            String str2 = wo4VarM12290y.f39046c;
            String str3 = wo4VarM12290y.f39045b;
            String str4 = wo4VarM12290y.f39044a;
            Set setM9108q0 = r00.m9108q0(new String[]{"http", "https"});
            Locale locale = Locale.ROOT;
            String lowerCase = str4.toLowerCase(locale);
            lowerCase.getClass();
            if (setM9108q0.contains(lowerCase) && !nl8.m7654p0(str3)) {
                if (str4.equalsIgnoreCase("https")) {
                    Set set = lc4.f19533c;
                    String lowerCase2 = str3.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (set.contains(lowerCase2) && (ul8.m10761Y(str2, "/share/", false) || ul8.m10761Y(str2, "/playlist-invites/", false))) {
                        fr2.m3618q("Invalid Lane link");
                        return;
                    }
                }
                this.f28650b.mo8697a(str);
                return;
            }
        }
        fr2.m3618q("Unsupported link");
    }
}
