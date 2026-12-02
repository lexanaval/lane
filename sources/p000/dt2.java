package p000;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dt2 implements tr2, z83, n55 {

    /* JADX INFO: renamed from: i */
    public long f6669i;

    /* JADX INFO: renamed from: j */
    public Object f6670j;

    /* JADX INFO: renamed from: k */
    public Object f6671k;

    /* JADX INFO: renamed from: l */
    public Object f6672l;

    /* JADX INFO: renamed from: m */
    public final Object f6673m;

    public dt2(lf7 lf7Var, zq8 zq8Var) {
        zq8Var.getClass();
        this.f6670j = lf7Var;
        this.f6671k = zq8Var;
        this.f6669i = Long.MIN_VALUE;
        this.f6672l = new CopyOnWriteArrayList();
        this.f6673m = new LinkedBlockingDeque();
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: b */
    public final void mo2232b(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        h75 h75Var = (h75) ((dt2) this.f6673m).f6673m;
        if (this != h75Var.f12322u) {
            return;
        }
        h75Var.f12316o.m2268x(mj4.m7199b((w45) this.f6670j, (String) this.f6671k, (Uri) this.f6672l, this.f6669i, bitmap));
        n65 n65Var = h75Var.f12310i;
        fh9.m3531f(n65Var.f23352o, new h65(n65Var, (byte) 0));
    }

    @Override // p000.n55
    /* JADX INFO: renamed from: e */
    public final void mo2510e(int i, w58 w58Var) {
        Bundle bundle = Bundle.EMPTY;
        boolean zIsEmpty = bundle.isEmpty();
        Bundle bundle2 = w58Var.f38263c;
        if (zIsEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        d65 d65Var = ((h75) this.f6673m).f12316o;
        String str = w58Var.f38262b;
        d65Var.getClass();
        if (TextUtils.isEmpty(str)) {
            fr2.m3618q("event cannot be null or empty");
        } else {
            ((w55) d65Var.f5580j).f38235a.sendSessionEvent(str, bundle);
        }
    }

    @Override // p000.tr2
    /* JADX INFO: renamed from: f */
    public final ze7 mo2116f() throws IOException {
        vt7 vt7VarM2514o;
        long j;
        vt7 vt7Var;
        IOException iOException = null;
        while (true) {
            try {
                if (((CopyOnWriteArrayList) this.f6672l).isEmpty() && !((lf7) this.f6670j).m6808a(null)) {
                    m2513n();
                    iOException.getClass();
                    throw iOException;
                }
                if (((lf7) this.f6670j).f19695k.f41779y) {
                    throw new IOException("Canceled");
                }
                long jNanoTime = System.nanoTime();
                long j2 = this.f6669i - jNanoTime;
                if (((CopyOnWriteArrayList) this.f6672l).isEmpty() || j2 <= 0) {
                    vt7VarM2514o = m2514o();
                    j = 250000000;
                    this.f6669i = jNanoTime + 250000000;
                } else {
                    j = j2;
                    vt7VarM2514o = null;
                }
                if (vt7VarM2514o == null) {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f6672l;
                    if (copyOnWriteArrayList.isEmpty() || (vt7Var = (vt7) ((LinkedBlockingDeque) this.f6673m).poll(j, timeUnit)) == null) {
                        vt7VarM2514o = null;
                    } else {
                        copyOnWriteArrayList.remove(vt7Var.f37560a);
                        vt7VarM2514o = vt7Var;
                    }
                    if (vt7VarM2514o == null) {
                        continue;
                    }
                }
                boolean z = false;
                if (vt7VarM2514o.f37561b == null && vt7VarM2514o.f37562c == null) {
                    m2513n();
                    if (!vt7VarM2514o.f37560a.mo586c()) {
                        vt7VarM2514o = vt7VarM2514o.f37560a.mo588g();
                    }
                    if (vt7VarM2514o.f37561b == null && vt7VarM2514o.f37562c == null) {
                        z = true;
                    }
                    if (z) {
                        ze7 ze7VarMo585b = vt7VarM2514o.f37560a.mo585b();
                        m2513n();
                        return ze7VarMo585b;
                    }
                }
                Throwable th = vt7VarM2514o.f37562c;
                if (th != null) {
                    if (!(th instanceof IOException)) {
                        throw th;
                    }
                    if (iOException == null) {
                        iOException = (IOException) th;
                    } else {
                        kf2.m6228h(iOException, th);
                    }
                }
                ck1 ck1Var = vt7VarM2514o.f37561b;
                if (ck1Var != null) {
                    ((lf7) this.f6670j).f19700p.addFirst(ck1Var);
                }
            } catch (Throwable th2) {
                m2513n();
                throw th2;
            }
        }
    }

    @Override // p000.tr2
    /* JADX INFO: renamed from: h */
    public final lf7 mo2118h() {
        return (lf7) this.f6670j;
    }

    @Override // p000.n55
    /* JADX INFO: renamed from: i */
    public final void mo2511i(int i, xb6 xb6Var) {
        h75 h75Var = (h75) this.f6673m;
        n65 n65Var = h75Var.f12310i;
        n65Var.m7445x();
        kh6 kh6Var = n65Var.f23357t;
        byte b = kh6Var.mo1079m0(20) ? (byte) 4 : (byte) 0;
        if (h75Var.f12323v != b) {
            h75Var.f12323v = b;
            ((w55) h75Var.f12316o.f5580j).f38235a.setFlags(b | 3);
        }
        h75Var.m4410Q(kh6Var);
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: j */
    public final void mo2233j(Throwable th) {
        if (this != ((h75) ((dt2) this.f6673m).f6673m).f12322u) {
            return;
        }
        C0863x8.m11952a0("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override // p000.n55
    /* JADX INFO: renamed from: m */
    public final void mo2512m(int i, a68 a68Var, boolean z, boolean z2, int i2) {
        h75 h75Var = (h75) this.f6673m;
        n65 n65Var = h75Var.f12310i;
        n65Var.m7445x();
        h75Var.m4410Q(n65Var.f23357t);
    }

    /* JADX INFO: renamed from: n */
    public final void m2513n() {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f6672l;
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            wt7 wt7Var = (wt7) it.next();
            wt7Var.cancel();
            wt7 wt7VarMo584a = wt7Var.mo584a();
            if (wt7VarMo584a != null) {
                ((lf7) this.f6670j).f19700p.addLast(wt7VarMo584a);
            }
        }
        copyOnWriteArrayList.clear();
    }

    /* JADX INFO: renamed from: o */
    public final vt7 m2514o() {
        wt7 at2Var;
        lf7 lf7Var = (lf7) this.f6670j;
        if (lf7Var.m6808a(null)) {
            try {
                at2Var = lf7Var.m6809b();
            } catch (Throwable th) {
                at2Var = new at2(th);
            }
            if (at2Var.mo586c()) {
                return new vt7(at2Var, (Throwable) null, 6);
            }
            if (at2Var instanceof at2) {
                return ((at2) at2Var).f1634a;
            }
            ((CopyOnWriteArrayList) this.f6672l).add(at2Var);
            ((zq8) this.f6671k).m13093d().m12714d(new ct2(wx9.f39437b + " connect " + lf7Var.f19693i.f15950h.m7275f(), at2Var, this), 0L);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final void m2515p() {
        int i;
        e75 e75Var;
        h75 h75Var = (h75) this.f6673m;
        n65 n65Var = h75Var.f12310i;
        n65Var.m7445x();
        kh6 kh6Var = n65Var.f23357t;
        if (kh6Var.mo1104z().f8838a == 0) {
            e75Var = null;
        } else {
            xb6 xb6VarMo1067g = kh6Var.mo1067g();
            if (xb6VarMo1067g.f40069a.m7340a(26, 34)) {
                i = xb6VarMo1067g.f40069a.m7340a(25, 33) ? 2 : 1;
            } else {
                i = 0;
            }
            Handler handler = new Handler(((bc6) kh6Var.f17149j).mo1015B0());
            int iMo1057b = kh6Var.mo1079m0(23) ? kh6Var.mo1057b() : 0;
            f52 f52VarMo1104z = kh6Var.mo1104z();
            e75Var = new e75(i, f52VarMo1104z.f8840c, iMo1057b, f52VarMo1104z.f8841d, handler, kh6Var);
        }
        h75Var.f12319r = e75Var;
        d65 d65Var = h75Var.f12316o;
        if (e75Var == null) {
            d65Var.m2270z(kh6Var.mo1079m0(21) ? kh6Var.mo1100x() : k90.f17433i);
        } else {
            ((w55) d65Var.f5580j).f38235a.setPlaybackToRemote(e75Var.m2833a());
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m2516q(s45 s45Var) {
        m2522w();
        h75 h75Var = (h75) this.f6673m;
        d65 d65Var = h75Var.f12316o;
        if (s45Var == null) {
            ((w55) d65Var.f5580j).f38235a.setRatingType(0);
        } else {
            ((w55) d65Var.f5580j).f38235a.setRatingType(mj4.m7203f(s45Var.f31567d.f38171i));
        }
        n65 n65Var = h75Var.f12310i;
        n65Var.m7445x();
        h75Var.m4410Q(n65Var.f23357t);
    }

    /* JADX INFO: renamed from: r */
    public final void m2517r(int i, kh6 kh6Var) {
        h75 h75Var = (h75) this.f6673m;
        m2521v(kh6Var.m6313d1());
        m2518s(kh6Var.mo1079m0(18) ? kh6Var.mo1062d0() : w45.f38114M);
        kh6Var.m6314e1();
        m2522w();
        m2520u(kh6Var.mo1023F0());
        m2519t(kh6Var.mo1099w0());
        kh6Var.mo1104z();
        m2515p();
        byte b = kh6Var.mo1079m0(20) ? (byte) 4 : (byte) 0;
        if (h75Var.f12323v != b) {
            h75Var.f12323v = b;
            ((w55) h75Var.f12316o.f5580j).f38235a.setFlags(b | 3);
        }
        m2516q(kh6Var.m6312c1());
    }

    /* JADX INFO: renamed from: s */
    public final void m2518s(w45 w45Var) {
        h75 h75Var = (h75) this.f6673m;
        d65 d65Var = h75Var.f12316o;
        CharSequence queueTitle = ((n25) ((vk1) d65Var.f5581k).f37208i).f23144a.getQueueTitle();
        CharSequence charSequence = w45Var.f38163a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!h75Var.m4405L()) {
            charSequence = null;
        }
        ((w55) d65Var.f5580j).f38235a.setQueueTitle(charSequence);
    }

    /* JADX INFO: renamed from: t */
    public final void m2519t(int i) {
        d65 d65Var = ((h75) this.f6673m).f12316o;
        int i2 = mj4.f22315a;
        int i3 = 0;
        if (i != 0) {
            if (i == 1) {
                i3 = 1;
            } else if (i != 2) {
                C0863x8.m11952a0("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                i3 = 2;
            }
        }
        w55 w55Var = (w55) d65Var.f5580j;
        if (w55Var.f38244j != i3) {
            w55Var.f38244j = i3;
            synchronized (w55Var.f38238d) {
                int iBeginBroadcast = w55Var.f38240f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = w55Var.f38240f;
                    if (iBeginBroadcast >= 0) {
                        try {
                            ((zp3) remoteCallbackList.getBroadcastItem(iBeginBroadcast)).mo7075b(i3);
                        } catch (RemoteException | SecurityException e) {
                            C0863x8.m11927B("MediaSessionCompat", "Dead object in setRepeatMode.", e);
                        }
                        iBeginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m2520u(boolean z) {
        d65 d65Var = ((h75) this.f6673m).f12316o;
        int i = mj4.f22315a;
        w55 w55Var = (w55) d65Var.f5580j;
        if (w55Var.f38245k != z) {
            w55Var.f38245k = z ? 1 : 0;
            synchronized (w55Var.f38238d) {
                int iBeginBroadcast = w55Var.f38240f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = w55Var.f38240f;
                    if (iBeginBroadcast >= 0) {
                        try {
                            ((zp3) remoteCallbackList.getBroadcastItem(iBeginBroadcast)).mo7074U(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            C0863x8.m11927B("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        iBeginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m2521v(kz8 kz8Var) {
        m2523x(kz8Var);
        m2522w();
    }

    /* JADX INFO: renamed from: w */
    public final void m2522w() {
        long j;
        Uri uri;
        w45 w45Var;
        Uri uri2;
        h75 h75Var = (h75) this.f6673m;
        n65 n65Var = h75Var.f12310i;
        n65Var.m7445x();
        kh6 kh6Var = n65Var.f23357t;
        s45 s45VarM6312c1 = kh6Var.m6312c1();
        w45 w45VarM6314e1 = kh6Var.m6314e1();
        long duration = -9223372036854775807L;
        if ((!kh6Var.mo1079m0(16) || !kh6Var.mo1047R0()) && kh6Var.mo1079m0(16)) {
            duration = kh6Var.getDuration();
        }
        String str = s45VarM6312c1 != null ? s45VarM6312c1.f31564a : "";
        Bitmap bitmap = null;
        Uri uri3 = (s45VarM6312c1 == null || (uri2 = s45VarM6312c1.f31569f.f24823a) == null) ? null : uri2;
        if (Objects.equals((w45) this.f6670j, w45VarM6314e1) && Objects.equals((String) this.f6671k, str) && Objects.equals((Uri) this.f6672l, uri3) && this.f6669i == duration) {
            return;
        }
        this.f6671k = str;
        this.f6672l = uri3;
        this.f6670j = w45VarM6314e1;
        this.f6669i = duration;
        up4 up4VarMo3122l = n65Var.f23350m.mo3122l(w45VarM6314e1);
        if (up4VarMo3122l != null) {
            h75Var.f12322u = null;
            if (up4VarMo3122l.isDone()) {
                try {
                    bitmap = (Bitmap) AbstractC0021ak.m347p(up4VarMo3122l);
                } catch (CancellationException | ExecutionException e) {
                    C0863x8.m11952a0("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
                j = duration;
                uri = uri3;
                w45Var = w45VarM6314e1;
            } else {
                j = duration;
                uri = uri3;
                w45Var = w45VarM6314e1;
                dt2 dt2Var = new dt2(this, w45Var, str, uri, j);
                str = str;
                h75Var.f12322u = dt2Var;
                Handler handler = n65Var.f23349l;
                Objects.requireNonNull(handler);
                up4VarMo3122l.mo2098a(new a93(up4VarMo3122l, dt2Var, (byte) 0), new ExecutorC0060bj(handler, (byte) 1));
            }
        } else {
            j = duration;
            uri = uri3;
            w45Var = w45VarM6314e1;
        }
        h75Var.f12316o.m2268x(mj4.m7199b(w45Var, str, uri, j, bitmap));
    }

    /* JADX INFO: renamed from: x */
    public final void m2523x(kz8 kz8Var) {
        h75 h75Var = (h75) this.f6673m;
        n65 n65Var = h75Var.f12310i;
        if (!h75Var.m4405L() || kz8Var.m6432l()) {
            h75Var.f12316o.m2246A(null);
            return;
        }
        int i = mj4.f22315a;
        ArrayList arrayList = new ArrayList();
        jz8 jz8Var = new jz8();
        for (int i2 = 0; i2 < kz8Var.mo4336k(); i2++) {
            arrayList.add(kz8Var.mo5389j(i2, jz8Var).f17078b);
        }
        ArrayList arrayList2 = new ArrayList();
        z45 z45Var = new z45((Object) this, (Object) new AtomicInteger(0), (Object) arrayList, (Object) arrayList2, (byte) 3);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((s45) arrayList.get(i3)).f31567d.f38173k;
            if (bArr == null) {
                arrayList2.add(null);
                z45Var.run();
            } else {
                up4 up4VarMo3125o = n65Var.f23350m.mo3125o(bArr);
                arrayList2.add(up4VarMo3125o);
                Handler handler = n65Var.f23349l;
                Objects.requireNonNull(handler);
                up4VarMo3125o.mo2098a(z45Var, new ExecutorC0060bj(handler, (byte) 1));
            }
        }
    }

    @Override // p000.n55
    /* JADX INFO: renamed from: d */
    public final void mo2509d() {
    }

    public dt2(h75 h75Var) {
        this.f6673m = h75Var;
        this.f6670j = w45.f38114M;
        this.f6671k = "";
        this.f6669i = -9223372036854775807L;
    }

    public dt2(dt2 dt2Var, w45 w45Var, String str, Uri uri, long j) {
        this.f6673m = dt2Var;
        this.f6670j = w45Var;
        this.f6671k = str;
        this.f6672l = uri;
        this.f6669i = j;
    }
}
