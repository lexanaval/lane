package p000;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.SQLException;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ep3 implements tx0, ey5, e04, tm8, ym8, z83, u61 {

    /* JADX INFO: renamed from: l */
    public static final Object f8163l = new Object();

    /* JADX INFO: renamed from: m */
    public static yp9 f8164m;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8165i;

    /* JADX INFO: renamed from: j */
    public Object f8166j;

    /* JADX INFO: renamed from: k */
    public Object f8167k;

    public ep3(byte b) {
        this.f8165i = b;
        switch (b) {
            case 21:
                this.f8167k = new float[64];
                break;
            case 24:
                this.f8166j = new LinkedHashMap();
                this.f8167k = new LinkedHashMap();
                break;
            case 28:
                this.f8166j = new Object();
                ce5 ce5Var = o04.f24623a;
                this.f8167k = new ce5();
                break;
            default:
                km3 km3Var = (km3) rq0.f31001b.getValue();
                f22 f22Var = p92.f26968a;
                km3Var.getClass();
                f22Var.getClass();
                this.f8167k = km3Var;
                this.f8166j = f22Var;
                break;
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static C0951zm m3082a0(ep3 ep3Var) {
        C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
        ArrayList arrayList = (ArrayList) ep3Var.f8166j;
        if (arrayList == null) {
            return AbstractC0100cn.m1818a();
        }
        i15.m4826D(arrayList, c0951zmM1818a);
        return c0951zmM1818a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public static ep3 m3083h(Context context) {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new ep3(channel, fileLockLock, (byte) 9);
                } catch (IOException e) {
                    e = e;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Error e2) {
                    e = e2;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                } catch (OverlappingFileLockException e3) {
                    e = e3;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException e4) {
                e = e4;
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e5) {
            e = e5;
            channel = null;
            fileLockLock = null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static z3a m3084q(Context context, Intent intent, boolean z) {
        yp9 yp9Var;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (f8163l) {
            yp9Var = f8164m;
            if (yp9Var == null) {
                yp9Var = new yp9(context);
                f8164m = yp9Var;
            }
        }
        if (!z) {
            return yp9Var.m12703b(intent).m12876d(new ExecutorC0779uz((byte) 1), new bf2((byte) 7));
        }
        if (s58.m9589L().m9606O(context)) {
            synchronized (C0863x8.f39941t) {
                C0863x8.m11973t(context);
                boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                if (!booleanExtra) {
                    C0863x8.f39942u.m387a();
                }
                z3a z3aVarM12703b = yp9Var.m12703b(intent);
                z3aVarM12703b.f42806b.m4351l(new s2a((Executor) wq8.f39155a, (xr5) new C0161e9(intent, (byte) 22)));
                z3aVarM12703b.m12886n();
            }
        } else {
            yp9Var.m12703b(intent);
        }
        return du4.m2562v(-1);
    }

    /* JADX INFO: renamed from: s */
    public static void m3086s(SQLException sQLException) {
        String message = sQLException.getMessage();
        if (message == null) {
            throw sQLException;
        }
        if (!nl8.m7641c0(message, "unique", true) && !nl8.m7641c0(message, "2067", false) && !nl8.m7641c0(message, "1555", false)) {
            throw sQLException;
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m3087A(j23 j23Var, boolean z) {
        j23 j23Var2 = ((w23) this.f8166j).f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3087A(j23Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m3088B(j23 j23Var, boolean z) {
        j23 j23Var2 = ((w23) this.f8166j).f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3088B(j23Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m3089C(j23 j23Var, boolean z) {
        j23 j23Var2 = ((w23) this.f8166j).f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3089C(j23Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m3090D(j23 j23Var, boolean z) {
        w23 w23Var = (w23) this.f8166j;
        SignInHubActivity signInHubActivity = w23Var.f38025w.f18990w;
        j23 j23Var2 = w23Var.f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3090D(j23Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m3091E(j23 j23Var, boolean z) {
        j23 j23Var2 = ((w23) this.f8166j).f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3091E(j23Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m3092F(j23 j23Var, boolean z) {
        j23 j23Var2 = ((w23) this.f8166j).f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3092F(j23Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m3093G(j23 j23Var, Bundle bundle, boolean z) {
        j23 j23Var2 = ((w23) this.f8166j).f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3093G(j23Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m3094H(j23 j23Var, boolean z) {
        j23 j23Var2 = ((w23) this.f8166j).f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3094H(j23Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m3095I(j23 j23Var, boolean z) {
        j23 j23Var2 = ((w23) this.f8166j).f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3095I(j23Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m3096J(j23 j23Var, boolean z) {
        j23 j23Var2 = ((w23) this.f8166j).f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3096J(j23Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
    
        if (r12 != r8) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0098, code lost:
    
        if (r11 != r8) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [ep3] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v3, types: [ep3] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r11v0, types: [m83] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, m83] */
    /* JADX WARN: Type inference failed for: r11v12, types: [v02] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6, types: [v02] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [v02] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object, v02, zo1] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX INFO: renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m3097K(p000.m83 r11, p000.nn1 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ep3.m3097K(m83, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: L */
    public final Object m3098L(nn1 nn1Var) throws Throwable {
        cp3 cp3Var;
        nm3 nm3Var;
        v02 v02VarM7669e;
        v02 v02VarM7669e2;
        if (nn1Var instanceof cp3) {
            cp3Var = (cp3) nn1Var;
            int i = cp3Var.f4905p;
            if ((i & Integer.MIN_VALUE) != 0) {
                cp3Var.f4905p = i - Integer.MIN_VALUE;
            } else {
                cp3Var = new cp3(this, nn1Var);
            }
        } else {
            cp3Var = new cp3(this, nn1Var);
        }
        Object objM6332g = cp3Var.f4903n;
        int i2 = cp3Var.f4905p;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM6332g);
                ho3 ho3Var = new ho3();
                ho3 ho3Var2 = (ho3) this.f8166j;
                ho3Var2.getClass();
                ho3Var.f13112e = ho3Var2.f13112e;
                ho3Var.m4638d(ho3Var2);
                km3 km3Var = (km3) this.f8167k;
                cp3Var.f4905p = 1;
                objM6332g = km3Var.m6332g(ho3Var, cp3Var);
                if (objM6332g != obj) {
                }
                return obj;
            }
            if (i2 == 1) {
                yy4.m12769w(objM6332g);
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    v02 v02Var = cp3Var.f4902m;
                    yy4.m12769w(objM6332g);
                    return v02Var;
                }
                nm3Var = cp3Var.f4901l;
                yy4.m12769w(objM6332g);
            }
            v02VarM7669e = ((nm3) objM6332g).m7669e();
            v02VarM7669e2 = nm3Var.m7669e();
            cp3Var.f4901l = null;
            cp3Var.f4902m = v02VarM7669e;
            cp3Var.f4905p = 3;
            if (m3127t(v02VarM7669e2, null, cp3Var) != obj) {
                return obj;
            }
            return v02VarM7669e;
            nm3Var = (nm3) objM6332g;
            cp3Var.f4901l = nm3Var;
            cp3Var.f4905p = 2;
            objM6332g = qu4.m8968x(nm3Var, cp3Var);
            if (objM6332g != obj) {
                v02VarM7669e = ((nm3) objM6332g).m7669e();
                v02VarM7669e2 = nm3Var.m7669e();
                cp3Var.f4901l = null;
                cp3Var.f4902m = v02VarM7669e;
                cp3Var.f4905p = 3;
                if (m3127t(v02VarM7669e2, null, cp3Var) != obj) {
                    return v02VarM7669e;
                }
            }
            return obj;
        } catch (CancellationException e) {
            throw iz1.m5349S(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: M */
    public final Object m3099M(nn1 nn1Var) throws Throwable {
        dp3 dp3Var;
        if (nn1Var instanceof dp3) {
            dp3Var = (dp3) nn1Var;
            int i = dp3Var.f6489n;
            if ((i & Integer.MIN_VALUE) != 0) {
                dp3Var.f6489n = i - Integer.MIN_VALUE;
            } else {
                dp3Var = new dp3(this, nn1Var);
            }
        } else {
            dp3Var = new dp3(this, nn1Var);
        }
        Object objM6332g = dp3Var.f6487l;
        int i2 = dp3Var.f6489n;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM6332g);
                ho3 ho3Var = new ho3();
                ho3 ho3Var2 = (ho3) this.f8166j;
                ho3Var2.getClass();
                ho3Var.f13112e = ho3Var2.f13112e;
                ho3Var.m4638d(ho3Var2);
                i90 i90Var = qa2.f28556a;
                ho3Var.f13113f.m12205e(qa2.f28556a, dc9.f5870a);
                km3 km3Var = (km3) this.f8167k;
                dp3Var.f6489n = 1;
                objM6332g = km3Var.m6332g(ho3Var, dp3Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM6332g == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(objM6332g);
            }
            return ((nm3) objM6332g).m7669e();
        } catch (CancellationException e) {
            throw iz1.m5349S(e);
        }
    }

    /* JADX INFO: renamed from: N */
    public final lw7 m3100N(String str) {
        lw7 lw7Var;
        j45 j45Var = (j45) this.f8166j;
        synchronized (((kj7) j45Var.f15695f)) {
            Iterator it = ((LinkedHashMap) j45Var.f15696g).entrySet().iterator();
            do {
                lw7Var = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                lw7 lw7Var2 = (lw7) entry.getValue();
                if (z14.m12812k(str2, str)) {
                    lw7Var = lw7Var2;
                }
            } while (lw7Var == null);
        }
        return lw7Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068 A[DONT_INVERT, PHI: r5
  0x0068: PHI (r5v3 long) = (r5v2 long), (r5v4 long) binds: [B:8:0x0025, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x006a A[LOOP:0: B:7:0x0017->B:23:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x006d A[EDGE_INSN: B:32:0x006d->B:24:0x006d BREAK  A[LOOP:0: B:7:0x0017->B:23:0x006a], SYNTHETIC] */
    /* JADX INFO: renamed from: O */
    public final long m3101O() {
        long j;
        int i;
        synchronized (this.f8166j) {
            ce5 ce5Var = (ce5) this.f8167k;
            int[] iArr = ce5Var.f23082b;
            Object[] objArr = ce5Var.f23083c;
            long[] jArr = ce5Var.f23081a;
            int length = jArr.length - 2;
            j = 0;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8;
                        int i4 = 8 - ((~(i2 - length)) >>> 31);
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((255 & j2) < 128) {
                                int i6 = (i2 << 3) + i5;
                                int i7 = iArr[i6];
                                am8 am8Var = (am8) objArr[i6];
                                i = i3;
                                if (am8Var.f1079c == bm8.f2951m || am8Var.f1078b.m8479f()) {
                                    j |= 1 << i7;
                                }
                            } else {
                                i = i3;
                            }
                            j2 >>= i;
                            i5++;
                            i3 = i;
                        }
                        if (i4 != i3) {
                            break;
                        }
                        if (i2 != length) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v2, types: [byte[], java.io.Serializable] */
    /* JADX INFO: renamed from: P */
    public final Serializable m3102P(lj0 lj0Var, dz3 dz3Var, pn1 pn1Var) throws Throwable {
        nq0 nq0Var;
        if (pn1Var instanceof nq0) {
            nq0Var = (nq0) pn1Var;
            int i = nq0Var.f24219n;
            if ((i & Integer.MIN_VALUE) != 0) {
                nq0Var.f24219n = i - Integer.MIN_VALUE;
            } else {
                nq0Var = new nq0(this, pn1Var);
            }
        } else {
            nq0Var = new nq0(this, pn1Var);
        }
        Object objM3103Q = nq0Var.f24217l;
        int i2 = nq0Var.f24219n;
        if (i2 == 0) {
            yy4.m12769w(objM3103Q);
            nq0Var.f24219n = 1;
            objM3103Q = m3103Q(lj0Var, dz3Var, nq0Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM3103Q == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM3103Q);
        }
        return ((ej9) objM3103Q).f7852b;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0104 A[Catch: all -> 0x01d6, TRY_LEAVE, TryCatch #1 {all -> 0x01d6, blocks: (B:16:0x0037, B:78:0x01ba, B:46:0x0100, B:48:0x0104, B:30:0x0086, B:35:0x0099, B:37:0x00af, B:39:0x00b7, B:41:0x00bf, B:42:0x00c4, B:43:0x00c5, B:86:0x01ca, B:87:0x01cf, B:88:0x01d0, B:89:0x01d5), top: B:93:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0120  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f A[Catch: all -> 0x0156, TRY_LEAVE, TryCatch #0 {all -> 0x0156, blocks: (B:21:0x004c, B:51:0x0127, B:53:0x012f, B:24:0x0059), top: B:93:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0151  */
    /* JADX WARN: Code duplicated, block: B:61:0x0158  */
    /* JADX WARN: Code duplicated, block: B:64:0x016c A[Catch: all -> 0x01c8, TryCatch #2 {all -> 0x01c8, blocks: (B:62:0x015c, B:64:0x016c, B:66:0x0174, B:68:0x0178, B:70:0x017e, B:72:0x0182, B:74:0x0188, B:82:0x01c2, B:83:0x01c7), top: B:95:0x015c }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [xf5] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v17, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9, types: [vf5] */
    /* JADX INFO: renamed from: Q */
    public final Object m3103Q(lj0 lj0Var, dz3 dz3Var, pn1 pn1Var) throws Throwable {
        oq0 oq0Var;
        dz3 dz3Var2;
        lj0 lj0Var2;
        xf5 xf5Var;
        String str;
        dz3 dz3Var3;
        lj0 lj0Var3;
        byte[] bArr;
        ?? r11;
        lj0 lj0Var4;
        Object objM2782O;
        byte[] bArr2;
        String str2;
        vd9 vd9VarM8844c;
        String str3;
        String str4;
        ?? r1;
        if (pn1Var instanceof oq0) {
            oq0Var = (oq0) pn1Var;
            int i = oq0Var.f26069s;
            if ((i & Integer.MIN_VALUE) != 0) {
                oq0Var.f26069s = i - Integer.MIN_VALUE;
            } else {
                oq0Var = new oq0(this, pn1Var);
            }
        } else {
            oq0Var = new oq0(this, pn1Var);
        }
        oq0 oq0Var2 = oq0Var;
        Object objM3097K = oq0Var2.f26067q;
        ?? r2 = oq0Var2.f26069s;
        ?? r4 = 2;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                if (r2 == 0) {
                    yy4.m12769w(objM3097K);
                    xf5 xf5Var2 = rq0.f31000a;
                    oq0Var2.f26062l = lj0Var;
                    dz3Var2 = dz3Var;
                    oq0Var2.f26063m = dz3Var2;
                    oq0Var2.f26064n = xf5Var2;
                    oq0Var2.f26069s = 1;
                    if (xf5Var2.mo11012f(oq0Var2) != ap1Var) {
                        lj0Var2 = lj0Var;
                        xf5Var = xf5Var2;
                    }
                    return ap1Var;
                }
                if (r2 == 1) {
                    xf5Var = oq0Var2.f26064n;
                    dz3Var2 = oq0Var2.f26063m;
                    lj0Var2 = oq0Var2.f26062l;
                    yy4.m12769w(objM3097K);
                } else {
                    if (r2 == 2) {
                        String str5 = oq0Var2.f26065o;
                        xf5 xf5Var3 = oq0Var2.f26064n;
                        dz3Var3 = oq0Var2.f26063m;
                        lj0Var3 = oq0Var2.f26062l;
                        yy4.m12769w(objM3097K);
                        str = str5;
                        xf5Var = xf5Var3;
                        bArr = (byte[]) objM3097K;
                        if (bArr != null) {
                            lj0 lj0Var5 = lj0Var3;
                            r11 = xf5Var;
                            lj0Var4 = lj0Var5;
                            dz3 dz3Var4 = dz3Var3;
                            vd9VarM8844c = qp4.m8844c(lj0Var4.f19914e);
                            if (z14.m12812k(vd9VarM8844c.f36928r, eb9.f7441l)) {
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        so1 so1Var = (so1) this.f8166j;
                        pq0 pq0Var = new pq0(bArr, lj0Var3, null, (byte) 0);
                        oq0Var2.f26062l = lj0Var3;
                        oq0Var2.f26063m = dz3Var3;
                        oq0Var2.f26064n = xf5Var;
                        oq0Var2.f26065o = str;
                        oq0Var2.f26066p = bArr;
                        oq0Var2.f26069s = 3;
                        objM2782O = e65.m2782O(so1Var, pq0Var, oq0Var2);
                        if (objM2782O != ap1Var) {
                            xf5 xf5Var4 = xf5Var;
                            bArr2 = bArr;
                            objM3097K = objM2782O;
                            str2 = str;
                            r4 = xf5Var4;
                            if (((Boolean) objM3097K).booleanValue()) {
                                dz3Var3.getClass();
                                str2.getClass();
                                String absolutePath = new File((File) dz3Var3.f6937j, str2).getAbsolutePath();
                                absolutePath.getClass();
                                ej9 ej9Var = new ej9(bArr2, absolutePath);
                                r4.mo11013g(null);
                                return ej9Var;
                            }
                            lj0Var4 = lj0Var3;
                            r11 = r4;
                            str = str2;
                            dz3 dz3Var5 = dz3Var3;
                            vd9VarM8844c = qp4.m8844c(lj0Var4.f19914e);
                            if (z14.m12812k(vd9VarM8844c.f36928r, eb9.f7441l)) {
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                            r2.mo11013g(null);
                            throw th;
                        }
                        return ap1Var;
                    }
                    if (r2 == 3) {
                        bArr2 = oq0Var2.f26066p;
                        str2 = oq0Var2.f26065o;
                        xf5 xf5Var5 = oq0Var2.f26064n;
                        dz3Var3 = oq0Var2.f26063m;
                        lj0Var3 = oq0Var2.f26062l;
                        yy4.m12769w(objM3097K);
                        r4 = xf5Var5;
                        if (((Boolean) objM3097K).booleanValue()) {
                            dz3Var3.getClass();
                            str2.getClass();
                            String absolutePath2 = new File((File) dz3Var3.f6937j, str2).getAbsolutePath();
                            absolutePath2.getClass();
                            ej9 ej9Var2 = new ej9(bArr2, absolutePath2);
                            r4.mo11013g(null);
                            return ej9Var2;
                        }
                        lj0Var4 = lj0Var3;
                        r11 = r4;
                        str = str2;
                        dz3 dz3Var6 = dz3Var3;
                        try {
                            vd9VarM8844c = qp4.m8844c(lj0Var4.f19914e);
                            if (z14.m12812k(vd9VarM8844c.f36928r, eb9.f7441l) || nl8.m7654p0(vd9VarM8844c.f36919i) || !(((str3 = vd9VarM8844c.f36923m) == null || str3.length() == 0) && ((str4 = vd9VarM8844c.f36924n) == null || str4.length() == 0))) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            km3 km3Var = (km3) this.f8167k;
                            ho3 ho3Var = new ho3();
                            qp4.m8836E(ho3Var.f13108a, vd9VarM8844c);
                            ho3Var.m4637c(rn3.f30808b);
                            ep3 ep3Var = new ep3(ho3Var, km3Var);
                            qq0 qq0Var = new qq0(lj0Var4, this, dz3Var6, str, null);
                            oq0Var2.f26062l = null;
                            oq0Var2.f26063m = null;
                            oq0Var2.f26064n = r11;
                            oq0Var2.f26065o = null;
                            oq0Var2.f26066p = null;
                            oq0Var2.f26069s = 4;
                            objM3097K = ep3Var.m3097K(qq0Var, oq0Var2);
                            if (objM3097K != ap1Var) {
                                r1 = r11;
                            }
                            return ap1Var;
                        } catch (Throwable th) {
                            th = th;
                            r2 = r11;
                        }
                        r2.mo11013g(null);
                        throw th;
                    }
                    if (r2 != 4) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xf5 xf5Var6 = oq0Var2.f26064n;
                    yy4.m12769w(objM3097K);
                    r1 = xf5Var6;
                }
                ej9 ej9Var3 = (ej9) objM3097K;
                r1.mo11013g(null);
                return ej9Var3;
                long j = lj0Var2.f19912c;
                String str6 = lj0Var2.f19913d;
                String str7 = lj0Var2.f19910a;
                if (1 > j || j >= 33554433) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Pattern patternCompile = Pattern.compile("[a-fA-F0-9]{64}");
                patternCompile.getClass();
                str6.getClass();
                if (!patternCompile.matcher(str6).matches()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (!z14.m12812k(str7, "glb") && !z14.m12812k(str7, "usdz")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                String lowerCase = str6.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                String str8 = lowerCase + "." + str7;
                oq0Var2.f26062l = lj0Var2;
                oq0Var2.f26063m = dz3Var2;
                oq0Var2.f26064n = xf5Var;
                oq0Var2.f26065o = str8;
                oq0Var2.f26069s = 2;
                Object objM2782O2 = e65.m2782O((b12) dz3Var2.f6938k, new C0905yd(dz3Var2, str8, null, (byte) 1), oq0Var2);
                if (objM2782O2 != ap1Var) {
                    str = str8;
                    objM3097K = objM2782O2;
                    dz3Var3 = dz3Var2;
                    lj0Var3 = lj0Var2;
                    bArr = (byte[]) objM3097K;
                    if (bArr != null) {
                        lj0 lj0Var6 = lj0Var3;
                        r11 = xf5Var;
                        lj0Var4 = lj0Var6;
                        dz3 dz3Var7 = dz3Var3;
                        vd9VarM8844c = qp4.m8844c(lj0Var4.f19914e);
                        if (z14.m12812k(vd9VarM8844c.f36928r, eb9.f7441l)) {
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    so1 so1Var2 = (so1) this.f8166j;
                    pq0 pq0Var2 = new pq0(bArr, lj0Var3, null, (byte) 0);
                    oq0Var2.f26062l = lj0Var3;
                    oq0Var2.f26063m = dz3Var3;
                    oq0Var2.f26064n = xf5Var;
                    oq0Var2.f26065o = str;
                    oq0Var2.f26066p = bArr;
                    oq0Var2.f26069s = 3;
                    objM2782O = e65.m2782O(so1Var2, pq0Var2, oq0Var2);
                    if (objM2782O != ap1Var) {
                        xf5 xf5Var7 = xf5Var;
                        bArr2 = bArr;
                        objM3097K = objM2782O;
                        str2 = str;
                        r4 = xf5Var7;
                        if (((Boolean) objM3097K).booleanValue()) {
                            dz3Var3.getClass();
                            str2.getClass();
                            String absolutePath3 = new File((File) dz3Var3.f6937j, str2).getAbsolutePath();
                            absolutePath3.getClass();
                            ej9 ej9Var4 = new ej9(bArr2, absolutePath3);
                            r4.mo11013g(null);
                            return ej9Var4;
                        }
                        lj0Var4 = lj0Var3;
                        r11 = r4;
                        str = str2;
                        dz3 dz3Var8 = dz3Var3;
                        vd9VarM8844c = qp4.m8844c(lj0Var4.f19914e);
                        if (z14.m12812k(vd9VarM8844c.f36928r, eb9.f7441l)) {
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                        r2.mo11013g(null);
                        throw th;
                    }
                }
                return ap1Var;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            r2 = r4;
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m3104R(m83 m83Var) {
        ((f11) this.f8167k).mo3253d(new C0007a6(m83Var, this, null, (byte) 21));
    }

    /* JADX INFO: renamed from: S */
    public final void m3105S(String str) {
        ArrayList arrayList = (ArrayList) this.f8166j;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f8166j = arrayList;
        } else {
            arrayList.clear();
        }
        m3106T(str, arrayList);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9221. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: T */
    public final void m3106T(java.lang.String r23, java.util.ArrayList r24) {
        /*
            Method dump skipped, instruction units count: 922
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ep3.m3106T(java.lang.String, java.util.ArrayList):void");
    }

    /* JADX INFO: renamed from: U */
    public final void m3107U(hm8 hm8Var) {
        ce5 ce5Var = (ce5) this.f8167k;
        int[] iArr = ce5Var.f23082b;
        Object[] objArr = ce5Var.f23083c;
        long[] jArr = ce5Var.f23081a;
        int i = 2;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                int i4 = 0;
                while (i4 < i3) {
                    if ((255 & j) < 128) {
                        int i5 = (i2 << 3) + i4;
                        int i6 = iArr[i5];
                        am8 am8Var = (am8) objArr[i5];
                        bm8 bm8Var = am8Var.f1079c;
                        ep3 ep3Var = am8Var.f1081e;
                        int iOrdinal = bm8Var.ordinal();
                        if (iOrdinal == 0) {
                            am8Var.f1079c = bm8.f2952n;
                        } else if (iOrdinal == i) {
                            am8Var.f1079c = bm8.f2951m;
                            zo1 zo1VarM7465b1 = hm8Var.m7465b1();
                            xf8 xf8Var = am8Var.f1080d;
                            if (xf8Var != null) {
                                xf8Var.mo895i(null);
                            }
                            am8Var.f1080d = e65.m2776G(zo1VarM7465b1, null, null, new m98(ep3Var, am8Var, null, (byte) 3), 3);
                        } else if (iOrdinal == 3) {
                            zo1 zo1VarM7465b2 = hm8Var.m7465b1();
                            xf8 xf8Var2 = am8Var.f1080d;
                            if (xf8Var2 != null) {
                                xf8Var2.mo895i(null);
                            }
                            am8Var.f1080d = e65.m2776G(zo1VarM7465b2, null, null, new m98(ep3Var, am8Var, null, (byte) 3), 3);
                        }
                    }
                    j >>= 8;
                    i4++;
                    i = 2;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            }
            i2++;
            i = 2;
        }
    }

    /* JADX INFO: renamed from: V */
    public final z3a m3108V(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.f8166j;
        ExecutorC0779uz executorC0779uz = (ExecutorC0779uz) this.f8167k;
        boolean z = context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & 268435456) != 0;
        return (!z || z2) ? du4.m2553m(executorC0779uz, new CallableC0508no(context, intent, (byte) 3)).m12877e(executorC0779uz, new a55(context, intent, z2)) : m3084q(context, intent, z2);
    }

    /* JADX INFO: renamed from: W */
    public final void m3109W(String str, lw7 lw7Var) {
        j45 j45Var = (j45) this.f8166j;
        synchronized (((kj7) j45Var.f15695f)) {
            if (((LinkedHashMap) j45Var.f15696g).containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            ((LinkedHashMap) j45Var.f15696g).put(str, lw7Var);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m3110X() {
        try {
            ((FileLock) this.f8167k).release();
            ((FileChannel) this.f8166j).close();
        } catch (IOException e) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m3111Y() {
        if (!((j45) this.f8166j).f15692c) {
            fr2.m3619r("Can not perform this action after onSaveInstanceState");
            return;
        }
        sj7 sj7Var = (sj7) this.f8167k;
        if (sj7Var == null) {
            sj7Var = new sj7(this);
        }
        this.f8167k = sj7Var;
        try {
            qj4.class.getDeclaredConstructor(null);
            sj7 sj7Var2 = (sj7) this.f8167k;
            if (sj7Var2 != null) {
                sj7Var2.f32481a.add(qj4.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + qj4.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final float m3112Z(int i) {
        float fFloatValue;
        synchronized (this.f8166j) {
            am8 am8Var = (am8) ((ce5) this.f8167k).m7396b(i);
            fFloatValue = 0.0f;
            if (am8Var != null && am8Var.f1079c != bm8.f2951m) {
                fFloatValue = ((Number) am8Var.f1078b.m8478e()).floatValue();
            }
        }
        return fFloatValue;
    }

    @Override // p000.tm8
    /* JADX INFO: renamed from: a */
    public final boolean mo2691a(rg1 rg1Var) {
        return true;
    }

    @Override // p000.tm8
    public final um8 apply() {
        return ((gf4) this.f8166j).m4075e(this.f8167k);
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: b */
    public final void mo2232b(Object obj) {
        ((AtomicReference) this.f8166j).set((m55) obj);
        yj1 yj1Var = (yj1) this.f8167k;
        synchronized (yj1Var) {
            if (yj1Var.f41958i) {
                return;
            }
            yj1Var.f41958i = true;
            yj1Var.notifyAll();
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m3113b0(float[] fArr) {
        Matrix matrix;
        if (fArr == null) {
            matrix = null;
            this.f8166j = null;
        } else {
            Matrix matrix2 = (Matrix) this.f8166j;
            if (matrix2 == null) {
                matrix2 = new Matrix();
                this.f8166j = matrix2;
            }
            a25.m72z(matrix2, fArr);
            matrix = matrix2;
        }
        Shader shader = (Shader) this.f8167k;
        if (shader != null) {
            shader.setLocalMatrix(matrix);
        }
    }

    @Override // p000.ym8
    /* JADX INFO: renamed from: c */
    public final void mo3114c(xm8 xm8Var) {
        le5 le5Var = (le5) this.f8167k;
        le5Var.m6776a();
        qe5 qe5Var = (qe5) xm8Var.f40624j;
        Object[] objArr = qe5Var.f28685b;
        long[] jArr = qe5Var.f28686c;
        int i = qe5Var.f28688e;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object objM5104b = ((ih4) this.f8166j).m5104b(obj);
            int iM6779d = le5Var.m6779d(objM5104b);
            int i3 = iM6779d >= 0 ? le5Var.f19641c[iM6779d] : 0;
            if (i3 == 7) {
                xm8Var.remove(obj);
            } else {
                le5Var.m6783h(i3 + 1, objM5104b);
            }
            i = i2;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m3115c0(ku7 ku7Var, Object obj) {
        ku7Var.getClass();
        try {
            ((C0823w5) this.f8166j).m11390w(ku7Var, obj);
        } catch (SQLException e) {
            m3086s(e);
            ((C0860x5) this.f8167k).m11873A(ku7Var, obj);
        }
    }

    @Override // p000.tm8
    public final void cancel() {
        switch (this.f8165i) {
            case 14:
                break;
            default:
                if (!((h90) this.f8167k).compareAndSet(1, 1)) {
                    ((C0053bc) this.f8166j).mo240b();
                }
                break;
        }
    }

    @Override // p000.ey5
    /* JADX INFO: renamed from: d */
    public final Object mo2251d(p91 p91Var, ArrayList arrayList) {
        Object oq7Var;
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f8167k;
        Class clsM59m = a25.m59m(p91Var);
        Object dy5Var = concurrentHashMap.get(clsM59m);
        if (dy5Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsM59m, (dy5Var = new dy5()))) != null) {
            dy5Var = objPutIfAbsent;
        }
        dy5 dy5Var2 = (dy5) dy5Var;
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(new e74((b74) obj));
        }
        ConcurrentHashMap concurrentHashMap2 = dy5Var2.f6898a;
        Object obj2 = concurrentHashMap2.get(arrayList2);
        if (obj2 == null) {
            try {
                oq7Var = (a74) ((m83) this.f8166j).mo5o(p91Var, arrayList);
            } catch (Throwable th) {
                oq7Var = new oq7(th);
            }
            rq7 rq7Var = new rq7(oq7Var);
            Object objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(arrayList2, rq7Var);
            obj2 = objPutIfAbsent2 == null ? rq7Var : objPutIfAbsent2;
        }
        return ((rq7) obj2).f31014i;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m3116d0(ku7 ku7Var, ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                try {
                    ((C0823w5) this.f8166j).m11390w(ku7Var, obj);
                } catch (SQLException e) {
                    m3086s(e);
                    ((C0860x5) this.f8167k).m11873A(ku7Var, obj);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m3117e(m83 m83Var, pn1 pn1Var) {
        y86 y86Var;
        ff1 ff1Var;
        if (pn1Var instanceof y86) {
            y86Var = (y86) pn1Var;
            int i = y86Var.f41521o;
            if ((i & Integer.MIN_VALUE) != 0) {
                y86Var.f41521o = i - Integer.MIN_VALUE;
            } else {
                y86Var = new y86(this, pn1Var);
            }
        } else {
            y86Var = new y86(this, pn1Var);
        }
        Object obj = y86Var.f41519m;
        int i2 = y86Var.f41521o;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            ff1 ff1VarM11369d = C0823w5.m11369d();
            f11 f11Var = (f11) this.f8167k;
            lt0 lt0Var = new lt0(ff1VarM11369d, m83Var, this, null, (byte) 4);
            y86Var.f41518l = ff1VarM11369d;
            y86Var.f41521o = 1;
            if (f11Var.mo3251b(y86Var, lt0Var) != ap1Var) {
                ff1Var = ff1VarM11369d;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ff1Var = y86Var.f41518l;
        yy4.m12769w(obj);
        y86Var.f41518l = null;
        y86Var.f41521o = 2;
        Object objM866C = ff1Var.m866C(y86Var);
        return objM866C == ap1Var ? ap1Var : objM866C;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e0 */
    public final Object m3118e0(C0104cp c0104cp, pn1 pn1Var) {
        qv6 qv6Var;
        if (pn1Var instanceof qv6) {
            qv6Var = (qv6) pn1Var;
            int i = qv6Var.f29410o;
            if ((i & Integer.MIN_VALUE) != 0) {
                qv6Var.f29410o = i - Integer.MIN_VALUE;
            } else {
                qv6Var = new qv6(this, pn1Var);
            }
        } else {
            qv6Var = new qv6(this, pn1Var);
        }
        Object objM2782O = qv6Var.f29408m;
        int i2 = qv6Var.f29410o;
        if (i2 == 0) {
            yy4.m12769w(objM2782O);
            f22 f22Var = p92.f26968a;
            b12 b12Var = b12.f1947k;
            yk6 yk6Var = new yk6(this, c0104cp, null, (byte) 2);
            qv6Var.f29407l = c0104cp;
            qv6Var.f29410o = 1;
            objM2782O = e65.m2782O(b12Var, yk6Var, qv6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM2782O == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c0104cp = qv6Var.f29407l;
            yy4.m12769w(objM2782O);
        }
        Boolean bool = (Boolean) objM2782O;
        if (bool.booleanValue()) {
            this.f8167k = c0104cp;
        }
        return bool;
    }

    @Override // p000.tm8
    /* JADX INFO: renamed from: f */
    public final boolean mo2696f() {
        return true;
    }

    @Override // p000.ym8
    /* JADX INFO: renamed from: g */
    public final boolean mo3119g(Object obj, Object obj2) {
        ih4 ih4Var = (ih4) this.f8166j;
        return z14.m12812k(ih4Var.m5104b(obj), ih4Var.m5104b(obj2));
    }

    @Override // p000.tx0
    /* JADX INFO: renamed from: i */
    public final up4 mo3120i(Uri uri) {
        Uri uri2;
        switch (this.f8165i) {
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                oa1 oa1Var = (oa1) this.f8167k;
                if (oa1Var == null || (uri2 = (Uri) oa1Var.f25077k) == null || !uri2.equals(uri)) {
                    up4 up4VarMo3120i = ((tx0) this.f8166j).mo3120i(uri);
                    this.f8167k = new oa1(uri, up4VarMo3120i);
                    return up4VarMo3120i;
                }
                up4 up4Var = (up4) ((oa1) this.f8167k).f25078l;
                up4Var.getClass();
                return up4Var;
            default:
                return RunnableC0043b2.m830o(((tf1) this.f8166j).mo3120i(uri), new l75(this, (byte) 1), y82.f41511i);
        }
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: j */
    public final void mo2233j(Throwable th) {
        AtomicReference atomicReference = (AtomicReference) this.f8166j;
        x58 x58Var = x58.f39774b;
        xb6 xb6Var = xb6.f40067b;
        js3 js3Var = ms3.f22705j;
        fl7 fl7Var = fl7.f9570m;
        atomicReference.set(new m55(false, x58Var, xb6Var, fl7Var, fl7Var, Bundle.EMPTY));
        yj1 yj1Var = (yj1) this.f8167k;
        synchronized (yj1Var) {
            if (yj1Var.f41958i) {
                return;
            }
            yj1Var.f41958i = true;
            yj1Var.notifyAll();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3121k(Object obj, String str) {
        int length = str.length();
        String strValueOf = String.valueOf(obj);
        ((ArrayList) this.f8166j).add(tc5.m10173p(new StringBuilder(length + 1 + strValueOf.length()), str, "=", strValueOf));
    }

    @Override // p000.tx0
    /* JADX INFO: renamed from: l */
    public final up4 mo3122l(w45 w45Var) {
        Uri uri;
        byte[] bArr;
        switch (this.f8165i) {
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                oa1 oa1Var = (oa1) this.f8167k;
                if (oa1Var != null && (((uri = (Uri) oa1Var.f25077k) != null && uri.equals(w45Var.f38176n)) || ((bArr = (byte[]) oa1Var.f25076j) != null && Arrays.equals(bArr, w45Var.f38173k)))) {
                    up4 up4Var = (up4) ((oa1) this.f8167k).f25078l;
                    up4Var.getClass();
                    return up4Var;
                }
                up4 up4VarMo3122l = ((tx0) this.f8166j).mo3122l(w45Var);
                if (up4VarMo3122l == null) {
                    return null;
                }
                this.f8167k = new oa1(w45Var, up4VarMo3122l);
                return up4VarMo3122l;
            default:
                up4 up4VarMo3122l2 = ((tf1) this.f8166j).mo3122l(w45Var);
                if (up4VarMo3122l2 != null) {
                    return RunnableC0043b2.m830o(up4VarMo3122l2, new l75(this, (byte) 1), y82.f41511i);
                }
                return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m3123m(s71 s71Var, int i, int i2, int i3, boolean z) {
        int i4;
        kf5 kf5Var = (kf5) this.f8167k;
        int i5 = kf5Var.f17778k;
        boolean z2 = true;
        if (i5 == 0) {
            i4 = 0;
        } else if (i5 == 0) {
            px7.m8571h("MutableVector is empty.");
            return;
        } else {
            s71 s71Var2 = (s71) kf5Var.f17776i[i5 - 1];
            i4 = s71Var2.f31717b - s71Var2.f31719d;
        }
        if (s71Var == null) {
            int i6 = i - i4;
            s71Var = new s71(z, i, i2 + i3, i6, (i2 - i) + i6);
        } else {
            if (!s71Var.f31720e && !z) {
                z2 = false;
            }
            s71Var.f31720e = z2;
            if (s71Var.f31716a > i) {
                s71Var.f31716a = i;
                s71Var.f31718c = i;
            }
            int i7 = s71Var.f31717b;
            if (i2 > i7) {
                int i8 = i7 - s71Var.f31719d;
                s71Var.f31717b = i2;
                s71Var.f31719d = i2 - i8;
            } else {
                i2 = i7;
            }
            s71Var.f31717b = i2 + i3;
        }
        kf5Var.m6248b(s71Var);
    }

    /* JADX INFO: renamed from: n */
    public final bw8 m3124n(List list) {
        ql2 ql2Var;
        Exception e;
        try {
            int size = list.size();
            int i = 0;
            ql2Var = null;
            while (i < size) {
                try {
                    ql2 ql2Var2 = (ql2) list.get(i);
                    try {
                        ql2Var2.mo105a((lm2) this.f8167k);
                        i++;
                        ql2Var = ql2Var2;
                    } catch (Exception e2) {
                        e = e2;
                        ql2Var = ql2Var2;
                        StringBuilder sb = new StringBuilder();
                        int iM12329c = ((lm2) this.f8167k).f20044a.m12329c();
                        dx8 dx8VarM6896c = ((lm2) this.f8167k).m6896c();
                        lm2 lm2Var = (lm2) this.f8167k;
                        sb.append("Error while applying EditCommand batch to buffer (length=" + iM12329c + ", composition=" + dx8VarM6896c + ", selection=" + dx8.m2616i(qr4.m8900c(lm2Var.f20045b, lm2Var.f20046c)) + "):");
                        sb.append('\n');
                        xb1.m12065p0(list, sb, "\n", new s11(ql2Var, this, (byte) 18), 60);
                        throw new RuntimeException(sb.toString(), e);
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            lm2 lm2Var2 = (lm2) this.f8167k;
            lm2Var2.getClass();
            C0699st c0699st = new C0699st(lm2Var2.f20044a.toString());
            lm2 lm2Var3 = (lm2) this.f8167k;
            long jM8900c = qr4.m8900c(lm2Var3.f20045b, lm2Var3.f20046c);
            dx8 dx8Var = dx8.m2615h(((bw8) this.f8166j).f3362b) ? null : new dx8(jM8900c);
            bw8 bw8Var = new bw8(c0699st, dx8Var != null ? dx8Var.f6870a : qr4.m8900c(dx8.m2613f(jM8900c), dx8.m2614g(jM8900c)), ((lm2) this.f8167k).m6896c());
            this.f8166j = bw8Var;
            return bw8Var;
        } catch (Exception e4) {
            ql2Var = null;
            e = e4;
        }
    }

    @Override // p000.tx0
    /* JADX INFO: renamed from: o */
    public final up4 mo3125o(byte[] bArr) {
        byte[] bArr2;
        switch (this.f8165i) {
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                oa1 oa1Var = (oa1) this.f8167k;
                if (oa1Var == null || (bArr2 = (byte[]) oa1Var.f25076j) == null || !Arrays.equals(bArr2, bArr)) {
                    up4 up4VarMo3125o = ((tx0) this.f8166j).mo3125o(bArr);
                    this.f8167k = new oa1(bArr, up4VarMo3125o);
                    return up4VarMo3125o;
                }
                up4 up4Var = (up4) ((oa1) this.f8167k).f25078l;
                up4Var.getClass();
                return up4Var;
            default:
                return RunnableC0043b2.m830o(((tf1) this.f8166j).mo3125o(bArr), new l75(this, (byte) 1), y82.f41511i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: p */
    public final Object m3126p(xi5 xi5Var, pn1 pn1Var) {
        pd1 pd1Var;
        xi5 xi5Var2;
        boolean z;
        bi5 bi5Var = (bi5) this.f8166j;
        String str = bi5Var.f2695n;
        if (pn1Var instanceof pd1) {
            pd1Var = (pd1) pn1Var;
            int i = pd1Var.f27134o;
            if ((i & Integer.MIN_VALUE) != 0) {
                pd1Var.f27134o = i - Integer.MIN_VALUE;
            } else {
                pd1Var = new pd1(this, pn1Var);
            }
        } else {
            pd1Var = new pd1(this, pn1Var);
        }
        Object objM6768u = pd1Var.f27132m;
        int i2 = pd1Var.f27134o;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objM6768u);
            se7 se7VarM7572t = ni0.m7572t(((bi5) this.f8167k).f2697p.f7762j.f29074i);
            C0650rh c0650rh = new C0650rh(2, null, (byte) 8);
            pd1Var.f27131l = xi5Var;
            pd1Var.f27134o = 1;
            if (ld0.m6768u(se7VarM7572t, c0650rh, pd1Var) != ap1Var) {
            }
            return ap1Var;
        }
        if (i2 == 1) {
            xi5Var = pd1Var.f27131l;
            yy4.m12769w(objM6768u);
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xi5Var2 = pd1Var.f27131l;
            yy4.m12769w(objM6768u);
        }
        if (((en4) objM6768u) != en4.f8027m) {
            bi5 bi5VarM5113f = xi5Var2.f40371b.m5113f();
            z = z14.m12812k(bi5VarM5113f != null ? bi5VarM5113f.f2695n : null, str);
        }
        return Boolean.valueOf(z);
        bi5 bi5VarM5113f2 = xi5Var.f40371b.m5113f();
        if (!z14.m12812k(bi5VarM5113f2 != null ? bi5VarM5113f2.f2695n : null, str)) {
            return Boolean.FALSE;
        }
        se7 se7VarM7572t2 = ni0.m7572t(bi5Var.f2697p.f7762j.f29074i);
        C0650rh c0650rh2 = new C0650rh(2, null, (byte) 9);
        pd1Var.f27131l = xi5Var;
        pd1Var.f27134o = 2;
        objM6768u = ld0.m6768u(se7VarM7572t2, c0650rh2, pd1Var);
        if (objM6768u != ap1Var) {
            xi5Var2 = xi5Var;
            if (((en4) objM6768u) != en4.f8027m) {
                bi5 bi5VarM5113f3 = xi5Var2.f40371b.m5113f();
                if (z14.m12812k(bi5VarM5113f3 != null ? bi5VarM5113f3.f2695n : null, str)) {
                }
            }
            return Boolean.valueOf(z);
        }
        return ap1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m3127t(v02 v02Var, Throwable th, nn1 nn1Var) {
        ap3 ap3Var;
        if (nn1Var instanceof ap3) {
            ap3Var = (ap3) nn1Var;
            int i = ap3Var.f1436n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ap3Var.f1436n = i - Integer.MIN_VALUE;
            } else {
                ap3Var = new ap3(this, nn1Var);
            }
        } else {
            ap3Var = new ap3(this, nn1Var);
        }
        Object obj = ap3Var.f1434l;
        int i2 = ap3Var.f1436n;
        dc9 dc9Var = dc9.f5870a;
        if (i2 != 0) {
            if (i2 == 1) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        r34 r34Var = (r34) b04.m737A(v02Var.mo672f());
        if (th == null) {
            r34Var.m889d0(dc9Var);
        } else if (th instanceof CancellationException) {
            r34Var.m867D((CancellationException) th);
        } else {
            r34Var.m867D(e72.m2807a("Exception occurred during request execution", th));
        }
        i90 i90Var = qa2.f28556a;
        xj1 attributes = v02Var.m10857H().getAttributes();
        i90 i90Var2 = qa2.f28557b;
        attributes.getClass();
        i90Var2.getClass();
        if (!attributes.m12203c().containsKey(i90Var2)) {
            try {
                ld0.m6762o(v02Var.m10858b());
            } catch (Throwable unused) {
            }
        }
        ap3Var.f1436n = 1;
        Object objMo906t = r34Var.mo906t(ap3Var);
        ap1 ap1Var = ap1.f1423i;
        return objMo906t == ap1Var ? ap1Var : dc9Var;
    }

    @Override // p000.e04
    public final a04 toInstant() {
        throw new jy1(((String) this.f8166j) + " when parsing an Instant from \"" + ds7.m2479U(64, (String) this.f8167k) + '\"');
    }

    public final String toString() {
        int i = 0;
        switch (this.f8165i) {
            case 0:
                return "HttpStatement[" + ((ho3) this.f8166j).f13108a + ']';
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                StringBuilder sb = new StringBuilder("ChangeList(changes=[");
                kf5 kf5Var = (kf5) this.f8166j;
                Object[] objArr = kf5Var.f17776i;
                int i2 = kf5Var.f17778k;
                while (i < i2) {
                    s71 s71Var = (s71) objArr[i];
                    int i3 = s71Var.f31718c;
                    int i4 = s71Var.f31719d;
                    int i5 = s71Var.f31716a;
                    int i6 = s71Var.f31717b;
                    StringBuilder sbM10178u = tc5.m10178u("(", i3, ",", i4, ")->(");
                    sbM10178u.append(i5);
                    sbM10178u.append(",");
                    sbM10178u.append(i6);
                    sbM10178u.append(")");
                    sb.append(sbM10178u.toString());
                    if (i < ((kf5) this.f8166j).f17778k - 1) {
                        sb.append(", ");
                    }
                    i++;
                }
                sb.append("])");
                return sb.toString();
            case 19:
                StringBuilder sb2 = new StringBuilder(100);
                sb2.append(this.f8167k.getClass().getSimpleName());
                sb2.append('{');
                ArrayList arrayList = (ArrayList) this.f8166j;
                int size = arrayList.size();
                while (i < size) {
                    sb2.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb2.append(", ");
                    }
                    i++;
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b A[LOOP:0: B:7:0x0010->B:21:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005e A[EDGE_INSN: B:30:0x005e->B:22:0x005e BREAK  A[LOOP:0: B:7:0x0010->B:21:0x005b], SYNTHETIC] */
    /* JADX INFO: renamed from: u */
    public final void m3128u() {
        synchronized (this.f8166j) {
            ce5 ce5Var = (ce5) this.f8167k;
            long[] jArr = ce5Var.f23081a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                int i5 = ce5Var.f23082b[i4];
                                am8 am8Var = (am8) ce5Var.f23083c[i4];
                                if (am8Var.f1079c != bm8.f2951m && !am8Var.f1078b.m8479f()) {
                                    ce5Var.m1684h(i4);
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m3129v() {
        ((kf5) this.f8166j).m6253g();
    }

    /* JADX INFO: renamed from: w */
    public final Bundle m3130w(String str) {
        Bundle bundle;
        j45 j45Var = (j45) this.f8166j;
        if (!j45Var.f15691b) {
            fr2.m3619r("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle2 = (Bundle) j45Var.f15697h;
        if (bundle2 == null) {
            return null;
        }
        if (bundle2.containsKey(str)) {
            bundle = bundle2.getBundle(str);
            if (bundle == null) {
                nv4.m7766y(str);
                throw null;
            }
        } else {
            bundle = null;
        }
        bundle2.remove(str);
        if (bundle2.isEmpty()) {
            j45Var.f15697h = null;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: x */
    public final void m3131x(j23 j23Var, boolean z) {
        j23 j23Var2 = ((w23) this.f8166j).f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3131x(j23Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m3132y(j23 j23Var, boolean z) {
        w23 w23Var = (w23) this.f8166j;
        SignInHubActivity signInHubActivity = w23Var.f38025w.f18990w;
        j23 j23Var2 = w23Var.f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3132y(j23Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m3133z(j23 j23Var, boolean z) {
        j23 j23Var2 = ((w23) this.f8166j).f38027y;
        if (j23Var2 != null) {
            j23Var2.m5491j().f38017o.m3133z(j23Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f8167k).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                px7.m8567c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m3085r() {
    }

    public /* synthetic */ ep3(Object obj, byte b) {
        this.f8165i = b;
        this.f8166j = obj;
    }

    public /* synthetic */ ep3(Object obj, Object obj2, byte b) {
        this.f8165i = b;
        this.f8166j = obj;
        this.f8167k = obj2;
    }

    public /* synthetic */ ep3(Object obj) {
        this.f8165i = (byte) 19;
        this.f8167k = obj;
        this.f8166j = new ArrayList();
    }

    public ep3(String str, l14 l14Var, C0958zt c0958zt) {
        this.f8165i = (byte) 3;
        this.f8167k = str;
        this.f8166j = l14Var;
    }

    public ep3(Object obj, zo1 zo1Var, String str) {
        this.f8165i = (byte) 22;
        this.f8166j = obj;
        this.f8167k = fy5.m3814c(Integer.MAX_VALUE, 6, null);
        e65.m2776G(zo1Var, null, null, new C0092cf(this, null, (byte) 17), 3).mo878S(new oy4(this, (byte) 15));
    }

    public ep3(se7 se7Var, ex2 ex2Var, se7 se7Var2, gz4 gz4Var, db1 db1Var) {
        this.f8165i = (byte) 16;
        ex2Var.getClass();
        mg8 mg8VarM51e = a25.m51e(null);
        this.f8166j = mg8VarM51e;
        this.f8167k = ni0.m7572t(mg8VarM51e);
        e65.m2776G(db1Var, null, null, new C0280hh(se7Var, this, ex2Var, gz4Var, se7Var2, (nn1) null, (byte) 14), 3);
    }

    public ep3(w23 w23Var) {
        this.f8165i = (byte) 12;
        this.f8166j = w23Var;
        this.f8167k = new CopyOnWriteArrayList();
    }

    public ep3(ep3 ep3Var) {
        kf5 kf5Var;
        this.f8165i = (byte) 6;
        this.f8166j = new kf5(0, new s71[16]);
        this.f8167k = new kf5(0, new s71[16]);
        if (ep3Var == null || (kf5Var = (kf5) ep3Var.f8166j) == null) {
            return;
        }
        Object[] objArr = kf5Var.f17776i;
        int i = kf5Var.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            s71 s71Var = (s71) objArr[i2];
            ((kf5) this.f8166j).m6248b(new s71(s71Var.f31720e, s71Var.f31716a, s71Var.f31717b, s71Var.f31718c, s71Var.f31719d));
        }
    }

    public ep3(ho3 ho3Var, km3 km3Var) {
        this.f8165i = (byte) 0;
        ho3Var.getClass();
        km3Var.getClass();
        this.f8166j = ho3Var;
        this.f8167k = km3Var;
    }

    public ep3(C0053bc c0053bc) {
        this.f8165i = (byte) 20;
        this.f8166j = c0053bc;
        this.f8167k = new h90(0);
    }

    public ep3(Context context, byte b) {
        this.f8165i = b;
        switch (b) {
            case 23:
                SharedPreferences sharedPreferences = context.getSharedPreferences("lane_push", 0);
                this.f8166j = sharedPreferences;
                this.f8167k = new C0104cp(sharedPreferences.getString("owner", null), sharedPreferences.getBoolean("reset_pending", false));
                break;
            default:
                this.f8166j = context;
                this.f8167k = new ExecutorC0779uz((byte) 1);
                break;
        }
    }

    public /* synthetic */ ep3(byte b, boolean z) {
        this.f8165i = b;
    }

    public ep3(ih4 ih4Var) {
        this.f8165i = (byte) 15;
        this.f8166j = ih4Var;
        le5 le5Var = ap5.f1442a;
        this.f8167k = new le5();
    }

    public ep3(m83 m83Var) {
        this.f8165i = (byte) 8;
        this.f8166j = m83Var;
        this.f8167k = new ConcurrentHashMap();
    }
}
