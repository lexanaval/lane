package p000;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p41 {

    /* JADX INFO: renamed from: c */
    public static final String f26790c;

    /* JADX INFO: renamed from: d */
    public static final Set f26791d;

    /* JADX INFO: renamed from: e */
    public static final p41 f26792e;

    /* JADX INFO: renamed from: f */
    public static final p41 f26793f;

    /* JADX INFO: renamed from: a */
    public final String f26794a;

    /* JADX INFO: renamed from: b */
    public final String f26795b;

    static {
        String strM11203q = vz4.m11203q("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f26790c = strM11203q;
        String strM11203q2 = vz4.m11203q("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String strM11203q3 = vz4.m11203q("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f26791d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new ho2("proto"), new ho2("json"))));
        f26792e = new p41(strM11203q, null);
        f26793f = new p41(strM11203q2, strM11203q3);
    }

    public p41(String str, String str2) {
        this.f26794a = str;
        this.f26795b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static p41 m8313a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            fr2.m3618q("Version marker missing from extras");
            return null;
        }
        String[] strArrSplit = str.substring(2).split("\\Q\\\\E", 2);
        if (strArrSplit.length != 2) {
            fr2.m3618q("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            fr2.m3618q("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = strArrSplit[1];
        return new p41(str2, str3.isEmpty() ? null : str3);
    }
}
