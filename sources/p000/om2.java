package p000;

import java.io.Serializable;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class om2 {

    /* JADX INFO: renamed from: e */
    public static final long[] f25882e = new long[0];

    /* JADX INFO: renamed from: a */
    public long f25883a;

    /* JADX INFO: renamed from: b */
    public final Object f25884b;

    /* JADX INFO: renamed from: c */
    public final Object f25885c;

    /* JADX INFO: renamed from: d */
    public final Serializable f25886d;

    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Serializable, long[]] */
    public om2(g48 g48Var, d54 d54Var) {
        g48Var.getClass();
        this.f25884b = g48Var;
        this.f25885c = d54Var;
        int iMo3927f = g48Var.mo3927f();
        if (iMo3927f <= 64) {
            this.f25883a = iMo3927f != 64 ? (-1) << iMo3927f : 0L;
            this.f25886d = f25882e;
            return;
        }
        this.f25883a = 0L;
        int i = (iMo3927f - 1) >>> 6;
        ?? r3 = new long[i];
        if ((iMo3927f & 63) != 0) {
            r3[i - 1] = (-1) << iMo3927f;
        }
        this.f25886d = r3;
    }

    /* JADX INFO: renamed from: a */
    public final int m8092a(ze7 ze7Var, long j) {
        TimeZone timeZone = wx9.f39436a;
        ArrayList arrayList = ze7Var.f43264p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + ze7Var.f43251c.f31127a.f15950h + " was leaked. Did you forget to close a response body?";
                r36 r36Var = r36.f29918a;
                r36.f29918a.mo9185j(((we7) reference).f38624a, str);
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    ze7Var.f43265q = j - this.f25883a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public om2(zq8 zq8Var) {
        TimeUnit.MINUTES.getClass();
        this.f25883a = 300000000000L;
        this.f25884b = zq8Var.m13093d();
        this.f25885c = new af7(this, ov6.m8187o(new StringBuilder(), wx9.f39437b, " ConnectionPool connection closer"));
        this.f25886d = new ConcurrentLinkedQueue();
    }
}
