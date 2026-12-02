package p000;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eb9 implements Serializable {

    /* JADX INFO: renamed from: k */
    public static final eb9 f7440k;

    /* JADX INFO: renamed from: l */
    public static final eb9 f7441l;

    /* JADX INFO: renamed from: m */
    public static final LinkedHashMap f7442m;

    /* JADX INFO: renamed from: i */
    public final String f7443i;

    /* JADX INFO: renamed from: j */
    public final short f7444j;

    static {
        eb9 eb9Var = new eb9(80, "http");
        f7440k = eb9Var;
        eb9 eb9Var2 = new eb9(443, "https");
        f7441l = eb9Var2;
        List listM13005E = zl5.m13005E(eb9Var, eb9Var2, new eb9(80, "ws"), new eb9(443, "wss"), new eb9(1080, "socks"));
        int iM9521t = s05.m9521t(yb1.m12566V(listM13005E, 10));
        if (iM9521t < 16) {
            iM9521t = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t);
        for (Object obj : listM13005E) {
            linkedHashMap.put(((eb9) obj).f7443i, obj);
        }
        f7442m = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public eb9(int i, String str) {
        this.f7443i = str;
        this.f7444j = i;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.toLowerCase(cCharAt) != cCharAt) {
                fr2.m3618q("All characters should be lower case");
                throw null;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb9)) {
            return false;
        }
        eb9 eb9Var = (eb9) obj;
        return this.f7443i.equals(eb9Var.f7443i) && this.f7444j == eb9Var.f7444j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7444j) + (this.f7443i.hashCode() * 31);
    }

    public final String toString() {
        return "URLProtocol(name=" + this.f7443i + ", defaultPort=" + ((int) this.f7444j) + ')';
    }
}
