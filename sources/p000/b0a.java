package p000;

import android.app.Notification;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Region;
import android.os.Build;
import android.os.Parcel;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class b0a implements InterfaceC0186ey, hp5, bt8, vo5, InterfaceC0705sz, InterfaceC0513nt, wl9 {

    /* JADX INFO: renamed from: j */
    public static b0a f1941j;

    /* JADX INFO: renamed from: k */
    public static final Object f1942k = new Object();

    /* JADX INFO: renamed from: l */
    public static volatile b0a f1943l;

    /* JADX INFO: renamed from: i */
    public Object f1944i;

    public b0a(Context context, byte b) {
        boolean zIsEmpty;
        String strM4535e;
        switch (b) {
            case 24:
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
                this.f1944i = sharedPreferences;
                File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
                if (file.exists()) {
                    return;
                }
                try {
                    if (file.createNewFile()) {
                        synchronized (this) {
                            zIsEmpty = sharedPreferences.getAll().isEmpty();
                        }
                        if (zIsEmpty) {
                            return;
                        }
                        Log.i("FirebaseMessaging", "App restored, clearing state");
                        synchronized (this) {
                            sharedPreferences.edit().clear().commit();
                        }
                        return;
                    }
                    return;
                } catch (IOException e) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
                        return;
                    }
                    return;
                }
            default:
                hh8 hh8VarM4530a = hh8.m4530a(context);
                this.f1944i = hh8VarM4530a;
                hh8VarM4530a.m4532b();
                String strM4535e2 = hh8VarM4530a.m4535e("defaultGoogleSignInAccount");
                if (TextUtils.isEmpty(strM4535e2) || (strM4535e = hh8VarM4530a.m4535e(hh8.m4531f("googleSignInOptions", strM4535e2))) == null) {
                    return;
                }
                try {
                    GoogleSignInOptions.m1929b(strM4535e);
                    return;
                } catch (JSONException unused) {
                    return;
                }
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m790j(String str, String str2) {
        return wv8.m11687f(str, "|T|", str2, "|*");
    }

    /* JADX INFO: renamed from: r */
    public static b0a m791r(Context context) {
        b0a b0aVar;
        synchronized (f1942k) {
            if (f1943l == null) {
                Context applicationContext = context.getApplicationContext();
                b0a b0aVar2 = new b0a();
                d65 d65Var = new d65((byte) 16, false);
                d65Var.f5580j = applicationContext;
                d65Var.f5581k = applicationContext.getContentResolver();
                b0aVar2.f1944i = d65Var;
                f1943l = b0aVar2;
            }
            b0aVar = f1943l;
        }
        return b0aVar;
    }

    /* JADX INFO: renamed from: s */
    public static void m792s(C0953zo c0953zo, char c, String str) {
        Object next;
        if (c != '*') {
            if (c == 'M') {
                xb5.f40063j.getClass();
                Iterator it = xb5.f40065l.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((xb5) next).f40066i.equals(str));
                xb5 xb5Var = (xb5) next;
                if (xb5Var == null) {
                    throw new IllegalStateException("Invalid month: ".concat(str).toString());
                }
                c0953zo.f43665f = xb5Var;
                return;
            }
            if (c == 'Y') {
                c0953zo.f43666g = Integer.valueOf(Integer.parseInt(str));
                return;
            }
            if (c == 'd') {
                c0953zo.f43664e = Integer.valueOf(Integer.parseInt(str));
                return;
            }
            if (c == 'h') {
                c0953zo.f43663d = Integer.valueOf(Integer.parseInt(str));
                return;
            }
            if (c == 'm') {
                c0953zo.f43662c = Integer.valueOf(Integer.parseInt(str));
                return;
            }
            if (c == 's') {
                c0953zo.f43661b = Integer.valueOf(Integer.parseInt(str));
                return;
            }
            if (c == 'z') {
                if (str.equals("GMT")) {
                    return;
                }
                fr2.m3619r("Check failed.");
            } else {
                for (int i = 0; i < str.length(); i++) {
                    if (str.charAt(i) != c) {
                        fr2.m3619r("Check failed.");
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static synchronized b0a m793z(Context context) {
        b0a b0aVar;
        Context applicationContext = context.getApplicationContext();
        synchronized (b0a.class) {
            try {
                b0aVar = f1941j;
                if (b0aVar == null) {
                    b0aVar = new b0a(applicationContext, (byte) 0);
                    f1941j = b0aVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b0aVar;
        return b0aVar;
    }

    /* JADX INFO: renamed from: A */
    public final synchronized void m794A() {
        hh8 hh8Var = (hh8) this.f1944i;
        ReentrantLock reentrantLock = hh8Var.f12823a;
        reentrantLock.lock();
        try {
            hh8Var.f12824b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // p000.wl9
    /* JADX INFO: renamed from: b */
    public final String[] mo796b() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f1944i).getSupportedFeatures();
    }

    @Override // p000.wl9
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) hz0.m4774f0(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f1944i).createWebView(webView));
    }

    @Override // p000.vo5
    /* JADX INFO: renamed from: d */
    public final String mo798d() {
        return "attempted to overwrite the existing value '" + this.f1944i + '\'';
    }

    @Override // p000.InterfaceC0705sz
    /* JADX INFO: renamed from: e */
    public final Object mo799e(iy7 iy7Var, Float f, Float f2, ed8 ed8Var, hd8 hd8Var) {
        float fFloatValue = f.floatValue();
        float fFloatValue2 = f2.floatValue();
        Object objM9748u = sd5.m9748u(iy7Var, Math.signum(fFloatValue2) * Math.abs(fFloatValue), fFloatValue, C0860x5.m11848a(0.0f, fFloatValue2, 28), (InterfaceC0181et) this.f1944i, ed8Var, hd8Var);
        return objM9748u == ap1.f1423i ? objM9748u : (C0070bt) objM9748u;
    }

    @Override // p000.hp5
    /* JADX INFO: renamed from: g */
    public final void mo801g(Object obj) {
        mn4 mn4Var = (mn4) obj;
        h82 h82Var = (h82) this.f1944i;
        if (mn4Var == null || !h82Var.f12354g0) {
            return;
        }
        bf2.m1139i(h82Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
    }

    @Override // p000.InterfaceC0513nt
    public final tw2 get(int i) {
        return (bx2) this.f1944i;
    }

    @Override // p000.wl9
    public final ProfileStoreBoundaryInterface getProfileStore() {
        return (ProfileStoreBoundaryInterface) hz0.m4774f0(ProfileStoreBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f1944i).getProfileStore());
    }

    @Override // p000.wl9
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) hz0.m4774f0(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f1944i).getStatics());
    }

    @Override // p000.wl9
    public final WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) hz0.m4774f0(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f1944i).getWebkitToCompatConverter());
    }

    /* JADX INFO: renamed from: h */
    public final void m802h(gs7 gs7Var) {
        gs7Var.getClass();
        byte b = gs7Var.f11754a;
        byte b2 = gs7Var.f11755b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f1944i;
        Integer numValueOf = Integer.valueOf(b);
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(b2))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(b2)) + " with " + gs7Var);
        }
        treeMap2.put(Integer.valueOf(b2), gs7Var);
    }

    @Override // p000.bt8
    /* JADX INFO: renamed from: i */
    public final void mo803i(bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(-1962178073);
        int i2 = (k93Var.m6070f(this) ? 32 : 16) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7962f(lb5.f19503i, 1.0f), 22.0f, 20.0f);
            vv8 vv8Var = (vv8) this.f1944i;
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            em2.m3017d(vv8Var.m11142b().f37527k.toString(), k93Var, 0);
            bh1Var.mo5o(k93Var, 6);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0090cd(this, bh1Var, i, (byte) 20);
        }
    }

    /* JADX INFO: renamed from: k */
    public final float m804k(float f) {
        float fM7751j = f < 0.0f ? 0.0f : f;
        for (d99 d99Var : (List) this.f1944i) {
            float fFloatValue = ((Number) d99Var.f5747j).floatValue();
            fM7751j -= nv4.m7751j(f - fFloatValue, 0.0f, ((Number) d99Var.f5748k).floatValue() - fFloatValue);
        }
        return fM7751j;
    }

    /* JADX INFO: renamed from: l */
    public final void m805l(byte b) {
        ((Parcel) this.f1944i).writeByte(b);
    }

    /* JADX INFO: renamed from: m */
    public final void m806m(float f) {
        ((Parcel) this.f1944i).writeFloat(f);
    }

    /* JADX INFO: renamed from: n */
    public final void m807n(long j) {
        long jM9445b = rx8.m9445b(j);
        byte b = 0;
        if (!sx8.m9962a(jM9445b, 0L)) {
            if (sx8.m9962a(jM9445b, 4294967296L)) {
                b = 1;
            } else if (sx8.m9962a(jM9445b, 8589934592L)) {
                b = 2;
            }
        }
        m805l(b);
        if (sx8.m9962a(rx8.m9445b(j), 0L)) {
            return;
        }
        m806m(rx8.m9446c(j));
    }

    /* JADX INFO: renamed from: o */
    public final void m808o() {
        Socket socket;
        om2 om2Var = (om2) this.f1944i;
        Iterator it = ((ConcurrentLinkedQueue) om2Var.f25886d).iterator();
        it.getClass();
        while (it.hasNext()) {
            ze7 ze7Var = (ze7) it.next();
            ze7Var.getClass();
            synchronized (ze7Var) {
                if (ze7Var.f43264p.isEmpty()) {
                    it.remove();
                    ze7Var.f43258j = true;
                    socket = ze7Var.f43253e;
                } else {
                    socket = null;
                }
            }
            if (socket != null) {
                wx9.m11717c(socket);
            }
        }
        if (((ConcurrentLinkedQueue) om2Var.f25886d).isEmpty()) {
            ((yq8) om2Var.f25884b).m12712a();
        }
    }

    /* JADX INFO: renamed from: p */
    public final CookieManager m809p() {
        if (sl9.f32527g.mo8199b()) {
            return ((ProfileBoundaryInterface) this.f1944i).getCookieManager();
        }
        throw sl9.m9894a();
    }

    /* JADX INFO: renamed from: q */
    public final jg8 m810q() {
        vm2 vm2VarM11068a = vm2.m11068a();
        if (vm2VarM11068a.m11071c() == 1) {
            return new fs3(true);
        }
        ky5 ky5VarM4847q = i15.m4847q(Boolean.FALSE);
        vm2VarM11068a.m11075h(new x02(ky5VarM4847q, this));
        return ky5VarM4847q;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m811t(i75 i75Var) {
        d65 d65Var = (d65) this.f1944i;
        k75 k75Var = i75Var.f13995a;
        d65Var.getClass();
        int i = k75Var.f17395c;
        String str = k75Var.f17393a;
        try {
            ApplicationInfo applicationInfo = ((Context) d65Var.f5580j).getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (Build.VERSION.SDK_INT < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || d65Var.m2261q(k75Var, "android.permission.STATUS_BAR_SERVICE") || d65Var.m2261q(k75Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) d65Var.f5581k, "enabled_notification_listeners");
                if (string != null) {
                    for (String str2 : string.split(":")) {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str2);
                        if (componentNameUnflattenFromString != null && componentNameUnflattenFromString.getPackageName().equals(str)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            C0863x8.m11978y("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public final Object m812u(String str, String str2, w73 w73Var, pn1 pn1Var) {
        l59 l59Var;
        w73 w73Var2;
        if (pn1Var instanceof l59) {
            l59Var = (l59) pn1Var;
            int i = l59Var.f19186q;
            if ((i & Integer.MIN_VALUE) != 0) {
                l59Var.f19186q = i - Integer.MIN_VALUE;
            } else {
                l59Var = new l59(this, pn1Var);
            }
        } else {
            l59Var = new l59(this, pn1Var);
        }
        qo1 qo1Var = l59Var.f27540j;
        Object objMo5o = l59Var.f19184o;
        int i2 = l59Var.f19186q;
        sk5 sk5Var = sk5.f32500i;
        if (i2 == 0) {
            yy4.m12769w(objMo5o);
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (nl8.m7654p0(str) || (str2 != null && nl8.m7654p0(str2))) {
                return new nq7(new pk5(400, "Invalid track", null, null, 12));
            }
            if (!((Boolean) w73Var.mo240b()).booleanValue()) {
                return new nq7(sk5Var);
            }
            m83 m83Var = (m83) this.f1944i;
            l59Var.f19181l = str;
            l59Var.f19182m = str2;
            l59Var.f19183n = (x83) w73Var;
            l59Var.f19186q = 1;
            objMo5o = m83Var.mo5o(str, l59Var);
            ap1 ap1Var = ap1.f1423i;
            w73Var2 = w73Var;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w73 w73Var3 = (w73) l59Var.f19183n;
            str2 = l59Var.f19182m;
            str = l59Var.f19181l;
            yy4.m12769w(objMo5o);
            w73Var2 = w73Var3;
        }
        qq7 qq7Var = (qq7) objMo5o;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (!((Boolean) w73Var2.mo240b()).booleanValue()) {
            return new nq7(sk5Var);
        }
        if (qq7Var instanceof pq7) {
            j39 j39Var = (j39) ((pq7) qq7Var).f27693a;
            String str3 = j39Var.f15651a;
            String str4 = j39Var.f15652b;
            if (!z14.m12812k(str3, str) || nl8.m7654p0(str4) || (str2 != null && !str4.equalsIgnoreCase(str2))) {
                return new nq7(new pk5(404, "Track is unavailable", null, null, 12));
            }
        } else if (!(qq7Var instanceof nq7)) {
            fr2.m3615n();
            return null;
        }
        return qq7Var;
    }

    /* JADX INFO: renamed from: v */
    public final void m813v() {
        ((l23) this.f1944i).f18992y.m11275P();
    }

    /* JADX INFO: renamed from: w */
    public final d93 m814w(String str) {
        C0953zo c0953zo = new C0953zo((byte) 3);
        String str2 = (String) this.f1944i;
        char cCharAt = str2.charAt(0);
        int i = 0;
        int i2 = 0;
        int i3 = 1;
        while (i3 < str2.length()) {
            try {
                if (str2.charAt(i3) == cCharAt) {
                    i3++;
                } else {
                    int i4 = (i + i3) - i2;
                    m792s(c0953zo, cCharAt, str.substring(i, i4));
                    try {
                        cCharAt = str2.charAt(i3);
                        i2 = i3;
                        i3++;
                        i = i4;
                    } catch (Throwable unused) {
                        i = i4;
                        StringBuilder sb = new StringBuilder("Failed to parse date string: \"");
                        sb.append(str);
                        sb.append("\" at index ");
                        sb.append(i);
                        sb.append(". Pattern: \"");
                        throw new i24(tc5.m10172o(sb, str2, '\"'));
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (i < str.length()) {
            m792s(c0953zo, cCharAt, str.substring(i));
        }
        Integer num = (Integer) c0953zo.f43661b;
        num.getClass();
        int iIntValue = num.intValue();
        Integer num2 = (Integer) c0953zo.f43662c;
        num2.getClass();
        int iIntValue2 = num2.intValue();
        Integer num3 = (Integer) c0953zo.f43663d;
        num3.getClass();
        int iIntValue3 = num3.intValue();
        Integer num4 = (Integer) c0953zo.f43664e;
        num4.getClass();
        int iIntValue4 = num4.intValue();
        xb5 xb5Var = (xb5) c0953zo.f43665f;
        if (xb5Var == null) {
            z14.m12800N("month");
            throw null;
        }
        Integer num5 = (Integer) c0953zo.f43666g;
        num5.getClass();
        int iIntValue5 = num5.intValue();
        Calendar calendar = Calendar.getInstance(ay1.f1827a, Locale.ROOT);
        calendar.getClass();
        calendar.set(1, iIntValue5);
        calendar.set(2, xb5Var.ordinal());
        calendar.set(5, iIntValue4);
        calendar.set(11, iIntValue3);
        calendar.set(12, iIntValue2);
        calendar.set(13, iIntValue);
        calendar.set(14, 0);
        int i5 = calendar.get(16) + calendar.get(15);
        int i6 = calendar.get(13);
        int i7 = calendar.get(12);
        int i8 = calendar.get(11);
        int i9 = (calendar.get(7) + 5) % 7;
        yl9.f42035i.getClass();
        yl9 yl9Var = (yl9) yl9.f42037k.get(i9);
        int i10 = calendar.get(5);
        int i11 = calendar.get(6);
        int i12 = calendar.get(2);
        xb5.f40063j.getClass();
        return new d93(i6, i7, i8, yl9Var, i10, i11, (xb5) xb5.f40065l.get(i12), calendar.get(1), calendar.getTimeInMillis() + ((long) i5));
    }

    /* JADX INFO: renamed from: x */
    public final void m815x(t04 t04Var) {
        ((Region) this.f1944i).set(t04Var.f33180a, t04Var.f33181b, t04Var.f33182c, t04Var.f33183d);
    }

    /* JADX INFO: renamed from: y */
    public final float m816y(float f) {
        for (d99 d99Var : (List) this.f1944i) {
            Object obj = d99Var.f5747j;
            Object obj2 = d99Var.f5748k;
            if (f >= ((Number) obj).floatValue() && f < ((Number) obj2).floatValue()) {
                f = ((Number) obj2).floatValue();
            }
        }
        return f;
    }

    @Override // p000.InterfaceC0186ey
    /* JADX INFO: renamed from: a */
    public void mo795a(int i) {
    }

    @Override // p000.InterfaceC0186ey
    /* JADX INFO: renamed from: c */
    public void mo797c(int i) {
    }

    @Override // p000.InterfaceC0186ey
    /* JADX INFO: renamed from: f */
    public void mo800f(int i, float f) {
    }

    public /* synthetic */ b0a(Object obj) {
        this.f1944i = obj;
    }

    public b0a(LinkedHashSet linkedHashSet, int i) {
        Object obj;
        Float fValueOf = Float.valueOf(16800.0f);
        if (linkedHashSet == null) {
            obj = wn2.f38991i;
        } else {
            List listM13005E = zl5.m13005E(new d99(mf2.f22136i, Float.valueOf(6800.0f), fValueOf), new d99(mf2.f22137j, fValueOf, Float.valueOf(i == 0 ? 29300.0f : 30000.0f)), new d99(mf2.f22138k, Float.valueOf(30000.0f), Float.valueOf(i != 0 ? 51900.0f : 30000.0f)));
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listM13005E) {
                if (!linkedHashSet.contains(((d99) obj2).f5746i)) {
                    arrayList.add(obj2);
                }
            }
            obj = arrayList;
        }
        this.f1944i = obj;
    }

    public b0a(byte b) {
        switch (b) {
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                TimeUnit.MINUTES.getClass();
                zq8 zq8Var = zq8.f43773l;
                zq8Var.getClass();
                this.f1944i = new om2(zq8Var);
                break;
            case 21:
                this.f1944i = new LinkedHashMap();
                break;
            case 22:
                this.f1944i = new Region();
                break;
            default:
                this.f1944i = new AtomicInteger(0);
                break;
        }
    }

    public b0a(Notification notification) {
        notification.getClass();
        this.f1944i = notification;
    }
}
