package p000;

import android.app.PendingIntent;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: e9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0161e9 implements InterfaceC0789v8, a00, gs5, on1, xp4, z35, m65, n85, k85, qp8, xr5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7333i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f7334j;

    public /* synthetic */ C0161e9(w58 w58Var) {
        this.f7333i = (byte) 15;
        Bundle bundle = Bundle.EMPTY;
        this.f7334j = w58Var;
    }

    @Override // p000.z35
    /* JADX INFO: renamed from: a */
    public final void mo2860a(r35 r35Var) {
        byte b = this.f7333i;
        Object obj = this.f7334j;
        switch (b) {
            case 12:
                tk1 tk1Var = (tk1) obj;
                dq3 dq3Var = tk1Var.f34200c;
                c68 c68Var = r35Var.f29896e;
                l25 l25Var = r35Var.f29892a;
                if (r35Var.f29886C != null) {
                    C0863x8.m11926A("MCImplBase", "Cannot be notified about the connection result many times. Probably a bug or malicious app.");
                    l25Var.m6505a();
                } else {
                    fl7 fl7Var = tk1Var.f34211n;
                    Bundle bundle = tk1Var.f34206i;
                    r35Var.f29886C = dq3Var;
                    r35Var.f29907p = tk1Var.f34207j;
                    r35Var.f29908q = tk1Var.f34201d;
                    r35Var.f29913v = tk1Var.f34202e;
                    xb6 xb6Var = tk1Var.f34203f;
                    r35Var.f29914w = xb6Var;
                    xb6 xb6Var2 = tk1Var.f34204g;
                    r35Var.f29915x = xb6Var2;
                    xb6 xb6VarM9167c = r35Var.m9167c(xb6Var, xb6Var2);
                    r35Var.f29916y = xb6VarM9167c;
                    ms3 ms3Var = tk1Var.f34208k;
                    r35Var.f29909r = ms3Var;
                    ms3 ms3Var2 = tk1Var.f34209l;
                    r35Var.f29910s = ms3Var2;
                    fl7 fl7VarM9147E = r35.m9147E(ms3Var2, ms3Var, r35Var.f29913v, xb6VarM9167c, bundle);
                    r35Var.f29911t = fl7VarM9147E;
                    r35Var.f29912u = r35.m9146D(fl7VarM9147E, r35Var.f29909r, tk1Var.f34206i, r35Var.f29913v, r35Var.f29916y, tk1Var.f34199b);
                    C0950zl c0950zl = new C0950zl(4);
                    for (int i = 0; i < fl7Var.f9572l; i++) {
                        kd1 kd1Var = (kd1) fl7Var.get(i);
                        w58 w58Var = kd1Var.f17631a;
                        if (w58Var != null && w58Var.f38261a == 0) {
                            c0950zl.mo2452k(w58Var.f38262b, kd1Var);
                        }
                    }
                    c0950zl.m12993d(true);
                    MediaSession.Token token = tk1Var.f34210m;
                    if (token == null) {
                        token = c68Var.f3776a.f5607h;
                    }
                    if (token != null) {
                        r35Var.f29887D = new MediaController(r35Var.f29895d, token);
                    }
                    try {
                        dq3Var.asBinder().linkToDeath(r35Var.f29898g, 0);
                        d68 d68Var = c68Var.f3776a;
                        r35Var.f29905n = new c68(d68Var.f5600a, tk1Var.f34198a, tk1Var.f34199b, d68Var.f5603d, tk1Var.f34200c, tk1Var.f34205h, token, tk1Var.f34212o);
                        r35Var.f29891H = bundle;
                        l25Var.getClass();
                        du4.m2560t(Looper.myLooper() == l25Var.f18998m.getLooper());
                        du4.m2560t(!l25Var.f19000o);
                        l25Var.f19000o = true;
                        p25 p25Var = l25Var.f19001p;
                        p25Var.f26687r = true;
                        l25 l25Var2 = p25Var.f26686q;
                        if (l25Var2 != null) {
                            p25Var.m10853k(l25Var2);
                        }
                    } catch (RemoteException unused) {
                        l25Var.m6505a();
                        return;
                    }
                }
                break;
            case 13:
                a68 a68Var = (a68) obj;
                if (r35Var.m9178p() && r35Var.f29902k.isEmpty()) {
                    a68 a68Var2 = r35Var.f29907p.f5994c;
                    if (a68Var2.f277c < a68Var.f277c && j15.m5448d(a68Var, a68Var2)) {
                        r35Var.f29907p = r35Var.f29907p.m2362j(a68Var);
                        break;
                    }
                }
                break;
            default:
                PendingIntent pendingIntent = (PendingIntent) obj;
                if (r35Var.m9178p() && !Objects.equals(r35Var.f29908q, pendingIntent)) {
                    r35Var.f29908q = pendingIntent;
                    l25 l25Var3 = r35Var.f29892a;
                    l25Var3.getClass();
                    du4.m2560t(Looper.myLooper() == l25Var3.f18998m.getLooper());
                    l25Var3.f18997l.getClass();
                    break;
                }
                break;
        }
    }

    @Override // p000.gs5
    /* JADX INFO: renamed from: b */
    public final void mo2861b(Object obj) {
        byte b = this.f7333i;
        Object obj2 = this.f7334j;
        switch (b) {
            case 4:
                ((C0483n) obj2).mo37c(obj);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((C0483n) obj2).mo37c(obj);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((zr1) obj2).mo37c(obj);
                break;
            default:
                ((C0437lr) obj2).mo37c(obj);
                break;
        }
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        byte b = this.f7333i;
        Object obj2 = this.f7334j;
        switch (b) {
            case 9:
                ((zb6) obj).mo1481x((w45) obj2);
                break;
            case 10:
                ((zb6) obj).mo1465h((i69) obj2);
                break;
            default:
                ((zb6) obj).mo1463f((k90) obj2);
                break;
        }
    }

    @Override // p000.m65
    /* JADX INFO: renamed from: d */
    public final void mo2862d(n55 n55Var, int i) {
        w58 w58Var = (w58) this.f7334j;
        Bundle bundle = Bundle.EMPTY;
        n55Var.mo2510e(i, w58Var);
    }

    @Override // p000.xr5
    /* JADX INFO: renamed from: e */
    public final void mo2695e(z3a z3aVar) {
        byte b = this.f7333i;
        Object obj = this.f7334j;
        switch (b) {
            case 22:
                C0863x8.m11975v((Intent) obj);
                break;
            case 23:
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 24:
                ((xp9) obj).f40755b.m11096d(null);
                break;
        }
    }

    @Override // p000.k85
    /* JADX INFO: renamed from: f */
    public final void mo2863f(kh6 kh6Var, o55 o55Var) {
        ((tl1) this.f7334j).accept(kh6Var);
    }

    @Override // p000.InterfaceC0789v8
    /* JADX INFO: renamed from: g */
    public final void mo2117g(Object obj) {
        ((y73) ((ef5) this.f7334j).getValue()).mo37c(obj);
    }

    @Override // p000.a00
    /* JADX INFO: renamed from: h */
    public final int mo2h(int i, ce4 ce4Var) {
        byte b = this.f7333i;
        Object obj = this.f7334j;
        switch (b) {
            case 1:
                return ((lx0) obj).m6999a(0, i);
            default:
                return ((kx0) obj).mo5325a(0, i, ce4Var);
        }
    }

    @Override // p000.qp8
    /* JADX INFO: renamed from: i */
    public final Object mo2735i() {
        byte b = this.f7333i;
        Object obj = this.f7334j;
        switch (b) {
            case 21:
                pu7 pu7Var = (pu7) ((sf0) obj).f32198i;
                SQLiteDatabase sQLiteDatabaseM8504f = pu7Var.m8504f();
                sQLiteDatabaseM8504f.beginTransaction();
                try {
                    sQLiteDatabaseM8504f.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseM8504f.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + pu7Var.f27893j.mo213b()).execute();
                    sQLiteDatabaseM8504f.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseM8504f.endTransaction();
                }
            default:
                s58 s58Var = (s58) obj;
                SQLiteDatabase sQLiteDatabaseM8504f2 = ((pu7) s58Var.f31636k).m8504f();
                sQLiteDatabaseM8504f2.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseM8504f2.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (cursorRawQuery.moveToNext()) {
                            oa1 oa1VarM3501a = fg0.m3501a();
                            oa1VarM3501a.m7903U(cursorRawQuery.getString(1));
                            oa1VarM3501a.f25078l = v37.m10944b(cursorRawQuery.getInt(2));
                            String string = cursorRawQuery.getString(3);
                            oa1VarM3501a.f25077k = string == null ? null : Base64.decode(string, 0);
                            arrayList.add(oa1VarM3501a.m7916l());
                            break;
                        }
                        cursorRawQuery.close();
                        sQLiteDatabaseM8504f2.setTransactionSuccessful();
                        sQLiteDatabaseM8504f2.endTransaction();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((oa1) s58Var.f31637l).m7902T((fg0) obj2, 1, false);
                        }
                        return null;
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    sQLiteDatabaseM8504f2.endTransaction();
                    throw th2;
                }
        }
    }

    @Override // p000.on1
    /* JADX INFO: renamed from: j */
    public final Object mo127j(z3a z3aVar) {
        Exception excM12878f;
        dc1 dc1Var = (dc1) this.f7334j;
        dc1Var.getClass();
        if (z3aVar.m12881i() || (excM12878f = z3aVar.m12878f()) == null || TextUtils.isEmpty(excM12878f.getMessage()) || !excM12878f.getMessage().contains("FID_ALREADY_USED:")) {
            return z3aVar;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((tv2) ((uv2) dc1Var.f5825k)).f34724c.m2702o().delete();
        return dc1Var.m2299B();
    }

    @Override // p000.n85
    /* JADX INFO: renamed from: k */
    public final Object mo955k(n65 n65Var, o55 o55Var, int i) {
        byte b = this.f7333i;
        Object obj = this.f7334j;
        switch (b) {
            case 16:
                return n65Var.m7440s(o55Var, ms3.m7323n((s45) obj), -1, -9223372036854775807L);
            default:
                k85 k85Var = (k85) obj;
                if (n65Var.m7434l()) {
                    return cs3.f5035j;
                }
                n65Var.m7445x();
                k85Var.mo2863f(n65Var.f23357t, o55Var);
                q85.m8669J0(n65Var, o55Var, i, new b68(0));
                return cs3.f5035j;
        }
    }

    /* JADX INFO: renamed from: l */
    public final n71 m2864l(s58 s58Var) {
        String str;
        o71 o71Var = (o71) this.f7334j;
        URL url = (URL) s58Var.f31636k;
        if (Log.isLoggable("TRuntime.CctTransportBackend", 4)) {
            Log.i("TRuntime.CctTransportBackend", String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(130000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/5.0.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str2 = (String) s58Var.f31635j;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("Cookie", "NID=".concat(str2));
        }
        String str3 = (String) s58Var.f31638m;
        if (str3 != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str3);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    jl9 jl9Var = o71Var.f24897a;
                    ef0 ef0Var = (ef0) s58Var.f31637l;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    r44 r44Var = (r44) jl9Var.f16407j;
                    l64 l64Var = new l64(bufferedWriter, r44Var.f29974a, r44Var.f29975b, r44Var.f29976c, r44Var.f29977d);
                    l64Var.m6577f(ef0Var);
                    l64Var.m6579h();
                    l64Var.f19208b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    if (Log.isLoggable("TRuntime.CctTransportBackend", 4)) {
                        Log.i("TRuntime.CctTransportBackend", String.format("Status Code: %d", numValueOf));
                    }
                    tt4.m10391q("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    tt4.m10391q("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new n71(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L, null);
                    }
                    if (responseCode != 200) {
                        return new n71(responseCode, null, 0L, null);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            long j = vf0.m11011a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f36990a;
                            String headerField = httpURLConnection.getHeaderField("Set-Cookie");
                            if (headerField == null) {
                                str = null;
                                break;
                            }
                            String[] strArrSplit = headerField.split(";");
                            int length = strArrSplit.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    str = null;
                                    break;
                                }
                                String[] strArrSplit2 = strArrSplit[i].trim().split("=", 2);
                                if (strArrSplit2.length == 2) {
                                    String str4 = strArrSplit2[0];
                                    str = strArrSplit2[1];
                                    if (str4.equals("NID")) {
                                        break;
                                    }
                                }
                                i++;
                            }
                            n71 n71Var = new n71(responseCode, null, j, str);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return n71Var;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (io2 e) {
            e = e;
            tt4.m10393s("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new n71(400, null, 0L, null);
        } catch (ConnectException e2) {
            e = e2;
            tt4.m10393s("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new n71(500, null, 0L, null);
        } catch (UnknownHostException e3) {
            e = e3;
            tt4.m10393s("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new n71(500, null, 0L, null);
        } catch (IOException e4) {
            e = e4;
            tt4.m10393s("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new n71(400, null, 0L, null);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m2865m() {
        m83 m83Var = (m83) this.f7334j;
        synchronized (sd8.f32154c) {
            sd8.f32159h = xb1.m12071v0(sd8.f32159h, m83Var);
        }
    }

    public /* synthetic */ C0161e9(int i, PendingIntent pendingIntent) {
        this.f7333i = (byte) 14;
        this.f7334j = pendingIntent;
    }

    public /* synthetic */ C0161e9(Object obj, byte b) {
        this.f7333i = b;
        this.f7334j = obj;
    }
}
