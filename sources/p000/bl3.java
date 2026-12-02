package p000;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bl3 {

    /* JADX INFO: renamed from: a */
    public static final te3[] f2909a;

    /* JADX INFO: renamed from: b */
    public static final Map f2910b;

    static {
        te3 te3Var = new te3(te3.f33807i, "");
        k41 k41Var = te3.f33804f;
        te3 te3Var2 = new te3(k41Var, "GET");
        te3 te3Var3 = new te3(k41Var, "POST");
        k41 k41Var2 = te3.f33805g;
        te3 te3Var4 = new te3(k41Var2, "/");
        te3 te3Var5 = new te3(k41Var2, "/index.html");
        k41 k41Var3 = te3.f33806h;
        te3 te3Var6 = new te3(k41Var3, "http");
        te3 te3Var7 = new te3(k41Var3, "https");
        k41 k41Var4 = te3.f33803e;
        te3[] te3VarArr = {te3Var, te3Var2, te3Var3, te3Var4, te3Var5, te3Var6, te3Var7, new te3(k41Var4, "200"), new te3(k41Var4, "204"), new te3(k41Var4, "206"), new te3(k41Var4, "304"), new te3(k41Var4, "400"), new te3(k41Var4, "404"), new te3(k41Var4, "500"), new te3("accept-charset", ""), new te3("accept-encoding", "gzip, deflate"), new te3("accept-language", ""), new te3("accept-ranges", ""), new te3("accept", ""), new te3("access-control-allow-origin", ""), new te3("age", ""), new te3("allow", ""), new te3("authorization", ""), new te3("cache-control", ""), new te3("content-disposition", ""), new te3("content-encoding", ""), new te3("content-language", ""), new te3("content-length", ""), new te3("content-location", ""), new te3("content-range", ""), new te3("content-type", ""), new te3("cookie", ""), new te3("date", ""), new te3("etag", ""), new te3("expect", ""), new te3("expires", ""), new te3("from", ""), new te3("host", ""), new te3("if-match", ""), new te3("if-modified-since", ""), new te3("if-none-match", ""), new te3("if-range", ""), new te3("if-unmodified-since", ""), new te3("last-modified", ""), new te3("link", ""), new te3("location", ""), new te3("max-forwards", ""), new te3("proxy-authenticate", ""), new te3("proxy-authorization", ""), new te3("range", ""), new te3("referer", ""), new te3("refresh", ""), new te3("retry-after", ""), new te3("server", ""), new te3("set-cookie", ""), new te3("strict-transport-security", ""), new te3("transfer-encoding", ""), new te3("user-agent", ""), new te3("vary", ""), new te3("via", ""), new te3("www-authenticate", "")};
        f2909a = te3VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61, 1.0f);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(te3VarArr[i].f33808a)) {
                linkedHashMap.put(te3VarArr[i].f33808a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        f2910b = mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: a */
    public static void m1211a(k41 k41Var) throws IOException {
        k41Var.getClass();
        int iMo1486d = k41Var.mo1486d();
        for (int i = 0; i < iMo1486d; i++) {
            byte bMo1490i = k41Var.mo1490i(i);
            if (65 <= bMo1490i && bMo1490i < 91) {
                bf2.m1141l("PROTOCOL_ERROR response malformed: mixed case name: ".concat(k41Var.m6017r()));
                return;
            }
        }
    }
}
