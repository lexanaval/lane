package p000;

import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sv2 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32918i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ tv2 f32919j;

    public /* synthetic */ sv2(tv2 tv2Var, byte b) {
        this.f32918i = b;
        this.f32919j = tv2Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0046 A[Catch: vv2 -> 0x00fd, TRY_LEAVE, TryCatch #3 {vv2 -> 0x00fd, blocks: (B:13:0x0025, B:23:0x0039, B:25:0x0041, B:26:0x0046), top: B:119:0x0025 }] */
    @Override // java.lang.Runnable
    public final void run() {
        zf0 zf0VarM2684A;
        zf0 zf0VarM10418g;
        byte b = this.f32918i;
        tv2 tv2Var = this.f32919j;
        switch (b) {
            case 0:
                tv2Var.m10412a();
                return;
            case 1:
                Object obj = tv2.f34721l;
                synchronized (obj) {
                    iv2 iv2Var = tv2Var.f34722a;
                    iv2Var.m5318a();
                    ep3 ep3VarM3083h = ep3.m3083h(iv2Var.f15253a);
                    try {
                        zf0VarM2684A = tv2Var.f34724c.m2684A();
                        if (ep3VarM3083h != null) {
                            ep3VarM3083h.m3110X();
                        }
                    } catch (Throwable th) {
                        if (ep3VarM3083h != null) {
                            ep3VarM3083h.m3110X();
                        }
                        throw th;
                    }
                }
                try {
                    int i = zf0VarM2684A.f43270b;
                    boolean z = false;
                    if (i == 5) {
                        zf0VarM10418g = tv2Var.m10418g(zf0VarM2684A);
                    } else if (i == 3) {
                        zf0VarM10418g = tv2Var.m10418g(zf0VarM2684A);
                    } else if (!tv2Var.f34725d.m4099a(zf0VarM2684A)) {
                        return;
                    } else {
                        zf0VarM10418g = tv2Var.m10413b(zf0VarM2684A);
                    }
                    synchronized (obj) {
                        iv2 iv2Var2 = tv2Var.f34722a;
                        iv2Var2.m5318a();
                        ep3 ep3VarM3083h2 = ep3.m3083h(iv2Var2.f15253a);
                        try {
                            tv2Var.f34724c.m2706s(zf0VarM10418g);
                            if (ep3VarM3083h2 != null) {
                                ep3VarM3083h2.m3110X();
                            }
                        } catch (Throwable th2) {
                            if (ep3VarM3083h2 != null) {
                                ep3VarM3083h2.m3110X();
                            }
                            throw th2;
                        }
                    }
                    synchronized (tv2Var) {
                        try {
                            boolean z2 = zf0VarM10418g.f43270b == 4;
                            String str = zf0VarM10418g.f43269a;
                            if (z2 && !TextUtils.isEmpty(str)) {
                                z = TextUtils.equals(zf0VarM2684A.f43269a, str) ? !(zf0VarM2684A.f43270b == 4) : true;
                            }
                            if (z) {
                                Iterator it = tv2Var.f34731j.iterator();
                                while (it.hasNext()) {
                                    FirebaseMessaging firebaseMessaging = ((xv2) it.next()).f40951a;
                                    if (firebaseMessaging.m1963e() != null) {
                                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                                            Log.d("FirebaseMessaging", "FID Change detected! Triggering re-sync");
                                        }
                                        synchronized (firebaseMessaging) {
                                            try {
                                                if (!firebaseMessaging.f4853k) {
                                                    firebaseMessaging.m1966h(0L);
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                            break;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    if (zf0VarM10418g.f43270b == 4) {
                        String str2 = zf0VarM10418g.f43269a;
                        synchronized (tv2Var) {
                            tv2Var.f34730i = str2;
                        }
                    }
                    int i2 = zf0VarM10418g.f43270b;
                    if (i2 == 5) {
                        tv2Var.m10419h(new vv2());
                        return;
                    } else if (i2 == 2 || i2 == 1) {
                        tv2Var.m10419h(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        tv2Var.m10420i(zf0VarM10418g);
                        return;
                    }
                } catch (vv2 e) {
                    tv2Var.m10419h(e);
                    return;
                }
            default:
                tv2Var.m10412a();
                return;
        }
    }
}
