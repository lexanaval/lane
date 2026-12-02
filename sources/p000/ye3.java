package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ye3 {

    /* JADX INFO: renamed from: a */
    public static final Set f41740a = r00.m9108q0(new Character[]{'(', ')', '<', '>', '@', ',', ';', ':', '\\', '\"', '/', '[', ']', '?', '=', '{', '}', ' ', '\t', '\n', '\r'});

    /* JADX INFO: renamed from: a */
    public static final boolean m12608a(String str) {
        str.getClass();
        if (str.length() >= 2 && nl8.m7647i0(str) == '\"' && nl8.m7655q0(str) == '\"') {
            int i = 1;
            do {
                int iM7651m0 = nl8.m7651m0(str, '\"', i, 4);
                if (iM7651m0 == str.length() - 1) {
                    break;
                }
                int i2 = 0;
                for (int i3 = iM7651m0 - 1; str.charAt(i3) == '\\'; i3--) {
                    i2++;
                }
                if (i2 % 2 != 0) {
                    i = iM7651m0 + 1;
                }
            } while (i < str.length());
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final String m12609b(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder("\"");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt != '\\') {
                sb.append(cCharAt);
            } else {
                sb.append("\\\\");
            }
        }
        sb.append("\"");
        return sb.toString();
    }
}
