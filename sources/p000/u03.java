package p000;

import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u03 {

    /* JADX INFO: renamed from: a */
    public final String f34931a;

    /* JADX INFO: renamed from: b */
    public final String f34932b;

    /* JADX INFO: renamed from: c */
    public final String f34933c;

    /* JADX INFO: renamed from: d */
    public final List f34934d;

    /* JADX INFO: renamed from: e */
    public final String f34935e;

    /* JADX INFO: renamed from: f */
    public final String f34936f;

    /* JADX INFO: renamed from: g */
    public final String f34937g;

    public u03(String str, String str2, String str3, List list, String str4, String str5) {
        str.getClass();
        this.f34931a = str;
        str2.getClass();
        this.f34932b = str2;
        this.f34933c = str3;
        list.getClass();
        this.f34934d = list;
        this.f34935e = str4;
        this.f34936f = str5;
        this.f34937g = ml1.m7225m(ml1.m7228p(str, "-", str2, "-", str3), "-", str4, "-", str5);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontRequest {mProviderAuthority: ");
        sb.append(this.f34931a);
        sb.append(", mProviderPackage: ");
        sb.append(this.f34932b);
        sb.append(", mQuery: ");
        sb.append(this.f34933c);
        sb.append(", mSystemFont: ");
        sb.append(this.f34935e);
        sb.append(", mVariationSettings: ");
        StringBuilder sb2 = new StringBuilder(ov6.m8187o(sb, this.f34936f, ", mCertificates:"));
        int i = 0;
        while (true) {
            List list = this.f34934d;
            if (i >= list.size()) {
                sb2.append("}mCertificatesArray: 0");
                return sb2.toString();
            }
            sb2.append(" [");
            List list2 = (List) list.get(i);
            for (int i2 = 0; i2 < list2.size(); i2++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
            i++;
        }
    }
}
