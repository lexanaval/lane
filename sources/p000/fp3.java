package p000;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fp3 implements Comparable {

    /* JADX INFO: renamed from: k */
    public static final fp3 f9749k;

    /* JADX INFO: renamed from: l */
    public static final fp3 f9750l;

    /* JADX INFO: renamed from: m */
    public static final fp3 f9751m;

    /* JADX INFO: renamed from: n */
    public static final fp3 f9752n;

    /* JADX INFO: renamed from: o */
    public static final fp3 f9753o;

    /* JADX INFO: renamed from: p */
    public static final fp3 f9754p;

    /* JADX INFO: renamed from: q */
    public static final fp3 f9755q;

    /* JADX INFO: renamed from: r */
    public static final fp3 f9756r;

    /* JADX INFO: renamed from: s */
    public static final fp3 f9757s;

    /* JADX INFO: renamed from: t */
    public static final fp3 f9758t;

    /* JADX INFO: renamed from: u */
    public static final fp3 f9759u;

    /* JADX INFO: renamed from: v */
    public static final fp3 f9760v;

    /* JADX INFO: renamed from: w */
    public static final fp3 f9761w;

    /* JADX INFO: renamed from: i */
    public final int f9762i;

    /* JADX INFO: renamed from: j */
    public final String f9763j;

    static {
        fp3 fp3Var = new fp3(100, "Continue");
        fp3 fp3Var2 = new fp3(101, "Switching Protocols");
        fp3 fp3Var3 = new fp3(102, "Processing");
        fp3 fp3Var4 = new fp3(200, "OK");
        f9749k = fp3Var4;
        fp3 fp3Var5 = new fp3(201, "Created");
        f9750l = fp3Var5;
        fp3 fp3Var6 = new fp3(202, "Accepted");
        fp3 fp3Var7 = new fp3(203, "Non-Authoritative Information");
        fp3 fp3Var8 = new fp3(204, "No Content");
        f9751m = fp3Var8;
        fp3 fp3Var9 = new fp3(205, "Reset Content");
        fp3 fp3Var10 = new fp3(206, "Partial Content");
        fp3 fp3Var11 = new fp3(207, "Multi-Status");
        fp3 fp3Var12 = new fp3(300, "Multiple Choices");
        fp3 fp3Var13 = new fp3(301, "Moved Permanently");
        f9752n = fp3Var13;
        fp3 fp3Var14 = new fp3(302, "Found");
        f9753o = fp3Var14;
        fp3 fp3Var15 = new fp3(303, "See Other");
        f9754p = fp3Var15;
        fp3 fp3Var16 = new fp3(304, "Not Modified");
        f9755q = fp3Var16;
        fp3 fp3Var17 = new fp3(305, "Use Proxy");
        fp3 fp3Var18 = new fp3(306, "Switch Proxy");
        fp3 fp3Var19 = new fp3(307, "Temporary Redirect");
        f9756r = fp3Var19;
        fp3 fp3Var20 = new fp3(308, "Permanent Redirect");
        f9757s = fp3Var20;
        fp3 fp3Var21 = new fp3(400, "Bad Request");
        f9758t = fp3Var21;
        fp3 fp3Var22 = new fp3(401, "Unauthorized");
        f9759u = fp3Var22;
        fp3 fp3Var23 = new fp3(402, "Payment Required");
        fp3 fp3Var24 = new fp3(403, "Forbidden");
        f9760v = fp3Var24;
        fp3 fp3Var25 = new fp3(404, "Not Found");
        fp3 fp3Var26 = new fp3(405, "Method Not Allowed");
        fp3 fp3Var27 = new fp3(406, "Not Acceptable");
        fp3 fp3Var28 = new fp3(407, "Proxy Authentication Required");
        fp3 fp3Var29 = new fp3(408, "Request Timeout");
        fp3 fp3Var30 = new fp3(409, "Conflict");
        fp3 fp3Var31 = new fp3(410, "Gone");
        fp3 fp3Var32 = new fp3(411, "Length Required");
        fp3 fp3Var33 = new fp3(412, "Precondition Failed");
        fp3 fp3Var34 = new fp3(413, "Payload Too Large");
        fp3 fp3Var35 = new fp3(414, "Request-URI Too Long");
        fp3 fp3Var36 = new fp3(415, "Unsupported Media Type");
        fp3 fp3Var37 = new fp3(416, "Requested Range Not Satisfiable");
        fp3 fp3Var38 = new fp3(417, "Expectation Failed");
        fp3 fp3Var39 = new fp3(422, "Unprocessable Entity");
        fp3 fp3Var40 = new fp3(423, "Locked");
        fp3 fp3Var41 = new fp3(424, "Failed Dependency");
        fp3 fp3Var42 = new fp3(425, "Too Early");
        fp3 fp3Var43 = new fp3(426, "Upgrade Required");
        fp3 fp3Var44 = new fp3(429, "Too Many Requests");
        f9761w = fp3Var44;
        List listM13005E = zl5.m13005E(fp3Var, fp3Var2, fp3Var3, fp3Var4, fp3Var5, fp3Var6, fp3Var7, fp3Var8, fp3Var9, fp3Var10, fp3Var11, fp3Var12, fp3Var13, fp3Var14, fp3Var15, fp3Var16, fp3Var17, fp3Var18, fp3Var19, fp3Var20, fp3Var21, fp3Var22, fp3Var23, fp3Var24, fp3Var25, fp3Var26, fp3Var27, fp3Var28, fp3Var29, fp3Var30, fp3Var31, fp3Var32, fp3Var33, fp3Var34, fp3Var35, fp3Var36, fp3Var37, fp3Var38, fp3Var39, fp3Var40, fp3Var41, fp3Var42, fp3Var43, fp3Var44, new fp3(431, "Request Header Fields Too Large"), new fp3(500, "Internal Server Error"), new fp3(501, "Not Implemented"), new fp3(502, "Bad Gateway"), new fp3(503, "Service Unavailable"), new fp3(504, "Gateway Timeout"), new fp3(505, "HTTP Version Not Supported"), new fp3(506, "Variant Also Negotiates"), new fp3(507, "Insufficient Storage"));
        int iM9521t = s05.m9521t(yb1.m12566V(listM13005E, 10));
        if (iM9521t < 16) {
            iM9521t = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t);
        for (Object obj : listM13005E) {
            linkedHashMap.put(Integer.valueOf(((fp3) obj).f9762i), obj);
        }
    }

    public fp3(int i, String str) {
        str.getClass();
        this.f9762i = i;
        this.f9763j = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        fp3 fp3Var = (fp3) obj;
        fp3Var.getClass();
        return this.f9762i - fp3Var.f9762i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fp3) && ((fp3) obj).f9762i == this.f9762i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9762i);
    }

    public final String toString() {
        return this.f9762i + ' ' + this.f9763j;
    }
}
