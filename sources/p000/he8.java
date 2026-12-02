package p000;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class he8 {

    /* JADX INFO: renamed from: a */
    public final y73 f12631a;

    /* JADX INFO: renamed from: c */
    public boolean f12633c;

    /* JADX INFO: renamed from: h */
    public C0161e9 f12638h;

    /* JADX INFO: renamed from: i */
    public ge8 f12639i;

    /* JADX INFO: renamed from: b */
    public final AtomicReference f12632b = new AtomicReference(null);

    /* JADX INFO: renamed from: d */
    public final pt3 f12634d = new pt3(this, (byte) 26);

    /* JADX INFO: renamed from: e */
    public final j17 f12635e = new j17(this, (byte) 25);

    /* JADX INFO: renamed from: f */
    public final kf5 f12636f = new kf5(0, new ge8[16]);

    /* JADX INFO: renamed from: g */
    public final Object f12637g = new Object();

    /* JADX INFO: renamed from: j */
    public long f12640j = -1;

    public he8(y73 y73Var) {
        this.f12631a = y73Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4492a() {
        synchronized (this.f12637g) {
            kf5 kf5Var = this.f12636f;
            Object[] objArr = kf5Var.f17776i;
            int i = kf5Var.f17778k;
            for (int i2 = 0; i2 < i; i2++) {
                ge8 ge8Var = (ge8) objArr[i2];
                ge8Var.f10977e.m12110a();
                ge8Var.f10978f.m12110a();
                ge8Var.f10984l.m12110a();
                ge8Var.f10985m.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0072 A[Catch: all -> 0x009a, LOOP:1: B:12:0x002b->B:24:0x0072, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0007, B:5:0x000d, B:7:0x0011, B:9:0x001f, B:12:0x002b, B:14:0x003f, B:16:0x004d, B:18:0x0057, B:20:0x0067, B:26:0x0077, B:28:0x007f, B:31:0x008c, B:30:0x0084, B:24:0x0072, B:32:0x0090), top: B:38:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077 A[EDGE_INSN: B:45:0x0077->B:26:0x0077 BREAK  A[LOOP:1: B:12:0x002b->B:24:0x0072], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m4493b(Object obj) {
        int i;
        synchronized (this.f12637g) {
            kf5 kf5Var = this.f12636f;
            int i2 = kf5Var.f17778k;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                Object[] objArr = kf5Var.f17776i;
                if (i3 < i2) {
                    ge8 ge8Var = (ge8) objArr[i3];
                    le5 le5Var = (le5) ge8Var.f10978f.m12120k(obj);
                    if (le5Var != null) {
                        Object[] objArr2 = le5Var.f19640b;
                        int[] iArr = le5Var.f19641c;
                        long[] jArr = le5Var.f19639a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i5 = 0;
                            while (true) {
                                long j = jArr[i5];
                                i = i3;
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                                    for (int i7 = 0; i7 < i6; i7++) {
                                        if ((j & 255) < 128) {
                                            int i8 = (i5 << 3) + i7;
                                            Object obj2 = objArr2[i8];
                                            int i9 = iArr[i8];
                                            ge8Var.m4057c(obj, obj2);
                                        }
                                        j >>= 8;
                                    }
                                    if (i6 != 8) {
                                        break;
                                    }
                                    if (i5 != length) {
                                        break;
                                    }
                                    i5++;
                                    i3 = i;
                                } else if (i5 != length) {
                                    break;
                                    break;
                                } else {
                                    i5++;
                                    i3 = i;
                                }
                            }
                        } else {
                            i = i3;
                        }
                    } else {
                        i = i3;
                    }
                    if (!ge8Var.f10978f.m12119j()) {
                        i4++;
                    } else if (i4 > 0) {
                        Object[] objArr3 = kf5Var.f17776i;
                        objArr3[i - i4] = objArr3[i];
                    }
                    i3 = i + 1;
                } else {
                    int i10 = i2 - i4;
                    Arrays.fill(objArr, i10, i2, (Object) null);
                    kf5Var.f17778k = i10;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4494c() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.f12637g) {
            z = this.f12633c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.f12632b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                Object obj2 = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        xi1.m12178b("Unexpected notification");
                        fr2.m3617p();
                        return false;
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set2 = set3;
                    obj2 = objSubList;
                }
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.f12637g) {
                kf5 kf5Var = this.f12636f;
                Object[] objArr = kf5Var.f17776i;
                int i = kf5Var.f17778k;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((ge8) objArr[i2]).m4055a(set) || z2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01fd A[Catch: all -> 0x0203, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0203, blocks: (B:123:0x01fd, B:92:0x01c6), top: B:132:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b3  */
    /* JADX INFO: renamed from: d */
    public final void m4495d(w73 w73Var, y73 y73Var, Object obj) {
        ge8 ge8Var;
        Object obj2;
        ge8 ge8Var2;
        ge8 ge8Var3;
        long j;
        nd8 e89Var;
        ge8 ge8Var4;
        long j2;
        int i;
        long[] jArr;
        int i2;
        long[] jArr2;
        long jM3732R = fy4.m3732R();
        synchronized (this.f12637g) {
            kf5 kf5Var = this.f12636f;
            Object[] objArr = kf5Var.f17776i;
            int i3 = kf5Var.f17778k;
            int i4 = 0;
            while (true) {
                ge8Var = null;
                if (i4 >= i3) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i4];
                if (((ge8) obj2).f10973a == y73Var) {
                    break;
                } else {
                    i4++;
                }
            }
            ge8Var2 = (ge8) obj2;
            if (ge8Var2 == null) {
                y73Var.getClass();
                o99.m7877w(1, y73Var);
                ge8Var2 = new ge8(y73Var);
                kf5Var.m6248b(ge8Var2);
            }
            ge8Var3 = this.f12639i;
            j = this.f12640j;
        }
        if (j != -1 && j != jM3732R) {
            String name = Thread.currentThread().getName();
            StringBuilder sbM10176s = tc5.m10176s(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
            tc5.m10181x(sbM10176s, jM3732R, ", name=", name);
            sbM10176s.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            yu6.m12719a(sbM10176s.toString());
        }
        try {
            try {
                synchronized (this.f12637g) {
                    try {
                        this.f12639i = ge8Var2;
                        this.f12640j = jM3732R;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
                j17 j17Var = this.f12635e;
                Object obj3 = ge8Var2.f10974b;
                le5 le5Var = ge8Var2.f10975c;
                int i5 = ge8Var2.f10976d;
                ge8Var2.f10974b = obj;
                ge8Var2.f10975c = (le5) ge8Var2.f10978f.m12116g(obj);
                if (ge8Var2.f10976d == -1) {
                    ge8Var2.f10976d = Long.hashCode(sd8.m9761h().mo2857g());
                }
                j93 j93Var = ge8Var2.f10981i;
                kf5 kf5VarM270a = ae8.m270a();
                try {
                    kf5VarM270a.m6248b(j93Var);
                    if (j17Var == null) {
                        w73Var.mo240b();
                    } else {
                        nd8 nd8Var = (nd8) sd8.f32153b.get();
                        if ((nd8Var instanceof e89) && ((e89) nd8Var).f7332t == fy4.m3732R()) {
                            y73 y73Var2 = ((e89) nd8Var).f7330r;
                            y73 y73Var3 = ((e89) nd8Var).f7331s;
                            try {
                                ((e89) nd8Var).f7330r = sd8.m9762i(j17Var, y73Var2, true);
                                ((e89) nd8Var).f7331s = y73Var3;
                                w73Var.mo240b();
                                ((e89) nd8Var).f7330r = y73Var2;
                                ((e89) nd8Var).f7331s = y73Var3;
                            } catch (Throwable th2) {
                                ((e89) nd8Var).f7330r = y73Var2;
                                ((e89) nd8Var).f7331s = y73Var3;
                                throw th2;
                            }
                        } else {
                            if (nd8Var == null || (nd8Var instanceof cf5)) {
                                e89Var = new e89(nd8Var instanceof cf5 ? (cf5) nd8Var : null, j17Var, null, true, false);
                            } else {
                                e89Var = nd8Var.mo1714u(j17Var);
                            }
                            try {
                                nd8 nd8VarM7469j = e89Var.m7469j();
                                try {
                                    w73Var.mo240b();
                                    nd8.m7467q(nd8VarM7469j);
                                    e89Var.mo1704c();
                                } catch (Throwable th3) {
                                    try {
                                        nd8.m7467q(nd8VarM7469j);
                                        throw th3;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        try {
                                            e89Var.mo1704c();
                                            throw th;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            kf5VarM270a.m6257k(kf5VarM270a.f17778k - 1);
                                            throw th;
                                        }
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        }
                    }
                    kf5VarM270a.m6257k(kf5VarM270a.f17778k - 1);
                    Object obj4 = ge8Var2.f10974b;
                    obj4.getClass();
                    int i6 = ge8Var2.f10976d;
                    le5 le5Var2 = ge8Var2.f10975c;
                    if (le5Var2 != null) {
                        try {
                            long[] jArr3 = le5Var2.f19639a;
                            int length = jArr3.length - 2;
                            if (length >= 0) {
                                j2 = j;
                                int i7 = 0;
                                while (true) {
                                    try {
                                        long j3 = jArr3[i7];
                                        i = i5;
                                        ge8 ge8Var5 = ge8Var3;
                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i8 = 8;
                                            int i9 = 8 - ((~(i7 - length)) >>> 31);
                                            int i10 = 0;
                                            while (i10 < i9) {
                                                if ((j3 & 255) < 128) {
                                                    i2 = i8;
                                                    int i11 = (i7 << 3) + i10;
                                                    jArr2 = jArr3;
                                                    try {
                                                        Object obj5 = le5Var2.f19640b[i11];
                                                        ge8Var4 = ge8Var5;
                                                        try {
                                                            if (le5Var2.f19641c[i11] != i6) {
                                                                ge8Var2.m4057c(obj4, obj5);
                                                                le5Var2.m6782g(i11);
                                                            }
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            ge8Var = ge8Var4;
                                                            jM3732R = j2;
                                                            synchronized (this.f12637g) {
                                                                this.f12639i = ge8Var;
                                                                this.f12640j = jM3732R;
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        ge8Var4 = ge8Var5;
                                                        ge8Var = ge8Var4;
                                                        jM3732R = j2;
                                                        synchronized (this.f12637g) {
                                                            this.f12639i = ge8Var;
                                                            this.f12640j = jM3732R;
                                                            throw th;
                                                        }
                                                    }
                                                } else {
                                                    i2 = i8;
                                                    jArr2 = jArr3;
                                                    ge8Var4 = ge8Var5;
                                                }
                                                j3 >>= i2;
                                                i10++;
                                                i8 = i2;
                                                ge8Var5 = ge8Var4;
                                                jArr3 = jArr2;
                                            }
                                            jArr = jArr3;
                                            ge8Var4 = ge8Var5;
                                            if (i9 != i8) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr3;
                                            ge8Var4 = ge8Var5;
                                        }
                                        if (i7 == length) {
                                            break;
                                        }
                                        i7++;
                                        ge8Var3 = ge8Var4;
                                        i5 = i;
                                        jArr3 = jArr;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        ge8Var4 = ge8Var3;
                                    }
                                }
                            } else {
                                i = i5;
                                ge8Var4 = ge8Var3;
                                j2 = j;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            ge8Var4 = ge8Var3;
                            j2 = j;
                        }
                    } else {
                        i = i5;
                        ge8Var4 = ge8Var3;
                        j2 = j;
                    }
                    ge8Var2.f10974b = obj3;
                    ge8Var2.f10975c = le5Var;
                    ge8Var2.f10976d = i;
                    synchronized (this.f12637g) {
                        this.f12639i = ge8Var4;
                        this.f12640j = j2;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    kf5VarM270a.m6257k(kf5VarM270a.f17778k - 1);
                    throw th;
                }
            } catch (Throwable th12) {
                th = th12;
                ge8Var = ge8Var3;
                jM3732R = j;
            }
        } catch (Throwable th13) {
            throw th13;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4496e() {
        pt3 pt3Var = this.f12634d;
        sd8.m9755b(sd8.f32152a);
        synchronized (sd8.f32154c) {
            sd8.f32159h = xb1.m12074y0(sd8.f32159h, pt3Var);
        }
        this.f12638h = new C0161e9(pt3Var, (byte) 20);
    }
}
