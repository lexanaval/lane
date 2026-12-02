package p000;

import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.common.internal.AbstractC0102a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a93 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f383i;

    /* JADX INFO: renamed from: j */
    public Object f384j;

    /* JADX INFO: renamed from: k */
    public final Object f385k;

    public /* synthetic */ a93(Object obj, Object obj2, byte b) {
        this.f383i = b;
        this.f384j = obj;
        this.f385k = obj2;
    }

    /* JADX INFO: renamed from: a */
    private final void m198a() {
        s2a s2aVar = (s2a) this.f385k;
        synchronized (s2aVar.f31502j) {
            ((xr5) s2aVar.f31504l).mo2695e((z3a) this.f384j);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m199b() {
        IBinder iBinder = (IBinder) this.f385k;
        s3a s3aVar = (s3a) this.f384j;
        synchronized (s3aVar) {
            if (iBinder == null) {
                s3aVar.m9578b("Null service connection");
                return;
            }
            try {
                s3aVar.f31530c = new gm9(iBinder);
                s3aVar.f31528a = (byte) 2;
                ((ScheduledExecutorService) s3aVar.f31533f.f41260d).execute(new k3a(s3aVar, (byte) 1));
            } catch (RemoteException e) {
                s3aVar.m9578b(e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m200c() {
        s2a s2aVar = (s2a) this.f385k;
        synchronized (s2aVar.f31502j) {
            yr5 yr5Var = (yr5) s2aVar.f31504l;
            Exception excM12878f = ((z3a) this.f384j).m12878f();
            tt4.m10387m(excM12878f);
            yr5Var.mo1647p(excM12878f);
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m201d() {
        s2a s2aVar = (s2a) this.f385k;
        synchronized (s2aVar.f31502j) {
            ((gs5) s2aVar.f31504l).mo2861b(((z3a) this.f384j).m12879g());
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m202e() {
        w3a w3aVar = (w3a) this.f385k;
        s3a s3aVar = (s3a) this.f384j;
        int i = w3aVar.f38088a;
        synchronized (s3aVar) {
            SparseArray sparseArray = s3aVar.f31532e;
            w3a w3aVar2 = (w3a) sparseArray.get(i);
            if (w3aVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                w3aVar2.m11335c(new ri0("Timed out waiting for response", null));
                s3aVar.m9580d();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (r1 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        ((java.lang.Runnable) r10.f384j).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        p000.f48.f8806n.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.f384j), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
    
        r10.f384j = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:?, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m203f() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.f385k     // Catch: java.lang.Throwable -> L7b
            f48 r2 = (p000.f48) r2     // Catch: java.lang.Throwable -> L7b
            java.util.ArrayDeque r2 = r2.f8808j     // Catch: java.lang.Throwable -> L7b
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L7b
            r3 = 1
            if (r0 != 0) goto L23
            java.lang.Object r0 = r10.f385k     // Catch: java.lang.Throwable -> L79
            f48 r0 = (p000.f48) r0     // Catch: java.lang.Throwable -> L79
            int r4 = r0.f8809k     // Catch: java.lang.Throwable -> L79
            r5 = 4
            if (r4 != r5) goto L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L43
            goto L3c
        L19:
            long r6 = r0.f8810l     // Catch: java.lang.Throwable -> L79
            r8 = 1
            long r6 = r6 + r8
            r0.f8810l = r6     // Catch: java.lang.Throwable -> L79
            r0.f8809k = r5     // Catch: java.lang.Throwable -> L79
            r0 = r3
        L23:
            java.lang.Object r4 = r10.f385k     // Catch: java.lang.Throwable -> L79
            f48 r4 = (p000.f48) r4     // Catch: java.lang.Throwable -> L79
            java.util.ArrayDeque r4 = r4.f8808j     // Catch: java.lang.Throwable -> L79
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L79
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L79
            r10.f384j = r4     // Catch: java.lang.Throwable -> L79
            if (r4 != 0) goto L44
            java.lang.Object r10 = r10.f385k     // Catch: java.lang.Throwable -> L79
            f48 r10 = (p000.f48) r10     // Catch: java.lang.Throwable -> L79
            r10.f8809k = r3     // Catch: java.lang.Throwable -> L79
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L43
        L3c:
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            r10.interrupt()
        L43:
            return
        L44:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L7b
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r10.f384j     // Catch: java.lang.RuntimeException -> L53 java.lang.Throwable -> L73
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.RuntimeException -> L53 java.lang.Throwable -> L73
            r3.run()     // Catch: java.lang.RuntimeException -> L53 java.lang.Throwable -> L73
            goto L70
        L53:
            r3 = move-exception
            java.util.logging.Logger r4 = p000.f48.f8806n     // Catch: java.lang.Throwable -> L73
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L73
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L73
            r6.<init>()     // Catch: java.lang.Throwable -> L73
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L73
            java.lang.Object r7 = r10.f384j     // Catch: java.lang.Throwable -> L73
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L73
            r6.append(r7)     // Catch: java.lang.Throwable -> L73
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L73
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L73
        L70:
            r10.f384j = r2     // Catch: java.lang.Throwable -> L7b
            goto L2
        L73:
            r0 = move-exception
            r10.f384j = r2     // Catch: java.lang.Throwable -> L7b
            throw r0     // Catch: java.lang.Throwable -> L7b
        L77:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            throw r10     // Catch: java.lang.Throwable -> L7b
        L79:
            r10 = move-exception
            goto L77
        L7b:
            r10 = move-exception
            if (r1 == 0) goto L85
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L85:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.a93.m203f():void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable thM10856n;
        rg2 rg2Var;
        jl9 jl9Var;
        C0451m4 c0451m4;
        rp3 rp3Var;
        rp3 x3aVar;
        int i = 0;
        switch (this.f383i) {
            case 0:
                z83 z83Var = (z83) this.f385k;
                up4 up4Var = (up4) this.f384j;
                if ((up4Var instanceof AbstractC0781v0) && (thM10856n = ((AbstractC0781v0) up4Var).m10856n()) != null) {
                    z83Var.mo2233j(thM10856n);
                    return;
                }
                try {
                    z83Var.mo2232b(AbstractC0021ak.m347p(up4Var));
                    return;
                } catch (ExecutionException e) {
                    z83Var.mo2233j(e.getCause());
                    return;
                } catch (Throwable th) {
                    z83Var.mo2233j(th);
                    return;
                }
            case 1:
                C0451m4 c0451m5 = (C0451m4) this.f384j;
                C0562p4 c0562p4 = (C0562p4) this.f385k;
                b95 b95Var = c0562p4.f26770k;
                if (b95Var != null && (rg2Var = b95Var.f2321e) != null && (jl9Var = ((ActionMenuView) rg2Var.f30433j).f1233B) != null) {
                    Toolbar toolbar = (Toolbar) jl9Var.f16407j;
                    C0562p4 c0562p5 = toolbar.f1280i.f1232A;
                    if (c0562p5 == null || (c0451m4 = c0562p5.f26783x) == null || !c0451m4.m4918b()) {
                        Iterator it = ((CopyOnWriteArrayList) toolbar.f1270O.f15463k).iterator();
                        while (it.hasNext()) {
                            ((p23) it.next()).f26677a.m11309t();
                        }
                    }
                }
                ActionMenuView actionMenuView = c0562p4.f26772m;
                if (actionMenuView != null && actionMenuView.getWindowToken() != null) {
                    if (c0451m5.m4918b()) {
                        c0562p4.f26783x = c0451m5;
                    } else if (c0451m5.f14105e != null) {
                        c0451m5.m4920d(0, 0, false, false);
                        c0562p4.f26783x = c0451m5;
                    }
                }
                c0562p4.f26785z = null;
                return;
            case 2:
                ct7 ct7Var = (ct7) this.f384j;
                Typeface typeface = (Typeface) this.f385k;
                C0888xx c0888xx = (C0888xx) ct7Var.f5083j;
                if (c0888xx != null) {
                    c0888xx.m12337k(typeface);
                    return;
                }
                return;
            case 3:
                break;
            case 4:
                dc1 dc1Var = (dc1) this.f385k;
                c65 c65Var = (c65) this.f384j;
                ArrayList arrayList = (ArrayList) dc1Var.f5827m;
                if (!arrayList.isEmpty()) {
                    cq3 cq3VarM1594a = c65Var.m1594a();
                    if (cq3VarM1594a != null) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((Bundle) obj).putBinder("extra_session_binder", cq3VarM1594a.asBinder());
                        }
                    }
                    arrayList.clear();
                }
                d25 d25Var = (d25) dc1Var.f5823i;
                d25Var.getClass();
                d25Var.setSessionToken(c65Var.f3763j);
                return;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                IBinder binder = ((Messenger) ((ct7) this.f384j).f5083j).getBinder();
                c25 c25Var = (c25) ((p75) ((b0a) this.f385k).f1944i).f26911m.remove(binder);
                if (c25Var != null) {
                    binder.unlinkToDeath(c25Var, 0);
                    return;
                }
                return;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                n80 n80Var = (n80) this.f385k;
                Object obj2 = this.f384j;
                boolean z = n80Var.f23423k.get();
                sz9 sz9Var = n80Var.f23425m;
                if (!z) {
                    if (sz9Var.f33150g != n80Var) {
                        if (sz9Var.f33151h == n80Var) {
                            SystemClock.uptimeMillis();
                            sz9Var.f33151h = null;
                            sz9Var.m9968a();
                        }
                    } else if (!sz9Var.f33146c) {
                        SystemClock.uptimeMillis();
                        sz9Var.f33150g = null;
                        sr4 sr4Var = sz9Var.f33144a;
                        if (sr4Var != null) {
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                sr4Var.m3478h(obj2);
                            } else {
                                synchronized (sr4Var.f9273a) {
                                    i = sr4Var.f9278f == fe5.f9272k ? 1 : 0;
                                    sr4Var.f9278f = obj2;
                                    break;
                                }
                                if (i != 0) {
                                    C0816vz c0816vzM11162N = C0816vz.m11162N();
                                    RunnableC0318ij runnableC0318ij = sr4Var.f9282j;
                                    p22 p22Var = c0816vzM11162N.f37837b;
                                    if (p22Var.f26676d == null) {
                                        synchronized (p22Var.f26674b) {
                                            if (p22Var.f26676d == null) {
                                                p22Var.f26676d = p22.m8291N(Looper.getMainLooper());
                                            }
                                        }
                                    }
                                    p22Var.f26676d.post(runnableC0318ij);
                                }
                            }
                        }
                    }
                    break;
                } else if (sz9Var.f33151h == n80Var) {
                    SystemClock.uptimeMillis();
                    sz9Var.f33151h = null;
                    sz9Var.m9968a();
                }
                n80Var.f23422j = 3;
                return;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((y03) this.f384j).accept(this.f385k);
                return;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((t61) this.f385k).m10079F((yr2) this.f384j);
                return;
            case 9:
                try {
                    m203f();
                    return;
                } catch (Error e2) {
                    synchronized (((f48) this.f385k).f8808j) {
                        ((f48) this.f385k).f8809k = 1;
                        throw e2;
                    }
                }
            case 10:
                ok1 ok1Var = (ok1) this.f384j;
                vw5 vw5Var = (vw5) this.f385k;
                ic3 ic3Var = (ic3) vw5Var.f37711n;
                AbstractC0102a abstractC0102a = (AbstractC0102a) vw5Var.f37707j;
                fy9 fy9Var = (fy9) ic3Var.f14277j.get((C0590pw) vw5Var.f37708k);
                if (fy9Var != null) {
                    if (ok1Var.f25698j != 0) {
                        fy9Var.m3855l(ok1Var, null);
                        return;
                    }
                    vw5Var.f37706i = true;
                    if (abstractC0102a.mo1949n()) {
                        if (!vw5Var.f37706i || (rp3Var = (rp3) vw5Var.f37709l) == null) {
                            return;
                        }
                        abstractC0102a.m1945g(rp3Var, (Set) vw5Var.f37710m);
                        return;
                    }
                    try {
                        abstractC0102a.m1945g(null, abstractC0102a.mo1949n() ? abstractC0102a.f4829x : Collections.EMPTY_SET);
                        return;
                    } catch (SecurityException e3) {
                        Log.e("GoogleApiManager", "Failed to get service from broker. ", e3);
                        abstractC0102a.m1943c("Failed to get service from broker.");
                        fy9Var.m3855l(new ok1(10, null, null), null);
                        return;
                    }
                }
                return;
            case 11:
                ny9 ny9Var = (ny9) this.f385k;
                ez9 ez9Var = (ez9) this.f384j;
                ok1 ok1Var2 = ez9Var.f8635j;
                if (ok1Var2.f25698j == 0) {
                    lz9 lz9Var = ez9Var.f8636k;
                    tt4.m10387m(lz9Var);
                    ok1 ok1Var3 = lz9Var.f20615k;
                    if (ok1Var3.f25698j != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(ok1Var3)), new Exception());
                        ny9Var.f24585k.m11148b(ok1Var3);
                        ny9Var.f24584j.m1942b();
                        return;
                    }
                    vw5 vw5Var2 = ny9Var.f24585k;
                    IBinder iBinder = lz9Var.f20614j;
                    if (iBinder == null) {
                        x3aVar = null;
                    } else {
                        int i2 = AbstractBinderC0413l3.f19031e;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        x3aVar = iInterfaceQueryLocalInterface instanceof rp3 ? (rp3) iInterfaceQueryLocalInterface : new x3a(iBinder);
                    }
                    Set set = ny9Var.f24582h;
                    vw5Var2.getClass();
                    if (x3aVar == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        vw5Var2.m11148b(new ok1(4, null, null));
                    } else {
                        vw5Var2.f37709l = x3aVar;
                        vw5Var2.f37710m = set;
                        if (vw5Var2.f37706i) {
                            ((AbstractC0102a) vw5Var2.f37707j).m1945g(x3aVar, set);
                        }
                    }
                } else {
                    ny9Var.f24585k.m11148b(ok1Var2);
                }
                ny9Var.f24584j.m1942b();
                return;
            case 12:
                z3a z3aVar = (z3a) this.f384j;
                if (z3aVar.f42808d) {
                    ((z1a) this.f385k).f42725l.m12884l();
                    return;
                }
                try {
                    ((z1a) this.f385k).f42725l.m12882j(((z1a) this.f385k).f42724k.mo127j(z3aVar));
                    return;
                } catch (ju7 e4) {
                    boolean z2 = e4.getCause() instanceof Exception;
                    z1a z1aVar = (z1a) this.f385k;
                    if (z2) {
                        z1aVar.f42725l.m12883k((Exception) e4.getCause());
                        return;
                    } else {
                        z1aVar.f42725l.m12883k(e4);
                        return;
                    }
                } catch (Exception e5) {
                    ((z1a) this.f385k).f42725l.m12883k(e5);
                    return;
                }
            case 13:
                z1a z1aVar2 = (z1a) this.f385k;
                z3a z3aVar2 = z1aVar2.f42725l;
                try {
                    z3a z3aVar3 = (z3a) z1aVar2.f42724k.mo127j((z3a) this.f384j);
                    if (z3aVar3 == null) {
                        z1aVar2.mo1647p(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    m0a m0aVar = wq8.f39156b;
                    z3aVar3.m12875c(m0aVar, z1aVar2);
                    z3aVar3.m12874b(m0aVar, z1aVar2);
                    z3aVar3.f42806b.m4351l(new s2a(m0aVar, (wr5) z1aVar2));
                    z3aVar3.m12886n();
                    return;
                } catch (ju7 e6) {
                    if (e6.getCause() instanceof Exception) {
                        z3aVar2.m12883k((Exception) e6.getCause());
                        return;
                    } else {
                        z3aVar2.m12883k(e6);
                        return;
                    }
                } catch (Exception e7) {
                    z3aVar2.m12883k(e7);
                    return;
                }
            case 14:
                m198a();
                return;
            case 15:
                m200c();
                return;
            case 16:
                m199b();
                return;
            case 17:
                m201d();
                return;
            case 18:
                m202e();
                return;
            case 19:
                s2a s2aVar = (s2a) this.f385k;
                z3a z3aVar4 = (z3a) s2aVar.f31504l;
                try {
                    z3a z3aVarMo2734a = ((vn8) s2aVar.f31502j).mo2734a(((z3a) this.f384j).m12879g());
                    m0a m0aVar2 = wq8.f39156b;
                    z3aVarMo2734a.m12875c(m0aVar2, s2aVar);
                    z3aVarMo2734a.m12874b(m0aVar2, s2aVar);
                    z3aVarMo2734a.f42806b.m4351l(new s2a(m0aVar2, (wr5) s2aVar));
                    z3aVarMo2734a.m12886n();
                    return;
                } catch (CancellationException unused) {
                    s2aVar.mo9568m();
                    return;
                } catch (ju7 e8) {
                    if (e8.getCause() instanceof Exception) {
                        s2aVar.mo1647p((Exception) e8.getCause());
                        return;
                    } else {
                        z3aVar4.m12883k(e8);
                        return;
                    }
                } catch (Exception e9) {
                    z3aVar4.m12883k(e9);
                    return;
                }
            default:
                z3a z3aVar5 = (z3a) this.f384j;
                try {
                    z3aVar5.m12882j(((Callable) this.f385k).call());
                    return;
                } catch (Exception e10) {
                    z3aVar5.m12883k(e10);
                    return;
                } catch (Throwable th2) {
                    z3aVar5.m12883k(new RuntimeException(th2));
                    return;
                }
        }
        while (true) {
            try {
                ((Runnable) this.f384j).run();
            } catch (Throwable th3) {
                l14.m6475w(tn2.f34412i, th3);
            }
            try {
                Runnable runnableM3040c0 = ((eo4) this.f385k).m3040c0();
                if (runnableM3040c0 == null) {
                    return;
                }
                this.f384j = runnableM3040c0;
                i++;
                if (i >= 16) {
                    eo4 eo4Var = (eo4) this.f385k;
                    if (jo7.m5790M(eo4Var.f8073l, eo4Var)) {
                        eo4 eo4Var2 = (eo4) this.f385k;
                        jo7.m5789L(eo4Var2.f8073l, eo4Var2, this);
                        return;
                    }
                }
            } catch (Throwable th4) {
                eo4 eo4Var3 = (eo4) this.f385k;
                synchronized (eo4Var3.f8076o) {
                    eo4.f8070p.decrementAndGet(eo4Var3);
                    throw th4;
                }
            }
        }
    }

    public final String toString() {
        String str;
        byte b = this.f383i;
        Object obj = this.f385k;
        switch (b) {
            case 0:
                j05 j05Var = new j05(a93.class.getSimpleName(), (byte) 5);
                ep3 ep3Var = new ep3((byte) 18, false);
                ((ep3) j05Var.f15464l).f8167k = ep3Var;
                j05Var.f15464l = ep3Var;
                ep3Var.f8166j = (z83) obj;
                return j05Var.toString();
            case 9:
                Runnable runnable = (Runnable) this.f384j;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((f48) obj).f8809k;
                if (i == 1) {
                    str = "IDLE";
                } else if (i == 2) {
                    str = "QUEUING";
                } else if (i != 3) {
                    str = i != 4 ? "null" : "RUNNING";
                } else {
                    str = "QUEUED";
                }
                sb.append(str);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ a93(Object obj, Object obj2, boolean z, byte b) {
        this.f383i = b;
        this.f385k = obj;
        this.f384j = obj2;
    }

    public a93(f48 f48Var) {
        this.f383i = (byte) 9;
        this.f385k = f48Var;
    }
}
