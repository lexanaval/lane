package p000;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ie3 {

    /* JADX INFO: renamed from: a */
    public final sz8 f14421a;

    /* JADX INFO: renamed from: b */
    public final m91 f14422b;

    /* JADX INFO: renamed from: c */
    public final List f14423c;

    /* JADX INFO: renamed from: d */
    public final rp8 f14424d;

    public ie3(sz8 sz8Var, m91 m91Var, List list, w73 w73Var) {
        this.f14421a = sz8Var;
        this.f14422b = m91Var;
        this.f14423c = list;
        this.f14424d = new rp8(new C0346jb(w73Var, (byte) 13));
    }

    /* JADX INFO: renamed from: a */
    public final List m5042a() {
        return (List) this.f14424d.getValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ie3)) {
            return false;
        }
        ie3 ie3Var = (ie3) obj;
        return ie3Var.f14421a == this.f14421a && ie3Var.f14422b == this.f14422b && z14.m12812k(ie3Var.m5042a(), m5042a()) && ie3Var.f14423c.equals(this.f14423c);
    }

    public final int hashCode() {
        return this.f14423c.hashCode() + ((m5042a().hashCode() + ((this.f14422b.hashCode() + ((this.f14421a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> listM5042a = m5042a();
        ArrayList arrayList = new ArrayList(yb1.m12566V(listM5042a, 10));
        for (Certificate certificate : listM5042a) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                type2.getClass();
            }
            arrayList.add(type2);
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.f14421a);
        sb.append(" cipherSuite=");
        sb.append(this.f14422b);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List<Certificate> list = this.f14423c;
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(list, 10));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                type.getClass();
            }
            arrayList2.add(type);
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
