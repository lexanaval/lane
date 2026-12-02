package p000;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.skiy.lane.R;
import java.io.File;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oa1 implements zm3, ld8, je8 {

    /* JADX INFO: renamed from: m */
    public static volatile oa1 f25073m;

    /* JADX INFO: renamed from: n */
    public static final Object f25074n = new Object();

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25075i;

    /* JADX INFO: renamed from: j */
    public Object f25076j;

    /* JADX INFO: renamed from: k */
    public Object f25077k;

    /* JADX INFO: renamed from: l */
    public Object f25078l;

    public oa1(byte b) {
        this.f25075i = b;
        switch (b) {
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                lm7 lm7Var = new lm7();
                lm7Var.f20064a = Float.NaN;
                this.f25076j = lm7Var;
                this.f25077k = new ez1();
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                mg8 mg8VarM51e = a25.m51e(new C0702sw(null, 0L, false));
                this.f25076j = mg8VarM51e;
                this.f25077k = a25.m51e(new C0739tw((Object) null, 0L, 0L, 15));
                this.f25078l = ni0.m7572t(mg8VarM51e);
                break;
            case 9:
                this.f25076j = iz1.m5358e(ka5.m6133c());
                this.f25077k = new xf5();
                this.f25078l = new LinkedHashMap();
                eo7.f8137a.add(this);
                break;
            case 10:
                this.f25076j = new fv4(16);
                long[] jArr = gx7.f11914a;
                this.f25077k = new xe5();
                this.f25078l = new gm7((byte) 6);
                break;
            case 11:
                this.f25076j = new LinkedHashMap();
                this.f25077k = new xf5();
                this.f25078l = a25.m51e(null);
                break;
            case 21:
                this.f25076j = new rg2((byte) 6);
                this.f25077k = new rg2((byte) 6);
                this.f25078l = new rg2((byte) 6);
                break;
            case 25:
                this.f25076j = new xe5();
                break;
            default:
                this.f25078l = new gm7((byte) 6);
                break;
        }
    }

    /* JADX INFO: renamed from: A */
    public static oa1 m7881A(Context context) {
        if (f25073m == null) {
            synchronized (f25074n) {
                if (f25073m == null) {
                    f25073m = new oa1(context);
                }
            }
        }
        return f25073m;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m7882F(bn2 bn2Var, Editable editable, int i, int i2, boolean z) {
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int iMax = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (iMax != 0) {
                                    selectionStart--;
                                    if (selectionStart < 0) {
                                        if (!z2) {
                                            selectionStart = 0;
                                            break loop0;
                                        }
                                    } else {
                                        char cCharAt = editable.charAt(selectionStart);
                                        if (z2) {
                                            if (Character.isHighSurrogate(cCharAt)) {
                                                iMax--;
                                            }
                                        } else if (!Character.isSurrogate(cCharAt)) {
                                            iMax--;
                                        } else if (!Character.isHighSurrogate(cCharAt)) {
                                            z2 = true;
                                        }
                                    }
                                    selectionStart = -1;
                                    break loop0;
                                }
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i2, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z3) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                z99[] z99VarArr = (z99[]) editable.getSpans(selectionStart, iMin, z99.class);
                if (z99VarArr != null && z99VarArr.length > 0) {
                    for (z99 z99Var : z99VarArr) {
                        int spanStart = editable.getSpanStart(z99Var);
                        int spanEnd = editable.getSpanEnd(z99Var);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    bn2Var.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    bn2Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    public static String m7883P(File file) {
        if (file.length() == 36) {
            String strM10404W = tu2.m10404W(file, z81.f43002a);
            try {
                UUID uuidFromString = UUID.fromString(strM10404W);
                if (ul8.m10755S(uuidFromString.toString(), strM10404W, true) && !uuidFromString.equals(new UUID(0L, 0L))) {
                    return uuidFromString.toString();
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static Boolean m7884p(cf7 cf7Var, cp7 cp7Var, String str, zo8 zo8Var) {
        Boolean boolValueOf;
        Long l;
        Long l2;
        Throwable th;
        bf7 bf7VarM1721b = cf7Var.m1721b(str);
        o64 o64Var = cf7Var.f4204b;
        if (bf7VarM1721b == null) {
            return Boolean.FALSE;
        }
        try {
            au2 au2VarMo3974B = o64Var.mo3974B(bf7VarM1721b.m1155f());
            if (au2VarMo3974B == null || (l = (Long) au2VarMo3974B.f1682e) == null) {
                boolValueOf = Boolean.FALSE;
            } else {
                long jLongValue = l.longValue();
                if (jLongValue <= 0 || !((l2 = cp7Var.f4916e) == null || l2.longValue() == jLongValue)) {
                    boolValueOf = Boolean.FALSE;
                } else {
                    String str2 = cp7Var.f4917f;
                    if (str2 == null) {
                        boolValueOf = Boolean.TRUE;
                    } else {
                        nx0 nx0Var = new nx0(o64Var.mo3977K(bf7VarM1721b.m1155f()), (byte) 1);
                        ue7 ue7Var = new ue7(nx0Var);
                        try {
                            s01 s01Var = new s01();
                            while (ue7Var.mo1811L(8192L, s01Var) != -1) {
                                qo1 qo1Var = zo8Var.f27540j;
                                qo1Var.getClass();
                                b04.m782t(qo1Var);
                                s01Var.m9472f();
                            }
                            try {
                                ue7Var.close();
                                th = null;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            try {
                                ue7Var.close();
                            } catch (Throwable th4) {
                                kf2.m6228h(th3, th4);
                            }
                            th = th3;
                        }
                        if (th != null) {
                            throw th;
                        }
                        byte[] bArrDigest = ((MessageDigest) nx0Var.f24509k).digest();
                        bArrDigest.getClass();
                        boolValueOf = Boolean.valueOf(new k41(bArrDigest).mo1487e().equalsIgnoreCase(str2));
                    }
                }
            }
            kf2.m6232l(bf7VarM1721b, null);
            return boolValueOf;
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                kf2.m6232l(bf7VarM1721b, th5);
                throw th6;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX INFO: renamed from: q */
    public static boolean m7885q(Editable editable, KeyEvent keyEvent, boolean z) {
        z99[] z99VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (z99VarArr = (z99[]) editable.getSpans(selectionStart, selectionEnd, z99.class)) != null && z99VarArr.length > 0) {
                for (z99 z99Var : z99VarArr) {
                    int spanStart = editable.getSpanStart(z99Var);
                    int spanEnd = editable.getSpanEnd(z99Var);
                    if (z) {
                        if (spanStart != selectionStart) {
                            if (selectionStart > spanStart || selectionStart >= spanEnd) {
                            }
                        }
                    } else if (spanEnd != selectionStart) {
                        if (selectionStart > spanStart) {
                        }
                    }
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    public final ce4 m7886B() {
        return ((a71) this.f25078l).f300i.f42958b;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010d, code lost:
    
        if (r3.mo11012f(r4) == r11) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7887C(java.lang.Object r17, p000.y73 r18, p000.pn1 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.oa1.m7887C(java.lang.Object, y73, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: D */
    public final wo2 m7888D(o55 o55Var) {
        m7909a0();
        hk1 hk1Var = (hk1) ((n00) this.f25077k).get(o55Var);
        if (hk1Var != null) {
            return hk1Var.f12940b;
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public final long m7889E() {
        return ((a71) this.f25078l).f300i.f42960d;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0274  */
    /* JADX WARN: Code duplicated, block: B:104:0x0291  */
    /* JADX WARN: Code duplicated, block: B:107:0x029f  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:116:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:117:0x02db  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:126:0x0308  */
    /* JADX WARN: Code duplicated, block: B:135:0x0335  */
    /* JADX WARN: Code duplicated, block: B:139:0x034e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0350  */
    /* JADX WARN: Code duplicated, block: B:142:0x037e  */
    /* JADX WARN: Code duplicated, block: B:148:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:153:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:155:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:158:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:161:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:162:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:168:0x0422  */
    /* JADX WARN: Code duplicated, block: B:171:0x0430  */
    /* JADX WARN: Code duplicated, block: B:172:0x0432  */
    /* JADX WARN: Code duplicated, block: B:178:0x045c  */
    /* JADX WARN: Code duplicated, block: B:181:0x046a  */
    /* JADX WARN: Code duplicated, block: B:182:0x046c  */
    /* JADX WARN: Code duplicated, block: B:184:0x0472  */
    /* JADX WARN: Code duplicated, block: B:186:0x048b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0497  */
    /* JADX WARN: Code duplicated, block: B:192:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:195:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:199:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:203:0x04df  */
    /* JADX WARN: Code duplicated, block: B:206:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:209:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:213:0x0509  */
    /* JADX WARN: Code duplicated, block: B:217:0x0535  */
    /* JADX WARN: Code duplicated, block: B:218:0x0538 A[Catch: TimeoutException -> 0x054b, InterruptedException -> 0x0554, ExecutionException -> 0x0564, TryCatch #8 {InterruptedException -> 0x0554, ExecutionException -> 0x0564, TimeoutException -> 0x054b, blocks: (B:215:0x051e, B:219:0x0540, B:218:0x0538), top: B:243:0x051e }] */
    /* JADX WARN: Code duplicated, block: B:227:0x0581  */
    /* JADX WARN: Code duplicated, block: B:235:0x03b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x038e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x051e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0123  */
    /* JADX WARN: Code duplicated, block: B:47:0x0129  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    /* JADX WARN: Code duplicated, block: B:51:0x013c  */
    /* JADX WARN: Code duplicated, block: B:53:0x014e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0156  */
    /* JADX WARN: Code duplicated, block: B:91:0x0232  */
    /* JADX WARN: Code duplicated, block: B:94:0x023f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0241  */
    /* JADX WARN: Instruction removed from duplicated block: B:184:0x0472, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:213:0x0509, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v169 */
    /* JADX WARN: Type inference failed for: r0v170 */
    /* JADX WARN: Type inference failed for: r0v171 */
    /* JADX WARN: Type inference failed for: r0v172 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v91, types: [int] */
    /* JADX INFO: renamed from: G */
    public final boolean m7890G() {
        tq3 tq3Var;
        Bundle bundle;
        int identifier;
        String strM11825i;
        Uri defaultUri;
        String strM11825i2;
        String strM11825i3;
        Uri uri;
        Intent launchIntentForPackage;
        Bundle bundle2;
        PendingIntent activity;
        PendingIntent broadcast;
        String strM11825i4;
        Integer numValueOf;
        String strM11825i5;
        Integer numM11818b;
        Integer numM11818b2;
        Integer numM11818b3;
        Long lM11823g;
        long[] jArrM11826j;
        int[] iArrM11820d;
        boolean zM11817a;
        ?? r0;
        ?? r1;
        Notification notification;
        String strM11825i6;
        Bitmap bitmap;
        IconCompat iconCompat;
        boolean z;
        int i;
        int i2;
        int i3;
        int identifier2;
        String string;
        int i4 = 1;
        if (((x45) this.f25078l).m11817a("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.f25077k;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (runningAppProcessInfo.importance != 100) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        String strM11825i7 = ((x45) this.f25078l).m11825i("gcm.n.image");
        if (TextUtils.isEmpty(strM11825i7)) {
            tq3Var = null;
        } else {
            try {
                tq3Var = new tq3(new URL(strM11825i7));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + strM11825i7);
                tq3Var = null;
            }
        }
        if (tq3Var != null) {
            ExecutorService executorService = (ExecutorService) this.f25076j;
            vq8 vq8Var = new vq8();
            tq3Var.f34532j = executorService.submit(new RunnableC0172ek(tq3Var, vq8Var, (byte) 19));
            tq3Var.f34533k = vq8Var.f37466a;
        }
        FirebaseMessagingService firebaseMessagingService2 = (FirebaseMessagingService) this.f25077k;
        x45 x45Var = (x45) this.f25078l;
        AtomicInteger atomicInteger = se1.f32173a;
        try {
            ApplicationInfo applicationInfo = firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                bundle = Bundle.EMPTY;
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e);
        }
        Bundle bundle3 = bundle;
        String strM11825i8 = x45Var.m11825i("gcm.n.android_channel_id");
        try {
            if (firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 0).targetSdkVersion >= 26) {
                NotificationManager notificationManager = (NotificationManager) firebaseMessagingService2.getSystemService(NotificationManager.class);
                if (TextUtils.isEmpty(strM11825i8)) {
                    strM11825i8 = bundle3.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(strM11825i8)) {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    } else if (notificationManager.getNotificationChannel(strM11825i8) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    strM11825i8 = "fcm_fallback_notification_channel";
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        identifier2 = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                        if (identifier2 == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = firebaseMessagingService2.getString(identifier2);
                        }
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                    }
                } else if (notificationManager.getNotificationChannel(strM11825i8) == null) {
                    Log.w("FirebaseMessaging", "Notification Channel requested (" + strM11825i8 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                    strM11825i8 = bundle3.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(strM11825i8)) {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    } else if (notificationManager.getNotificationChannel(strM11825i8) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    strM11825i8 = "fcm_fallback_notification_channel";
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        identifier2 = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                        if (identifier2 == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = firebaseMessagingService2.getString(identifier2);
                        }
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                    }
                }
            } else {
                strM11825i8 = null;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        AtomicInteger atomicInteger2 = se1.f32173a;
        String packageName = firebaseMessagingService2.getPackageName();
        Resources resources = firebaseMessagingService2.getResources();
        PackageManager packageManager = firebaseMessagingService2.getPackageManager();
        fn5 fn5Var = new fn5(firebaseMessagingService2, strM11825i8);
        String strM11824h = x45Var.m11824h(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strM11824h)) {
            fn5Var.f9645e = fn5.m3587b(strM11824h);
        }
        String strM11824h2 = x45Var.m11824h(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strM11824h2)) {
            fn5Var.f9646f = fn5.m3587b(strM11824h2);
            en5 en5Var = new en5();
            en5Var.f8029j = fn5.m3587b(strM11824h2);
            fn5Var.m3591e(en5Var);
        }
        String strM11825i9 = x45Var.m11825i("gcm.n.icon");
        if (!TextUtils.isEmpty(strM11825i9)) {
            identifier = resources.getIdentifier(strM11825i9, "drawable", packageName);
            if ((identifier == 0 || !se1.m9777a(resources, identifier)) && ((identifier = resources.getIdentifier(strM11825i9, "mipmap", packageName)) == 0 || !se1.m9777a(resources, identifier))) {
                Log.w("FirebaseMessaging", "Icon resource " + strM11825i9 + " not found. Notification will use default icon.");
            } else {
                i4 = 1;
            }
            fn5Var.f9663w.icon = identifier;
            strM11825i = x45Var.m11825i("gcm.n.sound2");
            if (TextUtils.isEmpty(strM11825i)) {
                strM11825i = x45Var.m11825i("gcm.n.sound");
            }
            if (TextUtils.isEmpty(strM11825i)) {
                defaultUri = null;
            } else if (!"default".equals(strM11825i) || resources.getIdentifier(strM11825i, "raw", packageName) == 0) {
                defaultUri = RingtoneManager.getDefaultUri(2);
            } else {
                defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + strM11825i);
            }
            if (defaultUri != null) {
                Notification notification2 = fn5Var.f9663w;
                notification2.sound = defaultUri;
                notification2.audioStreamType = -1;
                notification2.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            strM11825i2 = x45Var.m11825i("gcm.n.click_action");
            if (TextUtils.isEmpty(strM11825i2)) {
                strM11825i3 = x45Var.m11825i("gcm.n.link_android");
                if (TextUtils.isEmpty(strM11825i3)) {
                    strM11825i3 = x45Var.m11825i("gcm.n.link");
                }
                if (TextUtils.isEmpty(strM11825i3)) {
                    uri = null;
                } else {
                    uri = Uri.parse(strM11825i3);
                }
                if (uri != null) {
                    launchIntentForPackage = new Intent("android.intent.action.VIEW");
                    launchIntentForPackage.setPackage(packageName);
                    launchIntentForPackage.setData(uri);
                } else {
                    launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                    if (launchIntentForPackage == null) {
                        Log.w("FirebaseMessaging", "No activity found to launch app");
                    }
                }
            } else {
                launchIntentForPackage = new Intent(strM11825i2);
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setFlags(268435456);
            }
            if (launchIntentForPackage == null) {
                activity = null;
            } else {
                launchIntentForPackage.addFlags(67108864);
                Bundle bundle4 = x45Var.f39710a;
                bundle2 = new Bundle(bundle4);
                for (String str : bundle4.keySet()) {
                    if (!str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                        bundle2.remove(str);
                    }
                }
                launchIntentForPackage.putExtras(bundle2);
                if (x45Var.m11817a("google.c.a.e")) {
                    launchIntentForPackage.putExtra("gcm.n.analytics_data", x45Var.m11827l());
                }
                activity = PendingIntent.getActivity(firebaseMessagingService2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
            }
            fn5Var.f9647g = activity;
            if (x45Var.m11817a("google.c.a.e")) {
                broadcast = PendingIntent.getBroadcast(firebaseMessagingService2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(x45Var.m11827l())), 1140850688);
            } else {
                broadcast = null;
            }
            if (broadcast != null) {
                fn5Var.f9663w.deleteIntent = broadcast;
            }
            strM11825i4 = x45Var.m11825i("gcm.n.color");
            if (TextUtils.isEmpty(strM11825i4)) {
                i3 = bundle3.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i3 != 0) {
                    numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i3));
                } else {
                    numValueOf = null;
                }
            } else {
                try {
                    numValueOf = Integer.valueOf(Color.parseColor(strM11825i4));
                } catch (IllegalArgumentException unused3) {
                    Log.w("FirebaseMessaging", "Color is invalid: " + strM11825i4 + ". Notification will use default color.");
                    i3 = bundle3.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i3 != 0) {
                        try {
                            numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i3));
                        } catch (Resources.NotFoundException unused4) {
                            Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                }
            }
            if (numValueOf != null) {
                fn5Var.f9658r = numValueOf.intValue();
            }
            fn5Var.m3589c(16, !x45Var.m11817a("gcm.n.sticky"));
            fn5Var.f9655o = x45Var.m11817a("gcm.n.local_only");
            strM11825i5 = x45Var.m11825i("gcm.n.ticker");
            if (strM11825i5 != null) {
                fn5Var.f9663w.tickerText = fn5.m3587b(strM11825i5);
            }
            numM11818b = x45Var.m11818b("gcm.n.notification_priority");
            if (numM11818b == null) {
                numM11818b = null;
            } else if (numM11818b.intValue() >= -2 || numM11818b.intValue() > 2) {
                Log.w("FirebaseMessaging", "notificationPriority is invalid " + numM11818b + ". Skipping setting notificationPriority.");
                numM11818b = null;
            }
            if (numM11818b != null) {
                fn5Var.f9650j = numM11818b.intValue();
            }
            numM11818b2 = x45Var.m11818b("gcm.n.visibility");
            if (numM11818b2 == null) {
                numM11818b2 = null;
            } else if (numM11818b2.intValue() >= -1 || numM11818b2.intValue() > i4) {
                Log.w("NotificationParams", "visibility is invalid: " + numM11818b2 + ". Skipping setting visibility.");
                numM11818b2 = null;
            }
            if (numM11818b2 != null) {
                fn5Var.f9659s = numM11818b2.intValue();
            }
            numM11818b3 = x45Var.m11818b("gcm.n.notification_count");
            if (numM11818b3 != null) {
                numM11818b3 = null;
            } else if (numM11818b3.intValue() < 0) {
                Log.w("FirebaseMessaging", "notificationCount is invalid: " + numM11818b3 + ". Skipping setting notificationCount.");
                numM11818b3 = null;
            }
            if (numM11818b3 != null) {
                fn5Var.f9649i = numM11818b3.intValue();
            }
            lM11823g = x45Var.m11823g();
            if (lM11823g != null) {
                fn5Var.f9651k = true;
                fn5Var.f9663w.when = lM11823g.longValue();
            }
            jArrM11826j = x45Var.m11826j();
            if (jArrM11826j != null) {
                fn5Var.f9663w.vibrate = jArrM11826j;
            }
            iArrM11820d = x45Var.m11820d();
            if (iArrM11820d != null) {
                int i5 = iArrM11820d[0];
                i = iArrM11820d[1];
                int i6 = iArrM11820d[2];
                Notification notification3 = fn5Var.f9663w;
                notification3.ledARGB = i5;
                notification3.ledOnMS = i;
                notification3.ledOffMS = i6;
                if (i != 0 || i6 == 0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                notification3.flags = (notification3.flags & (-2)) | i2;
            }
            zM11817a = x45Var.m11817a("gcm.n.default_sound");
            r0 = zM11817a;
            if (x45Var.m11817a("gcm.n.default_vibrate_timings")) {
                r0 = (zM11817a ? 1 : 0) | 2;
            }
            r1 = r0;
            if (x45Var.m11817a("gcm.n.default_light_settings")) {
                r1 = (r0 == true ? 1 : 0) | 4;
            }
            notification = fn5Var.f9663w;
            notification.defaults = r1;
            if ((r1 & 4) != 0) {
                notification.flags |= 1;
            }
            strM11825i6 = x45Var.m11825i("gcm.n.tag");
            if (TextUtils.isEmpty(strM11825i6)) {
                strM11825i6 = "FCM-Notification:" + SystemClock.uptimeMillis();
            }
            String str2 = strM11825i6;
            if (tq3Var != null) {
                try {
                    z3a z3aVar = tq3Var.f34533k;
                    tt4.m10387m(z3aVar);
                    bitmap = (Bitmap) du4.m2551k(z3aVar, 5L);
                    fn5Var.m3590d(bitmap);
                    dn5 dn5Var = new dn5();
                    if (bitmap == null) {
                        iconCompat = null;
                        z = true;
                    } else {
                        z = true;
                        iconCompat = new IconCompat(1);
                        iconCompat.f1310b = bitmap;
                    }
                    dn5Var.f6403j = iconCompat;
                    dn5Var.f6404k = null;
                    dn5Var.f6405l = z;
                    fn5Var.m3591e(dn5Var);
                } catch (InterruptedException unused5) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    tq3Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused6) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    tq3Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.f25077k).getSystemService("notification")).notify(str2, 0, fn5Var.m3588a());
            return true;
        }
        int i7 = bundle3.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i7 == 0 || !se1.m9777a(resources, i7)) {
            try {
                i7 = packageManager.getApplicationInfo(packageName, 0).icon;
            } catch (PackageManager.NameNotFoundException e3) {
                Log.w("FirebaseMessaging", "Couldn't get own application info: " + e3);
            }
        }
        identifier = (i7 == 0 || !se1.m9777a(resources, i7)) ? 17301651 : i7;
        fn5Var.f9663w.icon = identifier;
        strM11825i = x45Var.m11825i("gcm.n.sound2");
        if (TextUtils.isEmpty(strM11825i)) {
            strM11825i = x45Var.m11825i("gcm.n.sound");
        }
        if (TextUtils.isEmpty(strM11825i)) {
            defaultUri = null;
        } else if ("default".equals(strM11825i)) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            defaultUri = RingtoneManager.getDefaultUri(2);
        }
        if (defaultUri != null) {
            Notification notification4 = fn5Var.f9663w;
            notification4.sound = defaultUri;
            notification4.audioStreamType = -1;
            notification4.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
        }
        strM11825i2 = x45Var.m11825i("gcm.n.click_action");
        if (TextUtils.isEmpty(strM11825i2)) {
            launchIntentForPackage = new Intent(strM11825i2);
            launchIntentForPackage.setPackage(packageName);
            launchIntentForPackage.setFlags(268435456);
        } else {
            strM11825i3 = x45Var.m11825i("gcm.n.link_android");
            if (TextUtils.isEmpty(strM11825i3)) {
                strM11825i3 = x45Var.m11825i("gcm.n.link");
            }
            if (TextUtils.isEmpty(strM11825i3)) {
                uri = Uri.parse(strM11825i3);
            } else {
                uri = null;
            }
            if (uri != null) {
                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setData(uri);
            } else {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                if (launchIntentForPackage == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
            }
        }
        if (launchIntentForPackage == null) {
            activity = null;
        } else {
            launchIntentForPackage.addFlags(67108864);
            Bundle bundle5 = x45Var.f39710a;
            bundle2 = new Bundle(bundle5);
            while (r14.hasNext()) {
                if (!str.startsWith("google.c.")) {
                }
                bundle2.remove(str);
            }
            launchIntentForPackage.putExtras(bundle2);
            if (x45Var.m11817a("google.c.a.e")) {
                launchIntentForPackage.putExtra("gcm.n.analytics_data", x45Var.m11827l());
            }
            activity = PendingIntent.getActivity(firebaseMessagingService2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
        }
        fn5Var.f9647g = activity;
        if (x45Var.m11817a("google.c.a.e")) {
            broadcast = null;
        } else {
            broadcast = PendingIntent.getBroadcast(firebaseMessagingService2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(x45Var.m11827l())), 1140850688);
        }
        if (broadcast != null) {
            fn5Var.f9663w.deleteIntent = broadcast;
        }
        strM11825i4 = x45Var.m11825i("gcm.n.color");
        if (TextUtils.isEmpty(strM11825i4)) {
            numValueOf = Integer.valueOf(Color.parseColor(strM11825i4));
        } else {
            i3 = bundle3.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i3 != 0) {
                numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i3));
            } else {
                numValueOf = null;
            }
        }
        if (numValueOf != null) {
            fn5Var.f9658r = numValueOf.intValue();
        }
        fn5Var.m3589c(16, !x45Var.m11817a("gcm.n.sticky"));
        fn5Var.f9655o = x45Var.m11817a("gcm.n.local_only");
        strM11825i5 = x45Var.m11825i("gcm.n.ticker");
        if (strM11825i5 != null) {
            fn5Var.f9663w.tickerText = fn5.m3587b(strM11825i5);
        }
        numM11818b = x45Var.m11818b("gcm.n.notification_priority");
        if (numM11818b == null) {
            if (numM11818b.intValue() >= -2) {
            }
            Log.w("FirebaseMessaging", "notificationPriority is invalid " + numM11818b + ". Skipping setting notificationPriority.");
            numM11818b = null;
        } else {
            numM11818b = null;
        }
        if (numM11818b != null) {
            fn5Var.f9650j = numM11818b.intValue();
        }
        numM11818b2 = x45Var.m11818b("gcm.n.visibility");
        if (numM11818b2 == null) {
            if (numM11818b2.intValue() >= -1) {
            }
            Log.w("NotificationParams", "visibility is invalid: " + numM11818b2 + ". Skipping setting visibility.");
            numM11818b2 = null;
        } else {
            numM11818b2 = null;
        }
        if (numM11818b2 != null) {
            fn5Var.f9659s = numM11818b2.intValue();
        }
        numM11818b3 = x45Var.m11818b("gcm.n.notification_count");
        if (numM11818b3 != null) {
            numM11818b3 = null;
        } else if (numM11818b3.intValue() < 0) {
            Log.w("FirebaseMessaging", "notificationCount is invalid: " + numM11818b3 + ". Skipping setting notificationCount.");
            numM11818b3 = null;
        }
        if (numM11818b3 != null) {
            fn5Var.f9649i = numM11818b3.intValue();
        }
        lM11823g = x45Var.m11823g();
        if (lM11823g != null) {
            fn5Var.f9651k = true;
            fn5Var.f9663w.when = lM11823g.longValue();
        }
        jArrM11826j = x45Var.m11826j();
        if (jArrM11826j != null) {
            fn5Var.f9663w.vibrate = jArrM11826j;
        }
        iArrM11820d = x45Var.m11820d();
        if (iArrM11820d != null) {
            int i8 = iArrM11820d[0];
            i = iArrM11820d[1];
            int i9 = iArrM11820d[2];
            Notification notification5 = fn5Var.f9663w;
            notification5.ledARGB = i8;
            notification5.ledOnMS = i;
            notification5.ledOffMS = i9;
            if (i != 0) {
                i2 = 0;
            } else {
                i2 = 0;
            }
            notification5.flags = (notification5.flags & (-2)) | i2;
        }
        zM11817a = x45Var.m11817a("gcm.n.default_sound");
        r0 = zM11817a;
        if (x45Var.m11817a("gcm.n.default_vibrate_timings")) {
            r0 = (zM11817a ? 1 : 0) | 2;
        }
        r1 = r0;
        if (x45Var.m11817a("gcm.n.default_light_settings")) {
            r1 = (r0 == true ? 1 : 0) | 4;
        }
        notification = fn5Var.f9663w;
        notification.defaults = r1;
        if ((r1 & 4) != 0) {
            notification.flags |= 1;
        }
        strM11825i6 = x45Var.m11825i("gcm.n.tag");
        if (TextUtils.isEmpty(strM11825i6)) {
            strM11825i6 = "FCM-Notification:" + SystemClock.uptimeMillis();
        }
        String str3 = strM11825i6;
        if (tq3Var != null) {
            z3a z3aVar2 = tq3Var.f34533k;
            tt4.m10387m(z3aVar2);
            bitmap = (Bitmap) du4.m2551k(z3aVar2, 5L);
            fn5Var.m3590d(bitmap);
            dn5 dn5Var2 = new dn5();
            if (bitmap == null) {
                iconCompat = null;
                z = true;
            } else {
                z = true;
                iconCompat = new IconCompat(1);
                iconCompat.f1310b = bitmap;
            }
            dn5Var2.f6403j = iconCompat;
            dn5Var2.f6404k = null;
            dn5Var2.f6405l = z;
            fn5Var.m3591e(dn5Var2);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) ((FirebaseMessagingService) this.f25077k).getSystemService("notification")).notify(str3, 0, fn5Var.m3588a());
        return true;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m7891H(CharSequence charSequence, int i, int i2, y99 y99Var) {
        if ((y99Var.f41574c & 3) == 0) {
            p02 p02Var = (p02) this.f25078l;
            ia5 ia5VarM12554b = y99Var.m12554b();
            int iM3227a = ia5VarM12554b.m3227a(8);
            if (iM3227a != 0) {
                ((ByteBuffer) ia5VarM12554b.f8666l).getShort(iM3227a + ia5VarM12554b.f8663i);
            }
            p02Var.getClass();
            ThreadLocal threadLocal = p02.f26548b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zHasGlyph = p02Var.f26549a.hasGlyph(sb.toString());
            int i3 = y99Var.f41574c & 4;
            y99Var.f41574c = zHasGlyph ? i3 | 2 : i3 | 1;
        }
        return (y99Var.f41574c & 3) == 2;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m7892I(o55 o55Var) {
        m7909a0();
        return ((n00) this.f25077k).get(o55Var) != null;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m7893J() {
        return !(((ue8) ((rg2) this.f25076j).f30433j).isEmpty() && ((ue8) ((rg2) this.f25078l).f30433j).isEmpty() && ((ue8) ((rg2) this.f25077k).f30433j).isEmpty());
    }

    /* JADX INFO: renamed from: K */
    public final boolean m7894K(o55 o55Var, int i) {
        m7909a0();
        hk1 hk1Var = (hk1) ((n00) this.f25077k).get(o55Var);
        n65 n65Var = (n65) ((WeakReference) this.f25078l).get();
        if (hk1Var == null || !hk1Var.f12943e.m12077a(i) || n65Var == null) {
            return false;
        }
        n65Var.m7445x();
        return n65Var.f23357t.mo1067g().m12077a(i);
    }

    /* JADX INFO: renamed from: L */
    public final boolean m7895L(o55 o55Var, w58 w58Var) {
        m7909a0();
        hk1 hk1Var = (hk1) ((n00) this.f25077k).get(o55Var);
        if (hk1Var == null) {
            return false;
        }
        ps3 ps3Var = hk1Var.f12942d.f39776a;
        w58Var.getClass();
        return ps3Var.contains(w58Var) || kd1.m6180l(w58Var.f38262b);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX INFO: renamed from: M */
    public final void m7896M(hc4 hc4Var, boolean z) {
        hc4 hc4Var2;
        hc4 hc4Var3;
        ic4 ic4Var;
        long jLongValue = ((Number) ((dc4) this.f25076j).mo240b()).longValue();
        mg8 mg8Var = (mg8) this.f25077k;
        while (true) {
            Object value = mg8Var.getValue();
            ic4 ic4Var2 = (ic4) value;
            if (z) {
                jc4 jc4Var = ic4Var2.f14282a;
                if (!z14.m12812k(jc4Var != null ? jc4Var.f16007a : null, hc4Var)) {
                    if (z14.m12812k(ic4Var2.f14284c, hc4Var)) {
                        long j = jLongValue - ic4Var2.f14285d;
                        if (0 > j || j >= 2001) {
                        }
                    }
                    hc4Var2 = hc4Var;
                    hc4Var3 = null;
                    jc4 jc4Var2 = new jc4(hc4Var2, null);
                    if (z) {
                        hc4Var3 = hc4Var2;
                    }
                    long j2 = jLongValue;
                    jLongValue = j2;
                    ic4Var = new ic4(jc4Var2, true, hc4Var3, j2);
                }
                hc4 hc4Var4 = hc4Var;
                ic4Var = ic4.m4966a(ic4Var2, null, hc4Var4, jLongValue, 3);
                hc4Var2 = hc4Var4;
            } else {
                hc4Var2 = hc4Var;
                hc4Var3 = null;
                jc4 jc4Var3 = new jc4(hc4Var2, null);
                if (z) {
                    hc4Var3 = hc4Var2;
                }
                long j3 = jLongValue;
                jLongValue = j3;
                ic4Var = new ic4(jc4Var3, true, hc4Var3, j3);
            }
            if (mg8Var.m7179k(value, ic4Var)) {
                return;
            } else {
                hc4Var = hc4Var2;
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final Object m7897N(CharSequence charSequence, int i, int i2, int i3, boolean z, fn2 fn2Var) {
        int i4;
        char c;
        in2 in2Var = new in2((la5) ((s58) this.f25077k).f31637l);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zMo2252e = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (true) {
                if (iCharCount < i2 && i5 < i3 && zMo2252e) {
                    la5 la5Var = (la5) in2Var.f14889c.f19459a.get(iCodePointAt);
                    if (in2Var.f14887a == 2) {
                        if (la5Var != null) {
                            in2Var.f14889c = la5Var;
                            in2Var.f14892f++;
                        } else {
                            if (iCodePointAt == 65038) {
                                in2Var.m5221a();
                            } else if (iCodePointAt != 65039) {
                                la5 la5Var2 = in2Var.f14889c;
                                if (la5Var2.f19460b != null) {
                                    if (in2Var.f14892f != 1) {
                                        in2Var.f14890d = la5Var2;
                                        in2Var.m5221a();
                                    } else if (in2Var.m5222b()) {
                                        in2Var.f14890d = in2Var.f14889c;
                                        in2Var.m5221a();
                                    } else {
                                        in2Var.m5221a();
                                    }
                                    c = 3;
                                } else {
                                    in2Var.m5221a();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (la5Var == null) {
                        in2Var.m5221a();
                        c = 1;
                    } else {
                        in2Var.f14887a = (byte) 2;
                        in2Var.f14889c = la5Var;
                        in2Var.f14892f = 1;
                        c = 2;
                    }
                    in2Var.f14891e = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                        if (iCharCount >= i2) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z && m7891H(charSequence, i4, iCharCount, in2Var.f14890d.f19460b)) {
                            break;
                        }
                        zMo2252e = fn2Var.mo2252e(charSequence, i4, iCharCount, in2Var.f14890d.f19460b);
                        i5++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (in2Var.f14887a == 2 && in2Var.f14889c.f19460b != null && ((in2Var.f14892f > 1 || in2Var.m5222b()) && i5 < i3 && zMo2252e && (z || !m7891H(charSequence, i4, iCharCount, in2Var.f14889c.f19460b)))) {
            fn2Var.mo2252e(charSequence, i4, iCharCount, in2Var.f14889c.f19460b);
        }
        return fn2Var.mo2250c();
    }

    /* JADX INFO: renamed from: O */
    public final void m7898O(C0739tw c0739tw) {
        Object value;
        C0702sw c0702sw;
        mg8 mg8Var = (mg8) this.f25076j;
        do {
            value = mg8Var.getValue();
            c0702sw = (C0702sw) value;
            long j = c0702sw.f32950b;
            long j2 = c0739tw.f34753d;
            if (j < j2) {
                C0665rw c0665rw = c0739tw.f34751b;
                Boolean bool = c0665rw != null ? c0665rw.f31227a : null;
                boolean z = false;
                if (c0665rw != null && c0665rw.f31229c) {
                    z = true;
                }
                c0702sw = new C0702sw(bool, j2, z);
            }
        } while (!mg8Var.m7179k(value, c0702sw));
    }

    /* JADX INFO: renamed from: Q */
    public final void m7899Q(o55 o55Var) {
        m7909a0();
        hk1 hk1Var = (hk1) ((n00) this.f25077k).remove(o55Var);
        if (hk1Var != null) {
            ((n00) this.f25076j).remove(hk1Var.f12939a);
            hk1Var.f12940b.m11608f();
            n65 n65Var = (n65) ((WeakReference) this.f25078l).get();
            if (n65Var == null || n65Var.m7434l()) {
                return;
            }
            fh9.m3531f(n65Var.f23349l, new ek1(n65Var, o55Var, (byte) 0));
        }
    }

    /* JADX INFO: renamed from: R */
    public final zz3 m7900R(p91 p91Var, rd7 rd7Var, rd7 rd7Var2) {
        String value;
        p91Var.getClass();
        rd7Var2.getClass();
        StringBuilder sb = new StringBuilder(q64.m8660a(p91Var));
        sb.append(':');
        if (rd7Var == null || (value = rd7Var.getValue()) == null) {
            value = "";
        }
        sb.append(value);
        sb.append(':');
        sb.append(rd7Var2);
        return (zz3) ((ConcurrentHashMap) this.f25077k).get(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: S */
    public final Object m7901S(C0206fh c0206fh, C0356jl c0356jl, boolean z, y73 y73Var, pn1 pn1Var) {
        s80 s80Var;
        r80 r80Var;
        if (pn1Var instanceof s80) {
            s80Var = (s80) pn1Var;
            int i = s80Var.f31771p;
            if ((i & Integer.MIN_VALUE) != 0) {
                s80Var.f31771p = i - Integer.MIN_VALUE;
            } else {
                s80Var = new s80(this, pn1Var);
            }
        } else {
            s80Var = new s80(this, pn1Var);
        }
        Object obj = s80Var.f31769n;
        Object obj2 = ap1.f1423i;
        int i2 = s80Var.f31771p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            c0356jl.getClass();
            r80 r80Var2 = new r80(c0206fh);
            synchronized (((gm7) this.f25078l)) {
                q80 q80Var = (q80) ((fv4) this.f25076j).m3681c(r80Var2);
                if (q80Var == null) {
                    q80Var = (q80) ((xe5) this.f25077k).m12116g(r80Var2);
                }
                if (q80Var != null) {
                    return q80Var.f28493a;
                }
                s80Var.f31768m = r80Var2;
                s80Var.f31767l = z;
                s80Var.f31771p = 1;
                Object objMo37c = y73Var.mo37c(s80Var);
                if (objMo37c == obj2) {
                    return obj2;
                }
                obj = objMo37c;
                r80Var = r80Var2;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = s80Var.f31767l;
            r80Var = s80Var.f31768m;
            yy4.m12769w(obj);
        }
        synchronized (((gm7) this.f25078l)) {
            try {
                if (obj == null) {
                    ((xe5) this.f25077k).m12122m(r80Var, new q80(null));
                } else if (z) {
                    ((xe5) this.f25077k).m12122m(r80Var, new q80(obj));
                } else {
                    ((fv4) this.f25076j).m3682d(r80Var, new q80(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: T */
    public final void m7902T(fg0 fg0Var, int i, boolean z) {
        boolean z2;
        pu7 pu7Var = (pu7) this.f25077k;
        Context context = (Context) this.f25076j;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = fg0Var.f9339a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        u37 u37Var = fg0Var.f9341c;
        adler32.update(byteBufferAllocate.putInt(v37.m10943a(u37Var)).array());
        byte[] bArr = fg0Var.f9340b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i2 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i2 < i) {
                        break;
                    }
                    tt4.m10391q("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", fg0Var);
                    return;
                }
            }
        }
        Cursor cursorRawQuery = pu7Var.m8504f().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(v37.m10943a(u37Var))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            boolean z3 = z && ((Boolean) pu7Var.m8505i(new mu7(pu7Var, fg0Var, (byte) 0))).booleanValue();
            bg0 bg0Var = (bg0) this.f25078l;
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            u37 u37Var2 = fg0Var.f9341c;
            builder.setMinimumLatency(bg0Var.m1161a(u37Var2, jLongValue, i, z3));
            Set set = ((cg0) bg0Var.f2593b.get(u37Var2)).f4214c;
            if (set.contains(kx7.f18797i)) {
                builder.setRequiredNetworkType(2);
                z2 = true;
            } else {
                z2 = true;
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(kx7.f18799k)) {
                builder.setRequiresCharging(z2);
            }
            if (set.contains(kx7.f18798j)) {
                builder.setRequiresDeviceIdle(z2);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", v37.m10943a(u37Var));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {fg0Var, Integer.valueOf(value), Long.valueOf(((bg0) this.f25078l).m1161a(fg0Var.f9341c, jLongValue, i, z3)), lValueOf, Integer.valueOf(i)};
            if (Log.isLoggable("TRuntime.JobInfoScheduler", 3)) {
                Log.d("TRuntime.JobInfoScheduler", String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m7903U(String str) {
        if (str != null) {
            this.f25076j = str;
        } else {
            fr2.m3614m("Null backendName");
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m7904V(x61 x61Var) {
        ((a71) this.f25078l).f300i.f42959c = x61Var;
    }

    /* JADX INFO: renamed from: W */
    public final void m7905W(e42 e42Var) {
        ((a71) this.f25078l).f300i.f42957a = e42Var;
    }

    /* JADX INFO: renamed from: X */
    public final void m7906X(ce4 ce4Var) {
        ((a71) this.f25078l).f300i.f42958b = ce4Var;
    }

    /* JADX INFO: renamed from: Y */
    public final void m7907Y(long j) {
        ((a71) this.f25078l).f300i.f42960d = j;
    }

    /* JADX INFO: renamed from: Z */
    public final void m7908Z() {
        synchronized (this) {
            ((AtomicInteger) this.f25076j).decrementAndGet();
            if (((AtomicInteger) this.f25076j).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    @Override // p000.ld8
    /* JADX INFO: renamed from: a */
    public final float mo2248a(float f, float f2) {
        return 0.0f;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m7909a0() {
        n65 n65Var = (n65) ((WeakReference) this.f25078l).get();
        if (n65Var != null) {
            du4.m2560t(Looper.myLooper() == n65Var.f23349l.getLooper());
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    @Override // p000.ld8
    /* JADX INFO: renamed from: b */
    public final float mo2249b(float f) {
        Object objM4809b;
        C0723tg c0723tg = (C0723tg) this.f25076j;
        float fM10301e = c0723tg.m10301e();
        i02 i02VarM10299c = c0723tg.m10299c();
        y73 y73Var = (y73) this.f25077k;
        C0083c6 c0083c6 = (C0083c6) this.f25078l;
        if (Float.isNaN(fM10301e)) {
            fr2.m3618q("The offset provided to computeTarget must not be NaN.");
            return 0.0f;
        }
        boolean z = Math.abs(f) > 0.0f;
        boolean z2 = z && f > 0.0f;
        if (!z) {
            objM4809b = i02VarM10299c.m4808a(fM10301e);
            objM4809b.getClass();
        } else if (Math.abs(f) >= Math.abs(((Number) c0083c6.mo240b()).floatValue())) {
            objM4809b = i02VarM10299c.m4809b(fM10301e, z2);
            objM4809b.getClass();
        } else {
            objM4809b = i02VarM10299c.m4809b(fM10301e, false);
            objM4809b.getClass();
            float fM4813f = i02VarM10299c.m4813f(objM4809b);
            Object objM4809b2 = i02VarM10299c.m4809b(fM10301e, true);
            objM4809b2.getClass();
            float fM4813f2 = i02VarM10299c.m4813f(objM4809b2);
            float fAbs = Math.abs(((Number) y73Var.mo37c(Float.valueOf(Math.abs(fM4813f - fM4813f2)))).floatValue());
            if (!z2) {
                fM4813f = fM4813f2;
            }
            boolean z3 = Math.abs(fM4813f - fM10301e) >= fAbs;
            if (z3) {
                if (z2) {
                    objM4809b = objM4809b2;
                }
            } else {
                if (z3) {
                    fr2.m3615n();
                    return 0.0f;
                }
                if (!z2) {
                    objM4809b = objM4809b2;
                }
            }
        }
        if (!((Boolean) c0723tg.f33903a.mo37c(objM4809b)).booleanValue()) {
            objM4809b = c0723tg.f33906d.getValue();
        }
        return c0723tg.m10299c().m4813f(objM4809b) - fM10301e;
    }

    @Override // p000.je8
    /* JADX INFO: renamed from: c */
    public final fb8 mo5681c() {
        switch (this.f25075i) {
            case 13:
                return (te7) this.f25078l;
            default:
                return (or2) this.f25076j;
        }
    }

    @Override // p000.je8
    public final void cancel() {
        switch (this.f25075i) {
            case 13:
                ((je8) this.f25076j).cancel();
                break;
            default:
                ((qr2) this.f25078l).f29254c.cancel();
                break;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7910d(te4 te4Var, m24 m24Var) {
        rg2 rg2Var = (rg2) this.f25076j;
        rg2 rg2Var2 = (rg2) this.f25077k;
        rg2 rg2Var3 = (rg2) this.f25078l;
        int iOrdinal = m24Var.ordinal();
        if (iOrdinal == 0) {
            rg2Var.m9270d(te4Var);
            rg2Var3.m9270d(te4Var);
            return;
        }
        if (iOrdinal == 1) {
            rg2Var2.m9270d(te4Var);
            rg2Var3.m9270d(te4Var);
            return;
        }
        if (iOrdinal == 2) {
            if (te4Var.f33847p != null) {
                rg2Var3.m9270d(te4Var);
                return;
            } else {
                rg2Var.m9270d(te4Var);
                return;
            }
        }
        if (iOrdinal != 3) {
            fr2.m3615n();
        } else if (te4Var.f33847p != null) {
            rg2Var3.m9270d(te4Var);
        } else {
            rg2Var2.m9270d(te4Var);
        }
    }

    @Override // p000.je8
    /* JADX INFO: renamed from: e */
    public final ze8 mo5682e() {
        switch (this.f25075i) {
            case 13:
                return (ue7) this.f25077k;
            default:
                return (pr2) this.f25077k;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7911f(Object obj, o55 o55Var, x58 x58Var, xb6 xb6Var) {
        n00 n00Var = (n00) this.f25077k;
        m7909a0();
        o55 o55VarM7925x = m7925x(obj);
        if (o55VarM7925x != null) {
            hk1 hk1Var = (hk1) n00Var.get(o55VarM7925x);
            hk1Var.getClass();
            hk1Var.f12942d = x58Var;
            hk1Var.f12943e = xb6Var;
            return;
        }
        ((n00) this.f25076j).put(obj, o55Var);
        kz8 kz8VarM6313d1 = kz8.f18868a;
        b79 b79VarMo1060c0 = b79.f2227b;
        n65 n65Var = (n65) ((WeakReference) this.f25078l).get();
        if (n65Var != null) {
            n65Var.m7445x();
            kh6 kh6Var = n65Var.f23357t;
            kz8VarM6313d1 = kh6Var.m6313d1();
            if (kh6Var.mo1079m0(30)) {
                b79VarMo1060c0 = kh6Var.mo1060c0();
            }
        }
        n00Var.put(o55Var, new hk1(obj, new wo2(), x58Var, xb6Var, kz8VarM6313d1, b79VarMo1060c0));
    }

    /* JADX INFO: renamed from: g */
    public final void m7912g(o55 o55Var, int i, gk1 gk1Var) {
        m7909a0();
        hk1 hk1Var = (hk1) ((n00) this.f25077k).get(o55Var);
        if (hk1Var != null) {
            xb6 xb6Var = hk1Var.f12945g;
            xb6Var.getClass();
            wb6 wb6Var = new wb6(xb6Var);
            wb6Var.f38472a.m11993a(i);
            hk1Var.f12945g = wb6Var.m11452b();
            hk1Var.f12941c.add(gk1Var);
        }
    }

    @Override // p000.zm3
    public final i90 getKey() {
        return (i90) this.f25078l;
    }

    @Override // p000.zm3
    /* JADX INFO: renamed from: h */
    public final void mo6320h(Object obj, km3 km3Var) {
        pa1 pa1Var = (pa1) obj;
        pa1Var.getClass();
        na1 na1Var = new na1(pa1Var.f26991i, km3Var, pa1Var.f26992j);
        pa1Var.f26993k.mo37c(na1Var);
        pa1Var.f26994l = na1Var.f23475d;
        ArrayList arrayList = na1Var.f23474c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            fk3 fk3Var = (fk3) obj2;
            fk3Var.getClass();
            fk3Var.f9533a.mo3697n(km3Var, fk3Var.f9534b);
        }
    }

    /* JADX INFO: renamed from: i */
    public final float m7913i(float f, float f2, float f3) {
        float f4 = (f - f2) / (f3 - f2);
        if (f4 <= 0.0f) {
            return 0.0f;
        }
        if (f4 >= 1.0f) {
            return 1.0f;
        }
        double[] dArr = (double[]) this.f25076j;
        float f5 = f4 * 2048.0f;
        int i = (int) f5;
        double d = f5 - i;
        double d2 = dArr[i];
        double[] dArr2 = (double[]) this.f25077k;
        double d3 = dArr2[i] * 4.8828125E-4d;
        double[] dArr3 = (double[]) this.f25078l;
        double d4 = dArr3[i] * 4.8828125E-4d * 4.8828125E-4d * 0.5d;
        int i2 = i + 1;
        double d5 = ((dArr[i2] - d2) - d3) - d4;
        double d6 = (dArr2[i2] * 4.8828125E-4d) - d3;
        double d7 = 2.0d * d4;
        double d8 = d6 - d7;
        double d9 = ((dArr3[i2] * 4.8828125E-4d) * 4.8828125E-4d) - d7;
        double d10 = 0.5d * d9;
        return (float) (((((((((((((6.0d * d5) - (3.0d * d8)) + d10) * d) + (((7.0d * d8) + ((-15.0d) * d5)) - d9)) * d) + ((10.0d * d5) - (4.0d * d8)) + d10) * d) + d4) * d) + d3) * d) + d2);
    }

    /* JADX INFO: renamed from: j */
    public final void m7914j(long j, Object obj) {
        long j2;
        Object obj2;
        mg8 mg8Var = (mg8) this.f25077k;
        while (true) {
            Object value = mg8Var.getValue();
            C0739tw c0739tw = (C0739tw) value;
            if (j <= c0739tw.f34752c) {
                j2 = j;
                obj2 = obj;
            } else {
                j2 = j;
                obj2 = obj;
                c0739tw = new C0739tw(obj2, j2, c0739tw.f34753d + 1, 2);
            }
            if (mg8Var.m7179k(value, c0739tw)) {
                m7898O(c0739tw);
                return;
            } else {
                obj = obj2;
                j = j2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m7915k() {
        synchronized (this) {
            if (((AtomicBoolean) this.f25077k).get()) {
                return false;
            }
            ((AtomicInteger) this.f25076j).incrementAndGet();
            return true;
        }
    }

    /* JADX INFO: renamed from: l */
    public final fg0 m7916l() {
        String strConcat = ((String) this.f25076j) == null ? " backendName" : "";
        if (((u37) this.f25078l) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new fg0((String) this.f25076j, (byte[]) this.f25077k, (u37) this.f25078l);
        }
        fr2.m3619r("Missing required properties:".concat(strConcat));
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final void m7917m(jc4 jc4Var) {
        Object value;
        ic4 ic4VarM4966a;
        jc4Var.getClass();
        long jLongValue = ((Number) ((dc4) this.f25076j).mo240b()).longValue();
        mg8 mg8Var = (mg8) this.f25077k;
        do {
            value = mg8Var.getValue();
            ic4VarM4966a = (ic4) value;
            if (ic4VarM4966a.f14282a == jc4Var) {
                ic4VarM4966a = ic4.m4966a(ic4VarM4966a, null, null, z14.m12812k(ic4VarM4966a.f14284c, jc4Var.f16007a) ? jLongValue : ic4VarM4966a.f14285d, 6);
            }
        } while (!mg8Var.m7179k(value, ic4VarM4966a));
    }

    @Override // p000.zm3
    /* JADX INFO: renamed from: n */
    public final Object mo6321n(y73 y73Var) {
        Object objMo240b = ((w73) this.f25076j).mo240b();
        y73Var.mo37c(objMo240b);
        return new pa1((i90) this.f25078l, objMo240b, (y73) this.f25077k);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m7918o(te4 te4Var) {
        return !(te4Var.f33847p == null) && (((ue8) ((rg2) this.f25076j).f30433j).contains(te4Var) || ((ue8) ((rg2) this.f25077k).f30433j).contains(te4Var));
    }

    /* JADX INFO: renamed from: r */
    public final void m7919r(Bundle bundle) {
        HashSet hashSet = (HashSet) this.f25077k;
        String string = ((Context) this.f25078l).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (my3.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    m7920s((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new sf1(e);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final Object m7920s(Class cls, HashSet hashSet) {
        Object objMo500b;
        HashMap map = (HashMap) this.f25076j;
        if (f95.m3350r()) {
            try {
                f95.m3337e(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objMo500b = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                my3 my3Var = (my3) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listMo499a = my3Var.mo499a();
                if (!listMo499a.isEmpty()) {
                    for (Class cls2 : listMo499a) {
                        if (!map.containsKey(cls2)) {
                            m7920s(cls2, hashSet);
                        }
                    }
                }
                objMo500b = my3Var.mo500b((Context) this.f25078l);
                hashSet.remove(cls);
                map.put(cls, objMo500b);
            } catch (Throwable th2) {
                throw new sf1(th2);
            }
        }
        Trace.endSection();
        return objMo500b;
    }

    /* JADX INFO: renamed from: t */
    public final void m7921t(hk1 hk1Var) {
        up4 up4Var;
        n65 n65Var = (n65) ((WeakReference) this.f25078l).get();
        if (n65Var == null) {
            return;
        }
        m7909a0();
        do {
            gk1 gk1Var = (gk1) hk1Var.f12941c.poll();
            if (gk1Var == null) {
                hk1Var.f12944f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            m7925x(hk1Var.f12939a);
            atomicReference.set(gk1Var.run());
            up4Var = (up4) atomicReference.get();
        } while (up4Var.isDone());
        up4Var.mo2098a(new RunnableC0065bo(this, n65Var, hk1Var, (byte) 2), y82.f41511i);
    }

    /* JADX INFO: renamed from: u */
    public final void m7922u(final o55 o55Var) {
        m7909a0();
        hk1 hk1Var = (hk1) ((n00) this.f25077k).get(o55Var);
        if (hk1Var != null) {
            final xb6 xb6Var = hk1Var.f12945g;
            hk1Var.f12945g = xb6.f40067b;
            hk1Var.f12941c.add(new gk1(o55Var, xb6Var) { // from class: fk1

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ o55 f9527b;

                @Override // p000.gk1
                public final up4 run() {
                    n65 n65Var = (n65) ((WeakReference) this.f9526a.f25078l).get();
                    if (n65Var != null) {
                        n65Var.m7439r(this.f9527b);
                    }
                    return cs3.f5035j;
                }
            });
            if (hk1Var.f12944f) {
                return;
            }
            hk1Var.f12944f = true;
            m7921t(hk1Var);
        }
    }

    /* JADX INFO: renamed from: v */
    public final x61 m7923v() {
        return ((a71) this.f25078l).f300i.f42959c;
    }

    /* JADX INFO: renamed from: w */
    public final ms3 m7924w() {
        m7909a0();
        return ms3.m7321k(((n00) this.f25076j).values());
    }

    /* JADX INFO: renamed from: x */
    public final o55 m7925x(Object obj) {
        m7909a0();
        return (o55) ((n00) this.f25076j).get(obj);
    }

    /* JADX INFO: renamed from: y */
    public final bt4 m7926y() {
        bt4 bt4Var;
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((gm7) this.f25078l)) {
            bt4Var = (bt4) this.f25077k;
            if (bt4Var == null || localeList != ((LocaleList) this.f25076j)) {
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new at4(localeList.get(i)));
                }
                bt4Var = new bt4(arrayList);
                this.f25076j = localeList;
                this.f25077k = bt4Var;
            }
        }
        return bt4Var;
    }

    /* JADX INFO: renamed from: z */
    public final e42 m7927z() {
        return ((a71) this.f25078l).f300i.f42957a;
    }

    public /* synthetic */ oa1(Object obj, Object obj2, Object obj3, byte b) {
        this.f25075i = b;
        this.f25076j = obj;
        this.f25077k = obj2;
        this.f25078l = obj3;
    }

    public oa1(File file) {
        this.f25075i = (byte) 5;
        this.f25076j = file;
    }

    public oa1(Context context, ff7 ff7Var, so1 so1Var) {
        this.f25075i = (byte) 18;
        context.getClass();
        ff7Var.getClass();
        so1Var.getClass();
        this.f25076j = context;
        this.f25077k = ff7Var;
        this.f25078l = so1Var;
    }

    public /* synthetic */ oa1(byte b, boolean z) {
        this.f25075i = b;
    }

    public oa1(je8 je8Var) {
        this.f25075i = (byte) 13;
        this.f25076j = je8Var;
        this.f25077k = v15.m10902m(je8Var.mo5682e());
        this.f25078l = v15.m10901l(je8Var.mo5681c());
    }

    public oa1(bs7 bs7Var) {
        this.f25075i = (byte) 17;
        this.f25076j = new AtomicInteger(0);
        this.f25077k = new AtomicBoolean(false);
        this.f25078l = new AtomicBoolean(false);
    }

    public oa1(dc1 dc1Var) {
        this.f25075i = (byte) 27;
        this.f25076j = dc1Var;
        this.f25077k = new ConcurrentHashMap();
        this.f25078l = new ConcurrentHashMap();
    }

    public oa1(FirebaseMessagingService firebaseMessagingService, x45 x45Var, ExecutorService executorService) {
        this.f25075i = (byte) 22;
        this.f25076j = executorService;
        this.f25077k = firebaseMessagingService;
        this.f25078l = x45Var;
    }

    public oa1(View view) {
        this.f25075i = (byte) 26;
        this.f25076j = view;
        this.f25077k = o99.m7840K(hj4.f12911k, new xh2(this, (byte) 13));
        vk1 vk1Var = new vk1();
        if (Build.VERSION.SDK_INT >= 30) {
            se8 se8Var = new se8(view, (byte) 21);
            se8Var.f32187n = view;
            vk1Var.f37208i = se8Var;
        } else {
            vk1Var.f37208i = new ct7(view, (byte) 21);
        }
        this.f25078l = vk1Var;
    }

    public oa1(String str, w73 w73Var, y73 y73Var) {
        r99 r99VarM3569d;
        this.f25075i = (byte) 0;
        w73Var.getClass();
        this.f25076j = w73Var;
        this.f25077k = y73Var;
        p91 p91VarM3566a = fk7.m3566a(pa1.class);
        try {
            d74 d74Var = d74.f5629c;
            p91 p91VarM3566a2 = fk7.m3566a(oa1.class);
            fk7.f9542a.getClass();
            p99 p99Var = new p99(p91VarM3566a2);
            fk7.m3567b(p99Var, fk7.m3568c(Object.class));
            List list = Collections.EMPTY_LIST;
            list.getClass();
            r99VarM3569d = fk7.m3569d(pa1.class, fy5.m3799I(new r99(p99Var, list, 0)));
        } catch (Throwable unused) {
            r99VarM3569d = null;
        }
        this.f25078l = new i90(str, new n99(p91VarM3566a, r99VarM3569d));
    }

    public oa1(a71 a71Var) {
        this.f25075i = (byte) 15;
        this.f25078l = a71Var;
        this.f25076j = new ct7(this, (byte) 4);
    }

    public oa1(dc4 dc4Var) {
        this.f25075i = (byte) 29;
        this.f25076j = dc4Var;
        mg8 mg8VarM51e = a25.m51e(new ic4(null, false, null, 0L));
        this.f25077k = mg8VarM51e;
        this.f25078l = ni0.m7572t(mg8VarM51e);
    }

    public oa1(n65 n65Var) {
        this.f25075i = (byte) 19;
        this.f25076j = new n00(0);
        this.f25077k = new n00(0);
        this.f25078l = new WeakReference(n65Var);
    }

    public oa1(Context context) {
        this.f25075i = (byte) 1;
        this.f25078l = context.getApplicationContext();
        this.f25077k = new HashSet();
        this.f25076j = new HashMap();
    }

    public oa1(byte[] bArr, up4 up4Var) {
        this.f25075i = (byte) 14;
        this.f25076j = bArr;
        this.f25077k = null;
        this.f25078l = up4Var;
    }

    public oa1(Uri uri, up4 up4Var) {
        this.f25075i = (byte) 14;
        this.f25076j = null;
        this.f25077k = uri;
        this.f25078l = up4Var;
    }

    public oa1(w45 w45Var, up4 up4Var) {
        this.f25075i = (byte) 14;
        this.f25076j = w45Var.f38173k;
        this.f25077k = w45Var.f38176n;
        this.f25078l = up4Var;
    }

    public oa1(s58 s58Var, C0958zt c0958zt, p02 p02Var, Set set) {
        this.f25075i = (byte) 23;
        this.f25076j = c0958zt;
        this.f25077k = s58Var;
        this.f25078l = p02Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m7897N(str, 0, str.length(), 1, true, new hn2(str, (byte) 0));
        }
    }

    public oa1(qr2 qr2Var) {
        this.f25075i = (byte) 24;
        this.f25078l = qr2Var;
        sr2 sr2Var = qr2Var.f29254c;
        this.f25076j = new or2(qr2Var, sr2Var.mo4606h().mo5681c(), -1L, true);
        this.f25077k = new pr2(qr2Var, sr2Var.mo4606h().mo5682e(), -1L, true);
    }
}
