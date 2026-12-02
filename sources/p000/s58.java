package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.filament.Engine;
import com.google.android.filament.IndirectLight;
import com.google.android.filament.Texture;
import com.google.android.filament.gltfio.AssetLoader;
import com.google.android.filament.gltfio.UbershaderProvider;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s58 implements je8, z83, oi9, hb7 {

    /* JADX INFO: renamed from: n */
    public static s58 f31631n;

    /* JADX INFO: renamed from: o */
    public static final qx5 f31632o = new qx5();

    /* JADX INFO: renamed from: p */
    public static final cl8 f31633p = new cl8("_root_");

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31634i;

    /* JADX INFO: renamed from: j */
    public Object f31635j;

    /* JADX INFO: renamed from: k */
    public Object f31636k;

    /* JADX INFO: renamed from: l */
    public Object f31637l;

    /* JADX INFO: renamed from: m */
    public Object f31638m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.content.Context, android.content.res.Resources] */
    public s58(fn5 fn5Var) {
        byte b;
        int i;
        ArrayList arrayList;
        String str;
        int i2;
        this.f31634i = (byte) 16;
        this.f31638m = new Bundle();
        this.f31637l = fn5Var;
        Context context = fn5Var.f9641a;
        ArrayList arrayList2 = fn5Var.f9664x;
        ArrayList arrayList3 = fn5Var.f9643c;
        ArrayList arrayList4 = fn5Var.f9644d;
        this.f31635j = context;
        Notification.Builder builder = new Notification.Builder(context, fn5Var.f9660t);
        this.f31636k = builder;
        Notification notification = fn5Var.f9663w;
        ?? r11 = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(fn5Var.f9645e).setContentText(fn5Var.f9646f).setContentInfo(null).setContentIntent(fn5Var.f9647g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(fn5Var.f9649i).setProgress(0, 0, false);
        IconCompat iconCompat = fn5Var.f9648h;
        builder.setLargeIcon(iconCompat == null ? null : yb4.m12568B(iconCompat, context));
        builder.setSubText(null).setUsesChronometer(fn5Var.f9652l).setPriority(fn5Var.f9650j);
        ArrayList arrayList5 = fn5Var.f9642b;
        int size = arrayList5.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList5.get(i3);
            i3++;
            bn5 bn5Var = (bn5) obj;
            IconCompat iconCompatM477a = bn5Var.f2964b;
            if (iconCompatM477a == null && (i2 = bn5Var.f2967e) != 0) {
                iconCompatM477a = IconCompat.m477a(r11, "", i2);
                bn5Var.f2964b = iconCompatM477a;
            }
            boolean z = bn5Var.f2965c;
            Bundle bundle = bn5Var.f2963a;
            ArrayList arrayList6 = arrayList5;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompatM477a != null ? yb4.m12568B(iconCompatM477a, r11) : r11, bn5Var.f2968f, bn5Var.f2969g);
            Bundle bundle2 = new Bundle(bundle);
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            builder2.setAllowGeneratedReplies(z);
            bundle2.putInt("android.support.action.semanticAction", 0);
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 28) {
                gn1.m4195s(builder2);
            }
            if (i4 >= 29) {
                AbstractC0109cu.m2145m(builder2);
            }
            if (i4 >= 31) {
                AbstractC0209fk.m3564g(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", bn5Var.f2966d);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.f31636k).addAction(builder2.build());
            arrayList5 = arrayList6;
            r11 = 0;
        }
        Bundle bundle3 = fn5Var.f9657q;
        if (bundle3 != null) {
            ((Bundle) this.f31638m).putAll(bundle3);
        }
        ((Notification.Builder) this.f31636k).setShowWhen(fn5Var.f9651k);
        ((Notification.Builder) this.f31636k).setLocalOnly(fn5Var.f9655o);
        ((Notification.Builder) this.f31636k).setGroup(fn5Var.f9654n);
        ((Notification.Builder) this.f31636k).setSortKey(null);
        ((Notification.Builder) this.f31636k).setGroupSummary(false);
        ((Notification.Builder) this.f31636k).setCategory(fn5Var.f9656p);
        ((Notification.Builder) this.f31636k).setColor(fn5Var.f9658r);
        ((Notification.Builder) this.f31636k).setVisibility(fn5Var.f9659s);
        ((Notification.Builder) this.f31636k).setPublicVersion(null);
        ((Notification.Builder) this.f31636k).setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList3.get(i5);
                    i5++;
                    CharSequence charSequence = ((c26) obj2).f3571a;
                    if (charSequence != null) {
                        str = "name:" + ((Object) charSequence);
                    } else {
                        str = "";
                    }
                    arrayList.add(str);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    p00 p00Var = new p00(arrayList2.size() + arrayList.size());
                    p00Var.addAll(arrayList);
                    p00Var.addAll(arrayList2);
                    arrayList2 = new ArrayList(p00Var);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayList2.get(i6);
                i6++;
                ((Notification.Builder) this.f31636k).addPerson((String) obj3);
            }
        }
        if (arrayList4.size() > 0) {
            Bundle bundle4 = fn5Var.f9657q;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                fn5Var.f9657q = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i7 = 0;
            while (i7 < arrayList4.size()) {
                String string = Integer.toString(i7);
                bn5 bn5Var2 = (bn5) arrayList4.get(i7);
                Bundle bundle8 = new Bundle();
                IconCompat iconCompatM477a2 = bn5Var2.f2964b;
                if (iconCompatM477a2 == null && (i = bn5Var2.f2967e) != 0) {
                    iconCompatM477a2 = IconCompat.m477a(null, "", i);
                    bn5Var2.f2964b = iconCompatM477a2;
                }
                Bundle bundle9 = bn5Var2.f2963a;
                bundle8.putInt("icon", iconCompatM477a2 != null ? iconCompatM477a2.m478b() : 0);
                bundle8.putCharSequence("title", bn5Var2.f2968f);
                bundle8.putParcelable("actionIntent", bn5Var2.f2969g);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean("android.support.allowGeneratedReplies", bn5Var2.f2965c);
                bundle8.putBundle("extras", bundle10);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", bn5Var2.f2966d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(string, bundle8);
                i7++;
                arrayList4 = arrayList4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle11 = fn5Var.f9657q;
            if (bundle11 == null) {
                bundle11 = new Bundle();
                fn5Var.f9657q = bundle11;
            }
            bundle11.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.f31638m).putBundle("android.car.EXTENSIONS", bundle6);
        }
        ((Notification.Builder) this.f31636k).setExtras(fn5Var.f9657q);
        ((Notification.Builder) this.f31636k).setRemoteInputHistory(null);
        ((Notification.Builder) this.f31636k).setBadgeIconType(0);
        ((Notification.Builder) this.f31636k).setSettingsText(null);
        ((Notification.Builder) this.f31636k).setShortcutId(null);
        ((Notification.Builder) this.f31636k).setTimeoutAfter(0L);
        ((Notification.Builder) this.f31636k).setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(fn5Var.f9660t)) {
            ((Notification.Builder) this.f31636k).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int size4 = arrayList3.size();
            int i8 = 0;
            while (i8 < size4) {
                Object obj4 = arrayList3.get(i8);
                i8++;
                c26 c26Var = (c26) obj4;
                Notification.Builder builder3 = (Notification.Builder) this.f31636k;
                c26Var.getClass();
                gn1.m4177a(builder3, gn1.m4197u(c26Var));
            }
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 29) {
            AbstractC0109cu.m2143k((Notification.Builder) this.f31636k, fn5Var.f9662v);
            AbstractC0109cu.m2144l((Notification.Builder) this.f31636k);
        }
        if (i9 >= 31 && (b = fn5Var.f9661u) != 0) {
            AbstractC0209fk.m3565h((Notification.Builder) this.f31636k, b);
        }
        if (i9 >= 36) {
            AbstractC0857x2.m11811e((Notification.Builder) this.f31636k);
        }
    }

    /* JADX INFO: renamed from: L */
    public static synchronized s58 m9589L() {
        s58 s58Var;
        s58Var = f31631n;
        if (s58Var == null) {
            s58Var = new s58((byte) 0);
            f31631n = s58Var;
        }
        return s58Var;
    }

    /* JADX INFO: renamed from: T */
    public static void m9590T(s58 s58Var, ve7 ve7Var, ve7 ve7Var2, int i) {
        ct7 ct7Var;
        ve7 ve7VarM9596D;
        if ((i & 1) != 0) {
            ve7Var = null;
        }
        if ((i & 4) != 0) {
            ve7Var2 = null;
        }
        s58Var.getClass();
        TimeZone timeZone = wx9.f39436a;
        boolean zIsShutdown = s58Var.m9594B().isShutdown();
        synchronized (s58Var) {
            if (ve7Var2 != null) {
                ve7Var2.f36984j.decrementAndGet();
                if (!((ArrayDeque) s58Var.f31636k).remove(ve7Var2)) {
                    throw new IllegalStateException("Call wasn't in-flight!");
                }
            }
            if (ve7Var != null) {
                ((ArrayDeque) s58Var.f31638m).add(ve7Var);
                ye7 ye7Var = ve7Var.f36985k;
                if (!ye7Var.f41765k && (ve7VarM9596D = s58Var.m9596D(((mp3) ye7Var.f41764j.f43661b).f22590d)) != null) {
                    ve7Var.f36984j = ve7VarM9596D.f36984j;
                }
            }
            if (ve7Var2 != null && (zIsShutdown || ((ArrayDeque) s58Var.f31636k).isEmpty())) {
                ((ArrayDeque) s58Var.f31637l).isEmpty();
            }
            if (zIsShutdown) {
                List listM12040T0 = xb1.m12040T0((ArrayDeque) s58Var.f31638m);
                ((ArrayDeque) s58Var.f31638m).clear();
                ct7Var = new ct7(listM12040T0, (byte) 8);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayDeque) s58Var.f31638m).iterator();
                it.getClass();
                while (it.hasNext()) {
                    ve7 ve7Var3 = (ve7) it.next();
                    if (((ArrayDeque) s58Var.f31636k).size() >= 64) {
                        break;
                    }
                    if (ve7Var3.f36984j.get() < 5) {
                        it.remove();
                        ve7Var3.f36984j.incrementAndGet();
                        arrayList.add(ve7Var3);
                        ((ArrayDeque) s58Var.f31636k).add(ve7Var3);
                    }
                }
                ct7Var = new ct7(arrayList, (byte) 8);
            }
        }
        int size = ((List) ct7Var.f5083j).size();
        for (int i2 = 0; i2 < size; i2++) {
            ve7 ve7Var4 = (ve7) ((List) ct7Var.f5083j).get(i2);
            if (ve7Var4 != ve7Var) {
                ye7 ye7Var2 = ve7Var4.f36985k;
            }
            if (zIsShutdown) {
                ve7Var4.getClass();
                InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                interruptedIOException.initCause(null);
                ye7 ye7Var3 = ve7Var4.f36985k;
                ye7Var3.m12629g(interruptedIOException);
                ve7Var4.f36983i.m2708v(ye7Var3, interruptedIOException);
            } else {
                ExecutorService executorServiceM9594B = s58Var.m9594B();
                ve7Var4.getClass();
                ye7 ye7Var4 = ve7Var4.f36985k;
                ye7Var4.f41763i.f8284a.getClass();
                try {
                    try {
                        executorServiceM9594B.execute(ve7Var4);
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException2 = new InterruptedIOException("executor rejected");
                        interruptedIOException2.initCause(e);
                        ye7 ye7Var5 = ve7Var4.f36985k;
                        ye7Var5.m12629g(interruptedIOException2);
                        ve7Var4.f36983i.m2708v(ye7Var5, interruptedIOException2);
                        s58 s58Var2 = ye7Var4.f41763i.f8284a;
                        s58Var2.getClass();
                        m9590T(s58Var2, null, ve7Var4, 3);
                    }
                } catch (Throwable th) {
                    s58 s58Var3 = ye7Var4.f41763i.f8284a;
                    s58Var3.getClass();
                    m9590T(s58Var3, null, ve7Var4, 3);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public static Object m9591c0(s58 s58Var, String str, s06 s06Var, Long l, C0529o8 c0529o8) {
        return s58Var.m9618b0(str, s06Var, l, s06Var.f31392i, c0529o8);
    }

    /* JADX INFO: renamed from: i */
    public static void m9592i(s58 s58Var, mj5 mj5Var) {
        s58Var.getClass();
        mj5Var.getClass();
        if (((LinkedHashSet) s58Var.f31637l).add(mj5Var)) {
            pj5 pj5Var = (pj5) s58Var.f31636k;
            if (mj5Var.f22318c != null) {
                b85.m950t(mj5Var, "' is already registered with a dispatcher", "Handler '");
                return;
            }
            pj5Var.f27377e.addFirst(mj5Var);
            mj5Var.f22318c = s58Var;
            pj5Var.m8437b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r7 != r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r7 == r2) goto L25;
     */
    /* JADX INFO: renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9593A(p000.pn1 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f31638m
            sw1 r0 = (p000.sw1) r0
            boolean r1 = r7 instanceof p000.cw1
            if (r1 == 0) goto L17
            r1 = r7
            cw1 r1 = (p000.cw1) r1
            int r2 = r1.f5179n
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f5179n = r2
            goto L1c
        L17:
            cw1 r1 = new cw1
            r1.<init>(r6, r7)
        L1c:
            java.lang.Object r7 = r1.f5177l
            int r2 = r1.f5179n
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            p000.yy4.m12769w(r7)
            goto L59
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            return r3
        L33:
            p000.yy4.m12769w(r7)
            goto L66
        L37:
            p000.yy4.m12769w(r7)
            java.lang.Object r7 = r6.f31637l
            java.util.List r7 = (java.util.List) r7
            ap1 r2 = p000.ap1.f1423i
            if (r7 == 0) goto L5c
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L5c
            wa8 r7 = r0.m9941c()
            fw1 r5 = new fw1
            r5.<init>(r0, r6, r3)
            r1.f5179n = r4
            java.lang.Object r7 = r7.m11448b(r1, r5)
            if (r7 == r2) goto L65
        L59:
            wu1 r7 = (p000.wu1) r7
            goto L68
        L5c:
            r1.f5179n = r5
            r6 = 0
            java.lang.Object r7 = r0.m9946h(r6, r1)
            if (r7 != r2) goto L66
        L65:
            return r2
        L66:
            wu1 r7 = (p000.wu1) r7
        L68:
            ct7 r6 = r0.f32963h
            r6.m2132y(r7)
            dc9 r6 = p000.dc9.f5870a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s58.m9593A(pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: B */
    public final synchronized ExecutorService m9594B() {
        ThreadPoolExecutor threadPoolExecutor;
        threadPoolExecutor = (ThreadPoolExecutor) this.f31635j;
        if (threadPoolExecutor == null) {
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new vx9(wx9.f39437b + " Dispatcher", false));
            this.f31635j = threadPoolExecutor2;
            threadPoolExecutor = threadPoolExecutor2;
        }
        threadPoolExecutor.getClass();
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: C */
    public final j23 m9595C(String str) {
        d33 d33Var = (d33) ((HashMap) this.f31636k).get(str);
        if (d33Var != null) {
            return d33Var.f5427c;
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public final ve7 m9596D(String str) {
        Iterator it = ((ArrayDeque) this.f31636k).iterator();
        it.getClass();
        while (it.hasNext()) {
            ve7 ve7Var = (ve7) it.next();
            if (z14.m12812k(((mp3) ve7Var.f36985k.f41764j.f43661b).f22590d, str)) {
                return ve7Var;
            }
        }
        Iterator it2 = ((ArrayDeque) this.f31638m).iterator();
        it2.getClass();
        while (it2.hasNext()) {
            ve7 ve7Var2 = (ve7) it2.next();
            if (z14.m12812k(((mp3) ve7Var2.f36985k.f41764j.f43661b).f22590d, str)) {
                return ve7Var2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public final j23 m9597E(String str) {
        for (d33 d33Var : ((HashMap) this.f31636k).values()) {
            if (d33Var != null) {
                j23 j23VarM9597E = d33Var.f5427c;
                if (!str.equals(j23VarM9597E.f15593m)) {
                    j23VarM9597E = j23VarM9597E.f15566D.f38005c.m9597E(str);
                }
                if (j23VarM9597E != null) {
                    return j23VarM9597E;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[LOOP:1: B:59:0x00f9->B:130:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[LOOP:2: B:49:0x00d0->B:133:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc A[Catch: all -> 0x0212, TRY_ENTER, TryCatch #0 {all -> 0x0212, blocks: (B:92:0x01d8, B:95:0x01e3, B:83:0x01a1, B:90:0x01c0, B:44:0x00c0, B:54:0x00eb, B:66:0x0116, B:69:0x0131, B:71:0x0135, B:73:0x0141, B:75:0x0151, B:77:0x0164, B:78:0x0168, B:80:0x018b, B:58:0x00f5, B:59:0x00f9, B:48:0x00cc, B:49:0x00d0), top: B:112:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6 A[Catch: all -> 0x0112, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0112, blocks: (B:23:0x004f, B:31:0x0070, B:46:0x00c6, B:56:0x00ef, B:61:0x00ff, B:51:0x00d6), top: B:114:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ef A[Catch: all -> 0x0112, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0112, blocks: (B:23:0x004f, B:31:0x0070, B:46:0x00c6, B:56:0x00ef, B:61:0x00ff, B:51:0x00d6), top: B:114:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5 A[Catch: all -> 0x0212, TRY_ENTER, TryCatch #0 {all -> 0x0212, blocks: (B:92:0x01d8, B:95:0x01e3, B:83:0x01a1, B:90:0x01c0, B:44:0x00c0, B:54:0x00eb, B:66:0x0116, B:69:0x0131, B:71:0x0135, B:73:0x0141, B:75:0x0151, B:77:0x0164, B:78:0x0168, B:80:0x018b, B:58:0x00f5, B:59:0x00f9, B:48:0x00cc, B:49:0x00d0), top: B:112:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ff A[Catch: all -> 0x0112, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0112, blocks: (B:23:0x004f, B:31:0x0070, B:46:0x00c6, B:56:0x00ef, B:61:0x00ff, B:51:0x00d6), top: B:114:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0131 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:92:0x01d8, B:95:0x01e3, B:83:0x01a1, B:90:0x01c0, B:44:0x00c0, B:54:0x00eb, B:66:0x0116, B:69:0x0131, B:71:0x0135, B:73:0x0141, B:75:0x0151, B:77:0x0164, B:78:0x0168, B:80:0x018b, B:58:0x00f5, B:59:0x00f9, B:48:0x00cc, B:49:0x00d0), top: B:112:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0135 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:92:0x01d8, B:95:0x01e3, B:83:0x01a1, B:90:0x01c0, B:44:0x00c0, B:54:0x00eb, B:66:0x0116, B:69:0x0131, B:71:0x0135, B:73:0x0141, B:75:0x0151, B:77:0x0164, B:78:0x0168, B:80:0x018b, B:58:0x00f5, B:59:0x00f9, B:48:0x00cc, B:49:0x00d0), top: B:112:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0141 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:92:0x01d8, B:95:0x01e3, B:83:0x01a1, B:90:0x01c0, B:44:0x00c0, B:54:0x00eb, B:66:0x0116, B:69:0x0131, B:71:0x0135, B:73:0x0141, B:75:0x0151, B:77:0x0164, B:78:0x0168, B:80:0x018b, B:58:0x00f5, B:59:0x00f9, B:48:0x00cc, B:49:0x00d0), top: B:112:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0151 A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:92:0x01d8, B:95:0x01e3, B:83:0x01a1, B:90:0x01c0, B:44:0x00c0, B:54:0x00eb, B:66:0x0116, B:69:0x0131, B:71:0x0135, B:73:0x0141, B:75:0x0151, B:77:0x0164, B:78:0x0168, B:80:0x018b, B:58:0x00f5, B:59:0x00f9, B:48:0x00cc, B:49:0x00d0), top: B:112:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x018b A[Catch: all -> 0x0212, TryCatch #0 {all -> 0x0212, blocks: (B:92:0x01d8, B:95:0x01e3, B:83:0x01a1, B:90:0x01c0, B:44:0x00c0, B:54:0x00eb, B:66:0x0116, B:69:0x0131, B:71:0x0135, B:73:0x0141, B:75:0x0151, B:77:0x0164, B:78:0x0168, B:80:0x018b, B:58:0x00f5, B:59:0x00f9, B:48:0x00cc, B:49:0x00d0), top: B:112:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x019f  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a9 A[PHI: r2 r4 r14
  0x01a9: PHI (r2v14 p7) = (r2v13 p7), (r2v15 p7) binds: [B:89:0x01bd, B:84:0x01a7] A[DONT_GENERATE, DONT_INLINE]
  0x01a9: PHI (r4v11 ??) = (r4v10 ??), (r4v30 ??) binds: [B:89:0x01bd, B:84:0x01a7] A[DONT_GENERATE, DONT_INLINE]
  0x01a9: PHI (r14v5 q56) = (r14v4 q56), (r14v6 q56) binds: [B:89:0x01bd, B:84:0x01a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d8 A[Catch: all -> 0x0212, PHI: r1 r2 r4 r6
  0x01d8: PHI (r1v20 java.lang.Object) = (r1v15 java.lang.Object), (r1v1 java.lang.Object) binds: [B:91:0x01d6, B:23:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x01d8: PHI (r2v19 p7) = (r2v14 p7), (r2v27 p7) binds: [B:91:0x01d6, B:23:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x01d8: PHI (r4v15 ??) = (r4v23 ??), (r4v24 ??) binds: [B:91:0x01d6, B:23:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x01d8: PHI (r6v6 q56) = (r6v5 q56), (r6v7 q56) binds: [B:91:0x01d6, B:23:0x004f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0212, blocks: (B:92:0x01d8, B:95:0x01e3, B:83:0x01a1, B:90:0x01c0, B:44:0x00c0, B:54:0x00eb, B:66:0x0116, B:69:0x0131, B:71:0x0135, B:73:0x0141, B:75:0x0151, B:77:0x0164, B:78:0x0168, B:80:0x018b, B:58:0x00f5, B:59:0x00f9, B:48:0x00cc, B:49:0x00d0), top: B:112:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e3 A[Catch: all -> 0x0212, TRY_LEAVE, TryCatch #0 {all -> 0x0212, blocks: (B:92:0x01d8, B:95:0x01e3, B:83:0x01a1, B:90:0x01c0, B:44:0x00c0, B:54:0x00eb, B:66:0x0116, B:69:0x0131, B:71:0x0135, B:73:0x0141, B:75:0x0151, B:77:0x0164, B:78:0x0168, B:80:0x018b, B:58:0x00f5, B:59:0x00f9, B:48:0x00cc, B:49:0x00d0), top: B:112:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0202  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [s58] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v28, types: [xf5] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v4, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [xf5] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [xf5] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [xf5] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX INFO: renamed from: F */
    public final Object m9598F(q56 q56Var, gb6 gb6Var, pn1 pn1Var) throws Throwable {
        C0196f7 c0196f7;
        ?? r2;
        Object obj;
        ?? r3;
        xf5 xf5Var;
        fe9 fe9Var;
        q56 q56Var2;
        ?? r4;
        ?? r5;
        ?? r6;
        C0565p7 c0565p7;
        List list;
        Iterator it;
        List list2;
        Iterator it2;
        ArrayList arrayListM8318b;
        ArrayList arrayList;
        int size;
        int i;
        C0565p7 c0565p7M8317a;
        C0565p7 c0565p8;
        Object objM7107b;
        C0565p7 c0565p9;
        Object obj2;
        ?? r7;
        ?? r8;
        q56 q56Var3;
        ?? r9;
        boolean z;
        ?? r10;
        vr7 vr7Var;
        String str;
        ?? r11;
        C0673s3 c0673s3 = (C0673s3) this.f31636k;
        if (pn1Var instanceof C0196f7) {
            c0196f7 = (C0196f7) pn1Var;
            int i2 = c0196f7.f8923u;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0196f7.f8923u = i2 - Integer.MIN_VALUE;
            } else {
                c0196f7 = new C0196f7(this, pn1Var);
            }
        } else {
            c0196f7 = new C0196f7(this, pn1Var);
        }
        Object objM7107b2 = c0196f7.f8921s;
        ?? r12 = c0196f7.f8923u;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                if (r12 == 0) {
                    yy4.m12769w(objM7107b2);
                    xf5Var = (xf5) this.f31638m;
                    c0196f7.f8914l = q56Var;
                    fe9Var = gb6Var;
                    c0196f7.f8915m = fe9Var;
                    c0196f7.f8916n = xf5Var;
                    c0196f7.f8923u = 1;
                    if (xf5Var.mo11012f(c0196f7) != ap1Var) {
                        q56Var2 = q56Var;
                    }
                    return ap1Var;
                }
                if (r12 != 1) {
                    if (r12 != 2) {
                        if (r12 == 3) {
                            c0565p7M8317a = c0196f7.f8919q;
                            C0565p7 c0565p10 = c0196f7.f8918p;
                            c0565p9 = c0196f7.f8917o;
                            xf5 xf5Var2 = c0196f7.f8916n;
                            fe9Var = c0196f7.f8915m;
                            q56Var2 = c0196f7.f8914l;
                            try {
                                yy4.m12769w(objM7107b2);
                                c0565p8 = c0565p10;
                                r9 = xf5Var2;
                                r8 = r9;
                                if (((Boolean) objM7107b2).booleanValue()) {
                                    q56Var3 = q56Var2;
                                    c0196f7.f8914l = q56Var3;
                                    c0196f7.f8915m = null;
                                    c0196f7.f8916n = r8;
                                    c0196f7.f8917o = null;
                                    c0196f7.f8918p = null;
                                    c0196f7.f8919q = null;
                                    c0196f7.f8920r = c0565p7M8317a;
                                    c0196f7.f8923u = 4;
                                    objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                    r5 = r8;
                                    if (objM7107b2 != ap1Var) {
                                        r10 = r5;
                                        if (((Boolean) objM7107b2).booleanValue()) {
                                            vr7Var = (vr7) this.f31635j;
                                            str = q56Var3.f28382a;
                                            c0196f7.f8914l = null;
                                            c0196f7.f8915m = null;
                                            c0196f7.f8916n = r5;
                                            c0196f7.f8917o = null;
                                            c0196f7.f8918p = null;
                                            c0196f7.f8919q = null;
                                            c0196f7.f8920r = null;
                                            c0196f7.f8923u = 5;
                                            if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                r11 = r5;
                                            }
                                        }
                                        r6 = r10;
                                        z = false;
                                        r4 = r6;
                                        Boolean boolValueOf = Boolean.valueOf(z);
                                        r4.mo11013g(null);
                                        return boolValueOf;
                                    }
                                } else {
                                    c0565p7 = c0565p9;
                                    r7 = r9;
                                    r4 = r7;
                                    try {
                                        r8 = r4;
                                        c0565p7M8317a = C0565p7.m8317a(c0565p8, null, null, xb1.m12074y0(c0565p7.f26892c, fe9Var), null, 11);
                                        q56Var3 = q56Var2;
                                        c0196f7.f8914l = q56Var3;
                                        c0196f7.f8915m = null;
                                        c0196f7.f8916n = r8;
                                        c0196f7.f8917o = null;
                                        c0196f7.f8918p = null;
                                        c0196f7.f8919q = null;
                                        c0196f7.f8920r = c0565p7M8317a;
                                        c0196f7.f8923u = 4;
                                        objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                        r5 = r8;
                                        if (objM7107b2 != ap1Var) {
                                            r10 = r5;
                                            if (((Boolean) objM7107b2).booleanValue()) {
                                                vr7Var = (vr7) this.f31635j;
                                                str = q56Var3.f28382a;
                                                c0196f7.f8914l = null;
                                                c0196f7.f8915m = null;
                                                c0196f7.f8916n = r5;
                                                c0196f7.f8917o = null;
                                                c0196f7.f8918p = null;
                                                c0196f7.f8919q = null;
                                                c0196f7.f8920r = null;
                                                c0196f7.f8923u = 5;
                                                if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                    r11 = r5;
                                                }
                                            }
                                            r6 = r10;
                                            z = false;
                                            r4 = r6;
                                            Boolean boolValueOf2 = Boolean.valueOf(z);
                                            r4.mo11013g(null);
                                            return boolValueOf2;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        obj = null;
                                        r3 = r4;
                                        r3.mo11013g(obj);
                                        throw th;
                                    }
                                }
                                return ap1Var;
                            } catch (Throwable th2) {
                                th = th2;
                                r2 = xf5Var2;
                            }
                        } else {
                            if (r12 == 4) {
                                c0565p7M8317a = c0196f7.f8920r;
                                xf5 xf5Var3 = c0196f7.f8916n;
                                q56Var3 = c0196f7.f8914l;
                                yy4.m12769w(objM7107b2);
                                r5 = xf5Var3;
                                r10 = r5;
                                if (((Boolean) objM7107b2).booleanValue()) {
                                    vr7Var = (vr7) this.f31635j;
                                    str = q56Var3.f28382a;
                                    c0196f7.f8914l = null;
                                    c0196f7.f8915m = null;
                                    c0196f7.f8916n = r5;
                                    c0196f7.f8917o = null;
                                    c0196f7.f8918p = null;
                                    c0196f7.f8919q = null;
                                    c0196f7.f8920r = null;
                                    c0196f7.f8923u = 5;
                                    if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                        r11 = r5;
                                    }
                                    return ap1Var;
                                }
                                r6 = r10;
                                z = false;
                                r4 = r6;
                                Boolean boolValueOf3 = Boolean.valueOf(z);
                                r4.mo11013g(null);
                                return boolValueOf3;
                            }
                            if (r12 != 5) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            r2 = c0196f7.f8916n;
                            try {
                                yy4.m12769w(objM7107b2);
                                r11 = r2;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        obj = null;
                        r3 = r2;
                        r3.mo11013g(obj);
                        throw th;
                    }
                    xf5 xf5Var4 = c0196f7.f8916n;
                    fe9 fe9Var2 = c0196f7.f8915m;
                    q56 q56Var4 = c0196f7.f8914l;
                    yy4.m12769w(objM7107b2);
                    q56Var2 = q56Var4;
                    fe9Var = fe9Var2;
                    r5 = xf5Var4;
                    try {
                        c0565p7 = (C0565p7) objM7107b2;
                        list = c0565p7.f26890a;
                        if (list == null && list.isEmpty()) {
                            list2 = c0565p7.f26892c;
                            if (list2 == null) {
                                it2 = list2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        if (!AbstractC0454m7.m7110e(new m06(fe9Var), ((Number) ((w73) this.f31637l).mo240b()).longValue())) {
                                            r10 = r5;
                                            if (fe9Var instanceof gb6) {
                                                r10 = r5;
                                                if (z14.m12812k(c0673s3.mo240b(), q56Var2.f28382a)) {
                                                    arrayListM8318b = c0565p7.m8318b();
                                                    arrayList = new ArrayList();
                                                    size = arrayListM8318b.size();
                                                    i = 0;
                                                    while (i < size) {
                                                        obj2 = arrayListM8318b.get(i);
                                                        i++;
                                                        if (!z14.m12812k(((q56) obj2).f28384c, q56Var2.f28384c)) {
                                                            arrayList.add(obj2);
                                                        }
                                                    }
                                                    C0565p7 c0565p7M7113h = AbstractC0454m7.m7113h(c0565p7, arrayList);
                                                    c0565p7M8317a = C0565p7.m8317a(c0565p7M7113h, xb1.m12074y0(list, new m06(fe9Var)), null, null, null, 14);
                                                    c0565p8 = c0565p7M7113h;
                                                    r7 = r5;
                                                    if (list.size() < 2000) {
                                                        c0196f7.f8914l = q56Var2;
                                                        c0196f7.f8915m = fe9Var;
                                                        c0196f7.f8916n = r5;
                                                        c0196f7.f8917o = c0565p7;
                                                        c0196f7.f8918p = c0565p8;
                                                        c0196f7.f8919q = c0565p7M8317a;
                                                        c0196f7.f8923u = 3;
                                                        objM7107b = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                        if (objM7107b != ap1Var) {
                                                            c0565p9 = c0565p7;
                                                            objM7107b2 = objM7107b;
                                                            r9 = r5;
                                                            r8 = r9;
                                                            if (((Boolean) objM7107b2).booleanValue()) {
                                                                q56Var3 = q56Var2;
                                                                c0196f7.f8914l = q56Var3;
                                                                c0196f7.f8915m = null;
                                                                c0196f7.f8916n = r8;
                                                                c0196f7.f8917o = null;
                                                                c0196f7.f8918p = null;
                                                                c0196f7.f8919q = null;
                                                                c0196f7.f8920r = c0565p7M8317a;
                                                                c0196f7.f8923u = 4;
                                                                objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                r5 = r8;
                                                                if (objM7107b2 != ap1Var) {
                                                                    r10 = r5;
                                                                    if (((Boolean) objM7107b2).booleanValue()) {
                                                                        vr7Var = (vr7) this.f31635j;
                                                                        str = q56Var3.f28382a;
                                                                        c0196f7.f8914l = null;
                                                                        c0196f7.f8915m = null;
                                                                        c0196f7.f8916n = r5;
                                                                        c0196f7.f8917o = null;
                                                                        c0196f7.f8918p = null;
                                                                        c0196f7.f8919q = null;
                                                                        c0196f7.f8920r = null;
                                                                        c0196f7.f8923u = 5;
                                                                        if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                            r11 = r5;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                c0565p7 = c0565p9;
                                                                r7 = r9;
                                                            }
                                                        }
                                                        return ap1Var;
                                                    }
                                                    r4 = r7;
                                                    r8 = r4;
                                                    c0565p7M8317a = C0565p7.m8317a(c0565p8, null, null, xb1.m12074y0(c0565p7.f26892c, fe9Var), null, 11);
                                                    q56Var3 = q56Var2;
                                                    c0196f7.f8914l = q56Var3;
                                                    c0196f7.f8915m = null;
                                                    c0196f7.f8916n = r8;
                                                    c0196f7.f8917o = null;
                                                    c0196f7.f8918p = null;
                                                    c0196f7.f8919q = null;
                                                    c0196f7.f8920r = c0565p7M8317a;
                                                    c0196f7.f8923u = 4;
                                                    objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                    r5 = r8;
                                                    if (objM7107b2 != ap1Var) {
                                                        r10 = r5;
                                                        if (((Boolean) objM7107b2).booleanValue()) {
                                                            vr7Var = (vr7) this.f31635j;
                                                            str = q56Var3.f28382a;
                                                            c0196f7.f8914l = null;
                                                            c0196f7.f8915m = null;
                                                            c0196f7.f8916n = r5;
                                                            c0196f7.f8917o = null;
                                                            c0196f7.f8918p = null;
                                                            c0196f7.f8919q = null;
                                                            c0196f7.f8920r = null;
                                                            c0196f7.f8923u = 5;
                                                            if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                r11 = r5;
                                                            }
                                                        }
                                                    }
                                                    return ap1Var;
                                                }
                                            }
                                        }
                                        r6 = r10;
                                        z = false;
                                        r4 = r6;
                                    } else if (z14.m12812k(((gb6) it2.next()).f10818a, fe9Var.mo3486b())) {
                                    }
                                }
                            } else {
                                it2 = list2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        if (!AbstractC0454m7.m7110e(new m06(fe9Var), ((Number) ((w73) this.f31637l).mo240b()).longValue())) {
                                            r10 = r5;
                                            if (fe9Var instanceof gb6) {
                                                r10 = r5;
                                                if (z14.m12812k(c0673s3.mo240b(), q56Var2.f28382a)) {
                                                    arrayListM8318b = c0565p7.m8318b();
                                                    arrayList = new ArrayList();
                                                    size = arrayListM8318b.size();
                                                    i = 0;
                                                    while (i < size) {
                                                        obj2 = arrayListM8318b.get(i);
                                                        i++;
                                                        if (!z14.m12812k(((q56) obj2).f28384c, q56Var2.f28384c)) {
                                                            arrayList.add(obj2);
                                                        }
                                                    }
                                                    C0565p7 c0565p7M7113h2 = AbstractC0454m7.m7113h(c0565p7, arrayList);
                                                    c0565p7M8317a = C0565p7.m8317a(c0565p7M7113h2, xb1.m12074y0(list, new m06(fe9Var)), null, null, null, 14);
                                                    c0565p8 = c0565p7M7113h2;
                                                    r7 = r5;
                                                    if (list.size() < 2000) {
                                                        c0196f7.f8914l = q56Var2;
                                                        c0196f7.f8915m = fe9Var;
                                                        c0196f7.f8916n = r5;
                                                        c0196f7.f8917o = c0565p7;
                                                        c0196f7.f8918p = c0565p8;
                                                        c0196f7.f8919q = c0565p7M8317a;
                                                        c0196f7.f8923u = 3;
                                                        objM7107b = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                        if (objM7107b != ap1Var) {
                                                            c0565p9 = c0565p7;
                                                            objM7107b2 = objM7107b;
                                                            r9 = r5;
                                                            r8 = r9;
                                                            if (((Boolean) objM7107b2).booleanValue()) {
                                                                q56Var3 = q56Var2;
                                                                c0196f7.f8914l = q56Var3;
                                                                c0196f7.f8915m = null;
                                                                c0196f7.f8916n = r8;
                                                                c0196f7.f8917o = null;
                                                                c0196f7.f8918p = null;
                                                                c0196f7.f8919q = null;
                                                                c0196f7.f8920r = c0565p7M8317a;
                                                                c0196f7.f8923u = 4;
                                                                objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                r5 = r8;
                                                                if (objM7107b2 != ap1Var) {
                                                                    r10 = r5;
                                                                    if (((Boolean) objM7107b2).booleanValue()) {
                                                                        vr7Var = (vr7) this.f31635j;
                                                                        str = q56Var3.f28382a;
                                                                        c0196f7.f8914l = null;
                                                                        c0196f7.f8915m = null;
                                                                        c0196f7.f8916n = r5;
                                                                        c0196f7.f8917o = null;
                                                                        c0196f7.f8918p = null;
                                                                        c0196f7.f8919q = null;
                                                                        c0196f7.f8920r = null;
                                                                        c0196f7.f8923u = 5;
                                                                        if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                            r11 = r5;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                c0565p7 = c0565p9;
                                                                r7 = r9;
                                                            }
                                                        }
                                                        return ap1Var;
                                                    }
                                                    r4 = r7;
                                                    r8 = r4;
                                                    c0565p7M8317a = C0565p7.m8317a(c0565p8, null, null, xb1.m12074y0(c0565p7.f26892c, fe9Var), null, 11);
                                                    q56Var3 = q56Var2;
                                                    c0196f7.f8914l = q56Var3;
                                                    c0196f7.f8915m = null;
                                                    c0196f7.f8916n = r8;
                                                    c0196f7.f8917o = null;
                                                    c0196f7.f8918p = null;
                                                    c0196f7.f8919q = null;
                                                    c0196f7.f8920r = c0565p7M8317a;
                                                    c0196f7.f8923u = 4;
                                                    objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                    r5 = r8;
                                                    if (objM7107b2 != ap1Var) {
                                                        r10 = r5;
                                                        if (((Boolean) objM7107b2).booleanValue()) {
                                                            vr7Var = (vr7) this.f31635j;
                                                            str = q56Var3.f28382a;
                                                            c0196f7.f8914l = null;
                                                            c0196f7.f8915m = null;
                                                            c0196f7.f8916n = r5;
                                                            c0196f7.f8917o = null;
                                                            c0196f7.f8918p = null;
                                                            c0196f7.f8919q = null;
                                                            c0196f7.f8920r = null;
                                                            c0196f7.f8923u = 5;
                                                            if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                r11 = r5;
                                                            }
                                                        }
                                                    }
                                                    return ap1Var;
                                                }
                                            }
                                        }
                                        r6 = r10;
                                        z = false;
                                        r4 = r6;
                                    } else if (z14.m12812k(((gb6) it2.next()).f10818a, fe9Var.mo3486b())) {
                                    }
                                }
                            }
                            r10 = r5;
                            r6 = r10;
                            z = false;
                            r4 = r6;
                        } else {
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    list2 = c0565p7.f26892c;
                                    if (list2 == null && list2.isEmpty()) {
                                        if (!AbstractC0454m7.m7110e(new m06(fe9Var), ((Number) ((w73) this.f31637l).mo240b()).longValue())) {
                                            r10 = r5;
                                            if (fe9Var instanceof gb6) {
                                                r10 = r5;
                                                if (z14.m12812k(c0673s3.mo240b(), q56Var2.f28382a)) {
                                                    arrayListM8318b = c0565p7.m8318b();
                                                    arrayList = new ArrayList();
                                                    size = arrayListM8318b.size();
                                                    i = 0;
                                                    while (i < size) {
                                                        obj2 = arrayListM8318b.get(i);
                                                        i++;
                                                        if (!z14.m12812k(((q56) obj2).f28384c, q56Var2.f28384c)) {
                                                            arrayList.add(obj2);
                                                        }
                                                    }
                                                    C0565p7 c0565p7M7113h3 = AbstractC0454m7.m7113h(c0565p7, arrayList);
                                                    c0565p7M8317a = C0565p7.m8317a(c0565p7M7113h3, xb1.m12074y0(list, new m06(fe9Var)), null, null, null, 14);
                                                    c0565p8 = c0565p7M7113h3;
                                                    r7 = r5;
                                                    if (list.size() < 2000) {
                                                        c0196f7.f8914l = q56Var2;
                                                        c0196f7.f8915m = fe9Var;
                                                        c0196f7.f8916n = r5;
                                                        c0196f7.f8917o = c0565p7;
                                                        c0196f7.f8918p = c0565p8;
                                                        c0196f7.f8919q = c0565p7M8317a;
                                                        c0196f7.f8923u = 3;
                                                        objM7107b = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                        if (objM7107b != ap1Var) {
                                                            c0565p9 = c0565p7;
                                                            objM7107b2 = objM7107b;
                                                            r9 = r5;
                                                            r8 = r9;
                                                            if (((Boolean) objM7107b2).booleanValue()) {
                                                                q56Var3 = q56Var2;
                                                                c0196f7.f8914l = q56Var3;
                                                                c0196f7.f8915m = null;
                                                                c0196f7.f8916n = r8;
                                                                c0196f7.f8917o = null;
                                                                c0196f7.f8918p = null;
                                                                c0196f7.f8919q = null;
                                                                c0196f7.f8920r = c0565p7M8317a;
                                                                c0196f7.f8923u = 4;
                                                                objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                r5 = r8;
                                                                if (objM7107b2 != ap1Var) {
                                                                    r10 = r5;
                                                                    if (((Boolean) objM7107b2).booleanValue()) {
                                                                        vr7Var = (vr7) this.f31635j;
                                                                        str = q56Var3.f28382a;
                                                                        c0196f7.f8914l = null;
                                                                        c0196f7.f8915m = null;
                                                                        c0196f7.f8916n = r5;
                                                                        c0196f7.f8917o = null;
                                                                        c0196f7.f8918p = null;
                                                                        c0196f7.f8919q = null;
                                                                        c0196f7.f8920r = null;
                                                                        c0196f7.f8923u = 5;
                                                                        if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                            r11 = r5;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                c0565p7 = c0565p9;
                                                                r7 = r9;
                                                            }
                                                        }
                                                        return ap1Var;
                                                    }
                                                    r4 = r7;
                                                    r8 = r4;
                                                    c0565p7M8317a = C0565p7.m8317a(c0565p8, null, null, xb1.m12074y0(c0565p7.f26892c, fe9Var), null, 11);
                                                    q56Var3 = q56Var2;
                                                    c0196f7.f8914l = q56Var3;
                                                    c0196f7.f8915m = null;
                                                    c0196f7.f8916n = r8;
                                                    c0196f7.f8917o = null;
                                                    c0196f7.f8918p = null;
                                                    c0196f7.f8919q = null;
                                                    c0196f7.f8920r = c0565p7M8317a;
                                                    c0196f7.f8923u = 4;
                                                    objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                    r5 = r8;
                                                    if (objM7107b2 != ap1Var) {
                                                        r10 = r5;
                                                        if (((Boolean) objM7107b2).booleanValue()) {
                                                            vr7Var = (vr7) this.f31635j;
                                                            str = q56Var3.f28382a;
                                                            c0196f7.f8914l = null;
                                                            c0196f7.f8915m = null;
                                                            c0196f7.f8916n = r5;
                                                            c0196f7.f8917o = null;
                                                            c0196f7.f8918p = null;
                                                            c0196f7.f8919q = null;
                                                            c0196f7.f8920r = null;
                                                            c0196f7.f8923u = 5;
                                                            if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                r11 = r5;
                                                            }
                                                        }
                                                    }
                                                    return ap1Var;
                                                }
                                            }
                                        }
                                        r6 = r10;
                                        z = false;
                                        r4 = r6;
                                    } else {
                                        it2 = list2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                if (!AbstractC0454m7.m7110e(new m06(fe9Var), ((Number) ((w73) this.f31637l).mo240b()).longValue())) {
                                                    r10 = r5;
                                                    if (fe9Var instanceof gb6) {
                                                        r10 = r5;
                                                        if (z14.m12812k(c0673s3.mo240b(), q56Var2.f28382a)) {
                                                            arrayListM8318b = c0565p7.m8318b();
                                                            arrayList = new ArrayList();
                                                            size = arrayListM8318b.size();
                                                            i = 0;
                                                            while (i < size) {
                                                                obj2 = arrayListM8318b.get(i);
                                                                i++;
                                                                if (!z14.m12812k(((q56) obj2).f28384c, q56Var2.f28384c)) {
                                                                    arrayList.add(obj2);
                                                                }
                                                            }
                                                            C0565p7 c0565p7M7113h4 = AbstractC0454m7.m7113h(c0565p7, arrayList);
                                                            c0565p7M8317a = C0565p7.m8317a(c0565p7M7113h4, xb1.m12074y0(list, new m06(fe9Var)), null, null, null, 14);
                                                            c0565p8 = c0565p7M7113h4;
                                                            r7 = r5;
                                                            if (list.size() < 2000) {
                                                                c0196f7.f8914l = q56Var2;
                                                                c0196f7.f8915m = fe9Var;
                                                                c0196f7.f8916n = r5;
                                                                c0196f7.f8917o = c0565p7;
                                                                c0196f7.f8918p = c0565p8;
                                                                c0196f7.f8919q = c0565p7M8317a;
                                                                c0196f7.f8923u = 3;
                                                                objM7107b = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                if (objM7107b != ap1Var) {
                                                                    c0565p9 = c0565p7;
                                                                    objM7107b2 = objM7107b;
                                                                    r9 = r5;
                                                                    r8 = r9;
                                                                    if (((Boolean) objM7107b2).booleanValue()) {
                                                                        q56Var3 = q56Var2;
                                                                        c0196f7.f8914l = q56Var3;
                                                                        c0196f7.f8915m = null;
                                                                        c0196f7.f8916n = r8;
                                                                        c0196f7.f8917o = null;
                                                                        c0196f7.f8918p = null;
                                                                        c0196f7.f8919q = null;
                                                                        c0196f7.f8920r = c0565p7M8317a;
                                                                        c0196f7.f8923u = 4;
                                                                        objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                        r5 = r8;
                                                                        if (objM7107b2 != ap1Var) {
                                                                            r10 = r5;
                                                                            if (((Boolean) objM7107b2).booleanValue()) {
                                                                                vr7Var = (vr7) this.f31635j;
                                                                                str = q56Var3.f28382a;
                                                                                c0196f7.f8914l = null;
                                                                                c0196f7.f8915m = null;
                                                                                c0196f7.f8916n = r5;
                                                                                c0196f7.f8917o = null;
                                                                                c0196f7.f8918p = null;
                                                                                c0196f7.f8919q = null;
                                                                                c0196f7.f8920r = null;
                                                                                c0196f7.f8923u = 5;
                                                                                if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                                    r11 = r5;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        c0565p7 = c0565p9;
                                                                        r7 = r9;
                                                                    }
                                                                }
                                                                return ap1Var;
                                                            }
                                                            r4 = r7;
                                                            r8 = r4;
                                                            c0565p7M8317a = C0565p7.m8317a(c0565p8, null, null, xb1.m12074y0(c0565p7.f26892c, fe9Var), null, 11);
                                                            q56Var3 = q56Var2;
                                                            c0196f7.f8914l = q56Var3;
                                                            c0196f7.f8915m = null;
                                                            c0196f7.f8916n = r8;
                                                            c0196f7.f8917o = null;
                                                            c0196f7.f8918p = null;
                                                            c0196f7.f8919q = null;
                                                            c0196f7.f8920r = c0565p7M8317a;
                                                            c0196f7.f8923u = 4;
                                                            objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                            r5 = r8;
                                                            if (objM7107b2 != ap1Var) {
                                                                r10 = r5;
                                                                if (((Boolean) objM7107b2).booleanValue()) {
                                                                    vr7Var = (vr7) this.f31635j;
                                                                    str = q56Var3.f28382a;
                                                                    c0196f7.f8914l = null;
                                                                    c0196f7.f8915m = null;
                                                                    c0196f7.f8916n = r5;
                                                                    c0196f7.f8917o = null;
                                                                    c0196f7.f8918p = null;
                                                                    c0196f7.f8919q = null;
                                                                    c0196f7.f8920r = null;
                                                                    c0196f7.f8923u = 5;
                                                                    if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                        r11 = r5;
                                                                    }
                                                                }
                                                            }
                                                            return ap1Var;
                                                        }
                                                    }
                                                }
                                                r6 = r10;
                                                z = false;
                                                r4 = r6;
                                            } else if (z14.m12812k(((gb6) it2.next()).f10818a, fe9Var.mo3486b())) {
                                            }
                                        }
                                    }
                                } else if (z14.m12812k(((t06) it.next()).mo7032b(), fe9Var.mo3486b())) {
                                }
                                r10 = r5;
                                r6 = r10;
                                z = false;
                                r4 = r6;
                            }
                        }
                        Boolean boolValueOf4 = Boolean.valueOf(z);
                        r4.mo11013g(null);
                        return boolValueOf4;
                    } catch (Throwable th4) {
                        th = th4;
                        r4 = r5;
                        obj = null;
                        r3 = r4;
                        r3.mo11013g(obj);
                        throw th;
                    }
                }
                xf5 xf5Var5 = c0196f7.f8916n;
                fe9Var = c0196f7.f8915m;
                q56Var2 = c0196f7.f8914l;
                yy4.m12769w(objM7107b2);
                xf5Var = xf5Var5;
                z = true;
                r4 = r11;
                Boolean boolValueOf5 = Boolean.valueOf(z);
                r4.mo11013g(null);
                return boolValueOf5;
                if (z14.m12812k(c0673s3.mo240b(), q56Var2.f28382a)) {
                    String str2 = q56Var2.f28382a;
                    c0196f7.f8914l = q56Var2;
                    c0196f7.f8915m = fe9Var;
                    c0196f7.f8916n = xf5Var;
                    c0196f7.f8923u = 2;
                    Object objM9599G = m9599G(str2, c0196f7);
                    if (objM9599G != ap1Var) {
                        r5 = xf5Var;
                        objM7107b2 = objM9599G;
                        c0565p7 = (C0565p7) objM7107b2;
                        list = c0565p7.f26890a;
                        if (list == null) {
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    list2 = c0565p7.f26892c;
                                    if (list2 == null) {
                                        it2 = list2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                if (!AbstractC0454m7.m7110e(new m06(fe9Var), ((Number) ((w73) this.f31637l).mo240b()).longValue())) {
                                                    r10 = r5;
                                                    if (fe9Var instanceof gb6) {
                                                        r10 = r5;
                                                        if (z14.m12812k(c0673s3.mo240b(), q56Var2.f28382a)) {
                                                            arrayListM8318b = c0565p7.m8318b();
                                                            arrayList = new ArrayList();
                                                            size = arrayListM8318b.size();
                                                            i = 0;
                                                            while (i < size) {
                                                                obj2 = arrayListM8318b.get(i);
                                                                i++;
                                                                if (!z14.m12812k(((q56) obj2).f28384c, q56Var2.f28384c)) {
                                                                    arrayList.add(obj2);
                                                                }
                                                            }
                                                            C0565p7 c0565p7M7113h5 = AbstractC0454m7.m7113h(c0565p7, arrayList);
                                                            c0565p7M8317a = C0565p7.m8317a(c0565p7M7113h5, xb1.m12074y0(list, new m06(fe9Var)), null, null, null, 14);
                                                            c0565p8 = c0565p7M7113h5;
                                                            r7 = r5;
                                                            if (list.size() < 2000) {
                                                                c0196f7.f8914l = q56Var2;
                                                                c0196f7.f8915m = fe9Var;
                                                                c0196f7.f8916n = r5;
                                                                c0196f7.f8917o = c0565p7;
                                                                c0196f7.f8918p = c0565p8;
                                                                c0196f7.f8919q = c0565p7M8317a;
                                                                c0196f7.f8923u = 3;
                                                                objM7107b = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                if (objM7107b != ap1Var) {
                                                                    c0565p9 = c0565p7;
                                                                    objM7107b2 = objM7107b;
                                                                    r9 = r5;
                                                                    r8 = r9;
                                                                    if (((Boolean) objM7107b2).booleanValue()) {
                                                                        q56Var3 = q56Var2;
                                                                        c0196f7.f8914l = q56Var3;
                                                                        c0196f7.f8915m = null;
                                                                        c0196f7.f8916n = r8;
                                                                        c0196f7.f8917o = null;
                                                                        c0196f7.f8918p = null;
                                                                        c0196f7.f8919q = null;
                                                                        c0196f7.f8920r = c0565p7M8317a;
                                                                        c0196f7.f8923u = 4;
                                                                        objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                        r5 = r8;
                                                                        if (objM7107b2 != ap1Var) {
                                                                            r10 = r5;
                                                                            if (((Boolean) objM7107b2).booleanValue()) {
                                                                                vr7Var = (vr7) this.f31635j;
                                                                                str = q56Var3.f28382a;
                                                                                c0196f7.f8914l = null;
                                                                                c0196f7.f8915m = null;
                                                                                c0196f7.f8916n = r5;
                                                                                c0196f7.f8917o = null;
                                                                                c0196f7.f8918p = null;
                                                                                c0196f7.f8919q = null;
                                                                                c0196f7.f8920r = null;
                                                                                c0196f7.f8923u = 5;
                                                                                if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                                    r11 = r5;
                                                                                    z = true;
                                                                                    r4 = r11;
                                                                                    Boolean boolValueOf6 = Boolean.valueOf(z);
                                                                                    r4.mo11013g(null);
                                                                                    return boolValueOf6;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        c0565p7 = c0565p9;
                                                                        r7 = r9;
                                                                    }
                                                                }
                                                            }
                                                            r4 = r7;
                                                            r8 = r4;
                                                            c0565p7M8317a = C0565p7.m8317a(c0565p8, null, null, xb1.m12074y0(c0565p7.f26892c, fe9Var), null, 11);
                                                            q56Var3 = q56Var2;
                                                            c0196f7.f8914l = q56Var3;
                                                            c0196f7.f8915m = null;
                                                            c0196f7.f8916n = r8;
                                                            c0196f7.f8917o = null;
                                                            c0196f7.f8918p = null;
                                                            c0196f7.f8919q = null;
                                                            c0196f7.f8920r = c0565p7M8317a;
                                                            c0196f7.f8923u = 4;
                                                            objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                            r5 = r8;
                                                            if (objM7107b2 != ap1Var) {
                                                                r10 = r5;
                                                                if (((Boolean) objM7107b2).booleanValue()) {
                                                                    vr7Var = (vr7) this.f31635j;
                                                                    str = q56Var3.f28382a;
                                                                    c0196f7.f8914l = null;
                                                                    c0196f7.f8915m = null;
                                                                    c0196f7.f8916n = r5;
                                                                    c0196f7.f8917o = null;
                                                                    c0196f7.f8918p = null;
                                                                    c0196f7.f8919q = null;
                                                                    c0196f7.f8920r = null;
                                                                    c0196f7.f8923u = 5;
                                                                    if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                        r11 = r5;
                                                                        z = true;
                                                                        r4 = r11;
                                                                        Boolean boolValueOf7 = Boolean.valueOf(z);
                                                                        r4.mo11013g(null);
                                                                        return boolValueOf7;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                r6 = r10;
                                            } else if (z14.m12812k(((gb6) it2.next()).f10818a, fe9Var.mo3486b())) {
                                            }
                                        }
                                    } else {
                                        it2 = list2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                if (!AbstractC0454m7.m7110e(new m06(fe9Var), ((Number) ((w73) this.f31637l).mo240b()).longValue())) {
                                                    r10 = r5;
                                                    if (fe9Var instanceof gb6) {
                                                        r10 = r5;
                                                        if (z14.m12812k(c0673s3.mo240b(), q56Var2.f28382a)) {
                                                            arrayListM8318b = c0565p7.m8318b();
                                                            arrayList = new ArrayList();
                                                            size = arrayListM8318b.size();
                                                            i = 0;
                                                            while (i < size) {
                                                                obj2 = arrayListM8318b.get(i);
                                                                i++;
                                                                if (!z14.m12812k(((q56) obj2).f28384c, q56Var2.f28384c)) {
                                                                    arrayList.add(obj2);
                                                                }
                                                            }
                                                            C0565p7 c0565p7M7113h6 = AbstractC0454m7.m7113h(c0565p7, arrayList);
                                                            c0565p7M8317a = C0565p7.m8317a(c0565p7M7113h6, xb1.m12074y0(list, new m06(fe9Var)), null, null, null, 14);
                                                            c0565p8 = c0565p7M7113h6;
                                                            r7 = r5;
                                                            if (list.size() < 2000) {
                                                                c0196f7.f8914l = q56Var2;
                                                                c0196f7.f8915m = fe9Var;
                                                                c0196f7.f8916n = r5;
                                                                c0196f7.f8917o = c0565p7;
                                                                c0196f7.f8918p = c0565p8;
                                                                c0196f7.f8919q = c0565p7M8317a;
                                                                c0196f7.f8923u = 3;
                                                                objM7107b = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                if (objM7107b != ap1Var) {
                                                                    c0565p9 = c0565p7;
                                                                    objM7107b2 = objM7107b;
                                                                    r9 = r5;
                                                                    r8 = r9;
                                                                    if (((Boolean) objM7107b2).booleanValue()) {
                                                                        q56Var3 = q56Var2;
                                                                        c0196f7.f8914l = q56Var3;
                                                                        c0196f7.f8915m = null;
                                                                        c0196f7.f8916n = r8;
                                                                        c0196f7.f8917o = null;
                                                                        c0196f7.f8918p = null;
                                                                        c0196f7.f8919q = null;
                                                                        c0196f7.f8920r = c0565p7M8317a;
                                                                        c0196f7.f8923u = 4;
                                                                        objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                        r5 = r8;
                                                                        if (objM7107b2 != ap1Var) {
                                                                            r10 = r5;
                                                                            if (((Boolean) objM7107b2).booleanValue()) {
                                                                                vr7Var = (vr7) this.f31635j;
                                                                                str = q56Var3.f28382a;
                                                                                c0196f7.f8914l = null;
                                                                                c0196f7.f8915m = null;
                                                                                c0196f7.f8916n = r5;
                                                                                c0196f7.f8917o = null;
                                                                                c0196f7.f8918p = null;
                                                                                c0196f7.f8919q = null;
                                                                                c0196f7.f8920r = null;
                                                                                c0196f7.f8923u = 5;
                                                                                if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                                    r11 = r5;
                                                                                    z = true;
                                                                                    r4 = r11;
                                                                                    Boolean boolValueOf8 = Boolean.valueOf(z);
                                                                                    r4.mo11013g(null);
                                                                                    return boolValueOf8;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        c0565p7 = c0565p9;
                                                                        r7 = r9;
                                                                    }
                                                                }
                                                            }
                                                            r4 = r7;
                                                            r8 = r4;
                                                            c0565p7M8317a = C0565p7.m8317a(c0565p8, null, null, xb1.m12074y0(c0565p7.f26892c, fe9Var), null, 11);
                                                            q56Var3 = q56Var2;
                                                            c0196f7.f8914l = q56Var3;
                                                            c0196f7.f8915m = null;
                                                            c0196f7.f8916n = r8;
                                                            c0196f7.f8917o = null;
                                                            c0196f7.f8918p = null;
                                                            c0196f7.f8919q = null;
                                                            c0196f7.f8920r = c0565p7M8317a;
                                                            c0196f7.f8923u = 4;
                                                            objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                            r5 = r8;
                                                            if (objM7107b2 != ap1Var) {
                                                                r10 = r5;
                                                                if (((Boolean) objM7107b2).booleanValue()) {
                                                                    vr7Var = (vr7) this.f31635j;
                                                                    str = q56Var3.f28382a;
                                                                    c0196f7.f8914l = null;
                                                                    c0196f7.f8915m = null;
                                                                    c0196f7.f8916n = r5;
                                                                    c0196f7.f8917o = null;
                                                                    c0196f7.f8918p = null;
                                                                    c0196f7.f8919q = null;
                                                                    c0196f7.f8920r = null;
                                                                    c0196f7.f8923u = 5;
                                                                    if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                        r11 = r5;
                                                                        z = true;
                                                                        r4 = r11;
                                                                        Boolean boolValueOf9 = Boolean.valueOf(z);
                                                                        r4.mo11013g(null);
                                                                        return boolValueOf9;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                r6 = r10;
                                            } else if (z14.m12812k(((gb6) it2.next()).f10818a, fe9Var.mo3486b())) {
                                            }
                                        }
                                    }
                                } else if (z14.m12812k(((t06) it.next()).mo7032b(), fe9Var.mo3486b())) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    list2 = c0565p7.f26892c;
                                    if (list2 == null) {
                                        it2 = list2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                if (!AbstractC0454m7.m7110e(new m06(fe9Var), ((Number) ((w73) this.f31637l).mo240b()).longValue())) {
                                                    r10 = r5;
                                                    if (fe9Var instanceof gb6) {
                                                        r10 = r5;
                                                        if (z14.m12812k(c0673s3.mo240b(), q56Var2.f28382a)) {
                                                            arrayListM8318b = c0565p7.m8318b();
                                                            arrayList = new ArrayList();
                                                            size = arrayListM8318b.size();
                                                            i = 0;
                                                            while (i < size) {
                                                                obj2 = arrayListM8318b.get(i);
                                                                i++;
                                                                if (!z14.m12812k(((q56) obj2).f28384c, q56Var2.f28384c)) {
                                                                    arrayList.add(obj2);
                                                                }
                                                            }
                                                            C0565p7 c0565p7M7113h7 = AbstractC0454m7.m7113h(c0565p7, arrayList);
                                                            c0565p7M8317a = C0565p7.m8317a(c0565p7M7113h7, xb1.m12074y0(list, new m06(fe9Var)), null, null, null, 14);
                                                            c0565p8 = c0565p7M7113h7;
                                                            r7 = r5;
                                                            if (list.size() < 2000) {
                                                                c0196f7.f8914l = q56Var2;
                                                                c0196f7.f8915m = fe9Var;
                                                                c0196f7.f8916n = r5;
                                                                c0196f7.f8917o = c0565p7;
                                                                c0196f7.f8918p = c0565p8;
                                                                c0196f7.f8919q = c0565p7M8317a;
                                                                c0196f7.f8923u = 3;
                                                                objM7107b = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                if (objM7107b != ap1Var) {
                                                                    c0565p9 = c0565p7;
                                                                    objM7107b2 = objM7107b;
                                                                    r9 = r5;
                                                                    r8 = r9;
                                                                    if (((Boolean) objM7107b2).booleanValue()) {
                                                                        q56Var3 = q56Var2;
                                                                        c0196f7.f8914l = q56Var3;
                                                                        c0196f7.f8915m = null;
                                                                        c0196f7.f8916n = r8;
                                                                        c0196f7.f8917o = null;
                                                                        c0196f7.f8918p = null;
                                                                        c0196f7.f8919q = null;
                                                                        c0196f7.f8920r = c0565p7M8317a;
                                                                        c0196f7.f8923u = 4;
                                                                        objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                        r5 = r8;
                                                                        if (objM7107b2 != ap1Var) {
                                                                            r10 = r5;
                                                                            if (((Boolean) objM7107b2).booleanValue()) {
                                                                                vr7Var = (vr7) this.f31635j;
                                                                                str = q56Var3.f28382a;
                                                                                c0196f7.f8914l = null;
                                                                                c0196f7.f8915m = null;
                                                                                c0196f7.f8916n = r5;
                                                                                c0196f7.f8917o = null;
                                                                                c0196f7.f8918p = null;
                                                                                c0196f7.f8919q = null;
                                                                                c0196f7.f8920r = null;
                                                                                c0196f7.f8923u = 5;
                                                                                if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                                    r11 = r5;
                                                                                    z = true;
                                                                                    r4 = r11;
                                                                                    Boolean boolValueOf10 = Boolean.valueOf(z);
                                                                                    r4.mo11013g(null);
                                                                                    return boolValueOf10;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        c0565p7 = c0565p9;
                                                                        r7 = r9;
                                                                    }
                                                                }
                                                            }
                                                            r4 = r7;
                                                            r8 = r4;
                                                            c0565p7M8317a = C0565p7.m8317a(c0565p8, null, null, xb1.m12074y0(c0565p7.f26892c, fe9Var), null, 11);
                                                            q56Var3 = q56Var2;
                                                            c0196f7.f8914l = q56Var3;
                                                            c0196f7.f8915m = null;
                                                            c0196f7.f8916n = r8;
                                                            c0196f7.f8917o = null;
                                                            c0196f7.f8918p = null;
                                                            c0196f7.f8919q = null;
                                                            c0196f7.f8920r = c0565p7M8317a;
                                                            c0196f7.f8923u = 4;
                                                            objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                            r5 = r8;
                                                            if (objM7107b2 != ap1Var) {
                                                                r10 = r5;
                                                                if (((Boolean) objM7107b2).booleanValue()) {
                                                                    vr7Var = (vr7) this.f31635j;
                                                                    str = q56Var3.f28382a;
                                                                    c0196f7.f8914l = null;
                                                                    c0196f7.f8915m = null;
                                                                    c0196f7.f8916n = r5;
                                                                    c0196f7.f8917o = null;
                                                                    c0196f7.f8918p = null;
                                                                    c0196f7.f8919q = null;
                                                                    c0196f7.f8920r = null;
                                                                    c0196f7.f8923u = 5;
                                                                    if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                        r11 = r5;
                                                                        z = true;
                                                                        r4 = r11;
                                                                        Boolean boolValueOf11 = Boolean.valueOf(z);
                                                                        r4.mo11013g(null);
                                                                        return boolValueOf11;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                r6 = r10;
                                            } else if (z14.m12812k(((gb6) it2.next()).f10818a, fe9Var.mo3486b())) {
                                            }
                                        }
                                    } else {
                                        it2 = list2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                if (!AbstractC0454m7.m7110e(new m06(fe9Var), ((Number) ((w73) this.f31637l).mo240b()).longValue())) {
                                                    r10 = r5;
                                                    if (fe9Var instanceof gb6) {
                                                        r10 = r5;
                                                        if (z14.m12812k(c0673s3.mo240b(), q56Var2.f28382a)) {
                                                            arrayListM8318b = c0565p7.m8318b();
                                                            arrayList = new ArrayList();
                                                            size = arrayListM8318b.size();
                                                            i = 0;
                                                            while (i < size) {
                                                                obj2 = arrayListM8318b.get(i);
                                                                i++;
                                                                if (!z14.m12812k(((q56) obj2).f28384c, q56Var2.f28384c)) {
                                                                    arrayList.add(obj2);
                                                                }
                                                            }
                                                            C0565p7 c0565p7M7113h8 = AbstractC0454m7.m7113h(c0565p7, arrayList);
                                                            c0565p7M8317a = C0565p7.m8317a(c0565p7M7113h8, xb1.m12074y0(list, new m06(fe9Var)), null, null, null, 14);
                                                            c0565p8 = c0565p7M7113h8;
                                                            r7 = r5;
                                                            if (list.size() < 2000) {
                                                                c0196f7.f8914l = q56Var2;
                                                                c0196f7.f8915m = fe9Var;
                                                                c0196f7.f8916n = r5;
                                                                c0196f7.f8917o = c0565p7;
                                                                c0196f7.f8918p = c0565p8;
                                                                c0196f7.f8919q = c0565p7M8317a;
                                                                c0196f7.f8923u = 3;
                                                                objM7107b = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                if (objM7107b != ap1Var) {
                                                                    c0565p9 = c0565p7;
                                                                    objM7107b2 = objM7107b;
                                                                    r9 = r5;
                                                                    r8 = r9;
                                                                    if (((Boolean) objM7107b2).booleanValue()) {
                                                                        q56Var3 = q56Var2;
                                                                        c0196f7.f8914l = q56Var3;
                                                                        c0196f7.f8915m = null;
                                                                        c0196f7.f8916n = r8;
                                                                        c0196f7.f8917o = null;
                                                                        c0196f7.f8918p = null;
                                                                        c0196f7.f8919q = null;
                                                                        c0196f7.f8920r = c0565p7M8317a;
                                                                        c0196f7.f8923u = 4;
                                                                        objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                                        r5 = r8;
                                                                        if (objM7107b2 != ap1Var) {
                                                                            r10 = r5;
                                                                            if (((Boolean) objM7107b2).booleanValue()) {
                                                                                vr7Var = (vr7) this.f31635j;
                                                                                str = q56Var3.f28382a;
                                                                                c0196f7.f8914l = null;
                                                                                c0196f7.f8915m = null;
                                                                                c0196f7.f8916n = r5;
                                                                                c0196f7.f8917o = null;
                                                                                c0196f7.f8918p = null;
                                                                                c0196f7.f8919q = null;
                                                                                c0196f7.f8920r = null;
                                                                                c0196f7.f8923u = 5;
                                                                                if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                                    r11 = r5;
                                                                                    z = true;
                                                                                    r4 = r11;
                                                                                    Boolean boolValueOf12 = Boolean.valueOf(z);
                                                                                    r4.mo11013g(null);
                                                                                    return boolValueOf12;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        c0565p7 = c0565p9;
                                                                        r7 = r9;
                                                                    }
                                                                }
                                                            }
                                                            r4 = r7;
                                                            r8 = r4;
                                                            c0565p7M8317a = C0565p7.m8317a(c0565p8, null, null, xb1.m12074y0(c0565p7.f26892c, fe9Var), null, 11);
                                                            q56Var3 = q56Var2;
                                                            c0196f7.f8914l = q56Var3;
                                                            c0196f7.f8915m = null;
                                                            c0196f7.f8916n = r8;
                                                            c0196f7.f8917o = null;
                                                            c0196f7.f8918p = null;
                                                            c0196f7.f8919q = null;
                                                            c0196f7.f8920r = c0565p7M8317a;
                                                            c0196f7.f8923u = 4;
                                                            objM7107b2 = AbstractC0454m7.m7107b(c0565p7M8317a, c0196f7);
                                                            r5 = r8;
                                                            if (objM7107b2 != ap1Var) {
                                                                r10 = r5;
                                                                if (((Boolean) objM7107b2).booleanValue()) {
                                                                    vr7Var = (vr7) this.f31635j;
                                                                    str = q56Var3.f28382a;
                                                                    c0196f7.f8914l = null;
                                                                    c0196f7.f8915m = null;
                                                                    c0196f7.f8916n = r5;
                                                                    c0196f7.f8917o = null;
                                                                    c0196f7.f8918p = null;
                                                                    c0196f7.f8919q = null;
                                                                    c0196f7.f8920r = null;
                                                                    c0196f7.f8923u = 5;
                                                                    if (vr7Var.m11102b(str, c0565p7M8317a, c0196f7) != ap1Var) {
                                                                        r11 = r5;
                                                                        z = true;
                                                                        r4 = r11;
                                                                        Boolean boolValueOf13 = Boolean.valueOf(z);
                                                                        r4.mo11013g(null);
                                                                        return boolValueOf13;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                r6 = r10;
                                            } else if (z14.m12812k(((gb6) it2.next()).f10818a, fe9Var.mo3486b())) {
                                            }
                                        }
                                    }
                                } else if (z14.m12812k(((t06) it.next()).mo7032b(), fe9Var.mo3486b())) {
                                }
                            }
                        }
                        r10 = r5;
                        r6 = r10;
                    }
                    return ap1Var;
                }
                r6 = xf5Var;
                z = false;
                r4 = r6;
                Boolean boolValueOf14 = Boolean.valueOf(z);
                r4.mo11013g(null);
                return boolValueOf14;
            } catch (Throwable th5) {
                th = th5;
                r4 = xf5Var;
                obj = null;
                r3 = r4;
                r3.mo11013g(obj);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            r2 = r12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX INFO: renamed from: G */
    public final Object m9599G(String str, nn1 nn1Var) {
        C0233g7 c0233g7;
        String str2 = str;
        vr7 vr7Var = (vr7) this.f31635j;
        if (nn1Var instanceof C0233g7) {
            c0233g7 = (C0233g7) nn1Var;
            int i = c0233g7.f10644p;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0233g7.f10644p = i - Integer.MIN_VALUE;
            } else {
                c0233g7 = new C0233g7(this, nn1Var);
            }
        } else {
            c0233g7 = new C0233g7(this, nn1Var);
        }
        Object objM2782O = c0233g7.f10642n;
        int i2 = c0233g7.f10644p;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objM2782O);
            c0233g7.f10640l = str2;
            c0233g7.f10644p = 1;
            objM2782O = e65.m2782O(vr7Var.f37486a, new C0404kv(vr7Var, str2, null, (byte) 4), c0233g7);
            if (objM2782O != ap1Var) {
            }
            return ap1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C0565p7 c0565p7 = c0233g7.f10641m;
            yy4.m12769w(objM2782O);
            return c0565p7;
        }
        str2 = c0233g7.f10640l;
        yy4.m12769w(objM2782O);
        C0565p7 c0565p8 = (C0565p7) objM2782O;
        long jLongValue = ((Number) ((w73) this.f31637l).mo240b()).longValue() - 604800000;
        List list = c0565p8.f26890a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((t06) obj).mo7031a() >= jLongValue) {
                arrayList.add(obj);
            }
        }
        List list2 = c0565p8.f26892c;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (((gb6) obj2).f10820c >= jLongValue) {
                arrayList2.add(obj2);
            }
        }
        C0565p7 c0565p7M8317a = C0565p7.m8317a(c0565p8, arrayList, null, arrayList2, null, 10);
        if (!c0565p7M8317a.equals(c0565p8) && z14.m12812k(((C0673s3) this.f31636k).mo240b(), str2)) {
            c0233g7.f10640l = null;
            c0233g7.f10641m = c0565p7M8317a;
            c0233g7.f10644p = 2;
            if (vr7Var.m11102b(str2, c0565p7M8317a, c0233g7) == ap1Var) {
                return ap1Var;
            }
        }
        return c0565p7M8317a;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x0443  */
    /* JADX INFO: renamed from: H */
    public final s58 m9600H() {
        C0765ul c0765ul;
        int i;
        char c;
        rx5 rx5Var;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Object obj;
        ArrayList arrayList;
        s58 s58Var;
        Boolean bool;
        ArrayList arrayList2 = (ArrayList) this.f31637l;
        C0765ul c0765ul2 = (C0765ul) this.f31635j;
        Bitmap bitmap = c0765ul2.f35826a;
        int height = bitmap.getHeight() * bitmap.getWidth();
        double dSqrt = height > 12544 ? Math.sqrt(12544.0d / ((double) height)) : -1.0d;
        int i7 = 0;
        if (dSqrt <= 0.0d) {
            c0765ul = c0765ul2;
        } else {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(z14.m12813l(c0765ul2), (int) Math.ceil(((double) bitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmap.getHeight()) * dSqrt), false);
            bitmapCreateScaledBitmap.getClass();
            c0765ul = new C0765ul(bitmapCreateScaledBitmap);
        }
        Bitmap bitmap2 = c0765ul.f35826a;
        uj7 uj7Var = (uj7) this.f31638m;
        if (c0765ul != c0765ul2 && uj7Var != null) {
            float width = bitmap2.getWidth() / bitmap.getWidth();
            this.f31638m = new uj7((float) Math.floor(uj7Var.f35799a * width), (float) Math.floor(uj7Var.f35800b * width), Math.min((float) Math.ceil(uj7Var.f35801c * width), bitmap2.getWidth()), Math.min((float) Math.ceil(uj7Var.f35802d * width), bitmap2.getHeight()));
        }
        int width2 = bitmap2.getWidth();
        int[] iArr = new int[bitmap2.getHeight() * width2];
        C0765ul.m10742c(c0765ul, iArr, 120);
        uj7 uj7Var2 = (uj7) this.f31638m;
        if (uj7Var2 != null) {
            float f = uj7Var2.f35800b;
            float f2 = uj7Var2.f35799a;
            float f3 = uj7Var2.f35801c - f2;
            float f4 = uj7Var2.f35802d - f;
            int[] iArr2 = new int[(int) (f3 * f4)];
            int i8 = (int) f4;
            for (int i9 = 0; i9 < i8; i9++) {
                float f5 = i9;
                int i10 = (int) (f5 * f3);
                float f6 = ((f5 + f) * width2) + f2;
                r00.m9107q(i10, (int) f6, (int) (f6 + f3), iArr, iArr2);
            }
            iArr = iArr2;
        }
        qx5[] qx5VarArr = arrayList2.isEmpty() ? null : (qx5[]) arrayList2.toArray(new qx5[0]);
        dc1 dc1Var = new dc1();
        dc1Var.f5826l = new float[3];
        dc1Var.f5827m = new ArrayList();
        dc1Var.f5825k = qx5VarArr;
        int[] iArr3 = new int[32768];
        dc1Var.f5824j = iArr3;
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            int iM11138x = (vv6.m11138x((i12 >> 16) & 255, 8, 5) << 10) | (vv6.m11138x((i12 >> 8) & 255, 8, 5) << 5) | vv6.m11138x(i12 & 255, 8, 5);
            iArr[i11] = iM11138x;
            iArr3[iM11138x] = iArr3[iM11138x] + 1;
        }
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i = -16777216;
            if (i13 >= 32768) {
                break;
            }
            if (iArr3[i13] > 0) {
                int iM11138x2 = (vv6.m11138x((i13 >> 10) & 31, 5, 8) << 16) | (-16777216) | (vv6.m11138x((i13 >> 5) & 31, 5, 8) << 8) | vv6.m11138x(i13 & 31, 5, 8);
                float[] fArr = (float[]) dc1Var.f5826l;
                mr9.m7306n((iM11138x2 >> 16) & 255, (iM11138x2 >> 8) & 255, iM11138x2 & 255, fArr);
                if (dc1Var.m2303F(fArr)) {
                    iArr3[i13] = 0;
                }
            }
            if (iArr3[i13] > 0) {
                i14++;
            }
            i13++;
        }
        int[] iArr4 = new int[i14];
        dc1Var.f5823i = iArr4;
        int i15 = 0;
        for (int i16 = 0; i16 < 32768; i16++) {
            if (iArr3[i16] > 0) {
                iArr4[i15] = i16;
                i15++;
            }
        }
        if (i14 > 16) {
            int i17 = 1;
            c = 2;
            rx5Var = null;
            w37 w37Var = new w37();
            w37Var.m11332a(new cc1(dc1Var, 0, ((int[]) dc1Var.f5823i).length - 1));
            while (w37Var.f38084j < 16) {
                Object[] objArr = w37Var.f38083i;
                int i18 = -1;
                if (objArr == null || w37Var.isEmpty()) {
                    obj = null;
                } else {
                    int i19 = w37Var.f38084j - 1;
                    w37Var.f38084j = i19;
                    obj = objArr[0];
                    objArr[0] = objArr[i19];
                    objArr[i19] = null;
                    lq4.m6954o(objArr, 0, i19);
                }
                cc1 cc1Var = (cc1) obj;
                if (cc1Var == null) {
                    break;
                }
                int i20 = cc1Var.f4054b;
                int iMin = cc1Var.f4053a;
                int i21 = i17;
                if ((i20 + 1) - iMin <= i21) {
                    break;
                }
                dc1 dc1Var2 = cc1Var.f4062j;
                if ((i20 + 1) - iMin <= i21) {
                    fr2.m3619r("Can not split a box with only 1 color");
                    throw null;
                }
                int i22 = cc1Var.f4057e - cc1Var.f4056d;
                int i23 = cc1Var.f4059g - cc1Var.f4058f;
                int i24 = cc1Var.f4061i - cc1Var.f4060h;
                if (i22 >= i23 && i22 >= i24) {
                    i18 = -3;
                } else if (i23 >= i22 && i23 >= i24) {
                    i18 = -2;
                }
                int[] iArr5 = (int[]) dc1Var2.f5823i;
                int[] iArr6 = (int[]) dc1Var2.f5824j;
                vv6.m11137w(i18, iMin, i20, iArr5);
                Arrays.sort(iArr5, iMin, cc1Var.f4054b + 1);
                vv6.m11137w(i18, iMin, cc1Var.f4054b, iArr5);
                int i25 = cc1Var.f4055c / 2;
                int i26 = 0;
                int i27 = iMin;
                while (true) {
                    int i28 = cc1Var.f4054b;
                    if (i27 > i28) {
                        break;
                    }
                    i26 += iArr6[iArr5[i27]];
                    if (i26 >= i25) {
                        iMin = Math.min(i28 - 1, i27);
                        break;
                    }
                    i27++;
                }
                cc1 cc1Var2 = new cc1(dc1Var2, iMin + 1, cc1Var.f4054b);
                cc1Var.f4054b = iMin;
                cc1Var.m1663a();
                w37Var.m11332a(cc1Var2);
                w37Var.m11332a(cc1Var);
                i17 = 1;
            }
            ArrayList arrayList3 = new ArrayList();
            int i29 = 0;
            while (true) {
                if ((i29 < w37Var.f38084j ? 1 : i7) == 0) {
                    i2 = i7;
                    dc1Var.f5827m = arrayList3;
                    break;
                }
                Object[] objArr2 = w37Var.f38083i;
                if (objArr2 != null) {
                    if (i29 >= w37Var.f38084j) {
                        objArr2 = null;
                    }
                    if (objArr2 != null) {
                        int i30 = i29 + 1;
                        cc1 cc1Var3 = (cc1) objArr2[i29];
                        dc1 dc1Var3 = cc1Var3.f4062j;
                        int[] iArr7 = (int[]) dc1Var3.f5823i;
                        int[] iArr8 = (int[]) dc1Var3.f5824j;
                        int i31 = cc1Var3.f4053a;
                        int i32 = cc1Var3.f4054b;
                        if (i31 <= i32) {
                            i4 = i7;
                            i5 = i4;
                            i6 = i5;
                            int i33 = i6;
                            while (true) {
                                int i34 = iArr7[i31];
                                int i35 = iArr8[i34];
                                i4 += i35;
                                i5 = (((i34 >> 10) & 31) * i35) + i5;
                                i6 = (((i34 >> 5) & 31) * i35) + i6;
                                i33 = (i35 * (i34 & 31)) + i33;
                                if (i31 == i32) {
                                    break;
                                }
                                i31++;
                            }
                            i3 = i33;
                        } else {
                            i3 = i7;
                            i4 = i3;
                            i5 = i4;
                            i6 = i5;
                        }
                        float f7 = i4;
                        int i36 = i7;
                        rx5 rx5Var2 = new rx5((vv6.m11138x((int) Math.rint(i5 / f7), 5, 8) << 16) | (-16777216) | (vv6.m11138x((int) Math.rint(i6 / f7), 5, 8) << 8) | vv6.m11138x((int) Math.rint(i3 / f7), 5, 8), i4);
                        if (!dc1Var.m2303F(rx5Var2.f31283c)) {
                            arrayList3.add(rx5Var2);
                        }
                        i29 = i30;
                        i7 = i36;
                    }
                }
                bf2.m1136e();
                throw null;
            }
        }
        dc1Var.f5827m = new ArrayList();
        int i37 = 0;
        while (i37 < i14) {
            int i38 = iArr4[i37];
            int i39 = i;
            ((ArrayList) dc1Var.f5827m).add(new rx5((vv6.m11138x((i38 >> 10) & 31, 5, 8) << 16) | i39 | (vv6.m11138x((i38 >> 5) & 31, 5, 8) << 8) | vv6.m11138x(i38 & 31, 5, 8), iArr3[i38]));
            i37++;
            i = i39;
        }
        c = 2;
        rx5Var = null;
        i2 = 0;
        ArrayList arrayList4 = (ArrayList) dc1Var.f5827m;
        ArrayList arrayList5 = (ArrayList) this.f31636k;
        s58 s58Var2 = new s58(arrayList4, arrayList5);
        HashMap map = (HashMap) s58Var2.f31637l;
        int size = arrayList5.size();
        int i40 = i2;
        while (i40 < size) {
            Object obj2 = arrayList5.get(i40);
            i40++;
            qq8 qq8Var = (qq8) obj2;
            float[] fArr2 = qq8Var.f29238c;
            float[] fArr3 = qq8Var.f29236a;
            int length2 = fArr2.length;
            float f8 = 0.0f;
            float f9 = 0.0f;
            for (int i41 = i2; i41 < length2; i41++) {
                float f10 = fArr2[i41];
                if (f10 > 0.0f) {
                    f9 += f10;
                }
            }
            if (f9 != 0.0f) {
                for (int i42 = i2; i42 < length2; i42++) {
                    float f11 = fArr2[i42];
                    if (f11 > 0.0f) {
                        fArr2[i42] = f11 / f9;
                    }
                }
            }
            HashMap map2 = (HashMap) s58Var2.f31636k;
            ArrayList arrayList6 = (ArrayList) s58Var2.f31635j;
            int size2 = arrayList6.size();
            int i43 = i2;
            float f12 = 0.0f;
            rx5 rx5Var3 = rx5Var;
            while (i43 < size2) {
                rx5 rx5Var4 = (rx5) arrayList6.get(i43);
                int i44 = i2;
                float[] fArr4 = rx5Var4.f31283c;
                float f13 = fArr4[1];
                float f14 = f8;
                float[] fArr5 = qq8Var.f29237b;
                if (f13 < fArr3[i44] || f13 > fArr3[c]) {
                    arrayList = arrayList5;
                    s58Var = s58Var2;
                } else {
                    float f15 = fArr4[c];
                    if (f15 < fArr5[i44] || f15 > fArr5[c] || ((bool = (Boolean) map.get(Integer.valueOf(rx5Var4.f31281a))) != null && bool.booleanValue())) {
                        arrayList = arrayList5;
                        s58Var = s58Var2;
                    } else {
                        float[] fArr6 = rx5Var4.f31283c;
                        arrayList = arrayList5;
                        rx5 rx5Var5 = (rx5) s58Var2.f31638m;
                        int i45 = rx5Var5 != null ? rx5Var5.f31282b : 1;
                        s58Var = s58Var2;
                        float[] fArr7 = qq8Var.f29238c;
                        float f16 = fArr7[i44];
                        float fAbs = f16 > f14 ? (1.0f - Math.abs(fArr6[1] - fArr3[1])) * f16 : f14;
                        float f17 = fArr7[1];
                        float fAbs2 = f17 > f14 ? (1.0f - Math.abs(fArr6[c] - fArr5[1])) * f17 : f14;
                        float f18 = fArr7[c];
                        float f19 = fAbs + fAbs2 + (f18 > f14 ? (rx5Var4.f31282b / i45) * f18 : f14);
                        if (rx5Var3 == null || f19 > f12) {
                            rx5Var3 = rx5Var4;
                            f12 = f19;
                        }
                    }
                }
                i43++;
                f8 = f14;
                i2 = i44;
                arrayList5 = arrayList;
                s58Var2 = s58Var;
            }
            ArrayList arrayList7 = arrayList5;
            s58 s58Var3 = s58Var2;
            int i46 = i2;
            if (rx5Var3 != null) {
                map.put(Integer.valueOf(rx5Var3.f31281a), Boolean.TRUE);
            }
            map2.put(qq8Var, rx5Var3);
            i2 = i46;
            arrayList5 = arrayList7;
            s58Var2 = s58Var3;
        }
        s58 s58Var4 = s58Var2;
        map.clear();
        return s58Var4;
    }

    /* JADX INFO: renamed from: I */
    public final ArrayList m9601I() {
        ArrayList arrayList = new ArrayList();
        for (d33 d33Var : ((HashMap) this.f31636k).values()) {
            if (d33Var != null) {
                arrayList.add(d33Var);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J */
    public final ArrayList m9602J() {
        ArrayList arrayList = new ArrayList();
        for (d33 d33Var : ((HashMap) this.f31636k).values()) {
            if (d33Var != null) {
                arrayList.add(d33Var.f5427c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K */
    public final List m9603K() {
        ArrayList arrayList;
        if (((ArrayList) this.f31635j).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f31635j)) {
            arrayList = new ArrayList((ArrayList) this.f31635j);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: M */
    public final gk9 m9604M(p91 p91Var, String str) {
        gk9 gk9Var;
        gk9 gk9VarMo5724a;
        synchronized (((gm7) this.f31638m)) {
            gk9Var = (gk9) ((ok9) this.f31635j).f25819a.get(str);
            if (p91Var.m8339e(gk9Var)) {
                kk9 kk9Var = (kk9) this.f31636k;
                if (kk9Var instanceof ow7) {
                    ow7 ow7Var = (ow7) kk9Var;
                    gk9Var.getClass();
                    qn4 qn4Var = ow7Var.f26408d;
                    if (qn4Var != null) {
                        ep3 ep3Var = ow7Var.f26409e;
                        ep3Var.getClass();
                        b04.m772j(gk9Var, ep3Var, qn4Var);
                    }
                }
                gk9Var.getClass();
            } else {
                yd5 yd5Var = new yd5((kr1) this.f31637l);
                yd5Var.f18503a.put(b04.f1926x, str);
                kk9 kk9Var2 = (kk9) this.f31636k;
                kk9Var2.getClass();
                try {
                    try {
                        gk9VarMo5724a = kk9Var2.mo4719c(p91Var, yd5Var);
                    } catch (AbstractMethodError unused) {
                        Class clsMo2152b = p91Var.mo2152b();
                        clsMo2152b.getClass();
                        gk9VarMo5724a = kk9Var2.mo5725b(clsMo2152b, yd5Var);
                    }
                } catch (AbstractMethodError unused2) {
                    Class clsMo2152b2 = p91Var.mo2152b();
                    clsMo2152b2.getClass();
                    gk9VarMo5724a = kk9Var2.mo5724a(clsMo2152b2);
                }
                gk9Var = gk9VarMo5724a;
                ok9 ok9Var = (ok9) this.f31635j;
                ok9Var.getClass();
                gk9Var.getClass();
                gk9 gk9Var2 = (gk9) ok9Var.f25819a.put(str, gk9Var);
                if (gk9Var2 != null) {
                    gk9Var2.m4134q();
                }
            }
        }
        return gk9Var;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m9605N(Context context) {
        if (((Boolean) this.f31637l) == null) {
            this.f31637l = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.f31636k).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f31637l).booleanValue();
    }

    /* JADX INFO: renamed from: O */
    public final boolean m9606O(Context context) {
        Boolean boolValueOf = (Boolean) this.f31636k;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.f31636k = boolValueOf;
        }
        if (!boolValueOf.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f31636k).booleanValue();
    }

    /* JADX INFO: renamed from: P */
    public final IndirectLight m9607P(boolean z) {
        int i;
        double d;
        double d2;
        double d3;
        double dExp;
        int i2;
        Engine engine = (Engine) this.f31635j;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f31638m;
        Boolean boolValueOf = Boolean.valueOf(z);
        Object ox5Var = linkedHashMap.get(boolValueOf);
        if (ox5Var == null) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(73728).order(ByteOrder.nativeOrder());
            List listM13005E = zl5.m13005E(new xl8(-0.6d, 0.6d, 0.9d, 0.35d, 2.2d, 0.98d, 0.95d, 0.9d), new xl8(0.9d, 0.15d, 0.7d, 0.4d, 0.65d, 0.82d, 0.9d, 1.0d), new xl8(0.7d, 0.6d, -0.8d, 0.15d, 1.3d, 0.94d, 0.97d, 1.0d));
            int i3 = 3;
            double[] dArr = new double[3];
            int i4 = 0;
            while (true) {
                int i5 = 1;
                int i6 = 2;
                if (i4 >= 6) {
                    break;
                }
                int i7 = 0;
                while (true) {
                    int i8 = 32;
                    if (i7 < 32) {
                        double d4 = 0.5d;
                        double d5 = (((((double) i7) + 0.5d) * 2.0d) / 32.0d) - 1.0d;
                        int i9 = 0;
                        while (i9 < i8) {
                            double d6 = d5;
                            double d7 = (((((double) i9) + d4) * 2.0d) / 32.0d) - 1.0d;
                            if (i4 == 0) {
                                i = i5;
                                i7 = i7;
                                d = d6;
                                dArr[0] = 1.0d;
                                dArr[i] = -d;
                                dArr[i6] = -d7;
                            } else if (i4 != i5) {
                                if (i4 == i6) {
                                    i2 = i5;
                                    d = d6;
                                    dArr[0] = d7;
                                    dArr[i2] = 1.0d;
                                    dArr[i6] = d;
                                } else if (i4 == i3) {
                                    i2 = i5;
                                    d = d6;
                                    dArr[0] = d7;
                                    dArr[i2] = -1.0d;
                                    dArr[i6] = -d;
                                } else if (i4 != 4) {
                                    dArr[0] = -d7;
                                    i2 = i5;
                                    dArr[i2] = -d6;
                                    dArr[i6] = -1.0d;
                                    d = d6;
                                } else {
                                    i2 = i5;
                                    d = d6;
                                    dArr[0] = d7;
                                    dArr[i2] = -d;
                                    dArr[i6] = 1.0d;
                                }
                                i = i2;
                            } else {
                                int i10 = i5;
                                i7 = i7;
                                d = d6;
                                dArr[0] = -1.0d;
                                i = i10;
                                dArr[i] = -d;
                                dArr[i6] = d7;
                            }
                            double d8 = 0.0d;
                            for (int i11 = 0; i11 < i3; i11++) {
                                double d9 = dArr[i11];
                                d8 = (d9 * d9) + d8;
                            }
                            double dSqrt = Math.sqrt(d8);
                            for (int i12 = 0; i12 < i3; i12++) {
                                dArr[i12] = dArr[i12] / dSqrt;
                            }
                            Iterator it = listM13005E.iterator();
                            double d10 = 0.07d;
                            double d11 = 0.07d;
                            double d12 = 0.07d;
                            while (it.hasNext()) {
                                xl8 xl8Var = (xl8) it.next();
                                xl8Var.getClass();
                                double d13 = dArr[0];
                                int i13 = i6;
                                Iterator it2 = it;
                                double d14 = xl8Var.f40573f * d13;
                                double d15 = dArr[i];
                                double[] dArr2 = dArr;
                                double d16 = (xl8Var.f40574g * d15) + d14;
                                double d17 = dArr2[i13];
                                List list = listM13005E;
                                double d18 = (xl8Var.f40575h * d17) + d16;
                                if (d18 <= 0.0d) {
                                    dExp = 0.0d;
                                } else {
                                    double d19 = ((xl8Var.f40577j * d17) + (xl8Var.f40576i * d13)) / (xl8Var.f40568a * d18);
                                    double d20 = ((d17 * xl8Var.f40580m) + ((d15 * xl8Var.f40579l) + (d13 * xl8Var.f40578k))) / (0.65d * d18);
                                    double d21 = d19 * d19;
                                    double d22 = d20 * d20;
                                    dExp = Math.exp(((d22 * d22) + (d21 * d21)) * (-0.5d)) * xl8Var.f40569b;
                                }
                                d10 += xl8Var.f40570c * dExp;
                                d11 = (xl8Var.f40571d * dExp) + d11;
                                d12 = (dExp * xl8Var.f40572e) + d12;
                                i6 = i13;
                                it = it2;
                                dArr = dArr2;
                                listM13005E = list;
                            }
                            List list2 = listM13005E;
                            double[] dArr3 = dArr;
                            int i14 = i6;
                            if (z) {
                                d10 = (d12 * 0.0722d) + (d11 * 0.7152d) + (d10 * 0.2126d);
                                d2 = d10;
                                d3 = d2;
                            } else {
                                d2 = d11;
                                d3 = d12;
                            }
                            byteBufferOrder.putFloat((float) d10).putFloat((float) d2).putFloat((float) d3);
                            i9++;
                            d5 = d;
                            i5 = i;
                            i7 = i7;
                            i6 = i14;
                            dArr = dArr3;
                            listM13005E = list2;
                            i3 = 3;
                            i8 = 32;
                            d4 = 0.5d;
                        }
                        i7++;
                        i3 = 3;
                    }
                }
                i4++;
                i3 = 3;
            }
            byteBufferOrder.flip();
            long jNCreateBuilder = Texture.nCreateBuilder();
            new no2((byte) 3, jNCreateBuilder);
            Texture.nBuilderWidth(jNCreateBuilder, 32);
            Texture.nBuilderHeight(jNCreateBuilder, 32);
            Texture.nBuilderLevels(jNCreateBuilder, 6);
            Texture.nBuilderSampler(jNCreateBuilder, 2);
            Texture.nBuilderFormat(jNCreateBuilder, 29);
            long jNBuilderBuild = Texture.nBuilderBuild(jNCreateBuilder, engine.getNativeObject());
            if (jNBuilderBuild == 0) {
                fr2.m3619r("Couldn't create Texture");
                return null;
            }
            Texture texture = new Texture();
            texture.f4725a = jNBuilderBuild;
            try {
                ux8 ux8Var = new ux8();
                ux8Var.f36263a = byteBufferOrder;
                ux8Var.f36264b = 8;
                ux8Var.f36265c = true;
                ux8Var.f36266d = 5;
                int[] iArr = new int[6];
                for (int i15 = 0; i15 < 6; i15++) {
                    iArr[i15] = i15 * 12288;
                }
                vx8 vx8Var = new vx8();
                vx8Var.f37802i = (byte) 16;
                texture.m1897i(engine, ux8Var, iArr, vx8Var);
                try {
                    long jNCreateBuilder2 = IndirectLight.nCreateBuilder();
                    new no2((byte) 1, jNCreateBuilder2);
                    IndirectLight.nBuilderReflections(jNCreateBuilder2, texture.getNativeObject());
                    IndirectLight.nIrradiance(jNCreateBuilder2, 1, new float[]{0.85f, 0.85f, 0.85f});
                    IndirectLight.nIntensity(jNCreateBuilder2, 18000.0f);
                    long jNBuilderBuild2 = IndirectLight.nBuilderBuild(jNCreateBuilder2, engine.getNativeObject());
                    if (jNBuilderBuild2 == 0) {
                        throw new IllegalStateException("Couldn't create IndirectLight");
                    }
                    IndirectLight indirectLight = new IndirectLight();
                    indirectLight.f4717a = jNBuilderBuild2;
                    ox5Var = new ox5(texture, indirectLight);
                    linkedHashMap.put(boolValueOf, ox5Var);
                } catch (Throwable th) {
                    engine.m1854t(texture);
                    throw th;
                }
            } catch (Throwable th2) {
                engine.m1854t(texture);
                throw th2;
            }
        }
        return (IndirectLight) ((ox5) ox5Var).f26457j;
    }

    /* JADX INFO: renamed from: Q */
    public final void m9608Q(d33 d33Var) {
        j23 j23Var = d33Var.f5427c;
        String str = j23Var.f15593m;
        HashMap map = (HashMap) this.f31636k;
        if (map.get(str) != null) {
            return;
        }
        map.put(j23Var.f15593m, d33Var);
        if (w23.m11260J(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + j23Var);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m9609R(d33 d33Var) {
        HashMap map = (HashMap) this.f31636k;
        j23 j23Var = d33Var.f5427c;
        if (j23Var.f15573K) {
            ((z23) this.f31638m).m12866w(j23Var);
        }
        if (map.get(j23Var.f15593m) == d33Var && ((d33) map.put(j23Var.f15593m, null)) != null && w23.m11260J(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + j23Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007c A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:13:0x0029, B:28:0x006e, B:29:0x0076, B:31:0x007c, B:33:0x0086), top: B:48:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #0 {all -> 0x0093, blocks: (B:13:0x0029, B:28:0x006e, B:29:0x0076, B:31:0x007c, B:33:0x0086), top: B:48:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: S */
    public final Object m9610S(String str, pn1 pn1Var) throws Throwable {
        C0270h7 c0270h7;
        String str2;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        s06 s06Var;
        Iterator it;
        t06 t06Var;
        if (pn1Var instanceof C0270h7) {
            c0270h7 = (C0270h7) pn1Var;
            int i = c0270h7.f12291p;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0270h7.f12291p = i - Integer.MIN_VALUE;
            } else {
                c0270h7 = new C0270h7(this, pn1Var);
            }
        } else {
            c0270h7 = new C0270h7(this, pn1Var);
        }
        Object objM9599G = c0270h7.f12289n;
        int i2 = c0270h7.f12291p;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM9599G);
                xf5 xf5Var3 = (xf5) this.f31638m;
                c0270h7.f12287l = str;
                c0270h7.f12288m = xf5Var3;
                c0270h7.f12291p = 1;
                if (xf5Var3.mo11012f(c0270h7) != obj) {
                    str2 = str;
                    xf5Var = xf5Var3;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = c0270h7.f12288m;
                try {
                    yy4.m12769w(objM9599G);
                    it = ((C0565p7) objM9599G).f26890a.iterator();
                    do {
                        if (it.hasNext()) {
                            s06Var = null;
                            break;
                        }
                        t06Var = (t06) it.next();
                        if (t06Var instanceof s06) {
                            s06Var = (s06) t06Var;
                        } else {
                            s06Var = null;
                        }
                    } while (s06Var == null);
                    xf5Var = xf5Var2;
                    xf5Var.mo11013g(null);
                    return s06Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5Var = c0270h7.f12288m;
            str2 = c0270h7.f12287l;
            yy4.m12769w(objM9599G);
            if (z14.m12812k(((C0673s3) this.f31636k).mo240b(), str2)) {
                c0270h7.f12287l = null;
                c0270h7.f12288m = xf5Var;
                c0270h7.f12291p = 2;
                objM9599G = m9599G(str2, c0270h7);
                if (objM9599G != obj) {
                    xf5Var2 = xf5Var;
                    it = ((C0565p7) objM9599G).f26890a.iterator();
                    do {
                        if (it.hasNext()) {
                            s06Var = null;
                            break;
                        }
                        t06Var = (t06) it.next();
                        if (t06Var instanceof s06) {
                            s06Var = (s06) t06Var;
                        } else {
                            s06Var = null;
                        }
                    } while (s06Var == null);
                    xf5Var = xf5Var2;
                }
                return obj;
            }
            s06Var = null;
            xf5Var.mo11013g(null);
            return s06Var;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a5 A[Catch: all -> 0x00d9, PHI: r2 r11 r12 r13
  0x00a5: PHI (r2v5 ??) = (r2v11 ??), (r2v12 ??) binds: [B:36:0x00a3, B:21:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r11v8 ??) = (r11v16 ??), (r11v15 ??) binds: [B:36:0x00a3, B:21:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r12v4 java.lang.Object) = (r12v3 java.lang.Object), (r12v9 java.lang.Object) binds: [B:36:0x00a3, B:21:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r13v9 p7) = (r13v8 p7), (r13v13 p7) binds: [B:36:0x00a3, B:21:0x0047] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x00d9, blocks: (B:37:0x00a5, B:39:0x00ad, B:41:0x00b7, B:25:0x0056, B:35:0x0093, B:31:0x007b, B:33:0x0085), top: B:57:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:37:0x00a5, B:39:0x00ad, B:41:0x00b7, B:25:0x0056, B:35:0x0093, B:31:0x007b, B:33:0x0085), top: B:57:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b7 A[Catch: all -> 0x00d9, TRY_LEAVE, TryCatch #1 {all -> 0x00d9, blocks: (B:37:0x00a5, B:39:0x00ad, B:41:0x00b7, B:25:0x0056, B:35:0x0093, B:31:0x007b, B:33:0x0085), top: B:57:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c9, code lost:
    
        if (r10.m11102b(r2, r12, r1) == r8) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [s58] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12, types: [xf5] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [vf5] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v6, types: [vr7] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [vf5] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [xf5] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX INFO: renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9611U(java.lang.String r11, java.lang.String r12, p000.pn1 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s58.m9611U(java.lang.String, java.lang.String, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:114:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[LOOP:6: B:26:0x00a1->B:122:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:41:0x0105  */
    /* JADX WARN: Code duplicated, block: B:44:0x0111  */
    /* JADX WARN: Code duplicated, block: B:45:0x0114  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0105 -> B:42:0x0109). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x0209 -> B:94:0x023e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x0230 -> B:91:0x0235). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x0248 -> B:94:0x023e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: V */
    public final java.lang.Object m9612V(p000.C0565p7 r25, java.lang.String r26, p000.pn1 r27) {
        /*
            Method dump skipped, instruction units count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s58.m9612V(p7, java.lang.String, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: W */
    public final void m9613W() {
        b0a b0aVar = (b0a) this.f31636k;
        ((ScriptHandlerBoundaryInterface) ((rg2) this.f31637l).f30433j).remove();
        WebView webView = (WebView) this.f31638m;
        WeakHashMap weakHashMap = pl9.f27482a;
        if (!sl9.f32525e.mo8199b()) {
            throw sl9.m9894a();
        }
        pl9.m8450a(webView).f37257a.removeWebMessageListener("__laneImportNative");
        b0aVar.m809p().removeAllCookies(null);
        if (!sl9.f32527g.mo8199b()) {
            throw sl9.m9894a();
        }
        ((ProfileBoundaryInterface) b0aVar.f1944i).getWebStorage().deleteAllData();
        webView.clearCache(true);
        webView.clearFormData();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: X */
    public final Object m9614X(pn1 pn1Var) throws Throwable {
        iu7 iu7Var;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        ff1 ff1Var = (ff1) this.f31636k;
        if (pn1Var instanceof iu7) {
            iu7Var = (iu7) pn1Var;
            int i = iu7Var.f15238o;
            if ((i & Integer.MIN_VALUE) != 0) {
                iu7Var.f15238o = i - Integer.MIN_VALUE;
            } else {
                iu7Var = new iu7(this, pn1Var);
            }
        } else {
            iu7Var = new iu7(this, pn1Var);
        }
        Object obj = iu7Var.f15236m;
        int i2 = iu7Var.f15238o;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                if (ff1Var.m887b0()) {
                    return dc9Var;
                }
                xf5Var = (xf5) this.f31635j;
                iu7Var.f15235l = xf5Var;
                iu7Var.f15238o = 1;
                if (xf5Var.mo11012f(iu7Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = iu7Var.f15235l;
                try {
                    yy4.m12769w(obj);
                    ff1Var.m889d0(dc9Var);
                    xf5Var2.mo11013g(null);
                    return dc9Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = iu7Var.f15235l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            if (ff1Var.m887b0()) {
                xf5Var.mo11013g(null);
                return dc9Var;
            }
            iu7Var.f15235l = xf5Var;
            iu7Var.f15238o = 2;
            if (m9593A(iu7Var) != obj2) {
                xf5Var2 = xf5Var;
                ff1Var.m889d0(dc9Var);
                xf5Var2.mo11013g(null);
                return dc9Var;
            }
            return obj2;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: Y */
    public final Bundle m9615Y(String str, Bundle bundle) {
        HashMap map = (HashMap) this.f31637l;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Z */
    public final Object m9616Z(String str, pn1 pn1Var) throws Throwable {
        C0380k7 c0380k7;
        String str2;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        C0565p7 c0565p7;
        if (pn1Var instanceof C0380k7) {
            c0380k7 = (C0380k7) pn1Var;
            int i = c0380k7.f17378p;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0380k7.f17378p = i - Integer.MIN_VALUE;
            } else {
                c0380k7 = new C0380k7(this, pn1Var);
            }
        } else {
            c0380k7 = new C0380k7(this, pn1Var);
        }
        Object objM9599G = c0380k7.f17376n;
        int i2 = c0380k7.f17378p;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM9599G);
                xf5 xf5Var3 = (xf5) this.f31638m;
                c0380k7.f17374l = str;
                c0380k7.f17375m = xf5Var3;
                c0380k7.f17378p = 1;
                if (xf5Var3.mo11012f(c0380k7) != obj) {
                    str2 = str;
                    xf5Var = xf5Var3;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = c0380k7.f17375m;
                try {
                    yy4.m12769w(objM9599G);
                    c0565p7 = (C0565p7) objM9599G;
                    xf5Var = xf5Var2;
                    xf5Var.mo11013g(null);
                    return c0565p7;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5Var = c0380k7.f17375m;
            str2 = c0380k7.f17374l;
            yy4.m12769w(objM9599G);
            if (z14.m12812k(((C0673s3) this.f31636k).mo240b(), str2)) {
                c0380k7.f17374l = null;
                c0380k7.f17375m = xf5Var;
                c0380k7.f17378p = 2;
                objM9599G = m9599G(str2, c0380k7);
                if (objM9599G != obj) {
                    xf5Var2 = xf5Var;
                    c0565p7 = (C0565p7) objM9599G;
                    xf5Var = xf5Var2;
                }
                return obj;
            }
            wn2 wn2Var = wn2.f38991i;
            c0565p7 = new C0565p7(wn2Var, null, wn2Var, wn2Var);
            xf5Var.mo11013g(null);
            return c0565p7;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m9617a0(ft6 ft6Var) {
        if (((st6) this.f31636k) == st6.f32852j) {
            im5 im5Var = (im5) this.f31635j;
            if (im5Var == null) {
                fr2.m3619r("layoutCoordinates not set");
                return;
            }
            lq4.m6964y(ft6Var, im5Var.mo636P(0L), new oy4((tt6) this.f31638m, (byte) 25), true);
        }
        this.f31636k = st6.f32853k;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052 A[Catch: all -> 0x0149, TRY_ENTER, TryCatch #2 {all -> 0x0149, blocks: (B:3:0x0020, B:5:0x0026, B:7:0x0037, B:9:0x003b, B:10:0x004a, B:13:0x0052, B:14:0x0066, B:16:0x0073, B:17:0x007a, B:19:0x0094, B:21:0x00a7, B:22:0x00ab, B:24:0x00c4, B:25:0x00c9, B:27:0x00cd, B:28:0x00d2, B:30:0x00ec, B:31:0x00f1, B:35:0x010b, B:37:0x0113, B:39:0x0129, B:38:0x0123), top: B:63:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0073 A[Catch: all -> 0x0149, TryCatch #2 {all -> 0x0149, blocks: (B:3:0x0020, B:5:0x0026, B:7:0x0037, B:9:0x003b, B:10:0x004a, B:13:0x0052, B:14:0x0066, B:16:0x0073, B:17:0x007a, B:19:0x0094, B:21:0x00a7, B:22:0x00ab, B:24:0x00c4, B:25:0x00c9, B:27:0x00cd, B:28:0x00d2, B:30:0x00ec, B:31:0x00f1, B:35:0x010b, B:37:0x0113, B:39:0x0129, B:38:0x0123), top: B:63:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x007a A[Catch: all -> 0x0149, TryCatch #2 {all -> 0x0149, blocks: (B:3:0x0020, B:5:0x0026, B:7:0x0037, B:9:0x003b, B:10:0x004a, B:13:0x0052, B:14:0x0066, B:16:0x0073, B:17:0x007a, B:19:0x0094, B:21:0x00a7, B:22:0x00ab, B:24:0x00c4, B:25:0x00c9, B:27:0x00cd, B:28:0x00d2, B:30:0x00ec, B:31:0x00f1, B:35:0x010b, B:37:0x0113, B:39:0x0129, B:38:0x0123), top: B:63:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0094 A[Catch: all -> 0x0149, TryCatch #2 {all -> 0x0149, blocks: (B:3:0x0020, B:5:0x0026, B:7:0x0037, B:9:0x003b, B:10:0x004a, B:13:0x0052, B:14:0x0066, B:16:0x0073, B:17:0x007a, B:19:0x0094, B:21:0x00a7, B:22:0x00ab, B:24:0x00c4, B:25:0x00c9, B:27:0x00cd, B:28:0x00d2, B:30:0x00ec, B:31:0x00f1, B:35:0x010b, B:37:0x0113, B:39:0x0129, B:38:0x0123), top: B:63:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x00a7 A[Catch: all -> 0x0149, TryCatch #2 {all -> 0x0149, blocks: (B:3:0x0020, B:5:0x0026, B:7:0x0037, B:9:0x003b, B:10:0x004a, B:13:0x0052, B:14:0x0066, B:16:0x0073, B:17:0x007a, B:19:0x0094, B:21:0x00a7, B:22:0x00ab, B:24:0x00c4, B:25:0x00c9, B:27:0x00cd, B:28:0x00d2, B:30:0x00ec, B:31:0x00f1, B:35:0x010b, B:37:0x0113, B:39:0x0129, B:38:0x0123), top: B:63:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c4 A[Catch: all -> 0x0149, TryCatch #2 {all -> 0x0149, blocks: (B:3:0x0020, B:5:0x0026, B:7:0x0037, B:9:0x003b, B:10:0x004a, B:13:0x0052, B:14:0x0066, B:16:0x0073, B:17:0x007a, B:19:0x0094, B:21:0x00a7, B:22:0x00ab, B:24:0x00c4, B:25:0x00c9, B:27:0x00cd, B:28:0x00d2, B:30:0x00ec, B:31:0x00f1, B:35:0x010b, B:37:0x0113, B:39:0x0129, B:38:0x0123), top: B:63:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00cd A[Catch: all -> 0x0149, TryCatch #2 {all -> 0x0149, blocks: (B:3:0x0020, B:5:0x0026, B:7:0x0037, B:9:0x003b, B:10:0x004a, B:13:0x0052, B:14:0x0066, B:16:0x0073, B:17:0x007a, B:19:0x0094, B:21:0x00a7, B:22:0x00ab, B:24:0x00c4, B:25:0x00c9, B:27:0x00cd, B:28:0x00d2, B:30:0x00ec, B:31:0x00f1, B:35:0x010b, B:37:0x0113, B:39:0x0129, B:38:0x0123), top: B:63:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ec A[Catch: all -> 0x0149, TryCatch #2 {all -> 0x0149, blocks: (B:3:0x0020, B:5:0x0026, B:7:0x0037, B:9:0x003b, B:10:0x004a, B:13:0x0052, B:14:0x0066, B:16:0x0073, B:17:0x007a, B:19:0x0094, B:21:0x00a7, B:22:0x00ab, B:24:0x00c4, B:25:0x00c9, B:27:0x00cd, B:28:0x00d2, B:30:0x00ec, B:31:0x00f1, B:35:0x010b, B:37:0x0113, B:39:0x0129, B:38:0x0123), top: B:63:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0113 A[Catch: RemoteException -> 0x012e, all -> 0x0149, TryCatch #1 {RemoteException -> 0x012e, blocks: (B:35:0x010b, B:37:0x0113, B:39:0x0129, B:38:0x0123), top: B:61:0x010b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0123 A[Catch: RemoteException -> 0x012e, all -> 0x0149, TryCatch #1 {RemoteException -> 0x012e, blocks: (B:35:0x010b, B:37:0x0113, B:39:0x0129, B:38:0x0123), top: B:61:0x010b }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0143  */
    /* JADX WARN: Code duplicated, block: B:59:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x0052, please report this as an issue */
    @Override // p000.z83
    /* JADX INFO: renamed from: b */
    public final void mo2232b(Object obj) throws Throwable {
        boolean z;
        wo2 wo2VarM7888D;
        de6 de6VarM8679L0;
        tk1 tk1Var;
        ms3 ms3Var;
        ms3 ms3Var2;
        Bundle bundle;
        Bundle bundleM10332b;
        kz8 kz8Var;
        b79 b79Var;
        hk1 hk1Var;
        m55 m55Var = (m55) obj;
        xp3 xp3Var = (xp3) this.f31637l;
        n65 n65Var = (n65) this.f31636k;
        q85 q85Var = (q85) this.f31638m;
        CopyOnWriteArraySet copyOnWriteArraySet = q85Var.f28502f;
        oa1 oa1Var = q85Var.f28501e;
        o55 o55Var = (o55) this.f31635j;
        copyOnWriteArraySet.remove(o55Var);
        try {
            if (!n65Var.m7434l()) {
                j85 j85Var = (j85) o55Var.f24853e;
                j85Var.getClass();
                IBinder iBinderAsBinder = j85Var.f15893i.asBinder();
                if (m55Var.f20913a) {
                    if (oa1Var.m7892I(o55Var)) {
                        C0863x8.m11952a0("MediaSessionStub", "Controller " + o55Var + " has sent connection request multiple times");
                    }
                    oa1Var.m7911f(iBinderAsBinder, o55Var, m55Var.f20914b, m55Var.f20915c);
                    wo2VarM7888D = oa1Var.m7888D(o55Var);
                    if (wo2VarM7888D == null) {
                        C0863x8.m11952a0("MediaSessionStub", "Ignoring connection request from unknown controller info");
                    } else {
                        n65Var.m7445x();
                        kh6 kh6Var = n65Var.f23357t;
                        de6 de6Var = n65Var.f23356s;
                        n65Var.m7445x();
                        xb6 xb6Var = m55Var.f20915c;
                        de6VarM8679L0 = q85Var.m8679L0(q85Var.m8680M0(de6Var));
                        if (oa1Var.m7892I(o55Var)) {
                            kz8Var = de6VarM8679L0.f6001j;
                            b79Var = de6VarM8679L0.f5990F;
                            oa1Var.m7909a0();
                            hk1Var = (hk1) ((n00) oa1Var.f25077k).get(o55Var);
                            if (hk1Var != null) {
                                hk1Var.f12946h = kz8Var;
                                hk1Var.f12947i = b79Var;
                            }
                        }
                        MediaSession.Token token = ((w55) n65Var.f23345h.f12316o.f5580j).f38237c.f3763j;
                        n65Var.m7445x();
                        PendingIntent pendingIntent = n65Var.f23358u;
                        ms3Var = m55Var.f20916d;
                        if (ms3Var == null) {
                            n65Var.m7445x();
                            ms3Var = n65Var.f23335B;
                        }
                        ms3Var2 = m55Var.f20917e;
                        if (ms3Var2 == null) {
                            n65Var.m7445x();
                            ms3Var2 = n65Var.f23336C;
                        }
                        n65Var.m7445x();
                        fl7 fl7Var = n65Var.f23355r;
                        x58 x58Var = m55Var.f20914b;
                        xb6 xb6VarMo1067g = kh6Var.mo1067g();
                        Bundle bundle2 = new Bundle(n65Var.f23347j.f3776a.f5606g);
                        bundle = m55Var.f20918f;
                        if (bundle == null) {
                            n65Var.m7445x();
                            bundle = n65Var.f23337D;
                        }
                        tk1Var = new tk1(1011001300, 10, q85Var, pendingIntent, ms3Var, ms3Var2, fl7Var, x58Var, xb6Var, xb6VarMo1067g, bundle2, bundle, de6VarM8679L0, token, null);
                        if (!n65Var.m7434l()) {
                            try {
                                int iM11607e = wo2VarM7888D.m11607e();
                                if (xp3Var instanceof a45) {
                                    bundleM10332b = new Bundle();
                                    bundleM10332b.putBinder(tk1.f34184C, new sk1(tk1Var));
                                } else {
                                    bundleM10332b = tk1Var.m10332b(o55Var.f24851c);
                                }
                                xp3Var.mo116o(iM11607e, bundleM10332b);
                                z = true;
                            } catch (RemoteException unused) {
                                z = false;
                            }
                            if (z) {
                                s05.m9514m(xp3Var);
                                return;
                            }
                            try {
                                if (n65Var.f23334A || !n65.m7424m(o55Var)) {
                                    n65Var.f23342e.getClass();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (!z) {
                                    s05.m9514m(xp3Var);
                                }
                                throw th;
                            }
                        }
                    }
                } else if (o55Var.f24852d) {
                    m55Var = new m55(true, x58.f39774b, xb6.f40067b, null, null, null);
                    if (oa1Var.m7892I(o55Var)) {
                        C0863x8.m11952a0("MediaSessionStub", "Controller " + o55Var + " has sent connection request multiple times");
                    }
                    oa1Var.m7911f(iBinderAsBinder, o55Var, m55Var.f20914b, m55Var.f20915c);
                    wo2VarM7888D = oa1Var.m7888D(o55Var);
                    if (wo2VarM7888D == null) {
                        C0863x8.m11952a0("MediaSessionStub", "Ignoring connection request from unknown controller info");
                    } else {
                        n65Var.m7445x();
                        kh6 kh6Var2 = n65Var.f23357t;
                        de6 de6Var2 = n65Var.f23356s;
                        n65Var.m7445x();
                        xb6 xb6Var2 = m55Var.f20915c;
                        de6VarM8679L0 = q85Var.m8679L0(q85Var.m8680M0(de6Var2));
                        if (oa1Var.m7892I(o55Var)) {
                            kz8Var = de6VarM8679L0.f6001j;
                            b79Var = de6VarM8679L0.f5990F;
                            oa1Var.m7909a0();
                            hk1Var = (hk1) ((n00) oa1Var.f25077k).get(o55Var);
                            if (hk1Var != null) {
                                hk1Var.f12946h = kz8Var;
                                hk1Var.f12947i = b79Var;
                            }
                        }
                        MediaSession.Token token2 = ((w55) n65Var.f23345h.f12316o.f5580j).f38237c.f3763j;
                        n65Var.m7445x();
                        PendingIntent pendingIntent2 = n65Var.f23358u;
                        ms3Var = m55Var.f20916d;
                        if (ms3Var == null) {
                            n65Var.m7445x();
                            ms3Var = n65Var.f23335B;
                        }
                        ms3Var2 = m55Var.f20917e;
                        if (ms3Var2 == null) {
                            n65Var.m7445x();
                            ms3Var2 = n65Var.f23336C;
                        }
                        n65Var.m7445x();
                        fl7 fl7Var2 = n65Var.f23355r;
                        x58 x58Var2 = m55Var.f20914b;
                        xb6 xb6VarMo1067g2 = kh6Var2.mo1067g();
                        Bundle bundle3 = new Bundle(n65Var.f23347j.f3776a.f5606g);
                        bundle = m55Var.f20918f;
                        if (bundle == null) {
                            n65Var.m7445x();
                            bundle = n65Var.f23337D;
                        }
                        tk1Var = new tk1(1011001300, 10, q85Var, pendingIntent2, ms3Var, ms3Var2, fl7Var2, x58Var2, xb6Var2, xb6VarMo1067g2, bundle3, bundle, de6VarM8679L0, token2, null);
                        if (!n65Var.m7434l()) {
                            int iM11607e2 = wo2VarM7888D.m11607e();
                            if (xp3Var instanceof a45) {
                                bundleM10332b = new Bundle();
                                bundleM10332b.putBinder(tk1.f34184C, new sk1(tk1Var));
                            } else {
                                bundleM10332b = tk1Var.m10332b(o55Var.f24851c);
                            }
                            xp3Var.mo116o(iM11607e2, bundleM10332b);
                            z = true;
                            if (z) {
                                s05.m9514m(xp3Var);
                                return;
                            } else {
                                if (n65Var.f23334A) {
                                }
                                n65Var.f23342e.getClass();
                                return;
                            }
                        }
                    }
                }
            }
            s05.m9514m(xp3Var);
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ab A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:19:0x0048, B:30:0x00a1, B:32:0x00ab, B:34:0x00b5, B:25:0x0080, B:27:0x008a), top: B:50:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[Catch: all -> 0x0100, TRY_LEAVE, TryCatch #0 {all -> 0x0100, blocks: (B:19:0x0048, B:30:0x00a1, B:32:0x00ab, B:34:0x00b5, B:25:0x0080, B:27:0x008a), top: B:50:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [s58] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11, types: [vf5] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v14, types: [xf5] */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v2, types: [vf5] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [xf5] */
    /* JADX INFO: renamed from: b0 */
    public final Object m9618b0(String str, s06 s06Var, Long l, Long l2, pn1 pn1Var) throws Throwable {
        C0417l7 c0417l7;
        ?? r15;
        s06 s06Var2;
        Long l3;
        Long l4;
        String str2;
        xf5 xf5Var;
        s06 s06Var3;
        Long l5;
        Long l6;
        String str3;
        ?? r3;
        C0565p7 c0565p7;
        int iIndexOf;
        vr7 vr7Var;
        C0565p7 c0565p7M8317a;
        ?? r16;
        C0673s3 c0673s3 = (C0673s3) this.f31636k;
        if (pn1Var instanceof C0417l7) {
            c0417l7 = (C0417l7) pn1Var;
            int i = c0417l7.f19240s;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0417l7.f19240s = i - Integer.MIN_VALUE;
            } else {
                c0417l7 = new C0417l7(this, pn1Var);
            }
        } else {
            c0417l7 = new C0417l7(this, pn1Var);
        }
        Object objM9599G = c0417l7.f19238q;
        ?? r4 = c0417l7.f19240s;
        boolean z = false;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (r4 == 0) {
                yy4.m12769w(objM9599G);
                xf5 xf5Var2 = (xf5) this.f31638m;
                c0417l7.f19233l = str;
                s06Var2 = s06Var;
                c0417l7.f19234m = s06Var2;
                l3 = l;
                c0417l7.f19235n = l3;
                l4 = l2;
                c0417l7.f19236o = l4;
                c0417l7.f19237p = xf5Var2;
                c0417l7.f19240s = 1;
                if (xf5Var2.mo11012f(c0417l7) != ap1Var) {
                    str2 = str;
                    xf5Var = xf5Var2;
                }
                return ap1Var;
            }
            if (r4 != 1) {
                if (r4 != 2) {
                    if (r4 != 3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r15 = c0417l7.f19237p;
                    try {
                        yy4.m12769w(objM9599G);
                        r16 = r15;
                        z = true;
                        r15 = r16;
                        Boolean boolValueOf = Boolean.valueOf(z);
                        r15.mo11013g(null);
                        return boolValueOf;
                    } catch (Throwable th) {
                        th = th;
                        r15.mo11013g(null);
                        throw th;
                    }
                }
                xf5 xf5Var3 = c0417l7.f19237p;
                l6 = c0417l7.f19236o;
                l5 = c0417l7.f19235n;
                s06Var3 = c0417l7.f19234m;
                str3 = c0417l7.f19233l;
                yy4.m12769w(objM9599G);
                r4 = xf5Var3;
                c0565p7 = (C0565p7) objM9599G;
                iIndexOf = c0565p7.f26890a.indexOf(s06Var3);
                r3 = r4;
                if (iIndexOf >= 0) {
                    r3 = r4;
                    if (z14.m12812k(c0673s3.mo240b(), str3)) {
                        ArrayList arrayListM12042V0 = xb1.m12042V0(c0565p7.f26890a);
                        arrayListM12042V0.set(iIndexOf, s06.m9528c(s06Var3, l5, l6, 191));
                        vr7Var = (vr7) this.f31635j;
                        c0565p7M8317a = C0565p7.m8317a(c0565p7, arrayListM12042V0, null, null, null, 14);
                        c0417l7.f19233l = null;
                        c0417l7.f19234m = null;
                        c0417l7.f19235n = null;
                        c0417l7.f19236o = null;
                        c0417l7.f19237p = r4;
                        c0417l7.f19240s = 3;
                        if (vr7Var.m11102b(str3, c0565p7M8317a, c0417l7) != ap1Var) {
                            r16 = r4;
                            z = true;
                            r15 = r16;
                        }
                        return ap1Var;
                    }
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    r15.mo11013g(null);
                    return boolValueOf2;
                }
                r15 = r3;
                Boolean boolValueOf3 = Boolean.valueOf(z);
                r15.mo11013g(null);
                return boolValueOf3;
            }
            xf5 xf5Var4 = c0417l7.f19237p;
            Long l7 = c0417l7.f19236o;
            l3 = c0417l7.f19235n;
            s06 s06Var4 = c0417l7.f19234m;
            str2 = c0417l7.f19233l;
            yy4.m12769w(objM9599G);
            l4 = l7;
            s06Var2 = s06Var4;
            xf5Var = xf5Var4;
            r3 = xf5Var;
            if (z14.m12812k(c0673s3.mo240b(), str2)) {
                c0417l7.f19233l = str2;
                c0417l7.f19234m = s06Var2;
                c0417l7.f19235n = l3;
                c0417l7.f19236o = l4;
                c0417l7.f19237p = xf5Var;
                c0417l7.f19240s = 2;
                objM9599G = m9599G(str2, c0417l7);
                if (objM9599G != ap1Var) {
                    Long l8 = l3;
                    s06Var3 = s06Var2;
                    l5 = l8;
                    l6 = l4;
                    str3 = str2;
                    r4 = xf5Var;
                    c0565p7 = (C0565p7) objM9599G;
                    iIndexOf = c0565p7.f26890a.indexOf(s06Var3);
                    r3 = r4;
                    if (iIndexOf >= 0) {
                        r3 = r4;
                        if (z14.m12812k(c0673s3.mo240b(), str3)) {
                            ArrayList arrayListM12042V1 = xb1.m12042V0(c0565p7.f26890a);
                            arrayListM12042V1.set(iIndexOf, s06.m9528c(s06Var3, l5, l6, 191));
                            vr7Var = (vr7) this.f31635j;
                            c0565p7M8317a = C0565p7.m8317a(c0565p7, arrayListM12042V1, null, null, null, 14);
                            c0417l7.f19233l = null;
                            c0417l7.f19234m = null;
                            c0417l7.f19235n = null;
                            c0417l7.f19236o = null;
                            c0417l7.f19237p = r4;
                            c0417l7.f19240s = 3;
                            if (vr7Var.m11102b(str3, c0565p7M8317a, c0417l7) != ap1Var) {
                                r16 = r4;
                                z = true;
                                r15 = r16;
                            }
                        }
                    }
                    r15 = r3;
                }
                return ap1Var;
            }
            r15 = r3;
            Boolean boolValueOf4 = Boolean.valueOf(z);
            r15.mo11013g(null);
            return boolValueOf4;
        } catch (Throwable th2) {
            th = th2;
            r15 = r4;
        }
    }

    @Override // p000.je8
    /* JADX INFO: renamed from: c */
    public final fb8 mo5681c() {
        return (j22) this.f31638m;
    }

    @Override // p000.je8
    public final void cancel() throws IOException {
        ((Socket) this.f31635j).close();
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: d */
    public final long mo1728d(AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        int iMo5842b = abstractC0476mt.mo5842b();
        long jMax = 0;
        for (int i = 0; i < iMo5842b; i++) {
            jMax = Math.max(jMax, ((InterfaceC0513nt) this.f31635j).get(i).mo1363c(abstractC0476mt.mo4703a(i), abstractC0476mt2.mo4703a(i), abstractC0476mt3.mo4703a(i)));
        }
        return jMax;
    }

    @Override // p000.je8
    /* JADX INFO: renamed from: e */
    public final ze8 mo5682e() {
        return (k22) this.f31637l;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b0 A[Catch: all -> 0x00fb, TryCatch #2 {all -> 0x00fb, blocks: (B:19:0x004b, B:30:0x009c, B:31:0x00aa, B:33:0x00b0, B:35:0x00c1, B:36:0x00c5, B:38:0x00d1, B:40:0x00db), top: B:62:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f4, code lost:
    
        if (r0.m11102b(r7, r1, r3) == r9) goto L42;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9619f(java.lang.String r18, java.util.Set r19, p000.pn1 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s58.m9619f(java.lang.String, java.util.Set, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: g */
    public final void m9620g(j23 j23Var) {
        if (((ArrayList) this.f31635j).contains(j23Var)) {
            b85.m951u(j23Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.f31635j)) {
            ((ArrayList) this.f31635j).add(j23Var);
        }
        j23Var.f15599s = true;
    }

    @Override // p000.hb7
    public final Object get() {
        return new s58((Executor) ((hb7) this.f31635j).get(), (pu7) ((hb7) this.f31636k).get(), (oa1) ((j05) this.f31637l).get(), (pu7) ((hb7) this.f31638m).get(), (byte) 25);
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: h */
    public final AbstractC0476mt mo1729h(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        AbstractC0476mt abstractC0476mtMo5843c = (AbstractC0476mt) this.f31637l;
        if (abstractC0476mtMo5843c == null) {
            abstractC0476mtMo5843c = abstractC0476mt3.mo5843c();
            this.f31637l = abstractC0476mtMo5843c;
        }
        int iMo5842b = abstractC0476mtMo5843c.mo5842b();
        int i = 0;
        while (true) {
            AbstractC0476mt abstractC0476mt4 = (AbstractC0476mt) this.f31637l;
            if (i >= iMo5842b) {
                if (abstractC0476mt4 != null) {
                    return abstractC0476mt4;
                }
                z14.m12800N("velocityVector");
                throw null;
            }
            if (abstractC0476mt4 == null) {
                z14.m12800N("velocityVector");
                throw null;
            }
            long j2 = j;
            abstractC0476mt4.mo4705e(i, ((InterfaceC0513nt) this.f31635j).get(i).mo1362b(j2, abstractC0476mt.mo4703a(i), abstractC0476mt2.mo4703a(i), abstractC0476mt3.mo4703a(i)));
            i++;
            j = j2;
        }
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: j */
    public final void mo2233j(Throwable th) {
        ((q85) this.f31638m).f28502f.remove((o55) this.f31635j);
        s05.m9514m((xp3) this.f31637l);
    }

    /* JADX INFO: renamed from: k */
    public final void m9621k(oj5 oj5Var) {
        if (((LinkedHashSet) this.f31638m).add(oj5Var)) {
            ((pj5) this.f31636k).m8436a(this, oj5Var, -1);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m9622l(nr5 nr5Var, int i) {
        if (i != 1 && i != 0) {
            fr2.m3611j(ov6.m8185m(i, "Unsupported priority value: "));
        } else if (((LinkedHashSet) this.f31638m).add(nr5Var)) {
            ((pj5) this.f31636k).m8436a(this, nr5Var, i);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m9623m(String str, String str2) {
        this.f31638m = ((String) this.f31638m) + (((String) this.f31638m).length() == 0 ? "?" : "&") + str + '=' + str2;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c4 A[Catch: all -> 0x013e, TryCatch #3 {all -> 0x013e, blocks: (B:54:0x010f, B:56:0x0117, B:60:0x0124, B:25:0x005d, B:38:0x00b7, B:40:0x00be, B:48:0x00e3, B:51:0x00ec, B:42:0x00c4, B:43:0x00c8, B:45:0x00ce), top: B:85:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce A[Catch: all -> 0x013e, TryCatch #3 {all -> 0x013e, blocks: (B:54:0x010f, B:56:0x0117, B:60:0x0124, B:25:0x005d, B:38:0x00b7, B:40:0x00be, B:48:0x00e3, B:51:0x00ec, B:42:0x00c4, B:43:0x00c8, B:45:0x00ce), top: B:85:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ec A[Catch: all -> 0x013e, TryCatch #3 {all -> 0x013e, blocks: (B:54:0x010f, B:56:0x0117, B:60:0x0124, B:25:0x005d, B:38:0x00b7, B:40:0x00be, B:48:0x00e3, B:51:0x00ec, B:42:0x00c4, B:43:0x00c8, B:45:0x00ce), top: B:85:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:53:0x010b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0117 A[Catch: all -> 0x013e, TryCatch #3 {all -> 0x013e, blocks: (B:54:0x010f, B:56:0x0117, B:60:0x0124, B:25:0x005d, B:38:0x00b7, B:40:0x00be, B:48:0x00e3, B:51:0x00ec, B:42:0x00c4, B:43:0x00c8, B:45:0x00ce), top: B:85:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0139  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[LOOP:0: B:43:0x00c8->B:89:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: n */
    public final Object m9624n(String str, t06 t06Var, pn1 pn1Var) throws Throwable {
        C0861x6 c0861x6;
        xf5 xf5Var;
        t06 t06Var2;
        String str2;
        xf5 xf5Var2;
        xf5 xf5Var3;
        t06 t06Var3;
        String str3;
        C0565p7 c0565p7;
        List list;
        Iterator it;
        C0565p7 c0565p7M8317a;
        Object objM7107b;
        C0565p7 c0565p8;
        String str4;
        boolean z;
        vr7 vr7Var;
        C0673s3 c0673s3 = (C0673s3) this.f31636k;
        if (pn1Var instanceof C0861x6) {
            c0861x6 = (C0861x6) pn1Var;
            int i = c0861x6.f39789r;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0861x6.f39789r = i - Integer.MIN_VALUE;
            } else {
                c0861x6 = new C0861x6(this, pn1Var);
            }
        } else {
            c0861x6 = new C0861x6(this, pn1Var);
        }
        Object obj = c0861x6.f39787p;
        int i2 = c0861x6.f39789r;
        Object obj2 = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = (xf5) this.f31638m;
                c0861x6.f39783l = str;
                t06Var2 = t06Var;
                c0861x6.f39784m = t06Var2;
                c0861x6.f39785n = xf5Var;
                c0861x6.f39789r = 1;
                if (xf5Var.mo11012f(c0861x6) != obj2) {
                    str2 = str;
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xf5Var2 = c0861x6.f39785n;
                        try {
                            yy4.m12769w(obj);
                            z = true;
                            Boolean boolValueOf = Boolean.valueOf(z);
                            xf5Var2.mo11013g(null);
                            return boolValueOf;
                        } catch (Throwable th) {
                            th = th;
                            xf5Var2.mo11013g(null);
                            throw th;
                        }
                    }
                    C0565p7 c0565p9 = c0861x6.f39786o;
                    xf5 xf5Var4 = c0861x6.f39785n;
                    str4 = c0861x6.f39783l;
                    try {
                        yy4.m12769w(obj);
                        c0565p8 = c0565p9;
                        xf5Var3 = xf5Var4;
                        if (((Boolean) obj).booleanValue() && z14.m12812k(c0673s3.mo240b(), str4)) {
                            vr7Var = (vr7) this.f31635j;
                            c0861x6.f39783l = null;
                            c0861x6.f39784m = null;
                            c0861x6.f39785n = xf5Var3;
                            c0861x6.f39786o = null;
                            c0861x6.f39789r = 4;
                            if (vr7Var.m11102b(str4, c0565p8, c0861x6) != obj2) {
                                xf5Var2 = xf5Var3;
                                z = true;
                                Boolean boolValueOf2 = Boolean.valueOf(z);
                                xf5Var2.mo11013g(null);
                                return boolValueOf2;
                            }
                            return obj2;
                        }
                        xf5Var2 = xf5Var3;
                        z = false;
                        Boolean boolValueOf3 = Boolean.valueOf(z);
                        xf5Var2.mo11013g(null);
                        return boolValueOf3;
                    } catch (Throwable th2) {
                        th = th2;
                        xf5Var2 = xf5Var4;
                        xf5Var2.mo11013g(null);
                        throw th;
                    }
                }
                xf5Var3 = c0861x6.f39785n;
                t06Var3 = c0861x6.f39784m;
                str3 = c0861x6.f39783l;
                try {
                    yy4.m12769w(obj);
                    c0565p7 = (C0565p7) obj;
                    list = c0565p7.f26890a;
                    if (list == null && list.isEmpty()) {
                        if (list.size() >= 2000) {
                            c0565p7M8317a = C0565p7.m8317a(c0565p7, xb1.m12074y0(list, t06Var3), null, null, null, 14);
                            c0861x6.f39783l = str3;
                            c0861x6.f39784m = null;
                            c0861x6.f39785n = xf5Var3;
                            c0861x6.f39786o = c0565p7M8317a;
                            c0861x6.f39789r = 3;
                            objM7107b = AbstractC0454m7.m7107b(c0565p7M8317a, c0861x6);
                            if (objM7107b != obj2) {
                                c0565p8 = c0565p7M8317a;
                                obj = objM7107b;
                                str4 = str3;
                                if (((Boolean) obj).booleanValue()) {
                                    vr7Var = (vr7) this.f31635j;
                                    c0861x6.f39783l = null;
                                    c0861x6.f39784m = null;
                                    c0861x6.f39785n = xf5Var3;
                                    c0861x6.f39786o = null;
                                    c0861x6.f39789r = 4;
                                    if (vr7Var.m11102b(str4, c0565p8, c0861x6) != obj2) {
                                        xf5Var2 = xf5Var3;
                                        z = true;
                                    }
                                }
                            }
                            return obj2;
                        }
                        xf5Var2 = xf5Var3;
                        z = false;
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                if (list.size() >= 2000) {
                                    c0565p7M8317a = C0565p7.m8317a(c0565p7, xb1.m12074y0(list, t06Var3), null, null, null, 14);
                                    c0861x6.f39783l = str3;
                                    c0861x6.f39784m = null;
                                    c0861x6.f39785n = xf5Var3;
                                    c0861x6.f39786o = c0565p7M8317a;
                                    c0861x6.f39789r = 3;
                                    objM7107b = AbstractC0454m7.m7107b(c0565p7M8317a, c0861x6);
                                    if (objM7107b != obj2) {
                                        c0565p8 = c0565p7M8317a;
                                        obj = objM7107b;
                                        str4 = str3;
                                        if (((Boolean) obj).booleanValue()) {
                                            vr7Var = (vr7) this.f31635j;
                                            c0861x6.f39783l = null;
                                            c0861x6.f39784m = null;
                                            c0861x6.f39785n = xf5Var3;
                                            c0861x6.f39786o = null;
                                            c0861x6.f39789r = 4;
                                            if (vr7Var.m11102b(str4, c0565p8, c0861x6) != obj2) {
                                                xf5Var2 = xf5Var3;
                                                z = true;
                                            }
                                        }
                                    }
                                    return obj2;
                                }
                                xf5Var2 = xf5Var3;
                                z = false;
                            } else if (z14.m12812k(((t06) it.next()).mo7032b(), t06Var3.mo7032b())) {
                            }
                            xf5Var2 = xf5Var3;
                            z = false;
                        }
                    }
                    Boolean boolValueOf4 = Boolean.valueOf(z);
                    xf5Var2.mo11013g(null);
                    return boolValueOf4;
                } catch (Throwable th3) {
                    th = th3;
                    xf5Var2 = xf5Var3;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var5 = c0861x6.f39785n;
            t06Var2 = c0861x6.f39784m;
            str2 = c0861x6.f39783l;
            yy4.m12769w(obj);
            xf5Var = xf5Var5;
            if (z14.m12812k(c0673s3.mo240b(), str2) && AbstractC0454m7.m7110e(t06Var2, ((Number) ((w73) this.f31637l).mo240b()).longValue())) {
                c0861x6.f39783l = str2;
                c0861x6.f39784m = t06Var2;
                c0861x6.f39785n = xf5Var;
                c0861x6.f39789r = 2;
                Object objM9599G = m9599G(str2, c0861x6);
                if (objM9599G != obj2) {
                    xf5Var3 = xf5Var;
                    obj = objM9599G;
                    t06Var3 = t06Var2;
                    str3 = str2;
                    c0565p7 = (C0565p7) obj;
                    list = c0565p7.f26890a;
                    if (list == null) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                if (list.size() >= 2000) {
                                    c0565p7M8317a = C0565p7.m8317a(c0565p7, xb1.m12074y0(list, t06Var3), null, null, null, 14);
                                    c0861x6.f39783l = str3;
                                    c0861x6.f39784m = null;
                                    c0861x6.f39785n = xf5Var3;
                                    c0861x6.f39786o = c0565p7M8317a;
                                    c0861x6.f39789r = 3;
                                    objM7107b = AbstractC0454m7.m7107b(c0565p7M8317a, c0861x6);
                                    if (objM7107b != obj2) {
                                        c0565p8 = c0565p7M8317a;
                                        obj = objM7107b;
                                        str4 = str3;
                                        if (((Boolean) obj).booleanValue()) {
                                            vr7Var = (vr7) this.f31635j;
                                            c0861x6.f39783l = null;
                                            c0861x6.f39784m = null;
                                            c0861x6.f39785n = xf5Var3;
                                            c0861x6.f39786o = null;
                                            c0861x6.f39789r = 4;
                                            if (vr7Var.m11102b(str4, c0565p8, c0861x6) != obj2) {
                                                xf5Var2 = xf5Var3;
                                                z = true;
                                                Boolean boolValueOf5 = Boolean.valueOf(z);
                                                xf5Var2.mo11013g(null);
                                                return boolValueOf5;
                                            }
                                        }
                                    }
                                }
                                xf5Var2 = xf5Var3;
                            } else if (z14.m12812k(((t06) it.next()).mo7032b(), t06Var3.mo7032b())) {
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                if (list.size() >= 2000) {
                                    c0565p7M8317a = C0565p7.m8317a(c0565p7, xb1.m12074y0(list, t06Var3), null, null, null, 14);
                                    c0861x6.f39783l = str3;
                                    c0861x6.f39784m = null;
                                    c0861x6.f39785n = xf5Var3;
                                    c0861x6.f39786o = c0565p7M8317a;
                                    c0861x6.f39789r = 3;
                                    objM7107b = AbstractC0454m7.m7107b(c0565p7M8317a, c0861x6);
                                    if (objM7107b != obj2) {
                                        c0565p8 = c0565p7M8317a;
                                        obj = objM7107b;
                                        str4 = str3;
                                        if (((Boolean) obj).booleanValue()) {
                                            vr7Var = (vr7) this.f31635j;
                                            c0861x6.f39783l = null;
                                            c0861x6.f39784m = null;
                                            c0861x6.f39785n = xf5Var3;
                                            c0861x6.f39786o = null;
                                            c0861x6.f39789r = 4;
                                            if (vr7Var.m11102b(str4, c0565p8, c0861x6) != obj2) {
                                                xf5Var2 = xf5Var3;
                                                z = true;
                                                Boolean boolValueOf6 = Boolean.valueOf(z);
                                                xf5Var2.mo11013g(null);
                                                return boolValueOf6;
                                            }
                                        }
                                    }
                                }
                                xf5Var2 = xf5Var3;
                            } else if (z14.m12812k(((t06) it.next()).mo7032b(), t06Var3.mo7032b())) {
                            }
                        }
                    }
                    xf5Var2 = xf5Var3;
                }
                return obj2;
            }
            xf5Var2 = xf5Var;
            z = false;
            Boolean boolValueOf7 = Boolean.valueOf(z);
            xf5Var2.mo11013g(null);
            return boolValueOf7;
        } catch (Throwable th4) {
            th = th4;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0093 A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:14:0x0036, B:50:0x00fc, B:52:0x010d, B:41:0x00c1, B:43:0x00c7, B:45:0x00d1, B:47:0x00d9, B:19:0x0043, B:29:0x0080, B:30:0x008d, B:32:0x0093, B:34:0x009e, B:35:0x00a2, B:37:0x00aa, B:39:0x00ae, B:40:0x00b3), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:14:0x0036, B:50:0x00fc, B:52:0x010d, B:41:0x00c1, B:43:0x00c7, B:45:0x00d1, B:47:0x00d9, B:19:0x0043, B:29:0x0080, B:30:0x008d, B:32:0x0093, B:34:0x009e, B:35:0x00a2, B:37:0x00aa, B:39:0x00ae, B:40:0x00b3), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ae A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:14:0x0036, B:50:0x00fc, B:52:0x010d, B:41:0x00c1, B:43:0x00c7, B:45:0x00d1, B:47:0x00d9, B:19:0x0043, B:29:0x0080, B:30:0x008d, B:32:0x0093, B:34:0x009e, B:35:0x00a2, B:37:0x00aa, B:39:0x00ae, B:40:0x00b3), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b3 A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:14:0x0036, B:50:0x00fc, B:52:0x010d, B:41:0x00c1, B:43:0x00c7, B:45:0x00d1, B:47:0x00d9, B:19:0x0043, B:29:0x0080, B:30:0x008d, B:32:0x0093, B:34:0x009e, B:35:0x00a2, B:37:0x00aa, B:39:0x00ae, B:40:0x00b3), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:14:0x0036, B:50:0x00fc, B:52:0x010d, B:41:0x00c1, B:43:0x00c7, B:45:0x00d1, B:47:0x00d9, B:19:0x0043, B:29:0x0080, B:30:0x008d, B:32:0x0093, B:34:0x009e, B:35:0x00a2, B:37:0x00aa, B:39:0x00ae, B:40:0x00b3), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1 A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:14:0x0036, B:50:0x00fc, B:52:0x010d, B:41:0x00c1, B:43:0x00c7, B:45:0x00d1, B:47:0x00d9, B:19:0x0043, B:29:0x0080, B:30:0x008d, B:32:0x0093, B:34:0x009e, B:35:0x00a2, B:37:0x00aa, B:39:0x00ae, B:40:0x00b3), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f9, code lost:
    
        if (r13 == r7) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [s58] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [vf5] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00f9 -> B:50:0x00fc). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9625o(java.lang.String r12, p000.pn1 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s58.m9625o(java.lang.String, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1 A[Catch: all -> 0x0119, TryCatch #1 {all -> 0x0119, blocks: (B:19:0x004c, B:31:0x0094, B:44:0x00d6, B:34:0x00b1, B:36:0x00b9, B:38:0x00cb, B:40:0x00cf, B:41:0x00d2), top: B:70:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9 A[Catch: all -> 0x0119, TryCatch #1 {all -> 0x0119, blocks: (B:19:0x004c, B:31:0x0094, B:44:0x00d6, B:34:0x00b1, B:36:0x00b9, B:38:0x00cb, B:40:0x00cf, B:41:0x00d2), top: B:70:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:50:0x0103  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: p */
    public final Object m9626p(String str, String str2, pn1 pn1Var) {
        C0008a7 c0008a7;
        xf5 xf5Var;
        String str3;
        String str4;
        xf5 xf5Var2;
        xf5 xf5Var3;
        String str5;
        int size;
        ArrayList arrayListM8318b;
        int size2;
        int i;
        int i2;
        Object obj;
        int i3;
        String str6;
        C0673s3 c0673s3 = (C0673s3) this.f31636k;
        if (pn1Var instanceof C0008a7) {
            c0008a7 = (C0008a7) pn1Var;
            int i4 = c0008a7.f299s;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0008a7.f299s = i4 - Integer.MIN_VALUE;
            } else {
                c0008a7 = new C0008a7(this, pn1Var);
            }
        } else {
            c0008a7 = new C0008a7(this, pn1Var);
        }
        Object objM2782O = c0008a7.f297q;
        int i5 = c0008a7.f299s;
        boolean z = false;
        Object obj2 = ap1.f1423i;
        try {
            if (i5 == 0) {
                yy4.m12769w(objM2782O);
                xf5Var = (xf5) this.f31638m;
                c0008a7.f292l = str;
                str3 = str2;
                c0008a7.f293m = str3;
                c0008a7.f294n = xf5Var;
                c0008a7.f299s = 1;
                if (xf5Var.mo11012f(c0008a7) != obj2) {
                    str4 = str;
                }
                return obj2;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = c0008a7.f296p;
                    i3 = c0008a7.f295o;
                    xf5Var2 = c0008a7.f294n;
                    str6 = c0008a7.f292l;
                    try {
                        yy4.m12769w(objM2782O);
                        int iIntValue = ((Number) objM2782O).intValue();
                        if (z14.m12812k(c0673s3.mo240b(), str6) && i2 < 2 && i3 < 32 && iIntValue <= 786432) {
                            z = true;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z);
                        xf5Var2.mo11013g(null);
                        return boolValueOf;
                    } catch (Throwable th) {
                        th = th;
                        xf5Var2.mo11013g(null);
                        throw th;
                    }
                }
                xf5Var3 = c0008a7.f294n;
                str5 = c0008a7.f293m;
                String str7 = c0008a7.f292l;
                try {
                    yy4.m12769w(objM2782O);
                    str4 = str7;
                    C0565p7 c0565p7 = (C0565p7) objM2782O;
                    size = c0565p7.f26892c.size() + c0565p7.m8318b().size();
                    arrayListM8318b = c0565p7.m8318b();
                    if (arrayListM8318b.isEmpty()) {
                        i2 = 0;
                    } else {
                        size2 = arrayListM8318b.size();
                        i = 0;
                        int i6 = 0;
                        while (i < size2) {
                            obj = arrayListM8318b.get(i);
                            i++;
                            if (!z14.m12812k(((q56) obj).f28385d, str5) && (i6 = i6 + 1) < 0) {
                                zl5.m13017Q();
                                throw null;
                            }
                        }
                        i2 = i6;
                    }
                    f22 f22Var = p92.f26968a;
                    C0048b7 c0048b7 = new C0048b7(c0565p7, null, (byte) 0);
                    c0008a7.f292l = str4;
                    c0008a7.f293m = null;
                    c0008a7.f294n = xf5Var3;
                    c0008a7.f295o = size;
                    c0008a7.f296p = i2;
                    c0008a7.f299s = 3;
                    objM2782O = e65.m2782O(f22Var, c0048b7, c0008a7);
                    if (objM2782O != obj2) {
                        xf5Var2 = xf5Var3;
                        i3 = size;
                        str6 = str4;
                        int iIntValue2 = ((Number) objM2782O).intValue();
                        if (z14.m12812k(c0673s3.mo240b(), str6)) {
                            z = true;
                        }
                        Boolean boolValueOf2 = Boolean.valueOf(z);
                        xf5Var2.mo11013g(null);
                        return boolValueOf2;
                    }
                    return obj2;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2 = xf5Var3;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var4 = c0008a7.f294n;
            str3 = c0008a7.f293m;
            str4 = c0008a7.f292l;
            yy4.m12769w(objM2782O);
            xf5Var = xf5Var4;
            if (z14.m12812k(c0673s3.mo240b(), str4)) {
                c0008a7.f292l = str4;
                c0008a7.f293m = str3;
                c0008a7.f294n = xf5Var;
                c0008a7.f299s = 2;
                Object objM9599G = m9599G(str4, c0008a7);
                if (objM9599G != obj2) {
                    xf5Var3 = xf5Var;
                    objM2782O = objM9599G;
                    str5 = str3;
                    C0565p7 c0565p8 = (C0565p7) objM2782O;
                    size = c0565p8.f26892c.size() + c0565p8.m8318b().size();
                    arrayListM8318b = c0565p8.m8318b();
                    if (arrayListM8318b.isEmpty()) {
                        i2 = 0;
                    } else {
                        size2 = arrayListM8318b.size();
                        i = 0;
                        int i7 = 0;
                        while (i < size2) {
                            obj = arrayListM8318b.get(i);
                            i++;
                            if (!z14.m12812k(((q56) obj).f28385d, str5)) {
                            }
                        }
                        i2 = i7;
                    }
                    f22 f22Var2 = p92.f26968a;
                    C0048b7 c0048b8 = new C0048b7(c0565p8, null, (byte) 0);
                    c0008a7.f292l = str4;
                    c0008a7.f293m = null;
                    c0008a7.f294n = xf5Var3;
                    c0008a7.f295o = size;
                    c0008a7.f296p = i2;
                    c0008a7.f299s = 3;
                    objM2782O = e65.m2782O(f22Var2, c0048b8, c0008a7);
                    if (objM2782O != obj2) {
                        xf5Var2 = xf5Var3;
                        i3 = size;
                        str6 = str4;
                        int iIntValue3 = ((Number) objM2782O).intValue();
                        if (z14.m12812k(c0673s3.mo240b(), str6)) {
                            z = true;
                        }
                    }
                }
                return obj2;
            }
            xf5Var2 = xf5Var;
            Boolean boolValueOf3 = Boolean.valueOf(z);
            xf5Var2.mo11013g(null);
            return boolValueOf3;
        } catch (Throwable th3) {
            th = th3;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae A[Catch: all -> 0x02bc, TRY_LEAVE, TryCatch #6 {all -> 0x02bc, blocks: (B:36:0x009e, B:40:0x00ae), top: B:151:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:77:0x015d A[Catch: all -> 0x02b8, TryCatch #3 {all -> 0x02b8, blocks: (B:75:0x0157, B:77:0x015d, B:79:0x017b, B:81:0x0190, B:83:0x0196, B:94:0x01dc, B:96:0x01e7, B:100:0x01fc, B:102:0x0200, B:104:0x020a, B:112:0x0234, B:114:0x0244, B:116:0x0257, B:117:0x025b, B:108:0x0216, B:110:0x0221, B:45:0x00d3, B:55:0x00fc, B:65:0x0123, B:74:0x014e, B:59:0x0106, B:60:0x010a, B:49:0x00df, B:50:0x00e3, B:43:0x00c2), top: B:145:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x017b A[Catch: all -> 0x02b8, TryCatch #3 {all -> 0x02b8, blocks: (B:75:0x0157, B:77:0x015d, B:79:0x017b, B:81:0x0190, B:83:0x0196, B:94:0x01dc, B:96:0x01e7, B:100:0x01fc, B:102:0x0200, B:104:0x020a, B:112:0x0234, B:114:0x0244, B:116:0x0257, B:117:0x025b, B:108:0x0216, B:110:0x0221, B:45:0x00d3, B:55:0x00fc, B:65:0x0123, B:74:0x014e, B:59:0x0106, B:60:0x010a, B:49:0x00df, B:50:0x00e3, B:43:0x00c2), top: B:145:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0190 A[Catch: all -> 0x02b8, TryCatch #3 {all -> 0x02b8, blocks: (B:75:0x0157, B:77:0x015d, B:79:0x017b, B:81:0x0190, B:83:0x0196, B:94:0x01dc, B:96:0x01e7, B:100:0x01fc, B:102:0x0200, B:104:0x020a, B:112:0x0234, B:114:0x0244, B:116:0x0257, B:117:0x025b, B:108:0x0216, B:110:0x0221, B:45:0x00d3, B:55:0x00fc, B:65:0x0123, B:74:0x014e, B:59:0x0106, B:60:0x010a, B:49:0x00df, B:50:0x00e3, B:43:0x00c2), top: B:145:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:49:0x00df, B:55:0x00fc], limit reached: 171 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r24v0, types: [s58] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39, types: [xf5] */
    /* JADX WARN: Type inference failed for: r2v4, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46, types: [xf5] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [xf5] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [xf5] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x01c2 -> B:141:0x01c5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: q */
    public final java.lang.Object m9627q(p000.q56 r25, p000.pn1 r26) {
        /*
            Method dump skipped, instruction units count: 726
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s58.m9627q(q56, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public final Object m9628s(pn1 pn1Var) throws Throwable {
        C0123d7 c0123d7;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        if (pn1Var instanceof C0123d7) {
            c0123d7 = (C0123d7) pn1Var;
            int i = c0123d7.f5613o;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0123d7.f5613o = i - Integer.MIN_VALUE;
            } else {
                c0123d7 = new C0123d7(this, pn1Var);
            }
        } else {
            c0123d7 = new C0123d7(this, pn1Var);
        }
        Object obj = c0123d7.f5611m;
        int i2 = c0123d7.f5613o;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = (xf5) this.f31638m;
                c0123d7.f5610l = xf5Var;
                c0123d7.f5613o = 1;
                if (xf5Var.mo11012f(c0123d7) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = c0123d7.f5610l;
                try {
                    yy4.m12769w(obj);
                    xf5Var2.mo11013g(null);
                    return dc9Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = c0123d7.f5610l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            vr7 vr7Var = (vr7) this.f31635j;
            c0123d7.f5610l = xf5Var;
            c0123d7.f5613o = 2;
            Object objM2782O = e65.m2782O(vr7Var.f37486a, new C0177ep(vr7Var, null, (byte) 20), c0123d7);
            if (objM2782O != ap1Var) {
                objM2782O = dc9Var;
            }
            if (objM2782O != ap1Var) {
                xf5Var2 = xf5Var;
                xf5Var2.mo11013g(null);
                return dc9Var;
            }
            return ap1Var;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    public final String toString() {
        switch (this.f31634i) {
            case 9:
                String string = ((Socket) this.f31635j).toString();
                string.getClass();
                return string;
            default:
                return super.toString();
        }
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: u */
    public final AbstractC0476mt mo1730u(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        AbstractC0476mt abstractC0476mtMo5843c = (AbstractC0476mt) this.f31636k;
        if (abstractC0476mtMo5843c == null) {
            abstractC0476mtMo5843c = abstractC0476mt.mo5843c();
            this.f31636k = abstractC0476mtMo5843c;
        }
        int iMo5842b = abstractC0476mtMo5843c.mo5842b();
        int i = 0;
        while (true) {
            AbstractC0476mt abstractC0476mt4 = (AbstractC0476mt) this.f31636k;
            if (i >= iMo5842b) {
                if (abstractC0476mt4 != null) {
                    return abstractC0476mt4;
                }
                z14.m12800N("valueVector");
                throw null;
            }
            if (abstractC0476mt4 == null) {
                z14.m12800N("valueVector");
                throw null;
            }
            long j2 = j;
            abstractC0476mt4.mo4705e(i, ((InterfaceC0513nt) this.f31635j).get(i).mo1365e(j2, abstractC0476mt.mo4703a(i), abstractC0476mt2.mo4703a(i), abstractC0476mt3.mo4703a(i)));
            i++;
            j = j2;
        }
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: v */
    public final AbstractC0476mt mo6825v(AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        AbstractC0476mt abstractC0476mtMo5843c = (AbstractC0476mt) this.f31638m;
        if (abstractC0476mtMo5843c == null) {
            abstractC0476mtMo5843c = abstractC0476mt3.mo5843c();
            this.f31638m = abstractC0476mtMo5843c;
        }
        int iMo5842b = abstractC0476mtMo5843c.mo5842b();
        int i = 0;
        while (true) {
            AbstractC0476mt abstractC0476mt4 = (AbstractC0476mt) this.f31638m;
            if (i >= iMo5842b) {
                if (abstractC0476mt4 != null) {
                    return abstractC0476mt4;
                }
                z14.m12800N("endVelocityVector");
                throw null;
            }
            if (abstractC0476mt4 == null) {
                z14.m12800N("endVelocityVector");
                throw null;
            }
            abstractC0476mt4.mo4705e(i, ((InterfaceC0513nt) this.f31635j).get(i).mo1364d(abstractC0476mt.mo4703a(i), abstractC0476mt2.mo4703a(i), abstractC0476mt3.mo4703a(i)));
            i++;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m9629w() {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f31638m;
        UbershaderProvider ubershaderProvider = (UbershaderProvider) this.f31636k;
        Engine engine = (Engine) this.f31635j;
        AssetLoader assetLoader = (AssetLoader) this.f31637l;
        if (assetLoader != null) {
            assetLoader.m1911b();
        }
        if (ubershaderProvider != null) {
            ubershaderProvider.m1927b();
            ubershaderProvider.m1926a();
        }
        for (ox5 ox5Var : linkedHashMap.values()) {
            Texture texture = (Texture) ox5Var.f26456i;
            engine.m1850p((IndirectLight) ox5Var.f26457j);
            engine.m1854t(texture);
        }
        linkedHashMap.clear();
        engine.m1846l();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a0 A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:19:0x0045, B:30:0x008e, B:32:0x00a0, B:34:0x00b1, B:35:0x00b5, B:37:0x00bf, B:39:0x00c9), top: B:56:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d9, code lost:
    
        if (r0.m11102b(r7, r6, r3) == r9) goto L41;
     */
    /* JADX INFO: renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9630x(java.lang.String r18, java.lang.String r19, p000.pn1 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s58.m9630x(java.lang.String, java.lang.String, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: y */
    public final void m9631y(oj5 oj5Var, kj5 kj5Var) {
        pj5 pj5Var = (pj5) this.f31636k;
        if (pj5Var.f27379g == 0) {
            mj5 mj5VarM8438c = pj5Var.m8438c(-1);
            pj5Var.f27378f = mj5VarM8438c;
            pj5Var.f27379g = -1;
            pj5Var.f27380h = oj5Var;
            if (kj5Var != null) {
                if (mj5VarM8438c != null) {
                    mj5VarM8438c.mo7207d(kj5Var);
                }
                pj5Var.f27373a.m7181m(null, new rj5(kj5Var));
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m9632z(ft6 ft6Var, boolean z) {
        tt6 tt6Var = (tt6) this.f31638m;
        List list = ft6Var.f9983a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((nt6) list.get(i)).m7709c()) {
                m9617a0(ft6Var);
                return;
            }
        }
        im5 im5Var = (im5) this.f31635j;
        if (im5Var == null) {
            fr2.m3619r("layoutCoordinates not set");
            return;
        }
        lq4.m6964y(ft6Var, im5Var.mo636P(0L), new eg6(this, tt6Var, (byte) 13), false);
        if (((st6) this.f31636k) == st6.f32852j) {
            if (z) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((nt6) list.get(i2)).m7707a();
                }
            }
            h12 h12Var = ft6Var.f9984b;
            if (h12Var != null) {
                h12Var.f12037j = !tt6Var.f34654k;
            }
        }
    }

    public s58(String str, sh2 sh2Var) {
        this.f31634i = (byte) 11;
        str.getClass();
        sh2Var.getClass();
        String str2 = "echo_" + AbstractC0454m7.m7106a(str) + "_" + sh2Var.f32274d;
        String str3 = sh2Var.f32272b;
        String str4 = str3.length() + ":" + str3 + sh2Var.f32273c;
        this.f31636k = new fv6(str2.concat("_version"));
        this.f31637l = new fv6(str2.concat("_position"));
        this.f31638m = new fv6(ml1.m7224l(str2, "_viewed_", AbstractC0454m7.m7106a(str4)));
        this.f31635j = "2:".concat(str4);
    }

    public s58(zo1 zo1Var, s11 s11Var, qh1 qh1Var, eo1 eo1Var) {
        this.f31634i = (byte) 21;
        this.f31635j = zo1Var;
        this.f31636k = eo1Var;
        this.f31637l = fy5.m3814c(Integer.MAX_VALUE, 6, null);
        this.f31638m = new b0a((byte) 4);
        p34 p34Var = (p34) zo1Var.mo672f().mo89O(ko3.f18367w);
        if (p34Var != null) {
            p34Var.mo878S(new iv7(s11Var, this, qh1Var, (byte) 2));
        }
    }

    public s58(ok9 ok9Var, kk9 kk9Var, kr1 kr1Var) {
        this.f31634i = (byte) 23;
        ok9Var.getClass();
        kk9Var.getClass();
        kr1Var.getClass();
        this.f31635j = ok9Var;
        this.f31636k = kk9Var;
        this.f31637l = kr1Var;
        this.f31638m = new gm7((byte) 5);
    }

    public s58(dc1 dc1Var) {
        this.f31634i = (byte) 2;
        this.f31635j = dc1Var;
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        setNewSetFromMap.getClass();
        this.f31636k = setNewSetFromMap;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f31637l = concurrentHashMap;
        cl8 cl8Var = f31633p;
        qx7 qx7Var = new qx7(cl8Var, "_root_", null, dc1Var, 8);
        this.f31638m = qx7Var;
        setNewSetFromMap.add(cl8Var);
        concurrentHashMap.put("_root_", qx7Var);
    }

    public s58(Socket socket) {
        this.f31634i = (byte) 9;
        this.f31635j = socket;
        this.f31636k = new AtomicInteger();
        this.f31637l = new k22(this);
        this.f31638m = new j22(this);
    }

    public s58(a74 a74Var) {
        this.f31634i = (byte) 19;
        this.f31637l = "";
        this.f31638m = "";
        this.f31636k = a74Var;
        this.f31635j = a74Var.mo24e().mo3220a();
    }

    public s58(tt6 tt6Var) {
        this.f31634i = (byte) 18;
        this.f31638m = tt6Var;
        this.f31636k = st6.f32851i;
    }

    public s58(C0161e9 c0161e9) {
        this.f31634i = (byte) 15;
        this.f31635j = c0161e9;
        this.f31636k = new pj5();
        this.f31637l = new LinkedHashSet();
        this.f31638m = new LinkedHashSet();
    }

    public s58(ArrayList arrayList, ArrayList arrayList2) {
        Object obj;
        this.f31634i = (byte) 1;
        arrayList.getClass();
        this.f31635j = arrayList;
        this.f31636k = new HashMap();
        this.f31637l = new HashMap();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int i = ((rx5) next).f31282b;
                do {
                    Object next2 = it.next();
                    int i2 = ((rx5) next2).f31282b;
                    if (i < i2) {
                        next = next2;
                        i = i2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        this.f31638m = (rx5) obj;
    }

    public /* synthetic */ s58(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f31634i = b;
        this.f31635j = obj;
        this.f31636k = obj2;
        this.f31637l = obj3;
        this.f31638m = obj4;
    }

    public s58(vr7 vr7Var, C0673s3 c0673s3, w73 w73Var) {
        this.f31634i = (byte) 3;
        this.f31635j = vr7Var;
        this.f31636k = c0673s3;
        this.f31637l = w73Var;
        this.f31638m = new xf5();
    }

    public s58(Typeface typeface, ja5 ja5Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.f31634i = (byte) 14;
        this.f31638m = typeface;
        this.f31635j = ja5Var;
        this.f31637l = new la5(1024);
        int iM3227a = ja5Var.m3227a(6);
        if (iM3227a != 0) {
            int i5 = iM3227a + ja5Var.f8663i;
            i = ((ByteBuffer) ja5Var.f8666l).getInt(((ByteBuffer) ja5Var.f8666l).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.f31636k = new char[i << 1];
        int iM3227a2 = ja5Var.m3227a(6);
        if (iM3227a2 != 0) {
            int i6 = iM3227a2 + ja5Var.f8663i;
            i2 = ((ByteBuffer) ja5Var.f8666l).getInt(((ByteBuffer) ja5Var.f8666l).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            y99 y99Var = new y99(this, i7);
            ia5 ia5VarM12554b = y99Var.m12554b();
            int iM3227a3 = ia5VarM12554b.m3227a(4);
            Character.toChars(iM3227a3 != 0 ? ((ByteBuffer) ia5VarM12554b.f8666l).getInt(iM3227a3 + ia5VarM12554b.f8663i) : 0, (char[]) this.f31636k, i7 << 1);
            ia5 ia5VarM12554b2 = y99Var.m12554b();
            int iM3227a4 = ia5VarM12554b2.m3227a(16);
            if (iM3227a4 != 0) {
                int i8 = iM3227a4 + ia5VarM12554b2.f8663i;
                i3 = ((ByteBuffer) ia5VarM12554b2.f8666l).getInt(((ByteBuffer) ia5VarM12554b2.f8666l).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                la5 la5Var = (la5) this.f31637l;
                ia5 ia5VarM12554b3 = y99Var.m12554b();
                int iM3227a5 = ia5VarM12554b3.m3227a(16);
                if (iM3227a5 != 0) {
                    int i9 = iM3227a5 + ia5VarM12554b3.f8663i;
                    i4 = ((ByteBuffer) ia5VarM12554b3.f8666l).getInt(((ByteBuffer) ia5VarM12554b3.f8666l).getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                la5Var.m6674a(y99Var, 0, i4 - 1);
            } else {
                fr2.m3618q("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public s58(byte b) {
        this.f31634i = b;
        switch (b) {
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case 10:
                this.f31638m = new ArrayDeque();
                this.f31636k = new ArrayDeque();
                this.f31637l = new ArrayDeque();
                break;
            case 12:
                this.f31635j = new ArrayList();
                this.f31636k = new HashMap();
                this.f31637l = new HashMap();
                break;
            default:
                this.f31635j = null;
                this.f31636k = null;
                this.f31637l = null;
                this.f31638m = new ArrayDeque();
                break;
        }
    }

    public s58(boolean z) {
        this.f31634i = (byte) 4;
        this.f31638m = new LinkedHashMap();
        int i = tt2.f34646a;
        System.loadLibrary("filament-utils-jni");
        long jNCreateBuilder = Engine.nCreateBuilder();
        new no2((byte) 0, jNCreateBuilder);
        long jNBuilderBuild = Engine.nBuilderBuild(jNCreateBuilder);
        if (jNBuilderBuild != 0) {
            Engine engine = new Engine(jNBuilderBuild);
            this.f31635j = engine;
            try {
                UbershaderProvider ubershaderProvider = new UbershaderProvider(engine);
                this.f31636k = ubershaderProvider;
                this.f31637l = new AssetLoader(engine, ubershaderProvider, up2.f35975a);
                m9607P(z);
                return;
            } catch (Throwable th) {
                m9629w();
                throw th;
            }
        }
        fr2.m3619r("Couldn't create Engine");
        throw null;
    }

    public s58(C0765ul c0765ul) {
        this.f31634i = (byte) 17;
        ArrayList arrayList = new ArrayList();
        this.f31636k = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f31637l = arrayList2;
        arrayList2.add(f31632o);
        this.f31635j = c0765ul;
        arrayList.add(qq8.f29230d);
        arrayList.add(qq8.f29231e);
        arrayList.add(qq8.f29232f);
        arrayList.add(qq8.f29233g);
        arrayList.add(qq8.f29234h);
        arrayList.add(qq8.f29235i);
    }

    public s58(sw1 sw1Var, List list) {
        this.f31634i = (byte) 8;
        this.f31638m = sw1Var;
        this.f31635j = new xf5();
        this.f31636k = C0823w5.m11369d();
        this.f31637l = xb1.m12040T0(list);
    }

    public s58(URL url, ef0 ef0Var, String str, String str2) {
        this.f31634i = (byte) 6;
        this.f31636k = url;
        this.f31637l = ef0Var;
        this.f31638m = str;
        this.f31635j = str2;
    }

    public s58(q85 q85Var, o55 o55Var, n65 n65Var, xp3 xp3Var) {
        this.f31634i = (byte) 13;
        this.f31638m = q85Var;
        this.f31635j = o55Var;
        this.f31636k = n65Var;
        this.f31637l = xp3Var;
    }

    public s58(InterfaceC0513nt interfaceC0513nt) {
        this.f31634i = (byte) 22;
        this.f31635j = interfaceC0513nt;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s58(tw2 tw2Var) {
        this(new ct7(tw2Var, (byte) 24));
        this.f31634i = (byte) 22;
    }
}
