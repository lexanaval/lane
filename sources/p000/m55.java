package p000;

import android.os.Bundle;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m55 {

    /* JADX INFO: renamed from: g */
    public static final x58 f20909g;

    /* JADX INFO: renamed from: h */
    public static final x58 f20910h;

    /* JADX INFO: renamed from: i */
    public static final xb6 f20911i;

    /* JADX INFO: renamed from: j */
    public static final xb6 f20912j;

    /* JADX INFO: renamed from: a */
    public final boolean f20913a;

    /* JADX INFO: renamed from: b */
    public final x58 f20914b;

    /* JADX INFO: renamed from: c */
    public final xb6 f20915c;

    /* JADX INFO: renamed from: d */
    public final ms3 f20916d;

    /* JADX INFO: renamed from: e */
    public final ms3 f20917e;

    /* JADX INFO: renamed from: f */
    public final Bundle f20918f;

    static {
        int i;
        HashSet hashSet = new HashSet();
        fl7 fl7Var = w58.f38254d;
        int i2 = 0;
        while (true) {
            int i3 = fl7Var.f9572l;
            i = fl7Var.f9572l;
            if (i2 >= i3) {
                break;
            }
            hashSet.add(new w58(((Integer) fl7Var.get(i2)).intValue()));
            i2++;
        }
        fl7 fl7Var2 = w58.f38255e;
        for (int i4 = 0; i4 < fl7Var2.f9572l; i4++) {
            hashSet.add(new w58(((Integer) fl7Var2.get(i4)).intValue()));
        }
        f20909g = new x58(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i5 = 0; i5 < i; i5++) {
            hashSet2.add(new w58(((Integer) fl7Var.get(i5)).intValue()));
        }
        f20910h = new x58(hashSet2);
        qb3 qb3Var = new qb3((byte) 1);
        fl7 fl7Var3 = w58.f38256f;
        qb3Var.m8690a(fl7Var3);
        qb3Var.m8690a(w58.f38257g);
        qb3Var.m8690a(fl7Var);
        qb3Var.m8690a(fl7Var2);
        new x58(qb3Var.f28576a);
        HashSet hashSet3 = new HashSet();
        for (int i6 = 0; i6 < fl7Var3.f9572l; i6++) {
            hashSet3.add(new w58(((Integer) fl7Var3.get(i6)).intValue()));
        }
        for (int i7 = 0; i7 < i; i7++) {
            hashSet3.add(new w58(((Integer) fl7Var.get(i7)).intValue()));
        }
        new x58(hashSet3);
        wb6 wb6Var = new wb6();
        mw2 mw2Var = wb6.f38470b;
        xa1 xa1Var = wb6Var.f38472a;
        xa1Var.m11994b(mw2Var);
        xa1Var.m11994b(wb6.f38471c);
        f20911i = wb6Var.m11452b();
        wb6 wb6Var2 = new wb6();
        wb6Var2.f38472a.m11994b(mw2Var);
        f20912j = wb6Var2.m11452b();
    }

    public m55(boolean z, x58 x58Var, xb6 xb6Var, ms3 ms3Var, ms3 ms3Var2, Bundle bundle) {
        this.f20913a = z;
        this.f20914b = x58Var;
        this.f20915c = xb6Var;
        this.f20916d = ms3Var;
        this.f20917e = ms3Var2;
        this.f20918f = bundle;
    }
}
