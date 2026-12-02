package p000;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sf0 {

    /* JADX INFO: renamed from: a */
    public Object f32190a;

    /* JADX INFO: renamed from: b */
    public Object f32191b;

    /* JADX INFO: renamed from: c */
    public Object f32192c;

    /* JADX INFO: renamed from: d */
    public Object f32193d;

    /* JADX INFO: renamed from: e */
    public Object f32194e;

    /* JADX INFO: renamed from: f */
    public Object f32195f;

    /* JADX INFO: renamed from: g */
    public Object f32196g;

    /* JADX INFO: renamed from: h */
    public Object f32197h;

    /* JADX INFO: renamed from: i */
    public Object f32198i;

    /* JADX INFO: renamed from: a */
    public final void m9778a(fg0 fg0Var, int i) {
        fg0 fg0Var2;
        oa1 oa1Var;
        pu7 pu7Var;
        long jMax;
        h89 h89Var;
        oa1 oa1Var2;
        pu7 pu7Var2;
        ArrayList arrayList;
        df0 df0Var;
        String str;
        df0 df0Var2;
        df0 df0Var3;
        String str2;
        n71 n71VarM2864l;
        String str3;
        Integer numValueOf;
        String str4;
        String str5;
        sf0 sf0Var;
        int i2;
        final fg0 fg0Var3 = fg0Var;
        byte[] bArr = fg0Var3.f9340b;
        oa1 oa1Var3 = (oa1) this.f32193d;
        pu7 pu7Var3 = (pu7) this.f32195f;
        h89 h89VarM4468a = ((ha5) this.f32191b).m4468a(fg0Var3.f9339a);
        while (true) {
            final byte b = 0;
            final byte b2 = 1;
            if (!((Boolean) pu7Var3.m8508p(new qp8(this) { // from class: qd9

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ sf0 f28664j;

                {
                    this.f28664j = this;
                }

                @Override // p000.qp8
                /* JADX INFO: renamed from: i */
                public final Object mo2735i() {
                    byte b3 = b;
                    fg0 fg0Var4 = fg0Var3;
                    sf0 sf0Var2 = this.f28664j;
                    switch (b3) {
                        case 0:
                            pu7 pu7Var4 = (pu7) sf0Var2.f32192c;
                            pu7Var4.getClass();
                            Boolean bool = (Boolean) pu7Var4.m8505i(new mu7(pu7Var4, fg0Var4, (byte) 0));
                            bool.booleanValue();
                            return bool;
                        default:
                            pu7 pu7Var5 = (pu7) sf0Var2.f32192c;
                            pu7Var5.getClass();
                            return (Iterable) pu7Var5.m8505i(new mu7(pu7Var5, fg0Var4, (byte) 1));
                    }
                }
            })).booleanValue()) {
                fg0Var2 = fg0Var3;
                oa1Var = oa1Var3;
                pu7Var = pu7Var3;
                jMax = 0;
                break;
            }
            Iterable iterable = (Iterable) pu7Var3.m8508p(new qp8(this) { // from class: qd9

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ sf0 f28664j;

                {
                    this.f28664j = this;
                }

                @Override // p000.qp8
                /* JADX INFO: renamed from: i */
                public final Object mo2735i() {
                    byte b3 = b2;
                    fg0 fg0Var4 = fg0Var3;
                    sf0 sf0Var2 = this.f28664j;
                    switch (b3) {
                        case 0:
                            pu7 pu7Var4 = (pu7) sf0Var2.f32192c;
                            pu7Var4.getClass();
                            Boolean bool = (Boolean) pu7Var4.m8505i(new mu7(pu7Var4, fg0Var4, (byte) 0));
                            bool.booleanValue();
                            return bool;
                        default:
                            pu7 pu7Var5 = (pu7) sf0Var2.f32192c;
                            pu7Var5.getClass();
                            return (Iterable) pu7Var5.m8505i(new mu7(pu7Var5, fg0Var4, (byte) 1));
                    }
                }
            });
            ArrayList arrayList2 = new ArrayList();
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (h89VarM4468a == null) {
                tt4.m10391q("Uploader", "Unknown backend for %s, deleting event batch for it...", fg0Var3);
                df0Var3 = new df0(-1L, 3, null);
                bArr = bArr;
                oa1Var2 = oa1Var3;
                pu7Var2 = pu7Var3;
                h89Var = h89VarM4468a;
                arrayList = arrayList2;
            } else {
                ArrayList arrayList3 = new ArrayList();
                jf0 jf0Var = ((xf0) iterable.iterator().next()).f40222c;
                String str6 = jf0Var.f16146h;
                String str7 = jf0Var.f16150l;
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    xf0 xf0Var = (xf0) it.next();
                    jf0 jf0Var2 = xf0Var.f40222c;
                    String str8 = jf0Var2.f16146h;
                    Iterator it2 = it;
                    String str9 = jf0Var2.f16150l;
                    if (Objects.equals(str6, str8) && Objects.equals(str7, str9)) {
                        arrayList3.add(jf0Var2);
                        arrayList2.add(xf0Var);
                    }
                    it = it2;
                }
                String str10 = "proto";
                if (bArr != null) {
                    pu7 pu7Var4 = (pu7) this.f32198i;
                    Objects.requireNonNull(pu7Var4);
                    ma1 ma1Var = (ma1) pu7Var3.m8508p(new pd9(pu7Var4, (byte) 0));
                    C0194f5 c0194f5 = new C0194f5();
                    c0194f5.f8823f = new HashMap();
                    c0194f5.f8821d = Long.valueOf(((ab1) this.f32196g).mo213b());
                    c0194f5.f8822e = Long.valueOf(((ab1) this.f32197h).mo213b());
                    c0194f5.f8818a = "GDT_CLIENT_METRICS";
                    c0194f5.f8825h = str6;
                    ho2 ho2Var = new ho2("proto");
                    ma1Var.getClass();
                    dz3 dz3Var = ta7.f33622a;
                    dz3Var.getClass();
                    h89Var = h89VarM4468a;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        dz3Var.m2697h(ma1Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    c0194f5.f8820c = new do2(ho2Var, byteArrayOutputStream.toByteArray());
                    arrayList3.add(((o71) h89Var).m7813a(c0194f5.m3304b()));
                } else {
                    h89Var = h89VarM4468a;
                }
                o71 o71Var = (o71) h89Var;
                HashMap map = new HashMap();
                int size = arrayList3.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList3.get(i3);
                    int i4 = i3 + 1;
                    jf0 jf0Var3 = (jf0) obj;
                    int i5 = size;
                    String str11 = jf0Var3.f16139a;
                    if (map.containsKey(str11)) {
                        ((List) map.get(str11)).add(jf0Var3);
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(jf0Var3);
                        map.put(str11, arrayList4);
                    }
                    size = i5;
                    i3 = i4;
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it3 = map.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    Iterator it4 = it3;
                    jf0 jf0Var4 = (jf0) ((List) entry.getValue()).get(0);
                    od7 od7Var = od7.f25240i;
                    long jMo213b = o71Var.f24902f.mo213b();
                    long jMo213b2 = o71Var.f24901e.mo213b();
                    ff0 ff0Var = new ff0(new cf0(Integer.valueOf(jf0Var4.m5684b("sdk-version")), jf0Var4.m5683a("model"), jf0Var4.m5683a("hardware"), jf0Var4.m5683a("device"), jf0Var4.m5683a("product"), jf0Var4.m5683a("os-uild"), jf0Var4.m5683a("manufacturer"), jf0Var4.m5683a("fingerprint"), jf0Var4.m5683a("locale"), jf0Var4.m5683a("country"), jf0Var4.m5683a("mcc_mnc"), jf0Var4.m5683a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str3 = null;
                    } catch (NumberFormatException unused2) {
                        str3 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList6 = new ArrayList();
                    for (jf0 jf0Var5 : (List) entry.getValue()) {
                        ff0 ff0Var2 = ff0Var;
                        do2 do2Var = jf0Var5.f16141c;
                        oa1 oa1Var4 = oa1Var3;
                        ArrayList arrayList7 = jf0Var5.f16149k;
                        pu7 pu7Var5 = pu7Var3;
                        byte[] bArr2 = jf0Var5.f16148j;
                        ho2 ho2Var2 = do2Var.f6431a;
                        byte[] bArr3 = do2Var.f6432b;
                        ArrayList arrayList8 = arrayList2;
                        if (ho2Var2.equals(new ho2(str10))) {
                            sf0Var = new sf0();
                            sf0Var.f32195f = bArr3;
                            str4 = str10;
                        } else {
                            str4 = str10;
                            if (ho2Var2.equals(new ho2("json"))) {
                                String str12 = new String(bArr3, Charset.forName("UTF-8"));
                                sf0Var = new sf0();
                                sf0Var.f32196g = str12;
                            } else {
                                str5 = str7;
                                if (Log.isLoggable("TRuntime.CctTransportBackend", 5)) {
                                    Log.w("TRuntime.CctTransportBackend", "Received event of unsupported encoding " + ho2Var2 + ". Skipping...");
                                }
                            }
                            ff0Var = ff0Var2;
                            oa1Var3 = oa1Var4;
                            pu7Var3 = pu7Var5;
                            arrayList2 = arrayList8;
                            str10 = str4;
                            str7 = str5;
                        }
                        str5 = str7;
                        sf0Var.f32190a = Long.valueOf(jf0Var5.f16142d);
                        sf0Var.f32191b = Long.valueOf(jf0Var5.f16143e);
                        String str13 = (String) jf0Var5.f16144f.get("tz-offset");
                        sf0Var.f32192c = Long.valueOf(str13 == null ? 0L : Long.valueOf(str13).longValue());
                        sf0Var.f32197h = new wf0((nk5) nk5.f23995i.get(jf0Var5.m5684b("net-type")), (mk5) mk5.f22377i.get(jf0Var5.m5684b("mobile-subtype")));
                        Integer num = jf0Var5.f16140b;
                        if (num != null) {
                            sf0Var.f32193d = num;
                        }
                        Integer num2 = jf0Var5.f16145g;
                        if (num2 != null) {
                            nf0 nf0Var = new nf0(new mf0(num2));
                            uf1 uf1Var = uf1.f35592i;
                            sf0Var.f32194e = new gf0(nf0Var);
                        }
                        byte[] bArr4 = jf0Var5.f16147i;
                        if (bArr4 == null && bArr2 == null && arrayList7 == null) {
                            str5 = str5;
                        } else {
                            if (bArr4 == null) {
                                bArr4 = null;
                            }
                            ArrayList arrayList9 = new ArrayList();
                            if (arrayList7 != null) {
                                ArrayList arrayList10 = new ArrayList(arrayList7.size());
                                int size2 = arrayList7.size();
                                for (int i6 = 0; i6 < size2; i6++) {
                                    arrayList10.add(Base64.encodeToString((byte[]) arrayList7.get(i6), 2));
                                    arrayList7 = arrayList7;
                                }
                                i2 = 2;
                                arrayList9.addAll(arrayList10);
                            } else {
                                i2 = 2;
                            }
                            if (bArr2 != null) {
                                arrayList9.add(Base64.encodeToString(bArr2, i2));
                            }
                            if (arrayList9.isEmpty()) {
                                arrayList9 = null;
                            }
                            sf0Var.f32198i = new lf0(bArr4, arrayList9);
                        }
                        String strConcat = ((Long) sf0Var.f32190a) == null ? " eventTimeMs" : "";
                        if (((Long) sf0Var.f32191b) == null) {
                            strConcat = strConcat.concat(" eventUptimeMs");
                        }
                        if (((Long) sf0Var.f32192c) == null) {
                            strConcat = strConcat.concat(" timezoneOffsetSeconds");
                        }
                        if (!strConcat.isEmpty()) {
                            fr2.m3619r("Missing required properties:".concat(strConcat));
                            return;
                        }
                        arrayList6.add(new tf0(((Long) sf0Var.f32190a).longValue(), (Integer) sf0Var.f32193d, (gf0) sf0Var.f32194e, ((Long) sf0Var.f32191b).longValue(), (byte[]) sf0Var.f32195f, (String) sf0Var.f32196g, ((Long) sf0Var.f32192c).longValue(), (wf0) sf0Var.f32197h, (lf0) sf0Var.f32198i));
                        ff0Var = ff0Var2;
                        oa1Var3 = oa1Var4;
                        pu7Var3 = pu7Var5;
                        arrayList2 = arrayList8;
                        str10 = str4;
                        str7 = str5;
                    }
                    arrayList5.add(new uf0(jMo213b, jMo213b2, ff0Var, numValueOf, str3, arrayList6));
                    it3 = it4;
                    str10 = str10;
                }
                oa1Var2 = oa1Var3;
                pu7Var2 = pu7Var3;
                String str14 = str7;
                arrayList = arrayList2;
                ef0 ef0Var = new ef0(arrayList5);
                URL urlM7812b = o71Var.f24900d;
                if (bArr != 0) {
                    try {
                        p41 p41VarM8313a = p41.m8313a(bArr);
                        str = p41VarM8313a.f26795b;
                        if (str == null) {
                            str = null;
                        }
                        urlM7812b = o71.m7812b(p41VarM8313a.f26794a);
                    } catch (IllegalArgumentException unused3) {
                        df0Var = new df0(-1L, 3, null);
                    }
                } else {
                    str = null;
                }
                Iterator it5 = arrayList3.iterator();
                if (!it5.hasNext()) {
                    str2 = null;
                    break;
                }
                str2 = ((jf0) it5.next()).f16146h;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (i7 < size3) {
                    Object obj2 = arrayList3.get(i7);
                    i7++;
                    String str15 = ((jf0) obj2).f16146h;
                    if (!Objects.equals(str2, str15)) {
                        if (Log.isLoggable("TRuntime.CctTransportBackend", 5)) {
                            Log.w("TRuntime.CctTransportBackend", "Invalid pseudonymous id event found: " + str15);
                        }
                        str2 = null;
                        break;
                    }
                }
                try {
                    s58 s58Var = new s58(urlM7812b, ef0Var, str, str2);
                    C0161e9 c0161e9 = new C0161e9(o71Var, (byte) 3);
                    int i8 = 5;
                    do {
                        n71VarM2864l = c0161e9.m2864l(s58Var);
                        URL url = n71VarM2864l.f23377b;
                        if (url != null) {
                            tt4.m10391q("CctTransportBackend", "Following redirect to: %s", url);
                            s58Var = new s58(url, (ef0) s58Var.f31637l, (String) s58Var.f31638m, (String) s58Var.f31635j);
                        } else {
                            s58Var = null;
                        }
                        if (s58Var == null) {
                            break;
                        } else {
                            i8--;
                        }
                    } while (i8 >= 1);
                    int i9 = n71VarM2864l.f23376a;
                    if (i9 == 200) {
                        df0Var2 = new df0(n71VarM2864l.f23378c, 1, n71VarM2864l.f23379d);
                    } else {
                        df0Var = (i9 >= 500 || i9 == 404) ? new df0(-1L, 2, null) : i9 == 400 ? new df0(-1L, 4, null) : new df0(-1L, 3, null);
                        df0Var2 = df0Var;
                    }
                } catch (IOException e) {
                    tt4.m10393s("CctTransportBackend", "Could not make request to the backend", e);
                    df0Var = new df0(-1L, 2, null);
                }
                if (str14 != null && df0Var2.f6032c != null) {
                    try {
                        Class<?> cls = Class.forName(str14);
                        if (nb7.class.isAssignableFrom(cls) && cls.getConstructor(Context.class).newInstance((Context) this.f32190a) != null) {
                            throw new ClassCastException();
                        }
                    } catch (Exception e2) {
                        tt4.m10393s("Uploader", "Could not update pseudonymous id via ".concat(str14), e2);
                    }
                }
                df0Var3 = df0Var2;
            }
            int i10 = df0Var3.f6030a;
            if (i10 == 2) {
                pu7Var2.m8508p(new e22((Object) this, (Object) arrayList, fg0Var, (byte) 5));
                oa1Var2.m7902T(fg0Var, i + 1, true);
                return;
            }
            fg0Var2 = fg0Var;
            oa1Var = oa1Var2;
            pu7Var = pu7Var2;
            ArrayList arrayList11 = arrayList;
            pu7Var.m8508p(new rg1(this, arrayList11, (byte) 22));
            if (i10 == 1) {
                jMax = Math.max(0L, df0Var3.f6031b);
                if (bArr == null) {
                    break;
                }
                pu7Var.m8508p(new C0161e9(this, (byte) 21));
                break;
            }
            if (i10 == 4) {
                HashMap map2 = new HashMap();
                int size4 = arrayList11.size();
                int i11 = 0;
                while (i11 < size4) {
                    Object obj3 = arrayList11.get(i11);
                    i11++;
                    String str16 = ((xf0) obj3).f40222c.f16139a;
                    if (map2.containsKey(str16)) {
                        map2.put(str16, Integer.valueOf(((Integer) map2.get(str16)).intValue() + 1));
                    } else {
                        map2.put(str16, 1);
                    }
                }
                pu7Var.m8508p(new rg1(this, map2, (byte) 23));
            }
            fg0Var3 = fg0Var2;
            pu7Var3 = pu7Var;
            oa1Var3 = oa1Var;
            bArr = bArr;
            h89VarM4468a = h89Var;
        }
        pu7Var.m8508p(new m35(jMax, this, fg0Var2));
        pu7 pu7Var6 = (pu7) this.f32192c;
        pu7Var6.getClass();
        if (((Boolean) pu7Var6.m8505i(new mu7(pu7Var6, fg0Var2, (byte) 0))).booleanValue()) {
            oa1Var.m7902T(fg0Var2, i, true);
        }
    }
}
