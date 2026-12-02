package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vk1 implements p95, c95, qu6, InterfaceC0705sz, InterfaceC0789v8, tx0, lu7, oi9, fm7, gs5, yr5, wr5 {

    /* JADX INFO: renamed from: j */
    public static final Object f37205j = new Object();

    /* JADX INFO: renamed from: k */
    public static volatile vk1 f37206k;

    /* JADX INFO: renamed from: l */
    public static vk1 f37207l;

    /* JADX INFO: renamed from: i */
    public Object f37208i;

    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX WARN: Code duplicated, block: B:19:0x002d A[PHI: r9
  0x002d: PHI (r9v1 int) = (r9v0 int), (r9v3 int), (r9v4 int) binds: [B:5:0x0014, B:10:0x001d, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    public vk1(int[] iArr, float[] fArr, float[][] fArr2) {
        int i;
        int length = fArr.length - 1;
        C0742tz[][] c0742tzArr = new C0742tz[length][];
        int i2 = 1;
        int i3 = 1;
        int i4 = 0;
        while (i4 < length) {
            int i5 = iArr[i4];
            int i6 = 3;
            if (i5 == 0) {
                i = i6;
            } else if (i5 == 1) {
                i2 = 1;
                i = i2;
            } else {
                if (i5 != 2) {
                    if (i5 != 3) {
                        i6 = 4;
                        if (i5 != 4) {
                            i6 = 5;
                            if (i5 != 5) {
                                i = i3;
                            } else {
                                i = i6;
                            }
                        } else {
                            i = i6;
                        }
                    } else {
                        if (i2 != 1) {
                            i2 = 1;
                        }
                        i = i2;
                    }
                }
                i2 = 2;
                i = i2;
            }
            float[] fArr3 = fArr2[i4];
            int i7 = i4 + 1;
            float[] fArr4 = fArr2[i7];
            float f = fArr[i4];
            float f2 = fArr[i7];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            C0742tz[] c0742tzArr2 = new C0742tz[length2];
            int i8 = 0;
            while (i8 < length2) {
                int i9 = i8 << 1;
                C0742tz[] c0742tzArr3 = c0742tzArr2;
                int i10 = i8;
                int i11 = i9 + 1;
                c0742tzArr3[i10] = new C0742tz(i, f, f2, fArr3[i9], fArr3[i11], fArr4[i9], fArr4[i11]);
                i8 = i10 + 1;
                c0742tzArr2 = c0742tzArr3;
            }
            c0742tzArr[i4] = c0742tzArr2;
            i4 = i7;
            i3 = i;
        }
        this.f37208i = c0742tzArr;
    }

    /* JADX INFO: renamed from: z */
    public static vk1 m11046z() {
        if (f37206k == null) {
            synchronized (f37205j) {
                if (f37206k == null) {
                    f37206k = new vk1((byte) 0);
                }
            }
        }
        vk1 vk1Var = f37206k;
        tt4.m10387m(vk1Var);
        return vk1Var;
    }

    /* JADX INFO: renamed from: A */
    public final void m11047A(float f) {
        ((ArrayList) this.f37208i).add(new mz5(f));
    }

    /* JADX INFO: renamed from: B */
    public final void m11048B(float f) {
        ((ArrayList) this.f37208i).add(new uz5(f));
    }

    /* JADX INFO: renamed from: C */
    public final void m11049C(float f, float f2) {
        ((ArrayList) this.f37208i).add(new nz5(f, f2));
    }

    /* JADX INFO: renamed from: D */
    public final void m11050D(float f, float f2) {
        ((ArrayList) this.f37208i).add(new vz5(f, f2));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: E */
    public final Object m11051E(fg3 fg3Var, oz4 oz4Var, pn1 pn1Var) {
        gj3 gj3Var;
        if (pn1Var instanceof gj3) {
            gj3Var = (gj3) pn1Var;
            int i = gj3Var.f11207o;
            if ((i & Integer.MIN_VALUE) != 0) {
                gj3Var.f11207o = i - Integer.MIN_VALUE;
            } else {
                gj3Var = new gj3(this, pn1Var);
            }
        } else {
            gj3Var = new gj3(this, pn1Var);
        }
        Object objM812u = gj3Var.f11205m;
        int i2 = gj3Var.f11207o;
        if (i2 == 0) {
            yy4.m12769w(objM812u);
            EnumC0527o6 enumC0527o6 = fg3Var.f9349a;
            String str = fg3Var.f9350b;
            if (enumC0527o6 != EnumC0527o6.f24866j || nl8.m7654p0(str)) {
                return new nq7(new pk5(400, "Invalid track card", null, null, 12));
            }
            b0a b0aVar = (b0a) this.f37208i;
            String str2 = fg3Var.f9351c;
            gj3Var.f11204l = fg3Var;
            gj3Var.f11207o = 1;
            objM812u = b0aVar.m812u(str, str2, oz4Var, gj3Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM812u == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fg3Var = gj3Var.f11204l;
            yy4.m12769w(objM812u);
        }
        qq7 qq7Var = (qq7) objM812u;
        if (qq7Var instanceof pq7) {
            j39 j39Var = (j39) ((pq7) qq7Var).f27693a;
            C0563p5 c0563p5M3502a = fg3Var.m3502a();
            ri7 ri7Var = fg3Var.f9352d;
            return new pq7(new fj3(j39Var, c0563p5M3502a, ri7Var != null ? ri7Var.f30601a : null));
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX INFO: renamed from: F */
    public final void m11052F(float f, float f2) {
        ((ArrayList) this.f37208i).add(new oz5(f, f2));
    }

    /* JADX INFO: renamed from: G */
    public final void m11053G(float f, float f2) {
        ((ArrayList) this.f37208i).add(new wz5(f, f2));
    }

    /* JADX INFO: renamed from: H */
    public final h12 m11054H(d65 d65Var, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        long j;
        boolean z;
        long jM6842K;
        tu4 tu4Var = (tu4) this.f37208i;
        ArrayList arrayList = (ArrayList) d65Var.f5580j;
        tu4 tu4Var2 = new tu4(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            pt6 pt6Var = (pt6) arrayList.get(i);
            long j2 = pt6Var.f27855a;
            ot6 ot6Var = (ot6) tu4Var.m10406a(j2);
            if (ot6Var == null) {
                j = pt6Var.f27856b;
                jM6842K = pt6Var.f27858d;
                z = false;
            } else {
                long j3 = ot6Var.f26215a;
                j = j3;
                z = ot6Var.f26217c;
                jM6842K = viewTreeObserverOnGlobalLayoutListenerC0429lj.m6842K(ot6Var.f26216b);
            }
            long j4 = pt6Var.f27855a;
            int i2 = i;
            ArrayList arrayList2 = arrayList;
            int i3 = size;
            tu4Var2.m10408c(j4, new nt6(j4, pt6Var.f27856b, pt6Var.f27858d, pt6Var.f27859e, pt6Var.f27860f, j, jM6842K, z, pt6Var.f27861g, pt6Var.f27863i, pt6Var.f27864j, pt6Var.f27865k, pt6Var.f27866l, pt6Var.f27867m));
            boolean z2 = pt6Var.f27859e;
            if (z2) {
                tu4Var.m10408c(j2, new ot6(pt6Var.f27856b, pt6Var.f27857c, z2));
            } else {
                tu4Var.m10409d(j2);
            }
            i = i2 + 1;
            arrayList = arrayList2;
            size = i3;
        }
        return new h12(tu4Var2, d65Var, (byte) 2);
    }

    /* JADX INFO: renamed from: I */
    public final void m11055I(float f, float f2, float f3, float f4) {
        ((ArrayList) this.f37208i).add(new qz5(f, f2, f3, f4));
    }

    /* JADX INFO: renamed from: J */
    public final void m11056J(float f, float f2, float f3, float f4) {
        ((ArrayList) this.f37208i).add(new yz5(f, f2, f3, f4));
    }

    /* JADX INFO: renamed from: K */
    public final void m11057K() {
        kf5 kf5Var = (kf5) this.f37208i;
        s04 s04VarM7740D = nv4.m7740D(0, kf5Var.f17778k);
        int i = s04VarM7740D.f28185i;
        int i2 = s04VarM7740D.f28186j;
        if (i <= i2) {
            while (true) {
                ((gm1) kf5Var.f17776i[i]).f11467b.mo913k(dc9.f5870a);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        kf5Var.m6253g();
    }

    /* JADX INFO: renamed from: L */
    public final ArrayList m11058L(int i) {
        ArrayList arrayList = new ArrayList();
        mg4 mg4Var = (mg4) this.f37208i;
        nd8 nd8VarM4155c = gm7.m4155c();
        y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
        nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
        try {
            cg4 cg4Var = mg4Var.f22180b ? mg4Var.f22181c : (cg4) mg4Var.f22183e.getValue();
            if (cg4Var != null) {
                ak7 ak7Var = new ak7();
                ak7Var.f987i = 1;
                List list = (List) cg4Var.f4244k.mo37c(Integer.valueOf(i));
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ox5 ox5Var = (ox5) list.get(i2);
                    ak7Var = ak7Var;
                    arrayList.add(mg4Var.f22193o.m12144a(((Number) ox5Var.f26456i).intValue(), ((nl1) ox5Var.f26457j).f24018a, false, new C0437lr((ArrayList) null, ak7Var, list, i, cg4Var)));
                }
            }
            return arrayList;
        } finally {
            gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m11059M(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f37208i;
        if ((serviceConnection instanceof q3a) || !concurrentHashMap.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m11060N(float f) {
        ((ArrayList) this.f37208i).add(new b06(f));
    }

    /* JADX INFO: renamed from: O */
    public final void m11061O(float f) {
        ((ArrayList) this.f37208i).add(new a06(f));
    }

    /* JADX INFO: renamed from: P */
    public final boolean m11062P(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f37208i;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((lq9.m6968a(context).f36134a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof q3a) {
            return context.bindService(intent, serviceConnection, i);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean zBindService = context.bindService(intent, serviceConnection, i);
            if (zBindService) {
                return zBindService;
            }
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            return false;
        } catch (Throwable th) {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            throw th;
        }
    }

    @Override // p000.oi9, p000.li9
    /* JADX INFO: renamed from: a */
    public final boolean mo1727a() {
        return false;
    }

    @Override // p000.fm7
    public final void accept(Object obj, Object obj2) {
        vq8 vq8Var = (vq8) obj2;
        cz9 cz9Var = (cz9) ((iz9) obj).m1946h();
        er8 er8Var = (er8) this.f37208i;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(cz9Var.f41047f);
        int i = ly9.f20587a;
        if (er8Var == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            er8Var.writeToParcel(parcelObtain, 0);
        }
        try {
            cz9Var.f41046e.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            vq8Var.m11094b(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // p000.gs5
    /* JADX INFO: renamed from: b */
    public final void mo2861b(Object obj) {
        ((CountDownLatch) this.f37208i).countDown();
    }

    @Override // p000.p95
    /* JADX INFO: renamed from: c */
    public final void mo6359c(b95 b95Var, boolean z) {
        if (b95Var instanceof qm8) {
            ((qm8) b95Var).f29008v.mo984j().m977c(false);
        }
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: d */
    public final long mo1728d(AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return ((s58) this.f37208i).mo1728d(abstractC0476mt, abstractC0476mt2, abstractC0476mt3);
    }

    @Override // p000.InterfaceC0705sz
    /* JADX INFO: renamed from: e */
    public final Object mo799e(iy7 iy7Var, Float f, Float f2, ed8 ed8Var, hd8 hd8Var) {
        Object objM9746s = sd5.m9746s(iy7Var, f.floatValue(), C0860x5.m11848a(0.0f, f2.floatValue(), 28), (kz1) this.f37208i, ed8Var, hd8Var);
        return objM9746s == ap1.f1423i ? objM9746s : (C0070bt) objM9746s;
    }

    @Override // p000.c95
    /* JADX INFO: renamed from: f */
    public final void mo1631f(b95 b95Var, d95 d95Var) {
        ((g71) this.f37208i).f10657n.removeCallbacksAndMessages(b95Var);
    }

    @Override // p000.InterfaceC0789v8
    /* JADX INFO: renamed from: g */
    public final void mo2117g(Object obj) {
        C0752u8 c0752u8 = (C0752u8) obj;
        w23 w23Var = (w23) this.f37208i;
        s23 s23Var = (s23) w23Var.f37992F.pollLast();
        if (s23Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = s23Var.f31455i;
        int i = s23Var.f31456j;
        j23 j23VarM9597E = w23Var.f38005c.m9597E(str);
        if (j23VarM9597E != null) {
            j23VarM9597E.m5496o(i, c0752u8.f35264i, c0752u8.f35265j);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: h */
    public final AbstractC0476mt mo1729h(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return ((s58) this.f37208i).mo1729h(j, abstractC0476mt, abstractC0476mt2, abstractC0476mt3);
    }

    @Override // p000.tx0
    /* JADX INFO: renamed from: i */
    public final up4 mo3120i(Uri uri) {
        uri.getClass();
        up4 up4VarMo3120i = ((ev1) this.f37208i).mo3120i(uri);
        up4VarMo3120i.getClass();
        return up4VarMo3120i;
    }

    @Override // p000.lu7
    /* JADX INFO: renamed from: j */
    public final ku7 mo2698j(String str) {
        lo8 lo8Var = (lo8) this.f37208i;
        String databaseName = lo8Var.getDatabaseName();
        if (databaseName == null) {
            if (!str.equals(":memory:")) {
                fr2.m3611j(ml1.m7224l("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested."));
                return null;
            }
        } else if (!databaseName.equals(str) && !nl8.m7633F0('/', databaseName, databaseName).equals(nl8.m7633F0('/', str, str))) {
            fr2.m3611j(tc5.m10170m("This driver is configured to open a database named '", lo8Var.getDatabaseName(), "' but '", str, "' was requested."));
            return null;
        }
        return new ko8(lo8Var.mo6924E());
    }

    @Override // p000.qu6
    /* JADX INFO: renamed from: k */
    public final long mo2344k(t04 t04Var, long j, ce4 ce4Var, long j2) {
        long j3 = ((p04) ((w73) this.f37208i).mo240b()).f26552a;
        return (((long) mr9.m7299g(t04Var.f33180a + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), ce4Var == ce4.f4130i)) << 32) | (((long) mr9.m7299g(t04Var.f33181b + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true)) & 4294967295L);
    }

    @Override // p000.tx0
    /* JADX INFO: renamed from: l */
    public final up4 mo3122l(w45 w45Var) {
        ev1 ev1Var = (ev1) this.f37208i;
        w45Var.getClass();
        Uri uri = w45Var.f38176n;
        Bundle bundle = w45Var.f38161K;
        if (uri == null || bundle == null || !bundle.containsKey("com.skiy.lane.STANDARD_ARTWORK_URL")) {
            return ev1Var.mo3122l(w45Var);
        }
        up4 up4VarMo3120i = ev1Var.mo3120i(uri);
        up4VarMo3120i.getClass();
        String string = bundle.getString("com.skiy.lane.STANDARD_ARTWORK_URL");
        Uri uri2 = string != null ? Uri.parse(string) : null;
        if (uri2 == null && w45Var.f38173k == null) {
            return up4VarMo3120i;
        }
        final kf3 kf3Var = new kf3(w45Var, uri2, this, (byte) 16);
        z70 z70Var = new z70() { // from class: r55
            @Override // p000.z70
            public final up4 apply(Object obj) {
                return (up4) kf3Var.mo37c(obj);
            }
        };
        int i = AbstractRunnableC0409l.f18873s;
        C0334j c0334j = new C0334j(up4VarMo3120i, Exception.class, z70Var);
        up4VarMo3120i.mo2098a(c0334j, qr4.m8887C(y82.f41511i, c0334j));
        return c0334j;
    }

    @Override // p000.wr5
    /* JADX INFO: renamed from: m */
    public final void mo9568m() {
        ((CountDownLatch) this.f37208i).countDown();
    }

    @Override // p000.c95
    /* JADX INFO: renamed from: n */
    public final void mo1632n(b95 b95Var, d95 d95Var) {
        g71 g71Var = (g71) this.f37208i;
        Handler handler = g71Var.f10657n;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = g71Var.f10659p;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (b95Var == ((f71) arrayList.get(i)).f8926b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new e71(this, i2 < arrayList.size() ? (f71) arrayList.get(i2) : null, d95Var, b95Var, (byte) 0), b95Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // p000.tx0
    /* JADX INFO: renamed from: o */
    public final up4 mo3125o(byte[] bArr) {
        bArr.getClass();
        up4 up4VarMo3125o = ((ev1) this.f37208i).mo3125o(bArr);
        up4VarMo3125o.getClass();
        return up4VarMo3125o;
    }

    @Override // p000.yr5
    /* JADX INFO: renamed from: p */
    public final void mo1647p(Exception exc) {
        ((CountDownLatch) this.f37208i).countDown();
    }

    @Override // p000.p95
    /* JADX INFO: renamed from: q */
    public final boolean mo6363q(b95 b95Var) {
        if (b95Var == ((C0562p4) this.f37208i).f26770k) {
            return false;
        }
        d95 d95Var = ((qm8) b95Var).f29009w;
        return false;
    }

    /* JADX INFO: renamed from: s */
    public final void m11063s(CancellationException cancellationException) {
        kf5 kf5Var = (kf5) this.f37208i;
        int i = kf5Var.f17778k;
        s61[] s61VarArr = new s61[i];
        for (int i2 = 0; i2 < i; i2++) {
            s61VarArr[i2] = ((gm1) kf5Var.f17776i[i2]).f11467b;
        }
        for (int i3 = 0; i3 < i; i3++) {
            s61VarArr[i3].mo9633a(cancellationException);
        }
        if (kf5Var.f17778k == 0) {
            return;
        }
        vy3.m11159c("uncancelled requests present");
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: u */
    public final AbstractC0476mt mo1730u(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return ((s58) this.f37208i).mo1730u(j, abstractC0476mt, abstractC0476mt2, abstractC0476mt3);
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: v */
    public final AbstractC0476mt mo6825v(AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return ((s58) this.f37208i).mo6825v(abstractC0476mt, abstractC0476mt2, abstractC0476mt3);
    }

    /* JADX INFO: renamed from: w */
    public final void m11064w() {
        ((ArrayList) this.f37208i).add(kz5.f18863c);
    }

    /* JADX INFO: renamed from: x */
    public final void m11065x(float f, float f2, float f3, float f4, float f5, float f6) {
        ((ArrayList) this.f37208i).add(new lz5(f, f2, f3, f4, f5, f6));
    }

    /* JADX INFO: renamed from: y */
    public final void m11066y(float f, float f2, float f3, float f4, float f5, float f6) {
        ((ArrayList) this.f37208i).add(new tz5(f, f2, f3, f4, f5, f6));
    }

    public vk1(byte b) {
        switch (b) {
            case 3:
                this.f37208i = new kf5(0, new gm1[16]);
                break;
            case 14:
                this.f37208i = new ArrayList(32);
                break;
            case 15:
                this.f37208i = new tu4();
                break;
            case 25:
                this.f37208i = new CountDownLatch(1);
                break;
            default:
                this.f37208i = new ConcurrentHashMap();
                break;
        }
    }

    public /* synthetic */ vk1(Object obj) {
        this.f37208i = obj;
    }
}
