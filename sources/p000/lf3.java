package p000;

import android.content.Context;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lf3 {

    /* JADX INFO: renamed from: b */
    public static final fv6 f19675b = new fv6("fire-global");

    /* JADX INFO: renamed from: c */
    public static final fv6 f19676c = new fv6("fire-count");

    /* JADX INFO: renamed from: d */
    public static final fv6 f19677d = new fv6("last-used-date");

    /* JADX INFO: renamed from: a */
    public final l34 f19678a;

    public lf3(Context context, String str) {
        this.f19678a = new l34(context, "FirebaseHeartBeat".concat(str));
    }

    /* JADX INFO: renamed from: b */
    public static String m6797b(long j) {
        return new Date(j).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    /* JADX INFO: renamed from: c */
    public static fv6 m6798c(te5 te5Var, String str) {
        for (Map.Entry entry : te5Var.m10257a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((fv6) entry.getKey()).f10069a;
                        str2.getClass();
                        return new fv6(str2);
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static void m6799d(te5 te5Var, String str) {
        fv6 fv6VarM6798c = m6798c(te5Var, str);
        if (fv6VarM6798c == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) r00.m9063O(te5Var, fv6VarM6798c, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            te5Var.m10260d(fv6VarM6798c);
        } else {
            te5Var.m10262f(fv6VarM6798c, hashSet);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ArrayList m6800a() {
        try {
            ArrayList arrayList = new ArrayList();
            String strM6797b = m6797b(System.currentTimeMillis());
            for (Map.Entry entry : ((Map) zl5.m13016P(tn2.f34412i, new C0045b4(this.f19678a, null, (byte) 24))).entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strM6797b);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new of0(((fv6) entry.getKey()).f10069a, new ArrayList(hashSet)));
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                try {
                    this.f19678a.m6523a(new C0541ok((byte) 4, jCurrentTimeMillis));
                } catch (Throwable th) {
                    throw th;
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m6801e(fv6 fv6Var, long j) {
        if (m6797b(((Long) this.f19678a.m6524b(fv6Var, -1L)).longValue()).equals(m6797b(j))) {
            return false;
        }
        return true;
    }
}
