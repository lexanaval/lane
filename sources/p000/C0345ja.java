package p000;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: ja */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0345ja {

    /* JADX INFO: renamed from: a */
    public final ko3 f15943a;

    /* JADX INFO: renamed from: b */
    public final SocketFactory f15944b;

    /* JADX INFO: renamed from: c */
    public final SSLSocketFactory f15945c;

    /* JADX INFO: renamed from: d */
    public final HostnameVerifier f15946d;

    /* JADX INFO: renamed from: e */
    public final p71 f15947e;

    /* JADX INFO: renamed from: f */
    public final hf3 f15948f;

    /* JADX INFO: renamed from: g */
    public final ProxySelector f15949g;

    /* JADX INFO: renamed from: h */
    public final mp3 f15950h;

    /* JADX INFO: renamed from: i */
    public final List f15951i;

    /* JADX INFO: renamed from: j */
    public final List f15952j;

    public C0345ja(String str, int i, ko3 ko3Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, p71 p71Var, hf3 hf3Var, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        ko3Var.getClass();
        socketFactory.getClass();
        hf3Var.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.f15943a = ko3Var;
        this.f15944b = socketFactory;
        this.f15945c = sSLSocketFactory;
        this.f15946d = hostnameVerifier;
        this.f15947e = p71Var;
        this.f15948f = hf3Var;
        this.f15949g = proxySelector;
        lp3 lp3Var = new lp3();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            lp3Var.f20168a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                fr2.m3618q("unexpected scheme: ".concat(str2));
                throw null;
            }
            lp3Var.f20168a = "https";
        }
        String strM7700b = nr9.m7700b(a25.m66t(str, 0, 0, 7));
        if (strM7700b == null) {
            fr2.m3618q("unexpected host: ".concat(str));
            throw null;
        }
        lp3Var.f20171d = strM7700b;
        if (1 > i || i >= 65536) {
            fr2.m3611j(ov6.m8185m(i, "unexpected port: "));
            throw null;
        }
        lp3Var.f20172e = i;
        this.f15950h = lp3Var.m6926a();
        this.f15951i = wx9.m11723i(list);
        this.f15952j = wx9.m11723i(list2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5540a(C0345ja c0345ja) {
        return this.f15943a == c0345ja.f15943a && this.f15948f == c0345ja.f15948f && this.f15951i.equals(c0345ja.f15951i) && this.f15952j.equals(c0345ja.f15952j) && z14.m12812k(this.f15949g, c0345ja.f15949g) && z14.m12812k(this.f15945c, c0345ja.f15945c) && z14.m12812k(this.f15946d, c0345ja.f15946d) && z14.m12812k(this.f15947e, c0345ja.f15947e) && this.f15950h.f22591e == c0345ja.f15950h.f22591e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0345ja)) {
            return false;
        }
        C0345ja c0345ja = (C0345ja) obj;
        return this.f15950h.equals(c0345ja.f15950h) && m5540a(c0345ja);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f15947e) + ((Objects.hashCode(this.f15946d) + ((Objects.hashCode(this.f15945c) + ((this.f15949g.hashCode() + wv8.m11682a(wv8.m11682a((this.f15948f.hashCode() + ((this.f15943a.hashCode() + wv8.m11684c(527, this.f15950h.f22594h, 31)) * 31)) * 31, 31, this.f15951i), 31, this.f15952j)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        mp3 mp3Var = this.f15950h;
        sb.append(mp3Var.f22590d);
        sb.append(':');
        sb.append(mp3Var.f22591e);
        sb.append(", ");
        sb.append("proxySelector=" + this.f15949g);
        sb.append('}');
        return sb.toString();
    }
}
