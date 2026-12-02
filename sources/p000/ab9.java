package p000;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ab9 {

    /* JADX INFO: renamed from: k */
    public static final vd9 f474k = qp4.m8844c("http://localhost");

    /* JADX INFO: renamed from: a */
    public String f475a;

    /* JADX INFO: renamed from: b */
    public boolean f476b;

    /* JADX INFO: renamed from: c */
    public int f477c;

    /* JADX INFO: renamed from: d */
    public eb9 f478d;

    /* JADX INFO: renamed from: e */
    public String f479e;

    /* JADX INFO: renamed from: f */
    public String f480f;

    /* JADX INFO: renamed from: g */
    public String f481g;

    /* JADX INFO: renamed from: h */
    public List f482h;

    /* JADX INFO: renamed from: i */
    public cf3 f483i;

    /* JADX INFO: renamed from: j */
    public rg2 f484j;

    public ab9() {
        ay5.f1841b.getClass();
        zn2 zn2Var = zx5.f44059b;
        zn2Var.getClass();
        this.f475a = "";
        this.f476b = false;
        this.f477c = 0;
        this.f478d = null;
        this.f479e = null;
        this.f480f = null;
        Set set = kb1.f17554a;
        Charset charset = z81.f43002a;
        charset.getClass();
        StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        charsetEncoderNewEncoder.getClass();
        int length = "".length();
        t01 t01Var = new t01();
        dz0.m2638S(charsetEncoderNewEncoder, t01Var, "", 0, length);
        kb1.m6165g(t01Var, new s11(sb, (byte) 2));
        this.f481g = sb.toString();
        wn2 wn2Var = wn2.f38991i;
        this.f482h = new ArrayList(yb1.m12566V(wn2Var, 10));
        cf3 cf3Var = new cf3((byte) 1);
        for (String str : zn2Var.names()) {
            List<String> listMo5732d = zn2Var.mo5732d(str);
            listMo5732d = listMo5732d == null ? wn2Var : listMo5732d;
            String strM6163e = kb1.m6163e(str, false);
            ArrayList arrayList = new ArrayList(yb1.m12566V(listMo5732d, 10));
            for (String str2 : listMo5732d) {
                str2.getClass();
                arrayList.add(kb1.m6163e(str2, true));
            }
            cf3Var.mo5297j0(strM6163e, arrayList);
        }
        this.f483i = cf3Var;
        this.f484j = new rg2(cf3Var, (byte) 24);
    }

    /* JADX INFO: renamed from: a */
    public final void m218a() {
        if (this.f475a.length() > 0 || m221d().f7443i.equals("file")) {
            return;
        }
        vd9 vd9Var = f474k;
        this.f475a = vd9Var.f36919i;
        if (this.f478d == null) {
            this.f478d = vd9Var.f36927q;
        }
        if (this.f477c == 0) {
            m222e(vd9Var.f36920j);
        }
    }

    /* JADX INFO: renamed from: b */
    public final vd9 m219b() {
        m218a();
        eb9 eb9Var = this.f478d;
        String str = this.f475a;
        int i = this.f477c;
        List list = this.f482h;
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(kb1.m6161c((String) it.next()));
        }
        ay5 ay5VarM8954j = qu4.m8954j((cf3) this.f484j.f30433j);
        String strM6162d = kb1.m6162d(this.f481g, 0, 0, 15);
        String str2 = this.f479e;
        String strM6161c = str2 != null ? kb1.m6161c(str2) : null;
        String str3 = this.f480f;
        return new vd9(eb9Var, str, i, arrayList, ay5VarM8954j, strM6162d, strM6161c, str3 != null ? kb1.m6161c(str3) : null, this.f476b, m220c());
    }

    /* JADX INFO: renamed from: c */
    public final String m220c() {
        m218a();
        StringBuilder sb = new StringBuilder(256);
        gp4.m4237f(this, sb);
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public final eb9 m221d() {
        eb9 eb9Var = this.f478d;
        if (eb9Var != null) {
            return eb9Var;
        }
        eb9 eb9Var2 = eb9.f7440k;
        return eb9.f7440k;
    }

    /* JADX INFO: renamed from: e */
    public final void m222e(int i) {
        if (i < 0 || i >= 65536) {
            fr2.m3611j(ov6.m8185m(i, "Port must be between 0 and 65535, or 0 if not set. Provided: "));
        } else {
            this.f477c = i;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(256);
        gp4.m4237f(this, sb);
        return sb.toString();
    }
}
