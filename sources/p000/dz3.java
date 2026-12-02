package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.InputMethodManager;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.lang.reflect.InvocationTargetException;
import java.net.SocketTimeoutException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class dz3 implements xr5, lu7, n48, bv1, bt8, tm8, tu5, hb7 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6936i;

    /* JADX INFO: renamed from: j */
    public Object f6937j;

    /* JADX INFO: renamed from: k */
    public Object f6938k;

    public dz3(byte b) {
        this.f6936i = b;
        switch (b) {
            case 15:
                l99 l99Var = kg3.f17821B;
                Float fValueOf = Float.valueOf(0.0f);
                this.f6938k = new C0255gt(l99Var, fValueOf, (AbstractC0476mt) l99Var.f19430a.mo37c(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
                break;
            case 22:
                this.f6937j = new v96((byte) 7);
                this.f6938k = a25.m51e(new bb6(0L, xn2.f40641i));
                break;
            case 29:
                this.f6937j = new gm7((byte) 6);
                this.f6938k = new fv4(16);
                break;
        }
    }

    /* JADX INFO: renamed from: n */
    public static n56 m2681n(dz3 dz3Var, String str, String str2, String str3, e19 e19Var, cb6 cb6Var, long j, int i) {
        za6 za6Var;
        Object value;
        bb6 bb6VarM999a;
        if ((i & 8) != 0) {
            e19Var = e19.f7035j;
        }
        e19 e19Var2 = e19Var;
        if ((i & 16) != 0) {
            cb6Var = cb6.f4037k;
        }
        cb6 cb6Var2 = cb6Var;
        str2.getClass();
        e19Var2.getClass();
        cb6Var2.getClass();
        dz3Var.m2694d(j);
        ab6 ab6Var = new ab6(str, str2, str3, e19Var2, cb6Var2);
        mg8 mg8Var = (mg8) dz3Var.f6938k;
        bb6 bb6Var = (bb6) mg8Var.getValue();
        if (bb6Var.f2423a != j || (za6Var = (za6) bb6Var.f2424b.get(ab6Var)) == null) {
            return null;
        }
        if (za6Var.m12908a(((Number) ((w73) dz3Var.f6937j).mo240b()).longValue())) {
            n56 n56Var = za6Var.f43090a;
            if (((bb6) mg8Var.getValue()).f2423a == j) {
                return n56Var;
            }
            return null;
        }
        do {
            value = mg8Var.getValue();
            bb6VarM999a = (bb6) value;
            if (bb6VarM999a.f2424b.get(ab6Var) == za6Var) {
                bb6VarM999a = bb6.m999a(bb6VarM999a, s05.m9523v(ab6Var, bb6VarM999a.f2424b));
            }
        } while (!mg8Var.m7179k(value, bb6VarM999a));
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static void m2682t(dz3 dz3Var, String str, String str2, String str3, e19 e19Var, cb6 cb6Var, int i) {
        Object value;
        bb6 bb6Var;
        if ((i & 8) != 0) {
            e19Var = e19.f7035j;
        }
        e19 e19Var2 = e19Var;
        if ((i & 16) != 0) {
            cb6Var = cb6.f4037k;
        }
        cb6 cb6Var2 = cb6Var;
        str2.getClass();
        e19Var2.getClass();
        cb6Var2.getClass();
        ab6 ab6Var = new ab6(str, str2, str3, e19Var2, cb6Var2);
        mg8 mg8Var = (mg8) dz3Var.f6938k;
        do {
            value = mg8Var.getValue();
            bb6Var = (bb6) value;
        } while (!mg8Var.m7179k(value, bb6.m999a(bb6Var, s05.m9523v(ab6Var, bb6Var.f2424b))));
    }

    /* JADX INFO: renamed from: z */
    public static void m2683z(dz3 dz3Var, String str, String str2, String str3, n56 n56Var, long j, e19 e19Var, cb6 cb6Var, long j2, int i) {
        Object value;
        bb6 bb6VarM999a;
        Map map;
        e19 e19Var2 = (i & 32) != 0 ? e19.f7035j : e19Var;
        cb6 cb6Var2 = (i & 64) != 0 ? cb6.f4037k : cb6Var;
        str2.getClass();
        e19Var2.getClass();
        cb6Var2.getClass();
        dz3Var.m2694d(j2);
        if (j > 30) {
            ab6 ab6Var = new ab6(str, str2, str3, e19Var2, cb6Var2);
            long jLongValue = ((Number) ((w73) dz3Var.f6937j).mo240b()).longValue();
            za6 za6Var = new za6(n56Var, jLongValue, j);
            mg8 mg8Var = (mg8) dz3Var.f6938k;
            do {
                value = mg8Var.getValue();
                bb6VarM999a = (bb6) value;
                if (bb6VarM999a.f2423a == j2) {
                    Map map2 = bb6VarM999a.f2424b;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map2.entrySet()) {
                        if (((za6) entry.getValue()).m12908a(jLongValue)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (linkedHashMap.isEmpty()) {
                        Map mapSingletonMap = Collections.singletonMap(ab6Var, za6Var);
                        mapSingletonMap.getClass();
                        map = mapSingletonMap;
                    } else {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                        linkedHashMap2.put(ab6Var, za6Var);
                        map = linkedHashMap2;
                    }
                    bb6VarM999a = bb6.m999a(bb6VarM999a, map);
                }
            } while (!mg8Var.m7179k(value, bb6VarM999a));
        }
    }

    /* JADX INFO: renamed from: A */
    public final zf0 m2684A() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(m2702o());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, 16384);
                    if (i < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        int iOptInt = jSONObject.optInt("Status", 0);
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i2 = zf0.f43268h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i3 = ov6.m8172C(5)[iOptInt];
        if (i3 == 0) {
            fr2.m3614m("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i3 != 0) {
            return new zf0(strOptString, i3, strOptString2, strOptString3, jOptLong2, jOptLong, strOptString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i3 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        b85.m951u(sb, "Missing required properties:");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x010b  */
    /* JADX INFO: renamed from: B */
    public final void m2685B(qx8 qx8Var) {
        qx8 qx8Var2;
        qx8 qx8Var3;
        ky5 ky5Var = (ky5) this.f6938k;
        String str = qx8Var.f29540c;
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            qx8 qx8Var4 = (qx8) ky5Var.getValue();
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            if (qx8Var4 == null) {
                ky5Var.setValue(qx8Var);
                return;
            }
            boolean z = qx8Var4.f29544g;
            String str2 = qx8Var4.f29539b;
            String str3 = qx8Var4.f29540c;
            int i = qx8Var4.f29538a;
            ss8 ss8Var = qx8Var4.f29545h;
            if (z) {
                boolean z2 = qx8Var.f29544g;
                String str4 = qx8Var.f29539b;
                int i2 = qx8Var.f29538a;
                if (z2) {
                    long j = qx8Var.f29543f;
                    long j2 = qx8Var4.f29543f;
                    if (j < j2 || j - j2 >= 5000 || z14.m12812k(str3, "\n") || z14.m12812k(str3, "\r\n") || z14.m12812k(str, "\n") || z14.m12812k(str, "\r\n") || ss8Var != qx8Var.f29545h) {
                        qx8Var2 = null;
                    } else {
                        if (ss8Var == ss8.f32817i && str3.length() + i == i2) {
                            qx8Var3 = new qx8(qx8Var4.f29538a, "", wv8.m11686e(str3, str), qx8Var4.f29541d, qx8Var.f29542e, qx8Var4.f29543f, false, 64);
                        } else if (ss8Var != ss8.f32818j || qx8Var4.m9031a() != qx8Var.m9031a() || (qx8Var4.m9031a() != ps8.f27790i && qx8Var4.m9031a() != ps8.f27791j)) {
                            qx8Var2 = null;
                        } else if (i == str4.length() + i2) {
                            qx8Var3 = new qx8(qx8Var.f29538a, wv8.m11686e(str4, str2), "", qx8Var4.f29541d, qx8Var.f29542e, qx8Var4.f29543f, false, 64);
                        } else {
                            int i3 = qx8Var4.f29538a;
                            if (i3 == i2) {
                                qx8Var2 = new qx8(i3, str2 + str4, "", qx8Var4.f29541d, qx8Var.f29542e, qx8Var4.f29543f, false, 64);
                            } else {
                                qx8Var2 = null;
                            }
                        }
                        qx8Var2 = qx8Var3;
                    }
                } else {
                    qx8Var2 = null;
                }
            } else {
                qx8Var2 = null;
            }
            if (qx8Var2 != null) {
                ky5Var.setValue(qx8Var2);
            } else {
                m2699k();
                ky5Var.setValue(qx8Var);
            }
        } catch (Throwable th) {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            throw th;
        }
    }

    /* JADX INFO: renamed from: C */
    public final InputMethodManager m2686C() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f6938k;
        if (inputMethodManager != null) {
            return inputMethodManager;
        }
        Object systemService = ((View) this.f6937j).getContext().getSystemService("input_method");
        systemService.getClass();
        InputMethodManager inputMethodManager2 = (InputMethodManager) systemService;
        this.f6938k = inputMethodManager2;
        return inputMethodManager2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: D */
    public final Object m2687D(pn1 pn1Var, String str, byte[] bArr) {
        C0835wh c0835wh;
        if (pn1Var instanceof C0835wh) {
            c0835wh = (C0835wh) pn1Var;
            int i = c0835wh.f38721n;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0835wh.f38721n = i - Integer.MIN_VALUE;
            } else {
                c0835wh = new C0835wh(this, pn1Var);
            }
        } else {
            c0835wh = new C0835wh(this, pn1Var);
        }
        Object objM2782O = c0835wh.f38719l;
        int i2 = c0835wh.f38721n;
        if (i2 == 0) {
            yy4.m12769w(objM2782O);
            b12 b12Var = (b12) this.f6938k;
            C0872xh c0872xh = new C0872xh(this, str, bArr, null, (byte) 0);
            c0835wh.f38721n = 1;
            objM2782O = e65.m2782O(b12Var, c0872xh, c0835wh);
            ap1 ap1Var = ap1.f1423i;
            if (objM2782O == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM2782O);
        }
        objM2782O.getClass();
        return objM2782O;
    }

    /* JADX INFO: renamed from: F */
    public final void m2689F() {
        xf8 xf8Var = (xf8) this.f6937j;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f6938k = new C0255gt(kg3.f17821B, Float.valueOf(0.0f), null, 60);
    }

    /* JADX INFO: renamed from: G */
    public final void m2690G(float f, e42 e42Var, zo1 zo1Var) {
        if (f <= e42Var.mo859r0(1.0f)) {
            return;
        }
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            float fFloatValue = ((Number) ((C0255gt) this.f6938k).f11763j.getValue()).floatValue();
            xf8 xf8Var = (xf8) this.f6937j;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            C0255gt c0255gt = (C0255gt) this.f6938k;
            if (c0255gt.f11767n) {
                this.f6938k = C0860x5.m11863q(c0255gt, fFloatValue - f, 0.0f, 30);
            } else {
                this.f6938k = new C0255gt(kg3.f17821B, Float.valueOf(-f), null, 60);
            }
            this.f6937j = e65.m2776G(zo1Var, null, null, new C0045b4(this, null, (byte) 26), 3);
        } finally {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
        }
    }

    @Override // p000.tm8
    /* JADX INFO: renamed from: a */
    public final boolean mo2691a(rg1 rg1Var) {
        ze4 ze4VarM2705r = m2705r();
        e06 e06Var = ze4VarM2705r != null ? ze4VarM2705r.f43230f : null;
        if (e06Var == null || e06Var.m2721c()) {
            return true;
        }
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            boolean zM2723e = e06Var.m2723e(rg1Var);
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            return zM2723e;
        } catch (Throwable th) {
            try {
                ze4VarM2705r.getClass();
                throw th;
            } catch (Throwable th2) {
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                throw th2;
            }
        }
    }

    @Override // p000.tm8
    public final um8 apply() {
        gf4 gf4Var = (gf4) this.f6937j;
        ze4 ze4VarM2705r = m2705r();
        if (ze4VarM2705r != null) {
            gf4Var.m4074a(ze4VarM2705r, false);
        }
        return gf4Var.m4075e(this.f6938k);
    }

    @Override // p000.tu5
    /* JADX INFO: renamed from: b */
    public final List mo2692b(Integer num) {
        List listMo2692b = ((tu5) this.f6937j).mo2692b(null);
        jc8 jc8Var = (jc8) this.f6938k;
        int i = jc8Var.f16051v;
        return i < 0 ? listMo2692b : xb1.m12073x0(kg3.m6294q(jc8Var, num, i, Integer.valueOf(jc8Var.m5566D(jc8Var.f16031b, i))), listMo2692b);
    }

    @Override // p000.tu5
    /* JADX INFO: renamed from: c */
    public final boolean mo2693c() {
        return ((tu5) this.f6937j).mo2693c();
    }

    @Override // p000.tm8
    public final void cancel() {
        ze4 ze4VarM2705r = m2705r();
        if ((ze4VarM2705r != null ? ze4VarM2705r.f43230f : null) != null) {
            ((gf4) this.f6937j).m4077g(this.f6938k);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2694d(long j) {
        Object value;
        bb6 bb6Var;
        mg8 mg8Var = (mg8) this.f6938k;
        do {
            value = mg8Var.getValue();
            bb6Var = (bb6) value;
            if (j > bb6Var.f2423a) {
                bb6Var = new bb6(j, xn2.f40641i);
            }
        } while (!mg8Var.m7179k(value, bb6Var));
    }

    @Override // p000.xr5
    /* JADX INFO: renamed from: e */
    public final void mo2695e(z3a z3aVar) {
        boolean zM12881i = z3aVar.m12881i();
        vu7 vu7Var = (vu7) this.f6937j;
        if (zM12881i) {
            vu7Var.mo913k(((y73) this.f6938k).mo37c(z3aVar));
            return;
        }
        Exception excM12878f = z3aVar.m12878f();
        if (excM12878f == null) {
            excM12878f = new IllegalStateException("FCM request failed");
        }
        vu7Var.mo913k(new oq7(excM12878f));
    }

    @Override // p000.tm8
    /* JADX INFO: renamed from: f */
    public final boolean mo2696f() {
        e06 e06Var;
        ze4 ze4VarM2705r = m2705r();
        if (ze4VarM2705r == null || (e06Var = ze4VarM2705r.f43230f) == null) {
            return true;
        }
        return e06Var.m2721c();
    }

    @Override // p000.n48
    /* JADX INFO: renamed from: g */
    public final a74 mo2254g(p91 p91Var) {
        Object obj = ((r91) this.f6938k).get(a25.m59m(p91Var));
        obj.getClass();
        df5 df5Var = (df5) obj;
        Object v41Var = df5Var.f6045a.get();
        if (v41Var == null) {
            synchronized (df5Var) {
                v41Var = df5Var.f6045a.get();
                if (v41Var == null) {
                    v41Var = new v41((a74) ((y73) this.f6937j).mo37c(p91Var));
                    df5Var.f6045a = new SoftReference(v41Var);
                }
            }
        }
        return ((v41) v41Var).f36523a;
    }

    @Override // p000.hb7
    public final Object get() {
        de7 de7Var = new de7((byte) 12);
        gm7 gm7Var = new gm7((byte) 10);
        Object obj = ((nr2) this.f6937j).get();
        hb7 hb7Var = (hb7) this.f6938k;
        return new pu7(de7Var, gm7Var, kf0.f17741f, (nx7) obj, hb7Var);
    }

    /* JADX INFO: renamed from: h */
    public final void m2697h(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.f6937j;
        za7 za7Var = new za7(byteArrayOutputStream, map, (HashMap) this.f6938k);
        xo5 xo5Var = (xo5) map.get(obj.getClass());
        if (xo5Var != null) {
            xo5Var.mo2883a(obj, za7Var);
            return;
        }
        throw new io2("No encoder for " + obj.getClass());
    }

    @Override // p000.bt8
    /* JADX INFO: renamed from: i */
    public final void mo803i(bh1 bh1Var, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1260902964);
        int i2 = i | (k93Var2.m6070f(this) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7962f(lb5.f19503i, 1.0f), 17.0f, 14.0f);
            mx0 mx0Var = fv7.f10108m;
            vv8 vv8Var = (vv8) this.f6937j;
            String str = (String) this.f6938k;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            if (vv8Var.m11142b().f37527k.length() == 0) {
                k93Var2.m6065c0(-1868986368);
                pw8.m8565b(str, null, lq2.f20230b, qu4.m8959o(15), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-1868878736);
                k93Var2.m6090p(false);
            }
            ml1.m7230r(6, bh1Var, k93Var2, true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0090cd(this, bh1Var, i, (byte) 21);
        }
    }

    @Override // p000.lu7
    /* JADX INFO: renamed from: j */
    public final ku7 mo2698j(String str) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        au2 au2Var = (au2) this.f6938k;
        if (!str.equals(":memory:")) {
            str = ((sx1) au2Var.f1681d).f32994a.getDatabasePath(str).getAbsolutePath();
            str.getClass();
        }
        boolean z = true;
        vr2 vr2Var = new vr2(str, (au2Var.f1679b || au2Var.f1680c || str.equals(":memory:")) ? false : true);
        ReentrantLock reentrantLock = vr2Var.f37480a;
        reentrantLock.lock();
        d65 d65Var = vr2Var.f37481b;
        if (d65Var != null) {
            try {
                d65Var.m2262r();
            } catch (Throwable th) {
                th = th;
                z = false;
            }
        }
        try {
            try {
                if (au2Var.f1680c) {
                    throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                ku7 ku7VarMo2698j = ((jl9) this.f6937j).mo2698j(str);
                if (au2Var.f1679b) {
                    au2.m596b(ku7VarMo2698j);
                    if (((sx1) au2Var.f1681d).f32999f == as7.f1604j) {
                        cr4.m2073i(ku7VarMo2698j, "PRAGMA synchronous = NORMAL");
                    } else {
                        cr4.m2073i(ku7VarMo2698j, "PRAGMA synchronous = FULL");
                    }
                    ((ks7) au2Var.f1682e).mo2238d(ku7VarMo2698j);
                } else {
                    try {
                        au2Var.f1680c = true;
                        au2Var.m603c(ku7VarMo2698j);
                        au2Var.f1680c = false;
                    } catch (Throwable th2) {
                        au2Var.f1680c = false;
                        throw th2;
                    }
                }
                if (d65Var != null && (fileChannel2 = (FileChannel) d65Var.f5581k) != null) {
                    try {
                        fileChannel2.close();
                        d65Var.f5581k = null;
                    } catch (Throwable th3) {
                        d65Var.f5581k = null;
                        throw th3;
                    }
                }
                reentrantLock.unlock();
                return ku7VarMo2698j;
            } catch (Throwable th4) {
                if (d65Var != null && (fileChannel = (FileChannel) d65Var.f5581k) != null) {
                    try {
                        fileChannel.close();
                    } finally {
                        d65Var.f5581k = null;
                    }
                }
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        th = th5;
        try {
            if (z) {
                throw th;
            }
            throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m2699k() {
        ky5 ky5Var = (ky5) this.f6938k;
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            qx8 qx8Var = (qx8) ky5Var.getValue();
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            if (qx8Var != null) {
                xb9 xb9Var = (xb9) this.f6937j;
                de8 de8Var = xb9Var.f40078b;
                de8 de8Var2 = xb9Var.f40079c;
                de8Var2.clear();
                while (de8Var2.size() + de8Var.size() > xb9Var.f40077a - 1) {
                    xb1.m12023C0(de8Var);
                }
                de8Var.add(qx8Var);
            }
            ky5Var.setValue(null);
        } catch (Throwable th) {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m2700l() {
        r35 r35Var = (r35) this.f6938k;
        dq3 dq3Var = r35Var.f29886C;
        if (dq3Var == null || !dq3Var.asBinder().isBinderAlive()) {
            return;
        }
        try {
            r35Var.f29886C.mo1275h0(r35Var.f29894c);
        } catch (RemoteException e) {
            C0863x8.m11954b0("MCImplBase", "Error in sending flushCommandQueue", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX INFO: renamed from: m */
    public final CctBackendFactory m2701m(String str) {
        Bundle bundle;
        Object obj;
        Map map = (Map) this.f6938k;
        if (map == null) {
            Context context = (Context) this.f6937j;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.f6938k = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.f6938k = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public final File m2702o() {
        if (((File) this.f6937j) == null) {
            synchronized (this) {
                if (((File) this.f6937j) == null) {
                    String str = "PersistedInstallation." + ((iv2) this.f6938k).m5319c() + ".json";
                    iv2 iv2Var = (iv2) this.f6938k;
                    iv2Var.m5318a();
                    File file = new File(iv2Var.f15253a.getNoBackupFilesDir(), str);
                    this.f6937j = file;
                    if (file.exists()) {
                        return (File) this.f6937j;
                    }
                    iv2 iv2Var2 = (iv2) this.f6938k;
                    iv2Var2.m5318a();
                    File file2 = new File(iv2Var2.f15253a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.f6937j)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.f6937j;
    }

    /* JADX INFO: renamed from: p */
    public final InputMethodManager m2703p() {
        return (InputMethodManager) ((kf4) this.f6938k).getValue();
    }

    /* JADX INFO: renamed from: q */
    public final s15 m2704q() {
        return (s15) ((ky5) this.f6938k).getValue();
    }

    /* JADX INFO: renamed from: r */
    public final ze4 m2705r() {
        gf4 gf4Var = (gf4) this.f6937j;
        te4 te4Var = (te4) gf4Var.f11017r.m12116g(this.f6938k);
        if (te4Var != null) {
            return (ze4) gf4Var.f11013n.m12116g(te4Var);
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final void m2706s(zf0 zf0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", zf0Var.f43269a);
            jSONObject.put("Status", ov6.m8171B(zf0Var.f43270b));
            jSONObject.put("AuthToken", zf0Var.f43271c);
            jSONObject.put("RefreshToken", zf0Var.f43272d);
            jSONObject.put("TokenCreationEpochInSecs", zf0Var.f43274f);
            jSONObject.put("ExpiresInSecs", zf0Var.f43273e);
            jSONObject.put("FisError", zf0Var.f43275g);
            iv2 iv2Var = (iv2) this.f6938k;
            iv2Var.m5318a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", iv2Var.f15253a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(m2702o())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final String toString() {
        switch (this.f6936i) {
            case 27:
                return "SpotifyImportCredentials([REDACTED])";
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public final AutofillId m2707u(long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC0109cu.m2135c(y61.m12465g(this.f6938k), ((View) this.f6937j).getAutofillId(), j);
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final void m2708v(ye7 ye7Var, IOException iOException) {
        Object obj;
        t61 t61Var = (t61) this.f6938k;
        if (t61Var.m10087u() instanceof v61) {
            return;
        }
        xg1 xg1Var = (xg1) this.f6937j;
        if (iOException instanceof qi8) {
            Throwable cause = iOException.getCause();
            if (cause != null) {
                iOException = cause;
            }
        } else if (iOException instanceof SocketTimeoutException) {
            String message = iOException.getMessage();
            if (message == null || !nl8.m7641c0(message, "connect", true)) {
                iOException = kp3.m6372a(xg1Var, iOException);
            } else {
                qt4 qt4Var = kp3.f18407a;
                xg1Var.getClass();
                StringBuilder sb = new StringBuilder("Connect timeout has expired [url=");
                sb.append((vd9) xg1Var.f40263j);
                sb.append(", connect_timeout=");
                hp3 hp3Var = (hp3) xg1Var.m12132k();
                if (hp3Var == null || (obj = hp3Var.f13157b) == null) {
                    obj = "unknown";
                }
                sb.append(obj);
                sb.append(" ms]");
                iOException = new dk1(sb.toString(), iOException);
            }
        }
        t61Var.mo913k(new oq7(iOException));
    }

    /* JADX INFO: renamed from: w */
    public final void m2709w() {
        ((j45) this.f6937j).m5505a();
    }

    /* JADX INFO: renamed from: x */
    public final void m2710x(Bundle bundle) {
        j45 j45Var = (j45) this.f6937j;
        nw7 nw7Var = (nw7) j45Var.f15693d;
        if (!j45Var.f15690a) {
            j45Var.m5505a();
        }
        if (nw7Var.mo1185g().f29073h.compareTo(en4.f8026l) >= 0) {
            b85.m938g(nw7Var.mo1185g().f29073h, "performRestore cannot be called when owner is ");
            return;
        }
        if (j45Var.f15691b) {
            fr2.m3619r("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundle2 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            Bundle bundle3 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle3 == null) {
                nv4.m7766y("androidx.lifecycle.BundlableSavedStateRegistry.key");
                throw null;
            }
            bundle2 = bundle3;
        }
        j45Var.f15697h = bundle2;
        j45Var.f15691b = true;
    }

    /* JADX INFO: renamed from: y */
    public final void m2711y(Bundle bundle) {
        j45 j45Var = (j45) this.f6937j;
        Bundle bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
        Bundle bundle2 = (Bundle) j45Var.f15697h;
        if (bundle2 != null) {
            bundleM2493l.putAll(bundle2);
        }
        synchronized (((kj7) j45Var.f15695f)) {
            for (Map.Entry entry : ((LinkedHashMap) j45Var.f15696g).entrySet()) {
                String str = (String) entry.getKey();
                Bundle bundleMo2385a = ((lw7) entry.getValue()).mo2385a();
                str.getClass();
                bundleM2493l.putBundle(str, bundleMo2385a);
            }
        }
        if (bundleM2493l.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleM2493l);
    }

    /* JADX INFO: renamed from: E */
    public void mo2688E() {
    }

    public dz3(File file, b12 b12Var) {
        this.f6936i = (byte) 1;
        b12Var.getClass();
        this.f6937j = file;
        this.f6938k = b12Var;
    }

    public dz3(j45 j45Var) {
        this.f6936i = (byte) 25;
        this.f6937j = j45Var;
        this.f6938k = new ep3(j45Var, (byte) 25);
    }

    public dz3(te4 te4Var, s15 s15Var) {
        this.f6936i = (byte) 13;
        this.f6937j = te4Var;
        this.f6938k = i15.m4847q(s15Var);
    }

    public dz3(xg1 xg1Var, t61 t61Var) {
        this.f6936i = (byte) 19;
        xg1Var.getClass();
        this.f6937j = xg1Var;
        this.f6938k = t61Var;
    }

    public dz3(qx8 qx8Var, xb9 xb9Var) {
        this.f6936i = (byte) 28;
        this.f6937j = xb9Var;
        this.f6938k = i15.m4847q(qx8Var);
    }

    public dz3(y73 y73Var) {
        this.f6936i = (byte) 6;
        this.f6937j = y73Var;
        this.f6938k = new r91();
    }

    public dz3(View view, byte b) {
        this.f6936i = b;
        switch (b) {
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f6937j = view;
                break;
            default:
                this.f6937j = view;
                this.f6938k = o99.m7840K(hj4.f12911k, new xh2(this, (byte) 14));
                break;
        }
    }

    public dz3(au2 au2Var, jl9 jl9Var) {
        this.f6936i = (byte) 4;
        jl9Var.getClass();
        this.f6938k = au2Var;
        this.f6937j = jl9Var;
    }

    public dz3(Context context, byte b) {
        this.f6936i = b;
        switch (b) {
            case 17:
                this.f6938k = null;
                this.f6937j = context;
                break;
            default:
                jl9 jl9Var = new jl9((byte) 7);
                this.f6937j = context.getApplicationContext();
                this.f6938k = jl9Var;
                break;
        }
    }

    public dz3(iv2 iv2Var) {
        this.f6936i = (byte) 21;
        this.f6938k = iv2Var;
    }

    public dz3(ContentCaptureSession contentCaptureSession, View view) {
        this.f6936i = (byte) 8;
        this.f6938k = contentCaptureSession;
        this.f6937j = view;
    }

    public /* synthetic */ dz3(Object obj, Object obj2, byte b) {
        this.f6936i = b;
        this.f6937j = obj;
        this.f6938k = obj2;
    }

    public dz3(ArrayList arrayList, ArrayList arrayList2) {
        this.f6936i = (byte) 12;
        int size = arrayList.size();
        this.f6937j = new int[size];
        this.f6938k = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.f6937j)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.f6938k)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public dz3(int i, int i2) {
        this.f6936i = (byte) 12;
        this.f6937j = new int[]{i, i2};
        this.f6938k = new float[]{0.0f, 1.0f};
    }

    public dz3(AbstractC0591px abstractC0591px) {
        this.f6936i = (byte) 10;
        this.f6937j = abstractC0591px;
        nn2 nn2Var = new nn2(abstractC0591px);
        this.f6938k = nn2Var;
        abstractC0591px.addTextChangedListener(nn2Var);
        if (zm2.f43585b == null) {
            synchronized (zm2.f43584a) {
                if (zm2.f43585b == null) {
                    zm2 zm2Var = new zm2();
                    try {
                        zm2.f43586c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, zm2.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    zm2.f43585b = zm2Var;
                }
            }
        }
        abstractC0591px.setEditableFactory(zm2.f43585b);
    }

    public dz3(int i, int i2, int i3) {
        this.f6936i = (byte) 12;
        this.f6937j = new int[]{i, i2, i3};
        this.f6938k = new float[]{0.0f, 0.5f, 1.0f};
    }

    public dz3(r35 r35Var, Looper looper) {
        this.f6936i = (byte) 16;
        this.f6938k = r35Var;
        this.f6937j = new Handler(looper, new wp4(this, (byte) 1));
    }
}
