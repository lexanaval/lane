package p000;

import android.app.PendingIntent;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.autofill.AutofillManager;
import com.skiy.lane.R;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d65 implements wa1, ey5, n48, fn2, hb7, ld8, qw7, bt8 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5579i;

    /* JADX INFO: renamed from: j */
    public Object f5580j;

    /* JADX INFO: renamed from: k */
    public Object f5581k;

    public d65(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        w55 w55Var;
        this.f5579i = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            fr2.m3618q("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = j25.f15607a;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (listQueryBroadcastReceivers.size() > 1) {
                C0863x8.m11952a0("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                C0863x8.m11939N("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            w55Var = new z55(context, str, bundle);
            this.f5580j = w55Var;
        } else if (i2 >= 29) {
            w55Var = new y55(context, str, bundle);
            this.f5580j = w55Var;
        } else if (i2 >= 28) {
            w55Var = new x55(context, str, bundle);
            this.f5580j = w55Var;
        } else {
            w55Var = new w55(context, str, bundle);
            this.f5580j = w55Var;
        }
        Looper looperMyLooper = Looper.myLooper();
        m2267w(new s55(), new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper));
        w55Var.f38235a.setMediaButtonReceiver(pendingIntent);
        vk1 vk1Var = new vk1();
        Collections.synchronizedSet(new HashSet());
        int i3 = Build.VERSION.SDK_INT;
        c65 c65Var = w55Var.f38237c;
        if (i3 >= 29) {
            vk1Var.f37208i = new o25(context, c65Var);
        } else {
            vk1Var.f37208i = new n25(context, c65Var);
        }
        this.f5581k = vk1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [nb5] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX INFO: renamed from: h */
    public static void m2244h(te4 te4Var) {
        if (te4Var.f33838X > 0) {
            if (te4Var.f33829O.f40186d == pe4.f27191m && !te4Var.m10247p() && !te4Var.m10248q() && !te4Var.f33839Y && te4Var.m10214L()) {
                nb5 nb5Var = (nb5) te4Var.f33828N.f13144g;
                if ((nb5Var.f23504l & 256) != 0) {
                    while (nb5Var != null) {
                        if ((nb5Var.f23503k & 256) != 0) {
                            ?? M11348K = nb5Var;
                            ?? kf5Var = 0;
                            while (M11348K != 0) {
                                if (M11348K instanceof sb3) {
                                    sb3 sb3Var = (sb3) M11348K;
                                    sb3Var.mo581p0(C0823w5.m11352O(sb3Var, 256));
                                } else if ((M11348K.f23503k & 256) != 0 && (M11348K instanceof k32)) {
                                    nb5 nb5Var2 = ((k32) M11348K).f17225x;
                                    int i = 0;
                                    M11348K = M11348K;
                                    kf5Var = kf5Var;
                                    while (nb5Var2 != null) {
                                        if ((nb5Var2.f23503k & 256) != 0) {
                                            i++;
                                            kf5Var = kf5Var;
                                            if (i == 1) {
                                                M11348K = nb5Var2;
                                            } else {
                                                if (kf5Var == 0) {
                                                    kf5Var = new kf5(0, new nb5[16]);
                                                }
                                                if (M11348K != 0) {
                                                    kf5Var.m6248b(M11348K);
                                                    M11348K = 0;
                                                }
                                                kf5Var.m6248b(nb5Var2);
                                            }
                                        }
                                        nb5Var2 = nb5Var2.f23506n;
                                        M11348K = M11348K;
                                        kf5Var = kf5Var;
                                    }
                                    if (i != 1) {
                                    }
                                }
                                M11348K = C0823w5.m11348K(kf5Var);
                            }
                        }
                        if ((nb5Var.f23504l & 256) == 0) {
                            break;
                        } else {
                            nb5Var = nb5Var.f23506n;
                        }
                    }
                }
            }
            te4Var.f33837W = false;
            kf5 kf5VarM10203A = te4Var.m10203A();
            Object[] objArr = kf5VarM10203A.f17776i;
            int i2 = kf5VarM10203A.f17778k;
            for (int i3 = 0; i3 < i2; i3++) {
                m2244h((te4) objArr[i3]);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static d65 m2245l(mn4 mn4Var) {
        return new d65(mn4Var, ((pk9) mn4Var).mo1183e());
    }

    /* JADX INFO: renamed from: A */
    public final void m2246A(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((a65) obj).f253j;
                if (hashSet.contains(Long.valueOf(j))) {
                    C0863x8.m11927B("MediaSessionCompat", ml1.m7221i(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        w55 w55Var = (w55) this.f5580j;
        MediaSession mediaSession = w55Var.f38235a;
        w55Var.f38242h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            a65 a65Var = (a65) obj2;
            MediaSession.QueueItem queueItem = a65Var.f254k;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(a65Var.f252i.m2766a(), a65Var.f253j);
                a65Var.f254k = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    /* JADX INFO: renamed from: B */
    public final yu5 m2247B(yu5 yu5Var) {
        boolean z;
        ws2 ws2Var = yu5Var.f42376j;
        C0826w8 c0826w8 = er3.f8259b;
        if (!C0823w5.m11387z((Bitmap.Config) C0863x8.m11933H(yu5Var, c0826w8)) || ((oe3) this.f5581k).mo7992l()) {
            z = false;
        } else {
            LinkedHashMap linkedHashMapM9498M = s05.m9498M(ws2Var.f39193a);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            if (config != null) {
                linkedHashMapM9498M.put(c0826w8, config);
            } else {
                linkedHashMapM9498M.remove(c0826w8);
            }
            ws2Var = new ws2(fy5.m3807Q(linkedHashMapM9498M));
            z = true;
        }
        return z ? new yu5(yu5Var.f42367a, yu5Var.f42368b, yu5Var.f42369c, yu5Var.f42370d, yu5Var.f42371e, yu5Var.f42372f, yu5Var.f42373g, yu5Var.f42374h, yu5Var.f42375i, ws2Var) : yu5Var;
    }

    @Override // p000.ld8
    /* JADX INFO: renamed from: a */
    public final float mo2248a(float f, float f2) {
        l12 l12Var = (l12) this.f5580j;
        int iM2603o = l12Var.m2603o();
        ky5 ky5Var = l12Var.f6849m;
        int i = ((tw5) ky5Var.getValue()).f34775c + iM2603o;
        if (i == 0) {
            return 0.0f;
        }
        int i2 = l12Var.f6841e;
        if (f < 0.0f) {
            i2++;
        }
        int iM7752k = nv4.m7752k(((int) (f2 / i)) + i2, 0, l12Var.mo2602n());
        l12Var.m2603o();
        int i3 = ((tw5) ky5Var.getValue()).f34775c;
        long j = i2;
        long j2 = j - 1;
        if (j2 < 0) {
            j2 = 0;
        }
        int i4 = (int) j2;
        long j3 = j + 1;
        if (j3 > 2147483647L) {
            j3 = 2147483647L;
        }
        int iAbs = Math.abs((nv4.m7752k(nv4.m7752k(iM7752k, i4, (int) j3), 0, l12Var.mo2602n()) - i2) * i) - i;
        int i5 = iAbs >= 0 ? iAbs : 0;
        float f3 = i5;
        return i5 == 0 ? f3 : Math.signum(f) * f3;
    }

    @Override // p000.ld8
    /* JADX INFO: renamed from: b */
    public final float mo2249b(float f) {
        l12 l12Var = (l12) this.f5580j;
        ko3 ko3Var = l12Var.m2601m().f34786n;
        List list = l12Var.m2601m().f34773a;
        int size = list.size();
        float f2 = Float.NEGATIVE_INFINITY;
        float f3 = Float.POSITIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            w15 w15Var = (w15) list.get(i);
            du4.m2565y(l12Var.m2601m());
            int i2 = l12Var.m2601m().f34778f;
            int i3 = l12Var.m2601m().f34776d;
            int i4 = l12Var.m2601m().f34774b;
            int i5 = w15Var.f37961j;
            l12Var.mo2602n();
            ko3Var.getClass();
            float f4 = i5 - 0.0f;
            if (f4 <= 0.0f && f4 > f2) {
                f2 = f4;
            }
            if (f4 >= 0.0f && f4 < f3) {
                f3 = f4;
            }
        }
        if (f2 == Float.NEGATIVE_INFINITY) {
            f2 = f3;
        }
        if (f3 == Float.POSITIVE_INFINITY) {
            f3 = f2;
        }
        if (!l12Var.mo2593d()) {
            if (nv4.m7765x(l12Var, f)) {
                f2 = 0.0f;
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
        }
        if (!l12Var.mo2592c()) {
            f2 = 0.0f;
            if (!nv4.m7765x(l12Var, f)) {
                f3 = 0.0f;
            }
        }
        Float fValueOf = Float.valueOf(f2);
        Float fValueOf2 = Float.valueOf(f3);
        float fFloatValue = fValueOf.floatValue();
        float fFloatValue2 = fValueOf2.floatValue();
        float fFloatValue3 = ((Number) ((C0821w3) this.f5581k).mo25g(Float.valueOf(f), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue();
        if (fFloatValue3 != fFloatValue && fFloatValue3 != fFloatValue2 && fFloatValue3 != 0.0f) {
            vy3.m11159c("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0");
        }
        if (fFloatValue3 == Float.POSITIVE_INFINITY || fFloatValue3 == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        return fFloatValue3;
    }

    @Override // p000.fn2
    /* JADX INFO: renamed from: c */
    public final Object mo2250c() {
        return (mc9) this.f5580j;
    }

    @Override // p000.ey5
    /* JADX INFO: renamed from: d */
    public final Object mo2251d(p91 p91Var, ArrayList arrayList) {
        Object oq7Var;
        Object obj = ((r91) this.f5581k).get(a25.m59m(p91Var));
        obj.getClass();
        df5 df5Var = (df5) obj;
        Object dy5Var = df5Var.f6045a.get();
        if (dy5Var == null) {
            synchronized (df5Var) {
                dy5Var = df5Var.f6045a.get();
                if (dy5Var == null) {
                    dy5Var = new dy5();
                    df5Var.f6045a = new SoftReference(dy5Var);
                }
            }
        }
        dy5 dy5Var2 = (dy5) dy5Var;
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(new e74((b74) obj2));
        }
        ConcurrentHashMap concurrentHashMap = dy5Var2.f6898a;
        Object obj3 = concurrentHashMap.get(arrayList2);
        if (obj3 == null) {
            try {
                oq7Var = (a74) ((m83) this.f5580j).mo5o(p91Var, arrayList);
            } catch (Throwable th) {
                oq7Var = new oq7(th);
            }
            rq7 rq7Var = new rq7(oq7Var);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList2, rq7Var);
            obj3 = objPutIfAbsent == null ? rq7Var : objPutIfAbsent;
        }
        return ((rq7) obj3).f31014i;
    }

    @Override // p000.fn2
    /* JADX INFO: renamed from: e */
    public final boolean mo2252e(CharSequence charSequence, int i, int i2, y99 y99Var) {
        if ((y99Var.f41574c & 4) > 0) {
            return true;
        }
        if (((mc9) this.f5580j) == null) {
            this.f5580j = new mc9(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((C0958zt) this.f5581k).getClass();
        ((mc9) this.f5580j).setSpan(new z99(y99Var), i, i2, 33);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m2253f() {
        Object[] objArr;
        kf5 kf5Var = (kf5) this.f5580j;
        Arrays.sort(kf5Var.f17776i, 0, kf5Var.f17778k, c03.f3508l);
        int i = kf5Var.f17778k;
        te4[] te4VarArr = (te4[]) this.f5581k;
        if (te4VarArr != null) {
            int length = te4VarArr.length;
            objArr = te4VarArr;
            if (length < i) {
                objArr = new te4[Math.max(16, i)];
            }
        } else {
            objArr = new te4[Math.max(16, i)];
        }
        this.f5581k = null;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = kf5Var.f17776i[i2];
        }
        kf5Var.m6253g();
        while (true) {
            i--;
            if (-1 >= i) {
                this.f5581k = objArr;
                return;
            }
            te4 te4Var = objArr[i];
            te4Var.getClass();
            if (te4Var.f33837W) {
                m2244h(te4Var);
            }
            objArr[i] = 0;
        }
    }

    @Override // p000.n48
    /* JADX INFO: renamed from: g */
    public final a74 mo2254g(p91 p91Var) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f5581k;
        Class clsM59m = a25.m59m(p91Var);
        Object v41Var = concurrentHashMap.get(clsM59m);
        if (v41Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsM59m, (v41Var = new v41((a74) ((y73) this.f5580j).mo37c(p91Var))))) != null) {
            v41Var = objPutIfAbsent;
        }
        return ((v41) v41Var).f36523a;
    }

    @Override // p000.hb7
    public final Object get() {
        return new ha5((Context) ((ct7) this.f5580j).f5083j, (oa1) ((rg2) this.f5581k).get());
    }

    @Override // p000.bt8
    /* JADX INFO: renamed from: i */
    public final void mo803i(bh1 bh1Var, k93 k93Var, int i) {
        String strM2880a;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(2134371430);
        int i2 = i | (k93Var2.m6070f(this) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            vv8 vv8Var = (vv8) this.f5580j;
            d39 d39Var = (d39) this.f5581k;
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, lb5.f19503i);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            if (vv8Var.m11142b().f37527k.length() == 0) {
                k93Var2.m6065c0(-2068291661);
                if (d39Var.f5440D) {
                    k93Var2.m6065c0(903113902);
                    strM2880a = ec4.m2880a((dl8) gj8.f11289s0.getValue(), new Object[0], k93Var2);
                } else {
                    k93Var2.m6065c0(903115565);
                    strM2880a = ec4.m2880a((dl8) tk8.f34267a.getValue(), new Object[0], k93Var2);
                }
                k93Var2.m6090p(false);
                pw8.m8565b(strM2880a, null, jo7.m5801h(4283453520L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(19), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239466);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-2067938974);
                k93Var2.m6090p(false);
            }
            ml1.m7230r(6, bh1Var, k93Var2, true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new rv8(this, bh1Var, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2255j(String str, PrintWriter printWriter) {
        tr4 tr4Var = (tr4) this.f5581k;
        if (tr4Var.f34572b.m5694e() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String strConcat = str.concat("    ");
            for (int i = 0; i < tr4Var.f34572b.m5694e(); i++) {
                sr4 sr4Var = (sr4) tr4Var.f34572b.m5695f(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(tr4Var.f34572b.m5692c(i));
                printWriter.print(": ");
                printWriter.println(sr4Var.toString());
                printWriter.print(strConcat);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(strConcat);
                printWriter.print("mLoader=");
                printWriter.println(sr4Var.f32763l);
                sz9 sz9Var = sr4Var.f32763l;
                String strConcat2 = strConcat.concat("  ");
                sz9Var.getClass();
                printWriter.print(strConcat2);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mListener=");
                printWriter.println(sz9Var.f33144a);
                if (sz9Var.f33145b || sz9Var.f33148e) {
                    printWriter.print(strConcat2);
                    printWriter.print("mStarted=");
                    printWriter.print(sz9Var.f33145b);
                    printWriter.print(" mContentChanged=");
                    printWriter.print(sz9Var.f33148e);
                    printWriter.print(" mProcessingChange=");
                    printWriter.println(false);
                }
                if (sz9Var.f33146c || sz9Var.f33147d) {
                    printWriter.print(strConcat2);
                    printWriter.print("mAbandoned=");
                    printWriter.print(sz9Var.f33146c);
                    printWriter.print(" mReset=");
                    printWriter.println(sz9Var.f33147d);
                }
                if (sz9Var.f33150g != null) {
                    printWriter.print(strConcat2);
                    printWriter.print("mTask=");
                    printWriter.print(sz9Var.f33150g);
                    printWriter.print(" waiting=");
                    sz9Var.f33150g.getClass();
                    printWriter.println(false);
                }
                if (sz9Var.f33151h != null) {
                    printWriter.print(strConcat2);
                    printWriter.print("mCancellingTask=");
                    printWriter.print(sz9Var.f33151h);
                    printWriter.print(" waiting=");
                    sz9Var.f33151h.getClass();
                    printWriter.println(false);
                }
                if (sr4Var.f32765n != null) {
                    printWriter.print(strConcat);
                    printWriter.print("mCallbacks=");
                    printWriter.println(sr4Var.f32765n);
                    xa1 xa1Var = sr4Var.f32765n;
                    String strConcat3 = strConcat.concat("  ");
                    xa1Var.getClass();
                    printWriter.print(strConcat3);
                    printWriter.print("mDeliveredData=");
                    printWriter.println(xa1Var.f40003j);
                }
                printWriter.print(strConcat);
                printWriter.print("mData=");
                sz9 sz9Var2 = sr4Var.f32763l;
                Object obj = sr4Var.f9277e;
                Object obj2 = obj != fe5.f9272k ? obj : null;
                sz9Var2.getClass();
                StringBuilder sb = new StringBuilder(64);
                if (obj2 == null) {
                    sb.append("null");
                } else {
                    Class<?> cls = obj2.getClass();
                    sb.append(cls.getSimpleName());
                    sb.append("{");
                    sb.append(Integer.toHexString(System.identityHashCode(cls)));
                    sb.append("}");
                }
                printWriter.println(sb.toString());
                printWriter.print(strConcat);
                printWriter.print("mStarted=");
                printWriter.println(sr4Var.f9275c > 0);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final ClipboardManager m2256k() {
        ClipboardManager clipboardManager = (ClipboardManager) this.f5581k;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        Object systemService = ((Context) this.f5580j).getSystemService("clipboard");
        systemService.getClass();
        ClipboardManager clipboardManager2 = (ClipboardManager) systemService;
        this.f5581k = clipboardManager2;
        return clipboardManager2;
    }

    /* JADX INFO: renamed from: m */
    public final AutofillManager m2257m() {
        AutofillManager autofillManager = (AutofillManager) this.f5581k;
        if (autofillManager != null) {
            return autofillManager;
        }
        AutofillManager autofillManager2 = (AutofillManager) ((Context) this.f5580j).getSystemService(AutofillManager.class);
        if (autofillManager2 != null) {
            this.f5581k = autofillManager2;
            return autofillManager2;
        }
        fr2.m3619r("Could not locate AutofillManager from context");
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final synchronized Map m2258n() {
        Map mapUnmodifiableMap;
        mapUnmodifiableMap = (Map) this.f5581k;
        if (mapUnmodifiableMap == null) {
            mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap((HashMap) this.f5580j));
            this.f5581k = mapUnmodifiableMap;
        }
        return mapUnmodifiableMap;
    }

    @Override // p000.qw7
    /* JADX INFO: renamed from: o */
    public final Object mo2259o(Object obj) {
        return ((y73) this.f5581k).mo37c(obj);
    }

    /* JADX INFO: renamed from: p */
    public final String m2260p(String str) {
        String str2 = (String) this.f5581k;
        Resources resources = (Resources) this.f5580j;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m2261q(k75 k75Var, String str) {
        int i = k75Var.f17394b;
        Context context = (Context) this.f5580j;
        if (i < 0) {
            return context.getPackageManager().checkPermission(str, k75Var.f17393a) == 0;
        }
        return context.checkPermission(str, i, k75Var.f17395c) == 0;
    }

    /* JADX INFO: renamed from: r */
    public final void m2262r() throws IOException {
        String str = (String) this.f5580j;
        if (((FileChannel) this.f5581k) == null) {
            try {
                File file = new File(str);
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                this.f5581k = channel;
                if (channel != null) {
                    channel.lock();
                }
            } catch (Throwable th) {
                FileChannel fileChannel = (FileChannel) this.f5581k;
                if (fileChannel != null) {
                    fileChannel.close();
                }
                this.f5581k = null;
                throw new IllegalStateException(ml1.m7224l("Unable to lock file: '", str, "'."), th);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m2263s(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 27) {
            m2257m().notifyViewVisibilityChanged(view, i, z);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m2264t(z03 z03Var) {
        wr2 wr2Var = (wr2) this.f5581k;
        ct7 ct7Var = (ct7) this.f5580j;
        int i = z03Var.f42565b;
        if (i == 0) {
            wr2Var.execute(new a93(ct7Var, z03Var.f42564a, (byte) 2));
        } else {
            wr2Var.execute(new f61(ct7Var, i));
        }
    }

    public final String toString() {
        switch (this.f5579i) {
            case 15:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((mn4) this.f5580j).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0060  */
    /* JADX WARN: Code duplicated, block: B:16:0x007f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0092  */
    /* JADX WARN: Code duplicated, block: B:22:0x009a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:23:0x009c  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    /* JADX INFO: renamed from: u */
    public final yu5 m2265u(br3 br3Var, hb8 hb8Var) {
        Context context;
        boolean z;
        boolean z2;
        hb8 hb8Var2;
        boolean z3;
        boolean z4;
        LinkedHashMap linkedHashMap;
        Context context2 = br3Var.f3157a;
        dx7 dx7Var = br3Var.f3171o;
        tu6 tu6Var = br3Var.f3172p;
        String str = br3Var.f3161e;
        ku2 ku2Var = br3Var.f3162f;
        w41 w41Var = br3Var.f3167k;
        w41 w41Var2 = br3Var.f3168l;
        w41 w41Var3 = br3Var.f3169m;
        C0826w8 c0826w8 = er3.f8259b;
        Bitmap.Config config = (Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8);
        C0826w8 c0826w9 = er3.f8264g;
        boolean zBooleanValue = ((Boolean) C0863x8.m11932G(br3Var, c0826w9)).booleanValue();
        C0826w8 c0826w10 = dr3.f6558a;
        if (!((List) C0863x8.m11932G(br3Var, c0826w10)).isEmpty()) {
            context = context2;
            if (!r00.m9097l(qh9.f28839a, (Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8))) {
                z = false;
            }
            if (C0823w5.m11387z((Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8))) {
                if (C0823w5.m11387z((Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8)) || ((Boolean) C0863x8.m11932G(br3Var, er3.f8263f)).booleanValue()) {
                    z2 = z;
                    hb8Var2 = hb8Var;
                    if (!((oe3) this.f5581k).mo7991b(hb8Var2)) {
                    }
                    if (z2 || !z3) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    if (zBooleanValue || !((List) C0863x8.m11932G(br3Var, c0826w10)).isEmpty() || config == Bitmap.Config.ALPHA_8) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    linkedHashMap = new LinkedHashMap(s05.m9527z(br3Var.f3175s.f43759e.f39193a, br3Var.f3173q.f39193a));
                    if (config != ((Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8))) {
                        if (config != null) {
                            linkedHashMap.put(c0826w8, config);
                        } else {
                            linkedHashMap.remove(c0826w8);
                        }
                    }
                    if (z4 != ((Boolean) C0863x8.m11932G(br3Var, c0826w9)).booleanValue()) {
                        linkedHashMap.put(c0826w9, Boolean.valueOf(z4));
                    }
                    return new yu5(context, hb8Var2, dx7Var, tu6Var, str, ku2Var, w41Var, w41Var2, w41Var3, new ws2(fy5.m3807Q(linkedHashMap)));
                }
                z2 = z;
                hb8Var2 = hb8Var;
                z3 = false;
                if (z2) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (zBooleanValue) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                linkedHashMap = new LinkedHashMap(s05.m9527z(br3Var.f3175s.f43759e.f39193a, br3Var.f3173q.f39193a));
                if (config != ((Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8))) {
                    if (config != null) {
                        linkedHashMap.put(c0826w8, config);
                    } else {
                        linkedHashMap.remove(c0826w8);
                    }
                }
                if (z4 != ((Boolean) C0863x8.m11932G(br3Var, c0826w9)).booleanValue()) {
                    linkedHashMap.put(c0826w9, Boolean.valueOf(z4));
                }
                return new yu5(context, hb8Var2, dx7Var, tu6Var, str, ku2Var, w41Var, w41Var2, w41Var3, new ws2(fy5.m3807Q(linkedHashMap)));
            }
            z2 = z;
            hb8Var2 = hb8Var;
            z3 = true;
            if (z2) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.ARGB_8888;
            }
            if (zBooleanValue) {
                z4 = false;
            } else {
                z4 = false;
            }
            linkedHashMap = new LinkedHashMap(s05.m9527z(br3Var.f3175s.f43759e.f39193a, br3Var.f3173q.f39193a));
            if (config != ((Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8))) {
                if (config != null) {
                    linkedHashMap.put(c0826w8, config);
                } else {
                    linkedHashMap.remove(c0826w8);
                }
            }
            if (z4 != ((Boolean) C0863x8.m11932G(br3Var, c0826w9)).booleanValue()) {
                linkedHashMap.put(c0826w9, Boolean.valueOf(z4));
            }
            return new yu5(context, hb8Var2, dx7Var, tu6Var, str, ku2Var, w41Var, w41Var2, w41Var3, new ws2(fy5.m3807Q(linkedHashMap)));
        }
        context = context2;
        z = true;
        if (C0823w5.m11387z((Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8))) {
            if (C0823w5.m11387z((Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8))) {
                z2 = z;
                hb8Var2 = hb8Var;
                if (!((oe3) this.f5581k).mo7991b(hb8Var2)) {
                }
                if (z2) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (zBooleanValue) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                linkedHashMap = new LinkedHashMap(s05.m9527z(br3Var.f3175s.f43759e.f39193a, br3Var.f3173q.f39193a));
                if (config != ((Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8))) {
                    if (config != null) {
                        linkedHashMap.put(c0826w8, config);
                    } else {
                        linkedHashMap.remove(c0826w8);
                    }
                }
                if (z4 != ((Boolean) C0863x8.m11932G(br3Var, c0826w9)).booleanValue()) {
                    linkedHashMap.put(c0826w9, Boolean.valueOf(z4));
                }
                return new yu5(context, hb8Var2, dx7Var, tu6Var, str, ku2Var, w41Var, w41Var2, w41Var3, new ws2(fy5.m3807Q(linkedHashMap)));
            }
            z2 = z;
            hb8Var2 = hb8Var;
            if (!((oe3) this.f5581k).mo7991b(hb8Var2)) {
            }
            if (z2) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.ARGB_8888;
            }
            if (zBooleanValue) {
                z4 = false;
            } else {
                z4 = false;
            }
            linkedHashMap = new LinkedHashMap(s05.m9527z(br3Var.f3175s.f43759e.f39193a, br3Var.f3173q.f39193a));
            if (config != ((Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8))) {
                if (config != null) {
                    linkedHashMap.put(c0826w8, config);
                } else {
                    linkedHashMap.remove(c0826w8);
                }
            }
            if (z4 != ((Boolean) C0863x8.m11932G(br3Var, c0826w9)).booleanValue()) {
                linkedHashMap.put(c0826w9, Boolean.valueOf(z4));
            }
            return new yu5(context, hb8Var2, dx7Var, tu6Var, str, ku2Var, w41Var, w41Var2, w41Var3, new ws2(fy5.m3807Q(linkedHashMap)));
            z3 = false;
            if (z2) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.ARGB_8888;
            }
            if (zBooleanValue) {
                z4 = false;
            } else {
                z4 = false;
            }
            linkedHashMap = new LinkedHashMap(s05.m9527z(br3Var.f3175s.f43759e.f39193a, br3Var.f3173q.f39193a));
            if (config != ((Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8))) {
                if (config != null) {
                    linkedHashMap.put(c0826w8, config);
                } else {
                    linkedHashMap.remove(c0826w8);
                }
            }
            if (z4 != ((Boolean) C0863x8.m11932G(br3Var, c0826w9)).booleanValue()) {
                linkedHashMap.put(c0826w9, Boolean.valueOf(z4));
            }
            return new yu5(context, hb8Var2, dx7Var, tu6Var, str, ku2Var, w41Var, w41Var2, w41Var3, new ws2(fy5.m3807Q(linkedHashMap)));
        }
        z2 = z;
        hb8Var2 = hb8Var;
        z3 = true;
        if (z2) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        if (zBooleanValue) {
            z4 = false;
        } else {
            z4 = false;
        }
        linkedHashMap = new LinkedHashMap(s05.m9527z(br3Var.f3175s.f43759e.f39193a, br3Var.f3173q.f39193a));
        if (config != ((Bitmap.Config) C0863x8.m11932G(br3Var, c0826w8))) {
            if (config != null) {
                linkedHashMap.put(c0826w8, config);
            } else {
                linkedHashMap.remove(c0826w8);
            }
        }
        if (z4 != ((Boolean) C0863x8.m11932G(br3Var, c0826w9)).booleanValue()) {
            linkedHashMap.put(c0826w9, Boolean.valueOf(z4));
        }
        return new yu5(context, hb8Var2, dx7Var, tu6Var, str, ku2Var, w41Var, w41Var2, w41Var3, new ws2(fy5.m3807Q(linkedHashMap)));
    }

    @Override // p000.qw7
    /* JADX INFO: renamed from: v */
    public final Object mo2266v(gv7 gv7Var, Object obj) {
        return ((m83) this.f5580j).mo5o(gv7Var, obj);
    }

    /* JADX INFO: renamed from: w */
    public final void m2267w(u55 u55Var, Handler handler) {
        w55 w55Var = (w55) this.f5580j;
        synchronized (w55Var.f38238d) {
            w55Var.f38246l = u55Var;
            w55Var.f38235a.setCallback((t55) u55Var.f35130c, handler);
            synchronized (u55Var.f35129b) {
                try {
                    u55Var.f35131d = new WeakReference(w55Var);
                    i25 i25Var = (i25) u55Var.f35132e;
                    if (i25Var != null) {
                        i25Var.removeCallbacksAndMessages(null);
                    }
                    u55Var.f35132e = new i25(u55Var, handler.getLooper());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m2268x(y45 y45Var) {
        w55 w55Var = (w55) this.f5580j;
        w55Var.f38243i = y45Var;
        MediaSession mediaSession = w55Var.f38235a;
        Bundle bundle = y45Var.f41294i;
        MediaMetadata mediaMetadataBuild = y45Var.f41295j;
        if (mediaMetadataBuild == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) y45.f41292k.get(str);
                    if (num == null) {
                        num = -1;
                    }
                    int iIntValue = num.intValue();
                    if (iIntValue == 0) {
                        builder.putLong(str, bundle.getLong(str));
                    } else if (iIntValue == 1) {
                        builder.putText(str, bundle.getCharSequence(str));
                    } else if (iIntValue == 2) {
                        builder.putBitmap(str, (Bitmap) bundle.getParcelable(str));
                    } else if (iIntValue != 3) {
                        Object obj = bundle.get(str);
                        if (obj == null || (obj instanceof CharSequence)) {
                            builder.putText(str, (CharSequence) obj);
                        } else if (obj instanceof Long) {
                            builder.putLong(str, ((Long) obj).longValue());
                        }
                    } else {
                        builder.putRating(str, (Rating) bundle.getParcelable(str));
                    }
                }
            } catch (RuntimeException e) {
                C0863x8.m11954b0("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e);
            }
            mediaMetadataBuild = builder.build();
            y45Var.f41295j = mediaMetadataBuild;
        }
        mediaSession.setMetadata(mediaMetadataBuild);
    }

    /* JADX INFO: renamed from: y */
    public final void m2269y(ua6 ua6Var) {
        RemoteCallbackList remoteCallbackList;
        w55 w55Var = (w55) this.f5580j;
        w55Var.f38241g = ua6Var;
        synchronized (w55Var.f38238d) {
            int iBeginBroadcast = w55Var.f38240f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = w55Var.f38240f;
                if (iBeginBroadcast < 0) {
                    break;
                }
                try {
                    ((zp3) remoteCallbackList.getBroadcastItem(iBeginBroadcast)).mo7076h(ua6Var);
                } catch (RemoteException | SecurityException e) {
                    C0863x8.m11927B("MediaSessionCompat", "Dead object in setPlaybackState.", e);
                }
                iBeginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = w55Var.f38235a;
        PlaybackState playbackStateBuild = ua6Var.f35357t;
        if (playbackStateBuild == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(ua6Var.f35346i, ua6Var.f35347j, ua6Var.f35349l, ua6Var.f35353p);
            builder.setBufferedPosition(ua6Var.f35348k);
            builder.setActions(ua6Var.f35350m);
            builder.setErrorMessage(ua6Var.f35352o);
            for (ta6 ta6Var : ua6Var.f35354q) {
                ta6Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(ta6Var.f33618i, ta6Var.f33619j, ta6Var.f33620k);
                builder2.setExtras(ta6Var.f33621l);
                PlaybackState.CustomAction customActionBuild = builder2.build();
                if (customActionBuild != null) {
                    builder.addCustomAction(customActionBuild);
                }
            }
            builder.setActiveQueueItemId(ua6Var.f35355r);
            builder.setExtras(ua6Var.f35356s);
            playbackStateBuild = builder.build();
            ua6Var.f35357t = playbackStateBuild;
        }
        mediaSession.setPlaybackState(playbackStateBuild);
    }

    /* JADX INFO: renamed from: z */
    public final void m2270z(k90 k90Var) {
        MediaSession mediaSession = ((w55) this.f5580j).f38235a;
        AudioAttributes audioAttributesBuild = k90Var.f17448h;
        if (audioAttributesBuild == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(k90Var.f17441a).setFlags(k90Var.f17442b).setUsage(k90Var.f17443c);
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                usage.setAllowedCapturePolicy(k90Var.f17444d);
                usage.setHapticChannelsMuted(k90Var.f17447g);
            }
            if (i >= 32) {
                usage.setSpatializationBehavior(k90Var.f17445e);
                usage.setIsContentSpatialized(k90Var.f17446f);
            }
            audioAttributesBuild = usage.build();
            k90Var.f17448h = audioAttributesBuild;
        }
        mediaSession.setPlaybackToLocal(audioAttributesBuild);
    }

    public /* synthetic */ d65(Context context, byte b) {
        this.f5579i = b;
        this.f5580j = context;
    }

    public /* synthetic */ d65(Object obj, Object obj2, byte b) {
        this.f5579i = b;
        this.f5580j = obj;
        this.f5581k = obj2;
    }

    public d65(Context context) {
        this.f5579i = (byte) 27;
        tt4.m10387m(context);
        Resources resources = context.getResources();
        this.f5580j = resources;
        this.f5581k = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public d65(byte b) {
        this.f5579i = b;
        switch (b) {
            case 12:
                this.f5580j = new HashMap();
                break;
            case 18:
                this.f5580j = new xe5();
                this.f5581k = new xe5();
                break;
            case 19:
                this.f5580j = new kf5(0, new te4[16]);
                break;
            default:
                this.f5580j = new yi9(true);
                this.f5581k = new yi9(true);
                break;
        }
    }

    public d65(dc1 dc1Var) {
        this.f5579i = (byte) 8;
        this.f5580j = dc1Var;
        this.f5581k = new ArrayList();
    }

    public d65(String str) {
        this.f5579i = (byte) 11;
        this.f5580j = str.concat(".lck");
    }

    public d65(ff7 ff7Var) {
        Object c0958zt;
        this.f5579i = (byte) 2;
        this.f5580j = ff7Var;
        if (pe3.f27186a) {
            c0958zt = new yj1(false);
        } else {
            int i = Build.VERSION.SDK_INT;
            if (i != 26 && i != 27) {
                c0958zt = new yj1(true);
            } else {
                c0958zt = new C0958zt((byte) 20);
            }
        }
        this.f5581k = c0958zt;
    }

    public d65(l12 l12Var, C0821w3 c0821w3, ww5 ww5Var) {
        this.f5579i = (byte) 20;
        this.f5580j = l12Var;
        this.f5581k = c0821w3;
    }

    public d65(ExecutorService executorService) {
        this.f5579i = (byte) 23;
        this.f5581k = new n00(0);
        this.f5580j = executorService;
    }

    public d65(mn4 mn4Var, ok9 ok9Var) {
        this.f5579i = (byte) 15;
        this.f5580j = mn4Var;
        ok9Var.getClass();
        ir1 ir1Var = ir1.f15048b;
        ir1Var.getClass();
        s58 s58Var = new s58(ok9Var, tr4.f34571d, ir1Var);
        p91 p91VarM3566a = fk7.m3566a(tr4.class);
        String strM8337c = p91VarM3566a.m8337c();
        if (strM8337c != null) {
            this.f5581k = (tr4) s58Var.m9604M(p91VarM3566a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strM8337c));
        } else {
            fr2.m3618q("Local and anonymous classes can not be ViewModels");
            throw null;
        }
    }

    public d65(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f5579i = (byte) 4;
        this.f5580j = new float[]{f, f2, f3};
        this.f5581k = new float[]{f4, f5, f6};
    }

    public d65(String str, y73 y73Var) {
        this.f5579i = (byte) 13;
        str.getClass();
        this.f5580j = str;
        this.f5581k = y73Var;
    }

    public d65(m83 m83Var) {
        this.f5579i = (byte) 6;
        this.f5580j = m83Var;
        this.f5581k = new r91();
    }

    public d65(y73 y73Var) {
        this.f5579i = (byte) 7;
        this.f5580j = y73Var;
        this.f5581k = new ConcurrentHashMap();
    }

    public /* synthetic */ d65(byte b, boolean z) {
        this.f5579i = b;
    }
}
