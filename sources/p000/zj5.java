package p000;

import android.os.Bundle;
import android.os.Trace;
import android.view.View;
import android.view.Window;
import com.skiy.lane.player.PersonalWaveDatabase_Impl;
import com.skiy.lane.player.PlaybackDatabase_Impl;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zj5 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43462i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f43463j;

    public /* synthetic */ zj5(Object obj, byte b) {
        this.f43462i = b;
        this.f43463j = obj;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() throws IOException {
        Window window;
        ox5 ox5Var;
        int iM7656r0;
        ox5 ox5Var2;
        byte b = this.f43462i;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f43463j;
        switch (b) {
            case 0:
                return ((ck5) obj).f4577d;
            case 1:
                return ((gk5) obj).m4128n1();
            case 2:
                return (cf7) ((ff7) obj).f9312a.f6061e.getValue();
            case 3:
                return "Unexpected end of input: yet to parse ".concat(((wo5) obj).m11611b());
            case 4:
                return Long.valueOf(((Number) ((rp5) obj).f30920f.getValue()).longValue());
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((ev5) ((gv5) obj)).mo3194d();
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new sr5((ur5) obj);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new gb2(i15.m4843m(24.0f, 16.0f, ((zt8) obj).mo10983b()));
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                gz5 gz5Var = (gz5) obj;
                return gz5Var.f11973i.mo2698j(gz5Var.f11974j);
            case 9:
                return new l26((PersonalWaveDatabase_Impl) obj);
            case 10:
                ((u71) obj).mo3253d(dc9Var);
                return dc9Var;
            case 11:
                return Float.valueOf(((Number) ((C0585pr) obj).m8478e()).floatValue());
            case 12:
                return tc5.m10172o(new StringBuilder("Unexpected end of input: yet to parse '"), ((p36) obj).f26747a, '\'');
            case 13:
                return Boolean.valueOf(((g66) obj).f10621u == null);
            case 14:
                return new z96((PlaybackDatabase_Impl) obj);
            case 15:
                al6 al6Var = (al6) obj;
                al6Var.f1033k = true;
                al6Var.f1032j++;
                xf8 xf8Var = al6Var.f1031i;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                al6Var.f1031i = null;
                al6Var.f1030h = null;
                return dc9Var;
            case 16:
                gb2 gb2Var = (gb2) ((jq6) obj).f16691c.getValue();
                float f = gb2Var.f10801i;
                return gb2Var;
            case 17:
                yt6 yt6Var = (yt6) obj;
                return new hn1(sd5.m9749v("kotlinx.serialization.Polymorphic", xt6.f40877d, new g48[0], new oy4(yt6Var, (byte) 26)), yt6Var.f42335a);
            case 18:
                return Boolean.valueOf(nu6.m7710m((nu6) obj));
            case 19:
                return ((hz5) ((C0346jb) obj).mo240b()).toFile();
            case 20:
                View view = (View) obj;
                view.getClass();
                yu2 yu2Var = (yu2) new zu2(d48.m2224E0(new mu6((byte) 5), view), true, C0767un.f35903r).iterator();
                p82 p82Var = (p82) (yu2Var.hasNext() ? yu2Var.next() : null);
                if (p82Var != null && (window = p82Var.getWindow()) != null) {
                    window.setDimAmount(0.0f);
                }
                return dc9Var;
            case 21:
                ((n57) obj).m7418e(new ch0((eh0) null, (List) null, 7));
                return dc9Var;
            case 22:
                return Float.valueOf(((yw2) obj).mo10983b() < 1.0f ? 0.3f : 1.0f);
            case 23:
                return ((C0715t8) obj).f33509j;
            case 24:
                vj7 vj7Var = (vj7) obj;
                vj7Var.f37189i = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    vj7Var.m11037a();
                    return dc9Var;
                } finally {
                    Trace.endSection();
                }
            case 25:
                ko7 ko7Var = (ko7) obj;
                ClassLoader classLoader = ko7Var.f18383k;
                ku2 ku2Var = ko7Var.f18384l;
                Enumeration<URL> resources = classLoader.getResources("");
                resources.getClass();
                ArrayList list = Collections.list(resources);
                list.getClass();
                ArrayList arrayList = new ArrayList();
                int size = list.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = list.get(i);
                    i++;
                    URL url = (URL) obj2;
                    url.getClass();
                    if (z14.m12812k(url.getProtocol(), "file")) {
                        String str = hz5.f13543j;
                        ox5Var2 = new ox5(ku2Var, C0431ll.m6872r(new File(url.toURI())));
                    } else {
                        ox5Var2 = null;
                    }
                    if (ox5Var2 != null) {
                        arrayList.add(ox5Var2);
                    }
                }
                Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                resources2.getClass();
                ArrayList list2 = Collections.list(resources2);
                list2.getClass();
                ArrayList arrayList2 = new ArrayList();
                int size2 = list2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj3 = list2.get(i2);
                    i2++;
                    URL url2 = (URL) obj3;
                    url2.getClass();
                    String string = url2.toString();
                    string.getClass();
                    if (!ul8.m10761Y(string, "jar:file:", false) || (iM7656r0 = nl8.m7656r0(6, string, "!")) == -1) {
                        ox5Var = null;
                    } else {
                        String str2 = hz5.f13543j;
                        ox5Var = new ox5(gp4.m4254w(C0431ll.m6872r(new File(URI.create(string.substring(4, iM7656r0)))), ku2Var, new oa7((byte) 19)), ko7.f18382n);
                    }
                    if (ox5Var != null) {
                        arrayList2.add(ox5Var);
                    }
                }
                return xb1.m12073x0(arrayList, arrayList2);
            case 26:
                kc4.f17596c.m7917m((jc4) obj);
                return dc9Var;
            case 27:
                gv7 gv7Var = (gv7) obj;
                qw7 qw7Var = gv7Var.f11849i;
                Object obj4 = gv7Var.f11852l;
                if (obj4 != null) {
                    return qw7Var.mo2266v(gv7Var, obj4);
                }
                fr2.m3618q("Value should be initialized");
                return null;
            case 28:
                dz3 dz3Var = ((ov7) obj).f26360k;
                if (dz3Var == null) {
                    return null;
                }
                Bundle bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                dz3Var.m2711y(bundleM2493l);
                if (bundleM2493l.isEmpty()) {
                    return null;
                }
                return bundleM2493l;
            default:
                return ds7.m2467I((pk9) obj);
        }
    }
}
