package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r35 {

    /* JADX INFO: renamed from: A */
    public o85 f29884A;

    /* JADX INFO: renamed from: C */
    public dq3 f29886C;

    /* JADX INFO: renamed from: D */
    public MediaController f29887D;

    /* JADX INFO: renamed from: E */
    public long f29888E;

    /* JADX INFO: renamed from: F */
    public long f29889F;

    /* JADX INFO: renamed from: G */
    public de6 f29890G;

    /* JADX INFO: renamed from: H */
    public Bundle f29891H;

    /* JADX INFO: renamed from: a */
    public final l25 f29892a;

    /* JADX INFO: renamed from: b */
    public final wo2 f29893b;

    /* JADX INFO: renamed from: c */
    public final a45 f29894c;

    /* JADX INFO: renamed from: d */
    public final Context f29895d;

    /* JADX INFO: renamed from: e */
    public final c68 f29896e;

    /* JADX INFO: renamed from: f */
    public final Bundle f29897f;

    /* JADX INFO: renamed from: g */
    public final e35 f29898g;

    /* JADX INFO: renamed from: h */
    public final q35 f29899h;

    /* JADX INFO: renamed from: i */
    public final aq4 f29900i;

    /* JADX INFO: renamed from: j */
    public final dz3 f29901j;

    /* JADX INFO: renamed from: k */
    public final p00 f29902k;

    /* JADX INFO: renamed from: l */
    public final SparseArray f29903l;

    /* JADX INFO: renamed from: m */
    public final Handler f29904m;

    /* JADX INFO: renamed from: n */
    public c68 f29905n;

    /* JADX INFO: renamed from: o */
    public boolean f29906o;

    /* JADX INFO: renamed from: q */
    public PendingIntent f29908q;

    /* JADX INFO: renamed from: r */
    public ms3 f29909r;

    /* JADX INFO: renamed from: s */
    public ms3 f29910s;

    /* JADX INFO: renamed from: t */
    public fl7 f29911t;

    /* JADX INFO: renamed from: u */
    public fl7 f29912u;

    /* JADX INFO: renamed from: w */
    public xb6 f29914w;

    /* JADX INFO: renamed from: x */
    public xb6 f29915x;

    /* JADX INFO: renamed from: y */
    public xb6 f29916y;

    /* JADX INFO: renamed from: z */
    public Surface f29917z;

    /* JADX INFO: renamed from: p */
    public de6 f29907p = de6.f5950H;

    /* JADX INFO: renamed from: B */
    public gb8 f29885B = gb8.f10830c;

    /* JADX INFO: renamed from: v */
    public x58 f29913v = x58.f39774b;

    /* JADX WARN: Type inference failed for: r4v4, types: [e35] */
    public r35(Context context, l25 l25Var, c68 c68Var, Bundle bundle, Looper looper) {
        js3 js3Var = ms3.f22705j;
        fl7 fl7Var = fl7.f9570m;
        this.f29909r = fl7Var;
        this.f29910s = fl7Var;
        this.f29911t = fl7Var;
        this.f29912u = fl7Var;
        xb6 xb6Var = xb6.f40067b;
        this.f29914w = xb6Var;
        this.f29915x = xb6Var;
        this.f29916y = m9167c(xb6Var, xb6Var);
        this.f29900i = new aq4(looper, new bf2(this, (byte) 27));
        this.f29904m = new Handler(looper);
        this.f29892a = l25Var;
        du4.m2557q(c68Var, "token must not be null");
        this.f29895d = context;
        this.f29893b = new wo2();
        this.f29894c = new a45(this);
        this.f29902k = new p00(0);
        this.f29896e = c68Var;
        this.f29897f = bundle;
        this.f29898g = new IBinder.DeathRecipient() { // from class: e35
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                l25 l25Var2 = this.f7078a.f29892a;
                Objects.requireNonNull(l25Var2);
                l25Var2.m6506j0(new RunnableC0001a0(l25Var2, (byte) 15));
            }
        };
        this.f29899h = new q35(this);
        this.f29891H = Bundle.EMPTY;
        this.f29901j = new dz3(this, looper);
        this.f29888E = -9223372036854775807L;
        this.f29889F = -9223372036854775807L;
        this.f29903l = new SparseArray();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX INFO: renamed from: D */
    public static fl7 m9146D(fl7 fl7Var, List list, Bundle bundle, x58 x58Var, xb6 xb6Var, int i) {
        boolean z;
        if (!list.isEmpty()) {
            return kd1.m6175f(list, x58Var, xb6Var);
        }
        boolean z2 = false;
        if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS")) {
            z = false;
        } else {
            if (xb6Var.f40069a.m7340a(6, 7)) {
                z = false;
            } else {
                z = true;
            }
        }
        if (!bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
            if (!xb6Var.f40069a.m7340a(8, 9)) {
                z2 = true;
            }
        }
        return kd1.m6177i(fl7Var, z, z2, i);
    }

    /* JADX INFO: renamed from: E */
    public static fl7 m9147E(List list, List list2, x58 x58Var, xb6 xb6Var, Bundle bundle) {
        if (list.isEmpty()) {
            String str = kd1.f17621k;
            if (list2.isEmpty()) {
                js3 js3Var = ms3.f22705j;
                list = fl7.f9570m;
            } else {
                boolean zM7340a = xb6Var.f40069a.m7340a(7, 6);
                boolean zM7340a2 = xb6Var.f40069a.m7340a(9, 8);
                boolean z = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
                boolean z2 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
                int i = (zM7340a || z) ? -1 : 0;
                int i2 = (zM7340a2 || z2) ? -1 : i == 0 ? 1 : 0;
                js3 js3Var2 = ms3.f22705j;
                is3 is3Var = new is3();
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    kd1 kd1Var = (kd1) list2.get(i3);
                    if (i3 == i) {
                        if (i2 == -1) {
                            is3Var.m5259a(kd1Var.m6184e(new hs3(new int[]{2, 6})));
                        } else {
                            is3Var.m5259a(kd1Var.m6184e(new hs3(new int[]{2, 3, 6})));
                        }
                    } else if (i3 == i2) {
                        is3Var.m5259a(kd1Var.m6184e(new hs3(new int[]{3, 6})));
                    } else {
                        is3Var.m5259a(kd1Var.m6184e(new hs3(new int[]{6})));
                    }
                }
                list = is3Var.m5261c();
            }
        }
        return kd1.m6175f(list, x58Var, xb6Var);
    }

    /* JADX INFO: renamed from: d */
    public static iz8 m9148d(ArrayList arrayList, ArrayList arrayList2) {
        is3 is3Var = new is3();
        is3Var.m5260b(arrayList);
        fl7 fl7VarM5261c = is3Var.m5261c();
        is3 is3Var2 = new is3();
        is3Var2.m5260b(arrayList2);
        fl7 fl7VarM5261c2 = is3Var2.m5261c();
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = i;
        }
        return new iz8(fl7VarM5261c, fl7VarM5261c2, iArr);
    }

    /* JADX INFO: renamed from: j */
    public static int m9149j(de6 de6Var) {
        return de6Var.f5994c.f275a.f519b;
    }

    /* JADX INFO: renamed from: r */
    public static de6 m9150r(de6 de6Var, int i, List list, long j, long j2) {
        int size;
        kz8 kz8Var = de6Var.f6001j;
        a68 a68Var = de6Var.f5994c;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size2 = 0;
        for (int i2 = 0; i2 < kz8Var.mo4336k(); i2++) {
            arrayList.add(kz8Var.mo5389j(i2, new jz8()));
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            s45 s45Var = (s45) list.get(i3);
            jz8 jz8Var = new jz8();
            jz8Var.m5908a(0, s45Var, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, -1, -1, 0L);
            arrayList.add(i3 + i, jz8Var);
        }
        m9154z(kz8Var, arrayList, arrayList2);
        iz8 iz8VarM9148d = m9148d(arrayList, arrayList2);
        if (de6Var.f6001j.m6432l()) {
            size = 0;
        } else {
            int i4 = a68Var.f275a.f519b;
            size2 = i4 >= i ? list.size() + i4 : i4;
            int i5 = a68Var.f275a.f522e;
            size = i5 >= i ? list.size() + i5 : i5;
        }
        return m9152t(de6Var, iz8VarM9148d, size2, size, j, j2, 5);
    }

    /* JADX INFO: renamed from: s */
    public static de6 m9151s(de6 de6Var, int i, int i2, boolean z, long j, long j2) {
        int iMo5384a;
        int i3;
        int i4;
        de6 de6VarM9152t;
        kz8 kz8Var = de6Var.f6001j;
        boolean z2 = de6Var.f6000i;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i5 = 0;
        for (int i6 = 0; i6 < kz8Var.mo4336k(); i6++) {
            if (i6 < i || i6 >= i2) {
                arrayList.add(kz8Var.mo5389j(i6, new jz8()));
            }
        }
        m9154z(kz8Var, arrayList, arrayList2);
        iz8 iz8VarM9148d = m9148d(arrayList, arrayList2);
        ac6 ac6Var = de6Var.f5994c.f275a;
        int i7 = ac6Var.f519b;
        int i8 = ac6Var.f522e;
        jz8 jz8Var = new jz8();
        boolean z3 = i7 >= i && i7 < i2;
        if (iz8VarM9148d.m6432l()) {
            i8 = 0;
            iMo5384a = -1;
        } else {
            if (z3) {
                int i9 = de6Var.f5999h;
                int iMo4336k = kz8Var.mo4336k();
                iMo5384a = i7;
                while (true) {
                    if (i5 < iMo4336k) {
                        iMo5384a = kz8Var.mo5386d(iMo5384a, i9, z2);
                        if (iMo5384a != -1) {
                            if (iMo5384a < i || iMo5384a >= i2) {
                                break;
                            }
                            i5++;
                        }
                    }
                    iMo5384a = -1;
                    break;
                }
                if (iMo5384a == -1) {
                    iMo5384a = iz8VarM9148d.mo5384a(z2);
                } else if (iMo5384a >= i2) {
                    iMo5384a -= i2 - i;
                }
                iz8VarM9148d.mo5389j(iMo5384a, jz8Var);
                i3 = jz8Var.f17088l;
            } else if (i7 >= i2) {
                iMo5384a = i7 - (i2 - i);
                if (i8 != -1) {
                    for (int i10 = i; i10 < i2; i10++) {
                        jz8 jz8Var2 = new jz8();
                        kz8Var.mo5389j(i10, jz8Var2);
                        i8 -= (jz8Var2.f17089m - jz8Var2.f17088l) + 1;
                    }
                }
                i3 = i8;
            } else {
                iMo5384a = i7;
            }
            i8 = i3;
        }
        if (z3) {
            if (iMo5384a == -1) {
                de6VarM9152t = m9153u(de6Var, iz8VarM9148d, a68.f263k, a68.f264l, 4);
            } else if (z) {
                de6VarM9152t = m9152t(de6Var, iz8VarM9148d, iMo5384a, i8, j, j2, 4);
            } else {
                int i11 = iMo5384a;
                jz8 jz8Var3 = new jz8();
                iz8VarM9148d.mo5389j(i11, jz8Var3);
                long jM3535j = fh9.m3535j(jz8Var3.f17086j);
                long jM3535j2 = fh9.m3535j(jz8Var3.f17087k);
                i4 = 4;
                ac6 ac6Var2 = new ac6(null, i11, jz8Var3.f17078b, null, i8, jM3535j, jM3535j, -1, -1);
                de6VarM9152t = m9153u(de6Var, iz8VarM9148d, ac6Var2, new a68(ac6Var2, false, SystemClock.elapsedRealtime(), jM3535j2, jM3535j, j15.m5453i(jM3535j, jM3535j2), 0L, -9223372036854775807L, jM3535j2, jM3535j), 4);
            }
            i4 = 4;
        } else {
            int i12 = iMo5384a;
            i4 = 4;
            de6VarM9152t = m9152t(de6Var, iz8VarM9148d, i12, i8, j, j2, 4);
        }
        int i13 = de6VarM9152t.f5985A;
        return (i13 == 1 || i13 == i4 || i >= i2 || i2 != kz8Var.mo4336k() || i7 < i) ? de6VarM9152t : de6VarM9152t.m2358f(i4, null);
    }

    /* JADX INFO: renamed from: t */
    public static de6 m9152t(de6 de6Var, iz8 iz8Var, int i, int i2, long j, long j2, int i3) {
        jz8 jz8Var = new jz8();
        iz8Var.mo5389j(i, jz8Var);
        s45 s45Var = jz8Var.f17078b;
        ac6 ac6Var = de6Var.f5994c.f275a;
        ac6 ac6Var2 = new ac6(null, i, s45Var, null, i2, j, j2, ac6Var.f525h, ac6Var.f526i);
        a68 a68Var = de6Var.f5994c;
        return m9153u(de6Var, iz8Var, ac6Var2, new a68(ac6Var2, a68Var.f276b, SystemClock.elapsedRealtime(), a68Var.f278d, a68Var.f279e, a68Var.f280f, a68Var.f281g, a68Var.f282h, a68Var.f283i, a68Var.f284j), i3);
    }

    /* JADX INFO: renamed from: u */
    public static de6 m9153u(de6 de6Var, kz8 kz8Var, ac6 ac6Var, a68 a68Var, int i) {
        a68 a68Var2;
        i69 i69Var;
        b79 b79Var;
        t86 t86Var = de6Var.f5992a;
        int i2 = de6Var.f5993b;
        a68 a68Var3 = de6Var.f5994c;
        x86 x86Var = de6Var.f5998g;
        int i3 = de6Var.f5999h;
        boolean z = de6Var.f6000i;
        int i4 = de6Var.f6002k;
        nj9 nj9Var = de6Var.f6003l;
        w45 w45Var = de6Var.f6004m;
        float f = de6Var.f6005n;
        float f2 = de6Var.f6006o;
        int i5 = de6Var.f6007p;
        k90 k90Var = de6Var.f6008q;
        rt1 rt1Var = de6Var.f6009r;
        f52 f52Var = de6Var.f6010s;
        int i6 = de6Var.f6011t;
        boolean z2 = de6Var.f6012u;
        boolean z3 = de6Var.f6013v;
        int i7 = de6Var.f6014w;
        boolean z4 = de6Var.f6015x;
        boolean z5 = de6Var.f6016y;
        int i8 = de6Var.f6017z;
        int i9 = de6Var.f5985A;
        w45 w45Var2 = de6Var.f5986B;
        long j = de6Var.f5987C;
        long j2 = de6Var.f5988D;
        long j3 = de6Var.f5989E;
        b79 b79Var2 = de6Var.f5990F;
        i69 i69Var2 = de6Var.f5991G;
        ac6 ac6Var2 = a68Var3.f275a;
        if (!kz8Var.m6432l()) {
            a68Var2 = a68Var;
            i69Var = i69Var2;
            b79Var = b79Var2;
            boolean z6 = a68Var2.f275a.f519b < kz8Var.mo4336k();
            du4.m2560t(z6);
            return new de6(t86Var, i2, a68Var2, ac6Var2, ac6Var, i, x86Var, i3, z, nj9Var, kz8Var, i4, w45Var, f, f2, k90Var, i5, rt1Var, f52Var, i6, z2, z3, i7, i8, i9, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
        }
        a68Var2 = a68Var;
        i69Var = i69Var2;
        b79Var = b79Var2;
        du4.m2560t(z6);
        return new de6(t86Var, i2, a68Var2, ac6Var2, ac6Var, i, x86Var, i3, z, nj9Var, kz8Var, i4, w45Var, f, f2, k90Var, i5, rt1Var, f52Var, i6, z2, z3, i7, i8, i9, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
    }

    /* JADX INFO: renamed from: z */
    public static void m9154z(kz8 kz8Var, ArrayList arrayList, ArrayList arrayList2) {
        for (int i = 0; i < arrayList.size(); i++) {
            jz8 jz8Var = (jz8) arrayList.get(i);
            int i2 = jz8Var.f17088l;
            int i3 = jz8Var.f17089m;
            if (i2 == -1 || i3 == -1) {
                jz8Var.f17088l = arrayList2.size();
                jz8Var.f17089m = arrayList2.size();
                hz8 hz8Var = new hz8();
                hz8Var.m4806a(null, null, i, -9223372036854775807L, 0L, C0530o9.f25002f, true);
                arrayList2.add(hz8Var);
            } else {
                jz8Var.f17088l = arrayList2.size();
                jz8Var.f17089m = (i3 - i2) + arrayList2.size();
                while (i2 <= i3) {
                    hz8 hz8Var2 = new hz8();
                    kz8Var.mo5387e(i2, hz8Var2, false);
                    hz8Var2.f13554c = i;
                    arrayList2.add(hz8Var2);
                    i2++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m9155A() {
        dq3 dq3Var = this.f29886C;
        if (this.f29906o) {
            return;
        }
        this.f29906o = true;
        this.f29905n = null;
        this.f29904m.removeCallbacksAndMessages(null);
        m9166b();
        dz3 dz3Var = this.f29901j;
        Handler handler = (Handler) dz3Var.f6937j;
        if (handler.hasMessages(1)) {
            dz3Var.m2700l();
        }
        handler.removeCallbacksAndMessages(null);
        this.f29886C = null;
        if (dq3Var != null && dq3Var.asBinder().isBinderAlive()) {
            int iM11607e = this.f29893b.m11607e();
            try {
                dq3Var.asBinder().unlinkToDeath(this.f29898g, 0);
                dq3Var.mo1268c0(this.f29894c, iM11607e);
            } catch (RemoteException unused) {
            }
        }
        this.f29900i.m542d();
        wo2 wo2Var = this.f29893b;
        u25 u25Var = new u25(this, (byte) 1);
        synchronized (wo2Var.f39036c) {
            String str = fh9.f9454a;
            Looper looperMyLooper = Looper.myLooper();
            looperMyLooper.getClass();
            Handler handler2 = new Handler(looperMyLooper, null);
            wo2Var.f39039f = handler2;
            wo2Var.f39038e = u25Var;
            if (((n00) wo2Var.f39037d).isEmpty()) {
                wo2Var.m11608f();
            } else {
                handler2.postDelayed(new RunnableC0001a0(wo2Var, (byte) 19), 30000L);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m9156B(int i, int i2) {
        int iMo4336k = this.f29907p.f6001j.mo4336k();
        int iMin = Math.min(i2, iMo4336k);
        if (i >= iMo4336k || i == iMin || iMo4336k == 0) {
            return;
        }
        boolean z = m9149j(this.f29907p) >= i && m9149j(this.f29907p) < iMin;
        de6 de6VarM9151s = m9151s(this.f29907p, i, iMin, false, m9173k(), m9172i());
        int i3 = this.f29907p.f5994c.f275a.f519b;
        m9164L(de6VarM9151s, 0, null, z ? 4 : null, i3 >= i && i3 < iMin ? 3 : null);
    }

    /* JADX INFO: renamed from: C */
    public final void m9157C(int i, int i2, List list) {
        Integer num;
        Integer num2;
        int iMo4336k = this.f29907p.f6001j.mo4336k();
        if (i > iMo4336k) {
            return;
        }
        if (this.f29907p.f6001j.m6432l()) {
            m9161I(list, -1, -9223372036854775807L, false);
            return;
        }
        int iMin = Math.min(i2, iMo4336k);
        de6 de6VarM9151s = m9151s(m9150r(this.f29907p, iMin, list, m9173k(), m9172i()), i, iMin, true, m9173k(), m9172i());
        int i3 = this.f29907p.f5994c.f275a.f519b;
        if (i3 >= i && i3 < iMin) {
            num = 4;
            num2 = 3;
        } else {
            num = null;
            num2 = null;
        }
        m9164L(de6VarM9151s, 0, null, num, num2);
    }

    /* JADX INFO: renamed from: F */
    public final void m9158F(int i, long j) {
        int i2;
        int i3;
        de6 de6VarM9153u;
        kz8 kz8Var = this.f29907p.f6001j;
        if (kz8Var.m6432l() || i < kz8Var.mo4336k()) {
            de6 de6Var = this.f29907p;
            if (de6Var.f5994c.f276b) {
                return;
            }
            de6 de6VarM2358f = de6Var.m2358f(de6Var.f5985A == 1 ? 1 : 2, de6Var.f5992a);
            d04 d04VarM9175m = m9175m(kz8Var, i, j);
            if (d04VarM9175m == null) {
                long j2 = j != -9223372036854775807L ? j : 0L;
                i2 = 1;
                i3 = 2;
                ac6 ac6Var = new ac6(null, i, null, null, i, j2, j2, -1, -1);
                de6 de6Var2 = this.f29907p;
                kz8 kz8Var2 = de6Var2.f6001j;
                boolean z = this.f29907p.f5994c.f276b;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                a68 a68Var = this.f29907p.f5994c;
                de6VarM9153u = m9153u(de6Var2, kz8Var2, ac6Var, new a68(ac6Var, z, jElapsedRealtime, a68Var.f278d, j == -9223372036854775807L ? 0L : j, 0, 0L, a68Var.f282h, a68Var.f283i, j == -9223372036854775807L ? 0L : j), 1);
            } else {
                i2 = 1;
                i3 = 2;
                a68 a68Var2 = de6VarM2358f.f5994c;
                ac6 ac6Var2 = a68Var2.f275a;
                ac6 ac6Var3 = a68Var2.f275a;
                int i4 = ac6Var2.f522e;
                int i5 = d04VarM9175m.f5320i;
                hz8 hz8Var = new hz8();
                kz8Var.mo5387e(i4, hz8Var, false);
                hz8 hz8Var2 = new hz8();
                kz8Var.mo5387e(i5, hz8Var2, false);
                boolean z2 = i4 != i5;
                long j3 = d04VarM9175m.f5321j;
                long jM3528c = fh9.m3528c(m9173k()) - hz8Var.f13556e;
                if (z2 || j3 != jM3528c) {
                    du4.m2560t(ac6Var3.f525h == -1);
                    ac6 ac6Var4 = new ac6(null, hz8Var.f13554c, ac6Var3.f520c, null, i4, fh9.m3535j(hz8Var.f13556e + jM3528c), fh9.m3535j(hz8Var.f13556e + jM3528c), -1, -1);
                    kz8Var.mo5387e(i5, hz8Var2, false);
                    jz8 jz8Var = new jz8();
                    kz8Var.mo5389j(hz8Var2.f13554c, jz8Var);
                    long jM3535j = fh9.m3535j(hz8Var2.f13556e + j3);
                    ac6 ac6Var5 = new ac6(null, hz8Var2.f13554c, jz8Var.f17078b, null, i5, jM3535j, jM3535j, -1, -1);
                    de6 de6VarM2360h = de6VarM2358f.m2360h(1, ac6Var4, ac6Var5);
                    if (z2 || j3 < jM3528c) {
                        de6VarM2358f = de6VarM2360h.m2362j(new a68(ac6Var5, false, SystemClock.elapsedRealtime(), fh9.m3535j(jz8Var.f17087k), jM3535j, j15.m5453i(jM3535j, fh9.m3535j(jz8Var.f17087k)), 0L, -9223372036854775807L, -9223372036854775807L, jM3535j));
                    } else {
                        long jMax = Math.max(0L, fh9.m3528c(de6VarM2360h.f5994c.f281g) - (j3 - jM3528c));
                        long jM3535j2 = fh9.m3535j(hz8Var2.f13556e + j3 + jMax);
                        de6VarM2358f = de6VarM2360h.m2362j(new a68(ac6Var5, false, SystemClock.elapsedRealtime(), fh9.m3535j(jz8Var.f17087k), jM3535j2, j15.m5453i(jM3535j2, fh9.m3535j(jz8Var.f17087k)), fh9.m3535j(jMax), -9223372036854775807L, -9223372036854775807L, jM3535j2));
                    }
                }
                de6VarM9153u = de6VarM2358f;
            }
            a68 a68Var3 = de6VarM9153u.f5994c;
            int i6 = (this.f29907p.f6001j.m6432l() || a68Var3.f275a.f519b == this.f29907p.f5994c.f275a.f519b) ? 0 : i2;
            if (i6 == 0 && a68Var3.f275a.f523f == this.f29907p.f5994c.f275a.f523f) {
                return;
            }
            m9164L(de6VarM9153u, null, null, Integer.valueOf(i2), i6 != 0 ? Integer.valueOf(i3) : null);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m9159G(long j) {
        long jM9173k = m9173k() + j;
        long j2 = this.f29907p.f5994c.f278d;
        if (j2 != -9223372036854775807L) {
            jM9173k = Math.min(jM9173k, j2);
        }
        m9158F(m9149j(this.f29907p), Math.max(jM9173k, 0L));
    }

    /* JADX INFO: renamed from: H */
    public final up4 m9160H(final w58 w58Var, final Bundle bundle) {
        if (m9177o() < 7) {
            final byte b = 0;
            return m9171h(w58Var, new p35(this) { // from class: w25

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ r35 f38034j;

                {
                    this.f38034j = this;
                }

                @Override // p000.p35
                /* JADX INFO: renamed from: b */
                public final void mo92b(dq3 dq3Var, int i) {
                    byte b2 = b;
                    w58 w58Var2 = w58Var;
                    r35 r35Var = this.f38034j;
                    switch (b2) {
                        case 0:
                            dq3Var.mo1280k0(r35Var.f29894c, i, w58Var2.m11396b(), bundle);
                            break;
                        default:
                            dq3Var.mo1287p(r35Var.f29894c, i, w58Var2.m11396b(), bundle, false);
                            break;
                    }
                }
            });
        }
        if (m9177o() < 7) {
            return m9160H(w58Var, bundle);
        }
        final byte b2 = 1;
        return m9171h(w58Var, new p35(this) { // from class: w25

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ r35 f38034j;

            {
                this.f38034j = this;
            }

            @Override // p000.p35
            /* JADX INFO: renamed from: b */
            public final void mo92b(dq3 dq3Var, int i) {
                byte b3 = b2;
                w58 w58Var2 = w58Var;
                r35 r35Var = this.f38034j;
                switch (b3) {
                    case 0:
                        dq3Var.mo1280k0(r35Var.f29894c, i, w58Var2.m11396b(), bundle);
                        break;
                    default:
                        dq3Var.mo1287p(r35Var.f29894c, i, w58Var2.m11396b(), bundle, false);
                        break;
                }
            }
        });
    }

    /* JADX INFO: renamed from: I */
    public final void m9161I(List list, int i, long j, boolean z) {
        int iMo5384a;
        boolean z2;
        long j2;
        ac6 ac6Var;
        a68 a68Var;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (i2 < list.size()) {
            s45 s45Var = (s45) list.get(i2);
            int i3 = mj4.f22315a;
            jz8 jz8Var = new jz8();
            int i4 = i2;
            jz8Var.m5908a(0, s45Var, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, i4, i4, 0L);
            arrayList.add(jz8Var);
            hz8 hz8Var = new hz8();
            hz8Var.m4806a(null, null, i4, -9223372036854775807L, 0L, C0530o9.f25002f, true);
            arrayList2.add(hz8Var);
            i2 = i4 + 1;
        }
        iz8 iz8VarM9148d = m9148d(arrayList, arrayList2);
        fl7 fl7Var = iz8VarM9148d.f15442e;
        if (!iz8VarM9148d.m6432l() && i >= fl7Var.f9572l) {
            throw new ia1();
        }
        if (z) {
            iMo5384a = iz8VarM9148d.m6432l() ? 0 : iz8VarM9148d.mo5384a(this.f29907p.f6000i);
            z2 = false;
            j2 = -9223372036854775807L;
        } else if (i == -1) {
            ac6 ac6Var2 = this.f29907p.f5994c.f275a;
            int i5 = ac6Var2.f519b;
            long j3 = ac6Var2.f523f;
            if (iz8VarM9148d.m6432l() || i5 < fl7Var.f9572l) {
                z2 = false;
                j2 = j3;
                iMo5384a = i5;
            } else {
                iMo5384a = iz8VarM9148d.mo5384a(this.f29907p.f6000i);
                j2 = -9223372036854775807L;
                z2 = true;
            }
        } else {
            iMo5384a = i;
            z2 = false;
            j2 = j;
        }
        d04 d04VarM9175m = m9175m(iz8VarM9148d, iMo5384a, j2);
        if (d04VarM9175m == null) {
            long j4 = j2 == -9223372036854775807L ? 0L : j2;
            ac6Var = new ac6(null, iMo5384a, null, null, iMo5384a, j4, j4, -1, -1);
            a68Var = new a68(ac6Var, false, SystemClock.elapsedRealtime(), -9223372036854775807L, j2 == -9223372036854775807L ? 0L : j2, 0, 0L, -9223372036854775807L, -9223372036854775807L, j2 == -9223372036854775807L ? 0L : j2);
        } else {
            long j5 = d04VarM9175m.f5321j;
            ac6Var = new ac6(null, iMo5384a, (s45) list.get(iMo5384a), null, d04VarM9175m.f5320i, fh9.m3535j(j5), fh9.m3535j(j5), -1, -1);
            a68Var = new a68(ac6Var, false, SystemClock.elapsedRealtime(), -9223372036854775807L, fh9.m3535j(j5), 0, 0L, -9223372036854775807L, -9223372036854775807L, fh9.m3535j(j5));
        }
        de6 de6VarM9153u = m9153u(this.f29907p, iz8VarM9148d, ac6Var, a68Var, 4);
        int i6 = de6VarM9153u.f5985A;
        if (iMo5384a != -1 && i6 != 1) {
            i6 = (iz8VarM9148d.m6432l() || z2) ? 4 : 2;
        }
        de6 de6VarM2358f = de6VarM9153u.m2358f(i6, this.f29907p.f5992a);
        m9164L(de6VarM2358f, 0, null, !this.f29907p.f6001j.m6432l() ? 4 : null, (this.f29907p.f6001j.m6432l() && de6VarM2358f.f6001j.m6432l()) ? null : 3);
    }

    /* JADX INFO: renamed from: J */
    public final void m9162J(boolean z) {
        de6 de6Var = this.f29907p;
        int i = de6Var.f6017z;
        int i2 = i == 1 ? 0 : i;
        if (de6Var.f6013v == z && i == i2) {
            return;
        }
        this.f29888E = j15.m5462r(de6Var, this.f29888E, this.f29889F, this.f29892a.f18999n);
        this.f29889F = SystemClock.elapsedRealtime();
        m9164L(this.f29907p.m2356d(1, i2, z), null, 1, null, null);
    }

    /* JADX INFO: renamed from: K */
    public final void m9163K(Surface surface, int i, int i2) {
        if (m9178p()) {
            if (m9177o() >= 8) {
                m9170g(new n35(this, surface, i, i2, (byte) 1));
            } else {
                m9170g(new rg1(this, surface, (byte) 5));
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m9164L(de6 de6Var, Integer num, Integer num2, Integer num3, Integer num4) {
        de6 de6Var2 = this.f29907p;
        this.f29907p = de6Var;
        m9181w(de6Var2, de6Var, num, num2, num3, num4);
    }

    /* JADX INFO: renamed from: a */
    public final void m9165a(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        if (this.f29907p.f6001j.m6432l()) {
            m9161I(list, -1, -9223372036854775807L, false);
        } else {
            m9164L(m9150r(this.f29907p, Math.min(i, this.f29907p.f6001j.mo4336k()), list, m9173k(), m9172i()), 0, null, null, this.f29907p.f6001j.m6432l() ? 3 : null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9166b() {
        o85 o85Var = this.f29884A;
        if (o85Var != null) {
            o85Var.removeCallback(this.f29899h);
            this.f29884A = null;
        }
        if (this.f29917z != null) {
            this.f29917z = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        if (r7.f40069a.m7340a(25, 33, 26, 34) == false) goto L11;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p000.xb6 m9167c(p000.xb6 r7, p000.xb6 r8) {
        /*
            r6 = this;
            xb6 r7 = p000.j15.m5464t(r7, r8)
            de6 r6 = r6.f29907p
            f52 r6 = r6.f6010s
            int r6 = r6.f8838a
            if (r6 != 0) goto Le
            r6 = 1
            goto Lf
        Le:
            r6 = 0
        Lf:
            r8 = 32
            boolean r0 = r7.m12077a(r8)
            r1 = 34
            r2 = 26
            r3 = 33
            r4 = 25
            if (r0 == 0) goto L2e
            if (r6 == 0) goto L2d
            int[] r0 = new int[]{r4, r3, r2, r1}
            mw2 r5 = r7.f40069a
            boolean r0 = r5.m7340a(r0)
            if (r0 != 0) goto L2e
        L2d:
            return r7
        L2e:
            wb6 r0 = new wb6
            r0.<init>(r7)
            xa1 r7 = r0.f38472a
            r7.m11993a(r8)
            r0.m11453c(r4, r6)
            r0.m11453c(r3, r6)
            r0.m11453c(r2, r6)
            r0.m11453c(r1, r6)
            xb6 r6 = r0.m11452b()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.r35.m9167c(xb6, xb6):xb6");
    }

    /* JADX INFO: renamed from: e */
    public final up4 m9168e(dq3 dq3Var, p35 p35Var, boolean z) {
        MediaController mediaController;
        if (dq3Var == null) {
            return AbstractC0021ak.m351t(new b68(-4));
        }
        if (Build.VERSION.SDK_INT >= 31 && (mediaController = this.f29887D) != null) {
            mediaController.getTransportControls().sendCustomAction("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST", (Bundle) null);
        }
        b68 b68Var = new b68(1);
        wo2 wo2Var = this.f29893b;
        c48 c48VarM11606d = wo2Var.m11606d(b68Var);
        int i = c48VarM11606d.f3703p;
        p00 p00Var = this.f29902k;
        if (z) {
            if (p00Var.isEmpty()) {
                this.f29890G = this.f29907p;
            }
            p00Var.add(Integer.valueOf(i));
        }
        try {
            p35Var.mo92b(dq3Var, i);
            return c48VarM11606d;
        } catch (RemoteException e) {
            C0863x8.m11954b0("MCImplBase", "Cannot connect to the service or the session is gone", e);
            p00Var.remove(Integer.valueOf(i));
            wo2Var.m11609g(i, new b68(-100));
            return c48VarM11606d;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m9169f(p35 p35Var) {
        dz3 dz3Var = this.f29901j;
        Handler handler = (Handler) dz3Var.f6937j;
        if (((r35) dz3Var.f6938k).f29886C != null && !handler.hasMessages(1)) {
            handler.sendEmptyMessage(1);
        }
        m9168e(this.f29886C, p35Var, true);
    }

    /* JADX INFO: renamed from: g */
    public final void m9170g(p35 p35Var) {
        dz3 dz3Var = this.f29901j;
        Handler handler = (Handler) dz3Var.f6937j;
        if (((r35) dz3Var.f6938k).f29886C != null && !handler.hasMessages(1)) {
            handler.sendEmptyMessage(1);
        }
        up4 up4VarM9168e = m9168e(this.f29886C, p35Var, true);
        try {
            mj4.m7202e(up4VarM9168e);
        } catch (ExecutionException e) {
            throw new IllegalStateException(e);
        } catch (TimeoutException e2) {
            if (up4VarM9168e instanceof c48) {
                int i = ((c48) up4VarM9168e).f3703p;
                this.f29902k.remove(Integer.valueOf(i));
                this.f29893b.m11609g(i, new b68(-1));
            }
            C0863x8.m11954b0("MCImplBase", "Synchronous command takes too long on the session side.", e2);
        }
    }

    /* JADX INFO: renamed from: h */
    public final up4 m9171h(w58 w58Var, p35 p35Var) {
        dq3 dq3Var;
        int i = w58Var.f38261a;
        String str = w58Var.f38262b;
        du4.m2555o(i == 0);
        if (this.f29913v.f39776a.contains(w58Var) || kd1.m6180l(str)) {
            dq3Var = this.f29886C;
        } else {
            C0863x8.m11952a0("MCImplBase", "Controller isn't allowed to call custom session command:".concat(str));
            dq3Var = null;
        }
        return m9168e(dq3Var, p35Var, false);
    }

    /* JADX INFO: renamed from: i */
    public final long m9172i() {
        a68 a68Var = this.f29907p.f5994c;
        return !a68Var.f276b ? m9173k() : a68Var.f275a.f524g;
    }

    /* JADX INFO: renamed from: k */
    public final long m9173k() {
        long jM5462r = j15.m5462r(this.f29907p, this.f29888E, this.f29889F, this.f29892a.f18999n);
        this.f29888E = jM5462r;
        return jM5462r;
    }

    /* JADX INFO: renamed from: l */
    public final int m9174l() {
        if (this.f29907p.f6001j.m6432l()) {
            return -1;
        }
        de6 de6Var = this.f29907p;
        kz8 kz8Var = de6Var.f6001j;
        int iM9149j = m9149j(de6Var);
        de6 de6Var2 = this.f29907p;
        int i = de6Var2.f5999h;
        if (i == 1) {
            i = 0;
        }
        return kz8Var.mo5386d(iM9149j, i, de6Var2.f6000i);
    }

    /* JADX INFO: renamed from: m */
    public final d04 m9175m(kz8 kz8Var, int i, long j) {
        if (kz8Var.m6432l()) {
            return null;
        }
        jz8 jz8Var = new jz8();
        hz8 hz8Var = new hz8();
        if (i == -1 || i >= kz8Var.mo4336k()) {
            i = kz8Var.mo5384a(this.f29907p.f6000i);
            j = fh9.m3535j(kz8Var.mo5389j(i, jz8Var).f17086j);
        }
        long jM3528c = fh9.m3528c(j);
        du4.m2556p(i, kz8Var.mo4336k());
        kz8Var.mo5389j(i, jz8Var);
        if (jM3528c == -9223372036854775807L) {
            jM3528c = jz8Var.f17086j;
            if (jM3528c == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = jz8Var.f17088l;
        kz8Var.mo5387e(i2, hz8Var, false);
        while (i2 < jz8Var.f17089m && hz8Var.f13556e != jM3528c) {
            int i3 = i2 + 1;
            if (kz8Var.mo5387e(i3, hz8Var, false).f13556e > jM3528c) {
                break;
            }
            i2 = i3;
        }
        kz8Var.mo5387e(i2, hz8Var, false);
        return new d04(i2, jM3528c - hz8Var.f13556e);
    }

    /* JADX INFO: renamed from: n */
    public final int m9176n() {
        if (this.f29907p.f6001j.m6432l()) {
            return -1;
        }
        de6 de6Var = this.f29907p;
        kz8 kz8Var = de6Var.f6001j;
        int iM9149j = m9149j(de6Var);
        de6 de6Var2 = this.f29907p;
        int i = de6Var2.f5999h;
        if (i == 1) {
            i = 0;
        }
        return kz8Var.mo5388h(iM9149j, i, de6Var2.f6000i);
    }

    /* JADX INFO: renamed from: o */
    public final int m9177o() {
        c68 c68Var = this.f29905n;
        c68Var.getClass();
        return c68Var.f3776a.f5602c;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m9178p() {
        return this.f29886C != null;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m9179q(int i) {
        if (this.f29916y.m12077a(i)) {
            return true;
        }
        C0863x8.m11952a0("MCImplBase", "Controller isn't allowed to call command= " + i);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX INFO: renamed from: v */
    public final void m9180v(int i, int i2, int i3) {
        int i4;
        int i5;
        kz8 kz8Var = this.f29907p.f6001j;
        int iMo4336k = kz8Var.mo4336k();
        int iMin = Math.min(i2, iMo4336k);
        int i6 = iMin - i;
        int iMin2 = Math.min(i3, iMo4336k - i6);
        if (i >= iMo4336k || i == iMin || i == iMin2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i7 = 0; i7 < iMo4336k; i7++) {
            arrayList.add(kz8Var.mo5389j(i7, new jz8()));
        }
        String str = fh9.f9454a;
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i8 = i6 - 1; i8 >= 0; i8--) {
            arrayDeque.addFirst(arrayList.remove(i + i8));
        }
        arrayList.addAll(Math.min(iMin2, arrayList.size()), arrayDeque);
        m9154z(kz8Var, arrayList, arrayList2);
        iz8 iz8VarM9148d = m9148d(arrayList, arrayList2);
        if (iz8VarM9148d.m6432l()) {
            return;
        }
        int iM9149j = m9149j(this.f29907p);
        if (iM9149j < i || iM9149j >= iMin) {
            if (iMin <= iM9149j) {
                if (iMin2 > iM9149j) {
                    i4 = iM9149j - i6;
                } else {
                    i5 = iM9149j;
                }
            } else if (iMin2 <= iM9149j) {
                i4 = iM9149j + i6;
            } else {
                i5 = iM9149j;
            }
            jz8 jz8Var = new jz8();
            int i9 = this.f29907p.f5994c.f275a.f522e - kz8Var.mo5389j(iM9149j, jz8Var).f17088l;
            iz8VarM9148d.mo5389j(i5, jz8Var);
            m9164L(m9152t(this.f29907p, iz8VarM9148d, i5, jz8Var.f17088l + i9, m9173k(), m9172i(), 5), 0, null, null, null);
        }
        i4 = (iM9149j - i) + iMin2;
        i5 = i4;
        jz8 jz8Var2 = new jz8();
        int i10 = this.f29907p.f5994c.f275a.f522e - kz8Var.mo5389j(iM9149j, jz8Var2).f17088l;
        iz8VarM9148d.mo5389j(i5, jz8Var2);
        m9164L(m9152t(this.f29907p, iz8VarM9148d, i5, jz8Var2.f17088l + i10, m9173k(), m9172i(), 5), 0, null, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0097  */
    /* JADX INFO: renamed from: w */
    public final void m9181w(de6 de6Var, final de6 de6Var2, final Integer num, final Integer num2, final Integer num3, Integer num4) {
        final byte b = 0;
        aq4 aq4Var = this.f29900i;
        if (num != null) {
            aq4Var.m541c(0, new xp4() { // from class: i35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b2 = b;
                    Integer num5 = num;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b2) {
                        case 0:
                            zb6Var.mo1483z(de6Var3.f6001j, num5.intValue());
                            break;
                        case 1:
                            zb6Var.mo1479v(num5.intValue(), de6Var3.f5995d, de6Var3.f5996e);
                            break;
                        default:
                            zb6Var.mo1467j(num5.intValue(), de6Var3.f6013v);
                            break;
                    }
                }
            });
        }
        final byte b2 = 1;
        if (num3 != null) {
            aq4Var.m541c(11, new xp4() { // from class: i35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b3 = b2;
                    Integer num5 = num3;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b3) {
                        case 0:
                            zb6Var.mo1483z(de6Var3.f6001j, num5.intValue());
                            break;
                        case 1:
                            zb6Var.mo1479v(num5.intValue(), de6Var3.f5995d, de6Var3.f5996e);
                            break;
                        default:
                            zb6Var.mo1467j(num5.intValue(), de6Var3.f6013v);
                            break;
                    }
                }
            });
        }
        s45 s45VarM2369r = de6Var2.m2369r();
        final byte b3 = 9;
        if (num4 != null) {
            aq4Var.m541c(1, new rg1(s45VarM2369r, num4, (byte) 9));
        }
        t86 t86Var = de6Var.f5992a;
        final t86 t86Var2 = de6Var2.f5992a;
        final byte b4 = 10;
        if (t86Var != t86Var2) {
            if (t86Var == null) {
                aq4Var.m541c(10, new xp4() { // from class: k35
                    @Override // p000.xp4
                    /* JADX INFO: renamed from: c */
                    public final void mo843c(Object obj) {
                        byte b5 = b;
                        t86 t86Var3 = t86Var2;
                        zb6 zb6Var = (zb6) obj;
                        switch (b5) {
                            case 0:
                                zb6Var.mo1476s(t86Var3);
                                break;
                            default:
                                zb6Var.mo1474q(t86Var3);
                                break;
                        }
                    }
                });
                if (t86Var2 != null) {
                    aq4Var.m541c(10, new xp4() { // from class: k35
                        @Override // p000.xp4
                        /* JADX INFO: renamed from: c */
                        public final void mo843c(Object obj) {
                            byte b5 = b2;
                            t86 t86Var3 = t86Var2;
                            zb6 zb6Var = (zb6) obj;
                            switch (b5) {
                                case 0:
                                    zb6Var.mo1476s(t86Var3);
                                    break;
                                default:
                                    zb6Var.mo1474q(t86Var3);
                                    break;
                            }
                        }
                    });
                }
            } else if (t86Var != t86Var2) {
                if (t86Var2 != null) {
                    Throwable cause = t86Var.getCause();
                    Throwable cause2 = t86Var2.getCause();
                    if (cause == null ? cause2 != null : !(cause2 != null && Objects.equals(cause.getMessage(), cause2.getMessage()) && cause.getClass().equals(cause2.getClass()))) {
                        aq4Var.m541c(10, new xp4() { // from class: k35
                            @Override // p000.xp4
                            /* JADX INFO: renamed from: c */
                            public final void mo843c(Object obj) {
                                byte b5 = b;
                                t86 t86Var3 = t86Var2;
                                zb6 zb6Var = (zb6) obj;
                                switch (b5) {
                                    case 0:
                                        zb6Var.mo1476s(t86Var3);
                                        break;
                                    default:
                                        zb6Var.mo1474q(t86Var3);
                                        break;
                                }
                            }
                        });
                        if (t86Var2 != null) {
                            aq4Var.m541c(10, new xp4() { // from class: k35
                                @Override // p000.xp4
                                /* JADX INFO: renamed from: c */
                                public final void mo843c(Object obj) {
                                    byte b5 = b2;
                                    t86 t86Var3 = t86Var2;
                                    zb6 zb6Var = (zb6) obj;
                                    switch (b5) {
                                        case 0:
                                            zb6Var.mo1476s(t86Var3);
                                            break;
                                        default:
                                            zb6Var.mo1474q(t86Var3);
                                            break;
                                    }
                                }
                            });
                        }
                    } else if (t86Var.f33540i != t86Var2.f33540i || !Objects.equals(t86Var.getMessage(), t86Var2.getMessage()) || t86Var.f33541j != t86Var2.f33541j) {
                        aq4Var.m541c(10, new xp4() { // from class: k35
                            @Override // p000.xp4
                            /* JADX INFO: renamed from: c */
                            public final void mo843c(Object obj) {
                                byte b5 = b;
                                t86 t86Var3 = t86Var2;
                                zb6 zb6Var = (zb6) obj;
                                switch (b5) {
                                    case 0:
                                        zb6Var.mo1476s(t86Var3);
                                        break;
                                    default:
                                        zb6Var.mo1474q(t86Var3);
                                        break;
                                }
                            }
                        });
                        if (t86Var2 != null) {
                            aq4Var.m541c(10, new xp4() { // from class: k35
                                @Override // p000.xp4
                                /* JADX INFO: renamed from: c */
                                public final void mo843c(Object obj) {
                                    byte b5 = b2;
                                    t86 t86Var3 = t86Var2;
                                    zb6 zb6Var = (zb6) obj;
                                    switch (b5) {
                                        case 0:
                                            zb6Var.mo1476s(t86Var3);
                                            break;
                                        default:
                                            zb6Var.mo1474q(t86Var3);
                                            break;
                                    }
                                }
                            });
                        }
                    }
                } else {
                    aq4Var.m541c(10, new xp4() { // from class: k35
                        @Override // p000.xp4
                        /* JADX INFO: renamed from: c */
                        public final void mo843c(Object obj) {
                            byte b5 = b;
                            t86 t86Var3 = t86Var2;
                            zb6 zb6Var = (zb6) obj;
                            switch (b5) {
                                case 0:
                                    zb6Var.mo1476s(t86Var3);
                                    break;
                                default:
                                    zb6Var.mo1474q(t86Var3);
                                    break;
                            }
                        }
                    });
                    if (t86Var2 != null) {
                        aq4Var.m541c(10, new xp4() { // from class: k35
                            @Override // p000.xp4
                            /* JADX INFO: renamed from: c */
                            public final void mo843c(Object obj) {
                                byte b5 = b2;
                                t86 t86Var3 = t86Var2;
                                zb6 zb6Var = (zb6) obj;
                                switch (b5) {
                                    case 0:
                                        zb6Var.mo1476s(t86Var3);
                                        break;
                                    default:
                                        zb6Var.mo1474q(t86Var3);
                                        break;
                                }
                            }
                        });
                    }
                }
            }
        }
        final byte b5 = 18;
        final byte b6 = 2;
        if (!de6Var.f5990F.equals(de6Var2.f5990F)) {
            aq4Var.m541c(2, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b7 = b5;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b7) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        final byte b7 = 19;
        if (!de6Var.f5986B.equals(de6Var2.f5986B)) {
            aq4Var.m541c(14, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b8 = b7;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b8) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        final byte b8 = 20;
        final byte b9 = 3;
        if (de6Var.f6016y != de6Var2.f6016y) {
            aq4Var.m541c(3, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b10 = b8;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b10) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        final byte b10 = 21;
        final byte b11 = 4;
        if (de6Var.f5985A != de6Var2.f5985A) {
            aq4Var.m541c(4, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b12 = b10;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b12) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        final byte b12 = 5;
        if (num2 != null) {
            aq4Var.m541c(5, new xp4() { // from class: i35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b13 = b6;
                    Integer num5 = num2;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b13) {
                        case 0:
                            zb6Var.mo1483z(de6Var3.f6001j, num5.intValue());
                            break;
                        case 1:
                            zb6Var.mo1479v(num5.intValue(), de6Var3.f5995d, de6Var3.f5996e);
                            break;
                        default:
                            zb6Var.mo1467j(num5.intValue(), de6Var3.f6013v);
                            break;
                    }
                }
            });
        }
        final byte b13 = 6;
        if (de6Var.f6017z != de6Var2.f6017z) {
            aq4Var.m541c(6, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b14 = b;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b14) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        final byte b14 = 7;
        if (de6Var.f6015x != de6Var2.f6015x) {
            aq4Var.m541c(7, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b15 = b2;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b15) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        final byte b15 = 12;
        if (!de6Var.f5998g.equals(de6Var2.f5998g)) {
            aq4Var.m541c(12, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b16 = b6;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b16) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        final byte b16 = 8;
        if (de6Var.f5999h != de6Var2.f5999h) {
            aq4Var.m541c(8, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b17 = b9;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b17) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        if (de6Var.f6000i != de6Var2.f6000i) {
            aq4Var.m541c(9, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b17 = b11;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b17) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        final byte b17 = 15;
        if (!de6Var.f6004m.equals(de6Var2.f6004m)) {
            aq4Var.m541c(15, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b18 = b12;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b18) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        if (de6Var.f6005n != de6Var2.f6005n) {
            aq4Var.m541c(22, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b18 = b13;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b18) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        if (!de6Var.f6008q.equals(de6Var2.f6008q)) {
            aq4Var.m541c(20, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b18 = b14;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b18) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        if (de6Var.f6007p != de6Var2.f6007p) {
            aq4Var.m541c(21, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b18 = b16;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b18) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        if (!de6Var.f6009r.f31116a.equals(de6Var2.f6009r.f31116a)) {
            aq4Var.m541c(27, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b18 = b3;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b18) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
            aq4Var.m541c(27, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b18 = b4;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b18) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        if (!de6Var.f6010s.equals(de6Var2.f6010s)) {
            final byte b18 = 11;
            aq4Var.m541c(29, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b19 = b18;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b19) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        if (de6Var.f6011t != de6Var2.f6011t || de6Var.f6012u != de6Var2.f6012u) {
            aq4Var.m541c(30, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b19 = b15;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b19) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        if (!de6Var.f6003l.equals(de6Var2.f6003l)) {
            final byte b19 = 13;
            aq4Var.m541c(25, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b110 = b19;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b110) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        final byte b20 = 16;
        if (de6Var.f5987C != de6Var2.f5987C) {
            final byte b21 = 14;
            aq4Var.m541c(16, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b110 = b21;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b110) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        final byte b22 = 17;
        if (de6Var.f5988D != de6Var2.f5988D) {
            aq4Var.m541c(17, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b110 = b17;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b110) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        if (de6Var.f5989E != de6Var2.f5989E) {
            aq4Var.m541c(18, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b110 = b20;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b110) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        if (!de6Var.f5991G.equals(de6Var2.f5991G)) {
            aq4Var.m541c(19, new xp4() { // from class: j35
                @Override // p000.xp4
                /* JADX INFO: renamed from: c */
                public final void mo843c(Object obj) {
                    byte b110 = b22;
                    de6 de6Var3 = de6Var2;
                    zb6 zb6Var = (zb6) obj;
                    switch (b110) {
                        case 0:
                            zb6Var.mo1458a(de6Var3.f6017z);
                            break;
                        case 1:
                            zb6Var.mo1457I(de6Var3.f6015x);
                            break;
                        case 2:
                            zb6Var.mo1452D(de6Var3.f5998g);
                            break;
                        case 3:
                            zb6Var.mo1459b(de6Var3.f5999h);
                            break;
                        case 4:
                            zb6Var.mo1472o(de6Var3.f6000i);
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            zb6Var.mo1481x(de6Var3.f6004m);
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            zb6Var.mo1468k(de6Var3.f6005n);
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            zb6Var.mo1463f(de6Var3.f6008q);
                            break;
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            zb6Var.mo1470m(de6Var3.f6007p);
                            break;
                        case 9:
                            zb6Var.mo1450B(de6Var3.f6009r.f31116a);
                            break;
                        case 10:
                            zb6Var.mo1473p(de6Var3.f6009r);
                            break;
                        case 11:
                            zb6Var.mo1454F(de6Var3.f6010s);
                            break;
                        case 12:
                            zb6Var.mo1477t(de6Var3.f6011t, de6Var3.f6012u);
                            break;
                        case 13:
                            zb6Var.mo1464g(de6Var3.f6003l);
                            break;
                        case 14:
                            zb6Var.mo1478u(de6Var3.f5987C);
                            break;
                        case 15:
                            zb6Var.mo1482y(de6Var3.f5988D);
                            break;
                        case 16:
                            zb6Var.mo1455G(de6Var3.f5989E);
                            break;
                        case 17:
                            zb6Var.mo1465h(de6Var3.f5991G);
                            break;
                        case 18:
                            zb6Var.mo1475r(de6Var3.f5990F);
                            break;
                        case 19:
                            zb6Var.mo1480w(de6Var3.f5986B);
                            break;
                        case 20:
                            zb6Var.mo1466i(de6Var3.f6016y);
                            break;
                        default:
                            zb6Var.mo1471n(de6Var3.f5985A);
                            break;
                    }
                }
            });
        }
        aq4Var.m540b();
    }

    /* JADX INFO: renamed from: x */
    public final void m9182x(de6 de6Var, be6 be6Var) {
        de6 de6Var2;
        be6 be6Var2;
        if (m9178p()) {
            boolean z = m9177o() < 6;
            de6 de6Var3 = this.f29890G;
            if (de6Var3 != null) {
                xb6 xb6Var = this.f29916y;
                c68 c68Var = this.f29905n;
                c68Var.getClass();
                this.f29890G = j15.m5469y(de6Var3, de6Var, be6Var, xb6Var, z, c68Var);
                if (!this.f29902k.isEmpty()) {
                    return;
                }
                de6 de6Var4 = this.f29890G;
                be6 be6Var3 = be6.f2556c;
                this.f29890G = null;
                de6Var2 = de6Var4;
                be6Var2 = be6Var3;
            } else {
                de6Var2 = de6Var;
                be6Var2 = be6Var;
            }
            de6 de6Var5 = this.f29907p;
            xb6 xb6Var2 = this.f29916y;
            c68 c68Var2 = this.f29905n;
            c68Var2.getClass();
            de6 de6VarM5469y = j15.m5469y(de6Var5, de6Var2, be6Var2, xb6Var2, z, c68Var2);
            this.f29907p = de6VarM5469y;
            int i = de6VarM5469y.f5997f;
            kz8 kz8Var = de6VarM5469y.f6001j;
            ac6 ac6Var = de6VarM5469y.f5996e;
            Integer numValueOf = ((i == 1 || !(de6Var5.f6001j.m6432l() || kz8Var.m6432l())) && !(de6Var5.f5995d.equals(de6VarM5469y.f5995d) && de6Var5.f5996e.equals(ac6Var))) ? Integer.valueOf(de6VarM5469y.f5997f) : null;
            boolean zEquals = Objects.equals(de6Var5.m2369r(), de6VarM5469y.m2369r());
            Integer numValueOf2 = !zEquals ? Integer.valueOf(de6VarM5469y.f5993b) : null;
            if (zEquals && numValueOf != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 1)) {
                if (de6Var5.f5996e.f519b != ac6Var.f519b) {
                    numValueOf2 = Integer.valueOf(numValueOf.intValue() != 0 ? 2 : 1);
                } else if (de6Var5.f5999h != 0 && numValueOf.intValue() == 0 && de6Var5.f5995d.f525h == -1 && ac6Var.f525h == -1) {
                    numValueOf2 = 0;
                }
            }
            Integer numValueOf3 = !de6Var5.f6001j.equals(kz8Var) ? Integer.valueOf(de6VarM5469y.f6002k) : null;
            int i2 = de6Var5.f6014w;
            int i3 = de6VarM5469y.f6014w;
            m9181w(de6Var5, de6VarM5469y, numValueOf3, (i2 == i3 && de6Var5.f6013v == de6VarM5469y.f6013v) ? null : Integer.valueOf(i3), numValueOf, numValueOf2);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m9183y(int i, int i2) {
        gb8 gb8Var = this.f29885B;
        if (gb8Var.f10831a == i && gb8Var.f10832b == i2) {
            return;
        }
        this.f29885B = new gb8(i, i2);
        g35 g35Var = new g35(i, i2, (byte) 0);
        aq4 aq4Var = this.f29900i;
        aq4Var.m541c(24, g35Var);
        aq4Var.m540b();
    }
}
