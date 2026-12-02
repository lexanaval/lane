package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wx6 {

    /* JADX INFO: renamed from: a */
    public static final Set f39430a = r00.m9108q0(new String[]{"gif/simpson", "gif/wtf", "gif/nyan-cat"});

    /* JADX INFO: renamed from: a */
    public static final String m11713a(cp7 cp7Var) {
        String str;
        if (cp7Var != null) {
            String str2 = cp7Var.f4915d;
            if (str2 != null && !ul8.m10755S(nl8.m7639L0(nl8.m7634G0(str2, ';')).toString(), "image/gif", true)) {
                cp7Var = null;
            }
            if (cp7Var != null && (str = cp7Var.f4913b) != null && ul8.m10761Y(str, "https://", true)) {
                return str;
            }
        }
        return null;
    }
}
