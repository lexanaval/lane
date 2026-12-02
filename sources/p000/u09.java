package p000;

import android.util.Log;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u09 {

    /* JADX INFO: renamed from: d */
    public static final Pattern f34952d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a */
    public final String f34953a;

    /* JADX INFO: renamed from: b */
    public final String f34954b;

    /* JADX INFO: renamed from: c */
    public final String f34955c;

    public u09(String str, String str2) {
        String strSubstring;
        if (str2 == null || !str2.startsWith("/topics/")) {
            strSubstring = str2;
        } else {
            Log.w("FirebaseMessaging", "Format /topics/topic-name is deprecated. Only 'topic-name' should be used in " + str + ".");
            strSubstring = str2.substring(8);
        }
        if (strSubstring == null || !f34952d.matcher(strSubstring).matches()) {
            fr2.m3618q(ml1.m7224l("Invalid topic name: ", strSubstring, " does not match the allowed format [a-zA-Z0-9-_.~%]{1,900}."));
            throw null;
        }
        this.f34953a = strSubstring;
        this.f34954b = str;
        this.f34955c = str + "!" + str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u09)) {
            return false;
        }
        u09 u09Var = (u09) obj;
        return this.f34953a.equals(u09Var.f34953a) && this.f34954b.equals(u09Var.f34954b);
    }

    public final int hashCode() {
        return Objects.hash(this.f34954b, this.f34953a);
    }
}
