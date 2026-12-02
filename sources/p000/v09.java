package p000;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v09 {

    /* JADX INFO: renamed from: b */
    public static WeakReference f36375b;

    /* JADX INFO: renamed from: a */
    public j05 f36376a;

    /* JADX INFO: renamed from: a */
    public final synchronized u09 m10864a() {
        String str;
        u09 u09Var;
        j05 j05Var = this.f36376a;
        synchronized (((ArrayDeque) j05Var.f15463k)) {
            try {
                str = (String) ((ArrayDeque) j05Var.f15463k).peek();
            } catch (Throwable th) {
                throw th;
            }
        }
        Pattern pattern = u09.f34952d;
        u09Var = null;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("!", -1);
            if (strArrSplit.length == 2) {
                u09Var = new u09(strArrSplit[0], strArrSplit[1]);
            }
        }
        return u09Var;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m10865b(u09 u09Var) {
        j05 j05Var = this.f36376a;
        String str = u09Var.f34955c;
        synchronized (((ArrayDeque) j05Var.f15463k)) {
            try {
                if (((ArrayDeque) j05Var.f15463k).remove(str)) {
                    ((ScheduledThreadPoolExecutor) j05Var.f15464l).execute(new RunnableC0001a0(j05Var, (byte) 20));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
