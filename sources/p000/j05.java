package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class j05 implements z83, kv7, hb7, xr5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15461i;

    /* JADX INFO: renamed from: j */
    public Object f15462j;

    /* JADX INFO: renamed from: k */
    public Object f15463k;

    /* JADX INFO: renamed from: l */
    public Object f15464l;

    public j05(byte b) {
        this.f15461i = b;
        switch (b) {
            case 10:
                C0589pv c0589pv = new C0589pv((byte) 4, vb5.m10982b());
                C0271h8 c0271h8 = new C0271h8(2, null, (byte) 8);
                yy6 yy6Var = new yy6((byte) 12);
                this.f15462j = c0589pv;
                this.f15463k = c0271h8;
                this.f15464l = yy6Var;
                break;
            case 11:
                wn2 wn2Var = wn2.f38991i;
                mg8 mg8VarM51e = a25.m51e(new jc7(null, 0L, 0L, 0L, 0L, null, null, false, null, null, wn2Var, null, wn2Var, wn2Var, wn2Var, 0L));
                this.f15462j = mg8VarM51e;
                this.f15463k = ni0.m7572t(mg8VarM51e);
                this.f15464l = new ff6((byte) 19);
                break;
            case 17:
                this.f15462j = new AtomicReference(yb4.f41636l);
                this.f15463k = new Object();
                break;
            case 24:
                this.f15462j = new WeakHashMap();
                this.f15463k = new WeakHashMap();
                this.f15464l = new WeakHashMap();
                break;
            default:
                long[] jArr = gx7.f11914a;
                this.f15462j = new xe5();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final pc7 m5392a(t07 t07Var, pc7 pc7Var) {
        String str;
        String str2;
        Long lValueOf;
        if (t07Var != null) {
            String str3 = t07Var.f33186c;
            String str4 = t07Var.f33184a;
            lValueOf = Long.valueOf(t07Var.f33185b);
            str = str3;
            str2 = str4;
        } else {
            str = null;
            str2 = null;
            lValueOf = null;
        }
        return new pc7(pc7Var.f27118a, pc7Var.f27119b, pc7Var.f27120c, str, str2, lValueOf);
    }

    /* JADX INFO: renamed from: c */
    public static Object m5393c(z3a z3aVar) throws IOException {
        try {
            return du4.m2551k(z3aVar, 30L);
        } catch (InterruptedException e) {
            e = e;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e2);
        } catch (TimeoutException e3) {
            e = e3;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    /* JADX INFO: renamed from: d */
    public static j05 m5394d(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        j05 j05Var = new j05(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) j05Var.f15463k)) {
            ((ArrayDeque) j05Var.f15463k).clear();
            String string = ((SharedPreferences) j05Var.f15462j).getString("topic_operation_queue", "");
            if (TextUtils.isEmpty(string) || !string.contains(",")) {
                return j05Var;
            }
            String[] strArrSplit = string.split(",", -1);
            if (strArrSplit.length == 0) {
                Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
            }
            for (String str : strArrSplit) {
                if (!TextUtils.isEmpty(str)) {
                    ((ArrayDeque) j05Var.f15463k).add(str);
                }
            }
            return j05Var;
        }
    }

    /* JADX INFO: renamed from: w */
    public static j05 m5395w(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new j05(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    /* JADX INFO: renamed from: A */
    public final void m5396A() {
        ((TypedArray) this.f15463k).recycle();
    }

    /* JADX INFO: renamed from: B */
    public final void m5397B(if0 if0Var) {
        px7 px7Var = new px7((byte) 15);
        k89 k89Var = (k89) this.f15464l;
        fg0 fg0Var = (fg0) this.f15462j;
        ho2 ho2Var = (ho2) this.f15463k;
        g22 g22Var = k89Var.f17431c;
        oa1 oa1VarM3501a = fg0.m3501a();
        oa1VarM3501a.m7903U(fg0Var.f9339a);
        oa1VarM3501a.f25078l = u37.f35054i;
        oa1VarM3501a.f25077k = fg0Var.f9340b;
        fg0 fg0VarM7916l = oa1VarM3501a.m7916l();
        C0194f5 c0194f5 = new C0194f5();
        c0194f5.f8823f = new HashMap();
        c0194f5.f8821d = Long.valueOf(k89Var.f17429a.mo213b());
        c0194f5.f8822e = Long.valueOf(k89Var.f17430b.mo213b());
        c0194f5.f8818a = "FCM_CLIENT_EVENT_LOGGING";
        da5 da5Var = if0Var.f14459a;
        dz3 dz3Var = sa7.f32028a;
        dz3Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            dz3Var.m2697h(da5Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        c0194f5.f8820c = new do2(ho2Var, byteArrayOutputStream.toByteArray());
        c0194f5.f8819b = null;
        c0194f5.f8824g = if0Var.f14460b.f724a;
        g22Var.f10377b.execute(new RunnableC0065bo(g22Var, fg0VarM7916l, px7Var, c0194f5.m3304b()));
    }

    /* JADX INFO: renamed from: C */
    public final void m5398C(Object obj) {
        long jM3732R = fy4.m3732R();
        if (jM3732R == fy8.f10239a) {
            this.f15464l = obj;
            return;
        }
        synchronized (this.f15463k) {
            by8 by8Var = (by8) ((AtomicReference) this.f15462j).get();
            int iM1373a = by8Var.m1373a(jM3732R);
            if (iM1373a < 0) {
                ((AtomicReference) this.f15462j).set(by8Var.m1374b(jM3732R, obj));
            } else {
                by8Var.f3456c[iM1373a] = obj;
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m5399D() {
        xe5 xe5Var = (xe5) this.f15462j;
        String str = (String) this.f15463k;
        List list = (List) xe5Var.m12120k(str);
        if (list != null) {
            list.remove((w73) this.f15464l);
            if (list.isEmpty()) {
                return;
            }
            xe5Var.m12122m(str, list);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m5400E(Object obj, String str) {
        j05 j05Var = new j05((byte) 26, false);
        ((j05) this.f15464l).f15464l = j05Var;
        this.f15464l = j05Var;
        j05Var.f15463k = obj;
        j05Var.f15462j = str;
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: b */
    public final void mo2232b(Object obj) {
        m55 m55Var = (m55) obj;
        List list = (List) ((h75) this.f15464l).f12309h.remove((i75) this.f15462j);
        if (((h75) this.f15464l).f12310i.m7434l() || m55Var == null || !m55Var.f20913a) {
            return;
        }
        oa1 oa1Var = ((h75) this.f15464l).f12307f;
        o55 o55Var = (o55) this.f15463k;
        oa1Var.m7911f(o55Var.f24849a, o55Var, m55Var.f20914b, m55Var.f20915c);
        n65 n65Var = ((h75) this.f15464l).f12310i;
        o55 o55Var2 = (o55) this.f15463k;
        if (!n65Var.f23334A || !n65.m7424m(o55Var2)) {
            n65Var.f23342e.getClass();
        }
        h75 h75Var = (h75) this.f15464l;
        i25 i25Var = h75Var.f12313l;
        o55 o55Var3 = (o55) this.f15463k;
        long j = h75Var.f12321t;
        i25Var.removeMessages(1001, o55Var3);
        i25Var.sendMessageDelayed(i25Var.obtainMessage(1001, o55Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((g75) it.next()).mo195a((o55) this.f15463k);
                } catch (RemoteException e) {
                    C0863x8.m11954b0("MediaSessionLegacyStub", "Exception in " + ((o55) this.f15463k), e);
                }
            }
        }
    }

    @Override // p000.xr5
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void mo2695e(z3a z3aVar) {
        fu7 fu7Var = (fu7) this.f15462j;
        String str = (String) this.f15463k;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f15464l;
        fa8 fa8Var = fu7Var.f10037a;
        synchronized (fa8Var) {
            fa8Var.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    /* JADX INFO: renamed from: f */
    public final void m5401f(long j) {
        Object value;
        mg8 mg8Var = (mg8) this.f15462j;
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, jc7.m5560a((jc7) value, null, 0L, 0L, 0L, 0L, Long.valueOf(j), null, null, null, null, null, null, null, null, 0L, 65439)));
    }

    /* JADX INFO: renamed from: g */
    public final String m5402g() {
        return (String) ((ky5) this.f15463k).getValue();
    }

    @Override // p000.hb7
    public final Object get() {
        switch (this.f15461i) {
            case 14:
                return new oa1((Context) ((ct7) this.f15462j).f5083j, (pu7) ((hb7) this.f15463k).get(), (bg0) ((kj7) this.f15464l).get(), (byte) 28);
            case 17:
                long jM3732R = fy4.m3732R();
                if (jM3732R == fy8.f10239a) {
                    return this.f15464l;
                }
                by8 by8Var = (by8) ((AtomicReference) this.f15462j).get();
                int iM1373a = by8Var.m1373a(jM3732R);
                if (iM1373a >= 0) {
                    return by8Var.f3456c[iM1373a];
                }
                return null;
            default:
                return new k89(new de7((byte) 12), new gm7((byte) 10), (g22) ((dc1) this.f15462j).get(), (sf0) ((xg1) this.f15463k).get(), (s58) ((s58) this.f15464l).get());
        }
    }

    /* JADX INFO: renamed from: h */
    public final ColorStateList m5403h(int i) {
        int resourceId;
        ColorStateList colorStateListM9059K;
        TypedArray typedArray = (TypedArray) this.f15463k;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListM9059K = r00.m9059K((Context) this.f15462j, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListM9059K;
    }

    /* JADX INFO: renamed from: i */
    public final Drawable m5404i(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f15463k;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : e72.m2821o((Context) this.f15462j, resourceId);
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: j */
    public final void mo2233j(Throwable th) {
        h75 h75Var = (h75) this.f15464l;
        n00 n00Var = h75Var.f12308g;
        i75 i75Var = (i75) this.f15462j;
        h75Var.f12309h.remove(i75Var);
    }

    /* JADX INFO: renamed from: k */
    public final int m5405k() {
        if (m5409o().f34773a.isEmpty()) {
            return -1;
        }
        long j = ((long) ((w15) xb1.m12058i0(m5409o().f34773a)).f37952a) - ((long) m5409o().f34780h);
        if (j < 0) {
            j = 0;
        }
        return (int) j;
    }

    /* JADX INFO: renamed from: l */
    public final Typeface m5406l(int i, int i2, C0888xx c0888xx) {
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.f15463k).getResourceId(i, 0);
        if (resourceId != 0) {
            TypedValue typedValue = (TypedValue) this.f15464l;
            if (typedValue == null) {
                typedValue = new TypedValue();
                this.f15464l = typedValue;
            }
            Context context = (Context) this.f15462j;
            ThreadLocal threadLocal = xp7.f40749a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String string = charSequence.toString();
                if (!string.startsWith("res/")) {
                    c0888xx.m12327a(-3);
                    return null;
                }
                int i3 = typedValue.assetCookie;
                fv4 fv4Var = t99.f33589b;
                Typeface typeface = (Typeface) fv4Var.m3681c(t99.m10127b(resources, resourceId, string, i3, i2));
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0172ek(c0888xx, typeface, (byte) 28));
                    return typeface;
                }
                try {
                    try {
                        if (!string.toLowerCase().endsWith(".xml")) {
                            int i4 = typedValue.assetCookie;
                            Typeface typefaceMo6156l = t99.f33588a.mo6156l(context, resources, resourceId, string);
                            if (typefaceMo6156l != null) {
                                fv4Var.m3682d(t99.m10127b(resources, resourceId, string, i4, i2), typefaceMo6156l);
                                new Handler(Looper.getMainLooper()).post(new RunnableC0172ek(c0888xx, typefaceMo6156l, (byte) 28));
                            } else {
                                c0888xx.m12327a(-3);
                            }
                            return typefaceMo6156l;
                        }
                        c13 c13VarM6273I = kg3.m6273I(resources.getXml(resourceId), resources);
                        if (c13VarM6273I != null) {
                            return t99.m10126a(context, c13VarM6273I, resources, resourceId, string, typedValue.assetCookie, i2, c0888xx, true);
                        }
                        try {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            c0888xx.m12327a(-3);
                            return null;
                        } catch (IOException e) {
                            iOException = e;
                        } catch (XmlPullParserException e2) {
                            xmlPullParserException = e2;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                            c0888xx.m12327a(-3);
                            return null;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        iOException = e;
                    } catch (XmlPullParserException e4) {
                        e = e4;
                        xmlPullParserException = e;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                        c0888xx.m12327a(-3);
                        return null;
                    }
                } catch (IOException e5) {
                    e = e5;
                } catch (XmlPullParserException e6) {
                    e = e6;
                }
                iOException = e;
                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), iOException);
                c0888xx.m12327a(-3);
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5407m() {
        return !m5409o().f34773a.isEmpty();
    }

    /* JADX INFO: renamed from: n */
    public final int m5408n() {
        if (m5409o().f34773a.isEmpty()) {
            return -1;
        }
        long j = ((long) ((w15) xb1.m12067r0(m5409o().f34773a)).f37952a) + ((long) m5409o().f34780h);
        long jM5412r = ((long) m5412r()) - 1;
        if (j > jM5412r) {
            j = jM5412r;
        }
        return (int) j;
    }

    /* JADX INFO: renamed from: o */
    public final tw5 m5409o() {
        tw5 tw5Var = (tw5) this.f15463k;
        if (tw5Var != null) {
            return tw5Var;
        }
        z14.m12800N("layoutInfo");
        throw null;
    }

    /* JADX INFO: renamed from: p */
    public final int m5410p() {
        if (m5409o().f34773a.isEmpty()) {
            return 0;
        }
        return Math.abs(((((w15) xb1.m12067r0(m5409o().f34773a)).f37961j + m5409o().f34774b) + m5409o().f34775c) - m5409o().f34779g);
    }

    /* JADX INFO: renamed from: q */
    public final int m5411q() {
        if (m5409o().f34773a.isEmpty()) {
            return 0;
        }
        int i = ((w15) xb1.m12058i0(m5409o().f34773a)).f37961j + (-m5409o().f34778f);
        return Math.abs(i <= 0 ? i : 0);
    }

    /* JADX INFO: renamed from: r */
    public final int m5412r() {
        return ((Number) ((yw5) this.f15462j).mo240b()).intValue();
    }

    /* JADX INFO: renamed from: s */
    public final List m5413s() {
        return (List) ((ky5) this.f15462j).getValue();
    }

    /* JADX INFO: renamed from: t */
    public final void m5414t() {
        Object value;
        jc7 jc7Var;
        mg8 mg8Var = (mg8) this.f15462j;
        do {
            value = mg8Var.getValue();
            jc7Var = (jc7) value;
        } while (!mg8Var.m7179k(value, jc7.m5560a(jc7Var, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, jc7Var.f16029p + 1, 32767)));
    }

    public final String toString() {
        String str = "";
        switch (this.f15461i) {
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f15462j);
                sb.append('{');
                ep3 ep3Var = (ep3) this.f15463k;
                while (true) {
                    ep3Var = (ep3) ep3Var.f8167k;
                    if (ep3Var == null) {
                        sb.append('}');
                        return sb.toString();
                    }
                    Object obj = ep3Var.f8166j;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                String str2 = (String) this.f15464l;
                String str3 = (String) this.f15463k;
                StringBuilder sb2 = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.f15462j;
                if (uri != null) {
                    sb2.append(" uri=");
                    sb2.append(String.valueOf(uri));
                }
                if (str3 != null) {
                    sb2.append(" action=");
                    sb2.append(str3);
                }
                if (str2 != null) {
                    sb2.append(" mimetype=");
                    sb2.append(str2);
                }
                sb2.append(" }");
                return sb2.toString();
            case 27:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.f15462j);
                sb3.append('{');
                j05 j05Var = (j05) ((j05) this.f15463k).f15464l;
                while (j05Var != null) {
                    Object obj2 = j05Var.f15463k;
                    sb3.append(str);
                    String str4 = (String) j05Var.f15462j;
                    if (str4 != null) {
                        sb3.append(str4);
                        sb3.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb3.append(obj2);
                    } else {
                        String strDeepToString2 = Arrays.deepToString(new Object[]{obj2});
                        sb3.append((CharSequence) strDeepToString2, 1, strDeepToString2.length() - 1);
                    }
                    j05Var = (j05) j05Var.f15464l;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m5415u() {
        if (((da9) this.f15462j).getValue() != this.f15464l) {
            return true;
        }
        j05 j05Var = (j05) this.f15463k;
        return j05Var != null && j05Var.m5415u();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d0 A[ADDED_TO_REGION] */
    /* JADX INFO: renamed from: v */
    public final void m5416v(Map map, boolean z) {
        Object value;
        jc7 jc7VarM5560a;
        long j;
        qc7 qc7Var;
        String str;
        long j2;
        String str2;
        Long lValueOf;
        pc7 pc7Var;
        Map mapM9497L = s05.m9497L(map);
        oc7 oc7VarM9401s = rq4.m9401s(mapM9497L);
        if (oc7VarM9401s != null) {
            mg8 mg8Var = (mg8) this.f15462j;
            do {
                value = mg8Var.getValue();
                jc7VarM5560a = (jc7) value;
                boolean z2 = jc7VarM5560a.f16021h;
                pc7 pc7Var2 = jc7VarM5560a.f16025l;
                List listM12034N0 = jc7VarM5560a.f16024k;
                t07 t07Var = jc7VarM5560a.f16022i;
                List listM12034N1 = jc7VarM5560a.f16027n;
                List listM12034N2 = jc7VarM5560a.f16026m;
                if (!z2 || (t07Var != null && oc7VarM9401s.f25221b.equals(jc7VarM5560a.f16023j))) {
                    qc7 qc7VarM7983a = oc7VarM9401s.m7983a();
                    if (z) {
                        if (!listM12034N2.contains(qc7VarM7983a)) {
                            if (listM12034N0.isEmpty()) {
                                j = jc7VarM5560a.f16015b + 1;
                                if (t07Var != null) {
                                    String str3 = t07Var.f33186c;
                                    String str4 = t07Var.f33184a;
                                    lValueOf = Long.valueOf(t07Var.f33185b);
                                    str = str3;
                                    j2 = j;
                                    str2 = str4;
                                    qc7Var = qc7VarM7983a;
                                } else {
                                    qc7Var = qc7VarM7983a;
                                    str = null;
                                    j2 = j;
                                    str2 = null;
                                    lValueOf = null;
                                }
                                new pc7(j2, mapM9497L, oc7VarM9401s, str, str2, lValueOf);
                                if (z) {
                                    listM12034N0 = xb1.m12034N0(8, xb1.m12074y0(listM12034N0, r5));
                                    pc7Var = pc7Var2;
                                } else {
                                    pc7Var = r5;
                                }
                                List list = listM12034N0;
                                if (z) {
                                    listM12034N2 = xb1.m12034N0(128, xb1.m12074y0(listM12034N2, qc7Var));
                                }
                                List list2 = listM12034N2;
                                if (!z) {
                                    listM12034N1 = xb1.m12034N0(128, xb1.m12074y0(listM12034N1, qc7Var));
                                }
                                jc7VarM5560a = jc7.m5560a(jc7VarM5560a, null, j2, 0L, 0L, 0L, null, null, null, null, list, pc7Var, list2, listM12034N1, null, 0L, 50173);
                            } else {
                                Iterator it = listM12034N0.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        j = jc7VarM5560a.f16015b + 1;
                                        if (t07Var != null) {
                                            String str5 = t07Var.f33186c;
                                            String str6 = t07Var.f33184a;
                                            lValueOf = Long.valueOf(t07Var.f33185b);
                                            str = str5;
                                            j2 = j;
                                            str2 = str6;
                                            qc7Var = qc7VarM7983a;
                                        } else {
                                            qc7Var = qc7VarM7983a;
                                            str = null;
                                            j2 = j;
                                            str2 = null;
                                            lValueOf = null;
                                        }
                                        new pc7(j2, mapM9497L, oc7VarM9401s, str, str2, lValueOf);
                                        if (z) {
                                            listM12034N0 = xb1.m12034N0(8, xb1.m12074y0(listM12034N0, r5));
                                            pc7Var = pc7Var2;
                                        } else {
                                            pc7Var = r5;
                                        }
                                        List list3 = listM12034N0;
                                        if (z && z2) {
                                            listM12034N2 = xb1.m12034N0(128, xb1.m12074y0(listM12034N2, qc7Var));
                                        }
                                        List list4 = listM12034N2;
                                        if (!z && z2) {
                                            listM12034N1 = xb1.m12034N0(128, xb1.m12074y0(listM12034N1, qc7Var));
                                        }
                                        jc7VarM5560a = jc7.m5560a(jc7VarM5560a, null, j2, 0L, 0L, 0L, null, null, null, null, list3, pc7Var, list4, listM12034N1, null, 0L, 50173);
                                    } else if (((pc7) it.next()).f27120c.m7983a().equals(qc7VarM7983a)) {
                                    }
                                }
                            }
                        }
                    } else if (!listM12034N1.contains(qc7VarM7983a)) {
                        if (!z14.m12812k(pc7Var2 != null ? pc7Var2.f27120c.m7983a() : null, qc7VarM7983a)) {
                            j = jc7VarM5560a.f16015b + 1;
                            if (t07Var != null) {
                                String str7 = t07Var.f33186c;
                                String str8 = t07Var.f33184a;
                                lValueOf = Long.valueOf(t07Var.f33185b);
                                str = str7;
                                j2 = j;
                                str2 = str8;
                                qc7Var = qc7VarM7983a;
                            } else {
                                qc7Var = qc7VarM7983a;
                                str = null;
                                j2 = j;
                                str2 = null;
                                lValueOf = null;
                            }
                            new pc7(j2, mapM9497L, oc7VarM9401s, str, str2, lValueOf);
                            if (z) {
                                listM12034N0 = xb1.m12034N0(8, xb1.m12074y0(listM12034N0, r5));
                                pc7Var = pc7Var2;
                            } else {
                                pc7Var = r5;
                            }
                            List list5 = listM12034N0;
                            if (z) {
                                listM12034N2 = xb1.m12034N0(128, xb1.m12074y0(listM12034N2, qc7Var));
                            }
                            List list6 = listM12034N2;
                            if (!z) {
                                listM12034N1 = xb1.m12034N0(128, xb1.m12074y0(listM12034N1, qc7Var));
                            }
                            jc7VarM5560a = jc7.m5560a(jc7VarM5560a, null, j2, 0L, 0L, 0L, null, null, null, null, list5, pc7Var, list6, listM12034N1, null, 0L, 50173);
                        }
                    }
                }
            } while (!mg8Var.m7179k(value, jc7VarM5560a));
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m5417x(String str, String str2, String str3, String str4) throws IOException {
        iv2 iv2Var = (iv2) this.f15463k;
        if (str2 == null || str3 == null) {
            bf2.m1141l("FIS auth token or FIS ID is empty");
            return;
        }
        iv2Var.m5318a();
        bw2 bw2Var = iv2Var.f15255c;
        String str5 = bw2Var.f3337h;
        iv2Var.m5318a();
        String str6 = bw2Var.f3330a;
        if (str5 == null) {
            bf2.m1141l("Project ID or API Key is missing");
            return;
        }
        StringBuilder sbM7228p = ml1.m7228p("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/");
        sbM7228p.append(Uri.encode(str));
        sbM7228p.append(":");
        sbM7228p.append(str4);
        URL url = new URL(sbM7228p.toString());
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sbM7228p2 = ml1.m7228p("Topic ", str4, " for: ", str, " with url: ");
            sbM7228p2.append(url);
            Log.d("FirebaseMessaging", sbM7228p2.toString());
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("x-goog-api-key", str6);
        httpURLConnection.setRequestProperty("x-goog-firebase-installations-auth", str2);
        httpURLConnection.setDoOutput(false);
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException unused) {
                }
                try {
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                } catch (IOException unused2) {
                }
                httpURLConnection.disconnect();
                if (responseCode >= 200 && responseCode < 300) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", tc5.m10170m("Topic ", str4, " for: ", str, " succeeded."));
                        return;
                    }
                    return;
                }
                if (responseCode == 404 || responseCode == 403) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                    }
                    bf2.m1141l(wv8.m11687f("Topic ", str4, " failed: ", responseMessage));
                    return;
                }
                if (responseCode == 429) {
                    bf2.m1141l("TOO_MANY_REQUESTS");
                    return;
                }
                if (responseCode >= 500) {
                    bf2.m1141l("INTERNAL_SERVER_ERROR");
                    return;
                }
                throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
            } catch (IOException e) {
                throw new IOException("SERVICE_NOT_AVAILABLE", e);
            }
        } catch (Throwable th) {
            try {
                InputStream inputStream2 = httpURLConnection.getInputStream();
                if (inputStream2 != null) {
                    inputStream2.close();
                }
            } catch (IOException unused3) {
            }
            try {
                InputStream errorStream2 = httpURLConnection.getErrorStream();
                if (errorStream2 != null) {
                    errorStream2.close();
                }
            } catch (IOException unused4) {
            }
            httpURLConnection.disconnect();
            throw th;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m5418y(dn4 dn4Var) {
        q58 q58Var = (q58) this.f15464l;
        if (q58Var != null) {
            q58Var.run();
        }
        q58 q58Var2 = new q58((qn4) this.f15462j, dn4Var);
        this.f15464l = q58Var2;
        ((Handler) this.f15463k).postAtFrontOfQueue(q58Var2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: z */
    public final Object m5419z(Map map, pn1 pn1Var) {
        vc7 vc7Var;
        oc7 oc7VarM9401s;
        j05 j05Var = this;
        if (pn1Var instanceof vc7) {
            vc7Var = (vc7) pn1Var;
            int i = vc7Var.f36864o;
            if ((i & Integer.MIN_VALUE) != 0) {
                vc7Var.f36864o = i - Integer.MIN_VALUE;
            } else {
                vc7Var = new vc7(j05Var, pn1Var);
            }
        } else {
            vc7Var = new vc7(j05Var, pn1Var);
        }
        Object objM9501P = vc7Var.f36862m;
        int i2 = vc7Var.f36864o;
        if (i2 == 0) {
            yy4.m12769w(objM9501P);
            oc7VarM9401s = rq4.m9401s(map);
            if (oc7VarM9401s != null) {
                w05 w05Var = new w05(j05Var, null, (byte) 20);
                vc7Var.f36861l = oc7VarM9401s;
                vc7Var.f36864o = 1;
                objM9501P = s05.m9501P(10000L, w05Var, vc7Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM9501P == ap1Var) {
                    return ap1Var;
                }
            }
            return null;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        oc7VarM9401s = vc7Var.f36861l;
        yy4.m12769w(objM9501P);
        if (((jc7) objM9501P) != null) {
            while (true) {
                qo1 qo1Var = vc7Var.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                jc7 jc7Var = (jc7) ((se7) j05Var.f15463k).f32186i.getValue();
                vc7 vc7Var2 = vc7Var;
                t07 t07Var = jc7Var.f16022i;
                List list = jc7Var.f16028o;
                if (t07Var != null && jc7Var.f16021h && z14.m12812k(jc7Var.f16023j, oc7VarM9401s.f25221b) && ((Boolean) ((m83) j05Var.f15464l).mo5o(t07Var, oc7VarM9401s.f25221b)).booleanValue() && !list.contains(oc7VarM9401s.m7983a())) {
                    if (((mg8) j05Var.f15462j).m7179k(jc7Var, jc7.m5560a(jc7Var, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, null, xb1.m12034N0(128, xb1.m12074y0(list, oc7VarM9401s.m7983a())), 0L, 49151))) {
                        return new md7(j05Var, t07Var, oc7VarM9401s.m7983a(), jc7Var.f16029p);
                    }
                    j05Var = this;
                    vc7Var = vc7Var2;
                }
            }
        }
        return null;
    }

    public /* synthetic */ j05(Object obj, Object obj2, Object obj3, byte b) {
        this.f15461i = b;
        this.f15462j = obj;
        this.f15463k = obj2;
        this.f15464l = obj3;
    }

    public j05(ij7 ij7Var) {
        this.f15461i = (byte) 7;
        this.f15462j = new h90(0);
        this.f15463k = new dc1((byte) 2);
        this.f15464l = new qh5(this, ij7Var, (byte) 3);
    }

    public j05(List list) {
        this.f15461i = (byte) 12;
        list.getClass();
        this.f15462j = i15.m4847q(list);
        this.f15463k = i15.m4847q(null);
        this.f15464l = list;
    }

    public j05(o75 o75Var) {
        this.f15461i = (byte) 15;
        this.f15462j = new qn4(o75Var, true);
        this.f15463k = new Handler(Looper.getMainLooper());
    }

    public j05(fg0 fg0Var, ho2 ho2Var, b85 b85Var, k89 k89Var) {
        this.f15461i = (byte) 21;
        this.f15462j = fg0Var;
        this.f15463k = ho2Var;
        this.f15464l = k89Var;
    }

    public j05(yw5 yw5Var) {
        this.f15461i = (byte) 8;
        this.f15462j = yw5Var;
    }

    public j05(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f15461i = (byte) 16;
        this.f15463k = new ArrayDeque();
        this.f15462j = sharedPreferences;
        this.f15464l = scheduledThreadPoolExecutor;
    }

    public j05(Context context, TypedArray typedArray) {
        this.f15461i = (byte) 19;
        this.f15462j = context;
        this.f15463k = typedArray;
    }

    public j05(Runnable runnable) {
        this.f15461i = (byte) 3;
        this.f15463k = new CopyOnWriteArrayList();
        this.f15464l = new HashMap();
        this.f15462j = runnable;
    }

    public j05(iv2 iv2Var, FirebaseMessaging firebaseMessaging, uv2 uv2Var) {
        this.f15461i = (byte) 20;
        this.f15462j = uv2Var;
        this.f15463k = iv2Var;
        this.f15464l = firebaseMessaging;
    }

    public j05(String str, byte b) {
        this.f15461i = b;
        switch (b) {
            case 27:
                j05 j05Var = new j05((byte) 26, false);
                this.f15463k = j05Var;
                this.f15464l = j05Var;
                this.f15462j = str;
                break;
            default:
                ep3 ep3Var = new ep3((byte) 18, false);
                this.f15463k = ep3Var;
                this.f15464l = ep3Var;
                this.f15462j = str;
                break;
        }
    }

    public j05(da9 da9Var, j05 j05Var) {
        this.f15461i = (byte) 23;
        this.f15462j = da9Var;
        this.f15463k = j05Var;
        this.f15464l = da9Var.getValue();
    }

    public /* synthetic */ j05(byte b, boolean z) {
        this.f15461i = b;
    }

    public j05(int i) {
        this.f15461i = (byte) 18;
        this.f15462j = i != 1 ? new fv4(i) : null;
    }

    public j05(h75 h75Var, i75 i75Var, f75 f75Var, o55 o55Var) {
        this.f15461i = (byte) 2;
        this.f15464l = h75Var;
        this.f15462j = i75Var;
        this.f15463k = o55Var;
    }
}
